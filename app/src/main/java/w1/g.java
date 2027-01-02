package w1;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class g extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char[] f6373c = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".toCharArray();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int[] f6374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f6375e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StringBuilder f6376a = new StringBuilder(20);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f6377b = new int[6];

    static {
        int[] iArr = {276, 328, 324, 322, 296, 292, 290, 336, 274, 266, 424, 420, 418, 404, 402, 394, 360, 356, 354, 308, 282, 344, 332, 326, 300, 278, 436, 434, 428, 422, 406, 410, 364, 358, 310, 314, 302, 468, 466, 458, 366, 374, 430, 294, 474, 470, 306, 350};
        f6374d = iArr;
        f6375e = iArr[47];
    }

    private static void i(CharSequence charSequence) throws g1.d {
        int length = charSequence.length();
        j(charSequence, length - 2, 20);
        j(charSequence, length - 1, 15);
    }

    private static void j(CharSequence charSequence, int i4, int i5) throws g1.d {
        int iIndexOf = 0;
        int i6 = 1;
        for (int i7 = i4 - 1; i7 >= 0; i7--) {
            iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(charSequence.charAt(i7)) * i6;
            i6++;
            if (i6 > i5) {
                i6 = 1;
            }
        }
        if (charSequence.charAt(i4) != f6373c[iIndexOf % 47]) {
            throw g1.d.a();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:12:0x002c  */
    private static String k(CharSequence charSequence) throws g1.h {
        int i4;
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        int i5 = 0;
        while (i5 < length) {
            char cCharAt = charSequence.charAt(i5);
            if (cCharAt >= 'a' && cCharAt <= 'd') {
                if (i5 >= length - 1) {
                    throw g1.h.a();
                }
                i5++;
                char cCharAt2 = charSequence.charAt(i5);
                switch (cCharAt) {
                    case 'a':
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            throw g1.h.a();
                        }
                        i4 = cCharAt2 - '@';
                        cCharAt = (char) i4;
                        break;
                    case 'b':
                        if (cCharAt2 >= 'A' && cCharAt2 <= 'E') {
                            i4 = cCharAt2 - '&';
                        } else if (cCharAt2 >= 'F' && cCharAt2 <= 'J') {
                            i4 = cCharAt2 - 11;
                        } else if (cCharAt2 >= 'K' && cCharAt2 <= 'O') {
                            i4 = cCharAt2 + 16;
                        } else if (cCharAt2 >= 'P' && cCharAt2 <= 'T') {
                            i4 = cCharAt2 + '+';
                        } else if (cCharAt2 == 'U') {
                            cCharAt = 0;
                        } else if (cCharAt2 == 'V') {
                            cCharAt = '@';
                        } else if (cCharAt2 == 'W') {
                            cCharAt = '`';
                        } else {
                            if (cCharAt2 < 'X' || cCharAt2 > 'Z') {
                                throw g1.h.a();
                            }
                            cCharAt = 127;
                        }
                        cCharAt = (char) i4;
                        break;
                    case 'c':
                        if (cCharAt2 >= 'A' && cCharAt2 <= 'O') {
                            i4 = cCharAt2 - ' ';
                            cCharAt = (char) i4;
                        } else {
                            if (cCharAt2 != 'Z') {
                                throw g1.h.a();
                            }
                            cCharAt = ':';
                        }
                        break;
                    case 'd':
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            throw g1.h.a();
                        }
                        i4 = cCharAt2 + ' ';
                        cCharAt = (char) i4;
                        break;
                    default:
                        cCharAt = 0;
                        break;
                }
            }
            sb.append(cCharAt);
            i5++;
        }
        return sb.toString();
    }

    private int[] l(n1.a aVar) throws g1.m {
        int iL = aVar.l();
        int iJ = aVar.j(0);
        Arrays.fill(this.f6377b, 0);
        int[] iArr = this.f6377b;
        int length = iArr.length;
        boolean z4 = false;
        int i4 = 0;
        int i5 = iJ;
        while (iJ < iL) {
            if (aVar.g(iJ) != z4) {
                iArr[i4] = iArr[i4] + 1;
            } else {
                if (i4 != length - 1) {
                    i4++;
                } else {
                    if (n(iArr) == f6375e) {
                        return new int[]{i5, iJ};
                    }
                    i5 += iArr[0] + iArr[1];
                    int i6 = i4 - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i6);
                    iArr[i6] = 0;
                    iArr[i4] = 0;
                    i4--;
                }
                iArr[i4] = 1;
                z4 = !z4;
            }
            iJ++;
        }
        throw g1.m.a();
    }

    private static char m(int i4) throws g1.m {
        int i5 = 0;
        while (true) {
            int[] iArr = f6374d;
            if (i5 >= iArr.length) {
                throw g1.m.a();
            }
            if (iArr[i5] == i4) {
                return f6373c[i5];
            }
            i5++;
        }
    }

    private static int n(int[] iArr) {
        int i4 = 0;
        for (int i5 : iArr) {
            i4 += i5;
        }
        int length = iArr.length;
        int i6 = 0;
        for (int i7 = 0; i7 < length; i7++) {
            int iRound = Math.round((iArr[i7] * 9.0f) / i4);
            if (iRound <= 0 || iRound > 4) {
                return -1;
            }
            if ((i7 & 1) == 0) {
                for (int i8 = 0; i8 < iRound; i8++) {
                    i6 = (i6 << 1) | 1;
                }
            } else {
                i6 <<= iRound;
            }
        }
        return i6;
    }

    @Override // w1.r
    public g1.q d(int i4, n1.a aVar, Map<g1.e, ?> map) throws g1.m, g1.d {
        int[] iArrL = l(aVar);
        int iJ = aVar.j(iArrL[1]);
        int iL = aVar.l();
        int[] iArr = this.f6377b;
        Arrays.fill(iArr, 0);
        StringBuilder sb = this.f6376a;
        sb.setLength(0);
        while (true) {
            r.g(aVar, iJ, iArr);
            int iN = n(iArr);
            if (iN < 0) {
                throw g1.m.a();
            }
            char cM = m(iN);
            sb.append(cM);
            int i5 = iJ;
            for (int i6 : iArr) {
                i5 += i6;
            }
            int iJ2 = aVar.j(i5);
            if (cM == '*') {
                sb.deleteCharAt(sb.length() - 1);
                int i7 = 0;
                for (int i8 : iArr) {
                    i7 += i8;
                }
                if (iJ2 == iL || !aVar.g(iJ2)) {
                    throw g1.m.a();
                }
                if (sb.length() < 2) {
                    throw g1.m.a();
                }
                i(sb);
                sb.setLength(sb.length() - 2);
                float f4 = i4;
                return new g1.q(k(sb), null, new g1.s[]{new g1.s((iArrL[1] + iArrL[0]) / 2.0f, f4), new g1.s(iJ + (i7 / 2.0f), f4)}, g1.a.CODE_93);
            }
            iJ = iJ2;
        }
    }
}
