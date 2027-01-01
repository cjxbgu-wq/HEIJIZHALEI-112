package q3;

import b4.e0;
import b4.g0;
import b4.t;
import java.io.IOException;
import java.net.ProtocolException;
import l3.a0;
import l3.b0;
import l3.c0;
import l3.d0;
import l3.s;
import l3.u;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f5647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s f5648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f5649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r3.d f5650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f5651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f5652f;

    private final class a extends b4.k {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f5653c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f5654d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f5655e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f5656f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ c f5657g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(c cVar, e0 e0Var, long j4) {
            super(e0Var);
            e3.f.e(e0Var, "delegate");
            this.f5657g = cVar;
            this.f5653c = j4;
        }

        private final <E extends IOException> E i(E e4) {
            if (this.f5654d) {
                return e4;
            }
            this.f5654d = true;
            return (E) this.f5657g.a(this.f5655e, false, true, e4);
        }

        @Override // b4.k, b4.e0
        public void F(b4.d dVar, long j4) throws IOException {
            e3.f.e(dVar, "source");
            if (!(!this.f5656f)) {
                throw new IllegalStateException("closed".toString());
            }
            long j5 = this.f5653c;
            if (j5 == -1 || this.f5655e + j4 <= j5) {
                try {
                    super.F(dVar, j4);
                    this.f5655e += j4;
                    return;
                } catch (IOException e4) {
                    throw i(e4);
                }
            }
            throw new ProtocolException("expected " + this.f5653c + " bytes but received " + (this.f5655e + j4));
        }

        @Override // b4.k, b4.e0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f5656f) {
                return;
            }
            this.f5656f = true;
            long j4 = this.f5653c;
            if (j4 != -1 && this.f5655e != j4) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                i(null);
            } catch (IOException e4) {
                throw i(e4);
            }
        }

        @Override // b4.k, b4.e0, java.io.Flushable
        public void flush() throws IOException {
            try {
                super.flush();
            } catch (IOException e4) {
                throw i(e4);
            }
        }
    }

    public final class b extends b4.l {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f5658c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f5659d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f5660e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f5661f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f5662g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ c f5663h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(c cVar, g0 g0Var, long j4) {
            super(g0Var);
            e3.f.e(g0Var, "delegate");
            this.f5663h = cVar;
            this.f5658c = j4;
            this.f5660e = true;
            if (j4 == 0) {
                I(null);
            }
        }

        public final <E extends IOException> E I(E e4) {
            if (this.f5661f) {
                return e4;
            }
            this.f5661f = true;
            if (e4 == null && this.f5660e) {
                this.f5660e = false;
                this.f5663h.i().v(this.f5663h.g());
            }
            return (E) this.f5663h.a(this.f5659d, true, false, e4);
        }

        @Override // b4.l, b4.g0, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
        public void close() throws IOException {
            if (this.f5662g) {
                return;
            }
            this.f5662g = true;
            try {
                super.close();
                I(null);
            } catch (IOException e4) {
                throw I(e4);
            }
        }

        @Override // b4.l, b4.g0
        public long u(b4.d dVar, long j4) throws IOException {
            e3.f.e(dVar, "sink");
            if (!(!this.f5662g)) {
                throw new IllegalStateException("closed".toString());
            }
            try {
                long jU = i().u(dVar, j4);
                if (this.f5660e) {
                    this.f5660e = false;
                    this.f5663h.i().v(this.f5663h.g());
                }
                if (jU == -1) {
                    I(null);
                    return -1L;
                }
                long j5 = this.f5659d + jU;
                long j6 = this.f5658c;
                if (j6 != -1 && j5 > j6) {
                    throw new ProtocolException("expected " + this.f5658c + " bytes but received " + j5);
                }
                this.f5659d = j5;
                if (j5 == j6) {
                    I(null);
                }
                return jU;
            } catch (IOException e4) {
                throw I(e4);
            }
        }
    }

    public c(h hVar, s sVar, d dVar, r3.d dVar2) {
        e3.f.e(hVar, "call");
        e3.f.e(sVar, "eventListener");
        e3.f.e(dVar, "finder");
        e3.f.e(dVar2, "codec");
        this.f5647a = hVar;
        this.f5648b = sVar;
        this.f5649c = dVar;
        this.f5650d = dVar2;
    }

    private final void t(IOException iOException) {
        this.f5652f = true;
        this.f5650d.h().g(this.f5647a, iOException);
    }

    public final <E extends IOException> E a(long j4, boolean z4, boolean z5, E e4) {
        if (e4 != null) {
            t(e4);
        }
        if (z5) {
            s sVar = this.f5648b;
            h hVar = this.f5647a;
            if (e4 != null) {
                sVar.r(hVar, e4);
            } else {
                sVar.p(hVar, j4);
            }
        }
        if (z4) {
            if (e4 != null) {
                this.f5648b.w(this.f5647a, e4);
            } else {
                this.f5648b.u(this.f5647a, j4);
            }
        }
        return (E) this.f5647a.v(this, z5, z4, e4);
    }

    public final void b() {
        this.f5650d.cancel();
    }

    public final e0 c(a0 a0Var, boolean z4) {
        e3.f.e(a0Var, "request");
        this.f5651e = z4;
        b0 b0VarA = a0Var.a();
        e3.f.b(b0VarA);
        long jA = b0VarA.a();
        this.f5648b.q(this.f5647a);
        return new a(this, this.f5650d.d(a0Var, jA), jA);
    }

    public final void d() {
        this.f5650d.cancel();
        this.f5647a.v(this, true, true, null);
    }

    public final void e() throws IOException {
        try {
            this.f5650d.c();
        } catch (IOException e4) {
            this.f5648b.r(this.f5647a, e4);
            t(e4);
            throw e4;
        }
    }

    public final void f() throws IOException {
        try {
            this.f5650d.e();
        } catch (IOException e4) {
            this.f5648b.r(this.f5647a, e4);
            t(e4);
            throw e4;
        }
    }

    public final h g() {
        return this.f5647a;
    }

    public final i h() {
        r3.d.a aVarH = this.f5650d.h();
        i iVar = aVarH instanceof i ? (i) aVarH : null;
        if (iVar != null) {
            return iVar;
        }
        throw new IllegalStateException("no connection for CONNECT tunnels".toString());
    }

    public final s i() {
        return this.f5648b;
    }

    public final d j() {
        return this.f5649c;
    }

    public final boolean k() {
        return this.f5652f;
    }

    public final boolean l() {
        return !e3.f.a(this.f5649c.b().e().l().j(), this.f5650d.h().c().a().l().j());
    }

    public final boolean m() {
        return this.f5651e;
    }

    public final void n() {
        this.f5650d.h().h();
    }

    public final void o() {
        this.f5647a.v(this, true, false, null);
    }

    public final d0 p(c0 c0Var) throws IOException {
        e3.f.e(c0Var, "response");
        try {
            String strR = c0.R(c0Var, "Content-Type", null, 2, null);
            long jI = this.f5650d.i(c0Var);
            return new r3.h(strR, jI, t.b(new b(this, this.f5650d.f(c0Var), jI)));
        } catch (IOException e4) {
            this.f5648b.w(this.f5647a, e4);
            t(e4);
            throw e4;
        }
    }

    public final c0.a q(boolean z4) throws IOException {
        try {
            c0.a aVarG = this.f5650d.g(z4);
            if (aVarG != null) {
                aVarG.k(this);
            }
            return aVarG;
        } catch (IOException e4) {
            this.f5648b.w(this.f5647a, e4);
            t(e4);
            throw e4;
        }
    }

    public final void r(c0 c0Var) {
        e3.f.e(c0Var, "response");
        this.f5648b.x(this.f5647a, c0Var);
    }

    public final void s() {
        this.f5648b.y(this.f5647a);
    }

    public final u u() {
        return this.f5650d.b();
    }

    public final void v(a0 a0Var) throws IOException {
        e3.f.e(a0Var, "request");
        try {
            this.f5648b.t(this.f5647a);
            this.f5650d.a(a0Var);
            this.f5648b.s(this.f5647a, a0Var);
        } catch (IOException e4) {
            this.f5648b.r(this.f5647a, e4);
            t(e4);
            throw e4;
        }
    }
}
