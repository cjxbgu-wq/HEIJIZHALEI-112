package u1;

import g1.d;
import g1.e;
import g1.h;
import g1.m;
import g1.o;
import g1.q;
import g1.r;
import g1.s;
import java.util.Map;
import n1.b;
import v1.c;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class a implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final s[] f6215b = new s[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f6216a = new c();

    private static b d(b bVar) throws m {
        int[] iArrG = bVar.g();
        if (iArrG == null) {
            throw m.a();
        }
        int i4 = iArrG[0];
        int i5 = iArrG[1];
        int i6 = iArrG[2];
        int i7 = iArrG[3];
        b bVar2 = new b(30, 33);
        for (int i8 = 0; i8 < 33; i8++) {
            int i9 = (((i8 * i7) + (i7 / 2)) / 33) + i5;
            for (int i10 = 0; i10 < 30; i10++) {
                if (bVar.e(((((i10 * i6) + (i6 / 2)) + (((i8 & 1) * i6) / 2)) / 30) + i4, i9)) {
                    bVar2.n(i10, i8);
                }
            }
        }
        return bVar2;
    }

    @Override // g1.o
    public q a(g1.c cVar, Map<e, ?> map) throws m, h, d {
        n1.e eVarB = this.f6216a.b(d(cVar.a()), map);
        q qVar = new q(eVarB.h(), eVarB.e(), f6215b, g1.a.MAXICODE);
        String strB = eVarB.b();
        if (strB != null) {
            qVar.h(r.ERROR_CORRECTION_LEVEL, strB);
        }
        return qVar;
    }

    @Override // g1.o
    public q b(g1.c cVar) {
        return a(cVar, null);
    }

    @Override // g1.o
    public void c() {
    }
}
