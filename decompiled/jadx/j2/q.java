package j2;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.provider.Settings;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class q extends p {
    q() {
    }

    private static Intent h(Context context) {
        Intent intent = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
        intent.setData(a0.l(context));
        if (!a0.a(context, intent)) {
            intent = new Intent("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS");
        }
        return !a0.a(context, intent) ? a0.k(context) : intent;
    }

    private static Intent i(Context context) {
        Intent intent;
        if (!c.c() || b0.k()) {
            intent = null;
        } else {
            intent = new Intent("android.settings.NOTIFICATION_POLICY_ACCESS_DETAIL_SETTINGS");
            intent.setData(a0.l(context));
        }
        if (!a0.a(context, intent)) {
            intent = new Intent("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS");
        }
        return !a0.a(context, intent) ? a0.k(context) : intent;
    }

    private static Intent j(Context context) {
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
        intent.setData(a0.l(context));
        return !a0.a(context, intent) ? a0.k(context) : intent;
    }

    private static boolean k(Context context) {
        return ((PowerManager) context.getSystemService(PowerManager.class)).isIgnoringBatteryOptimizations(context.getPackageName());
    }

    private static boolean l(Context context) {
        return ((NotificationManager) context.getSystemService(NotificationManager.class)).isNotificationPolicyAccessGranted();
    }

    private static boolean m(Context context) {
        if (c.l()) {
            return Settings.System.canWrite(context);
        }
        return true;
    }

    @Override // j2.p, j2.o, j2.n, j2.m, j2.l
    public Intent a(Context context, String str) {
        if (a0.g(str, "android.permission.WRITE_SETTINGS")) {
            return j(context);
        }
        if (a0.g(str, "android.permission.ACCESS_NOTIFICATION_POLICY")) {
            return i(context);
        }
        return a0.g(str, "android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS") ? h(context) : super.a(context, str);
    }

    @Override // j2.p, j2.o, j2.n, j2.m, j2.l
    public boolean b(Activity activity, String str) {
        if (!c.f()) {
            if (a0.g(str, "android.permission.POST_NOTIFICATIONS")) {
                return super.b(activity, str);
            }
            if (a0.g(str, "android.permission.NEARBY_WIFI_DEVICES")) {
                return (a0.e(activity, "android.permission.ACCESS_FINE_LOCATION") || a0.v(activity, "android.permission.ACCESS_FINE_LOCATION")) ? false : true;
            }
            if (a0.g(str, "android.permission.BODY_SENSORS_BACKGROUND")) {
                return (a0.e(activity, "android.permission.BODY_SENSORS") || a0.v(activity, "android.permission.BODY_SENSORS")) ? false : true;
            }
            if (a0.g(str, "android.permission.READ_MEDIA_IMAGES") || a0.g(str, "android.permission.READ_MEDIA_VIDEO") || a0.g(str, "android.permission.READ_MEDIA_AUDIO")) {
                return (a0.e(activity, "android.permission.READ_EXTERNAL_STORAGE") || a0.v(activity, "android.permission.READ_EXTERNAL_STORAGE")) ? false : true;
            }
        }
        if (!c.e()) {
            if (a0.g(str, "android.permission.BLUETOOTH_SCAN")) {
                return (a0.e(activity, "android.permission.ACCESS_FINE_LOCATION") || a0.v(activity, "android.permission.ACCESS_FINE_LOCATION")) ? false : true;
            }
            if (a0.g(str, "android.permission.BLUETOOTH_CONNECT") || a0.g(str, "android.permission.BLUETOOTH_ADVERTISE")) {
                return false;
            }
        }
        if (!c.c()) {
            if (a0.g(str, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                return (a0.e(activity, "android.permission.ACCESS_FINE_LOCATION") || a0.v(activity, "android.permission.ACCESS_FINE_LOCATION")) ? false : true;
            }
            if (a0.g(str, "android.permission.ACTIVITY_RECOGNITION")) {
                return false;
            }
            if (a0.g(str, "android.permission.ACCESS_MEDIA_LOCATION")) {
                return (a0.e(activity, "android.permission.READ_EXTERNAL_STORAGE") || a0.v(activity, "android.permission.READ_EXTERNAL_STORAGE")) ? false : true;
            }
        }
        if (!c.o() && a0.g(str, "android.permission.ACCEPT_HANDOVER")) {
            return false;
        }
        if (!c.n()) {
            if (a0.g(str, "android.permission.ANSWER_PHONE_CALLS")) {
                return false;
            }
            if (a0.g(str, "android.permission.READ_PHONE_NUMBERS")) {
                return (a0.e(activity, "android.permission.READ_PHONE_STATE") || a0.v(activity, "android.permission.READ_PHONE_STATE")) ? false : true;
            }
        }
        if (a0.g(str, "com.android.permission.GET_INSTALLED_APPS") || a0.g(str, "android.permission.POST_NOTIFICATIONS")) {
            return super.b(activity, str);
        }
        if (a0.q(str)) {
            return false;
        }
        return (a0.e(activity, str) || a0.v(activity, str)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0068  */
    /* JADX WARN: Code duplicated, block: B:31:0x006d  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ed A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f7  */
    @Override // j2.p, j2.o, j2.n, j2.m, j2.l
    public boolean c(Context context, String str) {
        String str2;
        if (c.f()) {
            if (!c.e()) {
                if (a0.g(str, "android.permission.BLUETOOTH_SCAN")) {
                    return a0.e(context, "android.permission.ACCESS_FINE_LOCATION");
                }
                if (!a0.g(str, "android.permission.BLUETOOTH_CONNECT") || a0.g(str, "android.permission.BLUETOOTH_ADVERTISE")) {
                    return true;
                }
            }
            if (c.d() && a0.g(str, "android.permission.MANAGE_EXTERNAL_STORAGE")) {
                return a0.e(context, "android.permission.READ_EXTERNAL_STORAGE") && a0.e(context, "android.permission.WRITE_EXTERNAL_STORAGE");
            }
            if (!c.c()) {
                if (a0.g(str, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                    return a0.e(context, "android.permission.ACCESS_FINE_LOCATION");
                }
                if (a0.g(str, "android.permission.ACTIVITY_RECOGNITION")) {
                    return true;
                }
                if (a0.g(str, "android.permission.ACCESS_MEDIA_LOCATION")) {
                    return a0.e(context, "android.permission.READ_EXTERNAL_STORAGE");
                }
            }
            if (c.o() && a0.g(str, "android.permission.ACCEPT_HANDOVER")) {
                return true;
            }
            if (!c.n()) {
                if (a0.g(str, "android.permission.ANSWER_PHONE_CALLS")) {
                    return true;
                }
                str2 = a0.g(str, "android.permission.READ_PHONE_NUMBERS") ? "android.permission.READ_PHONE_STATE" : "android.permission.BODY_SENSORS";
            }
            if (!a0.g(str, "com.android.permission.GET_INSTALLED_APPS") || a0.g(str, "android.permission.POST_NOTIFICATIONS")) {
                return super.c(context, str);
            }
            if (!a0.q(str)) {
                return a0.e(context, str);
            }
            if (a0.g(str, "android.permission.WRITE_SETTINGS")) {
                return m(context);
            }
            if (a0.g(str, "android.permission.ACCESS_NOTIFICATION_POLICY")) {
                return l(context);
            }
            return a0.g(str, "android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS") ? k(context) : super.c(context, str);
        }
        if (a0.g(str, "android.permission.POST_NOTIFICATIONS")) {
            return super.c(context, str);
        }
        if (a0.g(str, "android.permission.NEARBY_WIFI_DEVICES")) {
            return a0.e(context, "android.permission.ACCESS_FINE_LOCATION");
        }
        if (!a0.g(str, "android.permission.BODY_SENSORS_BACKGROUND")) {
            if (a0.g(str, "android.permission.READ_MEDIA_IMAGES") || a0.g(str, "android.permission.READ_MEDIA_VIDEO") || a0.g(str, "android.permission.READ_MEDIA_AUDIO")) {
                return a0.e(context, "android.permission.READ_EXTERNAL_STORAGE");
            }
            if (!c.e()) {
                if (a0.g(str, "android.permission.BLUETOOTH_SCAN")) {
                    return a0.e(context, "android.permission.ACCESS_FINE_LOCATION");
                }
                if (!a0.g(str, "android.permission.BLUETOOTH_CONNECT")) {
                }
                return true;
            }
            if (c.d()) {
            }
            if (!c.c()) {
                if (a0.g(str, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                    return a0.e(context, "android.permission.ACCESS_FINE_LOCATION");
                }
                if (a0.g(str, "android.permission.ACTIVITY_RECOGNITION")) {
                    return true;
                }
                if (a0.g(str, "android.permission.ACCESS_MEDIA_LOCATION")) {
                    return a0.e(context, "android.permission.READ_EXTERNAL_STORAGE");
                }
            }
            if (c.o()) {
            }
            if (!c.n()) {
                if (a0.g(str, "android.permission.ANSWER_PHONE_CALLS")) {
                    return true;
                }
                if (a0.g(str, "android.permission.READ_PHONE_NUMBERS")) {
                }
            }
            if (a0.g(str, "com.android.permission.GET_INSTALLED_APPS")) {
            }
            return super.c(context, str);
        }
        return a0.e(context, str2);
    }
}
