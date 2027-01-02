package z1;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6668a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f6669b = a.NUMERIC;

    private enum a {
        NUMERIC,
        ALPHA,
        ISO_IEC_646
    }

    m() {
    }

    int a() {
        return this.f6668a;
    }

    void b(int i4) {
        this.f6668a += i4;
    }

    boolean c() {
        return this.f6669b == a.ALPHA;
    }

    boolean d() {
        return this.f6669b == a.ISO_IEC_646;
    }

    void e() {
        this.f6669b = a.ALPHA;
    }

    void f() {
        this.f6669b = a.ISO_IEC_646;
    }

    void g() {
        this.f6669b = a.NUMERIC;
    }

    void h(int i4) {
        this.f6668a = i4;
    }
}
