package i2;

import g1.g;
import g1.v;
import g2.h;
import g2.j;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f4133a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4134a;

        static {
            int[] iArr = new int[h.values().length];
            f4134a = iArr;
            try {
                iArr[h.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4134a[h.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4134a[h.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4134a[h.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static void a(String str, n1.a aVar, String str2) throws v {
        try {
            for (byte b5 : str.getBytes(str2)) {
                aVar.c(b5, 8);
            }
        } catch (UnsupportedEncodingException e4) {
            throw new v(e4);
        }
    }

    static void b(CharSequence charSequence, n1.a aVar) throws v {
        int length = charSequence.length();
        int i4 = 0;
        while (i4 < length) {
            int iP = p(charSequence.charAt(i4));
            if (iP == -1) {
                throw new v();
            }
            int i5 = i4 + 1;
            if (i5 < length) {
                int iP2 = p(charSequence.charAt(i5));
                if (iP2 == -1) {
                    throw new v();
                }
                aVar.c((iP * 45) + iP2, 11);
                i4 += 2;
            } else {
                aVar.c(iP, 6);
                i4 = i5;
            }
        }
    }

    static void c(String str, h hVar, n1.a aVar, String str2) throws v {
        int i4 = a.f4134a[hVar.ordinal()];
        if (i4 == 1) {
            h(str, aVar);
            return;
        }
        if (i4 == 2) {
            b(str, aVar);
        } else if (i4 == 3) {
            a(str, aVar, str2);
        } else {
            if (i4 != 4) {
                throw new v("Invalid mode: ".concat(String.valueOf(hVar)));
            }
            e(str, aVar);
        }
    }

    private static void d(n1.d dVar, n1.a aVar) {
        aVar.c(h.ECI.b(), 4);
        aVar.c(dVar.c(), 8);
    }

    static void e(String str, n1.a aVar) throws v {
        int i4;
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            if (bytes.length % 2 != 0) {
                throw new v("Kanji byte size not even");
            }
            int length = bytes.length - 1;
            for (int i5 = 0; i5 < length; i5 += 2) {
                int i6 = ((bytes[i5] & 255) << 8) | (bytes[i5 + 1] & 255);
                int i7 = 33088;
                if (i6 >= 33088 && i6 <= 40956) {
                    i4 = i6 - i7;
                } else if (i6 < 57408 || i6 > 60351) {
                    i4 = -1;
                } else {
                    i7 = 49472;
                    i4 = i6 - i7;
                }
                if (i4 == -1) {
                    throw new v("Invalid byte sequence");
                }
                aVar.c(((i4 >> 8) * 192) + (i4 & 255), 13);
            }
        } catch (UnsupportedEncodingException e4) {
            throw new v(e4);
        }
    }

    static void f(int i4, j jVar, h hVar, n1.a aVar) throws v {
        int iC = hVar.c(jVar);
        int i5 = 1 << iC;
        if (i4 < i5) {
            aVar.c(i4, iC);
            return;
        }
        throw new v(i4 + " is bigger than " + (i5 - 1));
    }

    static void g(h hVar, n1.a aVar) {
        aVar.c(hVar.b(), 4);
    }

    static void h(CharSequence charSequence, n1.a aVar) {
        int length = charSequence.length();
        int i4 = 0;
        while (i4 < length) {
            int iCharAt = charSequence.charAt(i4) - '0';
            int i5 = i4 + 2;
            if (i5 < length) {
                aVar.c((iCharAt * 100) + ((charSequence.charAt(i4 + 1) - '0') * 10) + (charSequence.charAt(i5) - '0'), 10);
                i4 += 3;
            } else {
                i4++;
                if (i4 < length) {
                    aVar.c((iCharAt * 10) + (charSequence.charAt(i4) - '0'), 7);
                    i4 = i5;
                } else {
                    aVar.c(iCharAt, 4);
                }
            }
        }
    }

    private static int i(h hVar, n1.a aVar, n1.a aVar2, j jVar) {
        return aVar.l() + hVar.c(jVar) + aVar2.l();
    }

    private static int j(b bVar) {
        return d.a(bVar) + d.c(bVar) + d.d(bVar) + d.e(bVar);
    }

    private static int k(n1.a aVar, g2.f fVar, j jVar, b bVar) throws v {
        int i4 = Integer.MAX_VALUE;
        int i5 = -1;
        for (int i6 = 0; i6 < 8; i6++) {
            e.a(aVar, fVar, jVar, i6, bVar);
            int iJ = j(bVar);
            if (iJ < i4) {
                i5 = i6;
                i4 = iJ;
            }
        }
        return i5;
    }

    private static h l(String str, String str2) {
        if ("Shift_JIS".equals(str2) && s(str)) {
            return h.KANJI;
        }
        boolean z4 = false;
        boolean z5 = false;
        for (int i4 = 0; i4 < str.length(); i4++) {
            char cCharAt = str.charAt(i4);
            if (cCharAt >= '0' && cCharAt <= '9') {
                z5 = true;
            } else {
                if (p(cCharAt) == -1) {
                    return h.BYTE;
                }
                z4 = true;
            }
        }
        if (z4) {
            return h.ALPHANUMERIC;
        }
        return z5 ? h.NUMERIC : h.BYTE;
    }

    private static j m(int i4, g2.f fVar) throws v {
        for (int i5 = 1; i5 <= 40; i5++) {
            j jVarI = j.i(i5);
            if (v(i4, jVarI, fVar)) {
                return jVarI;
            }
        }
        throw new v("Data too big");
    }

    /* JADX WARN: Code duplicated, block: B:35:0x009a  */
    /* JADX WARN: Code duplicated, block: B:47:0x010c  */
    public static f n(String str, g2.f fVar, Map<g, ?> map) throws v {
        j jVarT;
        int iK;
        n1.d dVarA;
        boolean z4 = map != null && map.containsKey(g.CHARACTER_SET);
        String string = z4 ? map.get(g.CHARACTER_SET).toString() : "ISO-8859-1";
        h hVarL = l(str, string);
        n1.a aVar = new n1.a();
        h hVar = h.BYTE;
        if (hVarL == hVar && z4 && (dVarA = n1.d.a(string)) != null) {
            d(dVarA, aVar);
        }
        if ((map != null && map.containsKey(g.GS1_FORMAT)) && Boolean.parseBoolean(map.get(g.GS1_FORMAT).toString())) {
            g(h.FNC1_FIRST_POSITION, aVar);
        }
        g(hVarL, aVar);
        n1.a aVar2 = new n1.a();
        c(str, hVarL, aVar2, string);
        if (map != null) {
            g gVar = g.QR_VERSION;
            if (map.containsKey(gVar)) {
                jVarT = j.i(Integer.parseInt(map.get(gVar).toString()));
                if (!v(i(hVarL, aVar, aVar2, jVarT), jVarT, fVar)) {
                    throw new v("Data too big for requested version");
                }
            } else {
                jVarT = t(fVar, hVarL, aVar, aVar2);
            }
        } else {
            jVarT = t(fVar, hVarL, aVar, aVar2);
        }
        n1.a aVar3 = new n1.a();
        aVar3.b(aVar);
        f(hVarL == hVar ? aVar2.m() : str.length(), jVarT, hVarL, aVar3);
        aVar3.b(aVar2);
        j.b bVarF = jVarT.f(fVar);
        int iH = jVarT.h() - bVarF.d();
        u(iH, aVar3);
        n1.a aVarR = r(aVar3, jVarT.h(), iH, bVarF.c());
        f fVar2 = new f();
        fVar2.c(fVar);
        fVar2.f(hVarL);
        fVar2.g(jVarT);
        int iE = jVarT.e();
        b bVar = new b(iE, iE);
        if (map != null) {
            g gVar2 = g.QR_MASK_PATTERN;
            if (map.containsKey(gVar2)) {
                iK = Integer.parseInt(map.get(gVar2).toString());
                if (!f.b(iK)) {
                    iK = -1;
                }
            } else {
                iK = -1;
            }
        } else {
            iK = -1;
        }
        if (iK == -1) {
            iK = k(aVarR, fVar, jVarT, bVar);
        }
        fVar2.d(iK);
        e.a(aVarR, fVar, jVarT, iK, bVar);
        fVar2.e(bVar);
        return fVar2;
    }

    static byte[] o(byte[] bArr, int i4) {
        int length = bArr.length;
        int[] iArr = new int[length + i4];
        for (int i5 = 0; i5 < length; i5++) {
            iArr[i5] = bArr[i5] & 255;
        }
        new p1.d(p1.a.f5416l).b(iArr, i4);
        byte[] bArr2 = new byte[i4];
        for (int i6 = 0; i6 < i4; i6++) {
            bArr2[i6] = (byte) iArr[length + i6];
        }
        return bArr2;
    }

    static int p(int i4) {
        int[] iArr = f4133a;
        if (i4 < iArr.length) {
            return iArr[i4];
        }
        return -1;
    }

    static void q(int i4, int i5, int i6, int i7, int[] iArr, int[] iArr2) throws v {
        if (i7 >= i6) {
            throw new v("Block ID too large");
        }
        int i8 = i4 % i6;
        int i9 = i6 - i8;
        int i10 = i4 / i6;
        int i11 = i10 + 1;
        int i12 = i5 / i6;
        int i13 = i12 + 1;
        int i14 = i10 - i12;
        int i15 = i11 - i13;
        if (i14 != i15) {
            throw new v("EC bytes mismatch");
        }
        if (i6 != i9 + i8) {
            throw new v("RS blocks mismatch");
        }
        if (i4 != ((i12 + i14) * i9) + ((i13 + i15) * i8)) {
            throw new v("Total bytes mismatch");
        }
        if (i7 < i9) {
            iArr[0] = i12;
            iArr2[0] = i14;
        } else {
            iArr[0] = i13;
            iArr2[0] = i15;
        }
    }

    static n1.a r(n1.a aVar, int i4, int i5, int i6) throws v {
        if (aVar.m() != i5) {
            throw new v("Number of bits and data bytes does not match");
        }
        ArrayList arrayList = new ArrayList(i6);
        int i7 = 0;
        int iMax = 0;
        int iMax2 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            int[] iArr = new int[1];
            int[] iArr2 = new int[1];
            q(i4, i5, i6, i8, iArr, iArr2);
            int i9 = iArr[0];
            byte[] bArr = new byte[i9];
            aVar.s(i7 << 3, bArr, 0, i9);
            byte[] bArrO = o(bArr, iArr2[0]);
            arrayList.add(new i2.a(bArr, bArrO));
            iMax = Math.max(iMax, i9);
            iMax2 = Math.max(iMax2, bArrO.length);
            i7 += iArr[0];
        }
        if (i5 != i7) {
            throw new v("Data bytes does not match offset");
        }
        n1.a aVar2 = new n1.a();
        for (int i10 = 0; i10 < iMax; i10++) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                byte[] bArrA = ((i2.a) it.next()).a();
                if (i10 < bArrA.length) {
                    aVar2.c(bArrA[i10], 8);
                }
            }
        }
        for (int i11 = 0; i11 < iMax2; i11++) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                byte[] bArrB = ((i2.a) it2.next()).b();
                if (i11 < bArrB.length) {
                    aVar2.c(bArrB[i11], 8);
                }
            }
        }
        if (i4 == aVar2.m()) {
            return aVar2;
        }
        throw new v("Interleaving error: " + i4 + " and " + aVar2.m() + " differ.");
    }

    private static boolean s(String str) {
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            if (length % 2 != 0) {
                return false;
            }
            for (int i4 = 0; i4 < length; i4 += 2) {
                int i5 = bytes[i4] & 255;
                if ((i5 < 129 || i5 > 159) && (i5 < 224 || i5 > 235)) {
                    return false;
                }
            }
            return true;
        } catch (UnsupportedEncodingException unused) {
            return false;
        }
    }

    private static j t(g2.f fVar, h hVar, n1.a aVar, n1.a aVar2) {
        return m(i(hVar, aVar, aVar2, m(i(hVar, aVar, aVar2, j.i(1)), fVar)), fVar);
    }

    static void u(int i4, n1.a aVar) throws v {
        int i5 = i4 << 3;
        if (aVar.l() > i5) {
            throw new v("data bits cannot fit in the QR Code" + aVar.l() + " > " + i5);
        }
        for (int i6 = 0; i6 < 4 && aVar.l() < i5; i6++) {
            aVar.a(false);
        }
        int iL = aVar.l() & 7;
        if (iL > 0) {
            while (iL < 8) {
                aVar.a(false);
                iL++;
            }
        }
        int iM = i4 - aVar.m();
        for (int i7 = 0; i7 < iM; i7++) {
            aVar.c((i7 & 1) == 0 ? 236 : 17, 8);
        }
        if (aVar.l() != i5) {
            throw new v("Bits size does not equal capacity");
        }
    }

    private static boolean v(int i4, j jVar, g2.f fVar) {
        return jVar.h() - jVar.f(fVar).d() >= (i4 + 7) / 8;
    }
}
