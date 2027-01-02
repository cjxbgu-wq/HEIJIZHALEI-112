package h1;

import g1.g;
import g1.u;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class c implements u {
    private static n1.b b(String str, g1.a aVar, int i4, int i5, Charset charset, int i6, int i7) {
        if (aVar == g1.a.AZTEC) {
            return c(k1.c.d(str.getBytes(charset), i6, i7), i4, i5);
        }
        throw new IllegalArgumentException("Can only encode AZTEC, but got ".concat(String.valueOf(aVar)));
    }

    private static n1.b c(k1.a aVar, int i4, int i5) {
        n1.b bVarA = aVar.a();
        if (bVarA == null) {
            throw new IllegalStateException();
        }
        int iL = bVarA.l();
        int iH = bVarA.h();
        int iMax = Math.max(i4, iL);
        int iMax2 = Math.max(i5, iH);
        int iMin = Math.min(iMax / iL, iMax2 / iH);
        int i6 = (iMax - (iL * iMin)) / 2;
        int i7 = (iMax2 - (iH * iMin)) / 2;
        n1.b bVar = new n1.b(iMax, iMax2);
        int i8 = 0;
        while (i8 < iH) {
            int i9 = 0;
            int i10 = i6;
            while (i9 < iL) {
                if (bVarA.e(i9, i8)) {
                    bVar.o(i10, i7, iMin, iMin);
                }
                i9++;
                i10 += iMin;
            }
            i8++;
            i7 += iMin;
        }
        return bVar;
    }

    @Override // g1.u
    public n1.b a(String str, g1.a aVar, int i4, int i5, Map<g, ?> map) {
        Charset charsetForName = StandardCharsets.ISO_8859_1;
        int i6 = 33;
        int i7 = 0;
        if (map != null) {
            g gVar = g.CHARACTER_SET;
            if (map.containsKey(gVar)) {
                charsetForName = Charset.forName(map.get(gVar).toString());
            }
            g gVar2 = g.ERROR_CORRECTION;
            i6 = map.containsKey(gVar2) ? Integer.parseInt(map.get(gVar2).toString()) : 33;
            g gVar3 = g.AZTEC_LAYERS;
            if (map.containsKey(gVar3)) {
                i7 = Integer.parseInt(map.get(gVar3).toString());
            }
        }
        return b(str, aVar, i4, i5, charsetForName, i6, i7);
    }
}
