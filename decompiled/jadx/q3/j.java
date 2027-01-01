package q3;

import java.lang.ref.Reference;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import l3.e0;
import m3.s;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f5718g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l3.k f5720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f5721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p3.c f5722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f5723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ConcurrentLinkedQueue<i> f5724f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(e3.d dVar) {
            this();
        }
    }

    public static final class b extends p3.a {
        b(String str) {
            super(str, false, 2, null);
        }

        @Override // p3.a
        public long f() {
            return j.this.b(System.nanoTime());
        }
    }

    public j(p3.d dVar, int i4, long j4, TimeUnit timeUnit, l3.k kVar) {
        e3.f.e(dVar, "taskRunner");
        e3.f.e(timeUnit, "timeUnit");
        e3.f.e(kVar, "connectionListener");
        this.f5719a = i4;
        this.f5720b = kVar;
        this.f5721c = timeUnit.toNanos(j4);
        this.f5722d = dVar.k();
        this.f5723e = new b(s.f5214f + " ConnectionPool");
        this.f5724f = new ConcurrentLinkedQueue<>();
        if (j4 > 0) {
            return;
        }
        throw new IllegalArgumentException(("keepAliveDuration <= 0: " + j4).toString());
    }

    private final int e(i iVar, long j4) {
        if (s.f5213e && !Thread.holdsLock(iVar)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + iVar);
        }
        List<Reference<h>> listF = iVar.f();
        int i4 = 0;
        while (i4 < listF.size()) {
            Reference<h> reference = listF.get(i4);
            if (reference.get() != null) {
                i4++;
            } else {
                e3.f.c(reference, "null cannot be cast to non-null type okhttp3.internal.connection.RealCall.CallReference");
                w3.h.f6456a.g().l("A connection to " + iVar.t().a().l() + " was leaked. Did you forget to close a response body?", ((h.b) reference).a());
                listF.remove(i4);
                if (listF.isEmpty()) {
                    iVar.v(j4 - this.f5721c);
                    return 0;
                }
            }
        }
        return listF.size();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002f A[Catch: all -> 0x0071, TryCatch #0 {, blocks: (B:9:0x0026, B:12:0x002f, B:15:0x0039), top: B:40:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0039 A[Catch: all -> 0x0071, TRY_LEAVE, TryCatch #0 {, blocks: (B:9:0x0026, B:12:0x002f, B:15:0x0039), top: B:40:0x0026 }] */
    public final i a(boolean z4, l3.a aVar, h hVar, List<e0> list, boolean z5) {
        boolean z6;
        boolean z7;
        Socket socketY;
        e3.f.e(aVar, "address");
        e3.f.e(hVar, "call");
        for (i iVar : this.f5724f) {
            e3.f.b(iVar);
            synchronized (iVar) {
                if (z5) {
                    if (iVar.q()) {
                        if (iVar.o(aVar, list)) {
                            hVar.c(iVar);
                            z6 = true;
                        }
                    }
                    z6 = false;
                } else if (iVar.o(aVar, list)) {
                    z6 = false;
                } else {
                    hVar.c(iVar);
                    z6 = true;
                }
            }
            if (z6) {
                if (iVar.p(z4)) {
                    return iVar;
                }
                synchronized (iVar) {
                    z7 = iVar.k() ? false : true;
                    iVar.w(true);
                    socketY = hVar.y();
                }
                if (socketY != null) {
                    s.f(socketY);
                    this.f5720b.f(iVar);
                } else if (z7) {
                    this.f5720b.h(iVar);
                }
            }
        }
        return null;
    }

    public final long b(long j4) {
        int i4 = 0;
        long j5 = Long.MIN_VALUE;
        i iVar = null;
        int i5 = 0;
        for (i iVar2 : this.f5724f) {
            e3.f.b(iVar2);
            synchronized (iVar2) {
                if (e(iVar2, j4) > 0) {
                    i5++;
                } else {
                    i4++;
                    long j6 = j4 - iVar2.j();
                    if (j6 > j5) {
                        iVar = iVar2;
                        j5 = j6;
                    }
                    u2.l lVar = u2.l.f6223a;
                }
            }
        }
        long j7 = this.f5721c;
        if (j5 < j7 && i4 <= this.f5719a) {
            if (i4 > 0) {
                return j7 - j5;
            }
            if (i5 > 0) {
                return j7;
            }
            return -1L;
        }
        e3.f.b(iVar);
        synchronized (iVar) {
            if (!iVar.f().isEmpty()) {
                return 0L;
            }
            if (iVar.j() + j5 != j4) {
                return 0L;
            }
            iVar.w(true);
            this.f5724f.remove(iVar);
            s.f(iVar.x());
            this.f5720b.f(iVar);
            if (this.f5724f.isEmpty()) {
                this.f5722d.a();
            }
            return 0L;
        }
    }

    public final boolean c(i iVar) {
        e3.f.e(iVar, "connection");
        if (s.f5213e && !Thread.holdsLock(iVar)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + iVar);
        }
        if (!iVar.k() && this.f5719a != 0) {
            p3.c.m(this.f5722d, this.f5723e, 0L, 2, null);
            return false;
        }
        iVar.w(true);
        this.f5724f.remove(iVar);
        if (!this.f5724f.isEmpty()) {
            return true;
        }
        this.f5722d.a();
        return true;
    }

    public final l3.k d() {
        return this.f5720b;
    }

    public final void f(i iVar) {
        e3.f.e(iVar, "connection");
        if (!s.f5213e || Thread.holdsLock(iVar)) {
            this.f5724f.add(iVar);
            p3.c.m(this.f5722d, this.f5723e, 0L, 2, null);
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + iVar);
    }
}
