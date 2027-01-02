package r1;

import g1.h;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n1.b f5755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n1.b f5756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f5757c;

    a(n1.b bVar) throws h {
        int iH = bVar.h();
        if (iH < 8 || iH > 144 || (iH & 1) != 0) {
            throw h.a();
        }
        this.f5757c = j(bVar);
        n1.b bVarA = a(bVar);
        this.f5755a = bVarA;
        this.f5756b = new n1.b(bVarA.l(), bVarA.h());
    }

    private n1.b a(n1.b bVar) {
        int iF = this.f5757c.f();
        int iE = this.f5757c.e();
        if (bVar.h() != iF) {
            throw new IllegalArgumentException("Dimension of bitMatrix must match the version size");
        }
        int iC = this.f5757c.c();
        int iB = this.f5757c.b();
        int i4 = iF / iC;
        int i5 = iE / iB;
        n1.b bVar2 = new n1.b(i5 * iB, i4 * iC);
        for (int i6 = 0; i6 < i4; i6++) {
            int i7 = i6 * iC;
            for (int i8 = 0; i8 < i5; i8++) {
                int i9 = i8 * iB;
                for (int i10 = 0; i10 < iC; i10++) {
                    int i11 = ((iC + 2) * i6) + 1 + i10;
                    int i12 = i7 + i10;
                    for (int i13 = 0; i13 < iB; i13++) {
                        if (bVar.e(((iB + 2) * i8) + 1 + i13, i11)) {
                            bVar2.n(i9 + i13, i12);
                        }
                    }
                }
            }
        }
        return bVar2;
    }

    private int d(int i4, int i5) {
        int i6 = i4 - 1;
        int i7 = (h(i6, 0, i4, i5) ? 1 : 0) << 1;
        if (h(i6, 1, i4, i5)) {
            i7 |= 1;
        }
        int i8 = i7 << 1;
        if (h(i6, 2, i4, i5)) {
            i8 |= 1;
        }
        int i9 = i8 << 1;
        if (h(0, i5 - 2, i4, i5)) {
            i9 |= 1;
        }
        int i10 = i9 << 1;
        int i11 = i5 - 1;
        if (h(0, i11, i4, i5)) {
            i10 |= 1;
        }
        int i12 = i10 << 1;
        if (h(1, i11, i4, i5)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        if (h(2, i11, i4, i5)) {
            i13 |= 1;
        }
        int i14 = i13 << 1;
        return h(3, i11, i4, i5) ? i14 | 1 : i14;
    }

    private int e(int i4, int i5) {
        int i6 = (h(i4 + (-3), 0, i4, i5) ? 1 : 0) << 1;
        if (h(i4 - 2, 0, i4, i5)) {
            i6 |= 1;
        }
        int i7 = i6 << 1;
        if (h(i4 - 1, 0, i4, i5)) {
            i7 |= 1;
        }
        int i8 = i7 << 1;
        if (h(0, i5 - 4, i4, i5)) {
            i8 |= 1;
        }
        int i9 = i8 << 1;
        if (h(0, i5 - 3, i4, i5)) {
            i9 |= 1;
        }
        int i10 = i9 << 1;
        if (h(0, i5 - 2, i4, i5)) {
            i10 |= 1;
        }
        int i11 = i10 << 1;
        int i12 = i5 - 1;
        if (h(0, i12, i4, i5)) {
            i11 |= 1;
        }
        int i13 = i11 << 1;
        return h(1, i12, i4, i5) ? i13 | 1 : i13;
    }

    private int f(int i4, int i5) {
        int i6 = i4 - 1;
        int i7 = (h(i6, 0, i4, i5) ? 1 : 0) << 1;
        int i8 = i5 - 1;
        if (h(i6, i8, i4, i5)) {
            i7 |= 1;
        }
        int i9 = i7 << 1;
        int i10 = i5 - 3;
        if (h(0, i10, i4, i5)) {
            i9 |= 1;
        }
        int i11 = i9 << 1;
        int i12 = i5 - 2;
        if (h(0, i12, i4, i5)) {
            i11 |= 1;
        }
        int i13 = i11 << 1;
        if (h(0, i8, i4, i5)) {
            i13 |= 1;
        }
        int i14 = i13 << 1;
        if (h(1, i10, i4, i5)) {
            i14 |= 1;
        }
        int i15 = i14 << 1;
        if (h(1, i12, i4, i5)) {
            i15 |= 1;
        }
        int i16 = i15 << 1;
        return h(1, i8, i4, i5) ? i16 | 1 : i16;
    }

    private int g(int i4, int i5) {
        int i6 = (h(i4 + (-3), 0, i4, i5) ? 1 : 0) << 1;
        if (h(i4 - 2, 0, i4, i5)) {
            i6 |= 1;
        }
        int i7 = i6 << 1;
        if (h(i4 - 1, 0, i4, i5)) {
            i7 |= 1;
        }
        int i8 = i7 << 1;
        if (h(0, i5 - 2, i4, i5)) {
            i8 |= 1;
        }
        int i9 = i8 << 1;
        int i10 = i5 - 1;
        if (h(0, i10, i4, i5)) {
            i9 |= 1;
        }
        int i11 = i9 << 1;
        if (h(1, i10, i4, i5)) {
            i11 |= 1;
        }
        int i12 = i11 << 1;
        if (h(2, i10, i4, i5)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        return h(3, i10, i4, i5) ? i13 | 1 : i13;
    }

    private boolean h(int i4, int i5, int i6, int i7) {
        if (i4 < 0) {
            i4 += i6;
            i5 += 4 - ((i6 + 4) & 7);
        }
        if (i5 < 0) {
            i5 += i7;
            i4 += 4 - ((i7 + 4) & 7);
        }
        this.f5756b.n(i5, i4);
        return this.f5755a.e(i5, i4);
    }

    private int i(int i4, int i5, int i6, int i7) {
        int i8 = i4 - 2;
        int i9 = i5 - 2;
        int i10 = (h(i8, i9, i6, i7) ? 1 : 0) << 1;
        int i11 = i5 - 1;
        if (h(i8, i11, i6, i7)) {
            i10 |= 1;
        }
        int i12 = i10 << 1;
        int i13 = i4 - 1;
        if (h(i13, i9, i6, i7)) {
            i12 |= 1;
        }
        int i14 = i12 << 1;
        if (h(i13, i11, i6, i7)) {
            i14 |= 1;
        }
        int i15 = i14 << 1;
        if (h(i13, i5, i6, i7)) {
            i15 |= 1;
        }
        int i16 = i15 << 1;
        if (h(i4, i9, i6, i7)) {
            i16 |= 1;
        }
        int i17 = i16 << 1;
        if (h(i4, i11, i6, i7)) {
            i17 |= 1;
        }
        int i18 = i17 << 1;
        return h(i4, i5, i6, i7) ? i18 | 1 : i18;
    }

    private static e j(n1.b bVar) {
        return e.h(bVar.h(), bVar.l());
    }

    e b() {
        return this.f5757c;
    }

    byte[] c() throws h {
        byte[] bArr = new byte[this.f5757c.g()];
        int iH = this.f5755a.h();
        int iL = this.f5755a.l();
        int i4 = 0;
        int i5 = 4;
        boolean z4 = false;
        int i6 = 0;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        while (true) {
            if (i5 == iH && i4 == 0 && !z4) {
                bArr[i6] = (byte) d(iH, iL);
                i5 -= 2;
                i4 += 2;
                i6++;
                z4 = true;
            } else {
                int i7 = iH - 2;
                if (i5 == i7 && i4 == 0 && (iL & 3) != 0 && !z5) {
                    bArr[i6] = (byte) e(iH, iL);
                    i5 -= 2;
                    i4 += 2;
                    i6++;
                    z5 = true;
                } else if (i5 == iH + 4 && i4 == 2 && (iL & 7) == 0 && !z6) {
                    bArr[i6] = (byte) f(iH, iL);
                    i5 -= 2;
                    i4 += 2;
                    i6++;
                    z6 = true;
                } else if (i5 == i7 && i4 == 0 && (iL & 7) == 4 && !z7) {
                    bArr[i6] = (byte) g(iH, iL);
                    i5 -= 2;
                    i4 += 2;
                    i6++;
                    z7 = true;
                } else {
                    do {
                        if (i5 < iH && i4 >= 0 && !this.f5756b.e(i4, i5)) {
                            bArr[i6] = (byte) i(i5, i4, iH, iL);
                            i6++;
                        }
                        i5 -= 2;
                        i4 += 2;
                        if (i5 < 0) {
                            break;
                        }
                    } while (i4 < iL);
                    int i8 = i5 + 1;
                    int i9 = i4 + 3;
                    do {
                        if (i8 >= 0 && i9 < iL && !this.f5756b.e(i9, i8)) {
                            bArr[i6] = (byte) i(i8, i9, iH, iL);
                            i6++;
                        }
                        i8 += 2;
                        i9 -= 2;
                        if (i8 >= iH) {
                            break;
                        }
                    } while (i9 >= 0);
                    i5 = i8 + 3;
                    i4 = i9 + 1;
                }
            }
            if (i5 >= iH && i4 >= iL) {
                break;
            }
        }
        if (i6 == this.f5757c.g()) {
            return bArr;
        }
        throw h.a();
    }
}
