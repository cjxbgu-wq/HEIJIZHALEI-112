package j2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class o extends n {
    o() {
    }

    @Override // j2.n, j2.m, j2.l
    public Intent a(Context context, String str) {
        if (a0.g(str, "android.permission.SYSTEM_ALERT_WINDOW")) {
            return d0.a(context);
        }
        if (a0.g(str, "com.android.permission.GET_INSTALLED_APPS")) {
            return d.a(context);
        }
        if (a0.g(str, "android.permission.NOTIFICATION_SERVICE")) {
            return g.a(context);
        }
        return (c.f() || !a0.g(str, "android.permission.POST_NOTIFICATIONS")) ? super.a(context, str) : g.a(context);
    }

    @Override // j2.n, j2.m, j2.l
    public boolean b(Activity activity, String str) {
        if (a0.g(str, "android.permission.SYSTEM_ALERT_WINDOW")) {
            return false;
        }
        if (a0.g(str, "com.android.permission.GET_INSTALLED_APPS")) {
            return d.d(activity);
        }
        if (a0.g(str, "android.permission.NOTIFICATION_SERVICE")) {
            return false;
        }
        if (c.f() || !a0.g(str, "android.permission.POST_NOTIFICATIONS")) {
            return super.b(activity, str);
        }
        return false;
    }

    @Override // j2.n, j2.m, j2.l
    public boolean c(Context context, String str) {
        if (a0.g(str, "android.permission.SYSTEM_ALERT_WINDOW")) {
            return d0.b(context);
        }
        if (a0.g(str, "com.android.permission.GET_INSTALLED_APPS")) {
            return d.b(context);
        }
        if (a0.g(str, "android.permission.NOTIFICATION_SERVICE")) {
            return g.b(context);
        }
        return (c.f() || !a0.g(str, "android.permission.POST_NOTIFICATIONS")) ? super.c(context, str) : g.b(context);
    }
}
