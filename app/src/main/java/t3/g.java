package t3;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import m3.p;
import m3.s;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class g implements Closeable {
    public static final c D = new c(null);
    private static final n E;
    private final t3.k A;
    private final e B;
    private final Set<Integer> C;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f6062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f6063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Integer, t3.j> f6064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f6065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6067g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f6068h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p3.d f6069i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p3.c f6070j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final p3.c f6071k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p3.c f6072l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final m f6073m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f6074n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f6075o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f6076p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f6077q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f6078r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f6079s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final t3.c f6080t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final n f6081u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private n f6082v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final u3.a f6083w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f6084x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f6085y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Socket f6086z;

    static final class a extends e3.g implements d3.a<Long> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f6088d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(long j4) {
            super(0);
            this.f6088d = j4;
        }

        @Override // d3.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Long d() {
            boolean z4;
            long j4;
            g gVar = g.this;
            synchronized (gVar) {
                if (gVar.f6075o < gVar.f6074n) {
                    z4 = true;
                } else {
                    gVar.f6074n++;
                    z4 = false;
                }
            }
            g gVar2 = g.this;
            if (z4) {
                gVar2.a0(null);
                j4 = -1;
            } else {
                gVar2.F0(false, 1, 0);
                j4 = this.f6088d;
            }
            return Long.valueOf(j4);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f6089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p3.d f6090b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Socket f6091c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f6092d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public b4.f f6093e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public b4.e f6094f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private d f6095g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private m f6096h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f6097i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private t3.c f6098j;

        public b(boolean z4, p3.d dVar) {
            e3.f.e(dVar, "taskRunner");
            this.f6089a = z4;
            this.f6090b = dVar;
            this.f6095g = d.f6100b;
            this.f6096h = m.f6200b;
            this.f6098j = t3.c.a.f6025a;
        }

        public final g a() {
            return new g(this);
        }

        public final b b(t3.c cVar) {
            e3.f.e(cVar, "flowControlListener");
            this.f6098j = cVar;
            return this;
        }

        public final boolean c() {
            return this.f6089a;
        }

        public final String d() {
            String str = this.f6092d;
            if (str != null) {
                return str;
            }
            e3.f.o("connectionName");
            return null;
        }

        public final t3.c e() {
            return this.f6098j;
        }

        public final d f() {
            return this.f6095g;
        }

        public final int g() {
            return this.f6097i;
        }

        public final m h() {
            return this.f6096h;
        }

        public final b4.e i() {
            b4.e eVar = this.f6094f;
            if (eVar != null) {
                return eVar;
            }
            e3.f.o("sink");
            return null;
        }

        public final Socket j() {
            Socket socket = this.f6091c;
            if (socket != null) {
                return socket;
            }
            e3.f.o("socket");
            return null;
        }

        public final b4.f k() {
            b4.f fVar = this.f6093e;
            if (fVar != null) {
                return fVar;
            }
            e3.f.o("source");
            return null;
        }

        public final p3.d l() {
            return this.f6090b;
        }

        public final b m(d dVar) {
            e3.f.e(dVar, "listener");
            this.f6095g = dVar;
            return this;
        }

        public final b n(int i4) {
            this.f6097i = i4;
            return this;
        }

        public final void o(String str) {
            e3.f.e(str, "<set-?>");
            this.f6092d = str;
        }

        public final void p(b4.e eVar) {
            e3.f.e(eVar, "<set-?>");
            this.f6094f = eVar;
        }

        public final void q(Socket socket) {
            e3.f.e(socket, "<set-?>");
            this.f6091c = socket;
        }

        public final void r(b4.f fVar) {
            e3.f.e(fVar, "<set-?>");
            this.f6093e = fVar;
        }

        public final b s(Socket socket, String str, b4.f fVar, b4.e eVar) {
            StringBuilder sb;
            e3.f.e(socket, "socket");
            e3.f.e(str, "peerName");
            e3.f.e(fVar, "source");
            e3.f.e(eVar, "sink");
            q(socket);
            if (this.f6089a) {
                sb = new StringBuilder();
                sb.append(s.f5214f);
                sb.append(' ');
            } else {
                sb = new StringBuilder();
                sb.append("MockWebServer ");
            }
            sb.append(str);
            o(sb.toString());
            r(fVar);
            p(eVar);
            return this;
        }
    }

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(e3.d dVar) {
            this();
        }

        public final n a() {
            return g.E;
        }
    }

    public static abstract class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f6099a = new b(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f6100b = new a();

        public static final class a extends d {
            a() {
            }

            @Override // t3.g.d
            public void b(t3.j jVar) {
                e3.f.e(jVar, "stream");
                jVar.e(t3.b.REFUSED_STREAM, null);
            }
        }

        public static final class b {
            private b() {
            }

            public /* synthetic */ b(e3.d dVar) {
                this();
            }
        }

        public void a(g gVar, n nVar) {
            e3.f.e(gVar, "connection");
            e3.f.e(nVar, "settings");
        }

        public abstract void b(t3.j jVar);
    }

    public final class e implements t3.i.c, d3.a<u2.l> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final t3.i f6101b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g f6102c;

        static final class a extends e3.g implements d3.a<u2.l> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ g f6103c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ e3.k<n> f6104d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(g gVar, e3.k<n> kVar) {
                super(0);
                this.f6103c = gVar;
                this.f6104d = kVar;
            }

            public final void c() {
                this.f6103c.f0().a(this.f6103c, this.f6104d.f3630b);
            }

            @Override // d3.a
            public /* bridge */ /* synthetic */ u2.l d() {
                c();
                return u2.l.f6223a;
            }
        }

        static final class b extends e3.g implements d3.a<u2.l> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ g f6105c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ t3.j f6106d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(g gVar, t3.j jVar) {
                super(0);
                this.f6105c = gVar;
                this.f6106d = jVar;
            }

            public final void c() {
                try {
                    this.f6105c.f0().b(this.f6106d);
                } catch (IOException e4) {
                    w3.h.f6456a.g().j("Http2Connection.Listener failure for " + this.f6105c.c0(), 4, e4);
                    try {
                        this.f6106d.e(t3.b.PROTOCOL_ERROR, e4);
                    } catch (IOException unused) {
                    }
                }
            }

            @Override // d3.a
            public /* bridge */ /* synthetic */ u2.l d() {
                c();
                return u2.l.f6223a;
            }
        }

        static final class c extends e3.g implements d3.a<u2.l> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ g f6107c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ int f6108d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ int f6109e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(g gVar, int i4, int i5) {
                super(0);
                this.f6107c = gVar;
                this.f6108d = i4;
                this.f6109e = i5;
            }

            public final void c() {
                this.f6107c.F0(true, this.f6108d, this.f6109e);
            }

            @Override // d3.a
            public /* bridge */ /* synthetic */ u2.l d() {
                c();
                return u2.l.f6223a;
            }
        }

        static final class d extends e3.g implements d3.a<u2.l> {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ boolean f6111d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ n f6112e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d(boolean z4, n nVar) {
                super(0);
                this.f6111d = z4;
                this.f6112e = nVar;
            }

            public final void c() {
                e.this.l(this.f6111d, this.f6112e);
            }

            @Override // d3.a
            public /* bridge */ /* synthetic */ u2.l d() {
                c();
                return u2.l.f6223a;
            }
        }

        public e(g gVar, t3.i iVar) {
            e3.f.e(iVar, "reader");
            this.f6102c = gVar;
            this.f6101b = iVar;
        }

        @Override // t3.i.c
        public void a(int i4, t3.b bVar, b4.g gVar) {
            int i5;
            Object[] array;
            e3.f.e(bVar, "errorCode");
            e3.f.e(gVar, "debugData");
            gVar.y();
            g gVar2 = this.f6102c;
            synchronized (gVar2) {
                array = gVar2.k0().values().toArray(new t3.j[0]);
                gVar2.f6068h = true;
                u2.l lVar = u2.l.f6223a;
            }
            for (t3.j jVar : (t3.j[]) array) {
                if (jVar.l() > i4 && jVar.u()) {
                    jVar.z(t3.b.REFUSED_STREAM);
                    this.f6102c.v0(jVar.l());
                }
            }
        }

        @Override // t3.i.c
        public void b(boolean z4, int i4, int i5, List<t3.d> list) {
            e3.f.e(list, "headerBlock");
            if (this.f6102c.u0(i4)) {
                this.f6102c.r0(i4, list, z4);
                return;
            }
            g gVar = this.f6102c;
            synchronized (gVar) {
                t3.j jVarJ0 = gVar.j0(i4);
                if (jVarJ0 != null) {
                    u2.l lVar = u2.l.f6223a;
                    jVarJ0.y(s.q(list), z4);
                    return;
                }
                if (gVar.f6068h) {
                    return;
                }
                if (i4 <= gVar.e0()) {
                    return;
                }
                if (i4 % 2 == gVar.g0() % 2) {
                    return;
                }
                t3.j jVar = new t3.j(i4, gVar, false, z4, s.q(list));
                gVar.x0(i4);
                gVar.k0().put(Integer.valueOf(i4), jVar);
                p3.c.d(gVar.f6069i.k(), gVar.c0() + '[' + i4 + "] onStream", 0L, false, new b(gVar, jVar), 6, null);
            }
        }

        @Override // t3.i.c
        public void c(boolean z4, int i4, b4.f fVar, int i5) {
            e3.f.e(fVar, "source");
            if (this.f6102c.u0(i4)) {
                this.f6102c.q0(i4, fVar, i5, z4);
                return;
            }
            t3.j jVarJ0 = this.f6102c.j0(i4);
            if (jVarJ0 == null) {
                this.f6102c.H0(i4, t3.b.PROTOCOL_ERROR);
                long j4 = i5;
                this.f6102c.C0(j4);
                fVar.o(j4);
                return;
            }
            jVarJ0.x(fVar, i5);
            if (z4) {
                jVarJ0.y(s.f5209a, true);
            }
        }

        @Override // d3.a
        public /* bridge */ /* synthetic */ u2.l d() throws Throwable {
            m();
            return u2.l.f6223a;
        }

        @Override // t3.i.c
        public void e(int i4, t3.b bVar) {
            e3.f.e(bVar, "errorCode");
            if (this.f6102c.u0(i4)) {
                this.f6102c.t0(i4, bVar);
                return;
            }
            t3.j jVarV0 = this.f6102c.v0(i4);
            if (jVarV0 != null) {
                jVarV0.z(bVar);
            }
        }

        @Override // t3.i.c
        public void f() {
        }

        @Override // t3.i.c
        public void g(int i4, long j4) {
            Object obj;
            if (i4 == 0) {
                g gVar = this.f6102c;
                synchronized (gVar) {
                    gVar.f6085y = gVar.l0() + j4;
                    e3.f.c(gVar, "null cannot be cast to non-null type java.lang.Object");
                    gVar.notifyAll();
                    u2.l lVar = u2.l.f6223a;
                    obj = gVar;
                }
            } else {
                t3.j jVarJ0 = this.f6102c.j0(i4);
                if (jVarJ0 == null) {
                    return;
                }
                synchronized (jVarJ0) {
                    jVarJ0.b(j4);
                    u2.l lVar2 = u2.l.f6223a;
                    obj = jVarJ0;
                }
            }
        }

        @Override // t3.i.c
        public void h(int i4, int i5, List<t3.d> list) {
            e3.f.e(list, "requestHeaders");
            this.f6102c.s0(i5, list);
        }

        @Override // t3.i.c
        public void i(boolean z4, int i4, int i5) {
            if (!z4) {
                p3.c.d(this.f6102c.f6070j, this.f6102c.c0() + " ping", 0L, false, new c(this.f6102c, i4, i5), 6, null);
                return;
            }
            g gVar = this.f6102c;
            synchronized (gVar) {
                try {
                    if (i4 == 1) {
                        gVar.f6075o++;
                    } else if (i4 != 2) {
                        if (i4 == 3) {
                            gVar.f6078r++;
                            e3.f.c(gVar, "null cannot be cast to non-null type java.lang.Object");
                            gVar.notifyAll();
                        }
                        u2.l lVar = u2.l.f6223a;
                    } else {
                        gVar.f6077q++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // t3.i.c
        public void j(int i4, int i5, int i6, boolean z4) {
        }

        @Override // t3.i.c
        public void k(boolean z4, n nVar) {
            e3.f.e(nVar, "settings");
            p3.c.d(this.f6102c.f6070j, this.f6102c.c0() + " applyAndAckSettings", 0L, false, new d(z4, nVar), 6, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v25 */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v4, types: [T, t3.n] */
        public final void l(boolean z4, n nVar) {
            ?? r4;
            long jC;
            int i4;
            t3.j[] jVarArr;
            n nVar2 = nVar;
            e3.f.e(nVar2, "settings");
            e3.k kVar = new e3.k();
            t3.k kVarM0 = this.f6102c.m0();
            g gVar = this.f6102c;
            synchronized (kVarM0) {
                synchronized (gVar) {
                    n nVarI0 = gVar.i0();
                    if (z4) {
                        r4 = nVar2;
                    } else {
                        n nVar3 = new n();
                        nVar3.g(nVarI0);
                        nVar3.g(nVar2);
                        r4 = nVar3;
                    }
                    kVar.f3630b = r4;
                    jC = ((long) r4.c()) - ((long) nVarI0.c());
                    jVarArr = (jC == 0 || gVar.k0().isEmpty()) ? null : (t3.j[]) gVar.k0().values().toArray(new t3.j[0]);
                    gVar.y0((n) kVar.f3630b);
                    p3.c.d(gVar.f6072l, gVar.c0() + " onSettings", 0L, false, new a(gVar, kVar), 6, null);
                    u2.l lVar = u2.l.f6223a;
                }
                try {
                    gVar.m0().i((n) kVar.f3630b);
                } catch (IOException e4) {
                    gVar.a0(e4);
                }
                u2.l lVar2 = u2.l.f6223a;
            }
            if (jVarArr != null) {
                for (t3.j jVar : jVarArr) {
                    synchronized (jVar) {
                        jVar.b(jC);
                        u2.l lVar3 = u2.l.f6223a;
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [t3.b] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Closeable, t3.i] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public void m() throws Throwable {
            t3.b bVar;
            t3.b bVar2 = t3.b.INTERNAL_ERROR;
            IOException e4 = null;
            try {
                try {
                    this.f6101b.J(this);
                    while (this.f6101b.I(false, this)) {
                    }
                    t3.b bVar3 = t3.b.NO_ERROR;
                    try {
                        this.f6102c.Z(bVar3, t3.b.CANCEL, null);
                        bVar = bVar3;
                    } catch (IOException e5) {
                        e4 = e5;
                        t3.b bVar4 = t3.b.PROTOCOL_ERROR;
                        g gVar = this.f6102c;
                        gVar.Z(bVar4, bVar4, e4);
                        bVar = gVar;
                    }
                } catch (Throwable th) {
                    th = th;
                    this.f6102c.Z(bVar, bVar2, e4);
                    p.f(this.f6101b);
                    throw th;
                }
            } catch (IOException e6) {
                e4 = e6;
            } catch (Throwable th2) {
                th = th2;
                bVar = bVar2;
                this.f6102c.Z(bVar, bVar2, e4);
                p.f(this.f6101b);
                throw th;
            }
            bVar2 = this.f6101b;
            p.f(bVar2);
        }
    }

    static final class f extends e3.g implements d3.a<u2.l> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f6114d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b4.d f6115e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f6116f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f6117g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(int i4, b4.d dVar, int i5, boolean z4) {
            super(0);
            this.f6114d = i4;
            this.f6115e = dVar;
            this.f6116f = i5;
            this.f6117g = z4;
        }

        public final void c() {
            g gVar = g.this;
            int i4 = this.f6114d;
            b4.d dVar = this.f6115e;
            int i5 = this.f6116f;
            boolean z4 = this.f6117g;
            try {
                boolean zD = gVar.f6073m.d(i4, dVar, i5, z4);
                if (zD) {
                    gVar.m0().R(i4, t3.b.CANCEL);
                }
                if (zD || z4) {
                    synchronized (gVar) {
                        gVar.C.remove(Integer.valueOf(i4));
                    }
                }
            } catch (IOException unused) {
            }
        }

        @Override // d3.a
        public /* bridge */ /* synthetic */ u2.l d() {
            c();
            return u2.l.f6223a;
        }
    }

    /* JADX INFO: renamed from: t3.g$g, reason: collision with other inner class name */
    static final class C0079g extends e3.g implements d3.a<u2.l> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f6119d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ List<t3.d> f6120e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f6121f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0079g(int i4, List<t3.d> list, boolean z4) {
            super(0);
            this.f6119d = i4;
            this.f6120e = list;
            this.f6121f = z4;
        }

        public final void c() {
            boolean zB = g.this.f6073m.b(this.f6119d, this.f6120e, this.f6121f);
            g gVar = g.this;
            int i4 = this.f6119d;
            boolean z4 = this.f6121f;
            if (zB) {
                try {
                    gVar.m0().R(i4, t3.b.CANCEL);
                } catch (IOException unused) {
                    return;
                }
            }
            if (zB || z4) {
                synchronized (gVar) {
                    gVar.C.remove(Integer.valueOf(i4));
                }
            }
        }

        @Override // d3.a
        public /* bridge */ /* synthetic */ u2.l d() {
            c();
            return u2.l.f6223a;
        }
    }

    static final class h extends e3.g implements d3.a<u2.l> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f6123d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ List<t3.d> f6124e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(int i4, List<t3.d> list) {
            super(0);
            this.f6123d = i4;
            this.f6124e = list;
        }

        public final void c() {
            boolean zA = g.this.f6073m.a(this.f6123d, this.f6124e);
            g gVar = g.this;
            int i4 = this.f6123d;
            if (zA) {
                try {
                    gVar.m0().R(i4, t3.b.CANCEL);
                    synchronized (gVar) {
                        gVar.C.remove(Integer.valueOf(i4));
                    }
                } catch (IOException unused) {
                }
            }
        }

        @Override // d3.a
        public /* bridge */ /* synthetic */ u2.l d() {
            c();
            return u2.l.f6223a;
        }
    }

    static final class i extends e3.g implements d3.a<u2.l> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f6126d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ t3.b f6127e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(int i4, t3.b bVar) {
            super(0);
            this.f6126d = i4;
            this.f6127e = bVar;
        }

        public final void c() {
            g.this.f6073m.c(this.f6126d, this.f6127e);
            g gVar = g.this;
            int i4 = this.f6126d;
            synchronized (gVar) {
                gVar.C.remove(Integer.valueOf(i4));
                u2.l lVar = u2.l.f6223a;
            }
        }

        @Override // d3.a
        public /* bridge */ /* synthetic */ u2.l d() {
            c();
            return u2.l.f6223a;
        }
    }

    static final class j extends e3.g implements d3.a<u2.l> {
        j() {
            super(0);
        }

        public final void c() {
            g.this.F0(false, 2, 0);
        }

        @Override // d3.a
        public /* bridge */ /* synthetic */ u2.l d() {
            c();
            return u2.l.f6223a;
        }
    }

    static final class k extends e3.g implements d3.a<u2.l> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f6130d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ t3.b f6131e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(int i4, t3.b bVar) {
            super(0);
            this.f6130d = i4;
            this.f6131e = bVar;
        }

        public final void c() {
            try {
                g.this.G0(this.f6130d, this.f6131e);
            } catch (IOException e4) {
                g.this.a0(e4);
            }
        }

        @Override // d3.a
        public /* bridge */ /* synthetic */ u2.l d() {
            c();
            return u2.l.f6223a;
        }
    }

    static final class l extends e3.g implements d3.a<u2.l> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f6133d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f6134e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(int i4, long j4) {
            super(0);
            this.f6133d = i4;
            this.f6134e = j4;
        }

        public final void c() {
            try {
                g.this.m0().T(this.f6133d, this.f6134e);
            } catch (IOException e4) {
                g.this.a0(e4);
            }
        }

        @Override // d3.a
        public /* bridge */ /* synthetic */ u2.l d() {
            c();
            return u2.l.f6223a;
        }
    }

    static {
        n nVar = new n();
        nVar.h(7, 65535);
        nVar.h(5, 16384);
        E = nVar;
    }

    public g(b bVar) {
        e3.f.e(bVar, "builder");
        boolean zC = bVar.c();
        this.f6062b = zC;
        this.f6063c = bVar.f();
        this.f6064d = new LinkedHashMap();
        String strD = bVar.d();
        this.f6065e = strD;
        this.f6067g = bVar.c() ? 3 : 2;
        p3.d dVarL = bVar.l();
        this.f6069i = dVarL;
        p3.c cVarK = dVarL.k();
        this.f6070j = cVarK;
        this.f6071k = dVarL.k();
        this.f6072l = dVarL.k();
        this.f6073m = bVar.h();
        this.f6080t = bVar.e();
        n nVar = new n();
        if (bVar.c()) {
            nVar.h(7, 16777216);
        }
        this.f6081u = nVar;
        this.f6082v = E;
        this.f6083w = new u3.a(0);
        this.f6085y = this.f6082v.c();
        this.f6086z = bVar.j();
        this.A = new t3.k(bVar.i(), zC);
        this.B = new e(this, new t3.i(bVar.k(), zC));
        this.C = new LinkedHashSet();
        if (bVar.g() != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(bVar.g());
            cVarK.k(strD + " ping", nanos, new a(nanos));
        }
    }

    public static /* synthetic */ void B0(g gVar, boolean z4, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            z4 = true;
        }
        gVar.A0(z4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a0(IOException iOException) {
        t3.b bVar = t3.b.PROTOCOL_ERROR;
        Z(bVar, bVar, iOException);
    }

    private final t3.j o0(int i4, List<t3.d> list, boolean z4) {
        int i5;
        t3.j jVar;
        boolean z5;
        boolean z6 = !z4;
        synchronized (this.A) {
            synchronized (this) {
                if (this.f6067g > 1073741823) {
                    z0(t3.b.REFUSED_STREAM);
                }
                if (this.f6068h) {
                    throw new t3.a();
                }
                i5 = this.f6067g;
                this.f6067g = i5 + 2;
                jVar = new t3.j(i5, this, z6, false, null);
                z5 = !z4 || this.f6084x >= this.f6085y || jVar.s() >= jVar.r();
                if (jVar.v()) {
                    this.f6064d.put(Integer.valueOf(i5), jVar);
                }
                u2.l lVar = u2.l.f6223a;
            }
            if (i4 == 0) {
                this.A.N(z6, i5, list);
            } else {
                if (!(true ^ this.f6062b)) {
                    throw new IllegalArgumentException("client streams shouldn't have associated stream IDs".toString());
                }
                this.A.Q(i4, i5, list);
            }
        }
        if (z5) {
            this.A.flush();
        }
        return jVar;
    }

    public final void A0(boolean z4) {
        if (z4) {
            this.A.I();
            this.A.S(this.f6081u);
            int iC = this.f6081u.c();
            if (iC != 65535) {
                this.A.T(0, iC - 65535);
            }
        }
        p3.c.d(this.f6069i.k(), this.f6065e, 0L, false, this.B, 6, null);
    }

    public final synchronized void C0(long j4) {
        u3.a.c(this.f6083w, j4, 0L, 2, null);
        long jA = this.f6083w.a();
        if (jA >= this.f6081u.c() / 2) {
            I0(0, jA);
            u3.a.c(this.f6083w, 0L, jA, 1, null);
        }
        this.f6080t.b(this.f6083w);
    }

    public final void D0(int i4, boolean z4, b4.d dVar, long j4) {
        long j5;
        long j6;
        int iMin;
        long j7;
        if (j4 == 0) {
            this.A.J(z4, i4, dVar, 0);
            return;
        }
        while (j4 > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        j5 = this.f6084x;
                        j6 = this.f6085y;
                        if (j5 >= j6) {
                            if (!this.f6064d.containsKey(Integer.valueOf(i4))) {
                                throw new IOException("stream closed");
                            }
                            e3.f.c(this, "null cannot be cast to non-null type java.lang.Object");
                            wait();
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                }
                iMin = Math.min((int) Math.min(j4, j6 - j5), this.A.O());
                j7 = iMin;
                this.f6084x += j7;
                u2.l lVar = u2.l.f6223a;
            }
            j4 -= j7;
            this.A.J(z4 && j4 == 0, i4, dVar, iMin);
        }
    }

    public final void E0(int i4, boolean z4, List<t3.d> list) {
        e3.f.e(list, "alternating");
        this.A.N(z4, i4, list);
    }

    public final void F0(boolean z4, int i4, int i5) {
        try {
            this.A.P(z4, i4, i5);
        } catch (IOException e4) {
            a0(e4);
        }
    }

    public final void G0(int i4, t3.b bVar) {
        e3.f.e(bVar, "statusCode");
        this.A.R(i4, bVar);
    }

    public final void H0(int i4, t3.b bVar) {
        e3.f.e(bVar, "errorCode");
        p3.c.d(this.f6070j, this.f6065e + '[' + i4 + "] writeSynReset", 0L, false, new k(i4, bVar), 6, null);
    }

    public final void I0(int i4, long j4) {
        p3.c.d(this.f6070j, this.f6065e + '[' + i4 + "] windowUpdate", 0L, false, new l(i4, j4), 6, null);
    }

    public final void Z(t3.b bVar, t3.b bVar2, IOException iOException) {
        int i4;
        e3.f.e(bVar, "connectionCode");
        e3.f.e(bVar2, "streamCode");
        if (s.f5213e && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        try {
            z0(bVar);
        } catch (IOException unused) {
        }
        Object[] array = null;
        synchronized (this) {
            if (!this.f6064d.isEmpty()) {
                array = this.f6064d.values().toArray(new t3.j[0]);
                this.f6064d.clear();
            }
            u2.l lVar = u2.l.f6223a;
        }
        t3.j[] jVarArr = (t3.j[]) array;
        if (jVarArr != null) {
            for (t3.j jVar : jVarArr) {
                try {
                    jVar.e(bVar2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.A.close();
        } catch (IOException unused3) {
        }
        try {
            this.f6086z.close();
        } catch (IOException unused4) {
        }
        this.f6070j.q();
        this.f6071k.q();
        this.f6072l.q();
    }

    public final boolean b0() {
        return this.f6062b;
    }

    public final String c0() {
        return this.f6065e;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Z(t3.b.NO_ERROR, t3.b.CANCEL, null);
    }

    public final t3.c d0() {
        return this.f6080t;
    }

    public final int e0() {
        return this.f6066f;
    }

    public final d f0() {
        return this.f6063c;
    }

    public final void flush() {
        this.A.flush();
    }

    public final int g0() {
        return this.f6067g;
    }

    public final n h0() {
        return this.f6081u;
    }

    public final n i0() {
        return this.f6082v;
    }

    public final synchronized t3.j j0(int i4) {
        return this.f6064d.get(Integer.valueOf(i4));
    }

    public final Map<Integer, t3.j> k0() {
        return this.f6064d;
    }

    public final long l0() {
        return this.f6085y;
    }

    public final t3.k m0() {
        return this.A;
    }

    public final synchronized boolean n0(long j4) {
        if (this.f6068h) {
            return false;
        }
        return this.f6077q >= this.f6076p || j4 < this.f6079s;
    }

    public final t3.j p0(List<t3.d> list, boolean z4) {
        e3.f.e(list, "requestHeaders");
        return o0(0, list, z4);
    }

    public final void q0(int i4, b4.f fVar, int i5, boolean z4) {
        e3.f.e(fVar, "source");
        b4.d dVar = new b4.d();
        long j4 = i5;
        fVar.w(j4);
        fVar.u(dVar, j4);
        p3.c.d(this.f6071k, this.f6065e + '[' + i4 + "] onData", 0L, false, new f(i4, dVar, i5, z4), 6, null);
    }

    public final void r0(int i4, List<t3.d> list, boolean z4) {
        e3.f.e(list, "requestHeaders");
        p3.c.d(this.f6071k, this.f6065e + '[' + i4 + "] onHeaders", 0L, false, new C0079g(i4, list, z4), 6, null);
    }

    public final void s0(int i4, List<t3.d> list) {
        e3.f.e(list, "requestHeaders");
        synchronized (this) {
            if (this.C.contains(Integer.valueOf(i4))) {
                H0(i4, t3.b.PROTOCOL_ERROR);
                return;
            }
            this.C.add(Integer.valueOf(i4));
            p3.c.d(this.f6071k, this.f6065e + '[' + i4 + "] onRequest", 0L, false, new h(i4, list), 6, null);
        }
    }

    public final void t0(int i4, t3.b bVar) {
        e3.f.e(bVar, "errorCode");
        p3.c.d(this.f6071k, this.f6065e + '[' + i4 + "] onReset", 0L, false, new i(i4, bVar), 6, null);
    }

    public final boolean u0(int i4) {
        return i4 != 0 && (i4 & 1) == 0;
    }

    public final synchronized t3.j v0(int i4) {
        t3.j jVarRemove;
        jVarRemove = this.f6064d.remove(Integer.valueOf(i4));
        e3.f.c(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return jVarRemove;
    }

    public final void w0() {
        synchronized (this) {
            long j4 = this.f6077q;
            long j5 = this.f6076p;
            if (j4 < j5) {
                return;
            }
            this.f6076p = j5 + 1;
            this.f6079s = System.nanoTime() + ((long) 1000000000);
            u2.l lVar = u2.l.f6223a;
            p3.c.d(this.f6070j, this.f6065e + " ping", 0L, false, new j(), 6, null);
        }
    }

    public final void x0(int i4) {
        this.f6066f = i4;
    }

    public final void y0(n nVar) {
        e3.f.e(nVar, "<set-?>");
        this.f6082v = nVar;
    }

    public final void z0(t3.b bVar) {
        e3.f.e(bVar, "statusCode");
        synchronized (this.A) {
            e3.i iVar = new e3.i();
            synchronized (this) {
                if (this.f6068h) {
                    return;
                }
                this.f6068h = true;
                int i4 = this.f6066f;
                iVar.f3628b = i4;
                u2.l lVar = u2.l.f6223a;
                this.A.M(i4, bVar, p.f5201a);
            }
        }
    }
}
