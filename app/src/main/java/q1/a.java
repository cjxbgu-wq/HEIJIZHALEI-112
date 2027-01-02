package q1;

import g1.c;
import g1.e;
import g1.m;
import g1.o;
import g1.q;
import g1.r;
import g1.s;
import java.util.List;
import java.util.Map;
import n1.g;
import r1.d;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class a implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final s[] f5533b = new s[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f5534a = new d();

    private static n1.b d(n1.b bVar) throws m {
        int[] iArrK = bVar.k();
        int[] iArrF = bVar.f();
        if (iArrK == null || iArrF == null) {
            throw m.a();
        }
        int iE = e(iArrK, bVar);
        int i4 = iArrK[1];
        int i5 = iArrF[1];
        int i6 = iArrK[0];
        int i7 = ((iArrF[0] - i6) + 1) / iE;
        int i8 = ((i5 - i4) + 1) / iE;
        if (i7 <= 0 || i8 <= 0) {
            throw m.a();
        }
        int i9 = iE / 2;
        int i10 = i4 + i9;
        int i11 = i6 + i9;
        n1.b bVar2 = new n1.b(i7, i8);
        for (int i12 = 0; i12 < i8; i12++) {
            int i13 = (i12 * iE) + i10;
            for (int i14 = 0; i14 < i7; i14++) {
                if (bVar.e((i14 * iE) + i11, i13)) {
                    bVar2.n(i14, i12);
                }
            }
        }
        return bVar2;
    }

    private static int e(int[] iArr, n1.b bVar) throws m {
        int iL = bVar.l();
        int i4 = iArr[0];
        int i5 = iArr[1];
        while (i4 < iL && bVar.e(i4, i5)) {
            i4++;
        }
        if (i4 == iL) {
            throw m.a();
        }
        int i6 = i4 - iArr[0];
        if (i6 != 0) {
            return i6;
        }
        throw m.a();
    }

    @Override // g1.o
    public q a(c cVar, Map<e, ?> map) throws m, g1.d {
        s[] sVarArrB;
        n1.e eVarB;
        if (map == null || !map.containsKey(e.PURE_BARCODE)) {
            g gVarB = new s1.a(cVar.a()).b();
            n1.e eVarB2 = this.f5534a.b(gVarB.a());
            sVarArrB = gVarB.b();
            eVarB = eVarB2;
        } else {
            eVarB = this.f5534a.b(d(cVar.a()));
            sVarArrB = f5533b;
        }
        q qVar = new q(eVarB.h(), eVarB.e(), sVarArrB, g1.a.DATA_MATRIX);
        List<byte[]> listA = eVarB.a();
        if (listA != null) {
            qVar.h(r.BYTE_SEGMENTS, listA);
        }
        String strB = eVarB.b();
        if (strB != null) {
            qVar.h(r.ERROR_CORRECTION_LEVEL, strB);
        }
        return qVar;
    }

    @Override // g1.o
    public q b(c cVar) {
        return a(cVar, null);
    }

    @Override // g1.o
    public void c() {
    }
}
