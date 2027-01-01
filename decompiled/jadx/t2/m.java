package t2;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class m extends s2.b.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static m f5978d = new m();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static m f5979e = new m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    List<String> f5980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    List<String> f5981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f5982c = -1;

    m() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(s2.b.f fVar) {
        fVar.a(this);
    }

    @Override // s2.b.e
    public int a() {
        return this.f5982c;
    }

    @Override // s2.b.e
    public List<String> b() {
        List<String> list = this.f5981b;
        return list == null ? Collections.emptyList() : list;
    }

    @Override // s2.b.e
    public List<String> c() {
        List<String> list = this.f5980a;
        return list == null ? Collections.emptyList() : list;
    }

    void e(Executor executor, final s2.b.f fVar) {
        if (fVar != null) {
            if (executor == null) {
                fVar.a(this);
            } else {
                executor.execute(new Runnable() { // from class: t2.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f5976b.f(fVar);
                    }
                });
            }
        }
    }
}
