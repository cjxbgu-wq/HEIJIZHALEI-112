package p3;

import e3.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;
import m3.p;
import m3.s;
import u2.l;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f5488k = new b(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Logger f5489l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final d f5490m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f5491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Logger f5492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ReentrantLock f5493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Condition f5494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5495e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f5496f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f5497g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<p3.c> f5498h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<p3.c> f5499i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Runnable f5500j;

    public interface a {
        void a(d dVar, long j4);

        void b(d dVar, Runnable runnable);

        void c(d dVar);

        <T> BlockingQueue<T> d(BlockingQueue<T> blockingQueue);

        long e();
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(e3.d dVar) {
            this();
        }
    }

    public static final class c implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ThreadPoolExecutor f5501a;

        public c(ThreadFactory threadFactory) {
            f.e(threadFactory, "threadFactory");
            this.f5501a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
        }

        @Override // p3.d.a
        public void a(d dVar, long j4) throws InterruptedException {
            f.e(dVar, "taskRunner");
            ReentrantLock reentrantLockH = dVar.h();
            if (!s.f5213e || reentrantLockH.isHeldByCurrentThread()) {
                if (j4 > 0) {
                    dVar.g().awaitNanos(j4);
                }
            } else {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + reentrantLockH);
            }
        }

        @Override // p3.d.a
        public void b(d dVar, Runnable runnable) {
            f.e(dVar, "taskRunner");
            f.e(runnable, "runnable");
            this.f5501a.execute(runnable);
        }

        @Override // p3.d.a
        public void c(d dVar) {
            f.e(dVar, "taskRunner");
            dVar.g().signal();
        }

        @Override // p3.d.a
        public <T> BlockingQueue<T> d(BlockingQueue<T> blockingQueue) {
            f.e(blockingQueue, "queue");
            return blockingQueue;
        }

        @Override // p3.d.a
        public long e() {
            return System.nanoTime();
        }
    }

    /* JADX INFO: renamed from: p3.d$d, reason: collision with other inner class name */
    public static final class RunnableC0068d implements Runnable {
        RunnableC0068d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                ReentrantLock reentrantLockH = d.this.h();
                d dVar = d.this;
                reentrantLockH.lock();
                try {
                    p3.a aVarC = dVar.c();
                    reentrantLockH.unlock();
                    if (aVarC == null) {
                        return;
                    }
                    Logger loggerI = d.this.i();
                    p3.c cVarD = aVarC.d();
                    f.b(cVarD);
                    d dVar2 = d.this;
                    long jE = -1;
                    boolean zIsLoggable = loggerI.isLoggable(Level.FINE);
                    if (zIsLoggable) {
                        jE = cVarD.j().f().e();
                        p3.b.c(loggerI, aVarC, cVarD, "starting");
                    }
                    try {
                        dVar2.l(aVarC);
                        try {
                            l lVar = l.f6223a;
                            if (zIsLoggable) {
                                p3.b.c(loggerI, aVarC, cVarD, "finished run in " + p3.b.b(cVarD.j().f().e() - jE));
                            }
                        } catch (Throwable th) {
                            if (zIsLoggable) {
                                p3.b.c(loggerI, aVarC, cVarD, "failed a run in " + p3.b.b(cVarD.j().f().e() - jE));
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        ReentrantLock reentrantLockH2 = dVar2.h();
                        reentrantLockH2.lock();
                        try {
                            dVar2.f().b(dVar2, this);
                            l lVar2 = l.f6223a;
                            throw th2;
                        } finally {
                            reentrantLockH2.unlock();
                        }
                    }
                } catch (Throwable th3) {
                    reentrantLockH.unlock();
                    throw th3;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Logger logger = Logger.getLogger(d.class.getName());
        f.d(logger, "getLogger(...)");
        f5489l = logger;
        f5490m = new d(new c(s.n(s.f5214f + " TaskRunner", true)), 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0);
    }

    public d(a aVar, Logger logger) {
        f.e(aVar, "backend");
        f.e(logger, "logger");
        this.f5491a = aVar;
        this.f5492b = logger;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f5493c = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        f.d(conditionNewCondition, "newCondition(...)");
        this.f5494d = conditionNewCondition;
        this.f5495e = 10000;
        this.f5498h = new ArrayList();
        this.f5499i = new ArrayList();
        this.f5500j = new RunnableC0068d();
    }

    public /* synthetic */ d(a aVar, Logger logger, int i4, e3.d dVar) {
        this(aVar, (i4 & 2) != 0 ? f5489l : logger);
    }

    private final void b(p3.a aVar, long j4) {
        ReentrantLock reentrantLock = this.f5493c;
        if (s.f5213e && !reentrantLock.isHeldByCurrentThread()) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + reentrantLock);
        }
        p3.c cVarD = aVar.d();
        f.b(cVarD);
        if (!(cVarD.e() == aVar)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        boolean zF = cVarD.f();
        cVarD.p(false);
        cVarD.o(null);
        this.f5498h.remove(cVarD);
        if (j4 != -1 && !zF && !cVarD.i()) {
            cVarD.n(aVar, j4, true);
        }
        if (!cVarD.g().isEmpty()) {
            this.f5499i.add(cVarD);
        }
    }

    private final void d(p3.a aVar) {
        ReentrantLock reentrantLock = this.f5493c;
        if (s.f5213e && !reentrantLock.isHeldByCurrentThread()) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + reentrantLock);
        }
        aVar.g(-1L);
        p3.c cVarD = aVar.d();
        f.b(cVarD);
        cVarD.g().remove(aVar);
        this.f5499i.remove(cVarD);
        cVarD.o(aVar);
        this.f5498h.add(cVarD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(p3.a aVar) {
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(aVar.b());
        try {
            long jF = aVar.f();
            ReentrantLock reentrantLock = this.f5493c;
            reentrantLock.lock();
            try {
                b(aVar, jF);
                l lVar = l.f6223a;
                reentrantLock.unlock();
                threadCurrentThread.setName(name);
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            ReentrantLock reentrantLock2 = this.f5493c;
            reentrantLock2.lock();
            try {
                b(aVar, -1L);
                l lVar2 = l.f6223a;
                reentrantLock2.unlock();
                threadCurrentThread.setName(name);
                throw th2;
            } catch (Throwable th3) {
                reentrantLock2.unlock();
                throw th3;
            }
        }
    }

    public final p3.a c() {
        boolean z4;
        ReentrantLock reentrantLock = this.f5493c;
        if (s.f5213e && !reentrantLock.isHeldByCurrentThread()) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + reentrantLock);
        }
        while (!this.f5499i.isEmpty()) {
            long jE = this.f5491a.e();
            long jMin = Long.MAX_VALUE;
            Iterator<p3.c> it = this.f5499i.iterator();
            p3.a aVar = null;
            while (true) {
                if (!it.hasNext()) {
                    z4 = false;
                    break;
                }
                p3.a aVar2 = it.next().g().get(0);
                long jMax = Math.max(0L, aVar2.c() - jE);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (aVar != null) {
                        z4 = true;
                        break;
                    }
                    aVar = aVar2;
                }
            }
            if (aVar != null) {
                d(aVar);
                if (z4 || (!this.f5496f && (!this.f5499i.isEmpty()))) {
                    this.f5491a.b(this, this.f5500j);
                }
                return aVar;
            }
            if (this.f5496f) {
                if (jMin < this.f5497g - jE) {
                    this.f5491a.c(this);
                }
                return null;
            }
            this.f5496f = true;
            this.f5497g = jE + jMin;
            try {
                try {
                    this.f5491a.a(this, jMin);
                } catch (InterruptedException unused) {
                    e();
                }
                this.f5496f = false;
            } catch (Throwable th) {
                this.f5496f = false;
                throw th;
            }
        }
        return null;
    }

    public final void e() {
        ReentrantLock reentrantLock = this.f5493c;
        if (s.f5213e && !reentrantLock.isHeldByCurrentThread()) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + reentrantLock);
        }
        int size = this.f5498h.size();
        while (true) {
            size--;
            if (-1 >= size) {
                break;
            } else {
                this.f5498h.get(size).b();
            }
        }
        for (int size2 = this.f5499i.size() - 1; -1 < size2; size2--) {
            p3.c cVar = this.f5499i.get(size2);
            cVar.b();
            if (cVar.g().isEmpty()) {
                this.f5499i.remove(size2);
            }
        }
    }

    public final a f() {
        return this.f5491a;
    }

    public final Condition g() {
        return this.f5494d;
    }

    public final ReentrantLock h() {
        return this.f5493c;
    }

    public final Logger i() {
        return this.f5492b;
    }

    public final void j(p3.c cVar) {
        f.e(cVar, "taskQueue");
        ReentrantLock reentrantLock = this.f5493c;
        if (s.f5213e && !reentrantLock.isHeldByCurrentThread()) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + reentrantLock);
        }
        if (cVar.e() == null) {
            if (!cVar.g().isEmpty()) {
                p.a(this.f5499i, cVar);
            } else {
                this.f5499i.remove(cVar);
            }
        }
        if (this.f5496f) {
            this.f5491a.c(this);
        } else {
            this.f5491a.b(this, this.f5500j);
        }
    }

    public final p3.c k() {
        ReentrantLock reentrantLock = this.f5493c;
        reentrantLock.lock();
        try {
            int i4 = this.f5495e;
            this.f5495e = i4 + 1;
            reentrantLock.unlock();
            StringBuilder sb = new StringBuilder();
            sb.append('Q');
            sb.append(i4);
            return new p3.c(this, sb.toString());
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
