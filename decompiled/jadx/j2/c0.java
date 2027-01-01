package j2;

import android.app.Fragment;
import android.content.Intent;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class c0 {

    private interface b {
        void a(Intent intent, int i4);
    }

    private static class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Fragment f4217a;

        private c(Fragment fragment) {
            this.f4217a = fragment;
        }

        @Override // j2.c0.b
        public void a(Intent intent, int i4) {
            this.f4217a.startActivityForResult(intent, i4);
        }
    }

    static Intent a(Intent intent, Intent intent2) {
        if (intent == null && intent2 != null) {
            return intent2;
        }
        if (intent2 == null) {
            return intent;
        }
        b(intent).putExtra("sub_intent_key", intent2);
        return intent;
    }

    static Intent b(Intent intent) {
        Intent intentC = c(intent);
        return intentC != null ? b(intentC) : intent;
    }

    static Intent c(Intent intent) {
        return (Intent) (j2.c.f() ? intent.getParcelableExtra("sub_intent_key", Intent.class) : intent.getParcelableExtra("sub_intent_key"));
    }

    static boolean d(Fragment fragment, Intent intent, int i4) {
        return e(new c(fragment), intent, i4);
    }

    static boolean e(b bVar, Intent intent, int i4) {
        try {
            bVar.a(intent, i4);
            return true;
        } catch (Exception e4) {
            e4.printStackTrace();
            Intent intentC = c(intent);
            if (intentC == null) {
                return false;
            }
            return e(bVar, intentC, i4);
        }
    }
}
