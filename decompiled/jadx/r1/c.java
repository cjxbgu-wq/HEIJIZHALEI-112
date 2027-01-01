package r1;

import g1.h;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char[] f5761b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final char[] f5763d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f5760a = {'*', '*', '*', ' ', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char[] f5762c = {'*', '*', '*', ' ', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final char[] f5764e = {'`', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '{', '|', '}', '~', 127};

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5765a;

        static {
            int[] iArr = new int[b.values().length];
            f5765a = iArr;
            try {
                iArr[b.C40_ENCODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5765a[b.TEXT_ENCODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5765a[b.ANSIX12_ENCODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5765a[b.EDIFACT_ENCODE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5765a[b.BASE256_ENCODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private enum b {
        PAD_ENCODE,
        ASCII_ENCODE,
        C40_ENCODE,
        TEXT_ENCODE,
        ANSIX12_ENCODE,
        EDIFACT_ENCODE,
        BASE256_ENCODE
    }

    static {
        char[] cArr = {'!', '\"', '#', '$', '%', '&', '\'', '(', ')', '*', '+', ',', '-', '.', '/', ':', ';', '<', '=', '>', '?', '@', '[', '\\', ']', '^', '_'};
        f5761b = cArr;
        f5763d = cArr;
    }

    static n1.e a(byte[] bArr) throws h {
        n1.c cVar = new n1.c(bArr);
        StringBuilder sb = new StringBuilder(100);
        StringBuilder sb2 = new StringBuilder(0);
        ArrayList arrayList = new ArrayList(1);
        b bVarC = b.ASCII_ENCODE;
        do {
            b bVar = b.ASCII_ENCODE;
            if (bVarC == bVar) {
                bVarC = c(cVar, sb, sb2);
            } else {
                int i4 = a.f5765a[bVarC.ordinal()];
                if (i4 == 1) {
                    e(cVar, sb);
                } else if (i4 == 2) {
                    g(cVar, sb);
                } else if (i4 == 3) {
                    b(cVar, sb);
                } else if (i4 == 4) {
                    f(cVar, sb);
                } else {
                    if (i4 != 5) {
                        throw h.a();
                    }
                    d(cVar, sb, arrayList);
                }
                bVarC = bVar;
            }
            if (bVarC == b.PAD_ENCODE) {
                break;
            }
        } while (cVar.a() > 0);
        if (sb2.length() > 0) {
            sb.append((CharSequence) sb2);
        }
        String string = sb.toString();
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        return new n1.e(bArr, string, arrayList, null);
    }

    private static void b(n1.c cVar, StringBuilder sb) throws h {
        int iD;
        char c5;
        int i4;
        int[] iArr = new int[3];
        while (cVar.a() != 8 && (iD = cVar.d(8)) != 254) {
            h(iD, cVar.d(8), iArr);
            for (int i5 = 0; i5 < 3; i5++) {
                int i6 = iArr[i5];
                if (i6 == 0) {
                    c5 = '\r';
                } else if (i6 == 1) {
                    c5 = '*';
                } else if (i6 == 2) {
                    c5 = '>';
                } else if (i6 != 3) {
                    if (i6 < 14) {
                        i4 = i6 + 44;
                    } else {
                        if (i6 >= 40) {
                            throw h.a();
                        }
                        i4 = i6 + 51;
                    }
                    c5 = (char) i4;
                } else {
                    c5 = ' ';
                }
                sb.append(c5);
            }
            if (cVar.a() <= 0) {
                return;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static b c(n1.c cVar, StringBuilder sb, StringBuilder sb2) throws h {
        String str;
        boolean z4 = false;
        do {
            int iD = cVar.d(8);
            if (iD == 0) {
                throw h.a();
            }
            if (iD > 128) {
                if (iD != 129) {
                    if (iD > 229) {
                        switch (iD) {
                            case 230:
                                return b.C40_ENCODE;
                            case 231:
                                return b.BASE256_ENCODE;
                            case 232:
                                sb.append((char) 29);
                                break;
                            case 233:
                            case 234:
                            case 241:
                                break;
                            case 235:
                                z4 = true;
                                break;
                            case 236:
                                str = "[)>\u001e05\u001d";
                                sb.append(str);
                                sb2.insert(0, "\u001e\u0004");
                                break;
                            case 237:
                                str = "[)>\u001e06\u001d";
                                sb.append(str);
                                sb2.insert(0, "\u001e\u0004");
                                break;
                            case 238:
                                return b.ANSIX12_ENCODE;
                            case 239:
                                return b.TEXT_ENCODE;
                            case 240:
                                return b.EDIFACT_ENCODE;
                            default:
                                if (iD != 254 || cVar.a() != 0) {
                                    throw h.a();
                                }
                                break;
                        }
                    } else {
                        int i4 = iD - 130;
                        if (i4 < 10) {
                            sb.append('0');
                        }
                        sb.append(i4);
                    }
                } else {
                    return b.PAD_ENCODE;
                }
            } else {
                if (z4) {
                    iD += 128;
                }
                sb.append((char) (iD - 1));
                return b.ASCII_ENCODE;
            }
        } while (cVar.a() > 0);
        return b.ASCII_ENCODE;
    }

    private static void d(n1.c cVar, StringBuilder sb, Collection<byte[]> collection) throws h {
        int iC = cVar.c() + 1;
        int i4 = iC + 1;
        int i5 = i(cVar.d(8), iC);
        if (i5 == 0) {
            i5 = cVar.a() / 8;
        } else if (i5 >= 250) {
            i5 = ((i5 - 249) * 250) + i(cVar.d(8), i4);
            i4++;
        }
        if (i5 < 0) {
            throw h.a();
        }
        byte[] bArr = new byte[i5];
        int i6 = 0;
        while (i6 < i5) {
            if (cVar.a() < 8) {
                throw h.a();
            }
            bArr[i6] = (byte) i(cVar.d(8), i4);
            i6++;
            i4++;
        }
        collection.add(bArr);
        try {
            sb.append(new String(bArr, "ISO8859_1"));
        } catch (UnsupportedEncodingException e4) {
            throw new IllegalStateException("Platform does not support required encoding: ".concat(String.valueOf(e4)));
        }
    }

    private static void e(n1.c cVar, StringBuilder sb) throws h {
        int iD;
        int i4;
        char c5;
        char c6;
        int[] iArr = new int[3];
        boolean z4 = false;
        int i5 = 0;
        while (cVar.a() != 8 && (iD = cVar.d(8)) != 254) {
            h(iD, cVar.d(8), iArr);
            for (int i6 = 0; i6 < 3; i6++) {
                int i7 = iArr[i6];
                if (i5 != 0) {
                    if (i5 == 1) {
                        if (z4) {
                            i4 = i7 + 128;
                            c6 = (char) i4;
                            sb.append(c6);
                            z4 = false;
                        }
                        c5 = (char) i7;
                        sb.append(c5);
                    } else if (i5 == 2) {
                        char[] cArr = f5761b;
                        if (i7 < cArr.length) {
                            c5 = cArr[i7];
                            if (z4) {
                                c6 = (char) (c5 + 128);
                                sb.append(c6);
                                z4 = false;
                            }
                        } else if (i7 == 27) {
                            c5 = 29;
                        } else {
                            if (i7 != 30) {
                                throw h.a();
                            }
                            z4 = true;
                        }
                        sb.append(c5);
                    } else {
                        if (i5 != 3) {
                            throw h.a();
                        }
                        if (z4) {
                            i4 = i7 + 224;
                            c6 = (char) i4;
                            sb.append(c6);
                            z4 = false;
                        } else {
                            i7 += 96;
                            c5 = (char) i7;
                            sb.append(c5);
                        }
                    }
                    i5 = 0;
                } else if (i7 < 3) {
                    i5 = i7 + 1;
                } else {
                    char[] cArr2 = f5760a;
                    if (i7 >= cArr2.length) {
                        throw h.a();
                    }
                    char c7 = cArr2[i7];
                    if (z4) {
                        sb.append((char) (c7 + 128));
                        z4 = false;
                    } else {
                        sb.append(c7);
                    }
                }
            }
            if (cVar.a() <= 0) {
                return;
            }
        }
    }

    private static void f(n1.c cVar, StringBuilder sb) {
        while (cVar.a() > 16) {
            for (int i4 = 0; i4 < 4; i4++) {
                int iD = cVar.d(6);
                if (iD == 31) {
                    int iB = 8 - cVar.b();
                    if (iB != 8) {
                        cVar.d(iB);
                        return;
                    }
                    return;
                }
                if ((iD & 32) == 0) {
                    iD |= 64;
                }
                sb.append((char) iD);
            }
            if (cVar.a() <= 0) {
                return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0037 A[PHI: r4
  0x0037: PHI (r4v12 char) = (r4v11 char), (r4v15 char) binds: [B:30:0x004e, B:21:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    private static void g(n1.c cVar, StringBuilder sb) throws h {
        int iD;
        char c5;
        char c6;
        int[] iArr = new int[3];
        boolean z4 = false;
        int i4 = 0;
        while (cVar.a() != 8 && (iD = cVar.d(8)) != 254) {
            h(iD, cVar.d(8), iArr);
            for (int i5 = 0; i5 < 3; i5++) {
                int i6 = iArr[i5];
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 == 2) {
                            char[] cArr = f5763d;
                            if (i6 < cArr.length) {
                                c5 = cArr[i6];
                                if (z4) {
                                    c6 = (char) (c5 + 128);
                                    sb.append(c6);
                                    z4 = false;
                                }
                            } else if (i6 == 27) {
                                c5 = 29;
                            } else {
                                if (i6 != 30) {
                                    throw h.a();
                                }
                                z4 = true;
                            }
                            sb.append(c5);
                        } else {
                            if (i4 != 3) {
                                throw h.a();
                            }
                            char[] cArr2 = f5764e;
                            if (i6 >= cArr2.length) {
                                throw h.a();
                            }
                            c5 = cArr2[i6];
                            if (z4) {
                                c6 = (char) (c5 + 128);
                                sb.append(c6);
                                z4 = false;
                            } else {
                                sb.append(c5);
                            }
                        }
                    } else if (z4) {
                        c6 = (char) (i6 + 128);
                        sb.append(c6);
                        z4 = false;
                    } else {
                        c5 = (char) i6;
                        sb.append(c5);
                    }
                    i4 = 0;
                } else if (i6 < 3) {
                    i4 = i6 + 1;
                } else {
                    char[] cArr3 = f5762c;
                    if (i6 >= cArr3.length) {
                        throw h.a();
                    }
                    char c7 = cArr3[i6];
                    if (z4) {
                        sb.append((char) (c7 + 128));
                        z4 = false;
                    } else {
                        sb.append(c7);
                    }
                }
            }
            if (cVar.a() <= 0) {
                return;
            }
        }
    }

    private static void h(int i4, int i5, int[] iArr) {
        int i6 = ((i4 << 8) + i5) - 1;
        int i7 = i6 / 1600;
        iArr[0] = i7;
        int i8 = i6 - (i7 * 1600);
        int i9 = i8 / 40;
        iArr[1] = i9;
        iArr[2] = i8 - (i9 * 40);
    }

    private static int i(int i4, int i5) {
        int i6 = i4 - (((i5 * 149) % 255) + 1);
        return i6 >= 0 ? i6 : i6 + 256;
    }
}
