package t3;

import b4.e0;
import b4.g0;
import b4.h0;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import l3.u;
import m3.s;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class j {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f6157n = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f6159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u3.a f6160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f6161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f6162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayDeque<u> f6163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f6164g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final c f6165h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final b f6166i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final d f6167j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final d f6168k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private t3.b f6169l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private IOException f6170m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(e3.d dVar) {
            this();
        }
    }

    public final class b implements e0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f6171b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final b4.d f6172c = new b4.d();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private u f6173d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f6174e;

        public b(boolean z4) {
            this.f6171b = z4;
        }

        private final void i(boolean z4) throws IOException {
            long jMin;
            boolean z5;
            j jVar = j.this;
            synchronized (jVar) {
                jVar.t().v();
                while (jVar.s() >= jVar.r() && !this.f6171b && !this.f6174e && jVar.j() == null) {
                    try {
                        jVar.D();
                    } catch (Throwable th) {
                        jVar.t().C();
                        throw th;
                    }
                }
                jVar.t().C();
                jVar.d();
                jMin = Math.min(jVar.r() - jVar.s(), this.f6172c.c0());
                jVar.A(jVar.s() + jMin);
                z5 = z4 && jMin == this.f6172c.c0();
                u2.l lVar = u2.l.f6223a;
            }
            j.this.t().v();
            try {
                j.this.i().D0(j.this.l(), z5, this.f6172c, jMin);
            } finally {
                j.this.t().C();
            }
        }

        @Override // b4.e0
        public void F(b4.d dVar, long j4) throws IOException {
            e3.f.e(dVar, "source");
            j jVar = j.this;
            if (!s.f5213e || !Thread.holdsLock(jVar)) {
                this.f6172c.F(dVar, j4);
                while (this.f6172c.c0() >= 16384) {
                    i(false);
                }
            } else {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + jVar);
            }
        }

        public final boolean I() {
            return this.f6174e;
        }

        public final boolean J() {
            return this.f6171b;
        }

        @Override // b4.e0
        public h0 b() {
            return j.this.t();
        }

        @Override // b4.e0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            j jVar = j.this;
            if (s.f5213e && Thread.holdsLock(jVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + jVar);
            }
            j jVar2 = j.this;
            synchronized (jVar2) {
                if (this.f6174e) {
                    return;
                }
                boolean z4 = jVar2.j() == null;
                u2.l lVar = u2.l.f6223a;
                if (!j.this.p().f6171b) {
                    boolean z5 = this.f6172c.c0() > 0;
                    if (this.f6173d != null) {
                        while (this.f6172c.c0() > 0) {
                            i(false);
                        }
                        g gVarI = j.this.i();
                        int iL = j.this.l();
                        u uVar = this.f6173d;
                        e3.f.b(uVar);
                        gVarI.E0(iL, z4, s.p(uVar));
                    } else if (z5) {
                        while (this.f6172c.c0() > 0) {
                            i(true);
                        }
                    } else if (z4) {
                        j.this.i().D0(j.this.l(), true, null, 0L);
                    }
                }
                j jVar3 = j.this;
                synchronized (jVar3) {
                    this.f6174e = true;
                    e3.f.c(jVar3, "null cannot be cast to non-null type java.lang.Object");
                    jVar3.notifyAll();
                    u2.l lVar2 = u2.l.f6223a;
                }
                j.this.i().flush();
                j.this.c();
            }
        }

        @Override // b4.e0, java.io.Flushable
        public void flush() throws IOException {
            j jVar = j.this;
            if (s.f5213e && Thread.holdsLock(jVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + jVar);
            }
            j jVar2 = j.this;
            synchronized (jVar2) {
                jVar2.d();
                u2.l lVar = u2.l.f6223a;
            }
            while (this.f6172c.c0() > 0) {
                i(false);
                j.this.i().flush();
            }
        }
    }

    public final class c implements g0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f6176b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f6177c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final b4.d f6178d = new b4.d();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final b4.d f6179e = new b4.d();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private u f6180f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f6181g;

        public c(long j4, boolean z4) {
            this.f6176b = j4;
            this.f6177c = z4;
        }

        private final void P(long j4) {
            j jVar = j.this;
            if (!s.f5213e || !Thread.holdsLock(jVar)) {
                j.this.i().C0(j4);
                return;
            }
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + jVar);
        }

        public final boolean I() {
            return this.f6177c;
        }

        public final b4.d J() {
            return this.f6179e;
        }

        public final b4.d K() {
            return this.f6178d;
        }

        public final u L() {
            return this.f6180f;
        }

        public final void M(b4.f fVar, long j4) throws EOFException {
            boolean z4;
            boolean z5;
            boolean z6;
            e3.f.e(fVar, "source");
            j jVar = j.this;
            if (s.f5213e && Thread.holdsLock(jVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + jVar);
            }
            long j5 = j4;
            while (j5 > 0) {
                synchronized (j.this) {
                    z4 = this.f6177c;
                    z5 = true;
                    z6 = this.f6179e.c0() + j5 > this.f6176b;
                    u2.l lVar = u2.l.f6223a;
                }
                if (z6) {
                    fVar.o(j5);
                    j.this.g(t3.b.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z4) {
                    fVar.o(j5);
                    return;
                }
                long jU = fVar.u(this.f6178d, j5);
                if (jU == -1) {
                    throw new EOFException();
                }
                j5 -= jU;
                j jVar2 = j.this;
                synchronized (jVar2) {
                    if (this.f6181g) {
                        this.f6178d.I();
                    } else {
                        if (this.f6179e.c0() != 0) {
                            z5 = false;
                        }
                        this.f6179e.j0(this.f6178d);
                        if (z5) {
                            e3.f.c(jVar2, "null cannot be cast to non-null type java.lang.Object");
                            jVar2.notifyAll();
                        }
                    }
                }
            }
            P(j4);
            j.this.i().d0().a(j.this.l(), j.this.m(), this.f6179e.c0());
        }

        public final void N(boolean z4) {
            this.f6177c = z4;
        }

        public final void O(u uVar) {
            this.f6180f = uVar;
        }

        @Override // b4.g0
        public h0 b() {
            return j.this.n();
        }

        @Override // b4.g0, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
        public void close() {
            long jC0;
            j jVar = j.this;
            synchronized (jVar) {
                this.f6181g = true;
                jC0 = this.f6179e.c0();
                this.f6179e.I();
                e3.f.c(jVar, "null cannot be cast to non-null type java.lang.Object");
                jVar.notifyAll();
                u2.l lVar = u2.l.f6223a;
            }
            if (jC0 > 0) {
                P(jC0);
            }
            j.this.c();
        }

        public final boolean i() {
            return this.f6181g;
        }

        /* JADX WARN: Code duplicated, block: B:36:0x00bf A[Catch: all -> 0x010c, TRY_ENTER, TryCatch #1 {, blocks: (B:9:0x001d, B:11:0x0023, B:36:0x00bf, B:37:0x00c6, B:52:0x0104, B:53:0x010b, B:12:0x002a, B:14:0x0030, B:16:0x0034, B:18:0x003a, B:19:0x0046, B:21:0x004a, B:23:0x0056, B:25:0x007d, B:27:0x0090, B:28:0x00ad, B:31:0x00b3, B:48:0x00f8, B:49:0x0100), top: B:61:0x001d, inners: #0 }] */
        @Override // b4.g0
        public long u(b4.d dVar, long j4) throws IOException {
            long jU;
            boolean z4;
            e3.f.e(dVar, "sink");
            long j5 = 0;
            if (!(j4 >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j4).toString());
            }
            while (true) {
                IOException iOExceptionK = null;
                j jVar = j.this;
                synchronized (jVar) {
                    boolean zH = jVar.h();
                    if (zH) {
                        jVar.n().v();
                    }
                    try {
                        if (jVar.j() != null && !this.f6177c && (iOExceptionK = jVar.k()) == null) {
                            t3.b bVarJ = jVar.j();
                            e3.f.b(bVarJ);
                            iOExceptionK = new o(bVarJ);
                        }
                        if (this.f6181g) {
                            throw new IOException("stream closed");
                        }
                        if (this.f6179e.c0() > j5) {
                            b4.d dVar2 = this.f6179e;
                            jU = dVar2.u(dVar, Math.min(j4, dVar2.c0()));
                            u3.a.c(jVar.m(), jU, 0L, 2, null);
                            long jA = jVar.m().a();
                            if (iOExceptionK == null && jA >= jVar.i().h0().c() / 2) {
                                jVar.i().I0(jVar.l(), jA);
                                u3.a.c(jVar.m(), 0L, jA, 1, null);
                            }
                        } else {
                            if (this.f6177c || iOExceptionK != null) {
                                jU = -1;
                            } else {
                                jVar.D();
                                jU = -1;
                                z4 = true;
                            }
                            if (zH) {
                                jVar.n().C();
                            }
                            u2.l lVar = u2.l.f6223a;
                        }
                        z4 = false;
                        if (zH) {
                            jVar.n().C();
                        }
                        u2.l lVar2 = u2.l.f6223a;
                    } catch (Throwable th) {
                        if (zH) {
                            jVar.n().C();
                        }
                        throw th;
                    }
                    throw th;
                }
                j.this.i().d0().a(j.this.l(), j.this.m(), this.f6179e.c0());
                if (!z4) {
                    if (jU != -1) {
                        return jU;
                    }
                    if (iOExceptionK == null) {
                        return -1L;
                    }
                    throw iOExceptionK;
                }
                j5 = 0;
            }
        }
    }

    public final class d extends b4.c {
        public d() {
        }

        @Override // b4.c
        protected void B() {
            j.this.g(t3.b.CANCEL);
            j.this.i().w0();
        }

        public final void C() throws IOException {
            if (w()) {
                throw x(null);
            }
        }

        @Override // b4.c
        protected IOException x(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }
    }

    public j(int i4, g gVar, boolean z4, boolean z5, u uVar) {
        e3.f.e(gVar, "connection");
        this.f6158a = i4;
        this.f6159b = gVar;
        this.f6160c = new u3.a(i4);
        this.f6162e = gVar.i0().c();
        ArrayDeque<u> arrayDeque = new ArrayDeque<>();
        this.f6163f = arrayDeque;
        this.f6165h = new c(gVar.h0().c(), z5);
        this.f6166i = new b(z4);
        this.f6167j = new d();
        this.f6168k = new d();
        if (uVar == null) {
            if (!u()) {
                throw new IllegalStateException("remotely-initiated streams should have headers".toString());
            }
        } else {
            if (!(!u())) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet".toString());
            }
            arrayDeque.add(uVar);
        }
    }

    private final boolean f(t3.b bVar, IOException iOException) {
        if (s.f5213e && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            if (this.f6169l != null) {
                return false;
            }
            this.f6169l = bVar;
            this.f6170m = iOException;
            e3.f.c(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
            if (this.f6165h.I() && this.f6166i.J()) {
                return false;
            }
            u2.l lVar = u2.l.f6223a;
            this.f6159b.v0(this.f6158a);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean h() {
        return !this.f6159b.b0() || this.f6166i.I() || this.f6166i.J();
    }

    public final void A(long j4) {
        this.f6161d = j4;
    }

    public final synchronized u B(boolean z4) {
        u uVarRemoveFirst;
        while (true) {
            boolean z5 = true;
            if (!this.f6163f.isEmpty() || this.f6169l != null) {
                break;
            }
            if (!z4 && !h()) {
                z5 = false;
            }
            if (z5) {
                this.f6167j.v();
            }
            try {
                D();
                if (z5) {
                    this.f6167j.C();
                }
            } catch (Throwable th) {
                if (z5) {
                    this.f6167j.C();
                }
                throw th;
            }
        }
        if (!(!this.f6163f.isEmpty())) {
            IOException iOException = this.f6170m;
            if (iOException != null) {
                throw iOException;
            }
            t3.b bVar = this.f6169l;
            e3.f.b(bVar);
            throw new o(bVar);
        }
        uVarRemoveFirst = this.f6163f.removeFirst();
        e3.f.d(uVarRemoveFirst, "removeFirst(...)");
        return uVarRemoveFirst;
    }

    public final synchronized u C() throws IOException {
        u uVarL;
        if (!this.f6165h.I() || !this.f6165h.K().z() || !this.f6165h.J().z()) {
            if (this.f6169l == null) {
                throw new IllegalStateException("too early; can't read the trailers yet");
            }
            IOException iOException = this.f6170m;
            if (iOException != null) {
                throw iOException;
            }
            t3.b bVar = this.f6169l;
            e3.f.b(bVar);
            throw new o(bVar);
        }
        uVarL = this.f6165h.L();
        if (uVarL == null) {
            uVarL = s.f5209a;
        }
        return uVarL;
    }

    public final void D() throws InterruptedIOException {
        try {
            e3.f.c(this, "null cannot be cast to non-null type java.lang.Object");
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public final h0 E() {
        return this.f6168k;
    }

    public final void b(long j4) {
        this.f6162e += j4;
        if (j4 > 0) {
            e3.f.c(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    public final void c() {
        boolean z4;
        boolean zV;
        if (s.f5213e && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            z4 = !this.f6165h.I() && this.f6165h.i() && (this.f6166i.J() || this.f6166i.I());
            zV = v();
            u2.l lVar = u2.l.f6223a;
        }
        if (z4) {
            e(t3.b.CANCEL, null);
        } else {
            if (zV) {
                return;
            }
            this.f6159b.v0(this.f6158a);
        }
    }

    public final void d() throws IOException {
        if (this.f6166i.I()) {
            throw new IOException("stream closed");
        }
        if (this.f6166i.J()) {
            throw new IOException("stream finished");
        }
        if (this.f6169l != null) {
            IOException iOException = this.f6170m;
            if (iOException != null) {
                throw iOException;
            }
            t3.b bVar = this.f6169l;
            e3.f.b(bVar);
            throw new o(bVar);
        }
    }

    public final void e(t3.b bVar, IOException iOException) {
        e3.f.e(bVar, "rstStatusCode");
        if (f(bVar, iOException)) {
            this.f6159b.G0(this.f6158a, bVar);
        }
    }

    public final void g(t3.b bVar) {
        e3.f.e(bVar, "errorCode");
        if (f(bVar, null)) {
            this.f6159b.H0(this.f6158a, bVar);
        }
    }

    public final g i() {
        return this.f6159b;
    }

    public final synchronized t3.b j() {
        return this.f6169l;
    }

    public final IOException k() {
        return this.f6170m;
    }

    public final int l() {
        return this.f6158a;
    }

    public final u3.a m() {
        return this.f6160c;
    }

    public final d n() {
        return this.f6167j;
    }

    public final e0 o() {
        synchronized (this) {
            if (!(this.f6164g || u())) {
                throw new IllegalStateException("reply before requesting the sink".toString());
            }
            u2.l lVar = u2.l.f6223a;
        }
        return this.f6166i;
    }

    public final b p() {
        return this.f6166i;
    }

    public final c q() {
        return this.f6165h;
    }

    public final long r() {
        return this.f6162e;
    }

    public final long s() {
        return this.f6161d;
    }

    public final d t() {
        return this.f6168k;
    }

    public final boolean u() {
        return this.f6159b.b0() == ((this.f6158a & 1) == 1);
    }

    public final synchronized boolean v() {
        if (this.f6169l != null) {
            return false;
        }
        return ((this.f6165h.I() || this.f6165h.i()) && (this.f6166i.J() || this.f6166i.I()) && this.f6164g) ? false : true;
    }

    public final h0 w() {
        return this.f6167j;
    }

    public final void x(b4.f fVar, int i4) {
        e3.f.e(fVar, "source");
        if (!s.f5213e || !Thread.holdsLock(this)) {
            this.f6165h.M(fVar, i4);
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
    }

    public final void y(u uVar, boolean z4) {
        boolean zV;
        e3.f.e(uVar, "headers");
        if (s.f5213e && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            if (this.f6164g && uVar.a(":status") == null && uVar.a(":method") == null) {
                this.f6165h.O(uVar);
            } else {
                this.f6164g = true;
                this.f6163f.add(uVar);
            }
            if (z4) {
                this.f6165h.N(true);
            }
            zV = v();
            e3.f.c(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
            u2.l lVar = u2.l.f6223a;
        }
        if (zV) {
            return;
        }
        this.f6159b.v0(this.f6158a);
    }

    public final synchronized void z(t3.b bVar) {
        e3.f.e(bVar, "errorCode");
        if (this.f6169l == null) {
            this.f6169l = bVar;
            e3.f.c(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }
}
