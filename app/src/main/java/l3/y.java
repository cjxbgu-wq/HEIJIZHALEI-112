package l3;

import java.net.Proxy;
import java.net.ProxySelector;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

public class y {
    public static final b F = new b(null);
    private static final List<z> G = m3.s.j(z.HTTP_2, z.HTTP_1_1);
    private static final List<m> H = m3.s.j(m.f4744i, m.f4746k);
    private final int A;
    private final int B;
    private final long C;
    private final q3.m D;
    private final p3.d E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f4819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f4820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<w> f4821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<w> f4822d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s.c f4823e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f4824f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f4825g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final l3.b f4826h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f4827i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f4828j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final o f4829k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final r f4830l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Proxy f4831m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ProxySelector f4832n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final l3.b f4833o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final SocketFactory f4834p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final SSLSocketFactory f4835q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final X509TrustManager f4836r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final List<m> f4837s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final List<z> f4838t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final HostnameVerifier f4839u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final g f4840v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final a4.c f4841w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f4842x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int f4843y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final int f4844z;

    public static final class a {
        private int A;
        private int B;
        private long C;
        private q3.m D;
        private p3.d E;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private q f4845a = new q();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private l f4846b = new l();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<w> f4847c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<w> f4848d = new ArrayList();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private s.c f4849e = m3.s.c(s.f4785b);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f4850f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f4851g = true;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private l3.b f4852h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f4853i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f4854j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private o f4855k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private r f4856l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private Proxy f4857m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private ProxySelector f4858n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private l3.b f4859o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private SocketFactory f4860p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private SSLSocketFactory f4861q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private X509TrustManager f4862r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private List<m> f4863s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private List<? extends z> f4864t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private HostnameVerifier f4865u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private g f4866v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private a4.c f4867w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f4868x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private int f4869y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private int f4870z;

        public a() {
            l3.b bVar = l3.b.f4579b;
            this.f4852h = bVar;
            this.f4853i = true;
            this.f4854j = true;
            this.f4855k = o.f4771b;
            this.f4856l = r.f4782b;
            this.f4859o = bVar;
            SocketFactory socketFactory = SocketFactory.getDefault();
            e3.f.d(socketFactory, "getDefault(...)");
            this.f4860p = socketFactory;
            b bVar2 = y.F;
            this.f4863s = bVar2.a();
            this.f4864t = bVar2.b();
            this.f4865u = a4.d.f310a;
            this.f4866v = g.f4654d;
            this.f4869y = 10000;
            this.f4870z = 10000;
            this.A = 10000;
            this.C = 1024L;
        }

        public final boolean A() {
            return this.f4850f;
        }

        public final q3.m B() {
            return this.D;
        }

        public final SocketFactory C() {
            return this.f4860p;
        }

        public final SSLSocketFactory D() {
            return this.f4861q;
        }

        public final p3.d E() {
            return this.E;
        }

        public final int F() {
            return this.A;
        }

        public final X509TrustManager G() {
            return this.f4862r;
        }

        public final a H(Proxy proxy) {
            if (!e3.f.a(proxy, this.f4857m)) {
                this.D = null;
            }
            this.f4857m = proxy;
            return this;
        }

        public final a I(l3.b bVar) {
            e3.f.e(bVar, "proxyAuthenticator");
            if (!e3.f.a(bVar, this.f4859o)) {
                this.D = null;
            }
            this.f4859o = bVar;
            return this;
        }

        public final y a() {
            return new y(this);
        }

        public final l3.b b() {
            return this.f4852h;
        }

        public final c c() {
            return null;
        }

        public final int d() {
            return this.f4868x;
        }

        public final a4.c e() {
            return this.f4867w;
        }

        public final g f() {
            return this.f4866v;
        }

        public final int g() {
            return this.f4869y;
        }

        public final l h() {
            return this.f4846b;
        }

        public final List<m> i() {
            return this.f4863s;
        }

