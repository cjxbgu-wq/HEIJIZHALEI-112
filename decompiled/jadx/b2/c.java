package b2;

import g1.m;
import g1.s;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n1.b f2257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s f2258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s f2259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s f2260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s f2261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f2262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f2263g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f2264h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f2265i;

    c(c cVar) {
        this.f2257a = cVar.f2257a;
        this.f2258b = cVar.f2258b;
        this.f2259c = cVar.f2259c;
        this.f2260d = cVar.f2260d;
        this.f2261e = cVar.f2261e;
        this.f2262f = cVar.f2262f;
        this.f2263g = cVar.f2263g;
        this.f2264h = cVar.f2264h;
        this.f2265i = cVar.f2265i;
    }

    c(n1.b bVar, s sVar, s sVar2, s sVar3, s sVar4) throws m {
        boolean z4 = sVar == null || sVar2 == null;
        boolean z5 = sVar3 == null || sVar4 == null;
        if (z4 && z5) {
            throw m.a();
        }
        if (z4) {
            sVar = new s(0.0f, sVar3.d());
            sVar2 = new s(0.0f, sVar4.d());
        } else if (z5) {
            sVar3 = new s(bVar.l() - 1, sVar.d());
            sVar4 = new s(bVar.l() - 1, sVar2.d());
        }
        this.f2257a = bVar;
        this.f2258b = sVar;
        this.f2259c = sVar2;
        this.f2260d = sVar3;
        this.f2261e = sVar4;
        this.f2262f = (int) Math.min(sVar.c(), sVar2.c());
        this.f2263g = (int) Math.max(sVar3.c(), sVar4.c());
        this.f2264h = (int) Math.min(sVar.d(), sVar3.d());
        this.f2265i = (int) Math.max(sVar2.d(), sVar4.d());
    }

    static c j(c cVar, c cVar2) {
        if (cVar == null) {
            return cVar2;
        }
        return cVar2 == null ? cVar : new c(cVar.f2257a, cVar.f2258b, cVar.f2259c, cVar2.f2260d, cVar2.f2261e);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0033 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0035  */
    /* JADX WARN: Code duplicated, block: B:19:0x003a  */
    /* JADX WARN: Code duplicated, block: B:22:0x004a  */
    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    /* JADX WARN: Code duplicated, block: B:27:0x0067  */
    c a(int i4, int i5, boolean z4) {
        s sVar;
        s sVar2;
        s sVar3;
        s sVar4;
        s sVar5;
        int iD;
        s sVar6;
        s sVar7 = this.f2258b;
        s sVar8 = this.f2259c;
        s sVar9 = this.f2260d;
        s sVar10 = this.f2261e;
        if (i4 > 0) {
            s sVar11 = z4 ? sVar7 : sVar9;
            int iD2 = ((int) sVar11.d()) - i4;
            if (iD2 < 0) {
                iD2 = 0;
            }
            s sVar12 = new s(sVar11.c(), iD2);
            if (z4) {
                sVar = sVar12;
            } else {
                sVar2 = sVar12;
                sVar = sVar7;
            }
            if (i5 > 0) {
                if (z4) {
                    sVar5 = this.f2259c;
                } else {
                    sVar5 = this.f2261e;
                }
                iD = ((int) sVar5.d()) + i5;
                if (iD >= this.f2257a.h()) {
                    iD = this.f2257a.h() - 1;
                }
                sVar6 = new s(sVar5.c(), iD);
                if (z4) {
                    sVar3 = sVar6;
                } else {
                    sVar4 = sVar6;
                    sVar3 = sVar8;
                }
                return new c(this.f2257a, sVar, sVar3, sVar2, sVar4);
            }
            sVar3 = sVar8;
            sVar4 = sVar10;
            return new c(this.f2257a, sVar, sVar3, sVar2, sVar4);
        }
        sVar = sVar7;
        sVar2 = sVar9;
        if (i5 > 0) {
            if (z4) {
                sVar5 = this.f2259c;
            } else {
                sVar5 = this.f2261e;
            }
            iD = ((int) sVar5.d()) + i5;
            if (iD >= this.f2257a.h()) {
                iD = this.f2257a.h() - 1;
            }
            sVar6 = new s(sVar5.c(), iD);
            if (z4) {
                sVar3 = sVar6;
            } else {
                sVar4 = sVar6;
                sVar3 = sVar8;
            }
            return new c(this.f2257a, sVar, sVar3, sVar2, sVar4);
        }
        sVar3 = sVar8;
        sVar4 = sVar10;
        return new c(this.f2257a, sVar, sVar3, sVar2, sVar4);
    }

    s b() {
        return this.f2259c;
    }

    s c() {
        return this.f2261e;
    }

    int d() {
        return this.f2263g;
    }

    int e() {
        return this.f2265i;
    }

    int f() {
        return this.f2262f;
    }

    int g() {
        return this.f2264h;
    }

    s h() {
        return this.f2258b;
    }

    s i() {
        return this.f2260d;
    }
}
