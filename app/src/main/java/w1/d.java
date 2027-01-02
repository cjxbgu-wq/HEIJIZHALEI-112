package w1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class d extends s {

    private enum a {
        UNCODABLE,
        ONE_DIGIT,
        TWO_DIGITS,
        FNC_1
    }

    private static int h(CharSequence charSequence, int i4, int i5) {
        a aVarI;
        a aVarI2;
        char cCharAt;
        a aVarI3 = i(charSequence, i4);
        a aVar = a.ONE_DIGIT;
        if (aVarI3 == aVar) {
            return i5 == 101 ? 101 : 100;
        }
        a aVar2 = a.UNCODABLE;
        if (aVarI3 == aVar2) {
            return (i4 >= charSequence.length() || ((cCharAt = charSequence.charAt(i4)) >= ' ' && (i5 != 101 || (cCharAt >= '`' && (cCharAt < 241 || cCharAt > 244))))) ? 100 : 101;
        }
        if (i5 == 101 && aVarI3 == a.FNC_1) {
            return 101;
        }
        if (i5 == 99) {
            return 99;
        }
        if (i5 != 100) {
            if (aVarI3 == a.FNC_1) {
                aVarI3 = i(charSequence, i4 + 1);
            }
            return aVarI3 == a.TWO_DIGITS ? 99 : 100;
        }
        a aVar3 = a.FNC_1;
        if (aVarI3 == aVar3 || (aVarI = i(charSequence, i4 + 2)) == aVar2 || aVarI == aVar) {
            return 100;
        }
        if (aVarI == aVar3) {
            return i(charSequence, i4 + 3) == a.TWO_DIGITS ? 99 : 100;
        }
        int i6 = i4 + 4;
        while (true) {
            aVarI2 = i(charSequence, i6);
            if (aVarI2 != a.TWO_DIGITS) {
                break;
            }
            i6 += 2;
        }
        return aVarI2 == a.ONE_DIGIT ? 100 : 99;
    }

    private static a i(CharSequence charSequence, int i4) {
        int length = charSequence.length();
        if (i4 >= length) {
            return a.UNCODABLE;
        }
        char cCharAt = charSequence.charAt(i4);
        if (cCharAt == 241) {
            return a.FNC_1;
        }
        if (cCharAt < '0' || cCharAt > '9') {
            return a.UNCODABLE;
        }
        int i5 = i4 + 1;
        if (i5 >= length) {
            return a.ONE_DIGIT;
        }
        char cCharAt2 = charSequence.charAt(i5);
        return (cCharAt2 < '0' || cCharAt2 > '9') ? a.ONE_DIGIT : a.TWO_DIGITS;
    }

    @Override // w1.s
    public boolean[] d(String str) {
        int length = str.length();
        if (length <= 0 || length > 80) {
            throw new IllegalArgumentException("Contents length should be between 1 and 80 characters, but got ".concat(String.valueOf(length)));
        }
        int iB = 0;
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = str.charAt(i4);
            switch (cCharAt) {
                case 241:
                case 242:
                case 243:
                case 244:
                    break;
                default:
                    if (cCharAt > 127) {
                        throw new IllegalArgumentException("Bad character in input: ".concat(String.valueOf(cCharAt)));
                    }
                    break;
                    break;
            }
        }
        ArrayList<int[]> arrayList = new ArrayList();
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 1;
        while (true) {
            int i9 = 103;
            if (i5 >= length) {
                int[][] iArr = c.f6362a;
                arrayList.add(iArr[i6 % 103]);
                arrayList.add(iArr[106]);
                int i10 = 0;
                for (int[] iArr2 : arrayList) {
                    for (int i11 : iArr2) {
                        i10 += i11;
                    }
                }
                boolean[] zArr = new boolean[i10];
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    iB += s.b(zArr, iB, (int[]) it.next(), true);
                }
                return zArr;
            }
            int iH = h(str, i5, i7);
            int iCharAt = 100;
            if (iH == i7) {
                switch (str.charAt(i5)) {
                    case 241:
                        iCharAt = 102;
                        break;
                    case 242:
                        iCharAt = 97;
                        break;
                    case 243:
                        iCharAt = 96;
                        break;
                    case 244:
                        if (i7 == 101) {
                            iCharAt = 101;
                        }
                        break;
                    default:
                        if (i7 == 100) {
                            iCharAt = str.charAt(i5) - ' ';
                        } else if (i7 != 101) {
                            iCharAt = Integer.parseInt(str.substring(i5, i5 + 2));
                            i5++;
                        } else {
                            iCharAt = str.charAt(i5) - ' ';
                            if (iCharAt < 0) {
                                iCharAt += 96;
                            }
                        }
                        break;
                }
                i5++;
            } else {
                if (i7 != 0) {
                    i9 = iH;
                } else if (iH == 100) {
                    i9 = 104;
                } else if (iH != 101) {
                    i9 = 105;
                }
                iCharAt = i9;
                i7 = iH;
            }
            arrayList.add(c.f6362a[iCharAt]);
            i6 += iCharAt * i8;
            if (i5 != 0) {
                i8++;
            }
        }
    }

    @Override // w1.s
    protected Collection<g1.a> f() {
        return Collections.singleton(g1.a.CODE_128);
    }
}
