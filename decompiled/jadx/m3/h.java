package m3;

import j3.v;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import l3.u;
import v2.t;
import v2.w;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class h {
    private static final String a(char c5) {
        String string = Integer.toString(c5, j3.b.a(16));
        e3.f.d(string, "toString(...)");
        if (string.length() >= 2) {
            return string;
        }
        return '0' + string;
    }

    public static final u.a b(u.a aVar, String str, String str2) {
        e3.f.e(aVar, "<this>");
        e3.f.e(str, "name");
        e3.f.e(str2, "value");
        q(str);
        r(str2, str);
        c(aVar, str, str2);
        return aVar;
    }

    public static final u.a c(u.a aVar, String str, String str2) {
        e3.f.e(aVar, "<this>");
        e3.f.e(str, "name");
        e3.f.e(str2, "value");
        aVar.e().add(str);
        aVar.e().add(v.o0(str2).toString());
        return aVar;
    }

    public static final u d(u.a aVar) {
        e3.f.e(aVar, "<this>");
        return new u((String[]) aVar.e().toArray(new String[0]));
    }

    public static final boolean e(u uVar, Object obj) {
        e3.f.e(uVar, "<this>");
        return (obj instanceof u) && Arrays.equals(uVar.b(), ((u) obj).b());
    }

    public static final int f(u uVar) {
        e3.f.e(uVar, "<this>");
        return Arrays.hashCode(uVar.b());
    }

    public static final String g(String[] strArr, String str) {
        e3.f.e(strArr, "namesAndValues");
        e3.f.e(str, "name");
        int length = strArr.length - 2;
        int iC = z2.c.c(length, 0, -2);
        if (iC > length) {
            return null;
        }
        while (!j3.u.l(str, strArr[length], true)) {
            if (length == iC) {
                return null;
            }
            length -= 2;
        }
        return strArr[length + 1];
    }

    public static final u h(String... strArr) {
        e3.f.e(strArr, "inputNamesAndValues");
        int i4 = 0;
        if (!(strArr.length % 2 == 0)) {
            throw new IllegalArgumentException("Expected alternating header names and values".toString());
        }
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        int length = strArr2.length;
        for (int i5 = 0; i5 < length; i5++) {
            if (!(strArr2[i5] != null)) {
                throw new IllegalArgumentException("Headers cannot be null".toString());
            }
            strArr2[i5] = v.o0(strArr[i5]).toString();
        }
        int iC = z2.c.c(0, strArr2.length - 1, 2);
        if (iC >= 0) {
            while (true) {
                String str = strArr2[i4];
                String str2 = strArr2[i4 + 1];
                q(str);
                r(str2, str);
                if (i4 == iC) {
                    break;
                }
                i4 += 2;
            }
        }
        return new u(strArr2);
    }

    public static final Iterator<u2.g<String, String>> i(u uVar) {
        e3.f.e(uVar, "<this>");
        int size = uVar.size();
        u2.g[] gVarArr = new u2.g[size];
        for (int i4 = 0; i4 < size; i4++) {
            gVarArr[i4] = u2.i.a(uVar.c(i4), uVar.e(i4));
        }
        return e3.b.a(gVarArr);
    }

    public static final String j(u uVar, int i4) {
        e3.f.e(uVar, "<this>");
        String str = (String) v2.j.r(uVar.b(), i4 * 2);
        if (str != null) {
            return str;
        }
        throw new IndexOutOfBoundsException("name[" + i4 + ']');
    }

    public static final u.a k(u uVar) {
        e3.f.e(uVar, "<this>");
        u.a aVar = new u.a();
        t.v(aVar.e(), uVar.b());
        return aVar;
    }

    public static final u.a l(u.a aVar, String str) {
        e3.f.e(aVar, "<this>");
        e3.f.e(str, "name");
        int i4 = 0;
        while (i4 < aVar.e().size()) {
            if (j3.u.l(str, aVar.e().get(i4), true)) {
                aVar.e().remove(i4);
                aVar.e().remove(i4);
                i4 -= 2;
            }
            i4 += 2;
        }
        return aVar;
    }

    public static final u.a m(u.a aVar, String str, String str2) {
        e3.f.e(aVar, "<this>");
        e3.f.e(str, "name");
        e3.f.e(str2, "value");
        q(str);
        r(str2, str);
        aVar.f(str);
        c(aVar, str, str2);
        return aVar;
    }

    public static final String n(u uVar) {
        e3.f.e(uVar, "<this>");
        StringBuilder sb = new StringBuilder();
        int size = uVar.size();
        for (int i4 = 0; i4 < size; i4++) {
            String strC = uVar.c(i4);
            String strE = uVar.e(i4);
            sb.append(strC);
            sb.append(": ");
            if (p.y(strC)) {
                strE = "██";
            }
            sb.append(strE);
            sb.append("\n");
        }
        String string = sb.toString();
        e3.f.d(string, "toString(...)");
        return string;
    }

    public static final String o(u uVar, int i4) {
        e3.f.e(uVar, "<this>");
        String str = (String) v2.j.r(uVar.b(), (i4 * 2) + 1);
        if (str != null) {
            return str;
        }
        throw new IndexOutOfBoundsException("value[" + i4 + ']');
    }

    public static final List<String> p(u uVar, String str) {
        e3.f.e(uVar, "<this>");
        e3.f.e(str, "name");
        int size = uVar.size();
        ArrayList arrayList = null;
        for (int i4 = 0; i4 < size; i4++) {
            if (j3.u.l(str, uVar.c(i4), true)) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(uVar.e(i4));
            }
        }
        List<String> listN = arrayList != null ? w.N(arrayList) : null;
        return listN == null ? v2.o.i() : listN;
    }

    public static final void q(String str) {
        e3.f.e(str, "name");
        if (!(str.length() > 0)) {
            throw new IllegalArgumentException("name is empty".toString());
        }
        int length = str.length();
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = str.charAt(i4);
            if (!('!' <= cCharAt && cCharAt < 127)) {
                throw new IllegalArgumentException(("Unexpected char 0x" + a(cCharAt) + " at " + i4 + " in header name: " + str).toString());
            }
        }
    }

    public static final void r(String str, String str2) {
        e3.f.e(str, "value");
        e3.f.e(str2, "name");
        int length = str.length();
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = str.charAt(i4);
            boolean z4 = true;
            if (cCharAt != '\t') {
                if (!(' ' <= cCharAt && cCharAt < 127)) {
                    z4 = false;
                }
            }
            if (!z4) {
                StringBuilder sb = new StringBuilder();
                sb.append("Unexpected char 0x");
                sb.append(a(cCharAt));
                sb.append(" at ");
                sb.append(i4);
                sb.append(" in ");
                sb.append(str2);
                sb.append(" value");
                sb.append(p.y(str2) ? "" : ": " + str);
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }
}
