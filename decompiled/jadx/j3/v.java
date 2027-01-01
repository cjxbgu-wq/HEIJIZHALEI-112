package j3;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import v2.b0;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class v extends u {

    static final class a extends e3.g implements d3.c<CharSequence, Integer, u2.g<? extends Integer, ? extends Integer>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ char[] f4280c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f4281d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(char[] cArr, boolean z4) {
            super(2);
            this.f4280c = cArr;
            this.f4281d = z4;
        }

        @Override // d3.c
        public /* bridge */ /* synthetic */ u2.g<? extends Integer, ? extends Integer> a(CharSequence charSequence, Integer num) {
            return c(charSequence, num.intValue());
        }

        public final u2.g<Integer, Integer> c(CharSequence charSequence, int i4) {
            e3.f.e(charSequence, "$this$$receiver");
            int iO = v.O(charSequence, this.f4280c, i4, this.f4281d);
            if (iO < 0) {
                return null;
            }
            return u2.i.a(Integer.valueOf(iO), 1);
        }
    }

    static final class b extends e3.g implements d3.c<CharSequence, Integer, u2.g<? extends Integer, ? extends Integer>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List<String> f4282c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f4283d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(List<String> list, boolean z4) {
            super(2);
            this.f4282c = list;
            this.f4283d = z4;
        }

        @Override // d3.c
        public /* bridge */ /* synthetic */ u2.g<? extends Integer, ? extends Integer> a(CharSequence charSequence, Integer num) {
            return c(charSequence, num.intValue());
        }

        public final u2.g<Integer, Integer> c(CharSequence charSequence, int i4) {
            e3.f.e(charSequence, "$this$$receiver");
            u2.g gVarF = v.F(charSequence, this.f4282c, i4, this.f4283d, false);
            if (gVarF != null) {
                return u2.i.a(gVarF.c(), Integer.valueOf(((String) gVarF.d()).length()));
            }
            return null;
        }
    }

    static final class c extends e3.g implements d3.b<g3.f, String> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CharSequence f4284c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(CharSequence charSequence) {
            super(1);
            this.f4284c = charSequence;
        }

        @Override // d3.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final String b(g3.f fVar) {
            e3.f.e(fVar, "it");
            return v.n0(this.f4284c, fVar);
        }
    }

    public static final boolean A(CharSequence charSequence, CharSequence charSequence2, boolean z4) {
        e3.f.e(charSequence, "<this>");
        e3.f.e(charSequence2, "other");
        if (charSequence2 instanceof String) {
            if (N(charSequence, (String) charSequence2, 0, z4, 2, null) >= 0) {
                return true;
            }
        } else if (L(charSequence, charSequence2, 0, charSequence.length(), z4, false, 16, null) >= 0) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ boolean B(CharSequence charSequence, char c5, boolean z4, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            z4 = false;
        }
        return z(charSequence, c5, z4);
    }

    public static /* synthetic */ boolean C(CharSequence charSequence, CharSequence charSequence2, boolean z4, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            z4 = false;
        }
        return A(charSequence, charSequence2, z4);
    }

    public static final boolean D(CharSequence charSequence, CharSequence charSequence2, boolean z4) {
        e3.f.e(charSequence, "<this>");
        e3.f.e(charSequence2, "suffix");
        return (!z4 && (charSequence instanceof String) && (charSequence2 instanceof String)) ? u.k((String) charSequence, (String) charSequence2, false, 2, null) : c0(charSequence, charSequence.length() - charSequence2.length(), charSequence2, 0, charSequence2.length(), z4);
    }

    public static /* synthetic */ boolean E(CharSequence charSequence, CharSequence charSequence2, boolean z4, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            z4 = false;
        }
        return D(charSequence, charSequence2, z4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u2.g<Integer, String> F(CharSequence charSequence, Collection<String> collection, int i4, boolean z4, boolean z5) {
        int iA;
        Object next;
        String str;
        String str2;
        Object next2;
        String str3;
        if (!z4 && collection.size() == 1) {
            String str4 = (String) v2.w.I(collection);
            int iN = !z5 ? N(charSequence, str4, i4, false, 4, null) : S(charSequence, str4, i4, false, 4, null);
            if (iN < 0) {
                return null;
            }
            return u2.i.a(Integer.valueOf(iN), str4);
        }
        g3.d fVar = !z5 ? new g3.f(g3.l.b(i4, 0), charSequence.length()) : g3.l.f(g3.l.c(i4, H(charSequence)), 0);
        if (charSequence instanceof String) {
            iA = fVar.a();
            int iB = fVar.b();
            int iC = fVar.c();
            if ((iC > 0 && iA <= iB) || (iC < 0 && iB <= iA)) {
                while (true) {
                    Iterator<T> it = collection.iterator();
                    do {
                        if (!it.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        str3 = (String) next2;
                    } while (!u.n(str3, 0, (String) charSequence, iA, str3.length(), z4));
                    str = (String) next2;
                    if (str != null) {
                        break;
                    }
                    if (iA != iB) {
                        iA += iC;
                    }
                }
                return u2.i.a(Integer.valueOf(iA), str);
            }
            return null;
        }
        iA = fVar.a();
        int iB2 = fVar.b();
        int iC2 = fVar.c();
        if ((iC2 > 0 && iA <= iB2) || (iC2 < 0 && iB2 <= iA)) {
            while (true) {
                Iterator<T> it2 = collection.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    str2 = (String) next;
                } while (!c0(str2, 0, charSequence, iA, str2.length(), z4));
                str = (String) next;
                if (str != null) {
                    break;
                }
                if (iA != iB2) {
                    iA += iC2;
                }
            }
            return u2.i.a(Integer.valueOf(iA), str);
        }
        return null;
    }

    public static final g3.f G(CharSequence charSequence) {
        e3.f.e(charSequence, "<this>");
        return new g3.f(0, charSequence.length() - 1);
    }

    public static final int H(CharSequence charSequence) {
        e3.f.e(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int I(CharSequence charSequence, char c5, int i4, boolean z4) {
        e3.f.e(charSequence, "<this>");
        return (z4 || !(charSequence instanceof String)) ? O(charSequence, new char[]{c5}, i4, z4) : ((String) charSequence).indexOf(c5, i4);
    }

    public static final int J(CharSequence charSequence, String str, int i4, boolean z4) {
        e3.f.e(charSequence, "<this>");
        e3.f.e(str, "string");
        return (z4 || !(charSequence instanceof String)) ? L(charSequence, str, i4, charSequence.length(), z4, false, 16, null) : ((String) charSequence).indexOf(str, i4);
    }

    private static final int K(CharSequence charSequence, CharSequence charSequence2, int i4, int i5, boolean z4, boolean z5) {
        g3.d fVar = !z5 ? new g3.f(g3.l.b(i4, 0), g3.l.c(i5, charSequence.length())) : g3.l.f(g3.l.c(i4, H(charSequence)), g3.l.b(i5, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iA = fVar.a();
            int iB = fVar.b();
            int iC = fVar.c();
            if ((iC <= 0 || iA > iB) && (iC >= 0 || iB > iA)) {
                return -1;
            }
            while (!u.n((String) charSequence2, 0, (String) charSequence, iA, charSequence2.length(), z4)) {
                if (iA == iB) {
                    return -1;
                }
                iA += iC;
            }
            return iA;
        }
        int iA2 = fVar.a();
        int iB2 = fVar.b();
        int iC2 = fVar.c();
        if ((iC2 <= 0 || iA2 > iB2) && (iC2 >= 0 || iB2 > iA2)) {
            return -1;
        }
        while (!c0(charSequence2, 0, charSequence, iA2, charSequence2.length(), z4)) {
            if (iA2 == iB2) {
                return -1;
            }
            iA2 += iC2;
        }
        return iA2;
    }

    static /* synthetic */ int L(CharSequence charSequence, CharSequence charSequence2, int i4, int i5, boolean z4, boolean z5, int i6, Object obj) {
        if ((i6 & 16) != 0) {
            z5 = false;
        }
        return K(charSequence, charSequence2, i4, i5, z4, z5);
    }

    public static /* synthetic */ int M(CharSequence charSequence, char c5, int i4, boolean z4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i4 = 0;
        }
        if ((i5 & 4) != 0) {
            z4 = false;
        }
        return I(charSequence, c5, i4, z4);
    }

    public static /* synthetic */ int N(CharSequence charSequence, String str, int i4, boolean z4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i4 = 0;
        }
        if ((i5 & 4) != 0) {
            z4 = false;
        }
        return J(charSequence, str, i4, z4);
    }

    public static final int O(CharSequence charSequence, char[] cArr, int i4, boolean z4) {
        boolean z5;
        e3.f.e(charSequence, "<this>");
        e3.f.e(cArr, "chars");
        if (!z4 && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(v2.j.t(cArr), i4);
        }
        b0 b0VarD = new g3.f(g3.l.b(i4, 0), H(charSequence)).iterator();
        while (b0VarD.hasNext()) {
            int iA = b0VarD.a();
            char cCharAt = charSequence.charAt(iA);
            int length = cArr.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length) {
                    z5 = false;
                    break;
                }
                if (j3.c.d(cArr[i5], cCharAt, z4)) {
                    z5 = true;
                    break;
                }
                i5++;
            }
            if (z5) {
                return iA;
            }
        }
        return -1;
    }

    public static final int P(CharSequence charSequence, char c5, int i4, boolean z4) {
        e3.f.e(charSequence, "<this>");
        return (z4 || !(charSequence instanceof String)) ? T(charSequence, new char[]{c5}, i4, z4) : ((String) charSequence).lastIndexOf(c5, i4);
    }

    public static final int Q(CharSequence charSequence, String str, int i4, boolean z4) {
        e3.f.e(charSequence, "<this>");
        e3.f.e(str, "string");
        return (z4 || !(charSequence instanceof String)) ? K(charSequence, str, i4, 0, z4, true) : ((String) charSequence).lastIndexOf(str, i4);
    }

    public static /* synthetic */ int R(CharSequence charSequence, char c5, int i4, boolean z4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i4 = H(charSequence);
        }
        if ((i5 & 4) != 0) {
            z4 = false;
        }
        return P(charSequence, c5, i4, z4);
    }

    public static /* synthetic */ int S(CharSequence charSequence, String str, int i4, boolean z4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i4 = H(charSequence);
        }
        if ((i5 & 4) != 0) {
            z4 = false;
        }
        return Q(charSequence, str, i4, z4);
    }

    public static final int T(CharSequence charSequence, char[] cArr, int i4, boolean z4) {
        e3.f.e(charSequence, "<this>");
        e3.f.e(cArr, "chars");
        if (!z4 && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(v2.j.t(cArr), i4);
        }
        for (int iC = g3.l.c(i4, H(charSequence)); -1 < iC; iC--) {
            char cCharAt = charSequence.charAt(iC);
            boolean z5 = false;
            for (char c5 : cArr) {
                if (j3.c.d(c5, cCharAt, z4)) {
                    z5 = true;
                    break;
                }
            }
            if (z5) {
                return iC;
            }
        }
        return -1;
    }

    public static final i3.c<String> U(CharSequence charSequence) {
        e3.f.e(charSequence, "<this>");
        return k0(charSequence, new String[]{"\r\n", "\n", "\r"}, false, 0, 6, null);
    }

    public static final List<String> V(CharSequence charSequence) {
        e3.f.e(charSequence, "<this>");
        return i3.i.g(U(charSequence));
    }

    public static final CharSequence W(CharSequence charSequence, int i4, char c5) {
        e3.f.e(charSequence, "<this>");
        if (i4 < 0) {
            throw new IllegalArgumentException("Desired length " + i4 + " is less than zero.");
        }
        if (i4 <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb = new StringBuilder(i4);
        b0 b0VarD = new g3.f(1, i4 - charSequence.length()).iterator();
        while (b0VarD.hasNext()) {
            b0VarD.a();
            sb.append(c5);
        }
        sb.append(charSequence);
        return sb;
    }

    public static String X(String str, int i4, char c5) {
        e3.f.e(str, "<this>");
        return W(str, i4, c5).toString();
    }

    private static final i3.c<g3.f> Y(CharSequence charSequence, char[] cArr, int i4, boolean z4, int i5) {
        f0(i5);
        return new e(charSequence, i4, i5, new a(cArr, z4));
    }

    private static final i3.c<g3.f> Z(CharSequence charSequence, String[] strArr, int i4, boolean z4, int i5) {
        f0(i5);
        return new e(charSequence, i4, i5, new b(v2.i.c(strArr), z4));
    }

    static /* synthetic */ i3.c a0(CharSequence charSequence, char[] cArr, int i4, boolean z4, int i5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            i4 = 0;
        }
        if ((i6 & 4) != 0) {
            z4 = false;
        }
        if ((i6 & 8) != 0) {
            i5 = 0;
        }
        return Y(charSequence, cArr, i4, z4, i5);
    }

    static /* synthetic */ i3.c b0(CharSequence charSequence, String[] strArr, int i4, boolean z4, int i5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            i4 = 0;
        }
        if ((i6 & 4) != 0) {
            z4 = false;
        }
        if ((i6 & 8) != 0) {
            i5 = 0;
        }
        return Z(charSequence, strArr, i4, z4, i5);
    }

    public static final boolean c0(CharSequence charSequence, int i4, CharSequence charSequence2, int i5, int i6, boolean z4) {
        e3.f.e(charSequence, "<this>");
        e3.f.e(charSequence2, "other");
        if (i5 < 0 || i4 < 0 || i4 > charSequence.length() - i6 || i5 > charSequence2.length() - i6) {
            return false;
        }
        for (int i7 = 0; i7 < i6; i7++) {
            if (!j3.c.d(charSequence.charAt(i4 + i7), charSequence2.charAt(i5 + i7), z4)) {
                return false;
            }
        }
        return true;
    }

    public static String d0(String str, CharSequence charSequence) {
        e3.f.e(str, "<this>");
        e3.f.e(charSequence, "prefix");
        if (!m0(str, charSequence, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(charSequence.length());
        e3.f.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String e0(String str, CharSequence charSequence) {
        e3.f.e(str, "<this>");
        e3.f.e(charSequence, "suffix");
        if (!E(str, charSequence, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - charSequence.length());
        e3.f.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final void f0(int i4) {
        if (i4 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i4).toString());
    }

    public static final List<String> g0(CharSequence charSequence, char[] cArr, boolean z4, int i4) {
        e3.f.e(charSequence, "<this>");
        e3.f.e(cArr, "delimiters");
        if (cArr.length == 1) {
            return h0(charSequence, String.valueOf(cArr[0]), z4, i4);
        }
        Iterable iterableA = i3.i.a(a0(charSequence, cArr, 0, z4, i4, 2, null));
        ArrayList arrayList = new ArrayList(v2.p.r(iterableA, 10));
        Iterator it = iterableA.iterator();
        while (it.hasNext()) {
            arrayList.add(n0(charSequence, (g3.f) it.next()));
        }
        return arrayList;
    }

    private static final List<String> h0(CharSequence charSequence, String str, boolean z4, int i4) {
        f0(i4);
        int length = 0;
        int iJ = J(charSequence, str, 0, z4);
        if (iJ == -1 || i4 == 1) {
            return v2.n.d(charSequence.toString());
        }
        boolean z5 = i4 > 0;
        ArrayList arrayList = new ArrayList(z5 ? g3.l.c(i4, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(length, iJ).toString());
            length = str.length() + iJ;
            if (z5 && arrayList.size() == i4 - 1) {
                break;
            }
            iJ = J(charSequence, str, length, z4);
        } while (iJ != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static /* synthetic */ List i0(CharSequence charSequence, char[] cArr, boolean z4, int i4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            z4 = false;
        }
        if ((i5 & 4) != 0) {
            i4 = 0;
        }
        return g0(charSequence, cArr, z4, i4);
    }

    public static final i3.c<String> j0(CharSequence charSequence, String[] strArr, boolean z4, int i4) {
        e3.f.e(charSequence, "<this>");
        e3.f.e(strArr, "delimiters");
        return i3.i.f(b0(charSequence, strArr, 0, z4, i4, 2, null), new c(charSequence));
    }

    public static /* synthetic */ i3.c k0(CharSequence charSequence, String[] strArr, boolean z4, int i4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            z4 = false;
        }
        if ((i5 & 4) != 0) {
            i4 = 0;
        }
        return j0(charSequence, strArr, z4, i4);
    }

    public static final boolean l0(CharSequence charSequence, CharSequence charSequence2, boolean z4) {
        e3.f.e(charSequence, "<this>");
        e3.f.e(charSequence2, "prefix");
        return (!z4 && (charSequence instanceof String) && (charSequence2 instanceof String)) ? u.x((String) charSequence, (String) charSequence2, false, 2, null) : c0(charSequence, 0, charSequence2, 0, charSequence2.length(), z4);
    }

    public static /* synthetic */ boolean m0(CharSequence charSequence, CharSequence charSequence2, boolean z4, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            z4 = false;
        }
        return l0(charSequence, charSequence2, z4);
    }

    public static final String n0(CharSequence charSequence, g3.f fVar) {
        e3.f.e(charSequence, "<this>");
        e3.f.e(fVar, "range");
        return charSequence.subSequence(fVar.h().intValue(), fVar.g().intValue() + 1).toString();
    }

    public static CharSequence o0(CharSequence charSequence) {
        e3.f.e(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i4 = 0;
        boolean z4 = false;
        while (i4 <= length) {
            boolean zC = j3.b.c(charSequence.charAt(!z4 ? i4 : length));
            if (z4) {
                if (!zC) {
                    break;
                }
                length--;
            } else if (zC) {
                i4++;
            } else {
                z4 = true;
            }
        }
        return charSequence.subSequence(i4, length + 1);
    }

    public static final boolean z(CharSequence charSequence, char c5, boolean z4) {
        e3.f.e(charSequence, "<this>");
        return M(charSequence, c5, 0, z4, 2, null) >= 0;
    }
}
