package t1;

import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class j {
    public static int a(CharSequence charSequence, int i4) {
        int length = charSequence.length();
        int i5 = 0;
        if (i4 < length) {
            loop0: while (true) {
                char cCharAt = charSequence.charAt(i4);
                while (f(cCharAt) && i4 < length) {
                    i5++;
                    i4++;
                    if (i4 < length) {
                    }
                }
                break loop0;
            }
        }
        return i5;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0078  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:30:0x00be  */
    /* JADX WARN: Code duplicated, block: B:34:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0072 A[SYNTHETIC] */
    public static String b(String str, l lVar, g1.f fVar, g1.f fVar2) {
        int iA;
        int iA2;
        StringBuilder sbB;
        char c5;
        int iE = 0;
        g[] gVarArr = {new a(), new c(), new m(), new n(), new f(), new b()};
        h hVar = new h(str);
        hVar.n(lVar);
        hVar.l(fVar, fVar2);
        if (!str.startsWith("[)>\u001e05\u001d") || !str.endsWith("\u001e\u0004")) {
            c5 = (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) ? (char) 237 : (char) 236;
            while (hVar.i()) {
                gVarArr[iE].a(hVar);
                if (hVar.e() >= 0) {
                    iE = hVar.e();
                    hVar.j();
                }
            }
            iA = hVar.a();
            hVar.p();
            iA2 = hVar.g().a();
            if (iA < iA2 && iE != 0 && iE != 5 && iE != 4) {
                hVar.r((char) 254);
            }
            sbB = hVar.b();
            if (sbB.length() < iA2) {
                sbB.append((char) 129);
            }
            while (sbB.length() < iA2) {
                sbB.append(o(sbB.length() + 1));
            }
            return hVar.b().toString();
        }
        hVar.r(c5);
        hVar.m(2);
        hVar.f5926f += 7;
        while (hVar.i()) {
            gVarArr[iE].a(hVar);
            if (hVar.e() >= 0) {
                iE = hVar.e();
                hVar.j();
            }
        }
        iA = hVar.a();
        hVar.p();
        iA2 = hVar.g().a();
        if (iA < iA2) {
            hVar.r((char) 254);
        }
        sbB = hVar.b();
        if (sbB.length() < iA2) {
            sbB.append((char) 129);
        }
        while (sbB.length() < iA2) {
            sbB.append(o(sbB.length() + 1));
        }
        return hVar.b().toString();
    }

    private static int c(float[] fArr, int[] iArr, int i4, byte[] bArr) {
        Arrays.fill(bArr, (byte) 0);
        for (int i5 = 0; i5 < 6; i5++) {
            iArr[i5] = (int) Math.ceil(fArr[i5]);
            int i6 = iArr[i5];
            if (i4 > i6) {
                Arrays.fill(bArr, (byte) 0);
                i4 = i6;
            }
            if (i4 == i6) {
                bArr[i5] = (byte) (bArr[i5] + 1);
            }
        }
        return i4;
    }

    private static int d(byte[] bArr) {
        int i4 = 0;
        for (int i5 = 0; i5 < 6; i5++) {
            i4 += bArr[i5];
        }
        return i4;
    }

    static void e(char c5) {
        String hexString = Integer.toHexString(c5);
        throw new IllegalArgumentException("Illegal character: " + c5 + " (0x" + ("0000".substring(0, 4 - hexString.length()) + hexString) + ')');
    }

    static boolean f(char c5) {
        return c5 >= '0' && c5 <= '9';
    }

    static boolean g(char c5) {
        return c5 >= 128 && c5 <= 255;
    }

    private static boolean h(char c5) {
        if (c5 == ' ') {
            return true;
        }
        if (c5 < '0' || c5 > '9') {
            return c5 >= 'A' && c5 <= 'Z';
        }
        return true;
    }

    private static boolean i(char c5) {
        return c5 >= ' ' && c5 <= '^';
    }

    private static boolean j(char c5) {
        if (c5 == ' ') {
            return true;
        }
        if (c5 < '0' || c5 > '9') {
            return c5 >= 'a' && c5 <= 'z';
        }
        return true;
    }

    private static boolean k(char c5) {
        if (m(c5) || c5 == ' ') {
            return true;
        }
        if (c5 < '0' || c5 > '9') {
            return c5 >= 'A' && c5 <= 'Z';
        }
        return true;
    }

    private static boolean l(char c5) {
        return false;
    }

    private static boolean m(char c5) {
        return c5 == '\r' || c5 == '*' || c5 == '>';
    }

    static int n(CharSequence charSequence, int i4, int i5) {
        char c5;
        if (i4 >= charSequence.length()) {
            return i5;
        }
        float[] fArr = {1.0f, 2.0f, 2.0f, 2.0f, 2.0f, 2.25f};
        if (i5 == 0) {
            // fill-array-data instruction
            fArr[0] = 0.0f;
            fArr[1] = 1.0f;
            fArr[2] = 1.0f;
            fArr[3] = 1.0f;
            fArr[4] = 1.0f;
            fArr[5] = 1.25f;
        } else {
            fArr[i5] = 0.0f;
        }
        int i6 = 0;
        while (true) {
            int i7 = i4 + i6;
            if (i7 == charSequence.length()) {
                byte[] bArr = new byte[6];
                int[] iArr = new int[6];
                int iC = c(fArr, iArr, Integer.MAX_VALUE, bArr);
                int iD = d(bArr);
                if (iArr[0] == iC) {
                    return 0;
                }
                if (iD == 1 && bArr[5] > 0) {
                    return 5;
                }
                if (iD == 1 && bArr[4] > 0) {
                    return 4;
                }
                if (iD != 1 || bArr[2] <= 0) {
                    return (iD != 1 || bArr[3] <= 0) ? 1 : 3;
                }
                return 2;
            }
            char cCharAt = charSequence.charAt(i7);
            i6++;
            if (f(cCharAt)) {
                fArr[0] = fArr[0] + 0.5f;
            } else if (g(cCharAt)) {
                fArr[0] = (float) Math.ceil(fArr[0]);
                fArr[0] = fArr[0] + 2.0f;
            } else {
                fArr[0] = (float) Math.ceil(fArr[0]);
                fArr[0] = fArr[0] + 1.0f;
            }
            if (h(cCharAt)) {
                fArr[1] = fArr[1] + 0.6666667f;
            } else if (g(cCharAt)) {
                fArr[1] = fArr[1] + 2.6666667f;
            } else {
                fArr[1] = fArr[1] + 1.3333334f;
            }
            if (j(cCharAt)) {
                fArr[2] = fArr[2] + 0.6666667f;
            } else if (g(cCharAt)) {
                fArr[2] = fArr[2] + 2.6666667f;
            } else {
                fArr[2] = fArr[2] + 1.3333334f;
            }
            if (k(cCharAt)) {
                fArr[3] = fArr[3] + 0.6666667f;
            } else if (g(cCharAt)) {
                fArr[3] = fArr[3] + 4.3333335f;
            } else {
                fArr[3] = fArr[3] + 3.3333333f;
            }
            if (i(cCharAt)) {
                fArr[4] = fArr[4] + 0.75f;
            } else if (g(cCharAt)) {
                fArr[4] = fArr[4] + 4.25f;
            } else {
                fArr[4] = fArr[4] + 3.25f;
            }
            if (l(cCharAt)) {
                c5 = 5;
                fArr[5] = fArr[5] + 4.0f;
            } else {
                c5 = 5;
                fArr[5] = fArr[5] + 1.0f;
            }
            if (i6 >= 4) {
                int[] iArr2 = new int[6];
                byte[] bArr2 = new byte[6];
                c(fArr, iArr2, Integer.MAX_VALUE, bArr2);
                int iD2 = d(bArr2);
                if (iArr2[0] < iArr2[c5] && iArr2[0] < iArr2[1] && iArr2[0] < iArr2[2] && iArr2[0] < iArr2[3] && iArr2[0] < iArr2[4]) {
                    return 0;
                }
                if (iArr2[5] < iArr2[0] || bArr2[1] + bArr2[2] + bArr2[3] + bArr2[4] == 0) {
                    return 5;
                }
                if (iD2 == 1 && bArr2[4] > 0) {
                    return 4;
                }
                if (iD2 == 1 && bArr2[2] > 0) {
                    return 2;
                }
                if (iD2 == 1 && bArr2[3] > 0) {
                    return 3;
                }
                if (iArr2[1] + 1 < iArr2[0] && iArr2[1] + 1 < iArr2[5] && iArr2[1] + 1 < iArr2[4] && iArr2[1] + 1 < iArr2[2]) {
                    if (iArr2[1] < iArr2[3]) {
                        return 1;
                    }
                    if (iArr2[1] == iArr2[3]) {
                        for (int i8 = i4 + i6 + 1; i8 < charSequence.length(); i8++) {
                            char cCharAt2 = charSequence.charAt(i8);
                            if (m(cCharAt2)) {
                                return 3;
                            }
                            if (!k(cCharAt2)) {
                                break;
                            }
                        }
                        return 1;
                    }
                }
            }
        }
    }

    private static char o(int i4) {
        int i5 = ((i4 * 149) % 253) + 1 + 129;
        if (i5 > 254) {
            i5 -= 254;
        }
        return (char) i5;
    }
}
