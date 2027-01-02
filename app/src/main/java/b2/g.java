package b2;

import java.util.Formatter;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f2286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d[] f2287b;

    g(c cVar) {
        this.f2286a = new c(cVar);
        this.f2287b = new d[(cVar.e() - cVar.g()) + 1];
    }

    final c a() {
        return this.f2286a;
    }

    final d b(int i4) {
        return this.f2287b[e(i4)];
    }

    final d c(int i4) {
        d dVar;
        d dVar2;
        d dVarB = b(i4);
        if (dVarB != null) {
            return dVarB;
        }
        for (int i5 = 1; i5 < 5; i5++) {
            int iE = e(i4) - i5;
            if (iE >= 0 && (dVar2 = this.f2287b[iE]) != null) {
                return dVar2;
            }
            int iE2 = e(i4) + i5;
            d[] dVarArr = this.f2287b;
            if (iE2 < dVarArr.length && (dVar = dVarArr[iE2]) != null) {
                return dVar;
            }
        }
        return null;
    }

    final d[] d() {
        return this.f2287b;
    }

    final int e(int i4) {
        return i4 - this.f2286a.g();
    }

    final void f(int i4, d dVar) {
        this.f2287b[e(i4)] = dVar;
    }

    public String toString() {
        Formatter formatter = new Formatter();
        try {
            int i4 = 0;
            for (d dVar : this.f2287b) {
                if (dVar == null) {
                    formatter.format("%3d:    |   %n", Integer.valueOf(i4));
                    i4++;
                } else {
                    formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i4), Integer.valueOf(dVar.c()), Integer.valueOf(dVar.e()));
                    i4++;
                }
            }
            String string = formatter.toString();
            formatter.close();
            return string;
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
}
