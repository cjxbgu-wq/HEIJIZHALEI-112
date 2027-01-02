package w1;

import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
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
        int i4;
        String str2;
        int length = str.length();
        StringBuilder sb = new StringBuilder(length << 1);
        for (int i5 = 0; i5 < length; i5++) {
            char cCharAt = str.charAt(i5);
            if (cCharAt == 0) {
                str2 = "bU";
            } else {
                if (cCharAt <= 26) {
                    sb.append('a');
                    i4 = (cCharAt + 'A') - 1;
                } else if (cCharAt <= 31) {
                    sb.append('b');
                    i4 = (cCharAt + 'A') - 27;
                } else {
                    if (cCharAt != ' ' && cCharAt != '$' && cCharAt != '%' && cCharAt != '+') {
                        if (cCharAt <= ',') {
                            sb.append('c');
                            i4 = (cCharAt + 'A') - 33;
                        } else if (cCharAt > '9') {
                            if (cCharAt == ':') {
                                str2 = "cZ";
                            } else if (cCharAt <= '?') {
                                sb.append('b');
                                i4 = (cCharAt + 'F') - 59;
                            } else if (cCharAt == '@') {
                                str2 = "bV";
                            } else {
                                if (cCharAt > 'Z') {
                                    if (cCharAt <= '_') {
                                        sb.append('b');
                                        i4 = (cCharAt + 'K') - 91;
                                    } else if (cCharAt == '`') {
                                        str2 = "bW";
                                    } else if (cCharAt <= 'z') {
                                        sb.append('d');
                                        i4 = (cCharAt + 'A') - 97;
                                    } else {
                                        if (cCharAt > 127) {
                                            throw new IllegalArgumentException("Requested content contains a non-encodable character: '" + cCharAt + "'");
                                        }
                                        sb.append('b');
                                        i4 = (cCharAt + 'P') - 123;
                                    }
                                }
                            }
                        }
                    }
                    sb.append(cCharAt);
                }
                cCharAt = (char) i4;
                sb.append(cCharAt);
            }
            sb.append(str2);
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
