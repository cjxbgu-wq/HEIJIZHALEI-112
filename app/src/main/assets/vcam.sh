#!/system/bin/sh
#
# Minimal root-side runner for the patched CHMP4 virtual-camera binaries.
# It is intentionally readable and contains no license/network code.
#
# usage:
#   sh vcam.sh start /path/to/video.mp4 [ffmpeg_filter]
#   sh vcam.sh stop
#   sh vcam.sh daemon /path/to/video.mp4 [ffmpeg_filter]   (internal)

SCRIPT_DIR=$(cd "$(dirname "$0")" 2>/dev/null && pwd)
[ -z "$SCRIPT_DIR" ] && SCRIPT_DIR="$PWD"
BIN="$SCRIPT_DIR/CHMP4"
SELF="$SCRIPT_DIR/vcam.sh"
LOG="$SCRIPT_DIR/vcam.log"
CAMERA_DIR=/data/camera
PID_FILE="$SCRIPT_DIR/daemon.pid"

log() {
    echo "[vcam] $*"
    echo "[vcam] $*" >> "$LOG" 2>/dev/null
}

get_camera_pid() {
    if command -v pidof >/dev/null 2>&1; then
        pidof cameraserver 2>/dev/null | tr ' ' '\n' | head -n 1
    else
        pgrep -f cameraserver 2>/dev/null | head -n 1
    fi
}

chmp4_pids() {
    pidof CHMP4 2>/dev/null
}

kill_chmp4() {
    for pid in $(chmp4_pids); do
        kill -9 "$pid" 2>/dev/null
    done
}

stop_daemon() {
    if [ -f "$PID_FILE" ]; then
        pid=$(cat "$PID_FILE" 2>/dev/null)
        [ -n "$pid" ] && kill -9 "$pid" 2>/dev/null
        rm -f "$PID_FILE"
    fi
    for pid in $(pgrep -f "$SELF daemon" 2>/dev/null); do
        kill -9 "$pid" 2>/dev/null
    done
}

apply_policy() {
    if command -v magiskpolicy >/dev/null 2>&1; then
        magiskpolicy --live "allow cameraserver {shell_data_file system_data_root_file} dir *" >/dev/null 2>&1
        magiskpolicy --live "allow cameraserver {shell_data_file system_data_root_file} file *" >/dev/null 2>&1
        magiskpolicy --live "allow system_server {vendor_persist_camera_prop} file *" >/dev/null 2>&1
        magiskpolicy --live "allow cameraserver {default_android_service} service_manager *" >/dev/null 2>&1
        return 0
    fi
    if command -v supolicy >/dev/null 2>&1; then
        supolicy --live "allow cameraserver {shell_data_file system_data_root_file} dir *" >/dev/null 2>&1
        supolicy --live "allow cameraserver {shell_data_file system_data_root_file} file *" >/dev/null 2>&1
        supolicy --live "allow system_server {vendor_persist_camera_prop} file *" >/dev/null 2>&1
        supolicy --live "allow cameraserver {default_android_service} service_manager *" >/dev/null 2>&1
        return 0
    fi
    log "no magiskpolicy/supolicy, keeping current SELinux policy"
}

copy_libraries() {
    mkdir -p "$CAMERA_DIR" || return 1
    cp -f "$SCRIPT_DIR/libCHMP4.so" "$CAMERA_DIR/libCHMP4.so" || return 1
    cp -f "$SCRIPT_DIR/libshadowhook.so" "$CAMERA_DIR/libshadowhook.so" || return 1
    cp -f "$SCRIPT_DIR/libhookProxy.so" "$CAMERA_DIR/libhookProxy.so" || return 1
    chmod 644 "$CAMERA_DIR/libCHMP4.so" "$CAMERA_DIR/libshadowhook.so" "$CAMERA_DIR/libhookProxy.so"
    chown cameraserver:cameraserver \
        "$CAMERA_DIR/libCHMP4.so" "$CAMERA_DIR/libshadowhook.so" "$CAMERA_DIR/libhookProxy.so"
}

wait_camera_pid() {
    attempt=0
    while [ "$attempt" -lt 20 ]; do
        pid=$(get_camera_pid)
        if [ -n "$pid" ]; then
            echo "$pid"
            return 0
        fi
        sleep 1
        attempt=$((attempt + 1))
    done
    return 1
}

