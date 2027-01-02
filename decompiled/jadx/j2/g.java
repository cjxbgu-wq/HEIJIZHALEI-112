package j2;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class g {
    static Intent a(Context context) {
        Intent intent;
        if (c.n()) {
            intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
        } else if (c.j()) {
            intent = new Intent();
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("app_package", context.getPackageName());
            intent.putExtra("app_uid", context.getApplicationInfo().uid);
        } else {
            intent = null;
        }
        return !a0.a(context, intent) ? a0.k(context) : intent;
    }

    static boolean b(Context context) {
        if (c.m()) {
            return ((NotificationManager) context.getSystemService(NotificationManager.class)).areNotificationsEnabled();
        }
        if (c.i()) {
            return a0.d(context, "OP_POST_NOTIFICATION", 11);
        }
        return true;
    }
}
