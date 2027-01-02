package t3;

import b4.g0;
import b4.h0;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import m3.p;
import m3.s;

public final class i implements Closeable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f6145f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Logger f6146g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b4.f f6147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f6148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f6149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e.a f6150e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(e3.d dVar) {
            this();
        }

        public final Logger a() {
            return i.f6146g;
        }

        public final int b(int i4, int i5, int i6) throws IOException {
            if ((i5 & 8) != 0) {
                i4--;
            }
            if (i6 <= i4) {
                return i4 - i6;
            }
            throw new IOException("PROTOCOL_ERROR padding " + i6 + " > remaining length " + i4);
        }
    }

    public static final class b implements g0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b4.f f6151b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f6152c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f6153d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f6154e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f6155f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f6156g;

        public b(b4.f fVar) {
            e3.f.e(fVar, "source");
            this.f6151b = fVar;
        }

        private final void I() throws IOException {
            int i4 = this.f6154e;
            int iB = p.B(this.f6151b);
            this.f6155f = iB;
            this.f6152c = iB;
            int iB2 = p.b(this.f6151b.H(), 255);
            this.f6153d = p.b(this.f6151b.H(), 255);
            a aVar = i.f6145f;
            if (aVar.a().isLoggable(Level.FINE)) {
                aVar.a().fine(f.f6057a.c(true, this.f6154e, this.f6152c, iB2, this.f6153d));
            }
            int iS = this.f6151b.s() & Integer.MAX_VALUE;
            this.f6154e = iS;
            if (iB2 == 9) {
                if (iS != i4) {
                    throw new IOException("TYPE_CONTINUATION streamId changed");
                }
            } else {
                throw new IOException(iB2 + " != TYPE_CONTINUATION");
            }
        }

        public final void J(int i4) {
            this.f6153d = i4;
        }

        public final void K(int i4) {
            this.f6155f = i4;
        }

        public final void L(int i4) {
            this.f6152c = i4;
        }

        public final void M(int i4) {
            this.f6156g = i4;
        }

        public final void N(int i4) {
            this.f6154e = i4;
        }

        @Override // b4.g0
        public h0 b() {
            return this.f6151b.b();
        }

        @Override // b4.g0, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
        public void close() {
        }

        public final int i() {
            return this.f6155f;
        }

        @Override // b4.g0
        public long u(b4.d dVar, long j4) throws IOException {
            e3.f.e(dVar, "sink");
            while (true) {
                int i4 = this.f6155f;
                if (i4 != 0) {
                    long jU = this.f6151b.u(dVar, Math.min(j4, i4));
                    if (jU == -1) {
                        return -1L;
                    }
                    this.f6155f -= (int) jU;
                    return jU;
                }
                this.f6151b.o(this.f6156g);
                this.f6156g = 0;
                if ((this.f6153d & 4) != 0) {
                    return -1L;
                }
                I();
            }
        }
    }

    public interface c {
        void a(int i4, t3.b bVar, b4.g gVar) throws IOException;

        void b(boolean z4, int i4, int i5, List<d> list) throws IOException;

        void c(boolean z4, int i4, b4.f fVar, int i5) throws IOException;

        void e(int i4, t3.b bVar) throws IOException;

        void f() throws IOException;

        void g(int i4, long j4) throws IOException;

        void h(int i4, int i5, List<d> list) throws IOException;

        void i(boolean z4, int i4, int i5) throws IOException;

        void j(int i4, int i5, int i6, boolean z4) throws IOException;

        void k(boolean z4, n nVar) throws IOException;
    }

    static {
        Logger logger = Logger.getLogger(f.class.getName());
        e3.f.d(logger, "getLogger(...)");
        f6146g = logger;
    }

    public i(b4.f fVar, boolean z4) {
        e3.f.e(fVar, "source");
        this.f6147b = fVar;
        this.f6148c = z4;
        b bVar = new b(fVar);
        this.f6149d = bVar;
        this.f6150e = new e.a(bVar, 4096, 0, 4, null);
    }

    private final void K(c cVar, int i4, int i5, int i6) throws IOException {
        if (i6 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z4 = (i5 & 1) != 0;
        if ((i5 & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        int iB = (i5 & 8) != 0 ? p.b(this.f6147b.H(), 255) : 0;
        cVar.c(z4, i6, this.f6147b, f6145f.b(i4, i5, iB));
        this.f6147b.o(iB);
    }

    private final void L(c cVar, int i4, int i5, int i6) throws IOException {
        if (i4 < 8) {
            throw new IOException("TYPE_GOAWAY length < 8: " + i4);
        }
        if (i6 != 0) {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
        int iS = this.f6147b.s();
        int iS2 = this.f6147b.s();
        int i7 = i4 - 8;
        t3.b bVarA = t3.b.f6007c.a(iS2);
        if (bVarA == null) {
            throw new IOException("TYPE_GOAWAY unexpected error code: " + iS2);
        }
        b4.g gVarL = b4.g.f2338f;
        if (i7 > 0) {
            gVarL = this.f6147b.l(i7);
        }
        cVar.a(iS, bVarA, gVarL);
    }

    private final List<d> M(int i4, int i5, int i6, int i7) throws IOException {
        this.f6149d.K(i4);
        b bVar = this.f6149d;
        bVar.L(bVar.i());
        this.f6149d.M(i5);
        this.f6149d.J(i6);
        this.f6149d.N(i7);
        this.f6150e.k();
        return this.f6150e.e();
    }

    private final void N(c cVar, int i4, int i5, int i6) throws IOException {
        if (i6 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z4 = (i5 & 1) != 0;
        int iB = (i5 & 8) != 0 ? p.b(this.f6147b.H(), 255) : 0;
        if ((i5 & 32) != 0) {
            P(cVar, i6);
            i4 -= 5;
        }
        cVar.b(z4, i6, -1, M(f6145f.b(i4, i5, iB), iB, i5, i6));
    }

    private final void O(c cVar, int i4, int i5, int i6) throws IOException {
        if (i4 != 8) {
            throw new IOException("TYPE_PING length != 8: " + i4);
        }
        if (i6 != 0) {
            throw new IOException("TYPE_PING streamId != 0");
        }
        cVar.i((i5 & 1) != 0, this.f6147b.s(), this.f6147b.s());
    }

    private final void P(c cVar, int i4) throws IOException {
        int iS = this.f6147b.s();
        cVar.j(i4, iS & Integer.MAX_VALUE, p.b(this.f6147b.H(), 255) + 1, (Integer.MIN_VALUE & iS) != 0);
    }

    private final void Q(c cVar, int i4, int i5, int i6) throws IOException {
        if (i4 == 5) {
            if (i6 == 0) {
                throw new IOException("TYPE_PRIORITY streamId == 0");
            }
            P(cVar, i6);
        } else {
            throw new IOException("TYPE_PRIORITY length: " + i4 + " != 5");
        }
    }

    private final void R(c cVar, int i4, int i5, int i6) throws IOException {
        if (i6 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        int iB = (i5 & 8) != 0 ? p.b(this.f6147b.H(), 255) : 0;
        cVar.h(i6, this.f6147b.s() & Integer.MAX_VALUE, M(f6145f.b(i4 - 4, i5, iB), iB, i5, i6));
    }

    private final void S(c cVar, int i4, int i5, int i6) throws IOException {
        if (i4 != 4) {
            throw new IOException("TYPE_RST_STREAM length: " + i4 + " != 4");
        }
        if (i6 == 0) {
            throw new IOException("TYPE_RST_STREAM streamId == 0");
        }
        int iS = this.f6147b.s();
        t3.b bVarA = t3.b.f6007c.a(iS);
        if (bVarA != null) {
            cVar.e(i6, bVarA);
            return;
        }
        throw new IOException("TYPE_RST_STREAM unexpected error code: " + iS);
    }

    private final void T(c cVar, int i4, int i5, int i6) throws IOException {
        if (i6 != 0) {
            throw new IOException("TYPE_SETTINGS streamId != 0");
        }
        if ((i5 & 1) != 0) {
            if (i4 != 0) {
                throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
            }
            cVar.f();
            return;
        }
        if (i4 % 6 != 0) {
            throw new IOException("TYPE_SETTINGS length % 6 != 0: " + i4);
        }
        n nVar = new n();
        g3.d dVarG = g3.l.g(g3.l.h(0, i4), 6);
        int iA = dVarG.a();
        int iB = dVarG.b();
        int iC = dVarG.c();
        if ((iC > 0 && iA <= iB) || (iC < 0 && iB <= iA)) {
            while (true) {
                int iC2 = p.c(this.f6147b.p(), 65535);
                int iS = this.f6147b.s();
                if (iC2 != 2) {
                    if (iC2 == 3) {
                        iC2 = 4;
                    } else if (iC2 == 4) {
                        iC2 = 7;
                        if (iS < 0) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                        }
                    } else if (iC2 == 5 && (iS < 16384 || iS > 16777215)) {
                        throw new IOException("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: " + iS);
                    }
                } else if (iS != 0 && iS != 1) {
                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                }
                nVar.h(iC2, iS);
                if (iA != iB) {
                    iA += iC;
                }
            }
        }
        cVar.k(false, nVar);
    }

    private final void U(c cVar, int i4, int i5, int i6) throws IOException {
        try {
            if (i4 != 4) {
                throw new IOException("TYPE_WINDOW_UPDATE length !=4: " + i4);
            }
            long jD = p.d(this.f6147b.s(), 2147483647L);
            if (jD == 0) {
                throw new IOException("windowSizeIncrement was 0");
            }
            Logger logger = f6146g;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(f.f6057a.d(true, i6, i4, jD));
            }
            cVar.g(i6, jD);
        } catch (Exception e4) {
            f6146g.fine(f.f6057a.c(true, i6, i4, 8, i5));
            throw e4;
        }
    }

    public final boolean I(boolean z4, c cVar) throws IOException {
        e3.f.e(cVar, "handler");
        try {
            this.f6147b.w(9L);
            int iB = p.B(this.f6147b);
            if (iB > 16384) {
                throw new IOException("FRAME_SIZE_ERROR: " + iB);
            }
            int iB2 = p.b(this.f6147b.H(), 255);
            int iB3 = p.b(this.f6147b.H(), 255);
            int iS = this.f6147b.s() & Integer.MAX_VALUE;
            if (iB2 != 8) {
                Logger logger = f6146g;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(f.f6057a.c(true, iS, iB, iB2, iB3));
                }
            }
            if (z4 && iB2 != 4) {
                throw new IOException("Expected a SETTINGS frame but was " + f.f6057a.b(iB2));
            }
            switch (iB2) {
                case 0:
                    K(cVar, iB, iB3, iS);
                    return true;
                case 1:
                    N(cVar, iB, iB3, iS);
                    return true;
                case 2:
                    Q(cVar, iB, iB3, iS);
                    return true;
                case 3:
                    S(cVar, iB, iB3, iS);
                    return true;
                case 4:
                    T(cVar, iB, iB3, iS);
                    return true;
                case 5:
                    R(cVar, iB, iB3, iS);
                    return true;
                case 6:
                    O(cVar, iB, iB3, iS);
                    return true;
                case 7:
                    L(cVar, iB, iB3, iS);
                    return true;
                case 8:
                    U(cVar, iB, iB3, iS);
                    return true;
                default:
                    this.f6147b.o(iB);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    public final void J(c cVar) throws IOException {
        e3.f.e(cVar, "handler");
        if (this.f6148c) {
            if (!I(true, cVar)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        b4.f fVar = this.f6147b;
        b4.g gVar = f.f6058b;
        b4.g gVarL = fVar.l(gVar.y());
        Logger logger = f6146g;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(s.h("<< CONNECTION " + gVarL.j(), new Object[0]));
        }
        if (e3.f.a(gVar, gVarL)) {
            return;
        }
        throw new IOException("Expected a connection header but was " + gVarL.D());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f6147b.close();
    }
}
