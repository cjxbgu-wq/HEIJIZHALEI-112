package l3;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

public final class t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f4786e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f0 f4787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f4788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<Certificate> f4789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final u2.c f4790d;

    public static final class a {

        /* JADX INFO: renamed from: l3.t$a$a, reason: collision with other inner class name */
        static final class C0059a extends e3.g implements d3.a<List<? extends Certificate>> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ List<Certificate> f4791c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0059a(List<? extends Certificate> list) {
                super(0);
                this.f4791c = (List<Certificate>) list;
            }

            @Override // d3.a
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final List<Certificate> d() {
                return this.f4791c;
            }
        }

        private a() {
        }

        public /* synthetic */ a(e3.d dVar) {
            this();
        }

        private final List<Certificate> b(Certificate[] certificateArr) {
            return certificateArr != null ? m3.s.j(Arrays.copyOf(certificateArr, certificateArr.length)) : v2.o.i();
        }

        public final t a(SSLSession sSLSession) throws IOException {
            List<Certificate> listI;
            e3.f.e(sSLSession, "<this>");
            String cipherSuite = sSLSession.getCipherSuite();
            if (cipherSuite == null) {
                throw new IllegalStateException("cipherSuite == null".toString());
            }
            if (e3.f.a(cipherSuite, "TLS_NULL_WITH_NULL_NULL") ? true : e3.f.a(cipherSuite, "SSL_NULL_WITH_NULL_NULL")) {
                throw new IOException("cipherSuite == " + cipherSuite);
            }
            i iVarB = i.f4668b.b(cipherSuite);
            String protocol = sSLSession.getProtocol();
            if (protocol == null) {
                throw new IllegalStateException("tlsVersion == null".toString());
            }
            if (e3.f.a("NONE", protocol)) {
                throw new IOException("tlsVersion == NONE");
            }
            f0 f0VarA = f0.f4644c.a(protocol);
            try {
                listI = b(sSLSession.getPeerCertificates());
            } catch (SSLPeerUnverifiedException unused) {
                listI = v2.o.i();
            }
            return new t(f0VarA, iVarB, b(sSLSession.getLocalCertificates()), new C0059a(listI));
        }
    }

    static final class b extends e3.g implements d3.a<List<? extends Certificate>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d3.a<List<Certificate>> f4792c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(d3.a<? extends List<? extends Certificate>> aVar) {
            super(0);
            this.f4792c = (d3.a<List<Certificate>>) aVar;
        }

        @Override // d3.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final List<Certificate> d() {
            try {
                return this.f4792c.d();
            } catch (Exception e) {
                if (e instanceof SSLPeerUnverifiedException) {
                    return v2.o.i();
                }
                throw e3.Throwables.sneaky(e);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t(f0 f0Var, i iVar, List<? extends Certificate> list, d3.a<? extends List<? extends Certificate>> aVar) {
        e3.f.e(f0Var, "tlsVersion");
        e3.f.e(iVar, "cipherSuite");
        e3.f.e(list, "localCertificates");
        e3.f.e(aVar, "peerCertificatesFn");
        this.f4787a = f0Var;
        this.f4788b = iVar;
        this.f4789c = (List<Certificate>) list;
        this.f4790d = u2.e.a(new b(aVar));
    }

    private final String b(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return ((X509Certificate) certificate).getSubjectDN().toString();
        }
        String type = certificate.getType();
        e3.f.d(type, "getType(...)");
        return type;
    }

    public final i a() {
        return this.f4788b;
    }

    public final List<Certificate> c() {
        return this.f4789c;
    }

    public final List<Certificate> d() {
        return (List) this.f4790d.getValue();
    }

    public final f0 e() {
        return this.f4787a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof t) {
            t tVar = (t) obj;
            if (tVar.f4787a == this.f4787a && e3.f.a(tVar.f4788b, this.f4788b) && e3.f.a(tVar.d(), d()) && e3.f.a(tVar.f4789c, this.f4789c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((527 + this.f4787a.hashCode()) * 31) + this.f4788b.hashCode()) * 31) + d().hashCode()) * 31) + this.f4789c.hashCode();
    }

    public String toString() {
        List<Certificate> listD = d();
        ArrayList arrayList = new ArrayList(v2.p.r(listD, 10));
        Iterator<Certificate> it = listD.iterator();
        while (it.hasNext()) {
            arrayList.add(b((Certificate) it.next()));
        }
        String string = arrayList.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("Handshake{tlsVersion=");
        sb.append(this.f4787a);
        sb.append(" cipherSuite=");
        sb.append(this.f4788b);
        sb.append(" peerCertificates=");
        sb.append(string);
        sb.append(" localCertificates=");
        List<Certificate> list = this.f4789c;
        ArrayList arrayList2 = new ArrayList(v2.p.r(list, 10));
        Iterator<Certificate> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(b((Certificate) it2.next()));
        }
        sb.append(arrayList2);
        sb.append('}');
        return sb.toString();
    }
}
