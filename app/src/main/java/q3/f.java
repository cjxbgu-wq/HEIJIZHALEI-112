package q3;

import java.io.IOException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;
import m3.s;

public final class f implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f5666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p3.d f5667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f5668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f5669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CopyOnWriteArrayList<n.b> f5670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final BlockingQueue<n.a> f5671f;

    public static final class a extends p3.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ n.b f5672e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ f f5673f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, n.b bVar, f fVar) {
            super(str, false, 2, null);
            this.f5672e = bVar;
            this.f5673f = fVar;
        }

        @Override // p3.a
        public long f() {
            n.a aVar;
            try {
                aVar = this.f5672e.d();
            } catch (Throwable th) {
                aVar = new n.a(this.f5672e, null, th, 2, null);
            }
            if (!this.f5673f.f5670e.contains(this.f5672e)) {
                return -1L;
            }
            try {
                this.f5673f.f5671f.put(aVar);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return -1L;
            }
            return -1L;
        }
    }

    public f(n nVar, p3.d dVar) {
        e3.f.e(nVar, "routePlanner");
        e3.f.e(dVar, "taskRunner");
        this.f5666a = nVar;
        this.f5667b = dVar;
        this.f5668c = TimeUnit.MILLISECONDS.toNanos(250L);
        this.f5669d = Long.MIN_VALUE;
        this.f5670e = new CopyOnWriteArrayList<>();
        this.f5671f = dVar.f().d(new LinkedBlockingDeque());
    }

    private final n.a e(long j4, TimeUnit timeUnit) {
        n.a aVarPoll;
        try {
            if (this.f5670e.isEmpty() || (aVarPoll = this.f5671f.poll(j4, timeUnit)) == null) {
                return null;
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return null;
        }
        this.f5670e.remove(aVarPoll.d());
        return aVarPoll;
    }

    private final void f() {
        for (n.b bVar : this.f5670e) {
            bVar.cancel();
            n.b bVarA = bVar.a();
            if (bVarA != null) {
                b().a().d(bVarA);
            }
        }
        this.f5670e.clear();
    }

    private final n.a g() {
        n.b eVar;
        if (n.d(b(), null, 1, null)) {
            try {
                eVar = b().b();
            } catch (Throwable th) {
                eVar = new e(th);
            }
            if (eVar.b()) {
                return new n.a(eVar, null, null, 6, null);
            }
            if (eVar instanceof e) {
                return ((e) eVar).g();
            }
            this.f5670e.add(eVar);
            p3.c.m(this.f5667b.k(), new a(s.f5214f + " connect " + b().e().l().q(), eVar, this), 0L, 2, null);
        }
        return null;
    }

    @Override // q3.d
    public i a() {
        n.a aVarG;
        long j4;
        IOException iOException = null;
        while (true) {
            try {
                if (!(!this.f5670e.isEmpty()) && !n.d(b(), null, 1, null)) {
                    f();
                    e3.f.b(iOException);
                    throw e3.Throwables.sneaky(iOException);
                }
                if (b().g()) {
                    throw e3.Throwables.sneaky(new IOException("Canceled"));
                }
                long jE = this.f5667b.f().e();
                long j5 = this.f5669d - jE;
                if (this.f5670e.isEmpty() || j5 <= 0) {
                    aVarG = g();
                    j4 = this.f5668c;
                    this.f5669d = jE + j4;
                } else {
                    j4 = j5;
                    aVarG = null;
                }
                if (aVarG != null || (aVarG = e(j4, TimeUnit.NANOSECONDS)) != null) {
                    if (aVarG.f()) {
                        f();
                        if (!aVarG.d().b()) {
                            aVarG = aVarG.d().e();
                        }
                        if (aVarG.f()) {
                            i iVarF = aVarG.d().f();
                            f();
                            return iVarF;
                        }
                    }
                    Throwable thE = aVarG.e();
                    if (thE != null) {
                        if (!(thE instanceof IOException)) {
                            throw e3.Throwables.sneaky(thE);
                        }
                        if (iOException == null) {
                            iOException = (IOException) thE;
                        } else {
                            u2.b.a(iOException, thE);
                        }
                    }
                    n.b bVarC = aVarG.c();
                    if (bVarC != null) {
                        b().a().c(bVarC);
                    }
                }
            } catch (Throwable th) {
                f();
                throw e3.Throwables.sneaky(th);
            }
        }
    }

    @Override // q3.d
    public n b() {
        return this.f5666a;
    }
}
