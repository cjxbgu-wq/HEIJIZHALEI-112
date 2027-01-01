package j2;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class z {
    static Intent a(Context context) {
        Intent intent = new Intent("com.oppo.safe.permission.PermissionTopActivity");
        Intent intentH = h(context);
        if (!a0.a(context, intent)) {
            intent = null;
        }
        return a0.a(context, intentH) ? c0.a(intent, intentH) : intent;
    }

    static Intent b(Context context) {
        Intent intent = new Intent();
        intent.setClassName("com.huawei.systemmanager", "com.huawei.systemmanager.addviewmonitor.AddViewMonitorActivity");
        Intent intent2 = new Intent();
        intent2.setClassName("com.huawei.systemmanager", "com.huawei.notificationmanager.ui.NotificationManagmentActivity");
        Intent intentC = c(context);
        String strD = b0.d();
        if (strD == null) {
            strD = "";
        }
        if (strD.startsWith("3.0")) {
            if (!a0.a(context, intent2)) {
                intent2 = null;
            }
            if (a0.a(context, intent)) {
                intent2 = c0.a(intent2, intent);
            }
        } else {
            if (!a0.a(context, intent)) {
                intent = null;
            }
            intent2 = a0.a(context, intent2) ? c0.a(intent, intent2) : intent;
        }
        return a0.a(context, intentC) ? c0.a(intent2, intentC) : intent2;
    }

    static Intent c(Context context) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("com.huawei.systemmanager");
        if (a0.a(context, launchIntentForPackage)) {
            return launchIntentForPackage;
        }
        return null;
    }

    static Intent d(Context context) {
        Intent intentPutExtra = new Intent().setAction("miui.intent.action.APP_PERM_EDITOR").putExtra("extra_pkgname", context.getPackageName());
        Intent intentK = k(context);
        if (!a0.a(context, intentPutExtra)) {
            intentPutExtra = null;
        }
        return a0.a(context, intentK) ? c0.a(intentPutExtra, intentK) : intentPutExtra;
    }

    static Intent e(Context context) {
        return d(context);
    }

    static Intent f(Context context) {
        Intent intent = new Intent();
        intent.setClassName("com.android.settings", "com.android.settings.Settings$AppOpsDetailsActivity");
        Bundle bundle = new Bundle();
        bundle.putString("package", context.getPackageName());
        intent.putExtra(":settings:show_fragment_args", bundle);
        intent.setData(a0.l(context));
        if (a0.a(context, intent)) {
            return intent;
        }
        return null;
    }

    static Intent g(Context context) {
        return f(context);
    }

    static Intent h(Context context) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("com.oppo.safe");
        if (a0.a(context, launchIntentForPackage)) {
            return launchIntentForPackage;
        }
        Intent launchIntentForPackage2 = context.getPackageManager().getLaunchIntentForPackage("com.color.safecenter");
        if (a0.a(context, launchIntentForPackage2)) {
            return launchIntentForPackage2;
        }
        Intent launchIntentForPackage3 = context.getPackageManager().getLaunchIntentForPackage("com.oplus.safecenter");
        if (a0.a(context, launchIntentForPackage3)) {
            return launchIntentForPackage3;
        }
        return null;
    }

    static Intent i(Context context) {
        Intent intentJ = j(context);
        if (a0.a(context, intentJ)) {
            return intentJ;
        }
        return null;
    }

    static Intent j(Context context) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("com.iqoo.secure");
        if (a0.a(context, launchIntentForPackage)) {
            return launchIntentForPackage;
        }
        return null;
    }

    static Intent k(Context context) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("com.miui.securitycenter");
        if (a0.a(context, launchIntentForPackage)) {
            return launchIntentForPackage;
        }
        return null;
    }
}
