package v3;

import b4.g;
import e3.f;
import g3.l;
import j3.u;
import j3.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f6303a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f6304b = "xn--";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final g f6305c = g.f2337e.c("xn--");

    private d() {
    }

    private final int a(int i4, int i5, boolean z4) {
        int i6 = z4 ? i4 / 700 : i4 / 2;
        int i7 = i6 + (i6 / i5);
        int i8 = 0;
        while (i7 > 455) {
            i7 /= 35;
            i8 += 36;
        }
        return i8 + ((i7 * 36) / (i7 + 38));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [char] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    private final List<Integer> b(String str, int i4, int i5) {
        ArrayList arrayList = new ArrayList();
        while (i4 < i5) {
            int iCharAt = str.charAt(i4);
            if (j3.c.e(iCharAt)) {
                int i6 = i4 + 1;
                char cCharAt = i6 < i5 ? str.charAt(i6) : (char) 0;
                if (Character.isLowSurrogate(iCharAt) || !Character.isLowSurrogate(cCharAt)) {
                    iCharAt = 63;
                } else {
                    iCharAt = (((iCharAt & 1023) << 10) | (cCharAt & 1023)) + 65536;
                    i4 = i6;
                }
            }
            arrayList.add(Integer.valueOf(iCharAt));
            i4++;
        }
        return arrayList;
    }

    private final boolean d(String str, int i4, int i5, b4.d dVar) {
        int i6;
        int i7;
        int i8;
        boolean z4 = true;
        if (!u.n(str, i4, f6304b, 0, 4, true)) {
            dVar.h(str, i4, i5);
            return true;
        }
        int i9 = i4 + 4;
        ArrayList arrayList = new ArrayList();
        int iR = v.R(str, '-', i5, false, 4, null);
        char c5 = '[';
        char c6 = '{';
        char c7 = 'A';
        if (iR >= i9) {
            while (i9 < iR) {
                int i10 = i9 + 1;
                char cCharAt = str.charAt(i9);
                if (!(((('a' <= cCharAt && cCharAt < '{') || ('A' <= cCharAt && cCharAt < '[')) || ('0' <= cCharAt && cCharAt < ':')) || cCharAt == '-')) {
                    return false;
                }
                arrayList.add(Integer.valueOf(cCharAt));
                i9 = i10;
            }
            i9++;
        }
        int i11 = 128;
        int iA = 72;
        int i12 = 0;
        while (i9 < i5) {
            g3.d dVarG = l.g(l.h(36, Integer.MAX_VALUE), 36);
            int iA2 = dVarG.a();
            int iB = dVarG.b();
            int iC = dVarG.c();
            if ((iC > 0 && iA2 <= iB) || (iC < 0 && iB <= iA2)) {
                i6 = i12;
                int i13 = 1;
                while (i9 != i5) {
                    int i14 = i9 + 1;
                    char cCharAt2 = str.charAt(i9);
                    if ('a' <= cCharAt2 && cCharAt2 < c6) {
                        i7 = cCharAt2 - 'a';
                    } else {
                        if (c7 <= cCharAt2 && cCharAt2 < c5) {
                            i7 = cCharAt2 - 'A';
                        } else {
                            if (!('0' <= cCharAt2 && cCharAt2 < ':')) {
                                return false;
                            }
                            i7 = (cCharAt2 - '0') + 26;
                        }
                    }
                    int i15 = i13;
                    int i16 = i7 * i15;
                    int i17 = i6;
                    if (i17 > Integer.MAX_VALUE - i16) {
                        return false;
                    }
                    i6 = i17 + i16;
                    if (iA2 <= iA) {
                        i8 = 1;
                    } else {
                        i8 = iA2 < iA + 26 ? iA2 - iA : 26;
                    }
                    if (i7 >= i8) {
                        int i18 = 36 - i8;
                        if (i15 > Integer.MAX_VALUE / i18) {
                            return false;
                        }
                        i13 = i15 * i18;
                        if (iA2 != iB) {
                            iA2 += iC;
                            i9 = i14;
                            c5 = '[';
                            c6 = '{';
                            c7 = 'A';
                        }
                    }
                    i9 = i14;
                }
                return false;
            }
            i6 = i12;
            iA = a(i6 - i12, arrayList.size() + 1, i12 == 0);
            int size = i6 / (arrayList.size() + 1);
            if (i11 > Integer.MAX_VALUE - size) {
                return false;
            }
            i11 += size;
            int size2 = i6 % (arrayList.size() + 1);
            if (i11 > 1114111) {
                return false;
            }
            arrayList.add(size2, Integer.valueOf(i11));
            i12 = size2 + 1;
            z4 = true;
            c5 = '[';
            c6 = '{';
            c7 = 'A';
        }
        boolean z5 = z4;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            dVar.r(((Number) it.next()).intValue());
        }
        return z5;
    }

    private final boolean f(String str, int i4, int i5, b4.d dVar) {
        int i6;
        int i7;
        int i8;
        if (!h(str, i4, i5)) {
            dVar.h(str, i4, i5);
            return true;
        }
        dVar.A(f6305c);
        List<Integer> listB = b(str, i4, i5);
        Iterator<Integer> it = listB.iterator();
        boolean z4 = false;
        int i9 = 0;
        while (true) {
            i6 = 128;
            if (!it.hasNext()) {
                break;
            }
            int iIntValue = it.next().intValue();
            if (iIntValue < 128) {
                dVar.B(iIntValue);
                i9++;
            }
        }
        if (i9 > 0) {
            dVar.B(45);
        }
        int iA = 72;
        int i10 = 0;
        int i11 = i9;
        while (i11 < listB.size()) {
            Iterator<T> it2 = listB.iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next = it2.next();
            if (it2.hasNext()) {
                int iIntValue2 = ((Number) next).intValue();
                if (iIntValue2 < i6) {
                    iIntValue2 = Integer.MAX_VALUE;
                }
                do {
                    Object next2 = it2.next();
                    int iIntValue3 = ((Number) next2).intValue();
                    if (iIntValue3 < i6) {
                        iIntValue3 = Integer.MAX_VALUE;
                    }
                    if (iIntValue2 > iIntValue3) {
                        next = next2;
                        iIntValue2 = iIntValue3;
                    }
                } while (it2.hasNext());
            }
            int iIntValue4 = ((Number) next).intValue();
            int i12 = (iIntValue4 - i6) * (i11 + 1);
            if (i10 > Integer.MAX_VALUE - i12) {
                return z4;
            }
            int i13 = i10 + i12;
            Iterator<Integer> it3 = listB.iterator();
            while (it3.hasNext()) {
                int iIntValue5 = it3.next().intValue();
                if (iIntValue5 < iIntValue4) {
                    if (i13 == Integer.MAX_VALUE) {
                        return z4;
                    }
                    i13++;
                } else if (iIntValue5 == iIntValue4) {
                    g3.d dVarG = l.g(l.h(36, Integer.MAX_VALUE), 36);
                    int iA2 = dVarG.a();
                    int iB = dVarG.b();
                    int iC = dVarG.c();
                    if ((iC > 0 && iA2 <= iB) || (iC < 0 && iB <= iA2)) {
                        i7 = i13;
                        while (true) {
                            if (iA2 <= iA) {
                                i8 = 1;
                            } else {
                                i8 = iA2 >= iA + 26 ? 26 : iA2 - iA;
                            }
                            if (i7 < i8) {
                                break;
                            }
                            int i14 = i7 - i8;
                            int i15 = 36 - i8;
                            dVar.B(g(i8 + (i14 % i15)));
                            i7 = i14 / i15;
                            if (iA2 == iB) {
                                break;
                            }
                            iA2 += iC;
                        }
                    } else {
                        i7 = i13;
                    }
                    dVar.B(g(i7));
                    int i16 = i11 + 1;
                    boolean z5 = i11 == i9;
                    i11 = i16;
                    iA = a(i13, i16, z5);
                    z4 = false;
                    i13 = 0;
                }
            }
            i10 = i13 + 1;
            i6 = iIntValue4 + 1;
            z4 = false;
        }
        return true;
    }

    private final int g(int i4) {
        if (i4 < 26) {
            return i4 + 97;
        }
        if (i4 < 36) {
            return (i4 - 26) + 48;
        }
        throw new IllegalStateException(("unexpected digit: " + i4).toString());
    }

    private final boolean h(String str, int i4, int i5) {
        while (i4 < i5) {
            if (str.charAt(i4) >= 128) {
                return true;
            }
            i4++;
        }
        return false;
    }

    public final String c(String str) {
        int iM;
        f.e(str, "string");
        int length = str.length();
        b4.d dVar = new b4.d();
        for (int i4 = 0; i4 < length; i4 = iM + 1) {
            iM = v.M(str, '.', i4, false, 4, null);
            if (iM == -1) {
                iM = length;
            }
            if (!d(str, i4, iM, dVar)) {
                return null;
            }
            if (iM >= length) {
                break;
            }
            dVar.B(46);
        }
        return dVar.Z();
    }

    public final String e(String str) {
        int iM;
        f.e(str, "string");
        int length = str.length();
        b4.d dVar = new b4.d();
        for (int i4 = 0; i4 < length; i4 = iM + 1) {
            iM = v.M(str, '.', i4, false, 4, null);
            if (iM == -1) {
                iM = length;
            }
            if (!f(str, i4, iM, dVar)) {
                return null;
            }
            if (iM >= length) {
                break;
            }
            dVar.B(46);
        }
        return dVar.Z();
    }
}
