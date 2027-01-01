package e2;

import g1.v;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f3619c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f3617a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 38, 13, 9, 44, 58, 35, 45, 46, 36, 47, 43, 37, 42, 61, 94, 0, 32, 0, 0, 0};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f3618b = {59, 60, 62, 64, 91, 92, 93, 95, 96, 126, 33, 13, 9, 44, 58, 10, 45, 46, 36, 47, 34, 124, 42, 40, 41, 63, 123, 125, 39, 0};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f3620d = new byte[128];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Charset f3621e = StandardCharsets.ISO_8859_1;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3622a;

        static {
            int[] iArr = new int[c.values().length];
            f3622a = iArr;
            try {
                iArr[c.TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3622a[c.BYTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3622a[c.NUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        byte[] bArr = new byte[128];
        f3619c = bArr;
        Arrays.fill(bArr, (byte) -1);
        int i4 = 0;
        int i5 = 0;
        while (true) {
            byte[] bArr2 = f3617a;
            if (i5 >= bArr2.length) {
                break;
            }
            byte b5 = bArr2[i5];
            if (b5 > 0) {
                f3619c[b5] = (byte) i5;
            }
            i5++;
        }
        Arrays.fill(f3620d, (byte) -1);
        while (true) {
            byte[] bArr3 = f3618b;
            if (i4 >= bArr3.length) {
                return;
            }
            byte b6 = bArr3[i4];
            if (b6 > 0) {
                f3620d[b6] = (byte) i4;
            }
            i4++;
        }
    }

    private static int a(String str, int i4, Charset charset) throws v {
        int i5;
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        int length = str.length();
        int i6 = i4;
        while (i6 < length) {
            char cCharAt = str.charAt(i6);
            int i7 = 0;
            while (i7 < 13 && k(cCharAt) && (i5 = i6 + (i7 = i7 + 1)) < length) {
                cCharAt = str.charAt(i5);
            }
            if (i7 >= 13) {
                return i6 - i4;
            }
            char cCharAt2 = str.charAt(i6);
            if (!charsetEncoderNewEncoder.canEncode(cCharAt2)) {
                throw new v("Non-encodable character detected: " + cCharAt2 + " (Unicode: " + ((int) cCharAt2) + ')');
            }
            i6++;
        }
        return i6 - i4;
    }

    private static int b(CharSequence charSequence, int i4) {
        int length = charSequence.length();
        int i5 = 0;
        if (i4 < length) {
            loop0: while (true) {
                char cCharAt = charSequence.charAt(i4);
                while (k(cCharAt) && i4 < length) {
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

    private static int c(CharSequence charSequence, int i4) {
        int length = charSequence.length();
        int i5 = i4;
        while (i5 < length) {
            char cCharAt = charSequence.charAt(i5);
            int i6 = 0;
            while (i6 < 13 && k(cCharAt) && i5 < length) {
                i6++;
                i5++;
                if (i5 < length) {
                    cCharAt = charSequence.charAt(i5);
                }
            }
            if (i6 < 13) {
                if (i6 <= 0) {
                    if (!n(charSequence.charAt(i5))) {
                        break;
                    }
                    i5++;
                }
            } else {
                return (i5 - i4) - i6;
            }
        }
        return i5 - i4;
    }

    private static void d(byte[] bArr, int i4, int i5, int i6, StringBuilder sb) {
        int i7;
        sb.append((i5 == 1 && i6 == 0) ? (char) 913 : i5 % 6 == 0 ? (char) 924 : (char) 901);
        if (i5 >= 6) {
            char[] cArr = new char[5];
            i7 = i4;
            while ((i4 + i5) - i7 >= 6) {
                long j4 = 0;
                for (int i8 = 0; i8 < 6; i8++) {
                    j4 = (j4 << 8) + ((long) (bArr[i7 + i8] & 255));
                }
                for (int i9 = 0; i9 < 5; i9++) {
                    cArr[i9] = (char) (j4 % 900);
                    j4 /= 900;
                }
                for (int i10 = 4; i10 >= 0; i10--) {
                    sb.append(cArr[i10]);
                }
                i7 += 6;
            }
        } else {
            i7 = i4;
        }
        while (i7 < i4 + i5) {
            sb.append((char) (bArr[i7] & 255));
            i7++;
        }
    }

    static String e(String str, c cVar, Charset charset) throws v {
        n1.d dVarA;
        StringBuilder sb = new StringBuilder(str.length());
        if (charset == null) {
            charset = f3621e;
        } else if (!f3621e.equals(charset) && (dVarA = n1.d.a(charset.name())) != null) {
            h(dVarA.c(), sb);
        }
        int length = str.length();
        int i4 = a.f3622a[cVar.ordinal()];
        if (i4 == 1) {
            g(str, 0, length, sb, 0);
        } else if (i4 == 2) {
            byte[] bytes = str.getBytes(charset);
            d(bytes, 0, bytes.length, 1, sb);
        } else if (i4 != 3) {
            int i5 = 0;
            int iG = 0;
            int i6 = 0;
            while (i5 < length) {
                int iB = b(str, i5);
                if (iB >= 13) {
                    sb.append((char) 902);
                    f(str, i5, iB, sb);
                    i5 += iB;
                    iG = 0;
                    i6 = 2;
                } else {
                    int iC = c(str, i5);
                    if (iC >= 5 || iB == length) {
                        if (i6 != 0) {
                            sb.append((char) 900);
                            iG = 0;
                            i6 = 0;
                        }
                        iG = g(str, i5, iC, sb, iG);
                        i5 += iC;
                    } else {
                        int iA = a(str, i5, charset);
                        if (iA == 0) {
                            iA = 1;
                        }
                        int i7 = iA + i5;
                        byte[] bytes2 = str.substring(i5, i7).getBytes(charset);
                        if (bytes2.length == 1 && i6 == 0) {
                            d(bytes2, 0, 1, 0, sb);
                        } else {
                            d(bytes2, 0, bytes2.length, i6, sb);
                            i6 = 1;
                            iG = 0;
                        }
                        i5 = i7;
                    }
                }
            }
        } else {
            sb.append((char) 902);
            f(str, 0, length, sb);
        }
        return sb.toString();
    }

    private static void f(String str, int i4, int i5, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder((i5 / 3) + 1);
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(0L);
        int i6 = 0;
        while (i6 < i5) {
            sb2.setLength(0);
            int iMin = Math.min(44, i5 - i6);
            StringBuilder sb3 = new StringBuilder("1");
            int i7 = i4 + i6;
            sb3.append(str.substring(i7, i7 + iMin));
            BigInteger bigInteger = new BigInteger(sb3.toString());
            do {
                sb2.append((char) bigInteger.mod(bigIntegerValueOf).intValue());
                bigInteger = bigInteger.divide(bigIntegerValueOf);
            } while (!bigInteger.equals(bigIntegerValueOf2));
            for (int length = sb2.length() - 1; length >= 0; length--) {
                sb.append(sb2.charAt(length));
            }
            i6 += iMin;
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ed A[EDGE_INSN: B:77:0x00ed->B:56:0x00ed BREAK  A[LOOP:0: B:3:0x0011->B:94:0x0011], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0011 A[SYNTHETIC] */
    private static int g(CharSequence charSequence, int i4, int i5, StringBuilder sb, int i6) {
        byte b5;
        int i7;
        char c5;
        StringBuilder sb2 = new StringBuilder(i5);
        int i8 = i6;
        int i9 = 0;
        while (true) {
            int i10 = i4 + i9;
            char cCharAt = charSequence.charAt(i10);
            if (i8 == 0) {
                if (!j(cCharAt)) {
                    if (!i(cCharAt)) {
                        if (!l(cCharAt)) {
                            sb2.append((char) 29);
                            b5 = f3620d[cCharAt];
                            c5 = (char) b5;
                            sb2.append(c5);
                            i9++;
                            if (i9 >= i5) {
                                break;
                                break;
                            }
                        } else {
                            sb2.append((char) 28);
                            i8 = 2;
                        }
                    } else {
                        sb2.append((char) 27);
                        i8 = 1;
                    }
                } else {
                    if (cCharAt == ' ') {
                        sb2.append((char) 26);
                    } else {
                        i7 = cCharAt - 'A';
                        c5 = (char) i7;
                        sb2.append(c5);
                    }
                    i9++;
                    if (i9 >= i5) {
                        break;
                        break;
                    }
                }
            } else {
                if (i8 == 1) {
                    if (i(cCharAt)) {
                        if (cCharAt == ' ') {
                            sb2.append((char) 26);
                        } else {
                            i7 = cCharAt - 'a';
                        }
                        i9++;
                        if (i9 >= i5) {
                            break;
                        }
                    } else if (j(cCharAt)) {
                        sb2.append((char) 27);
                        i7 = cCharAt - 'A';
                    } else if (l(cCharAt)) {
                        sb2.append((char) 28);
                        i8 = 2;
                    } else {
                        sb2.append((char) 29);
                        b5 = f3620d[cCharAt];
                    }
                    c5 = (char) i7;
                    sb2.append(c5);
                    i9++;
                    if (i9 >= i5) {
                        break;
                        break;
                    }
                } else if (i8 != 2) {
                    if (m(cCharAt)) {
                        b5 = f3620d[cCharAt];
                    } else {
                        sb2.append((char) 29);
                        i8 = 0;
                    }
                } else if (l(cCharAt)) {
                    b5 = f3619c[cCharAt];
                } else if (j(cCharAt)) {
                    sb2.append((char) 28);
                    i8 = 0;
                } else if (i(cCharAt)) {
                    sb2.append((char) 27);
                    i8 = 1;
                } else {
                    int i11 = i10 + 1;
                    if (i11 >= i5 || !m(charSequence.charAt(i11))) {
                        sb2.append((char) 29);
                        b5 = f3620d[cCharAt];
                    } else {
                        i8 = 3;
                        sb2.append((char) 25);
                    }
                }
                c5 = (char) b5;
                sb2.append(c5);
                i9++;
                if (i9 >= i5) {
                    break;
                    break;
                }
            }
        }
        int length = sb2.length();
        char cCharAt2 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            if (i12 % 2 != 0) {
                cCharAt2 = (char) ((cCharAt2 * 30) + sb2.charAt(i12));
                sb.append(cCharAt2);
            } else {
                cCharAt2 = sb2.charAt(i12);
            }
        }
        if (length % 2 != 0) {
            sb.append((char) ((cCharAt2 * 30) + 29));
        }
        return i8;
    }

    private static void h(int i4, StringBuilder sb) throws v {
        char c5;
        if (i4 < 0 || i4 >= 900) {
            if (i4 < 810900) {
                sb.append((char) 926);
                sb.append((char) ((i4 / 900) - 1));
                i4 %= 900;
            } else {
                if (i4 >= 811800) {
                    throw new v("ECI number not in valid range from 0..811799, but was ".concat(String.valueOf(i4)));
                }
                sb.append((char) 925);
                c5 = (char) (810900 - i4);
            }
            sb.append(c5);
        }
        sb.append((char) 927);
        c5 = (char) i4;
        sb.append(c5);
    }

    private static boolean i(char c5) {
        if (c5 != ' ') {
            return c5 >= 'a' && c5 <= 'z';
        }
        return true;
    }

    private static boolean j(char c5) {
        if (c5 != ' ') {
            return c5 >= 'A' && c5 <= 'Z';
        }
        return true;
    }

    private static boolean k(char c5) {
        return c5 >= '0' && c5 <= '9';
    }

    private static boolean l(char c5) {
        return f3619c[c5] != -1;
    }

    private static boolean m(char c5) {
        return f3620d[c5] != -1;
    }

    private static boolean n(char c5) {
        if (c5 == '\t' || c5 == '\n' || c5 == '\r') {
            return true;
        }
        return c5 >= ' ' && c5 <= '~';
    }
}
