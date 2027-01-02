package m3;

import j3.u;
import j3.x;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import l3.v;

public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f5185a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char[] f5186b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    private a() {
    }

    public static /* synthetic */ String G(a aVar, String str, int i4, int i5, boolean z4, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i4 = 0;
        }
        if ((i6 & 2) != 0) {
            i5 = str.length();
        }
        if ((i6 & 4) != 0) {
            z4 = false;
        }
        return aVar.F(str, i4, i5, z4);
    }

    public static final int b(String str) {
        e3.f.e(str, "scheme");
        if (e3.f.a(str, "http")) {
            return 80;
        }
        return e3.f.a(str, "https") ? 443 : -1;
    }

    public final char[] A() {
        return f5186b;
    }

    public final boolean B(v.a aVar, String str) {
        e3.f.e(aVar, "<this>");
        e3.f.e(str, "input");
        return e3.f.a(str, ".") || u.l(str, "%2e", true);
    }

    public final boolean C(v.a aVar, String str) {
        e3.f.e(aVar, "<this>");
        e3.f.e(str, "input");
        return e3.f.a(str, "..") || u.l(str, "%2e.", true) || u.l(str, ".%2e", true) || u.l(str, "%2e%2e", true);
    }

    public final boolean D(String str, int i4, int i5) {
        e3.f.e(str, "<this>");
        int i6 = i4 + 2;
        return i6 < i5 && str.charAt(i4) == '%' && p.A(str.charAt(i4 + 1)) != -1 && p.A(str.charAt(i6)) != -1;
    }

    public final int E(String str, int i4, int i5) {
        e3.f.e(str, "input");
        try {
            int i6 = Integer.parseInt(b.f5187a.a(str, (99 & 1) != 0 ? 0 : i4, (99 & 2) != 0 ? str.length() : i5, "", (99 & 8) != 0 ? false : false, (99 & 16) != 0 ? false : false, (99 & 32) != 0 ? false : false, (99 & 64) != 0 ? false : false));
            boolean z4 = false;
            if (1 <= i6 && i6 < 65536) {
                z4 = true;
            }
            if (z4) {
                return i6;
            }
            return -1;
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public final String F(String str, int i4, int i5, boolean z4) {
        e3.f.e(str, "<this>");
        for (int i6 = i4; i6 < i5; i6++) {
            char cCharAt = str.charAt(i6);
            if (cCharAt == '%' || (cCharAt == '+' && z4)) {
                b4.d dVar = new b4.d();
                dVar.h(str, i4, i6);
                b.f5187a.c(dVar, str, i6, i5, z4);
                try {
                    return dVar.Z();
                } catch (java.io.IOException e4) {
                    throw e3.Throwables.sneaky(e4);
                }
            }
        }
        String strSubstring = str.substring(i4, i5);
        e3.f.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final void H(v.a aVar) {
        e3.f.e(aVar, "<this>");
        if ((aVar.e().remove(aVar.e().size() - 1).length() == 0) && (!aVar.e().isEmpty())) {
            aVar.e().set(aVar.e().size() - 1, "");
        } else {
            aVar.e().add("");
        }
    }

    public final int I(String str, int i4, int i5) {
        e3.f.e(str, "input");
        while (i4 < i5) {
            char cCharAt = str.charAt(i4);
            if (cCharAt == '[') {
                do {
                    i4++;
                    if (i4 >= i5) {
                        break;
                    }
                } while (str.charAt(i4) != ']');
            } else if (cCharAt == ':') {
                return i4;
            }
            i4++;
        }
        return i5;
    }

    public final void J(v.a aVar, String str, int i4, int i5, boolean z4, boolean z5) {
        e3.f.e(aVar, "<this>");
        e3.f.e(str, "input");
        String strA = b.f5187a.a(str, (99 & 1) != 0 ? 0 : i4, (99 & 2) != 0 ? str.length() : i5, " \"<>^`{}|/\\?#", (99 & 8) != 0 ? false : z5, (99 & 16) != 0 ? false : false, (99 & 32) != 0 ? false : false, (99 & 64) != 0 ? false : false);
        if (B(aVar, strA)) {
            return;
        }
        if (C(aVar, strA)) {
            H(aVar);
            return;
        }
        if (aVar.e().get(aVar.e().size() - 1).length() == 0) {
            aVar.e().set(aVar.e().size() - 1, strA);
        } else {
            aVar.e().add(strA);
        }
        if (z4) {
            aVar.e().add("");
        }
    }

    public final void K(v.a aVar, String str, int i4, int i5) {
        e3.f.e(aVar, "<this>");
        e3.f.e(str, "input");
        if (i4 == i5) {
            return;
        }
        char cCharAt = str.charAt(i4);
        if (cCharAt == '/' || cCharAt == '\\') {
            aVar.e().clear();
            aVar.e().add("");
            i4++;
        } else {
            aVar.e().set(aVar.e().size() - 1, "");
        }
        while (true) {
            int i6 = i4;
            while (i6 < i5) {
                i4 = p.i(str, "/\\", i6, i5);
                boolean z4 = i4 < i5;
                J(aVar, str, i6, i4, z4, true);
                if (z4) {
                    i6 = i4 + 1;
                } else {
                    break;
                }
            }
            return;
        }
    }

    public final int L(String str, int i4, int i5) {
        e3.f.e(str, "input");
        if (i5 - i4 < 2) {
            return -1;
        }
        char cCharAt = str.charAt(i4);
        if ((e3.f.f(cCharAt, 97) >= 0 && e3.f.f(cCharAt, 122) <= 0) || (e3.f.f(cCharAt, 65) >= 0 && e3.f.f(cCharAt, 90) <= 0)) {
            for (int i6 = i4 + 1; i6 < i5; i6++) {
                char cCharAt2 = str.charAt(i6);
                if (!(((((('a' <= cCharAt2 && cCharAt2 < '{') || ('A' <= cCharAt2 && cCharAt2 < '[')) || ('0' <= cCharAt2 && cCharAt2 < ':')) || cCharAt2 == '+') || cCharAt2 == '-') || cCharAt2 == '.')) {
                    if (cCharAt2 == ':') {
                        return i6;
                    }
                    return -1;
                }
            }
        }
        return -1;
    }

    public final int M(String str, int i4, int i5) {
        e3.f.e(str, "<this>");
        int i6 = 0;
        while (i4 < i5) {
            char cCharAt = str.charAt(i4);
            if (cCharAt != '\\' && cCharAt != '/') {
                break;
            }
            i6++;
            i4++;
        }
        return i6;
    }

    public final void N(List<String> list, StringBuilder sb) {
        e3.f.e(list, "<this>");
        e3.f.e(sb, "out");
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            sb.append('/');
            sb.append(list.get(i4));
        }
    }

    public final List<String> O(String str) {
        String strSubstring;
        e3.f.e(str, "<this>");
        ArrayList arrayList = new ArrayList();
        int i4 = 0;
        while (i4 <= str.length()) {
            int iM = j3.v.M(str, '&', i4, false, 4, null);
            if (iM == -1) {
                iM = str.length();
            }
            int i5 = iM;
            int iM2 = j3.v.M(str, '=', i4, false, 4, null);
            if (iM2 == -1 || iM2 > i5) {
                String strSubstring2 = str.substring(i4, i5);
                e3.f.d(strSubstring2, "substring(...)");
                arrayList.add(strSubstring2);
                strSubstring = null;
            } else {
                String strSubstring3 = str.substring(i4, iM2);
                e3.f.d(strSubstring3, "substring(...)");
                arrayList.add(strSubstring3);
                strSubstring = str.substring(iM2 + 1, i5);
                e3.f.d(strSubstring, "substring(...)");
            }
            arrayList.add(strSubstring);
            i4 = i5 + 1;
        }
        return arrayList;
    }

    public final void P(List<String> list, StringBuilder sb) {
        e3.f.e(list, "<this>");
        e3.f.e(sb, "out");
        g3.d dVarG = g3.l.g(g3.l.h(0, list.size()), 2);
        int iA = dVarG.a();
        int iB = dVarG.b();
        int iC = dVarG.c();
        if ((iC <= 0 || iA > iB) && (iC >= 0 || iB > iA)) {
            return;
        }
        while (true) {
            String str = list.get(iA);
            String str2 = list.get(iA + 1);
            if (iA > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
            if (iA == iB) {
                return;
            } else {
                iA += iC;
            }
        }
    }

    public final v a(v.a aVar) {
        ArrayList arrayList;
        e3.f.e(aVar, "<this>");
        String strJ = aVar.j();
        if (strJ == null) {
            throw new IllegalStateException("scheme == null");
        }
        String strG = G(this, aVar.g(), 0, 0, false, 7, null);
        String strG2 = G(this, aVar.d(), 0, 0, false, 7, null);
        String strH = aVar.h();
        if (strH == null) {
            throw new IllegalStateException("host == null");
        }
        int iS = s(aVar);
        List<String> listE = aVar.e();
        ArrayList arrayList2 = new ArrayList(v2.p.r(listE, 10));
        Iterator<?> it = listE.iterator();
        while (it.hasNext()) {
            arrayList2.add(G(f5185a, (String) it.next(), 0, 0, false, 7, null));
        }
        List<String> listF = aVar.f();
        if (listF != null) {
            ArrayList arrayList3 = new ArrayList(v2.p.r(listF, 10));
            for (String str : listF) {
                arrayList3.add(str != null ? G(f5185a, str, 0, 0, true, 3, null) : null);
            }
            arrayList = arrayList3;
        } else {
            arrayList = null;
        }
        String strC = aVar.c();
        return new v(strJ, strG, strG2, strH, iS, arrayList2, arrayList, strC != null ? G(this, strC, 0, 0, false, 7, null) : null, aVar.toString());
    }

    public final v.a c(v.a aVar, String str) {
        String strA;
        e3.f.e(aVar, "<this>");
        aVar.s((str == null || (strA = b.f5187a.a(str, (99 & 1) != 0 ? 0 : 0, (99 & 2) != 0 ? str.length() : 0, " \"'<>#", (99 & 8) != 0 ? false : true, (99 & 16) != 0 ? false : false, (99 & 32) != 0 ? false : true, (99 & 64) != 0 ? false : false)) == null) ? null : f5185a.O(strA));
        return aVar;
    }

    public final boolean d(v vVar, Object obj) {
        e3.f.e(vVar, "<this>");
        return (obj instanceof v) && e3.f.a(((v) obj).i(), vVar.i());
    }

    public final int e(v vVar) {
        e3.f.e(vVar, "<this>");
        return vVar.i().hashCode();
    }

    public final v.a f(v.a aVar, String str) {
        e3.f.e(aVar, "<this>");
        e3.f.e(str, "host");
        String strK = i.k(G(f5185a, str, 0, 0, false, 7, null));
        if (strK != null) {
            aVar.u(strK);
            return aVar;
        }
        throw new IllegalArgumentException("unexpected host: " + str);
    }

    public final v.a g(v vVar) {
        e3.f.e(vVar, "<this>");
        v.a aVar = new v.a();
        aVar.w(vVar.s());
        aVar.t(vVar.f());
        aVar.r(vVar.b());
        aVar.u(vVar.j());
        aVar.v(vVar.o() != b(vVar.s()) ? vVar.o() : -1);
        aVar.e().clear();
        aVar.e().addAll(vVar.d());
        aVar.b(vVar.e());
        aVar.q(vVar.a());
        return aVar;
    }

    public final v.a h(v vVar, String str) {
        e3.f.e(vVar, "<this>");
        e3.f.e(str, "link");
        try {
            return new v.a().l(vVar, str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final v.a i(v.a aVar, v vVar, String str) {
        String str2;
        int i4;
        int i5;
        String str3;
        String str4;
        boolean z4;
        boolean z5;
        boolean z6;
        char c5;
        e3.f.e(aVar, "<this>");
        e3.f.e(str, "input");
        int iS = p.s(str, 0, 0, 3, null);
        int iU = p.u(str, iS, 0, 2, null);
        int iL = L(str, iS, iU);
        byte b5 = -1;
        boolean z7 = true;
        if (iL != -1) {
            if (u.u(str, "https:", iS, true)) {
                aVar.w("https");
                iS += 6;
            } else {
                if (!u.u(str, "http:", iS, true)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Expected URL scheme 'http' or 'https' but was '");
                    String strSubstring = str.substring(0, iL);
                    e3.f.d(strSubstring, "substring(...)");
                    sb.append(strSubstring);
                    sb.append('\'');
                    throw new IllegalArgumentException(sb.toString());
                }
                aVar.w("http");
                iS += 5;
            }
        } else {
            if (vVar == null) {
                if (str.length() > 6) {
                    str2 = x.p0(str, 6) + "...";
                } else {
                    str2 = str;
                }
                throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no scheme was found for " + str2);
            }
            aVar.w(vVar.s());
        }
        int iM = M(str, iS, iU);
        byte b6 = 63;
        byte b7 = 35;
        if (iM >= 2 || vVar == null || !e3.f.a(vVar.s(), aVar.j())) {
            int i6 = iS + iM;
            boolean z8 = false;
            boolean z9 = false;
            while (true) {
                i4 = p.i(str, "@/\\?#", i6, iU);
                byte bCharAt = (byte) (i4 != iU ? str.charAt(i4) : b5);
                if (bCharAt == b5 || bCharAt == b7 || bCharAt == 47 || bCharAt == 92 || bCharAt == b6) {
                    break;
                }
                if (bCharAt == 64) {
                    if (z8) {
                        z5 = z7;
                        aVar.r(aVar.d() + "%40" + b.f5187a.a(str, (99 & 1) != 0 ? 0 : i6, (99 & 2) != 0 ? str.length() : i4, " \"':;<=>@[]^`{}|/\\?#", (99 & 8) != 0 ? false : true, (99 & 16) != 0 ? false : false, (99 & 32) != 0 ? false : false, (99 & 64) != 0 ? false : false));
                    } else {
                        int iH = p.h(str, ':', i6, i4);
                        b bVar = b.f5187a;
                        z5 = z7;
                        String strA = bVar.a(str, (99 & 1) != 0 ? 0 : i6, (99 & 2) != 0 ? str.length() : iH, " \"':;<=>@[]^`{}|/\\?#", (99 & 8) != 0 ? false : true, (99 & 16) != 0 ? false : false, (99 & 32) != 0 ? false : false, (99 & 64) != 0 ? false : false);
                        if (z9) {
                            strA = aVar.g() + "%40" + strA;
                        }
                        aVar.t(strA);
                        if (iH != i4) {
                            aVar.r(bVar.a(str, (99 & 1) != 0 ? 0 : iH + 1, (99 & 2) != 0 ? str.length() : i4, " \"':;<=>@[]^`{}|/\\?#", (99 & 8) != 0 ? false : true, (99 & 16) != 0 ? false : false, (99 & 32) != 0 ? false : false, (99 & 64) != 0 ? false : false));
                            z6 = z5;
                        } else {
                            z6 = z8;
                        }
                        z8 = z6;
                        z9 = z5;
                    }
                    i6 = i4 + 1;
                    z7 = z5;
                    b7 = 35;
                    b6 = 63;
                    b5 = -1;
                }
            }
            boolean z10 = z7;
            int I = I(str, i6, i4);
            int i7 = I + 1;
            if (i7 < i4) {
                i5 = i4;
                str3 = "substring(...)";
                z4 = false;
                str4 = str;
                aVar.u(i.k(G(this, str, i6, I, false, 4, null)));
                aVar.v(E(str4, i7, i5));
                if (!(aVar.i() != -1 ? z10 : false)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Invalid URL port: \"");
                    String strSubstring2 = str4.substring(i7, i5);
                    e3.f.d(strSubstring2, str3);
                    sb2.append(strSubstring2);
                    sb2.append('\"');
                    throw new IllegalArgumentException(sb2.toString().toString());
                }
            } else {
                i5 = i4;
                str3 = "substring(...)";
                str4 = str;
                z4 = false;
                aVar.u(i.k(G(this, str, i6, I, false, 4, null)));
                v.b bVar2 = v.f4796j;
                String strJ = aVar.j();
                e3.f.b(strJ);
                aVar.v(bVar2.a(strJ));
            }
            if (!(aVar.h() != null ? z10 : z4)) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("Invalid URL host: \"");
                String strSubstring3 = str4.substring(i6, I);
                e3.f.d(strSubstring3, str3);
                sb3.append(strSubstring3);
                sb3.append('\"');
                throw new IllegalArgumentException(sb3.toString().toString());
            }
            iS = i5;
        } else {
            aVar.t(vVar.f());
            aVar.r(vVar.b());
            aVar.u(vVar.j());
            aVar.v(vVar.o());
            aVar.e().clear();
            aVar.e().addAll(vVar.d());
            if (iS == iU || str.charAt(iS) == '#') {
                aVar.b(vVar.e());
            }
            iU = iU;
            str4 = str;
        }
        int i8 = iU;
        int i9 = p.i(str4, "?#", iS, i8);
        K(aVar, str4, iS, i9);
        if (i9 >= i8 || str4.charAt(i9) != '?') {
            c5 = '#';
        } else {
            c5 = '#';
            int iH2 = p.h(str4, '#', i9, i8);
            aVar.s(O(b.f5187a.a(str, (99 & 1) != 0 ? 0 : i9 + 1, (99 & 2) != 0 ? str.length() : iH2, " \"'<>#", (99 & 8) != 0 ? false : true, (99 & 16) != 0 ? false : false, (99 & 32) != 0 ? false : true, (99 & 64) != 0 ? false : false)));
            i9 = iH2;
        }
        if (i9 < i8 && str4.charAt(i9) == c5) {
            aVar.q(b.f5187a.a(str, (99 & 1) != 0 ? 0 : i9 + 1, (99 & 2) != 0 ? str.length() : i8, "", (99 & 8) != 0 ? false : true, (99 & 16) != 0 ? false : false, (99 & 32) != 0 ? false : false, (99 & 64) != 0 ? false : true));
        }
        return aVar;
    }

    public final v.a j(v.a aVar, String str) {
        e3.f.e(aVar, "<this>");
        e3.f.e(str, "password");
        aVar.r(b.f5187a.a(str, (99 & 1) != 0 ? 0 : 0, (99 & 2) != 0 ? str.length() : 0, " \"':;<=>@[]^`{}|/\\?#", (99 & 8) != 0 ? false : false, (99 & 16) != 0 ? false : false, (99 & 32) != 0 ? false : false, (99 & 64) != 0 ? false : false));
        return aVar;
    }

    public final v.a k(v.a aVar, int i4) {
        e3.f.e(aVar, "<this>");
        boolean z4 = false;
        if (1 <= i4 && i4 < 65536) {
            z4 = true;
        }
        if (z4) {
            aVar.v(i4);
            return aVar;
        }
        throw new IllegalArgumentException(("unexpected port: " + i4).toString());
    }

    public final String l(v vVar) {
        e3.f.e(vVar, "<this>");
        v.a aVarM = vVar.m("/...");
        e3.f.b(aVarM);
        return aVarM.x("").m("").a().toString();
    }

    public final v m(v vVar, String str) {
        e3.f.e(vVar, "<this>");
        e3.f.e(str, "link");
        v.a aVarM = vVar.m(str);
        if (aVarM != null) {
            return aVarM.a();
        }
        return null;
    }

    public final v.a n(v.a aVar, String str) {
        e3.f.e(aVar, "<this>");
        e3.f.e(str, "scheme");
        String str2 = "http";
        if (!u.l(str, "http", true)) {
            str2 = "https";
            if (!u.l(str, "https", true)) {
                throw new IllegalArgumentException("unexpected scheme: " + str);
            }
        }
        aVar.w(str2);
        return aVar;
    }

    public final v o(String str) {
        e3.f.e(str, "<this>");
        return new v.a().l(null, str).a();
    }

    public final String p(v vVar) {
        e3.f.e(vVar, "<this>");
        return vVar.i();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004a  */
    /* JADX WARN: Code duplicated, block: B:20:0x005e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c8  */
    public final String q(v.a aVar) {
        String str;
        e3.f.e(aVar, "<this>");
        StringBuilder sb = new StringBuilder();
        if (aVar.j() != null) {
            sb.append(aVar.j());
            str = "://";
        } else {
            str = "//";
        }
        sb.append(str);
        if (aVar.g().length() > 0) {
            sb.append(aVar.g());
            if (aVar.d().length() > 0) {
                sb.append(':');
                sb.append(aVar.d());
            }
            sb.append('@');
        } else {
            if (aVar.d().length() > 0) {
                sb.append(aVar.g());
                if (aVar.d().length() > 0) {
                    sb.append(':');
                    sb.append(aVar.d());
                }
                sb.append('@');
            }
        }
        if (aVar.h() != null) {
            String strH = aVar.h();
            e3.f.b(strH);
            if (j3.v.B(strH, ':', false, 2, null)) {
                sb.append('[');
                sb.append(aVar.h());
                sb.append(']');
            } else {
                sb.append(aVar.h());
            }
        }
        if (aVar.i() != -1 || aVar.j() != null) {
            int iS = f5185a.s(aVar);
            if (aVar.j() != null) {
                v.b bVar = v.f4796j;
                String strJ = aVar.j();
                e3.f.b(strJ);
                if (iS != bVar.a(strJ)) {
                    sb.append(':');
                    sb.append(iS);
                }
            } else {
                sb.append(':');
                sb.append(iS);
            }
        }
        a aVar2 = f5185a;
        aVar2.N(aVar.e(), sb);
        if (aVar.f() != null) {
            sb.append('?');
            List<String> listF = aVar.f();
            e3.f.b(listF);
            aVar2.P(listF, sb);
        }
        if (aVar.c() != null) {
            sb.append('#');
            sb.append(aVar.c());
        }
        String string = sb.toString();
        e3.f.d(string, "toString(...)");
        return string;
    }

    public final v.a r(v.a aVar, String str) {
        e3.f.e(aVar, "<this>");
        e3.f.e(str, "username");
        aVar.t(b.f5187a.a(str, (99 & 1) != 0 ? 0 : 0, (99 & 2) != 0 ? str.length() : 0, " \"':;<=>@[]^`{}|/\\?#", (99 & 8) != 0 ? false : false, (99 & 16) != 0 ? false : false, (99 & 32) != 0 ? false : false, (99 & 64) != 0 ? false : false));
        return aVar;
    }

    public final int s(v.a aVar) {
        e3.f.e(aVar, "<this>");
        if (aVar.i() != -1) {
            return aVar.i();
        }
        v.b bVar = v.f4796j;
        String strJ = aVar.j();
        e3.f.b(strJ);
        return bVar.a(strJ);
    }

    public final String t(v vVar) {
        e3.f.e(vVar, "<this>");
        if (vVar.g() == null) {
            return null;
        }
        String strSubstring = vVar.i().substring(j3.v.M(vVar.i(), '#', 0, false, 6, null) + 1);
        e3.f.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final String u(v vVar) {
        e3.f.e(vVar, "<this>");
        if (vVar.n().length() == 0) {
            return "";
        }
        String strSubstring = vVar.i().substring(j3.v.M(vVar.i(), ':', vVar.s().length() + 3, false, 4, null) + 1, j3.v.M(vVar.i(), '@', 0, false, 6, null));
        e3.f.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final String v(v vVar) {
        e3.f.e(vVar, "<this>");
        int iM = j3.v.M(vVar.i(), '/', vVar.s().length() + 3, false, 4, null);
        String strSubstring = vVar.i().substring(iM, p.i(vVar.i(), "?#", iM, vVar.i().length()));
        e3.f.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final List<String> w(v vVar) {
        e3.f.e(vVar, "<this>");
        int iM = j3.v.M(vVar.i(), '/', vVar.s().length() + 3, false, 4, null);
        int i4 = p.i(vVar.i(), "?#", iM, vVar.i().length());
        ArrayList arrayList = new ArrayList();
        while (iM < i4) {
            int i5 = iM + 1;
            int iH = p.h(vVar.i(), '/', i5, i4);
            String strSubstring = vVar.i().substring(i5, iH);
            e3.f.d(strSubstring, "substring(...)");
            arrayList.add(strSubstring);
            iM = iH;
        }
        return arrayList;
    }

    public final String x(v vVar) {
        e3.f.e(vVar, "<this>");
        if (vVar.h() == null) {
            return null;
        }
        int iM = j3.v.M(vVar.i(), '?', 0, false, 6, null) + 1;
        String strSubstring = vVar.i().substring(iM, p.h(vVar.i(), '#', iM, vVar.i().length()));
        e3.f.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final String y(v vVar) {
        e3.f.e(vVar, "<this>");
        if (vVar.v().length() == 0) {
            return "";
        }
        int length = vVar.s().length() + 3;
        String strSubstring = vVar.i().substring(length, p.i(vVar.i(), ":@", length, vVar.i().length()));
        e3.f.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final String z(v vVar) {
        e3.f.e(vVar, "<this>");
        if (vVar.h() == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        P(vVar.h(), sb);
        return sb.toString();
    }
}
