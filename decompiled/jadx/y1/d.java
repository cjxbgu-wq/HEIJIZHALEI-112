package y1;

import g1.e;
import g1.m;
import g1.q;
import g1.s;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import w1.r;
import x1.f;
import z1.j;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class d extends x1.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int[] f6597k = {7, 5, 4, 3, 1};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int[] f6598l = {4, 20, 52, 104, 204};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int[] f6599m = {0, 348, 1388, 2948, 3988};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int[][] f6600n = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int[][] f6601o = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, 180, 118, 143, 7, 21, 63}, new int[]{189, 145, 13, 39, 117, 140, 209, 205}, new int[]{193, 157, 49, 147, 19, 57, 171, 91}, new int[]{62, 186, 136, 197, 169, 85, 44, 132}, new int[]{185, 133, 188, 142, 4, 12, 36, 108}, new int[]{113, 128, 173, 97, 80, 29, 87, 50}, new int[]{150, 28, 84, 41, 123, 158, 52, 156}, new int[]{46, 138, 203, 187, 139, 206, 196, 166}, new int[]{76, 17, 51, 153, 37, 111, 122, 155}, new int[]{43, 129, 176, 106, 107, 110, 119, 146}, new int[]{16, 48, 144, 10, 30, 90, 59, 177}, new int[]{109, 116, 137, 200, 178, 112, 125, 164}, new int[]{70, 210, 208, 202, 184, 130, 179, 115}, new int[]{134, 191, 151, 31, 93, 68, 204, 190}, new int[]{148, 22, 66, 198, 172, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, 192, 154, 40}, new int[]{120, 149, 25, 75, 14, 42, 126, 167}, new int[]{79, 26, 78, 23, 69, 207, 199, 175}, new int[]{103, 98, 83, 38, 114, 131, 182, 124}, new int[]{161, 61, 183, 127, 170, 88, 53, 159}, new int[]{55, 165, 73, 8, 24, 72, 5, 15}, new int[]{45, 135, 194, 160, 58, 174, 100, 89}};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int[][] f6602p = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<b> f6603g = new ArrayList(11);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<c> f6604h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int[] f6605i = new int[2];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f6606j;

    private static int A(n1.a aVar, int i4) {
        return aVar.g(i4) ? aVar.j(aVar.k(i4)) : aVar.k(aVar.j(i4));
    }

    private static boolean B(x1.c cVar, boolean z4, boolean z5) {
        return (cVar.c() == 0 && z4 && z5) ? false : true;
    }

    private static boolean C(Iterable<b> iterable, Iterable<c> iterable2) {
        boolean z4;
        boolean z5;
        Iterator<c> it = iterable2.iterator();
        do {
            z4 = false;
            if (!it.hasNext()) {
                return false;
            }
            c next = it.next();
            Iterator<b> it2 = iterable.iterator();
            do {
                if (!it2.hasNext()) {
                    z4 = true;
                    break;
                }
                b next2 = it2.next();
                Iterator<b> it3 = next.a().iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z5 = false;
                        break;
                    }
                    if (next2.equals(it3.next())) {
                        z5 = true;
                        break;
                    }
                }
            } while (z5);
        } while (!z4);
        return true;
    }

    private static boolean D(List<b> list) {
        boolean z4;
        for (int[] iArr : f6602p) {
            if (list.size() <= iArr.length) {
                int i4 = 0;
                while (true) {
                    if (i4 >= list.size()) {
                        z4 = true;
                        break;
                    }
                    if (list.get(i4).a().c() != iArr[i4]) {
                        z4 = false;
                        break;
                    }
                    i4++;
                }
                if (z4) {
                    return true;
                }
            }
        }
        return false;
    }

    private x1.c E(n1.a aVar, int i4, boolean z4) {
        int i5;
        int i6;
        int i7;
        if (z4) {
            int i8 = this.f6605i[0] - 1;
            while (i8 >= 0 && !aVar.g(i8)) {
                i8--;
            }
            int i9 = i8 + 1;
            int[] iArr = this.f6605i;
            i7 = iArr[0] - i9;
            i5 = iArr[1];
            i6 = i9;
        } else {
            int[] iArr2 = this.f6605i;
            int i10 = iArr2[0];
            int iK = aVar.k(iArr2[1] + 1);
            i5 = iK;
            i6 = i10;
            i7 = iK - this.f6605i[1];
        }
        int[] iArrK = k();
        System.arraycopy(iArrK, 0, iArrK, 1, iArrK.length - 1);
        iArrK[0] = i7;
        try {
            return new x1.c(x1.a.r(iArrK, f6600n), new int[]{i6, i5}, i6, i5, i4);
        } catch (m unused) {
            return null;
        }
    }

    private static void F(Collection<b> collection, Collection<c> collection2) {
        Iterator<c> it = collection2.iterator();
        while (it.hasNext()) {
            c next = it.next();
            if (next.a().size() != collection.size()) {
                boolean z4 = true;
                Iterator<b> it2 = next.a().iterator();
                while (it2.hasNext()) {
                    if (!collection.contains(it2.next())) {
                        z4 = false;
                        break;
                    }
                }
                if (z4) {
                    it.remove();
                }
            }
        }
    }

    private static void H(int[] iArr) {
        int length = iArr.length;
        for (int i4 = 0; i4 < length / 2; i4++) {
            int i5 = iArr[i4];
            int i6 = (length - i4) - 1;
            iArr[i4] = iArr[i6];
            iArr[i6] = i5;
        }
    }

    private void I(int i4) {
        boolean zC;
        int i5 = 0;
        boolean zC2 = false;
        while (true) {
            if (i5 >= this.f6604h.size()) {
                zC = false;
                break;
            }
            c cVar = this.f6604h.get(i5);
            if (cVar.b() > i4) {
                zC = cVar.c(this.f6603g);
                break;
            } else {
                zC2 = cVar.c(this.f6603g);
                i5++;
            }
        }
        if (zC || zC2 || C(this.f6603g, this.f6604h)) {
            return;
        }
        this.f6604h.add(i5, new c(this.f6603g, i4, false));
        F(this.f6603g, this.f6604h);
    }

    private void s(int i4) throws m {
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int iD = o1.a.d(n());
        int iD2 = o1.a.d(l());
        boolean z8 = true;
        if (iD > 13) {
            z4 = false;
            z5 = true;
        } else if (iD < 4) {
            z5 = false;
            z4 = true;
        } else {
            z4 = false;
            z5 = false;
        }
        if (iD2 > 13) {
            z6 = false;
            z7 = true;
        } else if (iD2 < 4) {
            z7 = false;
            z6 = true;
        } else {
            z6 = false;
            z7 = false;
        }
        int i5 = (iD + iD2) - i4;
        boolean z9 = (iD & 1) == 1;
        boolean z10 = (iD2 & 1) == 0;
        if (i5 != -1) {
            if (i5 != 0) {
                if (i5 != 1) {
                    throw m.a();
                }
                if (z9) {
                    if (z10) {
                        throw m.a();
                    }
                    z5 = true;
                } else {
                    if (!z10) {
                        throw m.a();
                    }
                    z7 = true;
                }
            } else if (z9) {
                if (!z10) {
                    throw m.a();
                }
                if (iD < iD2) {
                    z7 = true;
                } else {
                    z6 = true;
                    z5 = true;
                }
            } else if (z10) {
                throw m.a();
            }
            z8 = z4;
        } else if (z9) {
            if (z10) {
                throw m.a();
            }
        } else {
            if (!z10) {
                throw m.a();
            }
            z6 = true;
            z8 = z4;
        }
        if (z8) {
            if (z5) {
                throw m.a();
            }
            x1.a.p(n(), o());
        }
        if (z5) {
            x1.a.i(n(), o());
        }
        if (z6) {
            if (z7) {
                throw m.a();
            }
            x1.a.p(l(), o());
        }
        if (z7) {
            x1.a.i(l(), m());
        }
    }

    private boolean t() {
        b bVar = this.f6603g.get(0);
        x1.b bVarB = bVar.b();
        x1.b bVarC = bVar.c();
        if (bVarC == null) {
            return false;
        }
        int iA = bVarC.a();
        int i4 = 2;
        for (int i5 = 1; i5 < this.f6603g.size(); i5++) {
            b bVar2 = this.f6603g.get(i5);
            iA += bVar2.b().a();
            i4++;
            x1.b bVarC2 = bVar2.c();
            if (bVarC2 != null) {
                iA += bVarC2.a();
                i4++;
            }
        }
        return ((i4 + (-4)) * 211) + (iA % 211) == bVarB.b();
    }

    private List<b> u(List<c> list, int i4) throws m {
        while (i4 < this.f6604h.size()) {
            c cVar = this.f6604h.get(i4);
            this.f6603g.clear();
            Iterator<c> it = list.iterator();
            while (it.hasNext()) {
                this.f6603g.addAll(it.next().a());
            }
            this.f6603g.addAll(cVar.a());
            if (D(this.f6603g)) {
                if (t()) {
                    return this.f6603g;
                }
                ArrayList arrayList = new ArrayList(list);
                arrayList.add(cVar);
                try {
                    return u(arrayList, i4 + 1);
                } catch (m unused) {
                    continue;
                }
            }
            i4++;
        }
        throw m.a();
    }

    private List<b> v(boolean z4) {
        List<b> listU = null;
        if (this.f6604h.size() > 25) {
            this.f6604h.clear();
            return null;
        }
        this.f6603g.clear();
        if (z4) {
            Collections.reverse(this.f6604h);
        }
        try {
            listU = u(new ArrayList(), 0);
        } catch (m unused) {
        }
        if (z4) {
            Collections.reverse(this.f6604h);
        }
        return listU;
    }

    static q w(List<b> list) {
        String strD = j.a(a.a(list)).d();
        s[] sVarArrA = list.get(0).a().a();
        s[] sVarArrA2 = list.get(list.size() - 1).a().a();
        return new q(strD, null, new s[]{sVarArrA[0], sVarArrA[1], sVarArrA2[0], sVarArrA2[1]}, g1.a.RSS_EXPANDED);
    }

    private void z(n1.a aVar, List<b> list, int i4) throws m {
        int[] iArrK = k();
        iArrK[0] = 0;
        iArrK[1] = 0;
        iArrK[2] = 0;
        iArrK[3] = 0;
        int iL = aVar.l();
        if (i4 < 0) {
            i4 = list.isEmpty() ? 0 : list.get(list.size() - 1).a().b()[1];
        }
        boolean z4 = list.size() % 2 != 0;
        if (this.f6606j) {
            z4 = !z4;
        }
        boolean z5 = false;
        while (i4 < iL) {
            z5 = !aVar.g(i4);
            if (!z5) {
                break;
            } else {
                i4++;
            }
        }
        int i5 = 0;
        boolean z6 = z5;
        int i6 = i4;
        while (i4 < iL) {
            if (aVar.g(i4) != z6) {
                iArrK[i5] = iArrK[i5] + 1;
            } else {
                if (i5 == 3) {
                    if (z4) {
                        H(iArrK);
                    }
                    if (x1.a.q(iArrK)) {
                        int[] iArr = this.f6605i;
                        iArr[0] = i6;
                        iArr[1] = i4;
                        return;
                    }
                    if (z4) {
                        H(iArrK);
                    }
                    i6 += iArrK[0] + iArrK[1];
                    iArrK[0] = iArrK[2];
                    iArrK[1] = iArrK[3];
                    iArrK[2] = 0;
                    iArrK[3] = 0;
                    i5--;
                } else {
                    i5++;
                }
                iArrK[i5] = 1;
                z6 = !z6;
            }
            i4++;
        }
        throw m.a();
    }

    b G(n1.a aVar, List<b> list, int i4) throws m {
        x1.c cVarE;
        x1.b bVarX;
        boolean z4 = list.size() % 2 == 0;
        if (this.f6606j) {
            z4 = !z4;
        }
        int iA = -1;
        boolean z5 = true;
        do {
            z(aVar, list, iA);
            cVarE = E(aVar, i4, z4);
            if (cVarE == null) {
                iA = A(aVar, this.f6605i[0]);
            } else {
                z5 = false;
            }
        } while (z5);
        x1.b bVarX2 = x(aVar, cVarE, z4, true);
        if (!list.isEmpty() && list.get(list.size() - 1).d()) {
            throw m.a();
        }
        try {
            bVarX = x(aVar, cVarE, z4, false);
        } catch (m unused) {
            bVarX = null;
        }
        return new b(bVarX2, bVarX, cVarE);
    }

    @Override // w1.r, g1.o
    public void c() {
        this.f6603g.clear();
        this.f6604h.clear();
    }

    @Override // w1.r
    public q d(int i4, n1.a aVar, Map<e, ?> map) {
        this.f6603g.clear();
        this.f6606j = false;
        try {
            return w(y(i4, aVar));
        } catch (m unused) {
            this.f6603g.clear();
            this.f6606j = true;
            return w(y(i4, aVar));
        }
    }

    x1.b x(n1.a aVar, x1.c cVar, boolean z4, boolean z5) throws m {
        int[] iArrJ = j();
        Arrays.fill(iArrJ, 0);
        int[] iArrB = cVar.b();
        if (z5) {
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
        float fD = o1.a.d(iArrJ) / 17.0f;
        float f4 = (cVar.b()[1] - cVar.b()[0]) / 15.0f;
        if (Math.abs(fD - f4) / f4 > 0.3f) {
            throw m.a();
        }
        int[] iArrN = n();
        int[] iArrL = l();
        float[] fArrO = o();
        float[] fArrM = m();
        for (int i6 = 0; i6 < iArrJ.length; i6++) {
            float f5 = (iArrJ[i6] * 1.0f) / fD;
            int i7 = (int) (0.5f + f5);
            if (i7 <= 0) {
                if (f5 < 0.3f) {
                    throw m.a();
                }
                i7 = 1;
            } else if (i7 > 8) {
                if (f5 > 8.7f) {
                    throw m.a();
                }
                i7 = 8;
            }
            int i8 = i6 / 2;
            if ((i6 & 1) == 0) {
                iArrN[i8] = i7;
                fArrO[i8] = f5 - i7;
            } else {
                iArrL[i8] = i7;
                fArrM[i8] = f5 - i7;
            }
        }
        s(17);
        int iC = (((cVar.c() * 4) + (z4 ? 0 : 2)) + (!z5 ? 1 : 0)) - 1;
        int i9 = 0;
        int i10 = 0;
        for (int length2 = iArrN.length - 1; length2 >= 0; length2--) {
            if (B(cVar, z4, z5)) {
                i9 += iArrN[length2] * f6601o[iC][length2 * 2];
            }
            i10 += iArrN[length2];
        }
        int i11 = 0;
        for (int length3 = iArrL.length - 1; length3 >= 0; length3--) {
            if (B(cVar, z4, z5)) {
                i11 += iArrL[length3] * f6601o[iC][(length3 * 2) + 1];
            }
        }
        int i12 = i9 + i11;
        if ((i10 & 1) != 0 || i10 > 13 || i10 < 4) {
            throw m.a();
        }
        int i13 = (13 - i10) / 2;
        int i14 = f6597k[i13];
        return new x1.b((f.b(iArrN, i14, true) * f6598l[i13]) + f.b(iArrL, 9 - i14, false) + f6599m[i13], i12);
    }

    List<b> y(int i4, n1.a aVar) throws m {
        boolean z4 = false;
        while (!z4) {
            try {
                List<b> list = this.f6603g;
                list.add(G(aVar, list, i4));
            } catch (m e4) {
                if (this.f6603g.isEmpty()) {
                    throw e4;
                }
                z4 = true;
            }
        }
        if (t()) {
            return this.f6603g;
        }
        boolean z5 = !this.f6604h.isEmpty();
        I(i4);
        if (z5) {
            List<b> listV = v(false);
            if (listV != null) {
                return listV;
            }
            List<b> listV2 = v(true);
            if (listV2 != null) {
                return listV2;
            }
        }
        throw m.a();
    }
}
