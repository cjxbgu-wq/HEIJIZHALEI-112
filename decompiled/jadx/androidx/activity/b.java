package androidx.activity;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CopyOnWriteArrayList<a> f335b = new CopyOnWriteArrayList<>();

    public b(boolean z4) {
        this.f334a = z4;
    }

    void a(a aVar) {
        this.f335b.add(aVar);
    }

    public abstract void b();

    public final boolean c() {
        return this.f334a;
    }

    public final void d() {
        Iterator<a> it = this.f335b.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
    }

    void e(a aVar) {
        this.f335b.remove(aVar);
    }

    public final void f(boolean z4) {
        this.f334a = z4;
    }
}
