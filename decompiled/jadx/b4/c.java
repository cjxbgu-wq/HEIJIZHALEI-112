package b4;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class c extends h0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a f2307i = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ReentrantLock f2308j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Condition f2309k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f2310l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f2311m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static c f2312n;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2313f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c f2314g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f2315h;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(e3.d dVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:17:0x0051  */
        /* JADX WARN: Code duplicated, block: B:20:0x0063 A[LOOP:0: B:15:0x0048->B:20:0x0063, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:23:0x007a  */
        /* JADX WARN: Code duplicated, block: B:27:0x006a A[EDGE_INSN: B:27:0x006a->B:21:0x006a BREAK  A[LOOP:0: B:15:0x0048->B:20:0x0063], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:28:0x006a A[EDGE_INSN: B:28:0x006a->B:21:0x006a BREAK  A[LOOP:0: B:15:0x0048->B:20:0x0063], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:29:? A[RETURN, SYNTHETIC] */
        public final void f(c cVar, long j4, boolean z4) {
            long jC;
            long jY;
            c cVar2;
            c cVar3;
            if (c.f2312n == null) {
                c.f2312n = new c();
                new b().start();
            }
            long jNanoTime = System.nanoTime();
            if (j4 == 0 || !z4) {
                if (j4 == 0) {
                    if (!z4) {
                        throw new AssertionError();
                    }
                    jC = cVar.c();
                }
                cVar.f2315h = jC;
                jY = cVar.y(jNanoTime);
                cVar2 = c.f2312n;
                while (true) {
                    e3.f.b(cVar2);
                    if (cVar2.f2314g != null) {
                        break;
                    }
                    cVar3 = cVar2.f2314g;
                    e3.f.b(cVar3);
                    if (jY < cVar3.y(jNanoTime)) {
                        break;
                    } else {
                        cVar2 = cVar2.f2314g;
                    }
                }
                cVar.f2314g = cVar2.f2314g;
                cVar2.f2314g = cVar;
                if (cVar2 == c.f2312n) {
                    d().signal();
                }
            }
            j4 = Math.min(j4, cVar.c() - jNanoTime);
            jC = j4 + jNanoTime;
            cVar.f2315h = jC;
            jY = cVar.y(jNanoTime);
            cVar2 = c.f2312n;
            while (true) {
                e3.f.b(cVar2);
                if (cVar2.f2314g != null) {
                    break;
                    break;
                }
                cVar3 = cVar2.f2314g;
                e3.f.b(cVar3);
                if (jY < cVar3.y(jNanoTime)) {
                    break;
                    break;
                }
                cVar2 = cVar2.f2314g;
            }
            cVar.f2314g = cVar2.f2314g;
            cVar2.f2314g = cVar;
            if (cVar2 == c.f2312n) {
                d().signal();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void g(c cVar) {
            for (c cVar2 = c.f2312n; cVar2 != null; cVar2 = cVar2.f2314g) {
                if (cVar2.f2314g == cVar) {
                    cVar2.f2314g = cVar.f2314g;
                    cVar.f2314g = null;
                    return;
                }
            }
            throw new IllegalStateException("node was not found in the queue".toString());
        }

        public final c c() throws InterruptedException {
            c cVar = c.f2312n;
            e3.f.b(cVar);
            c cVar2 = cVar.f2314g;
            long jNanoTime = System.nanoTime();
            if (cVar2 == null) {
                d().await(c.f2310l, TimeUnit.MILLISECONDS);
                c cVar3 = c.f2312n;
                e3.f.b(cVar3);
                if (cVar3.f2314g != null || System.nanoTime() - jNanoTime < c.f2311m) {
                    return null;
                }
                return c.f2312n;
            }
            long jY = cVar2.y(jNanoTime);
            if (jY > 0) {
                d().await(jY, TimeUnit.NANOSECONDS);
                return null;
            }
            c cVar4 = c.f2312n;
            e3.f.b(cVar4);
            cVar4.f2314g = cVar2.f2314g;
            cVar2.f2314g = null;
            cVar2.f2313f = 2;
            return cVar2;
        }

        public final Condition d() {
            return c.f2309k;
        }

        public final ReentrantLock e() {
            return c.f2308j;
        }
    }

    private static final class b extends Thread {
        public b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    ReentrantLock reentrantLockE = c.f2307i.e();
                    reentrantLockE.lock();
                    try {
                        c cVarC = c.f2307i.c();
                        if (cVarC == c.f2312n) {
                            a unused = c.f2307i;
                            c.f2312n = null;
                            reentrantLockE.unlock();
                            return;
                        } else {
                            u2.l lVar = u2.l.f6223a;
                            reentrantLockE.unlock();
                            if (cVarC != null) {
                                cVarC.B();
                            }
                        }
                    } catch (Throwable th) {
                        reentrantLockE.unlock();
                        throw th;
                    }
                } catch (InterruptedException unused2) {
                    continue;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b4.c$c, reason: collision with other inner class name */
    public static final class C0020c implements e0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e0 f2317c;

        C0020c(e0 e0Var) {
            this.f2317c = e0Var;
        }

        @Override // b4.e0
        public void F(b4.d dVar, long j4) throws IOException {
            e3.f.e(dVar, "source");
            b4.b.b(dVar.c0(), 0L, j4);
            while (true) {
                long j5 = 0;
                if (j4 <= 0) {
                    return;
                }
                b0 b0Var = dVar.f2325b;
                while (true) {
                    e3.f.b(b0Var);
                    if (j5 >= 65536) {
                        break;
                    }
                    j5 += (long) (b0Var.f2302c - b0Var.f2301b);
                    if (j5 >= j4) {
                        j5 = j4;
                        break;
                    }
                    b0Var = b0Var.f2305f;
                }
                c cVar = c.this;
                e0 e0Var = this.f2317c;
                cVar.v();
                try {
                    try {
                        e0Var.F(dVar, j5);
                        u2.l lVar = u2.l.f6223a;
                        if (cVar.w()) {
                            throw cVar.p(null);
                        }
                        j4 -= j5;
                    } catch (IOException e4) {
                        if (!cVar.w()) {
                            throw e4;
                        }
                        throw cVar.p(e4);
                    }
                } catch (Throwable th) {
                    cVar.w();
                    throw th;
                }
            }
        }

        @Override // b4.e0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            c cVar = c.this;
            e0 e0Var = this.f2317c;
            cVar.v();
            try {
                try {
                    e0Var.close();
                    u2.l lVar = u2.l.f6223a;
                    if (cVar.w()) {
                        throw cVar.p(null);
                    }
                } catch (IOException e4) {
                    if (!cVar.w()) {
                        throw e4;
                    }
                    throw cVar.p(e4);
                }
            } catch (Throwable th) {
                cVar.w();
                throw th;
            }
        }

        @Override // b4.e0, java.io.Flushable
        public void flush() throws IOException {
            c cVar = c.this;
            e0 e0Var = this.f2317c;
            cVar.v();
            try {
                try {
                    e0Var.flush();
                    u2.l lVar = u2.l.f6223a;
                    if (cVar.w()) {
                        throw cVar.p(null);
                    }
                } catch (IOException e4) {
                    if (!cVar.w()) {
                        throw e4;
                    }
                    throw cVar.p(e4);
                }
            } catch (Throwable th) {
                cVar.w();
                throw th;
            }
        }

        @Override // b4.e0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public c b() {
            return c.this;
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f2317c + ')';
        }
    }

    public static final class d implements g0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g0 f2319c;

        d(g0 g0Var) {
            this.f2319c = g0Var;
        }

        @Override // b4.g0, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
        public void close() throws IOException {
            c cVar = c.this;
            g0 g0Var = this.f2319c;
            cVar.v();
            try {
                try {
                    g0Var.close();
                    u2.l lVar = u2.l.f6223a;
                    if (cVar.w()) {
                        throw cVar.p(null);
                    }
                } catch (IOException e4) {
                    if (!cVar.w()) {
                        throw e4;
                    }
                    throw cVar.p(e4);
                }
            } catch (Throwable th) {
                cVar.w();
                throw th;
            }
        }

        @Override // b4.g0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public c b() {
            return c.this;
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f2319c + ')';
        }

        @Override // b4.g0
        public long u(b4.d dVar, long j4) throws IOException {
            e3.f.e(dVar, "sink");
            c cVar = c.this;
            g0 g0Var = this.f2319c;
            cVar.v();
            try {
                try {
                    long jU = g0Var.u(dVar, j4);
                    if (cVar.w()) {
                        throw cVar.p(null);
                    }
                    return jU;
                } catch (IOException e4) {
                    if (cVar.w()) {
                        throw cVar.p(e4);
                    }
                    throw e4;
                }
            } catch (Throwable th) {
                cVar.w();
                throw th;
            }
        }
    }

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f2308j = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        e3.f.d(conditionNewCondition, "newCondition(...)");
        f2309k = conditionNewCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f2310l = millis;
        f2311m = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long y(long j4) {
        return this.f2315h - j4;
    }

    public final g0 A(g0 g0Var) {
        e3.f.e(g0Var, "source");
        return new d(g0Var);
    }

    protected void B() {
    }

    public final IOException p(IOException iOException) {
        return x(iOException);
    }

    public final void v() {
        long jH = h();
        boolean zE = e();
        if (jH != 0 || zE) {
            ReentrantLock reentrantLock = f2308j;
            reentrantLock.lock();
            try {
                if (!(this.f2313f == 0)) {
                    throw new IllegalStateException("Unbalanced enter/exit".toString());
                }
                this.f2313f = 1;
                f2307i.f(this, jH, zE);
                u2.l lVar = u2.l.f6223a;
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }

    public final boolean w() {
        ReentrantLock reentrantLock = f2308j;
        reentrantLock.lock();
        try {
            int i4 = this.f2313f;
            this.f2313f = 0;
            if (i4 != 1) {
                return i4 == 2;
            }
            f2307i.g(this);
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    protected IOException x(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public final e0 z(e0 e0Var) {
        e3.f.e(e0Var, "sink");
        return new C0020c(e0Var);
    }
}
