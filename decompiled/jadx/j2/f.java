package j2;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import android.text.TextUtils;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class f {
    static Intent a(Context context) {
        a.d dVar;
        Intent intent = null;
        if (c.d()) {
            a aVarJ = a0.j(context);
            if (aVarJ == null) {
                dVar = null;
                break;
            }
            dVar = null;
            for (a.d dVar2 : aVarJ.f4194f) {
                if (TextUtils.equals(dVar2.f4203b, "android.permission.BIND_NOTIFICATION_LISTENER_SERVICE")) {
                    if (dVar != null) {
                        dVar = null;
                        break;
                    }
                    dVar = dVar2;
                }
            }
            if (dVar != null) {
                Intent intent2 = new Intent("android.settings.NOTIFICATION_LISTENER_DETAIL_SETTINGS");
                intent2.putExtra("android.provider.extra.NOTIFICATION_LISTENER_COMPONENT_NAME", new ComponentName(context, dVar.f4202a).flattenToString());
                if (a0.a(context, intent2)) {
                    intent = intent2;
                }
            }
        }
        if (intent == null) {
            intent = c.k() ? new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS") : new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
        }
        return !a0.a(context, intent) ? a0.k(context) : intent;
    }

    static boolean b(Context context) {
        if (!c.h()) {
            return true;
        }
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        if (TextUtils.isEmpty(string)) {
            return false;
        }
        for (String str : string.split(":")) {
            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
            if (TextUtils.equals(componentNameUnflattenFromString.getPackageName(), context.getPackageName())) {
                try {
                    Class.forName(componentNameUnflattenFromString.getClassName());
                    return true;
                } catch (ClassNotFoundException e4) {
                    e4.printStackTrace();
                }
            }
        }
        return false;
    }
}
