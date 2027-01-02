package w1;

import java.util.Collection;
import java.util.Collections;

public class h extends s {
    private static int h(boolean[] zArr, int i4, int i5) {
        for (int i6 = 0; i6 < 9; i6++) {
            boolean z4 = true;
            int i7 = i4 + i6;
            if (((1 << (8 - i6)) & i5) == 0) {
                z4 = false;
            }
            zArr[i7] = z4;
        }
        return 9;
    }

    private static int i(String str, int i4) {
        int iIndexOf = 0;
        int i5 = 1;
        for (int length = str.length() - 1; length >= 0; length--) {
            iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(length)) * i5;
            i5++;
            if (i5 > i4) {
                i5 = 1;
            }
        }
        return iIndexOf % 47;
    }

    static String j(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(length << 1);
        for (int i5 = 0; i5 < length; i5++) {
            char cCharAt = str.charAt(i5);
            if (cCharAt == 0) {
                sb.append("bU");
            } else if (cCharAt <= 26) {
                sb.append('a');
                sb.append((char) ('A' + (cCharAt - 1)));
            } else if (cCharAt <= 31) {
                sb.append('b');
                sb.append((char) ('A' + (cCharAt - 27)));
            } else if (cCharAt == ' ' || cCharAt == '$' || cCharAt == '%' || cCharAt == '+') {
                sb.append(cCharAt);
            } else if (cCharAt <= ',') {
                sb.append('c');
                sb.append((char) ('A' + (cCharAt - '!')));
            } else if (cCharAt <= '9') {
                sb.append(cCharAt);
            } else if (cCharAt == ':') {
                sb.append("cZ");
            } else if (cCharAt <= '?') {
                sb.append('b');
                sb.append((char) ('F' + (cCharAt - ';')));
            } else if (cCharAt == '@') {
                sb.append("bV");
            } else if (cCharAt <= 'Z') {
                sb.append(cCharAt);
            } else if (cCharAt <= '_') {
                sb.append('b');
                sb.append((char) ('K' + (cCharAt - '[')));
            } else if (cCharAt == '`') {
                sb.append("bW");
            } else if (cCharAt <= 'z') {
                sb.append('d');
                sb.append((char) ('A' + (cCharAt - 'a')));
            } else if (cCharAt <= 127) {
                sb.append('b');
                sb.append((char) ('P' + (cCharAt - '{')));
            } else {
                throw new IllegalArgumentException("Requested content contains a non-encodable character: '" + cCharAt + "'");
            }
        }
        return sb.toString();
    }

    @Override // w1.s
    public boolean[] d(String str) {
        String strJ = j(str);
        int length = strJ.length();
        if (length > 80) {
            throw new IllegalArgumentException("Requested contents should be less than 80 digits long after converting to extended encoding, but got ".concat(String.valueOf(length)));
        }
        boolean[] zArr = new boolean[((strJ.length() + 2 + 2) * 9) + 1];
        int iH = h(zArr, 0, g.f6375e);
        for (int i4 = 0; i4 < length; i4++) {
            iH += h(zArr, iH, g.f6374d["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(strJ.charAt(i4))]);
        }
        int i5 = i(strJ, 20);
        int[] iArr = g.f6374d;
        int iH2 = iH + h(zArr, iH, iArr[i5]);
        int iH3 = iH2 + h(zArr, iH2, iArr[i(strJ + "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".charAt(i5), 15)]);
        zArr[iH3 + h(zArr, iH3, g.f6375e)] = true;
        return zArr;
    }

    @Override // w1.s
    protected Collection<g1.a> f() {
        return Collections.singleton(g1.a.CODE_93);
    }
}
