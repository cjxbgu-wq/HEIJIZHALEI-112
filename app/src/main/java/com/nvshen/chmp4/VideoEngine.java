package com.nvshen.chmp4;

import android.content.Context;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import t2.w;

/**
 * Source-built camera replacement engine controller.
 *
 * This replaces the old CHMP4 Binder client. The original UI keeps calling the
 * same methods on d/k; this class translates them to native executables built
 * from app/src/main/cpp and to the FFmpeg/ShadowHook Maven dependencies.
 */
public final class VideoEngine {

    private static final String TAG = "VideoEngine";
    private static final String RUNTIME_DIR = "/data/camera";
    private static final String PLAYER = RUNTIME_DIR + "/CHMP4";
    private static final String INJECTOR = RUNTIME_DIR + "/injector_helper";
    private static final String HOOK_LIBRARY = RUNTIME_DIR + "/libCHMP4.so";
    private static final String PID_FILE = RUNTIME_DIR + "/CHMP4.pid";
    private static final String LOG_FILE = RUNTIME_DIR + "/CHMP4.log";
    private static final String INPUT_FILE = RUNTIME_DIR + "/input.mp4";
    private static final String URL_FILE = RUNTIME_DIR + "/rtmp_url";

    private static volatile boolean prepared = false;
    private static volatile boolean running = false;
    private static volatile String lastError = "";
    private static volatile String currentSource = "";
    private static volatile String currentFilter = "";

    private VideoEngine() {
    }

    public static void setSource(String source) {
        currentSource = source == null ? "" : source;
    }

    public static void setFilter(String filter) {
        currentFilter = filter == null ? "" : filter;
    }

    public static String getSource() {
        return currentSource;
    }

    public static String getFilter() {
        return currentFilter;
    }

    public static boolean isRunning() {
        return running;
    }

    public static String getLastError() {
        return lastError;
    }

