package a4;

import b4.i0;
import e3.f;
import j3.u;
import j3.v;
import java.io.EOFException;
import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import m3.i;
import v2.o;
import v2.w;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class d implements HostnameVerifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f310a = new d();

    private d() {
    }

    private final String b(String str) {
        if (!d(str)) {
            return str;
        }
        Locale locale = Locale.US;
        f.d(locale, "US");
        String lowerCase = str.toLowerCase(locale);
        f.d(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    private final List<String> c(X509Certificate x509Certificate, int i4) {
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return o.i();
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && f.a(list.get(0), Integer.valueOf(i4)) && (obj = list.get(1)) != null) {
                    arrayList.add((String) obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return o.i();
        }
    }

    private final boolean d(String str) {
        return str.length() == ((int) i0.b(str, 0, 0, 3, null));
    }

    private final boolean f(String str, String str2) {
        String str3;
        String str4 = str;
        if ((str4 == null || str.length() == 0) || u.x(str4, ".", false, 2, null) || u.k(str4, "..", false, 2, null)) {
            return false;
        }
        if ((str2 == null || str2.length() == 0) || u.x(str2, ".", false, 2, null) || u.k(str2, "..", false, 2, null)) {
            return false;
        }
        if (!u.k(str4, ".", false, 2, null)) {
            str4 = str4 + '.';
        }
        String str5 = str4;
        if (u.k(str2, ".", false, 2, null)) {
            str3 = str2;
        } else {
            str3 = str2 + '.';
        }
        String strB = b(str3);
        if (!v.C(strB, "*", false, 2, null)) {
            return f.a(str5, strB);
        }
        if (!u.x(strB, "*.", false, 2, null) || v.M(strB, '*', 1, false, 4, null) != -1 || str5.length() < strB.length() || f.a("*.", strB)) {
            return false;
        }
        String strSubstring = strB.substring(1);
        f.d(strSubstring, "substring(...)");
        if (!u.k(str5, strSubstring, false, 2, null)) {
            return false;
        }
        int length = str5.length() - strSubstring.length();
        return length <= 0 || v.R(str5, '.', length + (-1), false, 4, null) == -1;
    }

    private final boolean g(String str, X509Certificate x509Certificate) {
        String strB = b(str);
        List<String> listC = c(x509Certificate, 2);
        if ((listC instanceof Collection) && listC.isEmpty()) {
            return false;
        }
        Iterator<T> it = listC.iterator();
        while (it.hasNext()) {
            if (f310a.f(strB, (String) it.next())) {
                return true;
            }
        }
        return false;
    }

    private final boolean h(String str, X509Certificate x509Certificate) throws EOFException {
        String strK = i.k(str);
        List<String> listC = c(x509Certificate, 7);
        if ((listC instanceof Collection) && listC.isEmpty()) {
            return false;
        }
        Iterator<T> it = listC.iterator();
        while (it.hasNext()) {
            if (f.a(strK, i.k((String) it.next()))) {
                return true;
            }
        }
        return false;
    }

    public final List<String> a(X509Certificate x509Certificate) {
        f.e(x509Certificate, "certificate");
        return w.G(c(x509Certificate, 7), c(x509Certificate, 2));
    }

    public final boolean e(String str, X509Certificate x509Certificate) {
        f.e(str, "host");
        f.e(x509Certificate, "certificate");
        return i.a(str) ? h(str, x509Certificate) : g(str, x509Certificate);
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        f.e(str, "host");
        f.e(sSLSession, "session");
        if (!d(str)) {
            return false;
        }
        try {
            Certificate certificate = sSLSession.getPeerCertificates()[0];
            f.c(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            return e(str, (X509Certificate) certificate);
        } catch (SSLException unused) {
            return false;
        }
    }
}
