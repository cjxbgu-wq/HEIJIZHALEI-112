package c2;

import g1.d;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f2445a = b.f2446f;

    private int[] b(c cVar) throws d {
        int iD = cVar.d();
        int[] iArr = new int[iD];
        int i4 = 0;
        for (int i5 = 1; i5 < this.f2445a.e() && i4 < iD; i5++) {
            if (cVar.b(i5) == 0) {
                iArr[i4] = this.f2445a.g(i5);
                i4++;
            }
        }
        if (i4 == iD) {
            return iArr;
        }
        throw d.a();
    }

    private int[] c(c cVar, c cVar2, int[] iArr) {
        int iD = cVar2.d();
        int[] iArr2 = new int[iD];
        for (int i4 = 1; i4 <= iD; i4++) {
            iArr2[iD - i4] = this.f2445a.i(i4, cVar2.c(i4));
        }
        c cVar3 = new c(this.f2445a, iArr2);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        for (int i5 = 0; i5 < length; i5++) {
            int iG = this.f2445a.g(iArr[i5]);
            iArr3[i5] = this.f2445a.i(this.f2445a.j(0, cVar.b(iG)), this.f2445a.g(cVar3.b(iG)));
        }
        return iArr3;
    }

    private c[] d(c cVar, c cVar2, int i4) throws d {
        if (cVar.d() < cVar2.d()) {
            cVar2 = cVar;
            cVar = cVar2;
        }
        c cVarF = this.f2445a.f();
        c cVarD = this.f2445a.d();
        while (true) {
            c cVar3 = cVar2;
            cVar2 = cVar;
            cVar = cVar3;
            c cVar4 = cVarD;
            c cVar5 = cVarF;
            cVarF = cVar4;
            if (cVar.d() < i4 / 2) {
                int iC = cVarF.c(0);
                if (iC == 0) {
                    throw d.a();
                }
                int iG = this.f2445a.g(iC);
                return new c[]{cVarF.f(iG), cVar.f(iG)};
            }
            if (cVar.e()) {
                throw d.a();
            }
            c cVarF2 = this.f2445a.f();
            int iG2 = this.f2445a.g(cVar.c(cVar.d()));
            while (cVar2.d() >= cVar.d() && !cVar2.e()) {
                int iD = cVar2.d() - cVar.d();
                int i5 = this.f2445a.i(cVar2.c(cVar2.d()), iG2);
                cVarF2 = cVarF2.a(this.f2445a.b(iD, i5));
                cVar2 = cVar2.j(cVar.h(iD, i5));
            }
            cVarD = cVarF2.g(cVarF).j(cVar5).i();
        }
    }

    public int a(int[] iArr, int i4, int[] iArr2) throws d {
        c cVar = new c(this.f2445a, iArr);
        int[] iArr3 = new int[i4];
        boolean z4 = false;
        for (int i5 = i4; i5 > 0; i5--) {
            int iB = cVar.b(this.f2445a.c(i5));
            iArr3[i4 - i5] = iB;
            if (iB != 0) {
                z4 = true;
            }
        }
        if (!z4) {
            return 0;
        }
        c cVarD = this.f2445a.d();
        if (iArr2 != null) {
            for (int i6 : iArr2) {
                int iC = this.f2445a.c((iArr.length - 1) - i6);
                b bVar = this.f2445a;
                cVarD = cVarD.g(new c(bVar, new int[]{bVar.j(0, iC), 1}));
            }
        }
        c[] cVarArrD = d(this.f2445a.b(i4, 1), new c(this.f2445a, iArr3), i4);
        c cVar2 = cVarArrD[0];
        c cVar3 = cVarArrD[1];
        int[] iArrB = b(cVar2);
        int[] iArrC = c(cVar3, cVar2, iArrB);
        for (int i7 = 0; i7 < iArrB.length; i7++) {
            int length = (iArr.length - 1) - this.f2445a.h(iArrB[i7]);
            if (length < 0) {
                throw d.a();
            }
            iArr[length] = this.f2445a.j(iArr[length], iArrC[i7]);
        }
        return iArrB.length;
    }
}
