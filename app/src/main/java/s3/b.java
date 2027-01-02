package s3;

import b4.e0;
import b4.g0;
import b4.h0;
import b4.m;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import l3.a0;
import l3.b0;
import l3.c0;
import l3.o;
import l3.u;
import l3.v;
import l3.y;
import m3.p;
import m3.s;
import r3.i;
import r3.k;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class b implements r3.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f5891h = new d(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y f5892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r3.d.a f5893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b4.f f5894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b4.e f5895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5896e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final s3.a f5897f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private u f5898g;

    private abstract class a implements g0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final m f5899b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f5900c;

        public a() {
            this.f5899b = new m(b.this.f5894c.b());
        }

        public final void I() {
            if (b.this.f5896e == 6) {
                return;
            }
            if (b.this.f5896e == 5) {
                b.this.s(this.f5899b);
                b.this.f5896e = 6;
            } else {
                throw new IllegalStateException("state: " + b.this.f5896e);
            }
        }

        protected final void J(boolean z4) {
            this.f5900c = z4;
        }

        @Override // b4.g0
        public h0 b() {
            return this.f5899b;
        }

        protected final boolean i() {
            return this.f5900c;
        }

        @Override // b4.g0
        public long u(b4.d dVar, long j4) throws IOException {
            e3.f.e(dVar, "sink");
            try {
                return b.this.f5894c.u(dVar, j4);
            } catch (IOException e4) {
                b.this.h().h();
                I();
                throw e4;
            }
        }
    }

    /* JADX INFO: renamed from: s3.b$b, reason: collision with other inner class name */
    private final class C0078b implements e0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final m f5902b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f5903c;

        public C0078b() {
            this.f5902b = new m(b.this.f5895d.b());
        }

        @Override // b4.e0
        public void F(b4.d dVar, long j4) {
            e3.f.e(dVar, "source");
            if (!(!this.f5903c)) {
                throw new IllegalStateException("closed".toString());
            }
            if (j4 == 0) {
                return;
            }
            b.this.f5895d.j(j4);
            b.this.f5895d.x("\r\n");
            b.this.f5895d.F(dVar, j4);
            b.this.f5895d.x("\r\n");
        }

        @Override // b4.e0
        public h0 b() {
            return this.f5902b;
        }

        @Override // b4.e0, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.f5903c) {
                return;
            }
            this.f5903c = true;
            b.this.f5895d.x("0\r\n\r\n");
            b.this.s(this.f5902b);
            b.this.f5896e = 3;
        }

        @Override // b4.e0, java.io.Flushable
        public synchronized void flush() {
            if (this.f5903c) {
                return;
            }
            b.this.f5895d.flush();
        }
    }

    private final class c extends a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final v f5905e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f5906f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f5907g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ b f5908h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar, v vVar) {
            super();
            e3.f.e(vVar, "url");
            this.f5908h = bVar;
            this.f5905e = vVar;
            this.f5906f = -1L;
            this.f5907g = true;
        }

        private final void K() throws ProtocolException {
            if (this.f5906f != -1) {
                this.f5908h.f5894c.v();
            }
            try {
                this.f5906f = this.f5908h.f5894c.D();
                String string = j3.v.o0(this.f5908h.f5894c.v()).toString();
                if (this.f5906f >= 0) {
                    if (!(string.length() > 0) || j3.u.x(string, ";", false, 2, null)) {
                        if (this.f5906f == 0) {
                            this.f5907g = false;
                            b bVar = this.f5908h;
                            bVar.f5898g = bVar.f5897f.a();
                            y yVar = this.f5908h.f5892a;
                            e3.f.b(yVar);
                            o oVarJ = yVar.j();
                            v vVar = this.f5905e;
                            u uVar = this.f5908h.f5898g;
                            e3.f.b(uVar);
                            r3.e.f(oVarJ, vVar, uVar);
                            I();
                            return;
                        }
                        return;
                    }
                }
                throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f5906f + string + '\"');
            } catch (NumberFormatException e4) {
                throw new ProtocolException(e4.getMessage());
            }
        }

        @Override // b4.g0, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
        public void close() {
            if (i()) {
                return;
            }
            if (this.f5907g && !s.g(this, 100, TimeUnit.MILLISECONDS)) {
                this.f5908h.h().h();
                I();
            }
            J(true);
        }

        @Override // s3.b.a, b4.g0
        public long u(b4.d dVar, long j4) throws IOException {
            e3.f.e(dVar, "sink");
            if (!(j4 >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j4).toString());
            }
            if (!(!i())) {
                throw new IllegalStateException("closed".toString());
            }
            if (!this.f5907g) {
                return -1L;
            }
            long j5 = this.f5906f;
            if (j5 == 0 || j5 == -1) {
                K();
                if (!this.f5907g) {
                    return -1L;
                }
            }
            long jU = super.u(dVar, Math.min(j4, this.f5906f));
            if (jU != -1) {
                this.f5906f -= jU;
                return jU;
            }
            this.f5908h.h().h();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            I();
            throw protocolException;
        }
    }

    public static final class d {
        private d() {
        }

        public /* synthetic */ d(e3.d dVar) {
            this();
        }
    }

    private final class e extends a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f5909e;

        public e(long j4) {
            super();
            this.f5909e = j4;
            if (j4 == 0) {
                I();
            }
        }

        @Override // b4.g0, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
        public void close() {
            if (i()) {
                return;
            }
            if (this.f5909e != 0 && !s.g(this, 100, TimeUnit.MILLISECONDS)) {
                b.this.h().h();
                I();
            }
            J(true);
        }

        @Override // s3.b.a, b4.g0
        public long u(b4.d dVar, long j4) throws IOException {
            e3.f.e(dVar, "sink");
            if (!(j4 >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j4).toString());
            }
            if (!(!i())) {
                throw new IllegalStateException("closed".toString());
            }
            long j5 = this.f5909e;
            if (j5 == 0) {
                return -1L;
            }
            long jU = super.u(dVar, Math.min(j5, j4));
            if (jU == -1) {
                b.this.h().h();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                I();
                throw protocolException;
            }
            long j6 = this.f5909e - jU;
            this.f5909e = j6;
            if (j6 == 0) {
                I();
            }
            return jU;
        }
    }

    private final class f implements e0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final m f5911b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f5912c;

        public f() {
            this.f5911b = new m(b.this.f5895d.b());
        }

        @Override // b4.e0
        public void F(b4.d dVar, long j4) {
            e3.f.e(dVar, "source");
            if (!(!this.f5912c)) {
                throw new IllegalStateException("closed".toString());
            }
            p.e(dVar.c0(), 0L, j4);
            b.this.f5895d.F(dVar, j4);
        }

        @Override // b4.e0
        public h0 b() {
            return this.f5911b;
        }

        @Override // b4.e0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f5912c) {
                return;
            }
            this.f5912c = true;
            b.this.s(this.f5911b);
            b.this.f5896e = 3;
        }

        @Override // b4.e0, java.io.Flushable
        public void flush() {
            if (this.f5912c) {
                return;
            }
            b.this.f5895d.flush();
        }
    }

    private final class g extends a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f5914e;

        public g() {
            super();
        }

        @Override // b4.g0, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
        public void close() {
            if (i()) {
                return;
            }
            if (!this.f5914e) {
                I();
            }
            J(true);
        }

        @Override // s3.b.a, b4.g0
        public long u(b4.d dVar, long j4) throws IOException {
            e3.f.e(dVar, "sink");
            if (!(j4 >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j4).toString());
            }
            if (!(!i())) {
                throw new IllegalStateException("closed".toString());
            }
            if (this.f5914e) {
                return -1L;
            }
            long jU = super.u(dVar, j4);
            if (jU != -1) {
                return jU;
            }
            this.f5914e = true;
            I();
            return -1L;
        }
    }

    static final class h extends e3.g implements d3.a<u> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final h f5916c = new h();

        h() {
            super(0);
        }

        @Override // d3.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final u d() {
            throw new IllegalStateException("trailers not available".toString());
        }
    }

    public b(y yVar, r3.d.a aVar, b4.f fVar, b4.e eVar) {
        e3.f.e(aVar, "carrier");
        e3.f.e(fVar, "source");
        e3.f.e(eVar, "sink");
        this.f5892a = yVar;
        this.f5893b = aVar;
        this.f5894c = fVar;
        this.f5895d = eVar;
        this.f5897f = new s3.a(fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(m mVar) {
        h0 h0VarI = mVar.i();
        mVar.j(h0.f2350e);
        h0VarI.a();
        h0VarI.b();
    }

    private final boolean t(a0 a0Var) {
        return j3.u.l("chunked", a0Var.d("Transfer-Encoding"), true);
    }

    private final boolean u(c0 c0Var) {
        return j3.u.l("chunked", c0.R(c0Var, "Transfer-Encoding", null, 2, null), true);
    }

    private final e0 v() {
        if (this.f5896e == 1) {
            this.f5896e = 2;
            return new C0078b();
        }
        throw new IllegalStateException(("state: " + this.f5896e).toString());
    }

    private final g0 w(v vVar) {
        if (this.f5896e == 4) {
            this.f5896e = 5;
            return new c(this, vVar);
        }
        throw new IllegalStateException(("state: " + this.f5896e).toString());
    }

    private final g0 x(long j4) {
        if (this.f5896e == 4) {
            this.f5896e = 5;
            return new e(j4);
        }
        throw new IllegalStateException(("state: " + this.f5896e).toString());
    }

    private final e0 y() {
        if (this.f5896e == 1) {
            this.f5896e = 2;
            return new f();
        }
        throw new IllegalStateException(("state: " + this.f5896e).toString());
    }

    private final g0 z() {
        if (this.f5896e == 4) {
            this.f5896e = 5;
            h().h();
            return new g();
        }
        throw new IllegalStateException(("state: " + this.f5896e).toString());
    }

    public final void A(c0 c0Var) {
        e3.f.e(c0Var, "response");
        long jI = s.i(c0Var);
        if (jI == -1) {
            return;
        }
        g0 g0VarX = x(jI);
        s.m(g0VarX, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
        g0VarX.close();
    }

    public final void B(u uVar, String str) {
        e3.f.e(uVar, "headers");
        e3.f.e(str, "requestLine");
        if (!(this.f5896e == 0)) {
            throw new IllegalStateException(("state: " + this.f5896e).toString());
        }
        this.f5895d.x(str).x("\r\n");
        int size = uVar.size();
        for (int i4 = 0; i4 < size; i4++) {
            this.f5895d.x(uVar.c(i4)).x(": ").x(uVar.e(i4)).x("\r\n");
        }
        this.f5895d.x("\r\n");
        this.f5896e = 1;
    }

    @Override // r3.d
    public void a(a0 a0Var) {
        e3.f.e(a0Var, "request");
        i iVar = i.f5877a;
        Proxy.Type type = h().c().b().type();
        e3.f.d(type, "type(...)");
        B(a0Var.e(), iVar.a(a0Var, type));
    }

    @Override // r3.d
    public u b() {
        if (!(this.f5896e == 6)) {
            throw new IllegalStateException("too early; can't read the trailers yet".toString());
        }
        u uVar = this.f5898g;
        return uVar == null ? s.f5209a : uVar;
    }

    @Override // r3.d
    public void c() {
        this.f5895d.flush();
    }

    @Override // r3.d
    public void cancel() {
        h().cancel();
    }

    @Override // r3.d
    public e0 d(a0 a0Var, long j4) throws ProtocolException {
        e3.f.e(a0Var, "request");
        b0 b0VarA = a0Var.a();
        if (b0VarA != null && b0VarA.d()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if (t(a0Var)) {
            return v();
        }
        if (j4 != -1) {
            return y();
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // r3.d
    public void e() {
        this.f5895d.flush();
    }

    @Override // r3.d
    public g0 f(c0 c0Var) {
        long jI;
        e3.f.e(c0Var, "response");
        if (!r3.e.b(c0Var)) {
            jI = 0;
        } else {
            if (u(c0Var)) {
                return w(c0Var.Z().i());
            }
            jI = s.i(c0Var);
            if (jI == -1) {
                return z();
            }
        }
        return x(jI);
    }

    @Override // r3.d
    public c0.a g(boolean z4) throws IOException {
        int i4 = this.f5896e;
        boolean z5 = false;
        if (!(i4 == 1 || i4 == 2 || i4 == 3)) {
            throw new IllegalStateException(("state: " + this.f5896e).toString());
        }
        try {
            k kVarA = k.f5880d.a(this.f5897f.b());
            c0.a aVarC = new c0.a().o(kVarA.f5881a).e(kVarA.f5882b).l(kVarA.f5883c).j(this.f5897f.a()).C(h.f5916c);
            if (z4 && kVarA.f5882b == 100) {
                return null;
            }
            int i5 = kVarA.f5882b;
            if (i5 != 100) {
                if (102 <= i5 && i5 < 200) {
                    z5 = true;
                }
                if (!z5) {
                    this.f5896e = 4;
                    return aVarC;
                }
            }
            this.f5896e = 3;
            return aVarC;
        } catch (EOFException e4) {
            throw new IOException("unexpected end of stream on " + h().c().a().l().q(), e4);
        }
    }

    @Override // r3.d
    public r3.d.a h() {
        return this.f5893b;
    }

    @Override // r3.d
    public long i(c0 c0Var) {
        e3.f.e(c0Var, "response");
        if (!r3.e.b(c0Var)) {
            return 0L;
        }
        if (u(c0Var)) {
            return -1L;
        }
        return s.i(c0Var);
    }
}
