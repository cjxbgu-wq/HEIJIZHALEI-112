package w1;

import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class b extends s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char[] f6358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char[] f6359c = {'T', 'N', '*', 'E'};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final char[] f6360d = {'/', ':', '+', '.'};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final char f6361e;

    static {
        char[] cArr = {'A', 'B', 'C', 'D'};
        f6358b = cArr;
        f6361e = cArr[0];
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0084  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:48:0x0100  */
    /* JADX WARN: Code duplicated, block: B:50:0x0104  */
    /* JADX WARN: Code duplicated, block: B:53:0x010b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0110  */
    /* JADX WARN: Code duplicated, block: B:55:0x0115  */
    /* JADX WARN: Code duplicated, block: B:56:0x011a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0122  */
    /* JADX WARN: Code duplicated, block: B:63:0x012d A[LOOP:2: B:58:0x011d->B:63:0x012d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x0139  */
    /* JADX WARN: Code duplicated, block: B:76:0x015d  */
    /* JADX WARN: Code duplicated, block: B:87:0x0161 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0126 A[SYNTHETIC] */
    @Override // w1.s
    public boolean[] d(String str) {
        StringBuilder sb;
        int i4;
        int i5;
        boolean[] zArr;
        int i6;
        int i7;
        char upperCase;
        int i8;
        char[] cArr;
        int i9;
        int i10;
        int i11;
        boolean z4;
        if (str.length() >= 2) {
            char upperCase2 = Character.toUpperCase(str.charAt(0));
            char upperCase3 = Character.toUpperCase(str.charAt(str.length() - 1));
            char[] cArr2 = f6358b;
            boolean zI = a.i(cArr2, upperCase2);
            boolean zI2 = a.i(cArr2, upperCase3);
            char[] cArr3 = f6359c;
            boolean zI3 = a.i(cArr3, upperCase2);
            boolean zI4 = a.i(cArr3, upperCase3);
            if (zI) {
                if (!zI2) {
                    throw new IllegalArgumentException("Invalid start/end guards: ".concat(str));
                }
            } else if (!zI3) {
                if (zI2 || zI4) {
                    throw new IllegalArgumentException("Invalid start/end guards: ".concat(str));
                }
                sb = new StringBuilder();
            } else if (!zI4) {
                throw new IllegalArgumentException("Invalid start/end guards: ".concat(str));
            }
            i4 = 20;
            for (i5 = 1; i5 < str.length() - 1; i5++) {
                if (!Character.isDigit(str.charAt(i5)) || str.charAt(i5) == '-' || str.charAt(i5) == '$') {
                    i4 += 9;
                } else {
                    if (!a.i(f6360d, str.charAt(i5))) {
                        throw new IllegalArgumentException("Cannot encode : '" + str.charAt(i5) + '\'');
                    }
                    i4 += 10;
                }
            }
            zArr = new boolean[i4 + (str.length() - 1)];
            i7 = 0;
            for (i6 = 0; i6 < str.length(); i6++) {
                upperCase = Character.toUpperCase(str.charAt(i6));
                if (i6 != 0 || i6 == str.length() - 1) {
                    if (upperCase == '*') {
                        upperCase = 'C';
                    } else if (upperCase == 'E') {
                        upperCase = 'D';
                    } else if (upperCase == 'N') {
                        upperCase = 'B';
                    } else if (upperCase == 'T') {
                        upperCase = 'A';
                    }
                }
                i8 = 0;
                while (true) {
                    cArr = a.f6349d;
                    if (i8 < cArr.length) {
                        i9 = 0;
                        break;
                    }
                    if (upperCase == cArr[i8]) {
                        i9 = a.f6350e[i8];
                        break;
                    }
                    i8++;
                }
                i10 = 0;
                i11 = 0;
                z4 = true;
                while (i10 < 7) {
                    zArr[i7] = z4;
                    i7++;
                    if (((i9 >> (6 - i10)) & 1) != 0 || i11 == 1) {
                        z4 = !z4;
                        i10++;
                        i11 = 0;
                    } else {
                        i11++;
                    }
                }
                if (i6 < str.length() - 1) {
                    zArr[i7] = false;
                    i7++;
                }
            }
            return zArr;
        }
        sb = new StringBuilder();
        char c5 = f6361e;
        sb.append(c5);
        sb.append(str);
        sb.append(c5);
        str = sb.toString();
        i4 = 20;
        while (i5 < str.length() - 1) {
            if (Character.isDigit(str.charAt(i5))) {
                i4 += 9;
            } else {
                i4 += 9;
            }
        }
        zArr = new boolean[i4 + (str.length() - 1)];
        i7 = 0;
        while (i6 < str.length()) {
            upperCase = Character.toUpperCase(str.charAt(i6));
            if (i6 != 0) {
                if (upperCase == '*') {
                    upperCase = 'C';
                } else if (upperCase == 'E') {
                    upperCase = 'D';
                } else if (upperCase == 'N') {
                    upperCase = 'B';
                } else if (upperCase == 'T') {
                    upperCase = 'A';
                }
            } else if (upperCase == '*') {
                upperCase = 'C';
            } else if (upperCase == 'E') {
                upperCase = 'D';
            } else if (upperCase == 'N') {
                upperCase = 'B';
            } else if (upperCase == 'T') {
                upperCase = 'A';
            }
            i8 = 0;
            while (true) {
                cArr = a.f6349d;
                if (i8 < cArr.length) {
                    i9 = 0;
                    break;
                }
                if (upperCase == cArr[i8]) {
                    i9 = a.f6350e[i8];
                    break;
                }
                i8++;
            }
            i10 = 0;
            i11 = 0;
            z4 = true;
            while (i10 < 7) {
                zArr[i7] = z4;
                i7++;
                if (((i9 >> (6 - i10)) & 1) != 0) {
                }
                z4 = !z4;
                i10++;
                i11 = 0;
            }
            if (i6 < str.length() - 1) {
                zArr[i7] = false;
                i7++;
            }
        }
        return zArr;
    }

    @Override // w1.s
    protected Collection<g1.a> f() {
        return Collections.singleton(g1.a.CODABAR);
    }
}
