package w1;

import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f6400c = {24, 20, 18, 17, 12, 6, 3, 10, 9, 5};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f6401a = new int[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StringBuilder f6402b = new StringBuilder();

    w() {
    }

    private int a(n1.a aVar, int[] iArr, StringBuilder sb) throws g1.m {
        int[] iArr2 = this.f6401a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iL = aVar.l();
        int iK = iArr[1];
        int i4 = 0;
        for (int i5 = 0; i5 < 5 && iK < iL; i5++) {
            int iK2 = y.k(aVar, iArr2, iK, y.f6410h);
            sb.append((char) ((iK2 % 10) + 48));
            for (int i6 : iArr2) {
                iK += i6;
            }
            if (iK2 >= 10) {
                i4 |= 1 << (4 - i5);
            }
            if (i5 != 4) {
                iK = aVar.k(aVar.j(iK));
            }
        }
        if (sb.length() != 5) {
            throw g1.m.a();
        }
        if (d(sb.toString()) == c(i4)) {
            return iK;
        }
        throw g1.m.a();
    }

    private static int c(int i4) throws g1.m {
        for (int i5 = 0; i5 < 10; i5++) {
            if (i4 == f6400c[i5]) {
                return i5;
            }
        }
        throw g1.m.a();
    }

    private static int d(CharSequence charSequence) {
        int length = charSequence.length();
        int iCharAt = 0;
        for (int i4 = length - 2; i4 >= 0; i4 -= 2) {
            iCharAt += charSequence.charAt(i4) - '0';
        }
        int iCharAt2 = iCharAt * 3;
        for (int i5 = length - 1; i5 >= 0; i5 -= 2) {
            iCharAt2 += charSequence.charAt(i5) - '0';
        }
        return (iCharAt2 * 3) % 10;
    }

    private static String e(String str) {
        byte b5 = 0;
        char cCharAt = str.charAt(0);
        String str2 = "";
        if (cCharAt == '0') {
            str2 = "£";
        } else if (cCharAt == '5') {
            str2 = "$";
        } else if (cCharAt == '9') {
            switch (str.hashCode()) {
                case 54118329:
                    if (!str.equals("90000")) {
                        b5 = -1;
                    }
                    break;
                case 54395376:
                    b5 = !str.equals("99990") ? (byte) -1 : (byte) 1;
                    break;
                case 54395377:
                    b5 = !str.equals("99991") ? (byte) -1 : (byte) 2;
                    break;
                default:
                    b5 = -1;
                    break;
            }
            switch (b5) {
                case 0:
                    return null;
                case 1:
                    return "Used";
                case 2:
                    return "0.00";
            }
        }
        int i4 = Integer.parseInt(str.substring(1));
        String strValueOf = String.valueOf(i4 / 100);
        int i5 = i4 % 100;
        return str2 + strValueOf + '.' + (i5 < 10 ? "0".concat(String.valueOf(i5)) : String.valueOf(i5));
    }

    private static Map<g1.r, Object> f(String str) {
        String strE;
        if (str.length() != 5 || (strE = e(str)) == null) {
            return null;
        }
        EnumMap enumMap = new EnumMap(g1.r.class);
        enumMap.put(g1.r.SUGGESTED_PRICE, strE);
        return enumMap;
    }

    g1.q b(int i4, n1.a aVar, int[] iArr) throws g1.m {
        StringBuilder sb = this.f6402b;
        sb.setLength(0);
        int iA = a(aVar, iArr, sb);
        String string = sb.toString();
        Map<g1.r, Object> mapF = f(string);
        float f4 = i4;
        g1.q qVar = new g1.q(string, null, new g1.s[]{new g1.s((iArr[0] + iArr[1]) / 2.0f, f4), new g1.s(iA, f4)}, g1.a.UPC_EAN_EXTENSION);
        if (mapF != null) {
            qVar.g(mapF);
        }
        return qVar;
    }
}
