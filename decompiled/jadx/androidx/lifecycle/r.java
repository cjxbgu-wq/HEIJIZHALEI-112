package androidx.lifecycle;

import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<String, p> f1732a = new HashMap<>();

    public final void a() {
        Iterator<p> it = this.f1732a.values().iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.f1732a.clear();
    }

    final p b(String str) {
        return this.f1732a.get(str);
    }

    final void c(String str, p pVar) {
        p pVarPut = this.f1732a.put(str, pVar);
        if (pVarPut != null) {
            pVarPut.c();
        }
    }
}
