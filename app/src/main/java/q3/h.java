package q3;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import l3.a0;
import l3.c0;
import l3.s;
import l3.v;
import l3.y;
import v2.t;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class h implements l3.e, Cloneable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y f5674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a0 f5675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f5676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j f5677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final s f5678f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c f5679g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicBoolean f5680h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Object f5681i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private d f5682j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private i f5683k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f5684l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private q3.c f5685m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f5686n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f5687o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f5688p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private volatile boolean f5689q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private volatile q3.c f5690r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final CopyOnWriteArrayList<n.b> f5691s;

    public final class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final l3.f f5692b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile AtomicInteger f5693c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ h f5694d;

        public a(h hVar, l3.f fVar) {
            e3.f.e(fVar, "responseCallback");
            this.f5694d = hVar;
            this.f5692b = fVar;
            this.f5693c = new AtomicInteger(0);
        }

        public static /* synthetic */ void c(a aVar, RejectedExecutionException rejectedExecutionException, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                rejectedExecutionException = null;
            }
            aVar.b(rejectedExecutionException);
        }

        public final void a(ExecutorService executorService) {
            e3.f.e(executorService, "executorService");
            l3.q qVarK = this.f5694d.l().k();
            if (m3.s.f5213e && Thread.holdsLock(qVarK)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + qVarK);
            }
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e4) {
                    b(e4);
                    this.f5694d.l().k().e(this);
                }
            } catch (Throwable th) {
                this.f5694d.l().k().e(this);
                throw th;
            }
        }

        public final void b(RejectedExecutionException rejectedExecutionException) {
            InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
            interruptedIOException.initCause(rejectedExecutionException);
            this.f5694d.w(interruptedIOException);
            this.f5692b.b(this.f5694d, interruptedIOException);
        }

        public final h d() {
            return this.f5694d;
        }

        public final AtomicInteger e() {
            return this.f5693c;
        }

        public final String f() {
            return this.f5694d.q().i().j();
        }

        public final void g(a aVar) {
            e3.f.e(aVar, "other");
            this.f5693c = aVar.f5693c;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z4;
            Throwable th;
            IOException e4;
            l3.q qVarK;
            String str = "OkHttp " + this.f5694d.x();
            h hVar = this.f5694d;
            Thread threadCurrentThread = Thread.currentThread();
            String name = threadCurrentThread.getName();
            threadCurrentThread.setName(str);
            try {
                try {
                    hVar.f5679g.v();
                    try {
                        z4 = true;
                        try {
                            this.f5692b.a(hVar, hVar.s());
                            qVarK = hVar.l().k();
                        } catch (IOException e5) {
                            e4 = e5;
                            if (z4) {
                                w3.h.f6456a.g().j("Callback failure for " + hVar.C(), 4, e4);
                            } else {
                                this.f5692b.b(hVar, e4);
                            }
                            qVarK = hVar.l().k();
                        } catch (Throwable th2) {
                            th = th2;
                            hVar.f();
                            if (!z4) {
                                IOException iOException = new IOException("canceled due to " + th);
                                u2.b.a(iOException, th);
                                this.f5692b.b(hVar, iOException);
                            }
                            throw th;
                        }
                    } catch (IOException e6) {
                        z4 = false;
                        e4 = e6;
                    } catch (Throwable th3) {
                        z4 = false;
                        th = th3;
                    }
                    qVarK.e(this);
                    threadCurrentThread.setName(name);
                } catch (Throwable th4) {
                    hVar.l().k().e(this);
                    throw th4;
                }
            } catch (Throwable th5) {
                threadCurrentThread.setName(name);
                throw th5;
            }
        }
    }

    public static final class b extends WeakReference<h> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f5695a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(h hVar, Object obj) {
            super(hVar);
            e3.f.e(hVar, "referent");
            this.f5695a = obj;
        }

        public final Object a() {
            return this.f5695a;
        }
    }

    public static final class c extends b4.c {
        c() {
        }

        @Override // b4.c
        protected void B() {
            h.this.f();
        }
    }

    public h(y yVar, a0 a0Var, boolean z4) {
        e3.f.e(yVar, "client");
        e3.f.e(a0Var, "originalRequest");
        this.f5674b = yVar;
        this.f5675c = a0Var;
        this.f5676d = z4;
        this.f5677e = yVar.h().b();
        this.f5678f = yVar.m().a(this);
        c cVar = new c();
        cVar.g(yVar.e(), TimeUnit.MILLISECONDS);
        this.f5679g = cVar;
        this.f5680h = new AtomicBoolean();
        this.f5688p = true;
        this.f5691s = new CopyOnWriteArrayList<>();
    }

    private final <E extends IOException> E B(E e4) {
        if (this.f5684l || !this.f5679g.w()) {
            return e4;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (e4 != null) {
            interruptedIOException.initCause(e4);
        }
        return interruptedIOException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String C() {
        StringBuilder sb = new StringBuilder();
        sb.append(u() ? "canceled " : "");
        sb.append(this.f5676d ? "web socket" : "call");
        sb.append(" to ");
        sb.append(x());
        return sb.toString();
    }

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
    private final <E extends IOException> E d(E e4) {
        Socket socketY;
        boolean z4 = m3.s.f5213e;
        if (z4 && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        i iVar = this.f5683k;
        if (iVar != null) {
            if (z4 && Thread.holdsLock(iVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + iVar);
            }
            synchronized (iVar) {
                socketY = y();
            }
            if (this.f5683k == null) {
                if (socketY != null) {
                    m3.s.f(socketY);
                }
                this.f5678f.k(this, iVar);
                iVar.i().g(iVar, this);
                if (socketY != null) {
                    iVar.i().f(iVar);
                }
            } else {
                if (!(socketY == null)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
            }
        }
        E e5 = (E) B(e4);
        if (e4 != null) {
            s sVar = this.f5678f;
            e3.f.b(e5);
            sVar.d(this, e5);
        } else {
            this.f5678f.c(this);
        }
        return e5;
    }

    private final void e() {
        this.f5681i = w3.h.f6456a.g().h("response.body().close()");
        this.f5678f.e(this);
    }

    private final l3.a h(v vVar) {
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifierS;
        l3.g gVarF;
        if (vVar.k()) {
            SSLSocketFactory sSLSocketFactoryE = this.f5674b.E();
            hostnameVerifierS = this.f5674b.s();
            sSLSocketFactory = sSLSocketFactoryE;
            gVarF = this.f5674b.f();
        } else {
            sSLSocketFactory = null;
            hostnameVerifierS = null;
            gVarF = null;
        }
        return new l3.a(vVar.j(), vVar.o(), this.f5674b.l(), this.f5674b.D(), sSLSocketFactory, hostnameVerifierS, gVarF, this.f5674b.z(), this.f5674b.y(), this.f5674b.x(), this.f5674b.i(), this.f5674b.A());
    }

    public final void A() {
        if (!(!this.f5684l)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.f5684l = true;
        this.f5679g.w();
    }

    public final void c(i iVar) {
        e3.f.e(iVar, "connection");
        if (!m3.s.f5213e || Thread.holdsLock(iVar)) {
            if (!(this.f5683k == null)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            this.f5683k = iVar;
            iVar.f().add(new b(this, this.f5681i));
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + iVar);
    }

    public void f() {
        if (this.f5689q) {
            return;
        }
        this.f5689q = true;
        q3.c cVar = this.f5690r;
        if (cVar != null) {
            cVar.b();
        }
        Iterator<n.b> it = this.f5691s.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
        this.f5678f.f(this);
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public l3.e clone() {
        return new h(this.f5674b, this.f5675c, this.f5676d);
    }

    @Override // l3.e
    public void i(l3.f fVar) {
        e3.f.e(fVar, "responseCallback");
        if (!this.f5680h.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed".toString());
        }
        e();
        this.f5674b.k().a(new a(this, fVar));
    }

    public final void j(a0 a0Var, boolean z4, r3.g gVar) {
        e3.f.e(a0Var, "request");
        e3.f.e(gVar, "chain");
        if (!(this.f5685m == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        synchronized (this) {
            if (!(!this.f5687o)) {
                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()".toString());
            }
            if (!(!this.f5686n)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            u2.l lVar = u2.l.f6223a;
        }
        if (z4) {
            k kVar = new k(this.f5674b, h(a0Var.i()), this, gVar, this.f5677e.d());
            this.f5682j = this.f5674b.n() ? new f(kVar, this.f5674b.r()) : new p(kVar);
        }
    }

    public final void k(boolean z4) {
        q3.c cVar;
        synchronized (this) {
            if (!this.f5688p) {
                throw new IllegalStateException("released".toString());
            }
            u2.l lVar = u2.l.f6223a;
        }
        if (z4 && (cVar = this.f5690r) != null) {
            cVar.d();
        }
        this.f5685m = null;
    }

    public final y l() {
        return this.f5674b;
    }

    public final i m() {
        return this.f5683k;
    }

    public final s n() {
        return this.f5678f;
    }

    public final boolean o() {
        return this.f5676d;
    }

    public final q3.c p() {
        return this.f5685m;
    }

    public final a0 q() {
        return this.f5675c;
    }

    public final CopyOnWriteArrayList<n.b> r() {
        return this.f5691s;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00a1  */
    public final c0 s() throws Throwable {
        ArrayList arrayList = new ArrayList();
        t.u(arrayList, this.f5674b.t());
        arrayList.add(new r3.j(this.f5674b));
        arrayList.add(new r3.a(this.f5674b.j()));
        this.f5674b.d();
        arrayList.add(new o3.a(null));
        arrayList.add(q3.a.f5620a);
        if (!this.f5676d) {
            t.u(arrayList, this.f5674b.u());
        }
        arrayList.add(new r3.b(this.f5676d));
        boolean z4 = false;
        try {
            c0 c0VarA = new r3.g(this, arrayList, 0, null, this.f5675c, this.f5674b.g(), this.f5674b.B(), this.f5674b.G()).a(this.f5675c);
            if (u()) {
                m3.p.f(c0VarA);
                throw new IOException("Canceled");
            }
            w(null);
            return c0VarA;
        } catch (IOException e4) {
            try {
                IOException iOExceptionW = w(e4);
                e3.f.c(iOExceptionW, "null cannot be cast to non-null type kotlin.Throwable");
                throw iOExceptionW;
            } catch (Throwable th) {
                th = th;
                z4 = true;
                if (!z4) {
                    w(null);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            if (!z4) {
                w(null);
            }
            throw th;
        }
    }

    public final q3.c t(r3.g gVar) throws IOException {
        e3.f.e(gVar, "chain");
        synchronized (this) {
            if (!this.f5688p) {
                throw new IllegalStateException("released".toString());
            }
            if (!(!this.f5687o)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (!(!this.f5686n)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            u2.l lVar = u2.l.f6223a;
        }
        d dVar = this.f5682j;
        e3.f.b(dVar);
        q3.c cVar = new q3.c(this, this.f5678f, dVar, dVar.a().r(this.f5674b, gVar));
        this.f5685m = cVar;
        this.f5690r = cVar;
        synchronized (this) {
            this.f5686n = true;
            this.f5687o = true;
        }
        if (this.f5689q) {
            throw new IOException("Canceled");
        }
        return cVar;
    }

    public boolean u() {
        return this.f5689q;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0024 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0026 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:8:0x0013, B:17:0x0026, B:19:0x002a, B:20:0x002c, B:22:0x0031, B:27:0x003c, B:29:0x0040, B:34:0x004b, B:14:0x0020), top: B:46:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x002a A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:8:0x0013, B:17:0x0026, B:19:0x002a, B:20:0x002c, B:22:0x0031, B:27:0x003c, B:29:0x0040, B:34:0x004b, B:14:0x0020), top: B:46:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0039  */
    public final <E extends IOException> E v(q3.c cVar, boolean z4, boolean z5, E e4) {
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        e3.f.e(cVar, "exchange");
        if (!e3.f.a(cVar, this.f5690r)) {
            return e4;
        }
        synchronized (this) {
            z6 = false;
            if (z4) {
                try {
                    if (this.f5686n) {
                        if (z4) {
                            this.f5686n = false;
                        }
                        if (z5) {
                            this.f5687o = false;
                        }
                        z8 = this.f5686n;
                        if (z8) {
                            z9 = false;
                        } else {
                            z9 = false;
                        }
                        if (!z8) {
                            z6 = true;
                        }
                        z7 = z6;
                        z6 = z9;
                    } else if (z5 || !this.f5687o) {
                        z7 = false;
                    } else {
                        if (z4) {
                            this.f5686n = false;
                        }
                        if (z5) {
                            this.f5687o = false;
                        }
                        z8 = this.f5686n;
                        if (z8 || this.f5687o) {
                            z9 = false;
                        } else {
                            z9 = true;
                        }
                        if (!z8 && !this.f5687o && !this.f5688p) {
                            z6 = true;
                        }
                        z7 = z6;
                        z6 = z9;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                if (z5) {
                }
                z7 = false;
            }
            u2.l lVar = u2.l.f6223a;
        }
        if (z6) {
            this.f5690r = null;
            i iVar = this.f5683k;
            if (iVar != null) {
                iVar.n();
            }
        }
        return z7 ? (E) d(e4) : e4;
    }

    public final IOException w(IOException iOException) {
        boolean z4;
        synchronized (this) {
            z4 = false;
            if (this.f5688p) {
                this.f5688p = false;
                if (!this.f5686n && !this.f5687o) {
                    z4 = true;
                }
            }
            u2.l lVar = u2.l.f6223a;
        }
        return z4 ? d(iOException) : iOException;
    }

    public final String x() {
        return this.f5675c.i().q();
    }

    public final Socket y() {
        i iVar = this.f5683k;
        e3.f.b(iVar);
        if (m3.s.f5213e && !Thread.holdsLock(iVar)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + iVar);
        }
        List<Reference<h>> listF = iVar.f();
        Iterator<Reference<h>> it = listF.iterator();
        int i4 = 0;
        while (true) {
            if (!it.hasNext()) {
                i4 = -1;
                break;
            }
            if (e3.f.a(it.next().get(), this)) {
                break;
            }
            i4++;
        }
        if (!(i4 != -1)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        listF.remove(i4);
        this.f5683k = null;
        if (listF.isEmpty()) {
            iVar.v(System.nanoTime());
            if (this.f5677e.c(iVar)) {
                return iVar.x();
            }
        }
        return null;
    }

    public final boolean z() {
        q3.c cVar = this.f5690r;
        if (cVar != null && cVar.k()) {
            d dVar = this.f5682j;
            e3.f.b(dVar);
            n nVarB = dVar.b();
            q3.c cVar2 = this.f5690r;
            if (nVarB.f(cVar2 != null ? cVar2.h() : null)) {
                return true;
            }
        }
        return false;
    }
}
