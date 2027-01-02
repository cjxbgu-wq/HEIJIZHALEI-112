package c4;

import b4.g0;
import b4.l;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class f extends l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f2464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f2465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f2466e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g0 g0Var, long j4, boolean z4) {
        super(g0Var);
        e3.f.e(g0Var, "delegate");
        this.f2464c = j4;
        this.f2465d = z4;
    }

    private final void I(b4.d dVar, long j4) throws EOFException {
        b4.d dVar2 = new b4.d();
        dVar2.j0(dVar);
        dVar.F(dVar2, j4);
        dVar2.I();
    }

    @Override // b4.l, b4.g0
    public long u(b4.d dVar, long j4) throws IOException {
        e3.f.e(dVar, "sink");
        long j5 = this.f2466e;
        long j6 = this.f2464c;
        if (j5 > j6) {
            j4 = 0;
        } else if (this.f2465d) {
            long j7 = j6 - j5;
            if (j7 == 0) {
                return -1L;
            }
            j4 = Math.min(j4, j7);
        }
        long jU = super.u(dVar, j4);
        if (jU != -1) {
            this.f2466e += jU;
        }
        long j8 = this.f2466e;
        long j9 = this.f2464c;
        if ((j8 >= j9 || jU != -1) && j8 <= j9) {
            return jU;
        }
        if (jU > 0 && j8 > j9) {
            I(dVar, dVar.c0() - (this.f2466e - this.f2464c));
        }
        throw new IOException("expected " + this.f2464c + " bytes but got " + this.f2466e);
    }
}
