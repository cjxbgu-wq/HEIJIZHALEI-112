package f2;

import g1.g;
import g1.u;
import i2.c;
import i2.f;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class b implements u {
    private static n1.b b(f fVar, int i4, int i5, int i6) {
        i2.b bVarA = fVar.a();
        if (bVarA == null) {
            throw new IllegalStateException();
        }
        int iE = bVarA.e();
        int iD = bVarA.d();
        int i7 = i6 << 1;
        int i8 = iE + i7;
        int i9 = i7 + iD;
        int iMax = Math.max(i4, i8);
        int iMax2 = Math.max(i5, i9);
        int iMin = Math.min(iMax / i8, iMax2 / i9);
        int i10 = (iMax - (iE * iMin)) / 2;
        int i11 = (iMax2 - (iD * iMin)) / 2;
        n1.b bVar = new n1.b(iMax, iMax2);
        int i12 = 0;
        while (i12 < iD) {
            int i13 = 0;
            int i14 = i10;
            while (i13 < iE) {
                if (bVarA.b(i13, i12) == 1) {
                    bVar.o(i14, i11, iMin, iMin);
                }
                i13++;
                i14 += iMin;
            }
            i12++;
            i11 += iMin;
        }
        return bVar;
    }

    @Override // g1.u
    public n1.b a(String str, g1.a aVar, int i4, int i5, Map<g, ?> map) {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (aVar != g1.a.QR_CODE) {
            throw new IllegalArgumentException("Can only encode QR_CODE, but got ".concat(String.valueOf(aVar)));
        }
        if (i4 < 0 || i5 < 0) {
            throw new IllegalArgumentException("Requested dimensions are too small: " + i4 + 'x' + i5);
        }
        g2.f fVarValueOf = g2.f.L;
        int i6 = 4;
        if (map != null) {
            g gVar = g.ERROR_CORRECTION;
            if (map.containsKey(gVar)) {
                fVarValueOf = g2.f.valueOf(map.get(gVar).toString());
            }
            g gVar2 = g.MARGIN;
            if (map.containsKey(gVar2)) {
                i6 = Integer.parseInt(map.get(gVar2).toString());
            }
        }
        return b(c.n(str, fVarValueOf, map), i4, i5, i6);
    }
}
