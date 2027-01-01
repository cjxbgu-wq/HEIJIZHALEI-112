package com.nvshen.chmp4;

import android.content.Context;
import android.net.Uri;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/** Copies the prebuilt native assets and builds the root-shell commands. */
final class VcamController {
    private VcamController() {
    }

    static File stage(Context context) throws IOException {
        File directory = new File(context.getCacheDir(), "chmp4");
        if (!directory.isDirectory() && !directory.mkdirs()) {
            throw new IOException("Cannot create " + directory);
        }

        copyAsset(context, "bin64/CHMP4-1364", new File(directory, "CHMP4"));
        copyAsset(context, "bin64/libCHMP4-1364.so", new File(directory, "libCHMP4.so"));
        copyAsset(context, "bin64/libhookProxy-1364.so", new File(directory, "libhookProxy.so"));
        copyAsset(context, "bin64/libshadowhook-1364.so", new File(directory, "libshadowhook.so"));
        copyAsset(context, "vcam.sh", new File(directory, "vcam.sh"));
        return directory;
    }

    static void copyUri(Context context, Uri source, File destination) throws IOException {
        File parent = destination.getParentFile();
        if (parent != null && !parent.isDirectory() && !parent.mkdirs()) {
            throw new IOException("Cannot create " + parent);
        }
        try (InputStream input = context.getContentResolver().openInputStream(source);
             OutputStream output = new FileOutputStream(destination)) {
            if (input == null) {
                throw new IOException("Cannot open selected video");
            }
            copy(input, output);
        }
    }

    static String startCommand(File stagedDirectory, File video, String filter) {
        return "cd " + quote(stagedDirectory.getAbsolutePath())
                + " && /system/bin/sh ./vcam.sh start "
                + quote(video.getAbsolutePath()) + " " + quote(filter);
    }

    static String stopCommand(File stagedDirectory) {
        return "cd " + quote(stagedDirectory.getAbsolutePath())
                + " && /system/bin/sh ./vcam.sh stop";
    }

    static void deleteTree(File target) {
        if (target == null || !target.exists()) {
            return;
        }
        File[] children = target.listFiles();
        if (children != null) {
            for (File child : children) {
                deleteTree(child);
            }
        }
        //noinspection ResultOfMethodCallIgnored
        target.delete();
    }

    private static void copyAsset(Context context, String assetName, File destination)
            throws IOException {
        try (InputStream input = context.getAssets().open(assetName);
             OutputStream output = new FileOutputStream(destination)) {
            copy(input, output);
        }
        if ("CHMP4".equals(destination.getName())) {
            // The root script also chmods the executable; this is a best effort
            // for direct inspection from the app's private cache.
            //noinspection ResultOfMethodCallIgnored
            destination.setExecutable(true, true);
        }
    }

    private static void copy(InputStream input, OutputStream output) throws IOException {
        byte[] buffer = new byte[64 * 1024];
        int count;
        while ((count = input.read(buffer)) != -1) {
            output.write(buffer, 0, count);
        }
        output.flush();
    }

    private static String quote(String value) {
        return "'" + value.replace("'", "'\\''") + "'";
    }
}
