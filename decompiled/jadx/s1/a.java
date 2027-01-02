package s1;

import g1.m;
import g1.s;
import n1.b;
import n1.g;
import n1.i;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f5884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o1.b f5885b;

    public a(b bVar) {
        this.f5884a = bVar;
        this.f5885b = new o1.b(bVar);
    }

    private s a(s[] sVarArr) {
        s sVar = sVarArr[0];
        s sVar2 = sVarArr[1];
        s sVar3 = sVarArr[2];
        s sVar4 = sVarArr[3];
        int iJ = j(sVar, sVar4);
        s sVarH = h(sVar, sVar2, (j(sVar2, sVar4) + 1) << 2);
        s sVarH2 = h(sVar3, sVar2, (iJ + 1) << 2);
        int iJ2 = j(sVarH, sVar4);
        int iJ3 = j(sVarH2, sVar4);
        float f4 = iJ2 + 1;
        s sVar5 = new s(sVar4.c() + ((sVar3.c() - sVar2.c()) / f4), sVar4.d() + ((sVar3.d() - sVar2.d()) / f4));
        float f5 = iJ3 + 1;
        s sVar6 = new s(sVar4.c() + ((sVar.c() - sVar2.c()) / f5), sVar4.d() + ((sVar.d() - sVar2.d()) / f5));
        if (e(sVar5)) {
            return (e(sVar6) && j(sVarH, sVar5) + j(sVarH2, sVar5) <= j(sVarH, sVar6) + j(sVarH2, sVar6)) ? sVar6 : sVar5;
        }
        if (e(sVar6)) {
            return sVar6;
        }
        return null;
    }

    private s[] c(s[] sVarArr) {
        s sVar = sVarArr[0];
        s sVar2 = sVarArr[1];
        s sVar3 = sVarArr[3];
        s sVar4 = sVarArr[2];
        int iJ = j(sVar, sVar2);
        int iJ2 = j(sVar2, sVar3);
        int iJ3 = j(sVar3, sVar4);
        int iJ4 = j(sVar4, sVar);
        s[] sVarArr2 = {sVar4, sVar, sVar2, sVar3};
        if (iJ > iJ2) {
            sVarArr2[0] = sVar;
            sVarArr2[1] = sVar2;
            sVarArr2[2] = sVar3;
            sVarArr2[3] = sVar4;
            iJ = iJ2;
        }
        if (iJ > iJ3) {
            sVarArr2[0] = sVar2;
            sVarArr2[1] = sVar3;
            sVarArr2[2] = sVar4;
            sVarArr2[3] = sVar;
        } else {
            iJ3 = iJ;
        }
        if (iJ3 > iJ4) {
            sVarArr2[0] = sVar3;
            sVarArr2[1] = sVar4;
            sVarArr2[2] = sVar;
            sVarArr2[3] = sVar2;
        }
        return sVarArr2;
    }

    private s[] d(s[] sVarArr) {
        s sVar = sVarArr[0];
        s sVar2 = sVarArr[1];
        s sVar3 = sVarArr[2];
        s sVar4 = sVarArr[3];
        int iJ = (j(sVar, sVar4) + 1) << 2;
        if (j(h(sVar2, sVar3, iJ), sVar) < j(h(sVar3, sVar2, iJ), sVar4)) {
            sVarArr[0] = sVar;
            sVarArr[1] = sVar2;
            sVarArr[2] = sVar3;
            sVarArr[3] = sVar4;
        } else {
            sVarArr[0] = sVar2;
            sVarArr[1] = sVar3;
            sVarArr[2] = sVar4;
            sVarArr[3] = sVar;
        }
        return sVarArr;
    }

    private boolean e(s sVar) {
        return sVar.c() >= 0.0f && sVar.c() < ((float) this.f5884a.l()) && sVar.d() > 0.0f && sVar.d() < ((float) this.f5884a.h());
    }

    private static s f(s sVar, float f4, float f5) {
        float fC = sVar.c();
        float fD = sVar.d();
        return new s(fC < f4 ? fC - 1.0f : fC + 1.0f, fD < f5 ? fD - 1.0f : fD + 1.0f);
    }

    private static b g(b bVar, s sVar, s sVar2, s sVar3, s sVar4, int i4, int i5) {
        float f4 = i4 - 0.5f;
        float f5 = i5 - 0.5f;
        return i.b().c(bVar, i4, i5, 0.5f, 0.5f, f4, 0.5f, f4, f5, 0.5f, f5, sVar.c(), sVar.d(), sVar4.c(), sVar4.d(), sVar3.c(), sVar3.d(), sVar2.c(), sVar2.d());
    }

    private static s h(s sVar, s sVar2, int i4) {
        float f4 = i4 + 1;
        return new s(sVar.c() + ((sVar2.c() - sVar.c()) / f4), sVar.d() + ((sVar2.d() - sVar.d()) / f4));
    }

    private s[] i(s[] sVarArr) {
        s sVar = sVarArr[0];
        s sVar2 = sVarArr[1];
        s sVar3 = sVarArr[2];
        s sVar4 = sVarArr[3];
        int iJ = j(sVar, sVar4) + 1;
        s sVarH = h(sVar, sVar2, (j(sVar3, sVar4) + 1) << 2);
        s sVarH2 = h(sVar3, sVar2, iJ << 2);
        int iJ2 = j(sVarH, sVar4) + 1;
        int iJ3 = j(sVarH2, sVar4) + 1;
        if ((iJ2 & 1) == 1) {
            iJ2++;
        }
        if ((iJ3 & 1) == 1) {
            iJ3++;
        }
        float fC = (((sVar.c() + sVar2.c()) + sVar3.c()) + sVar4.c()) / 4.0f;
        float fD = (((sVar.d() + sVar2.d()) + sVar3.d()) + sVar4.d()) / 4.0f;
        s sVarF = f(sVar, fC, fD);
        s sVarF2 = f(sVar2, fC, fD);
        s sVarF3 = f(sVar3, fC, fD);
        s sVarF4 = f(sVar4, fC, fD);
        int i4 = iJ3 << 2;
        int i5 = iJ2 << 2;
        return new s[]{h(h(sVarF, sVarF2, i4), sVarF4, i5), h(h(sVarF2, sVarF, i4), sVarF3, i5), h(h(sVarF3, sVarF4, i4), sVarF2, i5), h(h(sVarF4, sVarF3, i4), sVarF, i5)};
    }

    private int j(s sVar, s sVar2) {
        int iC = (int) sVar.c();
        int iD = (int) sVar.d();
        int iC2 = (int) sVar2.c();
        int iD2 = (int) sVar2.d();
        int i4 = 0;
        boolean z4 = Math.abs(iD2 - iD) > Math.abs(iC2 - iC);
        if (z4) {
            iD = iC;
            iC = iD;
            iD2 = iC2;
            iC2 = iD2;
        }
        int iAbs = Math.abs(iC2 - iC);
        int iAbs2 = Math.abs(iD2 - iD);
        int i5 = (-iAbs) / 2;
        int i6 = iD < iD2 ? 1 : -1;
        int i7 = iC >= iC2 ? -1 : 1;
        boolean zE = this.f5884a.e(z4 ? iD : iC, z4 ? iC : iD);
        while (iC != iC2) {
            boolean zE2 = this.f5884a.e(z4 ? iD : iC, z4 ? iC : iD);
            if (zE2 != zE) {
                i4++;
                zE = zE2;
            }
            i5 += iAbs2;
            if (i5 > 0) {
                if (iD == iD2) {
                    break;
                }
                iD += i6;
                i5 -= iAbs;
            }
            iC += i7;
        }
        return i4;
    }

    public g b() throws m {
        int iMax;
        int i4;
        s[] sVarArrD = d(c(this.f5885b.c()));
        sVarArrD[3] = a(sVarArrD);
        if (sVarArrD[3] == null) {
            throw m.a();
        }
        s[] sVarArrI = i(sVarArrD);
        s sVar = sVarArrI[0];
        s sVar2 = sVarArrI[1];
        s sVar3 = sVarArrI[2];
        s sVar4 = sVarArrI[3];
        int iJ = j(sVar, sVar4) + 1;
        int iJ2 = j(sVar3, sVar4) + 1;
        if ((iJ & 1) == 1) {
            iJ++;
        }
        if ((iJ2 & 1) == 1) {
            iJ2++;
        }
        if (iJ * 4 >= iJ2 * 7 || iJ2 * 4 >= iJ * 7) {
            iMax = iJ;
            i4 = iJ2;
        } else {
            iMax = Math.max(iJ, iJ2);
            i4 = iMax;
        }
        return new g(g(this.f5884a, sVar, sVar2, sVar3, sVar4, iMax, i4), new s[]{sVar, sVar2, sVar3, sVar4});
    }
}
