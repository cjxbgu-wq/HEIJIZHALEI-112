package w1;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f6403c = {1, 1, 2};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f6404a = new v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w f6405b = new w();

    x() {
    }

    g1.q a(int i4, n1.a aVar, int i5) {
        int[] iArrO = y.o(aVar, i5, false, f6403c);
        try {
            return this.f6405b.b(i4, aVar, iArrO);
        } catch (g1.p unused) {
            return this.f6404a.b(i4, aVar, iArrO);
        }
    }
}
