package x1;

import g1.m;
import g1.q;
import g1.s;
import g1.t;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import w1.r;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class e extends a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f6483i = {1, 10, 34, 70, 126};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int[] f6484j = {4, 20, 48, 81};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int[] f6485k = {0, 161, 961, 2015, 2715};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int[] f6486l = {0, 336, 1036, 1516};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int[] f6487m = {8, 6, 4, 3, 1};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int[] f6488n = {2, 4, 6, 8};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int[][] f6489o = {new int[]{3, 8, 2, 1}, new int[]{3, 5, 5, 1}, new int[]{3, 3, 7, 1}, new int[]{3, 1, 9, 1}, new int[]{2, 7, 4, 1}, new int[]{2, 5, 6, 1}, new int[]{2, 3, 8, 1}, new int[]{1, 5, 7, 1}, new int[]{1, 3, 9, 1}};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<d> f6490g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<d> f6491h = new ArrayList();

    private static void s(Collection<d> collection, d dVar) {
        if (dVar == null) {
            return;
        }
        boolean z4 = false;
        for (d dVar2 : collection) {
            if (dVar2.b() == dVar.b()) {
                dVar2.e();
                z4 = true;
                break;
            }
        }
        if (z4) {
            return;
        }
        collection.add(dVar);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048 A[PHI: r6 r7
  0x0048: PHI (r6v4 boolean) = (r6v2 boolean), (r6v10 boolean) binds: [B:22:0x0046, B:10:0x0027] A[DONT_GENERATE, DONT_INLINE]
  0x0048: PHI (r7v4 boolean) = (r7v2 boolean), (r7v14 boolean) binds: [B:22:0x0046, B:10:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x004f A[PHI: r6 r7
  0x004f: PHI (r6v5 boolean) = (r6v2 boolean), (r6v10 boolean) binds: [B:24:0x004d, B:12:0x002c] A[DONT_GENERATE, DONT_INLINE]
  0x004f: PHI (r7v5 boolean) = (r7v2 boolean), (r7v14 boolean) binds: [B:24:0x004d, B:12:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x0054 A[PHI: r6 r7
  0x0054: PHI (r6v7 boolean) = (r6v2 boolean), (r6v10 boolean) binds: [B:24:0x004d, B:12:0x002c] A[DONT_GENERATE, DONT_INLINE]
  0x0054: PHI (r7v11 boolean) = (r7v2 boolean), (r7v14 boolean) binds: [B:24:0x004d, B:12:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    private void t(boolean z4, int i4) throws m {
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        int iD = o1.a.d(n());
        int iD2 = o1.a.d(l());
        boolean z9 = true;
        if (z4) {
            if (iD > 12) {
                z5 = false;
                z6 = true;
            } else if (iD < 4) {
                z6 = false;
                z5 = true;
            } else {
                z5 = false;
                z6 = false;
            }
            if (iD2 > 12) {
                z7 = false;
                z8 = true;
            } else if (iD2 < 4) {
                z8 = false;
                z7 = true;
            } else {
                z7 = false;
                z8 = false;
            }
        } else {
            if (iD > 11) {
                z5 = false;
                z6 = true;
            } else if (iD < 5) {
                z6 = false;
                z5 = true;
            } else {
                z5 = false;
                z6 = false;
            }
            if (iD2 > 10) {
                z7 = false;
                z8 = true;
            } else if (iD2 < 4) {
                z8 = false;
                z7 = true;
            } else {
                z7 = false;
                z8 = false;
            }
        }
        int i5 = (iD + iD2) - i4;
        boolean z10 = (iD & 1) == z4;
        boolean z11 = (iD2 & 1) == 1;
        if (i5 != -1) {
            if (i5 != 0) {
                if (i5 != 1) {
                    throw m.a();
                }
                if (z10) {
                    if (z11) {
                        throw m.a();
                    }
                    z6 = true;
                } else {
                    if (!z11) {
                        throw m.a();
                    }
                    z8 = true;
                }
            } else if (z10) {
                if (!z11) {
                    throw m.a();
                }
                if (iD < iD2) {
                    z8 = true;
                } else {
                    z7 = true;
                    z6 = true;
                }
            } else if (z11) {
                throw m.a();
            }
            z9 = z5;
        } else if (z10) {
            if (z11) {
                throw m.a();
            }
        } else {
            if (!z11) {
                throw m.a();
            }
            z7 = true;
            z9 = z5;
        }
        if (z9) {
            if (z6) {
                throw m.a();
            }
            a.p(n(), o());
        }
        if (z6) {
            a.i(n(), o());
        }
        if (z7) {
            if (z8) {
                throw m.a();
            }
            a.p(l(), o());
        }
        if (z8) {
            a.i(l(), m());
        }
    }

    private static boolean u(d dVar, d dVar2) {
        int iA = (dVar.a() + (dVar2.a() * 16)) % 79;
        int iC = (dVar.d().c() * 9) + dVar2.d().c();
        if (iC > 72) {
            iC--;
        }
        if (iC > 8) {
            iC--;
        }
        return iA == iC;
    }

    private static q v(d dVar, d dVar2) {
        String strValueOf = String.valueOf((((long) dVar.b()) * 4537077) + ((long) dVar2.b()));
        StringBuilder sb = new StringBuilder(14);
        for (int length = 13 - strValueOf.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(strValueOf);
        int i4 = 0;
        for (int i5 = 0; i5 < 13; i5++) {
            int iCharAt = sb.charAt(i5) - '0';
            if ((i5 & 1) == 0) {
                iCharAt *= 3;
            }
            i4 += iCharAt;
        }
        int i6 = 10 - (i4 % 10);
        if (i6 == 10) {
            i6 = 0;
        }
        sb.append(i6);
        s[] sVarArrA = dVar.d().a();
        s[] sVarArrA2 = dVar2.d().a();
        return new q(sb.toString(), null, new s[]{sVarArrA[0], sVarArrA[1], sVarArrA2[0], sVarArrA2[1]}, g1.a.RSS_14);
    }

    private b w(n1.a aVar, c cVar, boolean z4) throws m {
        int[] iArrJ = j();
        Arrays.fill(iArrJ, 0);
        int[] iArrB = cVar.b();
        if (z4) {
            r.h(aVar, iArrB[0], iArrJ);
        } else {
            r.g(aVar, iArrB[1], iArrJ);
            int i4 = 0;
            for (int length = iArrJ.length - 1; i4 < length; length--) {
                int i5 = iArrJ[i4];
                iArrJ[i4] = iArrJ[length];
                iArrJ[length] = i5;
                i4++;
            }
        }
        int i6 = z4 ? 16 : 15;
        float fD = o1.a.d(iArrJ) / i6;
        int[] iArrN = n();
        int[] iArrL = l();
        float[] fArrO = o();
        float[] fArrM = m();
        for (int i7 = 0; i7 < iArrJ.length; i7++) {
            float f4 = iArrJ[i7] / fD;
            int i8 = (int) (0.5f + f4);
            if (i8 <= 0) {
                i8 = 1;
            } else if (i8 > 8) {
                i8 = 8;
            }
            int i9 = i7 / 2;
            if ((i7 & 1) == 0) {
                iArrN[i9] = i8;
                fArrO[i9] = f4 - i8;
            } else {
                iArrL[i9] = i8;
                fArrM[i9] = f4 - i8;
            }
        }
        t(z4, i6);
        int i10 = 0;
        int i11 = 0;
        for (int length2 = iArrN.length - 1; length2 >= 0; length2--) {
            i10 = (i10 * 9) + iArrN[length2];
            i11 += iArrN[length2];
        }
        int i12 = 0;
        int i13 = 0;
        for (int length3 = iArrL.length - 1; length3 >= 0; length3--) {
            i12 = (i12 * 9) + iArrL[length3];
            i13 += iArrL[length3];
        }
        int i14 = i10 + (i12 * 3);
        if (!z4) {
            if ((i13 & 1) != 0 || i13 > 10 || i13 < 4) {
                throw m.a();
            }
            int i15 = (10 - i13) / 2;
            int i16 = f6488n[i15];
            return new b((f.b(iArrL, 9 - i16, false) * f6484j[i15]) + f.b(iArrN, i16, true) + f6486l[i15], i14);
        }
        if ((i11 & 1) != 0 || i11 > 12 || i11 < 4) {
            throw m.a();
        }
        int i17 = (12 - i11) / 2;
        int i18 = f6487m[i17];
        return new b((f.b(iArrN, i18, false) * f6483i[i17]) + f.b(iArrL, 9 - i18, true) + f6485k[i17], i14);
    }

    private d x(n1.a aVar, boolean z4, int i4, Map<g1.e, ?> map) {
        try {
            c cVarZ = z(aVar, i4, z4, y(aVar, z4));
            t tVar = map == null ? null : (t) map.get(g1.e.NEED_RESULT_POINT_CALLBACK);
            if (tVar != null) {
                int[] iArrB = cVarZ.b();
                float fL = ((iArrB[0] + iArrB[1]) - 1) / 2.0f;
                if (z4) {
                    fL = (aVar.l() - 1) - fL;
                }
                tVar.a(new s(fL, i4));
            }
            b bVarW = w(aVar, cVarZ, true);
            b bVarW2 = w(aVar, cVarZ, false);
            return new d((bVarW.b() * 1597) + bVarW2.b(), bVarW.a() + (bVarW2.a() * 4), cVarZ);
        } catch (m unused) {
            return null;
        }
    }

    private int[] y(n1.a aVar, boolean z4) throws m {
        int[] iArrK = k();
        iArrK[0] = 0;
        iArrK[1] = 0;
        iArrK[2] = 0;
        iArrK[3] = 0;
        int iL = aVar.l();
        int i4 = 0;
        boolean z5 = false;
        while (i4 < iL) {
            z5 = !aVar.g(i4);
            if (z4 == z5) {
                break;
            }
            i4++;
        }
        int i5 = 0;
        int i6 = i4;
        while (i4 < iL) {
            if (aVar.g(i4) != z5) {
                iArrK[i5] = iArrK[i5] + 1;
            } else {
                if (i5 != 3) {
                    i5++;
                } else {
                    if (a.q(iArrK)) {
                        return new int[]{i6, i4};
                    }
                    i6 += iArrK[0] + iArrK[1];
                    iArrK[0] = iArrK[2];
                    iArrK[1] = iArrK[3];
                    iArrK[2] = 0;
                    iArrK[3] = 0;
                    i5--;
                }
                iArrK[i5] = 1;
                z5 = !z5;
            }
            i4++;
        }
        throw m.a();
    }

    private c z(n1.a aVar, int i4, boolean z4, int[] iArr) throws m {
        int iL;
        int i5;
        boolean zG = aVar.g(iArr[0]);
        int i6 = iArr[0] - 1;
        while (i6 >= 0 && zG != aVar.g(i6)) {
            i6--;
        }
        int i7 = i6 + 1;
        int i8 = iArr[0] - i7;
        int[] iArrK = k();
        System.arraycopy(iArrK, 0, iArrK, 1, iArrK.length - 1);
        iArrK[0] = i8;
        int iR = a.r(iArrK, f6489o);
        int i9 = iArr[1];
        if (z4) {
            int iL2 = (aVar.l() - 1) - i7;
            iL = (aVar.l() - 1) - i9;
            i5 = iL2;
        } else {
            iL = i9;
            i5 = i7;
        }
        return new c(iR, new int[]{i7, iArr[1]}, i5, iL, i4);
    }

    @Override // w1.r, g1.o
    public void c() {
        this.f6490g.clear();
        this.f6491h.clear();
    }

    @Override // w1.r
    public q d(int i4, n1.a aVar, Map<g1.e, ?> map) throws m {
        s(this.f6490g, x(aVar, false, i4, map));
        aVar.p();
        s(this.f6491h, x(aVar, true, i4, map));
        aVar.p();
        for (d dVar : this.f6490g) {
            if (dVar.c() > 1) {
                for (d dVar2 : this.f6491h) {
                    if (dVar2.c() > 1 && u(dVar, dVar2)) {
                        return v(dVar, dVar2);
                    }
                }
            }
        }
        throw m.a();
    }
}
