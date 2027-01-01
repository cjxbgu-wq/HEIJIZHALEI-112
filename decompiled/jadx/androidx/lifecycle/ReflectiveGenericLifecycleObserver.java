package androidx.lifecycle;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class ReflectiveGenericLifecycleObserver implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f1696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a.C0012a f1697b;

    ReflectiveGenericLifecycleObserver(Object obj) {
        this.f1696a = obj;
        this.f1697b = a.f1699c.c(obj.getClass());
    }

    @Override // androidx.lifecycle.e
    public void d(g gVar, d.a aVar) {
        this.f1697b.a(gVar, aVar, this.f1696a);
    }
}
