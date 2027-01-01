package j2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l f4224a;

    static {
        l nVar;
        if (c.f()) {
            nVar = new w();
        } else if (c.e()) {
            nVar = new v();
        } else if (c.d()) {
            nVar = new u();
        } else if (c.c()) {
            nVar = new t();
        } else if (c.o()) {
            nVar = new s();
        } else if (c.n()) {
            nVar = new r();
        } else if (c.l()) {
            nVar = new q();
        } else if (c.j()) {
            nVar = new p();
        } else if (c.i()) {
            nVar = new o();
        } else {
            nVar = c.h() ? new n() : new m();
        }
        f4224a = nVar;
    }

    static boolean a(List<String> list) {
        if (list != null && !list.isEmpty()) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (i(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    static List<String> b(List<String> list, int[] iArr) {
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < iArr.length; i4++) {
            if (iArr[i4] == -1) {
                arrayList.add(list.get(i4));
            }
        }
        return arrayList;
    }

    static List<String> c(List<String> list, int[] iArr) {
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < iArr.length; i4++) {
            if (iArr[i4] == 0) {
                arrayList.add(list.get(i4));
            }
        }
        return arrayList;
    }

    static Intent d(Context context, String str) {
        return f4224a.a(context, str);
    }

    static boolean e(Context context, String str) {
        return f4224a.c(context, str);
    }

    static boolean f(Context context, List<String> list) {
        if (list.isEmpty()) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (!e(context, it.next())) {
                return false;
            }
        }
        return true;
    }

    static boolean g(Activity activity, String str) {
        return f4224a.b(activity, str);
    }

    static boolean h(Activity activity, List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (g(activity, it.next())) {
                return true;
            }
        }
        return false;
    }

    static boolean i(String str) {
        return a0.q(str);
    }
}
