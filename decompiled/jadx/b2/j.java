package b2;

import g1.m;
import g1.s;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c2.a f2290a = new c2.a();

    private static c a(h hVar) {
        int[] iArrJ;
        if (hVar == null || (iArrJ = hVar.j()) == null) {
            return null;
        }
        int iP = p(iArrJ);
        int i4 = 0;
        int i5 = 0;
        for (int i6 : iArrJ) {
            i5 += iP - i6;
            if (i6 > 0) {
                break;
            }
        }
        d[] dVarArrD = hVar.d();
        for (int i7 = 0; i5 > 0 && dVarArrD[i7] == null; i7++) {
            i5--;
        }
        for (int length = iArrJ.length - 1; length >= 0; length--) {
            i4 += iP - iArrJ[length];
            if (iArrJ[length] > 0) {
                break;
            }
        }
        for (int length2 = dVarArrD.length - 1; i4 > 0 && dVarArrD[length2] == null; length2--) {
            i4--;
        }
        return hVar.a().a(i5, i4, hVar.k());
    }

    private static void b(f fVar, b[][] bVarArr) throws m {
        b bVar = bVarArr[0][1];
        int[] iArrA = bVar.a();
        int iJ = (fVar.j() * fVar.l()) - r(fVar.k());
        if (iArrA.length == 0) {
            if (iJ <= 0 || iJ > 928) {
                throw m.a();
            }
            bVar.b(iJ);
            return;
        }
        if (iArrA[0] == iJ || iJ <= 0 || iJ > 928) {
            return;
        }
        bVar.b(iJ);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0015  */
    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0024 A[LOOP:1: B:8:0x000c->B:17:0x0024, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0023 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0028 A[EDGE_INSN: B:24:0x0028->B:18:0x0028 BREAK  A[LOOP:1: B:8:0x000c->B:17:0x0024], SYNTHETIC] */
    private static int c(n1.b bVar, int i4, int i5, boolean z4, int i6, int i7) {
        int i8 = z4 ? -1 : 1;
        int i9 = i6;
        for (int i10 = 0; i10 < 2; i10++) {
            while (true) {
                if (!z4) {
                    if (i9 >= i5) {
                        break;
                    }
                    if (z4 == bVar.e(i9, i7)) {
                        break;
                        break;
                    }
                    if (Math.abs(i6 - i9) > 2) {
                        return i6;
                    }
                    i9 += i8;
                } else {
                    if (i9 < i4) {
                        break;
                    }
                    if (z4 == bVar.e(i9, i7)) {
                        break;
                    }
                    if (Math.abs(i6 - i9) > 2) {
                        return i6;
                    }
                    i9 += i8;
                }
            }
            i8 = -i8;
            z4 = !z4;
        }
        return i9;
    }

    private static boolean d(int i4, int i5, int i6) {
        return i5 + (-2) <= i4 && i4 <= i6 + 2;
    }

    private static int e(int[] iArr, int[] iArr2, int i4) throws g1.d {
        if ((iArr2 == null || iArr2.length <= (i4 / 2) + 3) && i4 >= 0 && i4 <= 512) {
            return f2290a.a(iArr, i4, iArr2);
        }
        throw g1.d.a();
    }

    private static b[][] f(f fVar) {
        int iC;
        b[][] bVarArr = (b[][]) Array.newInstance((Class<?>) b.class, fVar.l(), fVar.j() + 2);
        for (int i4 = 0; i4 < bVarArr.length; i4++) {
            for (int i5 = 0; i5 < bVarArr[i4].length; i5++) {
                bVarArr[i4][i5] = new b();
            }
        }
        int i6 = 0;
        for (g gVar : fVar.o()) {
            if (gVar != null) {
                for (d dVar : gVar.d()) {
                    if (dVar != null && (iC = dVar.c()) >= 0 && iC < bVarArr.length) {
                        bVarArr[iC][i6].b(dVar.e());
                    }
                }
            }
            i6++;
        }
        return bVarArr;
    }

    private static n1.e g(f fVar) throws m {
        b[][] bVarArrF = f(fVar);
        b(fVar, bVarArrF);
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[fVar.l() * fVar.j()];
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < fVar.l(); i4++) {
            int i5 = 0;
            while (i5 < fVar.j()) {
                int i6 = i5 + 1;
                int[] iArrA = bVarArrF[i4][i6].a();
                int iJ = (fVar.j() * i4) + i5;
                if (iArrA.length == 0) {
                    arrayList.add(Integer.valueOf(iJ));
                } else if (iArrA.length == 1) {
                    iArr[iJ] = iArrA[0];
                } else {
                    arrayList3.add(Integer.valueOf(iJ));
                    arrayList2.add(iArrA);
                }
                i5 = i6;
            }
        }
        int size = arrayList2.size();
        int[][] iArr2 = new int[size][];
        for (int i7 = 0; i7 < size; i7++) {
            iArr2[i7] = (int[]) arrayList2.get(i7);
        }
        return h(fVar.k(), iArr, a2.a.b(arrayList), a2.a.b(arrayList3), iArr2);
    }

    private static n1.e h(int i4, int[] iArr, int[] iArr2, int[] iArr3, int[][] iArr4) throws g1.d {
        int length = iArr3.length;
        int[] iArr5 = new int[length];
        int i5 = 100;
        while (true) {
            int i6 = i5 - 1;
            if (i5 <= 0) {
                throw g1.d.a();
            }
            for (int i7 = 0; i7 < length; i7++) {
                iArr[iArr3[i7]] = iArr4[i7][iArr5[i7]];
            }
            try {
                return j(iArr, i4, iArr2);
            } catch (g1.d unused) {
                if (length == 0) {
                    throw g1.d.a();
                }
                for (int i8 = 0; i8 < length; i8++) {
                    if (iArr5[i8] < iArr4[i8].length - 1) {
                        iArr5[i8] = iArr5[i8] + 1;
                        break;
                    }
                    iArr5[i8] = 0;
                    if (i8 == length - 1) {
                        throw g1.d.a();
                    }
                }
                i5 = i6;
            }
        }
    }

    public static n1.e i(n1.b bVar, s sVar, s sVar2, s sVar3, s sVar4, int i4, int i5) {
        int i6;
        int i7;
        int i8;
        c cVar = new c(bVar, sVar, sVar2, sVar3, sVar4);
        h hVarS = null;
        h hVarS2 = null;
        boolean z4 = true;
        while (true) {
            c cVar2 = cVar;
            if (sVar != null) {
                hVarS = s(bVar, cVar2, sVar, true, i4, i5);
            }
            if (sVar3 != null) {
                hVarS2 = s(bVar, cVar2, sVar3, false, i4, i5);
            }
            f fVarV = v(hVarS, hVarS2);
            if (fVarV == null) {
                throw m.a();
            }
            cVar = fVarV.m();
            if (!z4 || cVar == null || (cVar.g() >= cVar2.g() && cVar.e() <= cVar2.e())) {
                fVarV.p(cVar2);
                int iJ = fVarV.j() + 1;
                fVarV.q(0, hVarS);
                fVarV.q(iJ, hVarS2);
                boolean z5 = hVarS != null;
                int iMin = i4;
                int iMax = i5;
                for (int i9 = 1; i9 <= iJ; i9++) {
                    int i10 = z5 ? i9 : iJ - i9;
                    if (fVarV.n(i10) == null) {
                        g hVar = (i10 == 0 || i10 == iJ) ? new h(cVar2, i10 == 0) : new g(cVar2);
                        fVarV.q(i10, hVar);
                        int i11 = -1;
                        int iG = cVar2.g();
                        int i12 = -1;
                        while (iG <= cVar2.e()) {
                            int iT = t(fVarV, i10, iG, z5);
                            if (iT < 0 || iT > cVar2.d()) {
                                if (i12 != i11) {
                                    i8 = i12;
                                } else {
                                    i6 = iG;
                                    i7 = i11;
                                }
                                i12 = i12;
                                iG = i6 + 1;
                                i11 = i7;
                            } else {
                                i8 = iT;
                            }
                            int i13 = iG;
                            i7 = i11;
                            d dVarK = k(bVar, cVar2.f(), cVar2.d(), z5, i8, i13, iMin, iMax);
                            i6 = i13;
                            if (dVarK != null) {
                                hVar.f(i6, dVarK);
                                iMin = Math.min(iMin, dVarK.f());
                                iMax = Math.max(iMax, dVarK.f());
                                i12 = i8;
                            } else {
                                i12 = i12;
                            }
                            iG = i6 + 1;
                            i11 = i7;
                        }
                    }
                }
                return g(fVarV);
            }
            z4 = false;
        }
    }

    private static n1.e j(int[] iArr, int i4, int[] iArr2) throws g1.h, g1.d {
        if (iArr.length == 0) {
            throw g1.h.a();
        }
        int i5 = 1 << (i4 + 1);
        int iE = e(iArr, iArr2, i5);
        w(iArr, i5);
        n1.e eVarB = e.b(iArr, String.valueOf(i4));
        eVarB.k(Integer.valueOf(iE));
        eVarB.j(Integer.valueOf(iArr2.length));
        return eVarB;
    }

    private static d k(n1.b bVar, int i4, int i5, boolean z4, int i6, int i7, int i8, int i9) {
        int i10;
        int iD;
        int iA;
        int iC = c(bVar, i4, i5, z4, i6, i7);
        int[] iArrQ = q(bVar, i4, i5, z4, iC, i7);
        if (iArrQ == null) {
            return null;
        }
        int iD2 = o1.a.d(iArrQ);
        if (z4) {
            i10 = iC + iD2;
        } else {
            for (int i11 = 0; i11 < iArrQ.length / 2; i11++) {
                int i12 = iArrQ[i11];
                iArrQ[i11] = iArrQ[(iArrQ.length - 1) - i11];
                iArrQ[(iArrQ.length - 1) - i11] = i12;
            }
            iC -= iD2;
            i10 = iC;
        }
        if (d(iD2, i8, i9) && (iA = a2.a.a((iD = i.d(iArrQ)))) != -1) {
            return new d(iC, i10, n(iD), iA);
        }
        return null;
    }

    private static a l(h hVar, h hVar2) {
        a aVarI;
        a aVarI2;
        if (hVar == null || (aVarI = hVar.i()) == null) {
            if (hVar2 == null) {
                return null;
            }
            return hVar2.i();
        }
        if (hVar2 == null || (aVarI2 = hVar2.i()) == null || aVarI.a() == aVarI2.a() || aVarI.b() == aVarI2.b() || aVarI.c() == aVarI2.c()) {
            return aVarI;
        }
        return null;
    }

    private static int[] m(int i4) {
        int[] iArr = new int[8];
        int i5 = 0;
        int i6 = 7;
        while (true) {
            int i7 = i4 & 1;
            if (i7 != i5) {
                i6--;
                if (i6 < 0) {
                    return iArr;
                }
                i5 = i7;
            }
            iArr[i6] = iArr[i6] + 1;
            i4 >>= 1;
        }
    }

    private static int n(int i4) {
        return o(m(i4));
    }

    private static int o(int[] iArr) {
        return ((((iArr[0] - iArr[2]) + iArr[4]) - iArr[6]) + 9) % 9;
    }

    private static int p(int[] iArr) {
        int iMax = -1;
        for (int i4 : iArr) {
            iMax = Math.max(iMax, i4);
        }
        return iMax;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0017 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:12:0x0019  */
    /* JADX WARN: Code duplicated, block: B:28:0x002f A[EDGE_INSN: B:28:0x002f->B:16:0x002f BREAK  A[LOOP:0: B:7:0x000e->B:31:0x000e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0028 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x001f A[SYNTHETIC] */
    private static int[] q(n1.b bVar, int i4, int i5, boolean z4, int i6, int i7) {
        int[] iArr = new int[8];
        int i8 = z4 ? 1 : -1;
        int i9 = 0;
        boolean z5 = z4;
        while (true) {
            if (!z4) {
                if (i6 < i4) {
                    break;
                }
                if (i9 < 8) {
                    break;
                    break;
                }
                if (bVar.e(i6, i7) == z5) {
                    iArr[i9] = iArr[i9] + 1;
                    i6 += i8;
                } else {
                    i9++;
                    z5 = !z5;
                }
            } else {
                if (i6 >= i5) {
                    break;
                }
                if (i9 < 8) {
                    break;
                }
                if (bVar.e(i6, i7) == z5) {
                    iArr[i9] = iArr[i9] + 1;
                    i6 += i8;
                } else {
                    i9++;
                    z5 = !z5;
                }
            }
        }
        if (i9 != 8) {
            if (z4) {
                i4 = i5;
            }
            if (i6 != i4 || i9 != 7) {
                return null;
            }
        }
        return iArr;
    }

    private static int r(int i4) {
        return 2 << i4;
    }

    private static h s(n1.b bVar, c cVar, s sVar, boolean z4, int i4, int i5) {
        h hVar = new h(cVar, z4);
        int i6 = 0;
        while (i6 < 2) {
            int i7 = i6 == 0 ? 1 : -1;
            int iC = (int) sVar.c();
            for (int iD = (int) sVar.d(); iD <= cVar.e() && iD >= cVar.g(); iD += i7) {
                d dVarK = k(bVar, 0, bVar.l(), z4, iC, iD, i4, i5);
                if (dVarK != null) {
                    hVar.f(iD, dVarK);
                    iC = z4 ? dVarK.d() : dVarK.b();
                }
            }
            i6++;
        }
        return hVar;
    }

    private static int t(f fVar, int i4, int i5, boolean z4) {
        int i6 = z4 ? 1 : -1;
        int i7 = i4 - i6;
        d dVarB = u(fVar, i7) ? fVar.n(i7).b(i5) : null;
        if (dVarB != null) {
            return z4 ? dVarB.b() : dVarB.d();
        }
        d dVarC = fVar.n(i4).c(i5);
        if (dVarC != null) {
            return z4 ? dVarC.d() : dVarC.b();
        }
        if (u(fVar, i7)) {
            dVarC = fVar.n(i7).c(i5);
        }
        if (dVarC != null) {
            return z4 ? dVarC.b() : dVarC.d();
        }
        int i8 = 0;
        while (true) {
            i4 -= i6;
            if (!u(fVar, i4)) {
                c cVarM = fVar.m();
                return z4 ? cVarM.f() : cVarM.d();
            }
            for (d dVar : fVar.n(i4).d()) {
                if (dVar != null) {
                    return (z4 ? dVar.b() : dVar.d()) + (i6 * i8 * (dVar.b() - dVar.d()));
                }
            }
            i8++;
        }
    }

    private static boolean u(f fVar, int i4) {
        return i4 >= 0 && i4 <= fVar.j() + 1;
    }

    private static f v(h hVar, h hVar2) {
        a aVarL;
        if ((hVar == null && hVar2 == null) || (aVarL = l(hVar, hVar2)) == null) {
            return null;
        }
        return new f(aVarL, c.j(a(hVar), a(hVar2)));
    }

    private static void w(int[] iArr, int i4) throws g1.h {
        if (iArr.length < 4) {
            throw g1.h.a();
        }
        int i5 = iArr[0];
        if (i5 > iArr.length) {
            throw g1.h.a();
        }
        if (i5 == 0) {
            if (i4 >= iArr.length) {
                throw g1.h.a();
            }
            iArr[0] = iArr.length - i4;
        }
    }
}
