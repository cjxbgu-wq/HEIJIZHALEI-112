package w1;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public abstract class y extends r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int[] f6406d = {1, 1, 1};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int[] f6407e = {1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int[] f6408f = {1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int[][] f6409g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int[][] f6410h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StringBuilder f6411a = new StringBuilder(20);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f6412b = new x();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f6413c = new m();

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        f6409g = iArr;
        int[][] iArr2 = new int[20][];
        f6410h = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i4 = 10; i4 < 20; i4++) {
            int[] iArr3 = f6409g[i4 - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i5 = 0; i5 < iArr3.length; i5++) {
                iArr4[i5] = iArr3[(iArr3.length - i5) - 1];
            }
            f6410h[i4] = iArr4;
        }
    }

    protected y() {
    }

    static boolean j(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i4 = length - 1;
        return s(charSequence.subSequence(0, i4)) == Character.digit(charSequence.charAt(i4), 10);
    }

    static int k(n1.a aVar, int[] iArr, int i4, int[][] iArr2) throws g1.m {
        r.g(aVar, i4, iArr);
        int length = iArr2.length;
        float f4 = 0.48f;
        int i5 = -1;
        for (int i6 = 0; i6 < length; i6++) {
            float f5 = r.f(iArr, iArr2[i6], 0.7f);
            if (f5 < f4) {
                i5 = i6;
                f4 = f5;
            }
        }
        if (i5 >= 0) {
            return i5;
        }
        throw g1.m.a();
    }

    static int[] o(n1.a aVar, int i4, boolean z4, int[] iArr) {
        return p(aVar, i4, z4, iArr, new int[iArr.length]);
    }

    private static int[] p(n1.a aVar, int i4, boolean z4, int[] iArr, int[] iArr2) throws g1.m {
        int iL = aVar.l();
        int iK = z4 ? aVar.k(i4) : aVar.j(i4);
        int length = iArr.length;
        boolean z5 = z4;
        int i5 = 0;
        int i6 = iK;
        while (iK < iL) {
            if (aVar.g(iK) != z5) {
                iArr2[i5] = iArr2[i5] + 1;
            } else {
                if (i5 != length - 1) {
                    i5++;
                } else {
                    if (r.f(iArr2, iArr, 0.7f) < 0.48f) {
                        return new int[]{i6, iK};
                    }
                    i6 += iArr2[0] + iArr2[1];
                    int i7 = i5 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i7);
                    iArr2[i7] = 0;
                    iArr2[i5] = 0;
                    i5--;
                }
                iArr2[i5] = 1;
                z5 = !z5;
            }
            iK++;
        }
        throw g1.m.a();
    }

    static int[] q(n1.a aVar) throws g1.m {
        int[] iArr = new int[f6406d.length];
        int[] iArrP = null;
        boolean zN = false;
        int i4 = 0;
        while (!zN) {
            int[] iArr2 = f6406d;
            Arrays.fill(iArr, 0, iArr2.length, 0);
            iArrP = p(aVar, i4, false, iArr2, iArr);
            int i5 = iArrP[0];
            int i6 = iArrP[1];
            int i7 = i5 - (i6 - i5);
            if (i7 >= 0) {
                zN = aVar.n(i7, i5, false);
            }
            i4 = i6;
        }
        return iArrP;
    }

    static int s(CharSequence charSequence) throws g1.h {
        int length = charSequence.length();
        int i4 = 0;
        for (int i5 = length - 1; i5 >= 0; i5 -= 2) {
            int iCharAt = charSequence.charAt(i5) - '0';
            if (iCharAt < 0 || iCharAt > 9) {
                throw g1.h.a();
            }
            i4 += iCharAt;
        }
        int i6 = i4 * 3;
        for (int i7 = length - 2; i7 >= 0; i7 -= 2) {
            int iCharAt2 = charSequence.charAt(i7) - '0';
            if (iCharAt2 < 0 || iCharAt2 > 9) {
                throw g1.h.a();
            }
            i6 += iCharAt2;
        }
        return (1000 - i6) % 10;
    }

    @Override // w1.r
    public g1.q d(int i4, n1.a aVar, Map<g1.e, ?> map) {
        return n(i4, aVar, q(aVar), map);
    }

    boolean i(String str) {
        return j(str);
    }

    int[] l(n1.a aVar, int i4) {
        return o(aVar, i4, false, f6406d);
    }

    protected abstract int m(n1.a aVar, int[] iArr, StringBuilder sb);

    public g1.q n(int i4, n1.a aVar, int[] iArr, Map<g1.e, ?> map) throws g1.m, g1.h, g1.d {
        int length;
        String strC;
        g1.t tVar = map == null ? null : (g1.t) map.get(g1.e.NEED_RESULT_POINT_CALLBACK);
        boolean z4 = true;
        if (tVar != null) {
            tVar.a(new g1.s((iArr[0] + iArr[1]) / 2.0f, i4));
        }
        StringBuilder sb = this.f6411a;
        sb.setLength(0);
        int iM = m(aVar, iArr, sb);
        if (tVar != null) {
            tVar.a(new g1.s(iM, i4));
        }
        int[] iArrL = l(aVar, iM);
        if (tVar != null) {
            tVar.a(new g1.s((iArrL[0] + iArrL[1]) / 2.0f, i4));
        }
        int i5 = iArrL[1];
        int i6 = (i5 - iArrL[0]) + i5;
        if (i6 >= aVar.l() || !aVar.n(i5, i6, false)) {
            throw g1.m.a();
        }
        String string = sb.toString();
        if (string.length() < 8) {
            throw g1.h.a();
        }
        if (!i(string)) {
            throw g1.d.a();
        }
        float f4 = (iArr[1] + iArr[0]) / 2.0f;
        float f5 = (iArrL[1] + iArrL[0]) / 2.0f;
        g1.a aVarR = r();
        float f6 = i4;
        g1.q qVar = new g1.q(string, null, new g1.s[]{new g1.s(f4, f6), new g1.s(f5, f6)}, aVarR);
        try {
            g1.q qVarA = this.f6412b.a(i4, aVar, iArrL[1]);
            qVar.h(g1.r.UPC_EAN_EXTENSION, qVarA.f());
            qVar.g(qVarA.d());
            qVar.a(qVarA.e());
            length = qVarA.f().length();
        } catch (g1.p unused) {
            length = 0;
        }
        int[] iArr2 = map != null ? (int[]) map.get(g1.e.ALLOWED_EAN_EXTENSIONS) : null;
        if (iArr2 != null) {
            int length2 = iArr2.length;
            int i7 = 0;
            while (true) {
                if (i7 >= length2) {
                    z4 = false;
                    break;
                }
                if (length == iArr2[i7]) {
                    break;
                }
                i7++;
            }
            if (!z4) {
                throw g1.m.a();
            }
        }
        if ((aVarR == g1.a.EAN_13 || aVarR == g1.a.UPC_A) && (strC = this.f6413c.c(string)) != null) {
            qVar.h(g1.r.POSSIBLE_COUNTRY, strC);
        }
        return qVar;
    }

    abstract g1.a r();
}