    public static void prepareAsync(Context context, final Runnable after) {
        final Context app = context.getApplicationContext();
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    prepareRuntime(app);
                } catch (Throwable t) {
                    lastError = t.getMessage() == null ? t.toString() : t.getMessage();
                    Log.e(TAG, "prepare failed", t);
                }
                if (after != null) {
                    after.run();
                }
            }
        }, "VideoEngine-prepare").start();
    }

    public static void startAsync(Context context, String source, String filter) {
        final Context app = context.getApplicationContext();
        final String sourceArg = source == null ? "" : source;
        final String filterArg = filter == null ? "" : filter;
        new Thread(new Runnable() {
            @Override
            public void run() {
                boolean ok = startBlocking(app, sourceArg, filterArg);
                running = ok;
                Log.i(TAG, "start result=" + ok + " error=" + lastError);
            }
        }, "VideoEngine-start").start();
    }

    public static void stopAsync(Context context) {
        final Context app = context.getApplicationContext();
        new Thread(new Runnable() {
            @Override
            public void run() {
                stopBlocking(app);
                running = false;
            }
        }, "VideoEngine-stop").start();
    }

    public static void startBlockingSync(Context context, String source, String filter) {
        boolean ok = startBlocking(context.getApplicationContext(), source, filter);
        running = ok;
    }

    private static boolean startBlocking(Context context, String source, String filter) {
        lastError = "";
        try {
            prepareRuntime(context);
        } catch (Throwable t) {
            lastError = message(t);
            Log.e(TAG, "prepare failed", t);
            return false;
        }

        String script = buildStartScript(context, source, filter);
        String output = runRoot(script);
        Log.i(TAG, "start script:\n" + output);
        if (output.contains("ENGINE_STARTED") || output.contains("HOOK_INJECTED")) {
            return true;
        }
        lastError = output.trim();
        return false;
    }

    private static void stopBlocking(Context context) {
        try {
            String output = runRoot(
                    "pkill -TERM -f " + shQuote(PLAYER) + " 2>/dev/null || true\n"
                            + "rm -f " + shQuote(PID_FILE) + "\n"
                            + "setenforce 1 2>/dev/null || true\n"
                            + "echo ENGINE_STOPPED");
            Log.i(TAG, "stop output: " + output);
        } catch (Throwable t) {
            Log.e(TAG, "stop failed", t);
        }
    }

    private static String buildStartScript(Context context, String source, String filter) {
        StringBuilder sb = new StringBuilder();
        sb.append("setenforce 0 2>/dev/null || true\n");
        sb.append("mkdir -p ").append(RUNTIME_DIR).append("\n");
        sb.append("pkill -TERM -f ").append(shQuote(PLAYER)).append(" 2>/dev/null || true\n");
        sb.append("sleep 0.2\n");
        sb.append("cp -f ").append(shQuote(new File(context.getFilesDir(), "injector_helper").getAbsolutePath())).append(" ").append(shQuote(INJECTOR)).append("\n");
        sb.append("cp -f ").append(shQuote(new File(context.getFilesDir(), "CHMP4").getAbsolutePath())).append(" ").append(shQuote(PLAYER)).append("\n");
        sb.append("cp -f ").append(shQuote(context.getFilesDir().getAbsolutePath())).append("/lib*.so ").append(RUNTIME_DIR).append("/ 2>/dev/null || true\n");
        sb.append("chmod 755 ").append(shQuote(PLAYER)).append(" ").append(shQuote(INJECTOR)).append("\n");
        sb.append("chmod 644 ").append(RUNTIME_DIR).append("/lib*.so 2>/dev/null || true\n");
        String src = source == null ? "" : source.trim();
        boolean hasSource = !src.isEmpty() && !"none".equalsIgnoreCase(src);
        boolean remote = src.startsWith("rtmp://") || src.startsWith("rtmpt://") || src.startsWith("http://") || src.startsWith("https://") || src.startsWith("rtsp://");
        String filterArg = filter == null ? "" : filter.trim();
        while (filterArg.startsWith(",")) {
            filterArg = filterArg.substring(1).trim();
        }

        if (hasSource) {
            if (remote) {
                try {
                    File urlFile = new File(context.getFilesDir(), "rtmp_url.txt");
                    FileOutputStream fos = new FileOutputStream(urlFile);
                    fos.write(src.getBytes(StandardCharsets.UTF_8));
                    fos.close();
                    sb.append("cp -f ").append(shQuote(urlFile.getAbsolutePath())).append(" ").append(shQuote(URL_FILE)).append("\n");
                } catch (IOException e) {
                    Log.e(TAG, "write url failed", e);
                }
            } else {
                File local = new File(src);
                sb.append("cp -f ").append(shQuote(local.getAbsolutePath())).append(" ").append(shQuote(INPUT_FILE)).append(" 2>/dev/null || true\n");
                if (!filterArg.isEmpty()) {
                    sb.append("chmod 755 ").append(RUNTIME_DIR).append("/libffmpegexe.so 2>/dev/null || true\n");
                    sb.append(shQuote(RUNTIME_DIR + "/libffmpegexe.so"))
                            .append(" -hide_banner -nostdin -y -i ").append(shQuote(INPUT_FILE))
                            .append(" -vf ").append(shQuote(filterArg))
                            .append(" -an -c:v mpeg4 -q:v 3 -movflags +faststart /data/camera/input_filtered.mp4 > ")
                            .append(shQuote(RUNTIME_DIR + "/ffmpeg_filter.log"))
                            .append(" 2>&1 && mv -f /data/camera/input_filtered.mp4 ").append(shQuote(INPUT_FILE))
                            .append(" || true\n");
                }
            }
        }
        sb.append("killall cameraserver 2>/dev/null || pkill -9 cameraserver 2>/dev/null || true\n");
        sb.append("sleep 1\n");
        sb.append("if ! pidof cameraserver >/dev/null 2>&1; then sleep 2; fi\n");
        sb.append("if ").append(shQuote(INJECTOR)).append(" cameraserver ").append(shQuote(HOOK_LIBRARY)).append(" main_hook >> ").append(shQuote(LOG_FILE)).append(" 2>&1; then echo HOOK_INJECTED; else echo HOOK_FAILED; fi\n");

        if (hasSource) {
            sb.append("cd ").append(RUNTIME_DIR).append("\n");
            sb.append("export LD_LIBRARY_PATH=").append(RUNTIME_DIR).append(":${LD_LIBRARY_PATH}\n");
            if (remote) {
                sb.append(shQuote(PLAYER)).append(" --rtmp-url-file ").append(shQuote(URL_FILE)).append(" --live --fps-cap 30 --pidfile ").append(shQuote(PID_FILE)).append(" >> ").append(shQuote(LOG_FILE)).append(" 2>&1 &\n");
            } else {
                sb.append(shQuote(PLAYER)).append(" --input ").append(shQuote(INPUT_FILE)).append(" --loop --fps-cap 30 --pidfile ").append(shQuote(PID_FILE)).append(" >> ").append(shQuote(LOG_FILE)).append(" 2>&1 &\n");
            }
            sb.append("sleep 1\n");
            sb.append("if [ -f ").append(shQuote(PID_FILE)).append(" ]; then echo ENGINE_STARTED; cat ").append(shQuote(PID_FILE)).append("; fi\n");
        }
        return sb.toString();
    }

    private static void prepareRuntime(Context context) throws IOException {
        if (prepared) {
            return;
        }
        synchronized (VideoEngine.class) {
            if (prepared) {
                return;
            }
            File files = context.getFilesDir();
            String abiDir = android.os.Process.is64Bit() ? "bin64" : "bin";
            copyAsset(context, abiDir + "/CHMP4", new File(files, "CHMP4"));
            copyAsset(context, abiDir + "/injector_helper", new File(files, "injector_helper"));

            File nativeDir = new File(context.getApplicationInfo().nativeLibraryDir);
            File[] libs = nativeDir.listFiles();
            if (libs != null) {
                for (File lib : libs) {
                    if (lib.getName().endsWith(".so")) {
                        copyFile(lib, new File(files, lib.getName()));
                    }
                }
            }
            prepared = true;
        }
    }

    private static void copyAsset(Context context, String name, File out) throws IOException {
        InputStream in = context.getAssets().open(name);
        try {
            FileOutputStream fos = new FileOutputStream(out);
            try {
                byte[] buf = new byte[8192];
                int n;
                while ((n = in.read(buf)) != -1) {
                    fos.write(buf, 0, n);
                }
            } finally {
                fos.close();
            }
        } finally {
            in.close();
        }
    }

    private static void copyFile(File in, File out) throws IOException {
        InputStream is = new java.io.FileInputStream(in);
        try {
            FileOutputStream fos = new FileOutputStream(out);
            try {
                byte[] buf = new byte[8192];
                int n;
                while ((n = is.read(buf)) != -1) {
                    fos.write(buf, 0, n);
                }
            } finally {
                fos.close();
            }
        } finally {
            is.close();
        }
    }

    private static String runRoot(String script) {
        Process process = null;
        try {
            String su = w.f();
            ProcessBuilder pb = new ProcessBuilder(su, "-c", script);
            pb.redirectErrorStream(true);
            process = pb.start();
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream(), StandardCharsets.UTF_8));
            StringBuilder out = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                out.append(line).append('\n');
            }
            process.waitFor();
            return out.toString();
        } catch (Throwable t) {
            lastError = message(t);
            Log.e(TAG, "root command failed", t);
            return lastError;
        } finally {
            if (process != null) {
                process.destroy();
            }
        }
    }

    private static String shQuote(String value) {
        return "'" + value.replace("'", "'\"'\"'") + "'";
    }

    private static String message(Throwable t) {
        return t.getMessage() == null ? t.toString() : t.getMessage();
    }
}
