package androidx.appcompat.app;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static g f496d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f499c;

    g() {
    }

    static g b() {
        if (f496d == null) {
            f496d = new g();
        }
        return f496d;
    }

    public void a(long j4, double d5, double d6) {
        float f4 = (j4 - 946728000000L) / 8.64E7f;
        float f5 = (0.01720197f * f4) + 6.24006f;
        double d7 = f5;
        double dSin = (Math.sin(d7) * 0.03341960161924362d) + d7 + (Math.sin(2.0f * f5) * 3.4906598739326E-4d) + (Math.sin(f5 * 3.0f) * 5.236000106378924E-6d) + 1.796593063d + 3.141592653589793d;
        double d8 = (-d6) / 360.0d;
        double dRound = ((double) (Math.round(((double) (f4 - 9.0E-4f)) - d8) + 9.0E-4f)) + d8 + (Math.sin(d7) * 0.0053d) + (Math.sin(2.0d * dSin) * (-0.0069d));
        double dAsin = Math.asin(Math.sin(dSin) * Math.sin(0.4092797040939331d));
        double d9 = 0.01745329238474369d * d5;
        double dSin2 = (Math.sin(-0.10471975803375244d) - (Math.sin(d9) * Math.sin(dAsin))) / (Math.cos(d9) * Math.cos(dAsin));
        if (dSin2 >= 1.0d) {
            this.f499c = 1;
        } else {
            if (dSin2 > -1.0d) {
                double dAcos = (float) (Math.acos(dSin2) / 6.283185307179586d);
                this.f497a = Math.round((dRound + dAcos) * 8.64E7d) + 946728000000L;
                long jRound = Math.round((dRound - dAcos) * 8.64E7d) + 946728000000L;
                this.f498b = jRound;
                if (jRound >= j4 || this.f497a <= j4) {
                    this.f499c = 1;
                    return;
                } else {
                    this.f499c = 0;
                    return;
                }
            }
            this.f499c = 0;
        }
        this.f497a = -1L;
        this.f498b = -1L;
    }
}
