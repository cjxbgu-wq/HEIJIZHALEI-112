package p1;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f5429a;

    public c(a aVar) {
        this.f5429a = aVar;
    }

    private int[] b(b bVar) throws e {
        int iF = bVar.f();
        int i4 = 0;
        if (iF == 1) {
            return new int[]{bVar.d(1)};
        }
        int[] iArr = new int[iF];
        for (int i5 = 1; i5 < this.f5429a.f() && i4 < iF; i5++) {
            if (bVar.c(i5) == 0) {
                iArr[i4] = this.f5429a.h(i5);
                i4++;
            }
        }
        if (i4 == iF) {
            return iArr;
        }
        throw new e("Error locator degree does not match number of roots");
    }

    private int[] c(b bVar, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i4 = 0; i4 < length; i4++) {
            int iH = this.f5429a.h(iArr[i4]);
            int iJ = 1;
            for (int i5 = 0; i5 < length; i5++) {
                if (i4 != i5) {
                    int iJ2 = this.f5429a.j(iArr[i5], iH);
                    iJ = this.f5429a.j(iJ, (iJ2 & 1) == 0 ? iJ2 | 1 : iJ2 & (-2));
                }
            }
            iArr2[i4] = this.f5429a.j(bVar.c(iH), this.f5429a.h(iJ));
            if (this.f5429a.d() != 0) {
                iArr2[i4] = this.f5429a.j(iArr2[i4], iH);
            }
        }
        return iArr2;
    }

    private b[] d(b bVar, b bVar2, int i4) throws e {
        if (bVar.f() < bVar2.f()) {
            bVar2 = bVar;
            bVar = bVar2;
        }
        b bVarG = this.f5429a.g();
        b bVarE = this.f5429a.e();
        do {
            b bVar3 = bVar2;
            bVar2 = bVar;
            bVar = bVar3;
            b bVar4 = bVarE;
            b bVar5 = bVarG;
            bVarG = bVar4;
            if (bVar.f() < i4 / 2) {
                int iD = bVarG.d(0);
                if (iD == 0) {
                    throw new e("sigmaTilde(0) was zero");
                }
                int iH = this.f5429a.h(iD);
                return new b[]{bVarG.h(iH), bVar.h(iH)};
            }
            if (bVar.g()) {
                throw new e("r_{i-1} was zero");
            }
            b bVarG2 = this.f5429a.g();
            int iH2 = this.f5429a.h(bVar.d(bVar.f()));
            while (bVar2.f() >= bVar.f() && !bVar2.g()) {
                int iF = bVar2.f() - bVar.f();
                int iJ = this.f5429a.j(bVar2.d(bVar2.f()), iH2);
                bVarG2 = bVarG2.a(this.f5429a.b(iF, iJ));
                bVar2 = bVar2.a(bVar.j(iF, iJ));
            }
            bVarE = bVarG2.i(bVarG).a(bVar5);
        } while (bVar2.f() < bVar.f());
        throw new IllegalStateException("Division algorithm failed to reduce polynomial?");
    }

    public void a(int[] iArr, int i4) throws e {
        b bVar = new b(this.f5429a, iArr);
        int[] iArr2 = new int[i4];
        boolean z4 = true;
        for (int i5 = 0; i5 < i4; i5++) {
            a aVar = this.f5429a;
            int iC = bVar.c(aVar.c(aVar.d() + i5));
            iArr2[(i4 - 1) - i5] = iC;
            if (iC != 0) {
                z4 = false;
            }
        }
        if (z4) {
            return;
        }
        b[] bVarArrD = d(this.f5429a.b(i4, 1), new b(this.f5429a, iArr2), i4);
        b bVar2 = bVarArrD[0];
        b bVar3 = bVarArrD[1];
        int[] iArrB = b(bVar2);
        int[] iArrC = c(bVar3, iArrB);
        for (int i6 = 0; i6 < iArrB.length; i6++) {
            int length = (iArr.length - 1) - this.f5429a.i(iArrB[i6]);
            if (length < 0) {
                throw new e("Bad error location");
            }
            iArr[length] = a.a(iArr[length], iArrC[i6]);
        }
    }
}