        public final o j() {
            return this.f4855k;
        }

        public final q k() {
            return this.f4845a;
        }

        public final r l() {
            return this.f4856l;
        }

        public final s.c m() {
            return this.f4849e;
        }

        public final boolean n() {
            return this.f4851g;
        }

        public final boolean o() {
            return this.f4853i;
        }

        public final boolean p() {
            return this.f4854j;
        }

        public final HostnameVerifier q() {
            return this.f4865u;
        }

        public final List<w> r() {
            return this.f4847c;
        }

        public final long s() {
            return this.C;
        }

        public final List<w> t() {
            return this.f4848d;
        }

        public final int u() {
            return this.B;
        }

        public final List<z> v() {
            return (List<z>) (List<?>) this.f4864t;
        }

        public final Proxy w() {
            return this.f4857m;
        }

        public final l3.b x() {
            return this.f4859o;
        }

        public final ProxySelector y() {
            return this.f4858n;
        }

        public final int z() {
            return this.f4870z;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(e3.d dVar) {
            this();
        }

        public final List<m> a() {
            return y.H;
        }

        public final List<z> b() {
            return y.G;
        }
    }

    public y() {
        this(new a());
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0068  */
    public y(a aVar) {
        ProxySelector proxySelectorY;
        a4.c cVarA;
        g gVarE;
        e3.f.e(aVar, "builder");
        this.f4819a = aVar.k();
        this.f4820b = aVar.h();
        this.f4821c = m3.s.t(aVar.r());
        this.f4822d = m3.s.t(aVar.t());
        this.f4823e = aVar.m();
        this.f4824f = aVar.A();
        this.f4825g = aVar.n();
        this.f4826h = aVar.b();
        this.f4827i = aVar.o();
        this.f4828j = aVar.p();
        this.f4829k = aVar.j();
        aVar.c();
        this.f4830l = aVar.l();
        this.f4831m = aVar.w();
        if (aVar.w() == null) {
            proxySelectorY = aVar.y();
            proxySelectorY = proxySelectorY == null ? ProxySelector.getDefault() : proxySelectorY;
            proxySelectorY = proxySelectorY == null ? y3.a.f6608a : proxySelectorY;
        } else {
            proxySelectorY = y3.a.f6608a;
        }
        this.f4832n = proxySelectorY;
        this.f4833o = aVar.x();
        this.f4834p = aVar.C();
        List<m> listI = aVar.i();
        this.f4837s = listI;
        this.f4838t = aVar.v();
        this.f4839u = aVar.q();
        this.f4842x = aVar.d();
        this.f4843y = aVar.g();
        this.f4844z = aVar.z();
        this.A = aVar.F();
        this.B = aVar.u();
        this.C = aVar.s();
        q3.m mVarB = aVar.B();
        this.D = mVarB == null ? new q3.m() : mVarB;
        p3.d dVarE = aVar.E();
        this.E = dVarE == null ? p3.d.f5490m : dVarE;
        boolean z4 = true;
        if (!(listI instanceof Collection) || !listI.isEmpty()) {
            Iterator<?> it = listI.iterator();
            while (it.hasNext()) {
                if (((m) it.next()).f()) {
                    z4 = false;
                    break;
                }
            }
        }
        if (z4) {
            this.f4835q = null;
            this.f4841w = null;
            this.f4836r = null;
            gVarE = g.f4654d;
        } else {
            if (aVar.D() != null) {
                this.f4835q = aVar.D();
                cVarA = aVar.e();
                e3.f.b(cVarA);
                this.f4841w = cVarA;
                X509TrustManager x509TrustManagerG = aVar.G();
                e3.f.b(x509TrustManagerG);
                this.f4836r = x509TrustManagerG;
            } else {
                w3.h.a aVar2 = w3.h.f6456a;
                w3.h hVarG = aVar2.g();
                X509TrustManager x509TrustManagerO;
                try {
                    x509TrustManagerO = hVarG.o();
                } catch (NoSuchAlgorithmException | KeyStoreException e) {
                    throw e3.Throwables.sneaky(e);
                }
                this.f4836r = x509TrustManagerO;
                e3.f.b(x509TrustManagerO);
                this.f4835q = hVarG.n(x509TrustManagerO);
                a4.c.a aVar3 = a4.c.f309a;
                e3.f.b(x509TrustManagerO);
                cVarA = aVar3.a(x509TrustManagerO);
                this.f4841w = cVarA;
            }
            g gVarF = aVar.f();
            e3.f.b(cVarA);
            gVarE = gVarF.e(cVarA);
        }
        this.f4840v = gVarE;
        F();
    }

    private final void F() {
        boolean z4;
        List<w> list = this.f4821c;
        e3.f.c(list, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (!(!list.contains(null))) {
            throw new IllegalStateException(("Null interceptor: " + this.f4821c).toString());
        }
        List<w> list2 = this.f4822d;
        e3.f.c(list2, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (!(!list2.contains(null))) {
            throw new IllegalStateException(("Null network interceptor: " + this.f4822d).toString());
        }
        List<m> list3 = this.f4837s;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator<?> it = list3.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z4 = true;
                    break;
                } else if (((m) it.next()).f()) {
                    z4 = false;
                    break;
                }
            }
        } else {
            z4 = true;
        }
        if (!z4) {
            if (this.f4835q == null) {
                throw new IllegalStateException("sslSocketFactory == null".toString());
            }
            if (this.f4841w == null) {
                throw new IllegalStateException("certificateChainCleaner == null".toString());
            }
            if (this.f4836r == null) {
                throw new IllegalStateException("x509TrustManager == null".toString());
            }
            return;
        }
        if (!(this.f4835q == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!(this.f4841w == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!(this.f4836r == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!e3.f.a(this.f4840v, g.f4654d)) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    public final ProxySelector A() {
        return this.f4832n;
    }

    public final int B() {
        return this.f4844z;
    }

    public final boolean C() {
        return this.f4824f;
    }

    public final SocketFactory D() {
        return this.f4834p;
    }

    public final SSLSocketFactory E() {
        SSLSocketFactory sSLSocketFactory = this.f4835q;
        if (sSLSocketFactory != null) {
            return sSLSocketFactory;
        }
        throw new IllegalStateException("CLEARTEXT-only client");
    }

    public final int G() {
        return this.A;
    }

    public final l3.b c() {
        return this.f4826h;
    }

    public final c d() {
        return null;
    }

    public final int e() {
        return this.f4842x;
    }

    public final g f() {
        return this.f4840v;
    }

    public final int g() {
        return this.f4843y;
    }

    public final l h() {
        return this.f4820b;
    }

    public final List<m> i() {
        return this.f4837s;
    }

    public final o j() {
        return this.f4829k;
    }

    public final q k() {
        return this.f4819a;
    }

    public final r l() {
        return this.f4830l;
    }

    public final s.c m() {
        return this.f4823e;
    }

    public final boolean n() {
        return this.f4825g;
    }

    public final boolean o() {
        return this.f4827i;
    }

    public final boolean p() {
        return this.f4828j;
    }

    public final q3.m q() {
        return this.D;
    }

    public final p3.d r() {
        return this.E;
    }

    public final HostnameVerifier s() {
        return this.f4839u;
    }

    public final List<w> t() {
        return this.f4821c;
    }

    public final List<w> u() {
        return this.f4822d;
    }

    public e v(a0 a0Var) {
        e3.f.e(a0Var, "request");
        return new q3.h(this, a0Var, false);
    }

    public final int w() {
        return this.B;
    }

    public final List<z> x() {
        return this.f4838t;
    }

    public final Proxy y() {
        return this.f4831m;
    }

    public final l3.b z() {
        return this.f4833o;
    }
}
