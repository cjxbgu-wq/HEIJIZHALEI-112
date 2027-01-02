package j2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
@SuppressLint({"AnnotateVersionCheck"})
final class c {
    static int a() {
        return Build.VERSION.SDK_INT;
    }

    static int b(Context context) {
        return context.getApplicationInfo().targetSdkVersion;
    }

    static boolean c() {
        return Build.VERSION.SDK_INT >= 29;
    }

    static boolean d() {
        return Build.VERSION.SDK_INT >= 30;
    }

    static boolean e() {
        return Build.VERSION.SDK_INT >= 31;
    }

    static boolean f() {
        return Build.VERSION.SDK_INT >= 33;
    }

    static boolean g() {
        return true;
    }

    static boolean h() {
        return true;
    }

    static boolean i() {
        return true;
    }

    static boolean j() {
        return true;
    }

    static boolean k() {
        return true;
    }

    static boolean l() {
        return true;
    }

    static boolean m() {
        return true;
    }

    static boolean n() {
        return Build.VERSION.SDK_INT >= 26;
    }

    static boolean o() {
        return Build.VERSION.SDK_INT >= 28;
    }
}
