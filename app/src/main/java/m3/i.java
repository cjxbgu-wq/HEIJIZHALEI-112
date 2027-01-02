package m3;

import j3.u;
import j3.v;
import java.io.EOFException;

public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final j3.j f5191a = new j3.j("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    public static final boolean a(String str) {
        e3.f.e(str, "<this>");
        return f5191a.b(str);
    }

    public static final byte[] b(byte[] bArr) {
        e3.f.e(bArr, "address");
        return j(bArr) ? v2.j.v(bArr, g3.l.h(12, 16)) : bArr;
    }

    public static final boolean c(String str) {
        e3.f.e(str, "<this>");
        int length = str.length();
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = str.charAt(i4);
            if (e3.f.f(cCharAt, 31) <= 0 || e3.f.f(cCharAt, 127) >= 0 || v.M(" #%/:?@[\\]", cCharAt, 0, false, 6, null) != -1) {
                return true;
            }
        }
        return false;
    }

    public static final boolean d(String str) {
        e3.f.e(str, "<this>");
        int length = str.length();
        if (!(1 <= length && length < 254)) {
            return true;
        }
        int i4 = 0;
        while (true) {
            int iM = v.M(str, '.', i4, false, 4, null);
            int length2 = iM == -1 ? str.length() - i4 : iM - i4;
            if (!(1 <= length2 && length2 < 64)) {
                return true;
            }
            if (iM == -1 || iM == str.length() - 1) {
                return false;
            }
            i4 = iM + 1;
        }
    }

    public static final boolean e(String str, int i4, int i5, byte[] bArr, int i6) {
        e3.f.e(str, "input");
        e3.f.e(bArr, "address");
        int i7 = i6;
        while (i4 < i5) {
            if (i7 == bArr.length) {
                return false;
            }
            if (i7 != i6) {
                if (str.charAt(i4) != '.') {
                    return false;
                }
                i4++;
            }
            int i8 = i4;
            int i9 = 0;
            while (i8 < i5) {
                char cCharAt = str.charAt(i8);
                if (e3.f.f(cCharAt, 48) < 0 || e3.f.f(cCharAt, 57) > 0) {
                    break;
                }
                if ((i9 == 0 && i4 != i8) || (i9 = ((i9 * 10) + cCharAt) - 48) > 255) {
                    return false;
                }
                i8++;
            }
            if (i8 - i4 == 0) {
                return false;
            }
            bArr[i7] = (byte) i9;
            i7++;
            i4 = i8;
        }
        return i7 == i6 + 4;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0085 A[LOOP:1: B:30:0x0079->B:33:0x0085, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x008d A[EDGE_INSN: B:53:0x008d->B:34:0x008d BREAK  A[LOOP:1: B:30:0x0079->B:33:0x0085], SYNTHETIC] */
    public static final byte[] f(String str, int i4, int i5) {
        int i6;
        int i7;
        int iA;
        e3.f.e(str, "input");
        byte[] bArr = new byte[16];
        int i8 = i4;
        int i9 = -1;
        int i10 = -1;
        int i11 = 0;
        while (i8 < i5) {
            if (i11 == 16) {
                return null;
            }
            int i12 = i8 + 2;
            if (i12 <= i5 && u.w(str, "::", i8, false, 4, null)) {
                if (i9 != -1) {
                    return null;
                }
                i11 += 2;
                if (i12 == i5) {
                    i9 = i11;
                    break;
                }
                i10 = i12;
                i9 = i11;
                i8 = i10;
                i6 = 0;
                while (i8 < i5) {
                    iA = p.A(str.charAt(i8));
                    if (iA != -1) {
                        break;
                    }
                    i6 = (i6 << 4) + iA;
                    i8++;
                }
                i7 = i8 - i10;
                if (i7 != 0) {
                }
                return null;
            }
            if (i11 != 0) {
                if (!u.w(str, ":", i8, false, 4, null)) {
                    if (!u.w(str, ".", i8, false, 4, null) || !e(str, i10, i5, bArr, i11 - 2)) {
                        return null;
                    }
                    i11 += 2;
                    break;
                }
                i8++;
            }
            i10 = i8;
            i8 = i10;
            i6 = 0;
            while (i8 < i5) {
                iA = p.A(str.charAt(i8));
                if (iA != -1) {
                    break;
                }
                i6 = (i6 << 4) + iA;
                i8++;
            }
            i7 = i8 - i10;
            if (i7 != 0 || i7 > 4) {
                return null;
            }
            int i13 = i11 + 1;
            bArr[i11] = (byte) ((i6 >>> 8) & 255);
            i11 = i13 + 1;
            bArr[i13] = (byte) (i6 & 255);
        }
        if (i11 != 16) {
            if (i9 == -1) {
                return null;
            }
            v2.i.d(bArr, bArr, 16 - (i11 - i9), i9, i11);
            v2.i.j(bArr, (byte) 0, i9, (16 - i11) + i9);
        }
        return bArr;
    }

    public static final String g(String str) {
        e3.f.e(str, "host");
        try {
            b4.d dVarQ0 = new b4.d().x(str);
            b4.d dVar = new b4.d();
            while (!dVarQ0.z()) {
                if (!v3.b.a().c(dVarQ0.a0(), dVar)) {
                    return null;
                }
            }
            dVarQ0.x(k.a(dVar.Z()));
            v3.d dVar2 = v3.d.f6303a;
            String strC = dVar2.c(dVarQ0.Z());
            if (strC != null && e3.f.a(strC, k.a(strC))) {
                return dVar2.e(strC);
            }
            return null;
        } catch (java.io.IOException e4) {
            throw e3.Throwables.sneaky(e4);
        }
    }

    public static final String h(byte[] bArr) {
        e3.f.e(bArr, "address");
        if (bArr.length == 4) {
            return p.b(bArr[0], 255) + "." + p.b(bArr[1], 255) + "." + p.b(bArr[2], 255) + "." + p.b(bArr[3], 255);
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public static final String i(byte[] bArr) {
        e3.f.e(bArr, "address");
        int i4 = 0;
        int i5 = -1;
        int i6 = 0;
        int i7 = 0;
        while (i6 < bArr.length) {
            int i8 = i6;
            while (i8 < 16 && bArr[i8] == 0 && bArr[i8 + 1] == 0) {
                i8 += 2;
            }
            int i9 = i8 - i6;
            if (i9 > i7 && i9 >= 4) {
                i5 = i6;
                i7 = i9;
            }
            i6 = i8 + 2;
        }
        b4.d dVar = new b4.d();
        while (i4 < bArr.length) {
            if (i4 == i5) {
                dVar.B(58);
                i4 += i7;
                if (i4 == 16) {
                    dVar.B(58);
                }
            } else {
                if (i4 > 0) {
                    dVar.B(58);
                }
                dVar.j((p.b(bArr[i4], 255) << 8) | p.b(bArr[i4 + 1], 255));
                i4 += 2;
            }
        }
        try {
            return dVar.Z();
        } catch (java.io.IOException e4) {
            throw e3.Throwables.sneaky(e4);
        }
    }

    private static final boolean j(byte[] bArr) {
        if (bArr.length != 16) {
            return false;
        }
        for (int i4 = 0; i4 < 10; i4++) {
            if (bArr[i4] != 0) {
                return false;
            }
        }
        return bArr[10] == -1 && bArr[11] == -1;
    }

    public static final String k(String str) {
        e3.f.e(str, "<this>");
        if (!v.C(str, ":", false, 2, null)) {
            String strG = g(str);
            if (strG == null) {
                return null;
            }
            if ((strG.length() == 0) || c(strG) || d(strG)) {
                return null;
            }
            return strG;
        }
        byte[] bArrF = (u.x(str, "[", false, 2, null) && u.k(str, "]", false, 2, null)) ? f(str, 1, str.length() - 1) : f(str, 0, str.length());
        if (bArrF == null) {
            return null;
        }
        byte[] bArrB = b(bArrF);
        if (bArrB.length == 16) {
            return i(bArrB);
        }
        if (bArrB.length == 4) {
            return h(bArrB);
        }
        throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
    }
}
