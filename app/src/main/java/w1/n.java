package w1;

import java.util.Map;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class n extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f6383b = {6, 8, 10, 12, 14};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f6384c = {1, 1, 1, 1};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[][] f6385d = {new int[]{1, 1, 2}, new int[]{1, 1, 3}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[][] f6386e = {new int[]{1, 1, 2, 2, 1}, new int[]{2, 1, 1, 1, 2}, new int[]{1, 2, 1, 1, 2}, new int[]{2, 2, 1, 1, 1}, new int[]{1, 1, 2, 1, 2}, new int[]{2, 1, 2, 1, 1}, new int[]{1, 2, 2, 1, 1}, new int[]{1, 1, 1, 2, 2}, new int[]{2, 1, 1, 2, 1}, new int[]{1, 2, 1, 2, 1}, new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6387a = -1;

    private static int i(int[] iArr) throws g1.m {
        int length = f6386e.length;
        float f4 = 0.38f;
        int i4 = -1;
        for (int i5 = 0; i5 < length; i5++) {
            float f5 = r.f(iArr, f6386e[i5], 0.5f);
            if (f5 < f4) {
                i4 = i5;
                f4 = f5;
            } else if (f5 == f4) {
                i4 = -1;
            }
        }
        if (i4 >= 0) {
            return i4 % 10;
        }
        throw g1.m.a();
    }

    private int[] j(n1.a aVar) {
        int[] iArrM;
        aVar.p();
        try {
            int iN = n(aVar);
            try {
                iArrM = m(aVar, iN, f6385d[0]);
            } catch (g1.m unused) {
                iArrM = m(aVar, iN, f6385d[1]);
            }
            o(aVar, iArrM[0]);
            int i4 = iArrM[0];
            iArrM[0] = aVar.l() - iArrM[1];
            iArrM[1] = aVar.l() - i4;
            aVar.p();
            return iArrM;
        } catch (Throwable th) {
            aVar.p();
            throw th;
        }
    }

    private static void k(n1.a aVar, int i4, int i5, StringBuilder sb) throws g1.m {
        int[] iArr = new int[10];
        int[] iArr2 = new int[5];
        int[] iArr3 = new int[5];
        while (i4 < i5) {
            r.g(aVar, i4, iArr);
            for (int i6 = 0; i6 < 5; i6++) {
                int i7 = i6 * 2;
                iArr2[i6] = iArr[i7];
                iArr3[i6] = iArr[i7 + 1];
            }
            sb.append((char) (i(iArr2) + 48));
            sb.append((char) (i(iArr3) + 48));
            for (int i8 = 0; i8 < 10; i8++) {
                i4 += iArr[i8];
            }
        }
    }

    private int[] l(n1.a aVar) throws g1.m {
        int[] iArrM = m(aVar, n(aVar), f6384c);
        this.f6387a = (iArrM[1] - iArrM[0]) / 4;
        o(aVar, iArrM[0]);
        return iArrM;
    }

    private static int[] m(n1.a aVar, int i4, int[] iArr) throws g1.m {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int iL = aVar.l();
        int i5 = i4;
        boolean z4 = false;
        int i6 = 0;
        while (i4 < iL) {
            if (aVar.g(i4) != z4) {
                iArr2[i6] = iArr2[i6] + 1;
            } else {
                if (i6 != length - 1) {
                    i6++;
                } else {
                    if (r.f(iArr2, iArr, 0.5f) < 0.38f) {
                        return new int[]{i5, i4};
                    }
                    i5 += iArr2[0] + iArr2[1];
                    int i7 = i6 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i7);
                    iArr2[i7] = 0;
                    iArr2[i6] = 0;
                    i6--;
                }
                iArr2[i6] = 1;
                z4 = !z4;
            }
            i4++;
        }
        throw g1.m.a();
    }

    private static int n(n1.a aVar) throws g1.m {
        int iL = aVar.l();
        int iJ = aVar.j(0);
        if (iJ != iL) {
            return iJ;
        }
        throw g1.m.a();
    }

    private void o(n1.a aVar, int i4) throws g1.m {
        int iMin = Math.min(this.f6387a * 10, i4);
        for (int i5 = i4 - 1; iMin > 0 && i5 >= 0 && !aVar.g(i5); i5--) {
            iMin--;
        }
        if (iMin != 0) {
            throw g1.m.a();
        }
    }

    @Override // w1.r
    public g1.q d(int i4, n1.a aVar, Map<g1.e, ?> map) throws g1.m, g1.h {
        boolean z4;
        int[] iArrL = l(aVar);
        int[] iArrJ = j(aVar);
        StringBuilder sb = new StringBuilder(20);
        k(aVar, iArrL[1], iArrJ[0], sb);
        String string = sb.toString();
        int[] iArr = map != null ? (int[]) map.get(g1.e.ALLOWED_LENGTHS) : null;
        if (iArr == null) {
            iArr = f6383b;
        }
        int length = string.length();
        int length2 = iArr.length;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (i5 >= length2) {
                z4 = false;
                break;
            }
            int i7 = iArr[i5];
            if (length == i7) {
                z4 = true;
                break;
            }
            if (i7 > i6) {
                i6 = i7;
            }
            i5++;
        }
        if (!z4 && length > i6) {
            z4 = true;
        }
        if (!z4) {
            throw g1.h.a();
        }
        float f4 = i4;
        return new g1.q(string, null, new g1.s[]{new g1.s(iArrL[1], f4), new g1.s(iArrJ[0], f4)}, g1.a.ITF);
    }
}
