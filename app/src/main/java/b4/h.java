package b4;

import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.locks.ReentrantLock;

public abstract class h implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f2342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ReentrantLock f2345e = k0.b();

    private static final class a implements g0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final h f2346b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f2347c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f2348d;

        public a(h hVar, long j4) {
            e3.f.e(hVar, "fileHandle");
            this.f2346b = hVar;
            this.f2347c = j4;
        }

        @Override // b4.g0
        public h0 b() {
            return h0.f2350e;
        }

        @Override // b4.g0, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
        public void close() throws IOException {
            if (this.f2348d) {
                return;
            }
            this.f2348d = true;
            ReentrantLock reentrantLockL = this.f2346b.L();
            reentrantLockL.lock();
            try {
                this.f2346b.f2344d--;
                if (this.f2346b.f2344d == 0 && this.f2346b.f2343c) {
                    u2.l lVar = u2.l.f6223a;
                    reentrantLockL.unlock();
                    this.f2346b.M();
                    return;
                }
                reentrantLockL.unlock();
            } catch (Throwable th) {
                reentrantLockL.unlock();
                throw th;
            }
        }

        @Override // b4.g0
        public long u(d dVar, long j4) throws IOException {
            e3.f.e(dVar, "sink");
            if (!(!this.f2348d)) {
                throw new IllegalStateException("closed".toString());
            }
            long jP = this.f2346b.P(this.f2347c, dVar, j4);
            if (jP != -1) {
                this.f2347c += jP;
            }
            return jP;
        }
    }

    public h(boolean z4) {
        this.f2342b = z4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long P(long j4, d dVar, long j5) throws IOException {
        if (!(j5 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j5).toString());
        }
        long j6 = j4 + j5;
        long j7 = j4;
        while (j7 < j6) {
            b0 b0VarF0 = dVar.f0(1);
            byte[] bArr = b0VarF0.f2300a;
            int i4 = b0VarF0.f2302c;
            int iN = N(j7, bArr, i4, (int) Math.min(j6 - j7, 8192 - i4));
            if (iN == -1) {
                if (b0VarF0.f2301b == b0VarF0.f2302c) {
                    dVar.f2325b = b0VarF0.b();
                    c0.b(b0VarF0);
                }
                if (j4 != j7) {
                    break;
                }
                return -1L;
            }
            b0VarF0.f2302c += iN;
            long j8 = iN;
            j7 += j8;
            dVar.b0(dVar.c0() + j8);
        }
        return j7 - j4;
    }

    public final ReentrantLock L() {
        return this.f2345e;
    }

    protected abstract void M() throws IOException;

    protected abstract int N(long j4, byte[] bArr, int i4, int i5) throws IOException;

    protected abstract long O() throws IOException;

    public final long Q() throws IOException {
        ReentrantLock reentrantLock = this.f2345e;
        reentrantLock.lock();
        try {
            if (!(!this.f2343c)) {
                throw new IllegalStateException("closed".toString());
            }
            u2.l lVar = u2.l.f6223a;
            reentrantLock.unlock();
            return O();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final g0 R(long j4) {
        ReentrantLock reentrantLock = this.f2345e;
        reentrantLock.lock();
        try {
            if (!(!this.f2343c)) {
                throw new IllegalStateException("closed".toString());
            }
            this.f2344d++;
            reentrantLock.unlock();
            return new a(this, j4);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ReentrantLock reentrantLock = this.f2345e;
        reentrantLock.lock();
        try {
            if (this.f2343c) {
                reentrantLock.unlock();
                return;
            }
            this.f2343c = true;
            if (this.f2344d != 0) {
                reentrantLock.unlock();
                return;
            }
            u2.l lVar = u2.l.f6223a;
            reentrantLock.unlock();
            M();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
