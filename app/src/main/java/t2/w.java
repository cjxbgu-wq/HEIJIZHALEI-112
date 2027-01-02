package t2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Class<?> f6003a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f6004b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static List<String> f6005c = new ArrayList(Arrays.asList("su"));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    static Context f6006d;

    public static void a(String str) {
        if (f6005c.indexOf(str) == -1) {
            f6005c.add(str);
        }
    }

    public static void b(String str, Throwable th) {
        Log.d(str, "", th);
    }

    public static void c(Throwable th) {
        b("LIBSU", th);
    }

    @SuppressLint({"PrivateApi"})
    public static Context d() {
        if (f6006d == null) {
            try {
                f6006d = e((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, new Object[0]));
            } catch (Exception e4) {
                c(e4);
            }
        }
        return f6006d;
    }

    public static Context e(Context context) {
        while (context instanceof ContextWrapper) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        return context;
    }

    public static String f() {
        String[] absolutePaths = {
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
                "/data/local/bin/su",
                "/apex/com.android.runtime/bin/su"
        };
        for (String path : absolutePaths) {
            if (new File(path).canExecute()) {
                Log.i("SU", "su " + path);
                return path;
            }
        }
        for (String name : f6005c) {
            if (name.startsWith("/") && new File(name).canExecute()) {
                Log.i("SU", "su " + name);
                return name;
            }
        }
        String pathEnv = System.getenv("PATH");
        if (pathEnv != null) {
            for (String dir : pathEnv.split(":")) {
                for (String name2 : f6005c) {
                    if (name2.startsWith("/")) {
                        continue;
                    }
                    File candidate = new File(dir, name2);
                    if (candidate.canExecute()) {
                        String absolutePath = candidate.getAbsolutePath();
                        Log.i("SU", "su " + absolutePath);
                        return absolutePath;
                    }
                    Log.e("SU", "su check fail " + dir + "/" + name2);
                }
            }
        }
        return "su";
    }

    public static boolean g(Collection<?> collection) {
        if (f6003a == null) {
            f6003a = Collections.synchronizedCollection(h.c()).getClass();
        }
        return f6003a.isInstance(collection);
    }

    static synchronized void h(boolean z4) {
        f6004b = z4 ? 2 : 0;
    }
}
