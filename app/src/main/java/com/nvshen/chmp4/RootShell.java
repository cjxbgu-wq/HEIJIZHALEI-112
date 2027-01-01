package com.nvshen.chmp4;

import android.content.Context;
import android.content.SharedPreferences;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;

/**
 * Finds a usable root shell and runs commands through it.
 *
 * The original vendor libsu clone only scanned System.getenv("PATH") and had a
 * 10 second handshake timeout.  That made a granted root manager look like a
 * missing root when its su binary lived in a manager-specific directory, or
 * when the user needed more than 10 seconds to confirm the first prompt.
 */
final class RootShell {
    private static final String PREFS = "vcam_prefs";
    private static final String KEY_MANUAL = "manual_su";
    private static final long PROBE_TIMEOUT_MS = 60_000L;
    private static final long COMMAND_TIMEOUT_MS = 180_000L;

    private static final String[] COMMON_SU_PATHS = {
            "/data/adb/ksu/bin/su",
            "/data/adb/ap/bin/su",
            "/data/adb/magisk/su",
            "/data/adb/apatch/su",
            "/system/bin/su",
            "/system/xbin/su",
            "/sbin/su",
            "/su/bin/su",
            "/vendor/bin/su",
            "/debug_ramdisk/su",
            "/odm/bin/su",
            "/product/bin/su",
            "/data/local/bin/su"
    };

    private final Context appContext;
    private String suPath;
    private String lastErrors = "";

    RootShell(Context context) {
        this.appContext = context.getApplicationContext();
    }

    static SharedPreferences prefs(Context context) {
        return context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    static String getManualPath(Context context) {
        return prefs(context).getString(KEY_MANUAL, "");
    }

    static void setManualPath(Context context, String value) {
        prefs(context).edit().putString(KEY_MANUAL, value == null ? "" : value.trim()).apply();
    }

    /**
     * Returns a previously validated su path, or probes the candidate list.
     */
    synchronized String ensureRoot() {
        if (suPath != null) {
            return suPath;
        }
        return findAndValidate();
    }

    synchronized String findAndValidate() {
        LinkedHashSet<String> candidates = new LinkedHashSet<>();
        addCandidate(candidates, getManualPath(appContext));
        addCandidate(candidates, "su");

        String environmentPath = System.getenv("PATH");
        if (environmentPath != null) {
            for (String directory : environmentPath.split(":")) {
                if (!directory.isEmpty()) {
                    addCandidate(candidates, new File(directory, "su").getAbsolutePath());
                }
            }
        }
        for (String path : COMMON_SU_PATHS) {
            addCandidate(candidates, path);
        }

        StringBuilder errors = new StringBuilder();
        for (String candidate : candidates) {
            if (candidate.contains("/")) {
                File file = new File(candidate);
                if (!file.exists() || !file.canExecute()) {
                    errors.append(candidate).append(": file is missing or not executable\n");
                    continue;
                }
            }

            Result result = execute(new String[]{candidate, "-c", "id"}, PROBE_TIMEOUT_MS);
            if (!result.timedOut && result.exitCode == 0 && result.output.contains("uid=0")) {
                suPath = candidate;
                lastErrors = "";
                return candidate;
            }
            errors.append(candidate)
                    .append(": ")
                    .append(result.timedOut ? "timeout waiting for root prompt" : summarize(result.output))
                    .append('\n');
        }

        suPath = null;
        lastErrors = errors.toString();
        return null;
    }

    synchronized String run(String command) throws IOException {
        String path = ensureRoot();
        if (path == null) {
            throw new IOException("No usable root shell.\n" + lastErrors);
        }
        Result result = execute(new String[]{path, "-c", command}, COMMAND_TIMEOUT_MS);
        if (result.timedOut) {
            return result.output + "\n[timeout after " + (COMMAND_TIMEOUT_MS / 1000L) + "s]\n";
        }
        return result.output + "\n[exit=" + result.exitCode + "]\n";
    }

    synchronized String lastErrors() {
        return lastErrors;
    }

    private static void addCandidate(LinkedHashSet<String> candidates, String raw) {
        if (raw == null) {
            return;
        }
        String value = raw.trim();
        if (value.isEmpty()) {
            return;
        }
        if (value.contains("/")) {
            File file = new File(value);
            if (file.isDirectory()) {
                file = new File(file, "su");
            }
            value = file.getAbsolutePath();
        }
        candidates.add(value);
    }

    private static String summarize(String output) {
        String value = output == null ? "" : output.trim().replace('\n', ' ');
        return value.length() > 200 ? value.substring(0, 200) + "..." : value;
    }

    private static Result execute(String[] argv, long timeoutMs) {
        Process process;
        try {
            process = new ProcessBuilder(argv)
                    .redirectErrorStream(true)
                    .start();
        } catch (IOException e) {
            return new Result(-1, e.toString(), false);
        }

        final ByteArrayOutputStream output = new ByteArrayOutputStream();
        Thread drain = new Thread(() -> {
            byte[] buffer = new byte[4096];
            int count;
            try (InputStream input = process.getInputStream()) {
                while ((count = input.read(buffer)) != -1) {
                    output.write(buffer, 0, count);
                }
            } catch (IOException ignored) {
                // The process can disappear while a command is timed out.
            }
        }, "root-shell-drain");
        drain.setDaemon(true);
        drain.start();

        boolean finished;
        try {
            finished = process.waitFor(timeoutMs, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            process.destroyForcibly();
            Thread.currentThread().interrupt();
            return new Result(-1, "interrupted", true);
        }
        if (!finished) {
            process.destroyForcibly();
            try {
                process.waitFor(2, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        try {
            drain.join(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        int exitCode = -1;
        if (finished) {
            try {
                exitCode = process.exitValue();
            } catch (IllegalThreadStateException ignored) {
                // Leave exitCode at -1.
            }
        }
        return new Result(exitCode, new String(output.toByteArray(), StandardCharsets.UTF_8), !finished);
    }

    private static final class Result {
        final int exitCode;
        final String output;
        final boolean timedOut;

        Result(int exitCode, String output, boolean timedOut) {
            this.exitCode = exitCode;
            this.output = output;
            this.timedOut = timedOut;
        }
    }
}
