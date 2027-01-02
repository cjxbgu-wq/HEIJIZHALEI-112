package w1;

import java.util.Collection;
import java.util.Collections;

public final class f extends s {
    private static void h(int i4, int[] iArr) {
        for (int i5 = 0; i5 < 9; i5++) {
            int i6 = 1;
            if (((1 << (8 - i5)) & i4) != 0) {
                i6 = 2;
            }
            iArr[i5] = i6;
        }
    }

    private static String i(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder();
        for (int i6 = 0; i6 < length; i6++) {
            char cCharAt = str.charAt(i6);
            if (cCharAt == 0) {
                sb.append("%U");
            } else if (cCharAt == ' ' || cCharAt == '-' || cCharAt == '.') {
                sb.append(cCharAt);
            } else if (cCharAt == '@') {
                sb.append("%V");
            } else if (cCharAt == '`') {
                sb.append("%W");
            } else if (cCharAt <= 26) {
                sb.append('$');
                sb.append((char) ('A' + (cCharAt - 1)));
            } else if (cCharAt < ' ') {
                sb.append('%');
                sb.append((char) ('A' + (cCharAt - 27)));
            } else if (cCharAt <= ',' || cCharAt == '/' || cCharAt == ':') {
                sb.append('/');
                sb.append((char) ('A' + (cCharAt - '!')));
            } else if (cCharAt <= '9') {
                sb.append(cCharAt);
            } else if (cCharAt <= '?') {
                sb.append('%');
                sb.append((char) ('F' + (cCharAt - ';')));
            } else if (cCharAt <= 'Z') {
                sb.append(cCharAt);
            } else if (cCharAt <= '_') {
                sb.append('%');
                sb.append((char) ('K' + (cCharAt - '[')));
            } else if (cCharAt <= 'z') {
                sb.append('+');
                sb.append((char) ('A' + (cCharAt - 'a')));
            } else if (cCharAt <= 127) {
                sb.append('%');
                sb.append((char) ('P' + (cCharAt - '{')));
            } else {
                throw new IllegalArgumentException("Requested content contains a non-encodable character: '" + str.charAt(i6) + "'");
            }
        }
        return sb.toString();
    }

    @Override // w1.s
    public boolean[] d(String str) {
        int length = str.length();
        if (length > 80) {
            throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
        }
        for (int i4 = 0; i4 < length; i4++) {
            if ("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i4)) < 0) {
                str = i(str);
                length = str.length();
                if (length <= 80) {
                    break;
                }
                throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got " + length + " (extended full ASCII mode)");
            }
        }
        int[] iArr = new int[9];
        boolean[] zArr = new boolean[(length * 13) + 25];
        h(148, iArr);
        int iB = s.b(zArr, 0, iArr, true);
        int[] iArr2 = {1};
        int iB2 = iB + s.b(zArr, iB, iArr2, false);
        for (int i5 = 0; i5 < length; i5++) {
            h(e.f6368e["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i5))], iArr);
            int iB3 = iB2 + s.b(zArr, iB2, iArr, true);
            iB2 = iB3 + s.b(zArr, iB3, iArr2, false);
        }
        h(148, iArr);
        s.b(zArr, iB2, iArr, true);
        return zArr;
    }

    @Override // w1.s
    protected Collection<g1.a> f() {
        return Collections.singleton(g1.a.CODE_39);
    }
}
