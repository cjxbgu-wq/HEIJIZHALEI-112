package z1;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class p extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6679c;

    p(int i4, int i5, int i6) throws g1.h {
        super(i4);
        if (i5 < 0 || i5 > 10 || i6 < 0 || i6 > 10) {
            throw g1.h.a();
        }
        this.f6678b = i5;
        this.f6679c = i6;
    }

    int b() {
        return this.f6678b;
    }

    int c() {
        return this.f6679c;
    }

    boolean d() {
        return this.f6678b == 10;
    }

    boolean e() {
        return this.f6679c == 10;
    }
}