inject_hook() {
    pid=$(wait_camera_pid) || {
        log "cameraserver is not running"
        return 1
    }
    log "injecting into cameraserver pid=$pid"
    "$BIN" inject -so "$CAMERA_DIR/libhookProxy.so" -p "$pid" >> "$LOG" 2>&1
    attempt=0
    while [ "$attempt" -lt 10 ]; do
        if grep -q "libCHMP4" "/proc/$pid/maps" 2>/dev/null; then
            log "hook ok pid=$pid"
            return 0
        fi
        sleep 1
        attempt=$((attempt + 1))
    done
    log "hook failed pid=$pid"
    return 1
}

start_player() {
    mp4="$1"
    filter="$2"
    [ -n "$filter" ] || filter="none"
    device_id=$(settings get secure android_id 2>/dev/null | tr -d '\r\n')
    [ -n "$device_id" ] || device_id="offline"
    nohup "$BIN" play 2147483647 0 "$device_id" "OFFLINE-BUILD-2027" "$mp4" "$filter" >> "$LOG" 2>&1 &
}

start_vcam() {
    mp4="$1"
    filter="$2"
    [ -n "$filter" ] || filter="none"
    if [ ! -f "$mp4" ]; then
        log "video not found: $mp4"
        exit 2
    fi

    stop_daemon
    kill_chmp4
    for pid in $(pidof cameraserver 2>/dev/null); do
        kill -9 "$pid" 2>/dev/null
    done
    sleep 1

    apply_policy
    copy_libraries || {
        log "failed to copy libraries to $CAMERA_DIR"
        exit 3
    }

    inject_hook || exit 10

    enforcing=$(getenforce 2>/dev/null)
    [ "$enforcing" = "Enforcing" ] && setenforce 0
    start_player "$mp4" "$filter"
    sleep 2
    [ "$enforcing" = "Enforcing" ] && setenforce 1

    nohup /system/bin/sh "$SELF" daemon "$mp4" "$filter" >/dev/null 2>&1 &
    echo $! > "$PID_FILE"
    log "started; cameraserver hook and player are running"
}

stop_vcam() {
    stop_daemon
    kill_chmp4
    for pid in $(pidof cameraserver 2>/dev/null); do
        kill -9 "$pid" 2>/dev/null
    done
    sleep 2
    rm -f "$CAMERA_DIR/libCHMP4.so" "$CAMERA_DIR/libshadowhook.so" "$CAMERA_DIR/libhookProxy.so"
    log "stopped and removed injected libraries"
}

daemon_loop() {
    mp4="$1"
    filter="$2"
    [ -n "$filter" ] || filter="none"
    while true; do
        sleep 10
        pid=$(get_camera_pid)
        if [ -z "$pid" ] || ! grep -q "libCHMP4" "/proc/$pid/maps" 2>/dev/null; then
            log "cameraserver restarted; reinjecting"
            kill_chmp4
            apply_policy
            copy_libraries
            if inject_hook; then
                enforcing=$(getenforce 2>/dev/null)
                [ "$enforcing" = "Enforcing" ] && setenforce 0
                start_player "$mp4" "$filter"
                sleep 1
                [ "$enforcing" = "Enforcing" ] && setenforce 1
            fi
        elif [ -z "$(chmp4_pids)" ]; then
            log "player missing; restarting"
            enforcing=$(getenforce 2>/dev/null)
            [ "$enforcing" = "Enforcing" ] && setenforce 0
            start_player "$mp4" "$filter"
            sleep 1
            [ "$enforcing" = "Enforcing" ] && setenforce 1
        fi
    done
}

case "$1" in
    start)
        [ -n "$2" ] || { echo "usage: $0 start <video> [filter]"; exit 64; }
        start_vcam "$2" "${3:-none}"
        ;;
    stop)
        stop_vcam
        ;;
    daemon)
        [ -n "$2" ] || exit 64
        daemon_loop "$2" "${3:-none}"
        ;;
    *)
        echo "usage: $0 start <video> [filter] | stop"
        exit 64
        ;;
esac
