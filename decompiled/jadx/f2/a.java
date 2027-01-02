package f2;

import g1.c;
import g1.d;
import g1.h;
import g1.m;
import g1.o;
import g1.q;
import g1.r;
import g1.s;
import g2.e;
import g2.i;
import java.util.List;
import java.util.Map;
import n1.g;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class a implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final s[] f3722b = new s[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f3723a = new e();

    private static n1.b d(n1.b bVar) throws m {
        int[] iArrK = bVar.k();
        int[] iArrF = bVar.f();
        if (iArrK == null || iArrF == null) {
            throw m.a();
        }
        float fE = e(iArrK, bVar);
        int i4 = iArrK[1];
        int i5 = iArrF[1];
        int i6 = iArrK[0];
        int i7 = iArrF[0];
        if (i6 >= i7 || i4 >= i5) {
            throw m.a();
        }
        int i8 = i5 - i4;
        if (i8 != i7 - i6 && (i7 = i6 + i8) >= bVar.l()) {
            throw m.a();
        }
        int iRound = Math.round(((i7 - i6) + 1) / fE);
        int iRound2 = Math.round((i8 + 1) / fE);
        if (iRound <= 0 || iRound2 <= 0) {
            throw m.a();
        }
        if (iRound2 != iRound) {
            throw m.a();
        }
        int i9 = (int) (fE / 2.0f);
        int i10 = i4 + i9;
        int i11 = i6 + i9;
        int i12 = (((int) ((iRound - 1) * fE)) + i11) - i7;
        if (i12 > 0) {
            if (i12 > i9) {
                throw m.a();
            }
            i11 -= i12;
        }
        int i13 = (((int) ((iRound2 - 1) * fE)) + i10) - i5;
        if (i13 > 0) {
            if (i13 > i9) {
                throw m.a();
            }
            i10 -= i13;
        }
        n1.b bVar2 = new n1.b(iRound, iRound2);
        for (int i14 = 0; i14 < iRound2; i14++) {
            int i15 = ((int) (i14 * fE)) + i10;
            for (int i16 = 0; i16 < iRound; i16++) {
                if (bVar.e(((int) (i16 * fE)) + i11, i15)) {
                    bVar2.n(i16, i14);
                }
            }
        }
        return bVar2;
    }

    private static float e(int[] iArr, n1.b bVar) throws m {
        int iH = bVar.h();
        int iL = bVar.l();
        int i4 = iArr[0];
        boolean z4 = true;
        int i5 = iArr[1];
        int i6 = 0;
        while (i4 < iL && i5 < iH) {
            if (z4 != bVar.e(i4, i5)) {
                i6++;
                if (i6 == 5) {
                    break;
                }
                z4 = !z4;
            }
            i4++;
            i5++;
        }
        if (i4 == iL || i5 == iH) {
            throw m.a();
        }
        return (i4 - iArr[0]) / 7.0f;
    }

    @Override // g1.o
    public final q a(c cVar, Map<g1.e, ?> map) throws m, h, d {
        s[] sVarArrB;
        n1.e eVarC;
        if (map == null || !map.containsKey(g1.e.PURE_BARCODE)) {
            g gVarE = new h2.c(cVar.a()).e(map);
            n1.e eVarC2 = this.f3723a.c(gVarE.a(), map);
            sVarArrB = gVarE.b();
            eVarC = eVarC2;
        } else {
            eVarC = this.f3723a.c(d(cVar.a()), map);
            sVarArrB = f3722b;
        }
        if (eVarC.d() instanceof i) {
            ((i) eVarC.d()).a(sVarArrB);
        }
        q qVar = new q(eVarC.h(), eVarC.e(), sVarArrB, g1.a.QR_CODE);
        List<byte[]> listA = eVarC.a();
        if (listA != null) {
            qVar.h(r.BYTE_SEGMENTS, listA);
        }
        String strB = eVarC.b();
        if (strB != null) {
            qVar.h(r.ERROR_CORRECTION_LEVEL, strB);
        }
        if (eVarC.i()) {
            qVar.h(r.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(eVarC.g()));
            qVar.h(r.STRUCTURED_APPEND_PARITY, Integer.valueOf(eVarC.f()));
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
