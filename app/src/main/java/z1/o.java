package z1;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class o extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f6677d;

    o(int i4, String str) {
        super(i4);
        this.f6675b = str;
        this.f6677d = false;
        this.f6676c = 0;
    }

    o(int i4, String str, int i5) {
        super(i4);
        this.f6677d = true;
        this.f6676c = i5;
        this.f6675b = str;
    }

    String b() {
        return this.f6675b;
    }

    int c() {
        return this.f6676c;
    }

    boolean d() {
        return this.f6677d;
    }
}
