package t3;

import b4.e0;
import b4.g0;
import b4.h0;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import l3.a0;
import l3.c0;
import l3.u;
import l3.y;
import l3.z;
import m3.s;

public final class h implements r3.d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f6135g = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final List<String> f6136h = s.j("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final List<String> f6137i = s.j("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r3.d.a f6138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r3.g f6139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f6140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile j f6141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final z f6142e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f6143f;

    public static final class a {

        /* JADX INFO: renamed from: t3.h$a$a, reason: collision with other inner class name */
        static final class C0080a extends e3.g implements d3.a<u> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final C0080a f6144c = new C0080a();

            C0080a() {
                super(0);
            }

            @Override // d3.a
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final u d() {
                throw new IllegalStateException("trailers not available".toString());
            }
        }

        private a() {
        }

        public /* synthetic */ a(e3.d dVar) {
            this();
        }

        public final List<d> a(a0 a0Var) {
            e3.f.e(a0Var, "request");
            u uVarE = a0Var.e();
            ArrayList arrayList = new ArrayList(uVarE.size() + 4);
            arrayList.add(new d(d.f6029g, a0Var.g()));
            arrayList.add(new d(d.f6030h, r3.i.f5877a.c(a0Var.i())));
            String strD = a0Var.d("Host");
            if (strD != null) {
                arrayList.add(new d(d.f6032j, strD));
            }
            arrayList.add(new d(d.f6031i, a0Var.i().s()));
            int size = uVarE.size();
            for (int i4 = 0; i4 < size; i4++) {
                String strC = uVarE.c(i4);
                Locale locale = Locale.US;
                e3.f.d(locale, "US");
                String lowerCase = strC.toLowerCase(locale);
                e3.f.d(lowerCase, "toLowerCase(...)");
                if (!h.f6136h.contains(lowerCase) || (e3.f.a(lowerCase, "te") && e3.f.a(uVarE.e(i4), "trailers"))) {
                    arrayList.add(new d(lowerCase, uVarE.e(i4)));
                }
            }
            return arrayList;
        }

        public final c0.a b(u uVar, z zVar) throws ProtocolException {
            e3.f.e(uVar, "headerBlock");
            e3.f.e(zVar, "protocol");
            u.a aVar = new u.a();
            int size = uVar.size();
            r3.k kVarA = null;
            for (int i4 = 0; i4 < size; i4++) {
                String strC = uVar.c(i4);
                String strE = uVar.e(i4);
                if (e3.f.a(strC, ":status")) {
                    kVarA = r3.k.f5880d.a("HTTP/1.1 " + strE);
                } else if (!h.f6137i.contains(strC)) {
                    aVar.c(strC, strE);
                }
            }
            if (kVarA != null) {
                return new c0.a().o(zVar).e(kVarA.f5882b).l(kVarA.f5883c).j(aVar.d()).C(C0080a.f6144c);
            }
            throw new ProtocolException("Expected ':status' header not present");
        }
    }

    public h(y yVar, r3.d.a aVar, r3.g gVar, g gVar2) {
        e3.f.e(yVar, "client");
        e3.f.e(aVar, "carrier");
        e3.f.e(gVar, "chain");
        e3.f.e(gVar2, "http2Connection");
        this.f6138a = aVar;
        this.f6139b = gVar;
        this.f6140c = gVar2;
        List<z> listX = yVar.x();
        z zVar = z.H2_PRIOR_KNOWLEDGE;
        this.f6142e = listX.contains(zVar) ? zVar : z.HTTP_2;
    }

    @Override // r3.d
    public void a(a0 a0Var) throws IOException {
        e3.f.e(a0Var, "request");
        if (this.f6141d != null) {
            return;
        }
        this.f6141d = this.f6140c.p0(f6135g.a(a0Var), a0Var.a() != null);
        if (this.f6143f) {
            j jVar = this.f6141d;
            e3.f.b(jVar);
            jVar.g(b.CANCEL);
            throw new IOException("Canceled");
        }
        j jVar2 = this.f6141d;
        e3.f.b(jVar2);
        h0 h0VarW = jVar2.w();
        long jI = this.f6139b.i();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        h0VarW.g(jI, timeUnit);
        j jVar3 = this.f6141d;
        e3.f.b(jVar3);
        jVar3.E().g(this.f6139b.k(), timeUnit);
    }

    @Override // r3.d
    public u b() {
        j jVar = this.f6141d;
        e3.f.b(jVar);
        try {
            return jVar.C();
        } catch (IOException e) {
            throw e3.Throwables.sneaky(e);
        }
    }

    @Override // r3.d
    public void c() throws IOException {
        j jVar = this.f6141d;
        e3.f.b(jVar);
        jVar.o().close();
    }

    @Override // r3.d
    public void cancel() {
        this.f6143f = true;
        j jVar = this.f6141d;
        if (jVar != null) {
            jVar.g(b.CANCEL);
        }
    }

    @Override // r3.d
    public e0 d(a0 a0Var, long j4) {
        e3.f.e(a0Var, "request");
        j jVar = this.f6141d;
        e3.f.b(jVar);
        return jVar.o();
    }

    @Override // r3.d
    public void e() throws IOException {
        this.f6140c.flush();
    }

    @Override // r3.d
    public g0 f(c0 c0Var) {
        e3.f.e(c0Var, "response");
        j jVar = this.f6141d;
        e3.f.b(jVar);
        return jVar.q();
    }

    @Override // r3.d
    public c0.a g(boolean z4) throws IOException {
        j jVar = this.f6141d;
        if (jVar == null) {
            throw new IOException("stream wasn't created");
        }
        c0.a aVarB = f6135g.b(jVar.B(z4), this.f6142e);
        if (z4 && aVarB.f() == 100) {
            return null;
        }
        return aVarB;
    }

    @Override // r3.d
    public r3.d.a h() {
        return this.f6138a;
    }

    @Override // r3.d
    public long i(c0 c0Var) {
        e3.f.e(c0Var, "response");
        if (r3.e.b(c0Var)) {
            return s.i(c0Var);
        }
        return 0L;
    }
}
