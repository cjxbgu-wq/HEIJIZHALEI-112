package b2;

import g1.s;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class h extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f2288c;

    h(c cVar, boolean z4) {
        super(cVar);
        this.f2288c = z4;
    }

    private void h(a aVar) {
        c cVarA = a();
        s sVarH = this.f2288c ? cVarA.h() : cVarA.i();
        s sVarB = this.f2288c ? cVarA.b() : cVarA.c();
        int iE = e((int) sVarB.d());
        d[] dVarArrD = d();
        int iC = -1;
        int i4 = 0;
        int iMax = 1;
        for (int iE2 = e((int) sVarH.d()); iE2 < iE; iE2++) {
            if (dVarArrD[iE2] != null) {
                d dVar = dVarArrD[iE2];
                dVar.j();
                int iC2 = dVar.c() - iC;
                if (iC2 == 0) {
                    i4++;
                } else {
                    if (iC2 == 1) {
                        iMax = Math.max(iMax, i4);
                    } else if (dVar.c() >= aVar.c()) {
                        dVarArrD[iE2] = null;
                    }
                    iC = dVar.c();
                    i4 = 1;
                }
            }
        }
    }

    private void l(d[] dVarArr, a aVar) {
        for (int i4 = 0; i4 < dVarArr.length; i4++) {
            d dVar = dVarArr[i4];
            if (dVarArr[i4] != null) {
                int iE = dVar.e() % 30;
                int iC = dVar.c();
                if (iC > aVar.c()) {
                    dVarArr[i4] = null;
                } else {
                    if (!this.f2288c) {
                        iC += 2;
                    }
                    int i5 = iC % 3;
                    if (i5 != 0) {
                        if (i5 != 1) {
                            if (i5 == 2 && iE + 1 != aVar.a()) {
                                dVarArr[i4] = null;
                            }
                        } else if (iE / 3 != aVar.b() || iE % 3 != aVar.d()) {
                            dVarArr[i4] = null;
                        }
                    } else if ((iE * 3) + 1 != aVar.e()) {
                        dVarArr[i4] = null;
                    }
                }
            }
        }
    }

    private void m() {
        for (d dVar : d()) {
            if (dVar != null) {
                dVar.j();
            }
        }
    }

    void g(a aVar) {
        d[] dVarArrD = d();
        m();
        l(dVarArrD, aVar);
        c cVarA = a();
        s sVarH = this.f2288c ? cVarA.h() : cVarA.i();
        s sVarB = this.f2288c ? cVarA.b() : cVarA.c();
        int iE = e((int) sVarH.d());
        int iE2 = e((int) sVarB.d());
        int iC = -1;
        int i4 = 0;
        int iMax = 1;
        while (iE < iE2) {
            if (dVarArrD[iE] != null) {
                d dVar = dVarArrD[iE];
                int iC2 = dVar.c() - iC;
                if (iC2 == 0) {
                    i4++;
                } else {
                    if (iC2 == 1) {
                        iMax = Math.max(iMax, i4);
                    } else if (iC2 < 0 || dVar.c() >= aVar.c() || iC2 > iE) {
                        dVarArrD[iE] = null;
                    } else {
                        if (iMax > 2) {
                            iC2 *= iMax - 2;
                        }
                        boolean z4 = iC2 >= iE;
                        for (int i5 = 1; i5 <= iC2 && !z4; i5++) {
                            z4 = dVarArrD[iE - i5] != null;
                        }
                        if (z4) {
                            dVarArrD[iE] = null;
                        }
                    }
                    iC = dVar.c();
                    i4 = 1;
                }
            }
            iE++;
        }
    }

    a i() {
        d[] dVarArrD = d();
        b bVar = new b();
        b bVar2 = new b();
        b bVar3 = new b();
        b bVar4 = new b();
        for (d dVar : dVarArrD) {
            if (dVar != null) {
                dVar.j();
                int iE = dVar.e() % 30;
                int iC = dVar.c();
                if (!this.f2288c) {
                    iC += 2;
                }
                int i4 = iC % 3;
                if (i4 == 0) {
                    bVar2.b((iE * 3) + 1);
                } else if (i4 == 1) {
                    bVar4.b(iE / 3);
                    bVar3.b(iE % 3);
                } else if (i4 == 2) {
                    bVar.b(iE + 1);
                }
            }
        }
        if (bVar.a().length == 0 || bVar2.a().length == 0 || bVar3.a().length == 0 || bVar4.a().length == 0 || bVar.a()[0] <= 0 || bVar2.a()[0] + bVar3.a()[0] < 3 || bVar2.a()[0] + bVar3.a()[0] > 90) {
            return null;
        }
        a aVar = new a(bVar.a()[0], bVar2.a()[0], bVar3.a()[0], bVar4.a()[0]);
        l(dVarArrD, aVar);
        return aVar;
    }

    int[] j() {
        int iC;
        a aVarI = i();
        if (aVarI == null) {
            return null;
        }
        h(aVarI);
        int iC2 = aVarI.c();
        int[] iArr = new int[iC2];
        for (d dVar : d()) {
            if (dVar != null && (iC = dVar.c()) < iC2) {
                iArr[iC] = iArr[iC] + 1;
            }
        }
        return iArr;
    }

    boolean k() {
        return this.f2288c;
    }

    @Override // b2.g
    public String toString() {
        return "IsLeft: " + this.f2288c + '\n' + super.toString();
    }
}
