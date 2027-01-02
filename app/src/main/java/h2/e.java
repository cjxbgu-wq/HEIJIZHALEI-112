package h2;

import g1.m;
import g1.s;
import g1.t;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final b f4091f = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n1.b f4092a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f4094c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t f4096e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<d> f4093b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f4095d = new int[5];

    private static final class b implements Serializable, Comparator<d> {
        private b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(d dVar, d dVar2) {
            return Float.compare(dVar.i(), dVar2.i());
        }
    }

    public e(n1.b bVar, t tVar) {
        this.f4092a = bVar;
        this.f4096e = tVar;
    }

    private static float a(int[] iArr, int i4) {
        return ((i4 - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    private boolean b(int i4, int i5) {
        int i6;
        int i7;
        int i8;
        int[] iArrK = k();
        int i9 = 0;
        while (i4 >= i9 && i5 >= i9 && this.f4092a.e(i5 - i9, i4 - i9)) {
            iArrK[2] = iArrK[2] + 1;
            i9++;
        }
        if (iArrK[2] == 0) {
            return false;
        }
        while (i4 >= i9 && i5 >= i9 && !this.f4092a.e(i5 - i9, i4 - i9)) {
            iArrK[1] = iArrK[1] + 1;
            i9++;
        }
        if (iArrK[1] == 0) {
            return false;
        }
        while (i4 >= i9 && i5 >= i9 && this.f4092a.e(i5 - i9, i4 - i9)) {
            iArrK[0] = iArrK[0] + 1;
            i9++;
        }
        if (iArrK[0] == 0) {
            return false;
        }
        int iH = this.f4092a.h();
        int iL = this.f4092a.l();
        int i10 = 1;
        while (true) {
            int i11 = i4 + i10;
            if (i11 >= iH || (i8 = i5 + i10) >= iL || !this.f4092a.e(i8, i11)) {
                break;
            }
            iArrK[2] = iArrK[2] + 1;
            i10++;
        }
        while (true) {
            int i12 = i4 + i10;
            if (i12 >= iH || (i7 = i5 + i10) >= iL || this.f4092a.e(i7, i12)) {
                break;
            }
            iArrK[3] = iArrK[3] + 1;
            i10++;
        }
        if (iArrK[3] == 0) {
            return false;
        }
        while (true) {
            int i13 = i4 + i10;
            if (i13 >= iH || (i6 = i5 + i10) >= iL || !this.f4092a.e(i6, i13)) {
                break;
            }
            iArrK[4] = iArrK[4] + 1;
            i10++;
        }
        if (iArrK[4] == 0) {
            return false;
        }
        return j(iArrK);
    }

    private float c(int i4, int i5, int i6, int i7) {
        n1.b bVar = this.f4092a;
        int iL = bVar.l();
        int[] iArrK = k();
        int i8 = i4;
        while (i8 >= 0 && bVar.e(i8, i5)) {
            iArrK[2] = iArrK[2] + 1;
            i8--;
        }
        if (i8 < 0) {
            return Float.NaN;
        }
        while (i8 >= 0 && !bVar.e(i8, i5) && iArrK[1] <= i6) {
            iArrK[1] = iArrK[1] + 1;
            i8--;
        }
        if (i8 >= 0 && iArrK[1] <= i6) {
            while (i8 >= 0 && bVar.e(i8, i5) && iArrK[0] <= i6) {
                iArrK[0] = iArrK[0] + 1;
                i8--;
            }
            if (iArrK[0] > i6) {
                return Float.NaN;
            }
            int i9 = i4 + 1;
            while (i9 < iL && bVar.e(i9, i5)) {
                iArrK[2] = iArrK[2] + 1;
                i9++;
            }
            if (i9 == iL) {
                return Float.NaN;
            }
            while (i9 < iL && !bVar.e(i9, i5) && iArrK[3] < i6) {
                iArrK[3] = iArrK[3] + 1;
                i9++;
            }
            if (i9 != iL && iArrK[3] < i6) {
                while (i9 < iL && bVar.e(i9, i5) && iArrK[4] < i6) {
                    iArrK[4] = iArrK[4] + 1;
                    i9++;
                }
                if (iArrK[4] < i6 && Math.abs(((((iArrK[0] + iArrK[1]) + iArrK[2]) + iArrK[3]) + iArrK[4]) - i7) * 5 < i7 && i(iArrK)) {
                    return a(iArrK, i9);
                }
            }
        }
        return Float.NaN;
    }

    private float d(int i4, int i5, int i6, int i7) {
        n1.b bVar = this.f4092a;
        int iH = bVar.h();
        int[] iArrK = k();
        int i8 = i4;
        while (i8 >= 0 && bVar.e(i5, i8)) {
            iArrK[2] = iArrK[2] + 1;
            i8--;
        }
        if (i8 < 0) {
            return Float.NaN;
        }
        while (i8 >= 0 && !bVar.e(i5, i8) && iArrK[1] <= i6) {
            iArrK[1] = iArrK[1] + 1;
            i8--;
        }
        if (i8 >= 0 && iArrK[1] <= i6) {
            while (i8 >= 0 && bVar.e(i5, i8) && iArrK[0] <= i6) {
                iArrK[0] = iArrK[0] + 1;
                i8--;
            }
            if (iArrK[0] > i6) {
                return Float.NaN;
            }
            int i9 = i4 + 1;
            while (i9 < iH && bVar.e(i5, i9)) {
                iArrK[2] = iArrK[2] + 1;
                i9++;
            }
            if (i9 == iH) {
                return Float.NaN;
            }
            while (i9 < iH && !bVar.e(i5, i9) && iArrK[3] < i6) {
                iArrK[3] = iArrK[3] + 1;
                i9++;
            }
            if (i9 != iH && iArrK[3] < i6) {
                while (i9 < iH && bVar.e(i5, i9) && iArrK[4] < i6) {
                    iArrK[4] = iArrK[4] + 1;
                    i9++;
                }
                if (iArrK[4] < i6 && Math.abs(((((iArrK[0] + iArrK[1]) + iArrK[2]) + iArrK[3]) + iArrK[4]) - i7) * 5 < i7 * 2 && i(iArrK)) {
                    return a(iArrK, i9);
                }
            }
        }
        return Float.NaN;
    }

    protected static void e(int[] iArr) {
        Arrays.fill(iArr, 0);
    }

    protected static void f(int[] iArr) {
        iArr[0] = iArr[2];
        iArr[1] = iArr[3];
        iArr[2] = iArr[4];
        iArr[3] = 1;
        iArr[4] = 0;
    }

    private int h() {
        if (this.f4093b.size() <= 1) {
            return 0;
        }
        d dVar = null;
        for (d dVar2 : this.f4093b) {
            if (dVar2.h() >= 2) {
                if (dVar != null) {
                    this.f4094c = true;
                    return ((int) (Math.abs(dVar.c() - dVar2.c()) - Math.abs(dVar.d() - dVar2.d()))) / 2;
                }
                dVar = dVar2;
            }
        }
        return 0;
    }

    protected static boolean i(int[] iArr) {
        int i4 = 0;
        for (int i5 = 0; i5 < 5; i5++) {
            int i6 = iArr[i5];
            if (i6 == 0) {
                return false;
            }
            i4 += i6;
        }
        if (i4 < 7) {
            return false;
        }
        float f4 = i4 / 7.0f;
        float f5 = f4 / 2.0f;
        return Math.abs(f4 - ((float) iArr[0])) < f5 && Math.abs(f4 - ((float) iArr[1])) < f5 && Math.abs((f4 * 3.0f) - ((float) iArr[2])) < 3.0f * f5 && Math.abs(f4 - ((float) iArr[3])) < f5 && Math.abs(f4 - ((float) iArr[4])) < f5;
    }

    protected static boolean j(int[] iArr) {
        int i4 = 0;
        for (int i5 = 0; i5 < 5; i5++) {
            int i6 = iArr[i5];
            if (i6 == 0) {
                return false;
            }
            i4 += i6;
        }
        if (i4 < 7) {
            return false;
        }
        float f4 = i4 / 7.0f;
        float f5 = f4 / 1.333f;
        return Math.abs(f4 - ((float) iArr[0])) < f5 && Math.abs(f4 - ((float) iArr[1])) < f5 && Math.abs((f4 * 3.0f) - ((float) iArr[2])) < 3.0f * f5 && Math.abs(f4 - ((float) iArr[3])) < f5 && Math.abs(f4 - ((float) iArr[4])) < f5;
    }

    private int[] k() {
        e(this.f4095d);
        return this.f4095d;
    }

    private boolean m() {
        int size = this.f4093b.size();
        float fAbs = 0.0f;
        float fI = 0.0f;
        int i4 = 0;
        for (d dVar : this.f4093b) {
            if (dVar.h() >= 2) {
                i4++;
                fI += dVar.i();
            }
        }
        if (i4 < 3) {
            return false;
        }
        float f4 = fI / size;
        Iterator<d> it = this.f4093b.iterator();
        while (it.hasNext()) {
            fAbs += Math.abs(it.next().i() - f4);
        }
        return fAbs <= fI * 0.05f;
    }

    private d[] n() throws m {
        double d5;
        if (this.f4093b.size() < 3) {
            throw m.a();
        }
        this.f4093b.sort(f4091f);
        d[] dVarArr = new d[3];
        int i4 = 0;
        double d6 = Double.MAX_VALUE;
        while (i4 < this.f4093b.size() - 2) {
            d dVar = this.f4093b.get(i4);
            float fI = dVar.i();
            i4++;
            int i5 = i4;
            while (i5 < this.f4093b.size() - 1) {
                d dVar2 = this.f4093b.get(i5);
                double dO = o(dVar, dVar2);
                i5++;
                for (int i6 = i5; i6 < this.f4093b.size(); i6++) {
                    d dVar3 = this.f4093b.get(i6);
                    if (dVar3.i() <= 1.4f * fI) {
                        double dO2 = o(dVar2, dVar3);
                        double dO3 = o(dVar, dVar3);
                        if (dO >= dO2) {
                            if (dO2 >= dO3) {
                                d5 = dO3;
                                dO3 = dO2;
                            } else if (dO < dO3) {
                                d5 = dO2;
                                dO2 = dO3;
                                dO3 = dO;
                            } else {
                                d5 = dO2;
                            }
                            dO2 = dO;
                        } else if (dO2 <= dO3) {
                            d5 = dO;
                            dO2 = dO3;
                            dO3 = dO2;
                        } else if (dO < dO3) {
                            d5 = dO;
                        } else {
                            d5 = dO3;
                            dO3 = dO;
                        }
                        double dAbs = Math.abs(dO2 - (dO3 * 2.0d)) + Math.abs(dO2 - (d5 * 2.0d));
                        if (dAbs < d6) {
                            dVarArr[0] = dVar;
                            dVarArr[1] = dVar2;
                            dVarArr[2] = dVar3;
                            d6 = dAbs;
                        }
                    }
                }
            }
        }
        if (d6 != Double.MAX_VALUE) {
            return dVarArr;
        }
        throw m.a();
    }

    private static double o(d dVar, d dVar2) {
        double dC = dVar.c() - dVar2.c();
        double d5 = dVar.d() - dVar2.d();
        return (dC * dC) + (d5 * d5);
    }

    final f g(Map<g1.e, ?> map) throws m {
        boolean z4 = map != null && map.containsKey(g1.e.TRY_HARDER);
        int iH = this.f4092a.h();
        int iL = this.f4092a.l();
        int i4 = (iH * 3) / 388;
        if (i4 < 3 || z4) {
            i4 = 3;
        }
        int[] iArr = new int[5];
        int i5 = i4 - 1;
        boolean zM = false;
        while (i5 < iH && !zM) {
            e(iArr);
            int i6 = 0;
            int i7 = 0;
            while (i6 < iL) {
                if (this.f4092a.e(i6, i5)) {
                    if ((i7 & 1) == 1) {
                        i7++;
                    }
                    iArr[i7] = iArr[i7] + 1;
                } else if ((i7 & 1) != 0) {
                    iArr[i7] = iArr[i7] + 1;
                } else if (i7 != 4) {
                    i7++;
                    iArr[i7] = iArr[i7] + 1;
                } else if (i(iArr) && l(iArr, i5, i6)) {
                    if (this.f4094c) {
                        zM = m();
                    } else {
                        int iH2 = h();
                        if (iH2 > iArr[2]) {
                            i5 += (iH2 - iArr[2]) - 2;
                            i6 = iL - 1;
                        }
                    }
                    e(iArr);
                    i7 = 0;
                    i4 = 2;
                } else {
                    f(iArr);
                    i7 = 3;
                }
                i6++;
            }
            if (i(iArr) && l(iArr, i5, iL)) {
                i4 = iArr[0];
                if (this.f4094c) {
                    zM = m();
                }
            }
            i5 += i4;
        }
        d[] dVarArrN = n();
        s.e(dVarArrN);
        return new f(dVarArrN);
    }

    protected final boolean l(int[] iArr, int i4, int i5) {
        boolean z4 = false;
        int i6 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int iA = (int) a(iArr, i5);
        float fD = d(i4, iA, iArr[2], i6);
        if (!Float.isNaN(fD)) {
            int i7 = (int) fD;
            float fC = c(iA, i7, iArr[2], i6);
            if (!Float.isNaN(fC) && b(i7, (int) fC)) {
                float f4 = i6 / 7.0f;
                for (int i8 = 0; i8 < this.f4093b.size(); i8++) {
                    d dVar = this.f4093b.get(i8);
                    if (dVar.f(f4, fD, fC)) {
                        this.f4093b.set(i8, dVar.g(fD, fC, f4));
                        z4 = true;
                        break;
                    }
                }
                if (!z4) {
                    d dVar2 = new d(fC, fD, f4);
                    this.f4093b.add(dVar2);
                    t tVar = this.f4096e;
                    if (tVar != null) {
                        tVar.a(dVar2);
                    }
                }
                return true;
            }
        }
        return false;
    }
}
