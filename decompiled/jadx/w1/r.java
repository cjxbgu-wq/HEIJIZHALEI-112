package w1;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public abstract class r implements g1.o {
    /* JADX WARN: Code duplicated, block: B:38:0x0080  */
    private g1.q e(g1.c cVar, Map<g1.e, ?> map) throws g1.m {
        Map<g1.e, ?> map2;
        int i4;
        int i5;
        Map<g1.e, ?> map3 = map;
        int iD = cVar.d();
        int iC = cVar.c();
        n1.a aVar = new n1.a(iD);
        int i6 = 0;
        int i7 = 1;
        boolean z4 = map3 != null && map3.containsKey(g1.e.TRY_HARDER);
        int iMax = Math.max(1, iC >> (z4 ? 8 : 5));
        int i8 = z4 ? iC : 15;
        int i9 = iC / 2;
        int i10 = 0;
        while (i10 < i8) {
            int i11 = i10 + 1;
            int i12 = i11 / 2;
            if (((i10 & 1) == 0 ? i7 : i6) == 0) {
                i12 = -i12;
            }
            int i13 = (i12 * iMax) + i9;
            if (i13 < 0 || i13 >= iC) {
                break;
            }
            try {
                aVar = cVar.b(i13, aVar);
                int i14 = i6;
                while (i14 < 2) {
                    if (i14 == i7) {
                        aVar.p();
                        if (map3 != null) {
                            g1.e eVar = g1.e.NEED_RESULT_POINT_CALLBACK;
                            if (map3.containsKey(eVar)) {
                                EnumMap enumMap = new EnumMap(g1.e.class);
                                enumMap.putAll(map3);
                                enumMap.remove(eVar);
                                map3 = enumMap;
                            }
                        }
                    }
                    try {
                        g1.q qVarD = d(i13, aVar, map3);
                        if (i14 == i7) {
                            try {
                                qVarD.h(g1.r.ORIENTATION, 180);
                                g1.s[] sVarArrE = qVarD.e();
                                if (sVarArrE != null) {
                                    map2 = map3;
                                    float f4 = iD;
                                    try {
                                        i4 = iD;
                                        try {
                                            sVarArrE[0] = new g1.s((f4 - sVarArrE[i6].c()) - 1.0f, sVarArrE[i6].d());
                                            i5 = 1;
                                            try {
                                                sVarArrE[1] = new g1.s((f4 - sVarArrE[1].c()) - 1.0f, sVarArrE[1].d());
                                            } catch (g1.p unused) {
                                                continue;
                                                i14++;
                                                i7 = i5;
                                                map3 = map2;
                                                iD = i4;
                                                i6 = 0;
                                            }
                                        } catch (g1.p unused2) {
                                            i5 = 1;
                                            i14++;
                                            i7 = i5;
                                            map3 = map2;
                                            iD = i4;
                                            i6 = 0;
                                        }
                                    } catch (g1.p unused3) {
                                        i4 = iD;
                                        i5 = 1;
                                        i14++;
                                        i7 = i5;
                                        map3 = map2;
                                        iD = i4;
                                        i6 = 0;
                                    }
                                }
                            } catch (g1.p unused4) {
                                map2 = map3;
                            }
                        }
                        return qVarD;
                    } catch (g1.p unused5) {
                        map2 = map3;
                        i4 = iD;
                        i5 = i7;
                    }
                }
            } catch (g1.m unused6) {
            }
            i10 = i11;
            i7 = i7;
            iD = iD;
            i6 = 0;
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
