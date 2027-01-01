package h2;

import g1.h;
import g1.m;
import g1.s;
import g1.t;
import g2.j;
import java.util.Map;
import n1.g;
import n1.i;
import n1.k;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n1.b f4087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private t f4088b;

    public c(n1.b bVar) {
        this.f4087a = bVar;
    }

    private float b(s sVar, s sVar2) {
        float fJ = j((int) sVar.c(), (int) sVar.d(), (int) sVar2.c(), (int) sVar2.d());
        float fJ2 = j((int) sVar2.c(), (int) sVar2.d(), (int) sVar.c(), (int) sVar.d());
        if (Float.isNaN(fJ)) {
            return fJ2 / 7.0f;
        }
        return Float.isNaN(fJ2) ? fJ / 7.0f : (fJ + fJ2) / 14.0f;
    }

    private static int c(s sVar, s sVar2, s sVar3, float f4) throws m {
        int iC = ((o1.a.c(s.b(sVar, sVar2) / f4) + o1.a.c(s.b(sVar, sVar3) / f4)) / 2) + 7;
        int i4 = iC & 3;
        if (i4 == 0) {
            return iC + 1;
        }
        if (i4 == 2) {
            return iC - 1;
        }
        if (i4 != 3) {
            return iC;
        }
        throw m.a();
    }

    private static k d(s sVar, s sVar2, s sVar3, s sVar4, int i4) {
        float fC;
        float fD;
        float f4;
        float f5 = i4 - 3.5f;
        if (sVar4 != null) {
            fC = sVar4.c();
            fD = sVar4.d();
            f4 = f5 - 3.0f;
        } else {
            fC = (sVar2.c() - sVar.c()) + sVar3.c();
            fD = (sVar2.d() - sVar.d()) + sVar3.d();
            f4 = f5;
        }
        return k.b(3.5f, 3.5f, f5, 3.5f, f4, f4, 3.5f, f5, sVar.c(), sVar.d(), sVar2.c(), sVar2.d(), fC, fD, sVar3.c(), sVar3.d());
    }

    private static n1.b h(n1.b bVar, k kVar, int i4) {
        return i.b().d(bVar, i4, i4, kVar);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x009b  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a2 A[RETURN] */
    private float i(int i4, int i5, int i6, int i7) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13 = 1;
        boolean z4 = Math.abs(i7 - i5) > Math.abs(i6 - i4);
        if (z4) {
            i9 = i4;
            i8 = i5;
            i11 = i6;
            i10 = i7;
        } else {
            i8 = i4;
            i9 = i5;
            i10 = i6;
            i11 = i7;
        }
        int iAbs = Math.abs(i10 - i8);
        int iAbs2 = Math.abs(i11 - i9);
        int i14 = 2;
        int i15 = (-iAbs) / 2;
        int i16 = i8 < i10 ? 1 : -1;
        int i17 = i9 < i11 ? 1 : -1;
        int i18 = i10 + i16;
        int i19 = i8;
        int i20 = i9;
        int i21 = 0;
        while (i19 != i18) {
            if ((i21 == i13 ? i13 : 0) == this.f4087a.e(z4 ? i20 : i19, z4 ? i19 : i20)) {
                if (i21 == 2) {
                    return o1.a.b(i19, i20, i8, i9);
                }
                i21++;
            }
            i15 += iAbs2;
            if (i15 > 0) {
                if (i20 == i11) {
                    i12 = 2;
                    if (i21 == i12) {
                        return o1.a.b(i18, i11, i8, i9);
                    }
                    return Float.NaN;
                }
                i20 += i17;
                i15 -= iAbs;
            }
            i19 += i16;
            i18 = i18;
            z4 = z4;
            i13 = 1;
            i14 = 2;
        }
        i18 = i18;
        i12 = i14;
        if (i21 == i12) {
            return o1.a.b(i18, i11, i8, i9);
        }
        return Float.NaN;
    }

    private float j(int i4, int i5, int i6, int i7) {
        float fL;
        float fH;
        float fI = i(i4, i5, i6, i7);
        int iL = i4 - (i6 - i4);
        int iH = 0;
        if (iL < 0) {
            fL = i4 / (i4 - iL);
            iL = 0;
        } else if (iL >= this.f4087a.l()) {
            fL = ((this.f4087a.l() - 1) - i4) / (iL - i4);
            iL = this.f4087a.l() - 1;
        } else {
            fL = 1.0f;
        }
        float f4 = i5;
        int i8 = (int) (f4 - ((i7 - i5) * fL));
        if (i8 < 0) {
            fH = f4 / (i5 - i8);
        } else if (i8 >= this.f4087a.h()) {
            fH = ((this.f4087a.h() - 1) - i5) / (i8 - i5);
            iH = this.f4087a.h() - 1;
        } else {
            iH = i8;
            fH = 1.0f;
        }
        return (fI + i(i4, i5, (int) (i4 + ((iL - i4) * fH)), iH)) - 1.0f;
    }

    protected final float a(s sVar, s sVar2, s sVar3) {
        return (b(sVar, sVar2) + b(sVar, sVar3)) / 2.0f;
    }

    public final g e(Map<g1.e, ?> map) {
        this.f4088b = map == null ? null : (t) map.get(g1.e.NEED_RESULT_POINT_CALLBACK);
        return g(new e(this.f4087a, this.f4088b).g(map));
    }

    protected final a f(float f4, int i4, int i5, float f5) throws m {
        int i6 = (int) (f5 * f4);
        int iMax = Math.max(0, i4 - i6);
        int iMin = Math.min(this.f4087a.l() - 1, i4 + i6) - iMax;
        float f6 = 3.0f * f4;
        if (iMin < f6) {
            throw m.a();
        }
        int iMax2 = Math.max(0, i5 - i6);
        int iMin2 = Math.min(this.f4087a.h() - 1, i5 + i6) - iMax2;
        if (iMin2 >= f6) {
            return new b(this.f4087a, iMax, iMax2, iMin, iMin2, f4, this.f4088b).c();
        }
        throw m.a();
    }

    protected final g g(f fVar) throws m, h {
        d dVarB = fVar.b();
        d dVarC = fVar.c();
        d dVarA = fVar.a();
        float fA = a(dVarB, dVarC, dVarA);
        if (fA < 1.0f) {
            throw m.a();
        }
        int iC = c(dVarB, dVarC, dVarA, fA);
        j jVarG = j.g(iC);
        int iE = jVarG.e() - 7;
        a aVarF = null;
        if (jVarG.d().length > 0) {
            float fC = (dVarC.c() - dVarB.c()) + dVarA.c();
            float fD = (dVarC.d() - dVarB.d()) + dVarA.d();
            float f4 = 1.0f - (3.0f / iE);
            int iC2 = (int) (dVarB.c() + ((fC - dVarB.c()) * f4));
            int iD = (int) (dVarB.d() + (f4 * (fD - dVarB.d())));
            for (int i4 = 4; i4 <= 16; i4 <<= 1) {
                try {
                    aVarF = f(fA, iC2, iD, i4);
                    break;
                } catch (m unused) {
                }
            }
        }
        return new g(h(this.f4087a, d(dVarB, dVarC, dVarA, aVarF, iC), iC), aVarF == null ? new s[]{dVarA, dVarB, dVarC} : new s[]{dVarA, dVarB, dVarC, aVarF});
    }
}
