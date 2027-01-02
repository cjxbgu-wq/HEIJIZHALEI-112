package j1;

import g1.m;
import g1.s;
import n1.b;
import n1.i;
import p1.c;
import p1.e;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f4180g = {3808, 476, 2107, 1799};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f4181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4184d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4185e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f4186f;

    /* JADX INFO: renamed from: j1.a$a, reason: collision with other inner class name */
    static final class C0050a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f4187a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f4188b;

        C0050a(int i4, int i5) {
            this.f4187a = i4;
            this.f4188b = i5;
        }

        int a() {
            return this.f4187a;
        }

        int b() {
            return this.f4188b;
        }

        s c() {
            return new s(this.f4187a, this.f4188b);
        }

        public String toString() {
            return "<" + this.f4187a + ' ' + this.f4188b + '>';
        }
    }

    public a(b bVar) {
        this.f4181a = bVar;
    }

    private static float b(s sVar, s sVar2) {
        return o1.a.a(sVar.c(), sVar.d(), sVar2.c(), sVar2.d());
    }

    private static float c(C0050a c0050a, C0050a c0050a2) {
        return o1.a.b(c0050a.a(), c0050a.b(), c0050a2.a(), c0050a2.b());
    }

    private static s[] d(s[] sVarArr, int i4, int i5) {
        float f4 = i5 / (i4 * 2.0f);
        float fC = sVarArr[0].c() - sVarArr[2].c();
        float fD = sVarArr[0].d() - sVarArr[2].d();
        float fC2 = (sVarArr[0].c() + sVarArr[2].c()) / 2.0f;
        float fD2 = (sVarArr[0].d() + sVarArr[2].d()) / 2.0f;
        float f5 = fC * f4;
        float f6 = fD * f4;
        s sVar = new s(fC2 + f5, fD2 + f6);
        s sVar2 = new s(fC2 - f5, fD2 - f6);
        float fC3 = sVarArr[1].c() - sVarArr[3].c();
        float fD3 = sVarArr[1].d() - sVarArr[3].d();
        float fC4 = (sVarArr[1].c() + sVarArr[3].c()) / 2.0f;
        float fD4 = (sVarArr[1].d() + sVarArr[3].d()) / 2.0f;
        float f7 = fC3 * f4;
        float f8 = f4 * fD3;
        return new s[]{sVar, new s(fC4 + f7, fD4 + f8), sVar2, new s(fC4 - f7, fD4 - f8)};
    }

    private void e(s[] sVarArr) throws m {
        int i4;
        long j4;
        long j5;
        if (!o(sVarArr[0]) || !o(sVarArr[1]) || !o(sVarArr[2]) || !o(sVarArr[3])) {
            throw m.a();
        }
        int i5 = this.f4185e * 2;
        int[] iArr = {r(sVarArr[0], sVarArr[1], i5), r(sVarArr[1], sVarArr[2], i5), r(sVarArr[2], sVarArr[3], i5), r(sVarArr[3], sVarArr[0], i5)};
        this.f4186f = m(iArr, i5);
        long j6 = 0;
        for (int i6 = 0; i6 < 4; i6++) {
            int i7 = iArr[(this.f4186f + i6) % 4];
            if (this.f4182b) {
                j4 = j6 << 7;
                j5 = (i7 >> 1) & 127;
            } else {
                j4 = j6 << 10;
                j5 = ((i7 >> 2) & 992) + ((i7 >> 1) & 31);
            }
            j6 = j4 + j5;
        }
        int iH = h(j6, this.f4182b);
        if (this.f4182b) {
            this.f4183c = (iH >> 6) + 1;
            i4 = iH & 63;
        } else {
            this.f4183c = (iH >> 11) + 1;
            i4 = iH & 2047;
        }
        this.f4184d = i4 + 1;
    }

    private s[] f(C0050a c0050a) throws m {
        this.f4185e = 1;
        C0050a c0050a2 = c0050a;
        C0050a c0050a3 = c0050a2;
        C0050a c0050a4 = c0050a3;
        boolean z4 = true;
        while (this.f4185e < 9) {
            C0050a c0050aJ = j(c0050a, z4, 1, -1);
            C0050a c0050aJ2 = j(c0050a2, z4, 1, 1);
            C0050a c0050aJ3 = j(c0050a3, z4, -1, 1);
            C0050a c0050aJ4 = j(c0050a4, z4, -1, -1);
            if (this.f4185e > 2) {
                double dC = (c(c0050aJ4, c0050aJ) * this.f4185e) / (c(c0050a4, c0050a) * (this.f4185e + 2));
                if (dC < 0.75d || dC > 1.25d || !p(c0050aJ, c0050aJ2, c0050aJ3, c0050aJ4)) {
                    break;
                }
            }
            z4 = !z4;
            this.f4185e++;
            c0050a4 = c0050aJ4;
            c0050a = c0050aJ;
            c0050a2 = c0050aJ2;
            c0050a3 = c0050aJ3;
        }
        int i4 = this.f4185e;
        if (i4 != 5 && i4 != 7) {
            throw m.a();
        }
        this.f4182b = i4 == 5;
        s[] sVarArr = {new s(c0050a.a() + 0.5f, c0050a.b() - 0.5f), new s(c0050a2.a() + 0.5f, c0050a2.b() + 0.5f), new s(c0050a3.a() - 0.5f, c0050a3.b() + 0.5f), new s(c0050a4.a() - 0.5f, c0050a4.b() - 0.5f)};
        int i5 = this.f4185e;
        return d(sVarArr, (i5 * 2) - 3, i5 * 2);
    }

    private int g(C0050a c0050a, C0050a c0050a2) {
        float fC = c(c0050a, c0050a2);
        float fA = (c0050a2.a() - c0050a.a()) / fC;
        float fB = (c0050a2.b() - c0050a.b()) / fC;
        float fA2 = c0050a.a();
        float fB2 = c0050a.b();
        boolean zE = this.f4181a.e(c0050a.a(), c0050a.b());
        int iCeil = (int) Math.ceil(fC);
        int i4 = 0;
        for (int i5 = 0; i5 < iCeil; i5++) {
            fA2 += fA;
            fB2 += fB;
            if (this.f4181a.e(o1.a.c(fA2), o1.a.c(fB2)) != zE) {
                i4++;
            }
        }
        float f4 = i4 / fC;
        if (f4 <= 0.1f || f4 >= 0.9f) {
            return (f4 <= 0.1f) == zE ? 1 : -1;
        }
        return 0;
    }

    private static int h(long j4, boolean z4) throws m {
        int i4;
        int i5;
        if (z4) {
            i4 = 7;
            i5 = 2;
        } else {
            i4 = 10;
            i5 = 4;
        }
        int i6 = i4 - i5;
        int[] iArr = new int[i4];
        for (int i7 = i4 - 1; i7 >= 0; i7--) {
            iArr[i7] = ((int) j4) & 15;
            j4 >>= 4;
        }
        try {
            new c(p1.a.f5415k).a(iArr, i6);
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                i8 = (i8 << 4) + iArr[i9];
            }
            return i8;
        } catch (e unused) {
            throw m.a();
        }
    }

    private int i() {
        if (this.f4182b) {
            return (this.f4183c * 4) + 11;
        }
        int i4 = this.f4183c;
        return i4 <= 4 ? (i4 * 4) + 15 : (i4 * 4) + ((((i4 - 4) / 8) + 1) * 2) + 15;
    }

    private C0050a j(C0050a c0050a, boolean z4, int i4, int i5) {
        int iA = c0050a.a() + i4;
        int iB = c0050a.b();
        while (true) {
            iB += i5;
            if (!n(iA, iB) || this.f4181a.e(iA, iB) != z4) {
                break;
            }
            iA += i4;
        }
        int i6 = iA - i4;
        int i7 = iB - i5;
        while (n(i6, i7) && this.f4181a.e(i6, i7) == z4) {
            i6 += i4;
        }
        int i8 = i6 - i4;
        while (n(i8, i7) && this.f4181a.e(i8, i7) == z4) {
            i7 += i5;
        }
        return new C0050a(i8, i7 - i5);
    }

    private C0050a k() {
        s sVarC;
        s sVar;
        s sVar2;
        s sVar3;
        s sVarC2;
        s sVarC3;
        s sVarC4;
        s sVarC5;
        try {
            s[] sVarArrC = new o1.b(this.f4181a).c();
            sVar2 = sVarArrC[0];
            sVar3 = sVarArrC[1];
            sVar = sVarArrC[2];
            sVarC = sVarArrC[3];
        } catch (m unused) {
            int iL = this.f4181a.l() / 2;
            int iH = this.f4181a.h() / 2;
            int i4 = iL + 7;
            int i5 = iH - 7;
            s sVarC6 = j(new C0050a(i4, i5), false, 1, -1).c();
            int i6 = iH + 7;
            s sVarC7 = j(new C0050a(i4, i6), false, 1, 1).c();
            int i7 = iL - 7;
            s sVarC8 = j(new C0050a(i7, i6), false, -1, 1).c();
            sVarC = j(new C0050a(i7, i5), false, -1, -1).c();
            sVar = sVarC8;
            sVar2 = sVarC6;
            sVar3 = sVarC7;
        }
        int iC = o1.a.c((((sVar2.c() + sVarC.c()) + sVar3.c()) + sVar.c()) / 4.0f);
        int iC2 = o1.a.c((((sVar2.d() + sVarC.d()) + sVar3.d()) + sVar.d()) / 4.0f);
        try {
            s[] sVarArrC2 = new o1.b(this.f4181a, 15, iC, iC2).c();
            sVarC2 = sVarArrC2[0];
            sVarC3 = sVarArrC2[1];
            sVarC4 = sVarArrC2[2];
            sVarC5 = sVarArrC2[3];
        } catch (m unused2) {
            int i8 = iC + 7;
            int i9 = iC2 - 7;
            sVarC2 = j(new C0050a(i8, i9), false, 1, -1).c();
            int i10 = iC2 + 7;
            sVarC3 = j(new C0050a(i8, i10), false, 1, 1).c();
            int i11 = iC - 7;
            sVarC4 = j(new C0050a(i11, i10), false, -1, 1).c();
            sVarC5 = j(new C0050a(i11, i9), false, -1, -1).c();
        }
        return new C0050a(o1.a.c((((sVarC2.c() + sVarC5.c()) + sVarC3.c()) + sVarC4.c()) / 4.0f), o1.a.c((((sVarC2.d() + sVarC5.d()) + sVarC3.d()) + sVarC4.d()) / 4.0f));
    }

    private s[] l(s[] sVarArr) {
        return d(sVarArr, this.f4185e * 2, i());
    }

    private static int m(int[] iArr, int i4) throws m {
        int i5 = 0;
        for (int i6 : iArr) {
            i5 = (i5 << 3) + ((i6 >> (i4 - 2)) << 1) + (i6 & 1);
        }
        int i7 = ((i5 & 1) << 11) + (i5 >> 1);
        for (int i8 = 0; i8 < 4; i8++) {
            if (Integer.bitCount(f4180g[i8] ^ i7) <= 2) {
                return i8;
            }
        }
        throw m.a();
    }

    private boolean n(int i4, int i5) {
        return i4 >= 0 && i4 < this.f4181a.l() && i5 > 0 && i5 < this.f4181a.h();
    }

    private boolean o(s sVar) {
        return n(o1.a.c(sVar.c()), o1.a.c(sVar.d()));
    }

    private boolean p(C0050a c0050a, C0050a c0050a2, C0050a c0050a3, C0050a c0050a4) {
        C0050a c0050a5 = new C0050a(c0050a.a() - 3, c0050a.b() + 3);
        C0050a c0050a6 = new C0050a(c0050a2.a() - 3, c0050a2.b() - 3);
        C0050a c0050a7 = new C0050a(c0050a3.a() + 3, c0050a3.b() - 3);
        C0050a c0050a8 = new C0050a(c0050a4.a() + 3, c0050a4.b() + 3);
        int iG = g(c0050a8, c0050a5);
        return iG != 0 && g(c0050a5, c0050a6) == iG && g(c0050a6, c0050a7) == iG && g(c0050a7, c0050a8) == iG;
    }

    private b q(b bVar, s sVar, s sVar2, s sVar3, s sVar4) {
        i iVarB = i.b();
        int i4 = i();
        float f4 = i4 / 2.0f;
        int i5 = this.f4185e;
        float f5 = f4 - i5;
        float f6 = f4 + i5;
        return iVarB.c(bVar, i4, i4, f5, f5, f6, f5, f6, f6, f5, f6, sVar.c(), sVar.d(), sVar2.c(), sVar2.d(), sVar3.c(), sVar3.d(), sVar4.c(), sVar4.d());
    }

    private int r(s sVar, s sVar2, int i4) {
        float fB = b(sVar, sVar2);
        float f4 = fB / i4;
        float fC = sVar.c();
        float fD = sVar.d();
        float fC2 = ((sVar2.c() - sVar.c()) * f4) / fB;
        float fD2 = (f4 * (sVar2.d() - sVar.d())) / fB;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            float f5 = i6;
            if (this.f4181a.e(o1.a.c((f5 * fC2) + fC), o1.a.c((f5 * fD2) + fD))) {
                i5 |= 1 << ((i4 - i6) - 1);
            }
        }
        return i5;
    }

    public h1.a a(boolean z4) throws m {
        s[] sVarArrF = f(k());
        if (z4) {
            s sVar = sVarArrF[0];
            sVarArrF[0] = sVarArrF[2];
            sVarArrF[2] = sVar;
        }
        e(sVarArrF);
        b bVar = this.f4181a;
        int i4 = this.f4186f;
        return new h1.a(q(bVar, sVarArrF[i4 % 4], sVarArrF[(i4 + 1) % 4], sVarArrF[(i4 + 2) % 4], sVarArrF[(i4 + 3) % 4]), l(sVarArrF), this.f4182b, this.f4184d, this.f4183c);
    }
}
