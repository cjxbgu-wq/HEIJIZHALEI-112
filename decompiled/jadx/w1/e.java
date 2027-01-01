package w1;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class e extends r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int[] f6368e = {52, 289, 97, 352, 49, 304, 112, 37, 292, 100, 265, 73, 328, 25, 280, 88, 13, 268, 76, 28, 259, 67, 322, 19, 274, 82, 7, 262, 70, 22, 385, 193, 448, 145, 400, 208, 133, 388, 196, 168, 162, 138, 42};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f6369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f6370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final StringBuilder f6371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f6372d;

    public e() {
        this(false);
    }

    public e(boolean z4) {
        this(z4, false);
    }

    public e(boolean z4, boolean z5) {
        this.f6369a = z4;
        this.f6370b = z5;
        this.f6371c = new StringBuilder(20);
        this.f6372d = new int[9];
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0035  */
    private static String i(CharSequence charSequence) throws g1.h {
        int i4;
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        int i5 = 0;
        while (i5 < length) {
            char cCharAt = charSequence.charAt(i5);
            if (cCharAt == '+' || cCharAt == '$' || cCharAt == '%' || cCharAt == '/') {
                i5++;
                char cCharAt2 = charSequence.charAt(i5);
                if (cCharAt != '$') {
                    if (cCharAt != '%') {
                        if (cCharAt != '+') {
                            if (cCharAt != '/') {
                                cCharAt = 0;
                            } else if (cCharAt2 >= 'A' && cCharAt2 <= 'O') {
                                i4 = cCharAt2 - ' ';
                            } else {
                                if (cCharAt2 != 'Z') {
                                    throw g1.h.a();
                                }
                                cCharAt = ':';
                            }
                        } else {
                            if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                                throw g1.h.a();
                            }
                            i4 = cCharAt2 + ' ';
                        }
                    } else if (cCharAt2 >= 'A' && cCharAt2 <= 'E') {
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
                        if (cCharAt2 != 'X' && cCharAt2 != 'Y' && cCharAt2 != 'Z') {
                            throw g1.h.a();
                        }
                        cCharAt = 127;
                    }
                } else {
                    if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                        throw g1.h.a();
                    }
                    i4 = cCharAt2 - '@';
                }
                cCharAt = (char) i4;
            }
            sb.append(cCharAt);
            i5++;
        }
        return sb.toString();
    }

    private static int[] j(n1.a aVar, int[] iArr) throws g1.m {
        int iL = aVar.l();
        int iJ = aVar.j(0);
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
                    if (l(iArr) == 148 && aVar.n(Math.max(0, i5 - ((iJ - i5) / 2)), i5, false)) {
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

    private static char k(int i4) throws g1.m {
        int i5 = 0;
        while (true) {
            int[] iArr = f6368e;
            if (i5 >= iArr.length) {
                if (i4 == 148) {
                    return '*';
                }
                throw g1.m.a();
            }
            if (iArr[i5] == i4) {
                return "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(i5);
            }
            i5++;
        }
    }

    private static int l(int[] iArr) {
        int length = iArr.length;
        int i4 = 0;
        while (true) {
            int i5 = Integer.MAX_VALUE;
            for (int i6 : iArr) {
                if (i6 < i5 && i6 > i4) {
                    i5 = i6;
                }
            }
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = iArr[i10];
                if (i11 > i5) {
                    i8 |= 1 << ((length - 1) - i10);
                    i7++;
                    i9 += i11;
                }
            }
            if (i7 == 3) {
                for (int i12 = 0; i12 < length && i7 > 0; i12++) {
                    int i13 = iArr[i12];
                    if (i13 > i5) {
                        i7--;
                        if ((i13 << 1) >= i9) {
                            return -1;
                        }
                    }
                }
                return i8;
            }
            if (i7 <= 3) {
                return -1;
            }
            i4 = i5;
        }
    }

    @Override // w1.r
    public g1.q d(int i4, n1.a aVar, Map<g1.e, ?> map) throws g1.m, g1.d {
        int[] iArr = this.f6372d;
        Arrays.fill(iArr, 0);
        StringBuilder sb = this.f6371c;
        sb.setLength(0);
        int[] iArrJ = j(aVar, iArr);
        int iJ = aVar.j(iArrJ[1]);
        int iL = aVar.l();
        while (true) {
            r.g(aVar, iJ, iArr);
            int iL2 = l(iArr);
            if (iL2 < 0) {
                throw g1.m.a();
            }
            char cK = k(iL2);
            sb.append(cK);
            int i5 = iJ;
            for (int i6 : iArr) {
                i5 += i6;
            }
            int iJ2 = aVar.j(i5);
            if (cK == '*') {
                sb.setLength(sb.length() - 1);
                int i7 = 0;
                for (int i8 : iArr) {
                    i7 += i8;
                }
                int i9 = (iJ2 - iJ) - i7;
                if (iJ2 != iL && (i9 << 1) < i7) {
                    throw g1.m.a();
                }
                if (this.f6369a) {
                    int length = sb.length() - 1;
                    int iIndexOf = 0;
                    for (int i10 = 0; i10 < length; i10++) {
                        iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(this.f6371c.charAt(i10));
                    }
                    if (sb.charAt(length) != "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(iIndexOf % 43)) {
                        throw g1.d.a();
                    }
                    sb.setLength(length);
                }
                if (sb.length() == 0) {
                    throw g1.m.a();
                }
                float f4 = i4;
                return new g1.q(this.f6370b ? i(sb) : sb.toString(), null, new g1.s[]{new g1.s((iArrJ[1] + iArrJ[0]) / 2.0f, f4), new g1.s(iJ + (i7 / 2.0f), f4)}, g1.a.CODE_39);
            }
            iJ = iJ2;
        }
    }
}
