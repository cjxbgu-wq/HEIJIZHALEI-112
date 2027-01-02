package m3;

import j3.u;
import java.util.ArrayList;
import java.util.Locale;
import l3.x;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final j3.j f5192a = new j3.j("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final j3.j f5193b = new j3.j(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    public static final boolean a(x xVar, Object obj) {
        e3.f.e(xVar, "<this>");
        return (obj instanceof x) && e3.f.a(((x) obj).c(), xVar.c());
    }

    public static final int b(x xVar) {
        e3.f.e(xVar, "<this>");
        return xVar.c().hashCode();
    }

    public static final String c(x xVar, String str) {
        e3.f.e(xVar, "<this>");
        e3.f.e(str, "name");
        int i4 = 0;
        int iC = z2.c.c(0, xVar.d().length - 1, 2);
        if (iC < 0) {
            return null;
        }
        while (!u.l(xVar.d()[i4], str, true)) {
            if (i4 == iC) {
                return null;
            }
            i4 += 2;
        }
        return xVar.d()[i4 + 1];
    }

    public static final x d(String str) {
        e3.f.e(str, "<this>");
        j3.h hVarZ = p.z(f5192a, str, 0);
        if (hVarZ == null) {
            throw new IllegalArgumentException("No subtype found for: \"" + str + '\"');
        }
        String str2 = hVarZ.a().get(1);
        Locale locale = Locale.ROOT;
        String lowerCase = str2.toLowerCase(locale);
        e3.f.d(lowerCase, "toLowerCase(...)");
        String lowerCase2 = hVarZ.a().get(2).toLowerCase(locale);
        e3.f.d(lowerCase2, "toLowerCase(...)");
        ArrayList arrayList = new ArrayList();
        g3.f fVarC = hVarZ.c();
        while (true) {
            int iB = fVarC.b() + 1;
            if (iB >= str.length()) {
                return new x(str, lowerCase, lowerCase2, (String[]) arrayList.toArray(new String[0]));
            }
            j3.h hVarZ2 = p.z(f5193b, str, iB);
            if (!(hVarZ2 != null)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Parameter is not formatted correctly: \"");
                String strSubstring = str.substring(iB);
                e3.f.d(strSubstring, "substring(...)");
                sb.append(strSubstring);
                sb.append("\" for: \"");
                sb.append(str);
                sb.append('\"');
                throw new IllegalArgumentException(sb.toString().toString());
            }
            j3.f fVar = hVarZ2.b().get(1);
            String strA = fVar != null ? fVar.a() : null;
            if (strA != null) {
                j3.f fVar2 = hVarZ2.b().get(2);
                String strA2 = fVar2 != null ? fVar2.a() : null;
                if (strA2 == null) {
                    j3.f fVar3 = hVarZ2.b().get(3);
                    e3.f.b(fVar3);
                    strA2 = fVar3.a();
                } else if (u.x(strA2, "'", false, 2, null) && u.k(strA2, "'", false, 2, null) && strA2.length() > 2) {
                    strA2 = strA2.substring(1, strA2.length() - 1);
                    e3.f.d(strA2, "substring(...)");
                }
                arrayList.add(strA);
                arrayList.add(strA2);
            }
            fVarC = hVarZ2.c();
        }
    }

    public static final x e(String str) {
        e3.f.e(str, "<this>");
        try {
            return d(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static final String f(x xVar) {
        e3.f.e(xVar, "<this>");
        return xVar.c();
    }
}
