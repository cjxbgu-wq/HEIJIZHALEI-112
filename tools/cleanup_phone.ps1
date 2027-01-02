param(
    [string]$Adb = "C:\Users\admin\Desktop\安卓ADB\adb.exe",
    [string]$Package = "com.telegram.a1064",
    [switch]$Uninstall
)

$ErrorActionPreference = "Stop"
if (-not (Test-Path $Adb)) {
    $Adb = "adb"
}

$devices = & $Adb devices | Select-Object -Skip 1 | Where-Object { $_ -match "`tdevice$" }
if (-not $devices) {
    Write-Error "No authorized ADB device. Connect USB debugging or wireless debugging first."
    exit 1
}

Write-Host "Stopping $Package ..."
& $Adb shell am force-stop $Package | Out-Null
& $Adb shell "rm -f /data/local/tmp/chmp4* /data/local/tmp/vcam* 2>/dev/null"

# App-level cleanup must run as root. ADB's shell may or may not be authorized by
# the root manager; if it is not, press the app's own stop/clean button first.
$rootCommand = "pkill -f vcam.sh; pkill -f initchmp4; pkill -9 CHMP4; pkill -9 cameraserver; rm -f /data/camera/libCHMP4.so /data/camera/libshadowhook.so /data/camera/libhookProxy.so; rm -f /data/local/tmp/h.log; rm -rf /data/user/0/$Package/cache/chmp4 /data/user/0/$Package/cache/vcam; exit 0"
$rootOutput = & $Adb shell "su -c '$rootCommand'" 2>&1
if ($LASTEXITCODE -ne 0 -or ($rootOutput -match "Permission denied|not found|denied")) {
    Write-Warning "Root cleanup via ADB did not succeed."
    Write-Host "Open the app, press its stop/clean button, then rerun this script. If the app is already gone, remove /data/camera/libCHMP4.so, libshadowhook.so and libhookProxy.so with a root shell."
} else {
    Write-Host "Root-side daemon/processes and /data/camera libraries cleaned."
}

& $Adb logcat -c

if ($Uninstall) {
    Write-Host "Uninstalling $Package ..."
    & $Adb uninstall $Package
    if ($LASTEXITCODE -ne 0) {
        Write-Warning "Uninstall failed; app may have been removed already or ADB device changed."
    }
}

Write-Host "Remaining: revoke $Package in the root manager UI and clear its root-manager logs if the manager keeps historical grants."
