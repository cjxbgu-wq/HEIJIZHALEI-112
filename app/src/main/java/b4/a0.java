package b4;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

public final class a0 implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g0 f2293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f2294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2295d;

    public final class a extends InputStream {
        a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            a0 a0Var = a0.this;
            if (a0Var.f2295d) {
                throw new IOException("closed");
            }
            return (int) Math.min(a0Var.f2294c.c0(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            a0.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            a0 a0Var = a0.this;
            if (a0Var.f2295d) {
                throw new IOException("closed");
            }
            if (a0Var.f2294c.c0() == 0) {
                a0 a0Var2 = a0.this;
                if (a0Var2.f2293b.u(a0Var2.f2294c, 8192L) == -1) {
                    return -1;
                }
            }
            return a0.this.f2294c.H() & 255;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i4, int i5) throws IOException {
            e3.f.e(bArr, "data");
            if (a0.this.f2295d) {
                throw new IOException("closed");
            }
            b.b(bArr.length, i4, i5);
            if (a0.this.f2294c.c0() == 0) {
                a0 a0Var = a0.this;
                if (a0Var.f2293b.u(a0Var.f2294c, 8192L) == -1) {
                    return -1;
                }
            }
            return a0.this.f2294c.T(bArr, i4, i5);
        }

        public String toString() {
            return a0.this + ".inputStream()";
        }
    }

    public a0(g0 g0Var) {
        e3.f.e(g0Var, "source");
        this.f2293b = g0Var;
        this.f2294c = new d();
    }

    @Override // b4.f
    public byte[] C(long j4) throws IOException {
        w(j4);
        return this.f2294c.C(j4);
    }

    @Override // b4.f
    public long D() throws IOException {
        w(1L);
        int i4 = 0;
        while (true) {
            int i5 = i4 + 1;
            if (!J(i5)) {
                break;
            }
            byte bN = this.f2294c.N(i4);
            if ((bN < 48 || bN > 57) && ((bN < 97 || bN > 102) && (bN < 65 || bN > 70))) {
                if (i4 != 0) {
                    break;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("Expected leading [0-9a-fA-F] character but was 0x");
                String string = Integer.toString(bN, j3.b.a(16));
                e3.f.d(string, "toString(...)");
                sb.append(string);
                throw new NumberFormatException(sb.toString());
            }
            i4 = i5;
        }
        return this.f2294c.D();
    }

    @Override // b4.f
    public String E(Charset charset) throws IOException {
        e3.f.e(charset, "charset");
        this.f2294c.j0(this.f2293b);
        return this.f2294c.E(charset);
    }

    @Override // b4.f
    public InputStream G() throws IOException {
        return new a();
    }

    @Override // b4.f
    public byte H() throws IOException {
        w(1L);
        return this.f2294c.H();
    }

    public long I(byte b5, long j4, long j5) throws IOException {
        if (!(!this.f2295d)) {
            throw new IllegalStateException("closed".toString());
        }
        if (!(0 <= j4 && j4 <= j5)) {
            throw new IllegalArgumentException(("fromIndex=" + j4 + " toIndex=" + j5).toString());
        }
        while (j4 < j5) {
            long jO = this.f2294c.O(b5, j4, j5);
            if (jO != -1) {
                return jO;
            }
            long jC0 = this.f2294c.c0();
            if (jC0 >= j5 || this.f2293b.u(this.f2294c, 8192L) == -1) {
                return -1L;
            }
            j4 = Math.max(j4, jC0);
        }
        return -1L;
    }

    public boolean J(long j4) throws IOException {
        if (!(j4 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j4).toString());
        }
        if (!(!this.f2295d)) {
            throw new IllegalStateException("closed".toString());
        }
        while (this.f2294c.c0() < j4) {
            if (this.f2293b.u(this.f2294c, 8192L) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // b4.f
    public d a() {
        return this.f2294c;
    }

    @Override // b4.g0
    public h0 b() {
        return this.f2293b.b();
    }

    @Override // b4.g0, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() throws IOException {
        if (this.f2295d) {
            return;
        }
        this.f2295d = true;
        this.f2293b.close();
        this.f2294c.I();
    }

    @Override // b4.f
    public String e(long j4) throws IOException {
        w(j4);
        return this.f2294c.e(j4);
    }

    @Override // b4.f
    public short f() throws IOException {
        w(2L);
        return this.f2294c.f();
    }

    public long i(byte b5) throws IOException {
        return I(b5, 0L, Long.MAX_VALUE);
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f2295d;
    }

    @Override // b4.f
    public int k(w wVar) throws IOException {
        e3.f.e(wVar, "options");
        if (!(!this.f2295d)) {
            throw new IllegalStateException("closed".toString());
        }
        do {
            int iC = c4.a.c(this.f2294c, wVar, true);
            if (iC != -2) {
                if (iC == -1) {
                    break;
                }
                this.f2294c.o(wVar.d()[iC].y());
                return iC;
            }
        } while (this.f2293b.u(this.f2294c, 8192L) != -1);
        return -1;
    }

    @Override // b4.f
    public g l(long j4) throws IOException {
        w(j4);
        return this.f2294c.l(j4);
    }

    @Override // b4.f
    public long m() throws IOException {
        w(8L);
        return this.f2294c.m();
    }

    @Override // b4.f
    public String n(long j4) throws IOException {
        if (!(j4 >= 0)) {
            throw new IllegalArgumentException(("limit < 0: " + j4).toString());
        }
        long j5 = j4 == Long.MAX_VALUE ? Long.MAX_VALUE : j4 + 1;
        long jI = I((byte) 10, 0L, j5);
        if (jI != -1) {
            return c4.a.b(this.f2294c, jI);
        }
        if (j5 < Long.MAX_VALUE && J(j5) && this.f2294c.N(j5 - 1) == 13 && J(1 + j5) && this.f2294c.N(j5) == 10) {
            return c4.a.b(this.f2294c, j5);
        }
        d dVar = new d();
        d dVar2 = this.f2294c;
        dVar2.M(dVar, 0L, Math.min(32, dVar2.c0()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f2294c.c0(), j4) + " content=" + dVar.V().j() + (char) 8230);
    }

    @Override // b4.f
    public void o(long j4) throws IOException {
        if (!(!this.f2295d)) {
            throw new IllegalStateException("closed".toString());
        }
        while (j4 > 0) {
            if (this.f2294c.c0() == 0 && this.f2293b.u(this.f2294c, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j4, this.f2294c.c0());
            this.f2294c.o(jMin);
            j4 -= jMin;
        }
    }

    @Override // b4.f
    public short p() throws IOException {
        w(2L);
        return this.f2294c.p();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        e3.f.e(byteBuffer, "sink");
        if (this.f2294c.c0() == 0 && this.f2293b.u(this.f2294c, 8192L) == -1) {
            return -1;
        }
        return this.f2294c.read(byteBuffer);
    }

    @Override // b4.f
    public int s() throws IOException {
        w(4L);
        return this.f2294c.s();
    }

    public String toString() {
        return "buffer(" + this.f2293b + ')';
    }

    @Override // b4.g0
    public long u(d dVar, long j4) throws IOException {
        e3.f.e(dVar, "sink");
        if (!(j4 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j4).toString());
        }
        if (!(!this.f2295d)) {
            throw new IllegalStateException("closed".toString());
        }
        if (this.f2294c.c0() == 0 && this.f2293b.u(this.f2294c, 8192L) == -1) {
            return -1L;
        }
        return this.f2294c.u(dVar, Math.min(j4, this.f2294c.c0()));
    }

    @Override // b4.f
    public String v() throws IOException {
        return n(Long.MAX_VALUE);
    }

    @Override // b4.f
    public void w(long j4) throws IOException {
        if (!J(j4)) {
            throw new EOFException();
        }
    }

    @Override // b4.f
    public int y() throws IOException {
        w(4L);
        return this.f2294c.y();
    }

    @Override // b4.f
    public boolean z() throws IOException {
        if (!this.f2295d) {
            return this.f2294c.z() && this.f2293b.u(this.f2294c, 8192L) == -1;
        }
        throw new IllegalStateException("closed".toString());
    }
}
