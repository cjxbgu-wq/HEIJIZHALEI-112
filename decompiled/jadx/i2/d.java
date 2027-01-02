package i2;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class d {
    static int a(b bVar) {
        return b(bVar, true) + b(bVar, false);
    }

    private static int b(b bVar, boolean z4) {
        int iD = z4 ? bVar.d() : bVar.e();
        int iE = z4 ? bVar.e() : bVar.d();
        byte[][] bArrC = bVar.c();
        int i4 = 0;
        for (int i5 = 0; i5 < iD; i5++) {
            byte b5 = -1;
            int i6 = 0;
            for (int i7 = 0; i7 < iE; i7++) {
                byte b6 = z4 ? bArrC[i5][i7] : bArrC[i7][i5];
                if (b6 == b5) {
                    i6++;
                } else {
                    if (i6 >= 5) {
                        i4 += (i6 - 5) + 3;
                    }
                    i6 = 1;
                    b5 = b6;
                }
            }
            if (i6 >= 5) {
                i4 += (i6 - 5) + 3;
            }
        }
        return i4;
    }

    static int c(b bVar) {
        byte[][] bArrC = bVar.c();
        int iE = bVar.e();
        int iD = bVar.d();
        int i4 = 0;
        for (int i5 = 0; i5 < iD - 1; i5++) {
            byte[] bArr = bArrC[i5];
            int i6 = 0;
            while (i6 < iE - 1) {
                byte b5 = bArr[i6];
                int i7 = i6 + 1;
                if (b5 == bArr[i7]) {
                    int i8 = i5 + 1;
                    if (b5 == bArrC[i8][i6] && b5 == bArrC[i8][i7]) {
                        i4++;
                    }
                }
                i6 = i7;
            }
        }
        return i4 * 3;
    }

    static int d(b bVar) {
        byte[][] bArrC = bVar.c();
        int iE = bVar.e();
        int iD = bVar.d();
        int i4 = 0;
        for (int i5 = 0; i5 < iD; i5++) {
            for (int i6 = 0; i6 < iE; i6++) {
                byte[] bArr = bArrC[i5];
                int i7 = i6 + 6;
                if (i7 < iE && bArr[i6] == 1 && bArr[i6 + 1] == 0 && bArr[i6 + 2] == 1 && bArr[i6 + 3] == 1 && bArr[i6 + 4] == 1 && bArr[i6 + 5] == 0 && bArr[i7] == 1 && (g(bArr, i6 - 4, i6) || g(bArr, i6 + 7, i6 + 11))) {
                    i4++;
                }
                int i8 = i5 + 6;
                if (i8 < iD && bArrC[i5][i6] == 1 && bArrC[i5 + 1][i6] == 0 && bArrC[i5 + 2][i6] == 1 && bArrC[i5 + 3][i6] == 1 && bArrC[i5 + 4][i6] == 1 && bArrC[i5 + 5][i6] == 0 && bArrC[i8][i6] == 1 && (h(bArrC, i6, i5 - 4, i5) || h(bArrC, i6, i5 + 7, i5 + 11))) {
                    i4++;
                }
            }
        }
        return i4 * 40;
    }

    static int e(b bVar) {
        byte[][] bArrC = bVar.c();
        int iE = bVar.e();
        int iD = bVar.d();
        int i4 = 0;
        for (int i5 = 0; i5 < iD; i5++) {
            byte[] bArr = bArrC[i5];
            for (int i6 = 0; i6 < iE; i6++) {
                if (bArr[i6] == 1) {
                    i4++;
                }
            }
        }
        int iD2 = bVar.d() * bVar.e();
        return ((Math.abs((i4 << 1) - iD2) * 10) / iD2) * 10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:16:0x0049 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x004a A[RETURN] */
    static boolean f(int i4, int i5, int i6) {
        int i7;
        int i8;
        switch (i4) {
            case 0:
                i6 += i5;
                i7 = i6 & 1;
                if (i7 == 0) {
                    return true;
                }
                return false;
            case 1:
                i7 = i6 & 1;
                if (i7 == 0) {
                    return true;
                }
                return false;
            case 2:
                i7 = i5 % 3;
                if (i7 == 0) {
                    return true;
                }
                return false;
            case 3:
                i7 = (i6 + i5) % 3;
                if (i7 == 0) {
                    return true;
                }
                return false;
            case 4:
                i6 /= 2;
                i5 /= 3;
                i6 += i5;
                i7 = i6 & 1;
                if (i7 == 0) {
                    return true;
                }
                return false;
            case 5:
                int i9 = i6 * i5;
                i7 = (i9 & 1) + (i9 % 3);
                if (i7 == 0) {
                    return true;
                }
                return false;
            case 6:
                int i10 = i6 * i5;
                i8 = (i10 & 1) + (i10 % 3);
                i7 = i8 & 1;
                if (i7 == 0) {
                    return true;
                }
                return false;
            case 7:
                i8 = ((i6 * i5) % 3) + ((i6 + i5) & 1);
                i7 = i8 & 1;
                if (i7 == 0) {
                    return true;
                }
                return false;
            default:
                throw new IllegalArgumentException("Invalid mask pattern: ".concat(String.valueOf(i4)));
        }
    }

    private static boolean g(byte[] bArr, int i4, int i5) {
        int iMin = Math.min(i5, bArr.length);
        for (int iMax = Math.max(i4, 0); iMax < iMin; iMax++) {
            if (bArr[iMax] == 1) {
                return false;
            }
        }
        return true;
    }

    private static boolean h(byte[][] bArr, int i4, int i5, int i6) {
        int iMin = Math.min(i6, bArr.length);
        for (int iMax = Math.max(i5, 0); iMax < iMin; iMax++) {
            if (bArr[iMax][i4] == 1) {
                return false;
            }
        }
        return true;
    }
}
