package b2;

import java.util.Formatter;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f2282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g[] f2283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f2284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f2285d;

    f(a aVar, c cVar) {
        this.f2282a = aVar;
        int iA = aVar.a();
        this.f2285d = iA;
        this.f2284c = cVar;
        this.f2283b = new g[iA + 2];
    }

    private void a(g gVar) {
        if (gVar != null) {
            ((h) gVar).g(this.f2282a);
        }
    }

    private static boolean b(d dVar, d dVar2) {
        if (dVar2 == null || !dVar2.g() || dVar2.a() != dVar.a()) {
            return false;
        }
        dVar.i(dVar2.c());
        return true;
    }

    private static int c(int i4, int i5, d dVar) {
        if (dVar == null || dVar.g()) {
            return i5;
        }
        if (!dVar.h(i4)) {
            return i5 + 1;
        }
        dVar.i(i4);
        return 0;
    }

    private int d() {
        int iF = f();
        if (iF == 0) {
            return 0;
        }
        for (int i4 = 1; i4 < this.f2285d + 1; i4++) {
            d[] dVarArrD = this.f2283b[i4].d();
            for (int i5 = 0; i5 < dVarArrD.length; i5++) {
                if (dVarArrD[i5] != null && !dVarArrD[i5].g()) {
                    e(i4, i5, dVarArrD);
                }
            }
        }
        return iF;
    }

    private void e(int i4, int i5, d[] dVarArr) {
        d dVar = dVarArr[i5];
        d[] dVarArrD = this.f2283b[i4 - 1].d();
        g[] gVarArr = this.f2283b;
        int i6 = i4 + 1;
        d[] dVarArrD2 = gVarArr[i6] != null ? gVarArr[i6].d() : dVarArrD;
        d[] dVarArr2 = new d[14];
        dVarArr2[2] = dVarArrD[i5];
        dVarArr2[3] = dVarArrD2[i5];
        if (i5 > 0) {
            int i7 = i5 - 1;
            dVarArr2[0] = dVarArr[i7];
            dVarArr2[4] = dVarArrD[i7];
            dVarArr2[5] = dVarArrD2[i7];
        }
        if (i5 > 1) {
            int i8 = i5 - 2;
            dVarArr2[8] = dVarArr[i8];
            dVarArr2[10] = dVarArrD[i8];
            dVarArr2[11] = dVarArrD2[i8];
        }
        if (i5 < dVarArr.length - 1) {
            int i9 = i5 + 1;
            dVarArr2[1] = dVarArr[i9];
            dVarArr2[6] = dVarArrD[i9];
            dVarArr2[7] = dVarArrD2[i9];
        }
        if (i5 < dVarArr.length - 2) {
            int i10 = i5 + 2;
            dVarArr2[9] = dVarArr[i10];
            dVarArr2[12] = dVarArrD[i10];
            dVarArr2[13] = dVarArrD2[i10];
        }
        for (int i11 = 0; i11 < 14 && !b(dVar, dVarArr2[i11]); i11++) {
        }
    }

    private int f() {
        g();
        return h() + i();
    }

    private void g() {
        g[] gVarArr = this.f2283b;
        if (gVarArr[0] == null || gVarArr[this.f2285d + 1] == null) {
            return;
        }
        d[] dVarArrD = gVarArr[0].d();
        d[] dVarArrD2 = this.f2283b[this.f2285d + 1].d();
        for (int i4 = 0; i4 < dVarArrD.length; i4++) {
            if (dVarArrD[i4] != null && dVarArrD2[i4] != null && dVarArrD[i4].c() == dVarArrD2[i4].c()) {
                for (int i5 = 1; i5 <= this.f2285d; i5++) {
                    d dVar = this.f2283b[i5].d()[i4];
                    if (dVar != null) {
                        dVar.i(dVarArrD[i4].c());
                        if (!dVar.g()) {
                            this.f2283b[i5].d()[i4] = null;
                        }
                    }
                }
            }
        }
    }

    private int h() {
        g[] gVarArr = this.f2283b;
        if (gVarArr[0] == null) {
            return 0;
        }
        d[] dVarArrD = gVarArr[0].d();
        int i4 = 0;
        for (int i5 = 0; i5 < dVarArrD.length; i5++) {
            if (dVarArrD[i5] != null) {
                int iC = dVarArrD[i5].c();
                int iC2 = 0;
                for (int i6 = 1; i6 < this.f2285d + 1 && iC2 < 2; i6++) {
                    d dVar = this.f2283b[i6].d()[i5];
                    if (dVar != null) {
                        iC2 = c(iC, iC2, dVar);
                        if (!dVar.g()) {
                            i4++;
                        }
                    }
                }
            }
        }
        return i4;
    }

    private int i() {
        g[] gVarArr = this.f2283b;
        int i4 = this.f2285d;
        if (gVarArr[i4 + 1] == null) {
            return 0;
        }
        d[] dVarArrD = gVarArr[i4 + 1].d();
        int i5 = 0;
        for (int i6 = 0; i6 < dVarArrD.length; i6++) {
            if (dVarArrD[i6] != null) {
                int iC = dVarArrD[i6].c();
                int iC2 = 0;
                for (int i7 = this.f2285d + 1; i7 > 0 && iC2 < 2; i7--) {
                    d dVar = this.f2283b[i7].d()[i6];
                    if (dVar != null) {
                        iC2 = c(iC, iC2, dVar);
                        if (!dVar.g()) {
                            i5++;
                        }
                    }
                }
            }
        }
        return i5;
    }

    int j() {
        return this.f2285d;
    }

    int k() {
        return this.f2282a.b();
    }

    int l() {
        return this.f2282a.c();
    }

    c m() {
        return this.f2284c;
    }

    g n(int i4) {
        return this.f2283b[i4];
    }

    g[] o() {
        a(this.f2283b[0]);
        a(this.f2283b[this.f2285d + 1]);
        int i4 = 928;
        while (true) {
            int iD = d();
            if (iD <= 0 || iD >= i4) {
                break;
            }
            i4 = iD;
        }
        return this.f2283b;
    }

    void p(c cVar) {
        this.f2284c = cVar;
    }

    void q(int i4, g gVar) {
        this.f2283b[i4] = gVar;
    }

    public String toString() {
        g[] gVarArr = this.f2283b;
        g gVar = gVarArr[0];
        if (gVar == null) {
            gVar = gVarArr[this.f2285d + 1];
        }
        Formatter formatter = new Formatter();
        for (int i4 = 0; i4 < gVar.d().length; i4++) {
            try {
                formatter.format("CW %3d:", Integer.valueOf(i4));
                for (int i5 = 0; i5 < this.f2285d + 2; i5++) {
                    g[] gVarArr2 = this.f2283b;
                    if (gVarArr2[i5] == null) {
                        formatter.format("    |   ", new Object[0]);
                    } else {
                        d dVar = gVarArr2[i5].d()[i4];
                        if (dVar == null) {
                            formatter.format("    |   ", new Object[0]);
                        } else {
                            formatter.format(" %3d|%3d", Integer.valueOf(dVar.c()), Integer.valueOf(dVar.e()));
                        }
                    }
                }
                formatter.format("%n", new Object[0]);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        formatter.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        }
        String string = formatter.toString();
        formatter.close();
        return string;
    }
}
