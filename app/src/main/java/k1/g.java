package k1;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
abstract class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final g f4392b = new e(null, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f4393a;

    g(g gVar) {
        this.f4393a = gVar;
    }

    final g a(int i4, int i5) {
        return new e(this, i4, i5);
    }

    final g b(int i4, int i5) {
        return new b(this, i4, i5);
    }

    abstract void c(n1.a aVar, byte[] bArr);

    final g d() {
        return this.f4393a;
    }
}
