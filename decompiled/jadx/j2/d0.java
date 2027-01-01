package j2;

import android.content.Context;
import android.content.Intent;
import android.provider.Settings;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class d0 {
    static Intent a(Context context) {
        Intent intentG;
        if (c.l()) {
            if (!c.d() || !b0.l() || !b0.m()) {
                Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
                intent.setData(a0.l(context));
                return a0.a(context, intent) ? intent : a0.k(context);
            }
            intentG = z.d(context);
        } else if (b0.j()) {
            intentG = z.b(context);
        } else if (b0.l()) {
            intentG = null;
            if (b0.m()) {
                intentG = z.e(context);
            }
        } else if (b0.i()) {
            intentG = z.a(context);
        } else if (b0.o()) {
            intentG = z.i(context);
        } else {
            if (!b0.n()) {
                return a0.k(context);
            }
            intentG = z.g(context);
        }
        return c0.a(intentG, a0.k(context));
    }

    static boolean b(Context context) {
        if (c.l()) {
            return Settings.canDrawOverlays(context);
        }
        if (c.i()) {
            return a0.d(context, "OP_SYSTEM_ALERT_WINDOW", 24);
        }
        return true;
    }
}
