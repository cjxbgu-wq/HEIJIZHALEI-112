package j2;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class e0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static e f4218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Boolean f4219f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<String> f4220a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f4221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f4222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Boolean f4223d;

    static class a implements e {
        a() {
        }
    }

    private e0(Context context) {
        this.f4221b = context;
    }

    public static e a() {
        if (f4218e == null) {
            f4218e = new a();
        }
        return f4218e;
    }

    private boolean b(Context context) {
        if (this.f4223d == null) {
            if (f4219f == null) {
                f4219f = Boolean.valueOf(a0.o(context));
            }
            this.f4223d = f4219f;
        }
        return this.f4223d.booleanValue();
    }

    public static e0 f(Context context) {
        return new e0(context);
    }

    public static e0 g(Fragment fragment) {
        return f(fragment.i());
    }

    public e0 c(List<String> list) {
        if (list != null && !list.isEmpty()) {
            for (String str : list) {
                if (!a0.f(this.f4220a, str)) {
                    this.f4220a.add(str);
                }
            }
        }
        return this;
    }

    public e0 d(String... strArr) {
        return c(a0.b(strArr));
    }

    public void e(h hVar) {
        if (this.f4221b == null) {
            return;
        }
        if (this.f4222c == null) {
            this.f4222c = a();
        }
        Context context = this.f4221b;
        e eVar = this.f4222c;
        ArrayList arrayList = new ArrayList(this.f4220a);
        boolean zB = b(context);
        Activity activityH = a0.h(context);
        if (k.a(activityH, zB) && k.j(arrayList, zB)) {
            if (zB) {
                j2.a aVarJ = a0.j(context);
                k.g(context, arrayList);
                k.l(context, arrayList, aVarJ);
                k.b(arrayList);
                k.c(arrayList);
                k.k(activityH, arrayList, aVarJ);
                k.i(arrayList, aVarJ);
                k.h(arrayList, aVarJ);
                k.m(context, arrayList);
                k.f(context, arrayList, aVarJ);
            }
            k.n(arrayList);
            if (!j.f(context, arrayList)) {
                eVar.d(activityH, arrayList, hVar);
            } else if (hVar != null) {
                eVar.c(activityH, arrayList, arrayList, true, hVar);
                eVar.a(activityH, arrayList, true, hVar);
            }
        }
    }
}
