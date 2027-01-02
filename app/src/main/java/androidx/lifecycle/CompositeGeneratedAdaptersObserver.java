package androidx.lifecycle;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class CompositeGeneratedAdaptersObserver implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c[] f1674a;

    CompositeGeneratedAdaptersObserver(c[] cVarArr) {
        this.f1674a = cVarArr;
    }

    @Override // androidx.lifecycle.e
    public void d(g gVar, d.a aVar) {
        k kVar = new k();
        for (c cVar : this.f1674a) {
            cVar.a(gVar, aVar, false, kVar);
        }
        for (c cVar2 : this.f1674a) {
            cVar2.a(gVar, aVar, true, kVar);
        }
    }
}
