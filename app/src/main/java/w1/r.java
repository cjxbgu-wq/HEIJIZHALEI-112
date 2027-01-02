package w1;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

public abstract class r implements g1.o {
    private g1.q e(g1.c cVar, Map<g1.e, ?> map) throws g1.m {
        int width = cVar.d();
        int height = cVar.c();
        n1.a row = new n1.a(width);
        Map<g1.e, ?> hints = map;
        boolean tryHarder = hints != null && hints.containsKey(g1.e.TRY_HARDER);
        int rowStep = Math.max(1, height >> (tryHarder ? 8 : 5));
        int maxLines = tryHarder ? height : 15;
        int middle = height / 2;
        for (int x = 0; x < maxLines; x++) {
            int rowStepsAboveOrBelow = (x + 1) / 2;
            boolean isAbove = (x & 1) == 0;
            int rowNumber = middle + rowStep * (isAbove ? rowStepsAboveOrBelow : -rowStepsAboveOrBelow);
            if (rowNumber < 0 || rowNumber >= height) {
                break;
            }
            try {
                row = cVar.b(rowNumber, row);
            } catch (g1.m ignored) {
                continue;
            }
            for (int attempt = 0; attempt < 2; attempt++) {
                if (attempt == 1) {
                    row.p();
                    if (hints != null && hints.containsKey(g1.e.NEED_RESULT_POINT_CALLBACK)) {
                        EnumMap<g1.e, Object> newHints = new EnumMap<>(g1.e.class);
                        newHints.putAll(hints);
                        newHints.remove(g1.e.NEED_RESULT_POINT_CALLBACK);
                        hints = newHints;
                    }
                }
                try {
                    g1.q result = d(rowNumber, row, hints);
                    if (attempt == 1) {
                        result.h(g1.r.ORIENTATION, 180);
                        g1.s[] points = result.e();
                        if (points != null) {
                            for (int i = 0; i < points.length; i++) {
                                if (points[i] != null) {
                                    points[i] = new g1.s((width - points[i].c()) - 1.0f, points[i].d());
                                }
                            }
                        }
                    }
                    return result;
                } catch (g1.p ignored) {
                }
            }
        }
        throw g1.m.a();
    }

    protected static float f(int[] iArr, int[] iArr2, float f4) {
        int length = iArr.length;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < length; i6++) {
            i4 += iArr[i6];
            i5 += iArr2[i6];
        }
        if (i4 < i5) {
            return Float.POSITIVE_INFINITY;
        }
        float f5 = i4;
        float f6 = f5 / i5;
        float f7 = f4 * f6;
        float f8 = 0.0f;
        for (int i7 = 0; i7 < length; i7++) {
            int i8 = iArr[i7];
            float f9 = iArr2[i7] * f6;
            float f10 = i8;
            float f11 = f10 > f9 ? f10 - f9 : f9 - f10;
            if (f11 > f7) {
                return Float.POSITIVE_INFINITY;
            }
            f8 += f11;
        }
        return f8 / f5;
    }

    protected static void g(n1.a aVar, int i4, int[] iArr) throws g1.m {
        int length = iArr.length;
        int i5 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int iL = aVar.l();
        if (i4 >= iL) {
            throw g1.m.a();
        }
        boolean z4 = !aVar.g(i4);
        while (i4 < iL) {
            if (aVar.g(i4) == z4) {
                i5++;
                if (i5 == length) {
                    break;
                }
                iArr[i5] = 1;
                z4 = !z4;
            } else {
                iArr[i5] = iArr[i5] + 1;
            }
            i4++;
        }
        if (i5 != length) {
            if (i5 != length - 1 || i4 != iL) {
                throw g1.m.a();
            }
        }
    }

    protected static void h(n1.a aVar, int i4, int[] iArr) throws g1.m {
        int length = iArr.length;
        boolean zG = aVar.g(i4);
        while (i4 > 0 && length >= 0) {
            i4--;
            if (aVar.g(i4) != zG) {
                length--;
                zG = !zG;
            }
        }
        if (length >= 0) {
            throw g1.m.a();
        }
        g(aVar, i4 + 1, iArr);
    }

    @Override // g1.o
    public g1.q a(g1.c cVar, Map<g1.e, ?> map) throws g1.m {
        try {
            return e(cVar, map);
        } catch (g1.m e4) {
            if (!(map != null && map.containsKey(g1.e.TRY_HARDER)) || !cVar.e()) {
                throw e4;
            }
            g1.c cVarF = cVar.f();
            g1.q qVarE = e(cVarF, map);
            Map<g1.r, Object> mapD = qVarE.d();
            int iIntValue = 270;
            if (mapD != null) {
                g1.r rVar = g1.r.ORIENTATION;
                if (mapD.containsKey(rVar)) {
                    iIntValue = (((Integer) mapD.get(rVar)).intValue() + 270) % 360;
                }
            }
            qVarE.h(g1.r.ORIENTATION, Integer.valueOf(iIntValue));
            g1.s[] sVarArrE = qVarE.e();
            if (sVarArrE != null) {
                int iC = cVarF.c();
                for (int i4 = 0; i4 < sVarArrE.length; i4++) {
                    sVarArrE[i4] = new g1.s((iC - sVarArrE[i4].d()) - 1.0f, sVarArrE[i4].c());
                }
            }
            return qVarE;
        }
    }

    @Override // g1.o
    public g1.q b(g1.c cVar) {
        return a(cVar, null);
    }

    @Override // g1.o
    public void c() {
    }

    public abstract g1.q d(int i4, n1.a aVar, Map<g1.e, ?> map);
}
