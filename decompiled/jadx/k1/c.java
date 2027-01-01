package k1;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f4378a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    private static int[] a(n1.a aVar, int i4, int i5) {
        int[] iArr = new int[i5];
        int iL = aVar.l() / i4;
        for (int i6 = 0; i6 < iL; i6++) {
            int i7 = 0;
            for (int i8 = 0; i8 < i4; i8++) {
                i7 |= aVar.g((i6 * i4) + i8) ? 1 << ((i4 - i8) - 1) : 0;
            }
            iArr[i6] = i7;
        }
        return iArr;
    }

    private static void b(n1.b bVar, int i4, int i5) {
        for (int i6 = 0; i6 < i5; i6 += 2) {
            int i7 = i4 - i6;
            int i8 = i7;
            while (true) {
                int i9 = i4 + i6;
                if (i8 <= i9) {
                    bVar.n(i8, i7);
                    bVar.n(i8, i9);
                    bVar.n(i7, i8);
                    bVar.n(i9, i8);
                    i8++;
                }
            }
        }
        int i10 = i4 - i5;
        bVar.n(i10, i10);
        int i11 = i10 + 1;
        bVar.n(i11, i10);
        bVar.n(i10, i11);
        int i12 = i4 + i5;
        bVar.n(i12, i10);
        bVar.n(i12, i11);
        bVar.n(i12, i12 - 1);
    }

    private static void c(n1.b bVar, boolean z4, int i4, n1.a aVar) {
        int i5 = i4 / 2;
        int i6 = 0;
        if (z4) {
            while (i6 < 7) {
                int i7 = (i5 - 3) + i6;
                if (aVar.g(i6)) {
                    bVar.n(i7, i5 - 5);
                }
                if (aVar.g(i6 + 7)) {
                    bVar.n(i5 + 5, i7);
                }
                if (aVar.g(20 - i6)) {
                    bVar.n(i7, i5 + 5);
                }
                if (aVar.g(27 - i6)) {
                    bVar.n(i5 - 5, i7);
                }
                i6++;
            }
            return;
        }
        while (i6 < 10) {
            int i8 = (i5 - 5) + i6 + (i6 / 5);
            if (aVar.g(i6)) {
                bVar.n(i8, i5 - 7);
            }
            if (aVar.g(i6 + 10)) {
                bVar.n(i5 + 7, i8);
            }
            if (aVar.g(29 - i6)) {
                bVar.n(i8, i5 + 7);
            }
            if (aVar.g(39 - i6)) {
                bVar.n(i5 - 7, i8);
            }
            i6++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static a d(byte[] bArr, int i4, int i5) {
        n1.a aVarH;
        int i6;
        boolean z4;
        int iAbs;
        int i7;
        int i8;
        n1.a aVarA = new d(bArr).a();
        int iL = ((aVarA.l() * i4) / 100) + 11;
        int iL2 = aVarA.l() + iL;
        int i9 = 0;
        int i10 = 1;
        if (i5 != 0) {
            boolean z5 = i5 < 0;
            iAbs = Math.abs(i5);
            if (iAbs > (z5 ? 4 : 32)) {
                throw new IllegalArgumentException(String.format("Illegal value %s for layers", Integer.valueOf(i5)));
            }
            i7 = i(iAbs, z5);
            i6 = f4378a[iAbs];
            int i11 = i7 - (i7 % i6);
            aVarH = h(aVarA, i6);
            if (aVarH.l() + iL > i11) {
                z4 = z5;
                throw new IllegalArgumentException("Data to large for user specified layer");
            }
            if (z5) {
                z4 = z5;
                if (aVarH.l() > (i6 << 6)) {
                    throw new IllegalArgumentException("Data to large for user specified layer");
                }
            }
        } else {
            n1.a aVarH2 = null;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                if (i12 > 32) {
                    throw new IllegalArgumentException("Data too large for an Aztec code");
                }
                boolean z6 = i12 <= 3 ? i10 : i9;
                int i14 = z6 != 0 ? i12 + 1 : i12;
                int i15 = i(i14, z6);
                if (iL2 <= i15) {
                    if (aVarH2 == null || i13 != f4378a[i14]) {
                        int i16 = f4378a[i14];
                        i13 = i16;
                        aVarH2 = h(aVarA, i16);
                    }
                    int i17 = i15 - (i15 % i13);
                    if ((z6 == 0 || aVarH2.l() <= (i13 << 6)) && aVarH2.l() + iL <= i17) {
                        aVarH = aVarH2;
                        i6 = i13;
                        z4 = z6;
                        iAbs = i14;
                        i7 = i15;
                        break;
                    }
                }
                i12++;
                i10 = i10;
                i9 = 0;
            }
        }
        n1.a aVarE = e(aVarH, i7, i6);
        int iL3 = aVarH.l() / i6;
        n1.a aVarF = f(z4, iAbs, iL3);
        int i18 = (z4 ? 11 : 14) + (iAbs << 2);
        int[] iArr = new int[i18];
        int i19 = 2;
        if (z4) {
            for (int i20 = i9; i20 < i18; i20++) {
                iArr[i20] = i20;
            }
            i8 = i18;
        } else {
            int i21 = i18 / 2;
            i8 = i18 + 1 + (((i21 - 1) / 15) * 2);
            int i22 = i8 / 2;
            for (int i23 = i9; i23 < i21; i23++) {
                int i24 = (i23 / 15) + i23;
                iArr[(i21 - i23) - i10] = (i22 - i24) - 1;
                iArr[i21 + i23] = i24 + i22 + i10;
            }
        }
        n1.b bVar = new n1.b(i8);
        int i25 = i9;
        int i26 = i25;
        while (i25 < iAbs) {
            int i27 = ((iAbs - i25) << i19) + (z4 ? 9 : 12);
            int i28 = i9;
            while (i28 < i27) {
                int i29 = i28 << 1;
                while (i9 < i19) {
                    if (aVarE.g(i26 + i29 + i9)) {
                        int i30 = i25 << 1;
                        bVar.n(iArr[i30 + i9], iArr[i30 + i28]);
                    }
                    if (aVarE.g((i27 << 1) + i26 + i29 + i9)) {
                        int i31 = i25 << 1;
                        bVar.n(iArr[i31 + i28], iArr[((i18 - 1) - i31) - i9]);
                    }
                    if (aVarE.g((i27 << 2) + i26 + i29 + i9)) {
                        int i32 = (i18 - 1) - (i25 << 1);
                        bVar.n(iArr[i32 - i9], iArr[i32 - i28]);
                    }
                    if (aVarE.g((i27 * 6) + i26 + i29 + i9)) {
                        int i33 = i25 << 1;
                        bVar.n(iArr[((i18 - 1) - i33) - i28], iArr[i33 + i9]);
                    }
                    i9++;
                    i19 = 2;
                }
                i28++;
                i9 = 0;
                i19 = 2;
            }
            i26 += i27 << 3;
            i25++;
            i9 = 0;
            i19 = 2;
        }
        c(bVar, z4, i8, aVarF);
        int i34 = i8 / 2;
        if (z4) {
            b(bVar, i34, 5);
        } else {
            b(bVar, i34, 7);
            int i35 = 0;
            int i36 = 0;
            while (i36 < (i18 / 2) - 1) {
                for (int i37 = i34 & 1; i37 < i8; i37 += 2) {
                    int i38 = i34 - i35;
                    bVar.n(i38, i37);
                    int i39 = i34 + i35;
                    bVar.n(i39, i37);
                    bVar.n(i37, i38);
                    bVar.n(i37, i39);
                }
                i36 += 15;
                i35 += 16;
            }
        }
        a aVar = new a();
        aVar.c(z4);
        aVar.f(i8);
        aVar.d(iAbs);
        aVar.b(iL3);
        aVar.e(bVar);
        return aVar;
    }

    private static n1.a e(n1.a aVar, int i4, int i5) {
        int iL = aVar.l() / i5;
        p1.d dVar = new p1.d(g(i5));
        int i6 = i4 / i5;
        int[] iArrA = a(aVar, i5, i6);
        dVar.b(iArrA, i6 - iL);
        n1.a aVar2 = new n1.a();
        aVar2.c(0, i4 % i5);
        for (int i7 : iArrA) {
            aVar2.c(i7, i5);
        }
        return aVar2;
    }

    static n1.a f(boolean z4, int i4, int i5) {
        int i6;
        n1.a aVar = new n1.a();
        int i7 = i4 - 1;
        if (z4) {
            aVar.c(i7, 2);
            aVar.c(i5 - 1, 6);
            i6 = 28;
        } else {
            aVar.c(i7, 5);
            aVar.c(i5 - 1, 11);
            i6 = 40;
        }
        return e(aVar, i6, 4);
    }

    private static p1.a g(int i4) {
        if (i4 == 4) {
            return p1.a.f5415k;
        }
        if (i4 == 6) {
            return p1.a.f5414j;
        }
        if (i4 == 8) {
            return p1.a.f5418n;
        }
        if (i4 == 10) {
            return p1.a.f5413i;
        }
        if (i4 == 12) {
            return p1.a.f5412h;
        }
        throw new IllegalArgumentException("Unsupported word size ".concat(String.valueOf(i4)));
    }

    static n1.a h(n1.a aVar, int i4) {
        n1.a aVar2 = new n1.a();
        int iL = aVar.l();
        int i5 = (1 << i4) - 2;
        int i6 = 0;
        while (i6 < iL) {
            int i7 = 0;
            for (int i8 = 0; i8 < i4; i8++) {
                int i9 = i6 + i8;
                if (i9 >= iL || aVar.g(i9)) {
                    i7 |= 1 << ((i4 - 1) - i8);
                }
            }
            int i10 = i7 & i5;
            if (i10 == i5) {
                aVar2.c(i10, i4);
                i6--;
            } else if (i10 == 0) {
                i10 = i7 | 1;
                aVar2.c(i10, i4);
                i6--;
            } else {
                aVar2.c(i7, i4);
            }
            i6 += i4;
        }
        return aVar2;
    }

    private static int i(int i4, boolean z4) {
        return ((z4 ? 88 : 112) + (i4 << 4)) * i4;
    }
}
