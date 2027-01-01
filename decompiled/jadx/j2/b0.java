package j2;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Properties;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f4206a = {"huawei"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f4207b = {"vivo"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f4208c = {"xiaomi"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[] f4209d = {"oppo"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f4210e = {"leeco", "letv"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String[] f4211f = {"360", "qiku"};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String[] f4212g = {"zte"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String[] f4213h = {"oneplus"};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String[] f4214i = {"nubia"};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String[] f4215j = {"samsung"};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String[] f4216k = {"ro.build.version.opporom", "ro.build.version.oplusrom.display"};

    private static String a() {
        return Build.BRAND.toLowerCase();
    }

    private static String b() {
        return Build.MANUFACTURER.toLowerCase();
    }

    private static String c(String str) {
        return !TextUtils.isEmpty(str) ? e(str) : "";
    }

    static String d() {
        String strA = a();
        String strB = b();
        if (p(strA, strB, f4206a)) {
            String strC = c("ro.build.version.emui");
            String[] strArrSplit = strC.split("_");
            if (strArrSplit.length > 1) {
                return strArrSplit[1];
            }
            return strC.contains("EmotionUI") ? strC.replaceFirst("EmotionUI\\s*", "") : strC;
        }
        if (p(strA, strB, f4207b)) {
            return c("ro.vivo.os.build.display.id");
        }
        if (p(strA, strB, f4208c)) {
            return c("ro.build.version.incremental");
        }
        if (!p(strA, strB, f4209d)) {
            if (p(strA, strB, f4210e)) {
                return c("ro.letv.release.version");
            }
            if (p(strA, strB, f4211f)) {
                return c("ro.build.uiversion");
            }
            if (p(strA, strB, f4212g)) {
                return c("ro.build.MiFavor_version");
            }
            if (p(strA, strB, f4213h)) {
                return c("ro.rom.version");
            }
            return p(strA, strB, f4214i) ? c("ro.build.rom.id") : c("");
        }
        for (String str : f4216k) {
            String strC2 = c(str);
            if (!TextUtils.isEmpty(str)) {
                return strC2;
            }
        }
        return "";
    }

    private static String e(String str) throws Throwable {
        String strG = g(str);
        if (!TextUtils.isEmpty(strG)) {
            return strG;
        }
        String strH = h(str);
        return (TextUtils.isEmpty(strH) && Build.VERSION.SDK_INT < 28) ? f(str) : strH;
    }

    @SuppressLint({"PrivateApi"})
    private static String f(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "");
        } catch (ClassNotFoundException e4) {
            e4.printStackTrace();
            return "";
        } catch (IllegalAccessException e5) {
            e5.printStackTrace();
            return "";
        } catch (NoSuchMethodException e6) {
            e6.printStackTrace();
            return "";
        } catch (InvocationTargetException e7) {
            e7.printStackTrace();
            return "";
        }
    }

    private static String g(String str) throws Throwable {
        BufferedReader bufferedReader = null;
        try {
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            bufferedReader2.close();
                            return "";
                        }
                        try {
                            bufferedReader2.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                        return line;
                    } catch (IOException e5) {
                        e = e5;
                        bufferedReader = bufferedReader2;
                        e.printStackTrace();
                        if (bufferedReader == null) {
                            return "";
                        }
                        bufferedReader.close();
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e6) {
                                e6.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (IOException e7) {
                    e = e7;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e8) {
            e8.printStackTrace();
            return "";
        }
    }

    private static String h(String str) {
        try {
            Properties properties = new Properties();
            properties.load(new FileInputStream(new File(Environment.getRootDirectory(), "build.prop")));
            return properties.getProperty(str, "");
        } catch (FileNotFoundException e4) {
            e4.printStackTrace();
            return "";
        } catch (IOException e5) {
            e5.printStackTrace();
            return "";
        }
    }

    static boolean i() {
        for (String str : f4216k) {
            if (!TextUtils.isEmpty(c(str))) {
                return true;
            }
        }
        return false;
    }

    static boolean j() {
        return !TextUtils.isEmpty(c("ro.build.version.emui"));
    }

    static boolean k() {
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            return "Harmony".equalsIgnoreCase(String.valueOf(cls.getMethod("getOsBrand", new Class[0]).invoke(cls, new Object[0])));
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    static boolean l() {
        return !TextUtils.isEmpty(c("ro.miui.ui.version.name"));
    }

    @SuppressLint({"PrivateApi"})
    static boolean m() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String strValueOf = String.valueOf(cls.getMethod("get", String.class, String.class).invoke(cls, "ro.miui.cts", ""));
            Method method = cls.getMethod("getBoolean", String.class, Boolean.TYPE);
            Object[] objArr = new Object[2];
            objArr[0] = "persist.sys.miui_optimization";
            objArr[1] = Boolean.valueOf("1".equals(strValueOf) ? false : true);
            return Boolean.parseBoolean(String.valueOf(method.invoke(cls, objArr)));
        } catch (ClassNotFoundException e4) {
            e4.printStackTrace();
            return true;
        } catch (IllegalAccessException e5) {
            e5.printStackTrace();
            return true;
        } catch (NoSuchMethodException e6) {
            e6.printStackTrace();
            return true;
        } catch (InvocationTargetException e7) {
            e7.printStackTrace();
            return true;
        }
    }

    @SuppressLint({"PrivateApi"})
    static boolean n() {
        return p(a(), b(), f4215j);
    }

    static boolean o() {
        return !TextUtils.isEmpty(c("ro.vivo.os.build.display.id"));
    }

    private static boolean p(String str, String str2, String... strArr) {
        for (String str3 : strArr) {
            if (str.contains(str3) || str2.contains(str3)) {
                return true;
            }
        }
        return false;
    }
}
