package j3;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
public class n extends m {

    static final class a extends e3.g implements d3.b<String, String> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f4278c = new a();

        a() {
            super(1);
        }

        @Override // d3.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final String b(String str) {
            e3.f.e(str, "line");
            return str;
        }
    }

    static final class b extends e3.g implements d3.b<String, String> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f4279c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.f4279c = str;
        }

        @Override // d3.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final String b(String str) {
            e3.f.e(str, "line");
            return this.f4279c + str;
        }
    }

    private static final d3.b<String, String> b(String str) {
        return str.length() == 0 ? a.f4278c : new b(str);
    }

    public static final String c(String str, String str2, String str3) {
        int i4;
        String strB;
        e3.f.e(str, "<this>");
        e3.f.e(str2, "newIndent");
        e3.f.e(str3, "marginPrefix");
        if (!(!u.m(str3))) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
        }
        List<String> listV = v.V(str);
        int length = str.length() + (str2.length() * listV.size());
        d3.b<String, String> bVarB = b(str2);
        int iK = v2.o.k(listV);
        ArrayList arrayList = new ArrayList();
        int i5 = 0;
        for (Object obj : listV) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                v2.o.q();
            }
            String str4 = (String) obj;
            String strSubstring = null;
            if ((i5 == 0 || i5 == iK) && u.m(str4)) {
                str4 = null;
            } else {
                int length2 = str4.length();
                int i7 = 0;
                while (true) {
                    if (i7 >= length2) {
                        i4 = -1;
                        break;
                    }
                    if (!j3.b.c(str4.charAt(i7))) {
                        i4 = i7;
                        break;
                    }
                    i7++;
                }
                if (i4 != -1) {
                    int i8 = i4;
                    if (u.w(str4, str3, i4, false, 4, null)) {
                        int length3 = i8 + str3.length();
                        e3.f.c(str4, "null cannot be cast to non-null type java.lang.String");
                        strSubstring = str4.substring(length3);
                        e3.f.d(strSubstring, "substring(...)");
                    }
                }
                if (strSubstring != null && (strB = bVarB.b(strSubstring)) != null) {
                    str4 = strB;
                }
            }
            if (str4 != null) {
                arrayList.add(str4);
            }
            i5 = i6;
        }
        String string;
        try {
            string = ((StringBuilder) v2.w.B(arrayList, new StringBuilder(length), (124 & 2) != 0 ? ", " : "\n", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null)).toString();
        } catch (IOException e4) {
            throw e3.Throwables.sneaky(e4);
        }
        e3.f.d(string, "toString(...)");
        return string;
    }

    public static final String d(String str, String str2) {
        e3.f.e(str, "<this>");
        e3.f.e(str2, "marginPrefix");
        return c(str, "", str2);
    }

    public static /* synthetic */ String e(String str, String str2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str2 = "|";
        }
        return d(str, str2);
    }
}
