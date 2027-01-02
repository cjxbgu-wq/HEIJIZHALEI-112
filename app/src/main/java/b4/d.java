package b4;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

public final class d implements f, e, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b0 f2325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f2326c;

    public static final class a implements Closeable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public d f2327b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b0 f2328c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte[] f2330e;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f2329d = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f2331f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f2332g = -1;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!(this.f2327b != null)) {
                throw new IllegalStateException("not attached to a buffer".toString());
            }
            this.f2327b = null;
            i(null);
            this.f2329d = -1L;
            this.f2330e = null;
            this.f2331f = -1;
            this.f2332g = -1;
        }

        public final void i(b0 b0Var) {
            this.f2328c = b0Var;
        }
    }

    public final class b extends InputStream {
        b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(d.this.c0(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (d.this.c0() > 0) {
                return d.this.H() & 255;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i4, int i5) throws IOException {
            e3.f.e(bArr, "sink");
            return d.this.T(bArr, i4, i5);
        }

        public String toString() {
            return d.this + ".inputStream()";
        }
    }

    @Override // b4.f
    public byte[] C(long j4) throws EOFException {
        if (!(j4 >= 0 && j4 <= 2147483647L)) {
            throw new IllegalArgumentException(("byteCount: " + j4).toString());
        }
        if (c0() < j4) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j4];
        W(bArr);
        return bArr;
    }

    @Override // b4.f
    public long D() throws IOException {
        int i4;
        int i5;
        if (c0() == 0) {
            throw new EOFException();
        }
        int i6 = 0;
        boolean z4 = false;
        long j4 = 0;
        do {
            b0 b0Var = this.f2325b;
            e3.f.b(b0Var);
            byte[] bArr = b0Var.f2300a;
            int i7 = b0Var.f2301b;
            int i8 = b0Var.f2302c;
            while (i7 < i8) {
                byte b5 = bArr[i7];
                if (b5 < 48 || b5 > 57) {
                    if (b5 >= 97 && b5 <= 102) {
                        i4 = b5 - 97;
                    } else {
                        if (b5 < 65 || b5 > 70) {
                            if (i6 != 0) {
                                z4 = true;
                                break;
                            }
                            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + b4.b.i(b5));
                        }
                        i4 = b5 - 65;
                    }
                    i5 = i4 + 10;
                } else {
                    i5 = b5 - 48;
                }
                if (((-1152921504606846976L) & j4) != 0) {
                    throw new NumberFormatException("Number too large: " + new d().j(j4).B(b5).Z());
                }
                j4 = (j4 << 4) | ((long) i5);
                i7++;
                i6++;
            }
            if (i7 == i8) {
                this.f2325b = b0Var.b();
                c0.b(b0Var);
            } else {
                b0Var.f2301b = i7;
            }
            if (z4) {
                break;
            }
        } while (this.f2325b != null);
        b0(c0() - ((long) i6));
        return j4;
    }

    @Override // b4.f
    public String E(Charset charset) throws IOException {
        e3.f.e(charset, "charset");
        return Y(this.f2326c, charset);
    }

    @Override // b4.e0
    public void F(d dVar, long j4) {
        b0 b0Var;
        e3.f.e(dVar, "source");
        if (!(dVar != this)) {
            throw new IllegalArgumentException("source == this".toString());
        }
        b4.b.b(dVar.c0(), 0L, j4);
        while (j4 > 0) {
            b0 b0Var2 = dVar.f2325b;
            e3.f.b(b0Var2);
            int i4 = b0Var2.f2302c;
            b0 b0Var3 = dVar.f2325b;
            e3.f.b(b0Var3);
            if (j4 < i4 - b0Var3.f2301b) {
                b0 b0Var4 = this.f2325b;
                if (b0Var4 != null) {
                    e3.f.b(b0Var4);
                    b0Var = b0Var4.f2306g;
                } else {
                    b0Var = null;
                }
                if (b0Var != null && b0Var.f2304e) {
                    if ((((long) b0Var.f2302c) + j4) - ((long) (b0Var.f2303d ? 0 : b0Var.f2301b)) <= 8192) {
                        b0 b0Var5 = dVar.f2325b;
                        e3.f.b(b0Var5);
                        b0Var5.f(b0Var, (int) j4);
                        dVar.b0(dVar.c0() - j4);
                        b0(c0() + j4);
                        return;
                    }
                }
                b0 b0Var6 = dVar.f2325b;
                e3.f.b(b0Var6);
                dVar.f2325b = b0Var6.e((int) j4);
            }
            b0 b0Var7 = dVar.f2325b;
            e3.f.b(b0Var7);
            long j5 = b0Var7.f2302c - b0Var7.f2301b;
            dVar.f2325b = b0Var7.b();
            b0 b0Var8 = this.f2325b;
            if (b0Var8 == null) {
                this.f2325b = b0Var7;
                b0Var7.f2306g = b0Var7;
                b0Var7.f2305f = b0Var7;
            } else {
                e3.f.b(b0Var8);
                b0 b0Var9 = b0Var8.f2306g;
                e3.f.b(b0Var9);
                b0Var9.c(b0Var7).a();
            }
            dVar.b0(dVar.c0() - j5);
            b0(c0() + j5);
            j4 -= j5;
        }
    }

    @Override // b4.f
    public InputStream G() {
        return new b();
    }

    @Override // b4.f
    public byte H() throws IOException {
        if (c0() == 0) {
            throw new EOFException();
        }
        b0 b0Var = this.f2325b;
        e3.f.b(b0Var);
        int i4 = b0Var.f2301b;
        int i5 = b0Var.f2302c;
        int i6 = i4 + 1;
        byte b5 = b0Var.f2300a[i4];
        b0(c0() - 1);
        if (i6 == i5) {
            this.f2325b = b0Var.b();
            c0.b(b0Var);
        } else {
            b0Var.f2301b = i6;
        }
        return b5;
    }

    public final void I() throws EOFException {
        o(c0());
    }

    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public d clone() {
        return L();
    }

    public final long K() {
        long jC0 = c0();
        if (jC0 == 0) {
            return 0L;
        }
        b0 b0Var = this.f2325b;
        e3.f.b(b0Var);
        b0 b0Var2 = b0Var.f2306g;
        e3.f.b(b0Var2);
        int i4 = b0Var2.f2302c;
        if (i4 < 8192 && b0Var2.f2304e) {
            jC0 -= (long) (i4 - b0Var2.f2301b);
        }
        return jC0;
    }

    public final d L() {
        d dVar = new d();
        if (c0() != 0) {
            b0 b0Var = this.f2325b;
            e3.f.b(b0Var);
            b0 b0VarD = b0Var.d();
            dVar.f2325b = b0VarD;
            b0VarD.f2306g = b0VarD;
            b0VarD.f2305f = b0VarD;
            for (b0 b0Var2 = b0Var.f2305f; b0Var2 != b0Var; b0Var2 = b0Var2.f2305f) {
                b0 b0Var3 = b0VarD.f2306g;
                e3.f.b(b0Var3);
                e3.f.b(b0Var2);
                b0Var3.c(b0Var2.d());
            }
            dVar.b0(c0());
        }
        return dVar;
    }

    public final d M(d dVar, long j4, long j5) {
        e3.f.e(dVar, "out");
        b4.b.b(c0(), j4, j5);
        if (j5 != 0) {
            dVar.b0(dVar.c0() + j5);
            b0 b0Var = this.f2325b;
            while (true) {
                e3.f.b(b0Var);
                int i4 = b0Var.f2302c;
                int i5 = b0Var.f2301b;
                if (j4 < i4 - i5) {
                    break;
                }
                j4 -= (long) (i4 - i5);
                b0Var = b0Var.f2305f;
            }
            while (j5 > 0) {
                e3.f.b(b0Var);
                b0 b0VarD = b0Var.d();
                int i6 = b0VarD.f2301b + ((int) j4);
                b0VarD.f2301b = i6;
                b0VarD.f2302c = Math.min(i6 + ((int) j5), b0VarD.f2302c);
                b0 b0Var2 = dVar.f2325b;
                if (b0Var2 == null) {
                    b0VarD.f2306g = b0VarD;
                    b0VarD.f2305f = b0VarD;
                    dVar.f2325b = b0VarD;
                } else {
                    e3.f.b(b0Var2);
                    b0 b0Var3 = b0Var2.f2306g;
                    e3.f.b(b0Var3);
                    b0Var3.c(b0VarD);
                }
                j5 -= (long) (b0VarD.f2302c - b0VarD.f2301b);
                b0Var = b0Var.f2305f;
                j4 = 0;
            }
        }
        return this;
    }

    public final byte N(long j4) {
        b4.b.b(c0(), j4, 1L);
        b0 b0Var = this.f2325b;
        if (b0Var == null) {
            e3.f.b(null);
            throw null;
        }
        if (c0() - j4 < j4) {
            long jC0 = c0();
            while (jC0 > j4) {
                b0Var = b0Var.f2306g;
                e3.f.b(b0Var);
                jC0 -= (long) (b0Var.f2302c - b0Var.f2301b);
            }
            e3.f.b(b0Var);
            return b0Var.f2300a[(int) ((((long) b0Var.f2301b) + j4) - jC0)];
        }
        long j5 = 0;
        while (true) {
            long j6 = ((long) (b0Var.f2302c - b0Var.f2301b)) + j5;
            if (j6 > j4) {
                e3.f.b(b0Var);
                return b0Var.f2300a[(int) ((((long) b0Var.f2301b) + j4) - j5)];
            }
            b0Var = b0Var.f2305f;
            e3.f.b(b0Var);
            j5 = j6;
        }
    }

    public long O(byte b5, long j4, long j5) {
        b0 b0Var;
        int i4;
        long jC0 = 0;
        boolean z4 = false;
        if (0 <= j4 && j4 <= j5) {
            z4 = true;
        }
        if (!z4) {
            throw new IllegalArgumentException(("size=" + c0() + " fromIndex=" + j4 + " toIndex=" + j5).toString());
        }
        if (j5 > c0()) {
            j5 = c0();
        }
        if (j4 == j5 || (b0Var = this.f2325b) == null) {
            return -1L;
        }
        if (c0() - j4 < j4) {
            jC0 = c0();
            while (jC0 > j4) {
                b0Var = b0Var.f2306g;
                e3.f.b(b0Var);
                jC0 -= (long) (b0Var.f2302c - b0Var.f2301b);
            }
            while (jC0 < j5) {
                byte[] bArr = b0Var.f2300a;
                int iMin = (int) Math.min(b0Var.f2302c, (((long) b0Var.f2301b) + j5) - jC0);
                i4 = (int) ((((long) b0Var.f2301b) + j4) - jC0);
                while (i4 < iMin) {
                    if (bArr[i4] != b5) {
                        i4++;
                    }
                }
                jC0 += (long) (b0Var.f2302c - b0Var.f2301b);
                b0Var = b0Var.f2305f;
                e3.f.b(b0Var);
                j4 = jC0;
            }
            return -1L;
        }
        while (true) {
            long j6 = ((long) (b0Var.f2302c - b0Var.f2301b)) + jC0;
            if (j6 > j4) {
                break;
            }
            b0Var = b0Var.f2305f;
            e3.f.b(b0Var);
            jC0 = j6;
        }
        while (jC0 < j5) {
            byte[] bArr2 = b0Var.f2300a;
            int iMin2 = (int) Math.min(b0Var.f2302c, (((long) b0Var.f2301b) + j5) - jC0);
            i4 = (int) ((((long) b0Var.f2301b) + j4) - jC0);
            while (i4 < iMin2) {
                if (bArr2[i4] != b5) {
                    i4++;
                }
            }
            jC0 += (long) (b0Var.f2302c - b0Var.f2301b);
            b0Var = b0Var.f2305f;
            e3.f.b(b0Var);
            j4 = jC0;
        }
        return -1L;
    }

    public long P(g gVar) {
        e3.f.e(gVar, "targetBytes");
        return Q(gVar, 0L);
    }

    public long Q(g gVar, long j4) {
        int i4;
        e3.f.e(gVar, "targetBytes");
        long jC0 = 0;
        if (!(j4 >= 0)) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j4).toString());
        }
        b0 b0Var = this.f2325b;
        if (b0Var == null) {
            return -1L;
        }
        if (c0() - j4 < j4) {
            jC0 = c0();
            while (jC0 > j4) {
                b0Var = b0Var.f2306g;
                e3.f.b(b0Var);
                jC0 -= (long) (b0Var.f2302c - b0Var.f2301b);
            }
            if (gVar.y() == 2) {
                byte bE = gVar.e(0);
                byte bE2 = gVar.e(1);
                while (jC0 < c0()) {
                    byte[] bArr = b0Var.f2300a;
                    i4 = (int) ((((long) b0Var.f2301b) + j4) - jC0);
                    int i5 = b0Var.f2302c;
                    while (i4 < i5) {
                        byte b5 = bArr[i4];
                        if (b5 != bE && b5 != bE2) {
                            i4++;
                        }
                    }
                    jC0 += (long) (b0Var.f2302c - b0Var.f2301b);
                    b0Var = b0Var.f2305f;
                    e3.f.b(b0Var);
                    j4 = jC0;
                }
                return -1L;
            }
            byte[] bArrN = gVar.n();
            while (jC0 < c0()) {
                byte[] bArr2 = b0Var.f2300a;
                i4 = (int) ((((long) b0Var.f2301b) + j4) - jC0);
                int i6 = b0Var.f2302c;
                while (i4 < i6) {
                    byte b6 = bArr2[i4];
                    for (byte b7 : bArrN) {
                        if (b6 != b7) {
                        }
                    }
                    i4++;
                }
                jC0 += (long) (b0Var.f2302c - b0Var.f2301b);
                b0Var = b0Var.f2305f;
                e3.f.b(b0Var);
                j4 = jC0;
            }
            return -1L;
        }
        while (true) {
            long j5 = ((long) (b0Var.f2302c - b0Var.f2301b)) + jC0;
            if (j5 > j4) {
                break;
            }
            b0Var = b0Var.f2305f;
            e3.f.b(b0Var);
            jC0 = j5;
        }
        if (gVar.y() == 2) {
            byte bE3 = gVar.e(0);
            byte bE4 = gVar.e(1);
            while (jC0 < c0()) {
                byte[] bArr3 = b0Var.f2300a;
                i4 = (int) ((((long) b0Var.f2301b) + j4) - jC0);
                int i7 = b0Var.f2302c;
                while (i4 < i7) {
                    byte b8 = bArr3[i4];
                    if (b8 != bE3 && b8 != bE4) {
                        i4++;
                    }
                }
                jC0 += (long) (b0Var.f2302c - b0Var.f2301b);
                b0Var = b0Var.f2305f;
                e3.f.b(b0Var);
                j4 = jC0;
            }
            return -1L;
        }
        byte[] bArrN2 = gVar.n();
        while (jC0 < c0()) {
            byte[] bArr4 = b0Var.f2300a;
            i4 = (int) ((((long) b0Var.f2301b) + j4) - jC0);
            int i8 = b0Var.f2302c;
            while (i4 < i8) {
                byte b9 = bArr4[i4];
                for (byte b10 : bArrN2) {
                    if (b9 != b10) {
                    }
                }
                i4++;
            }
            jC0 += (long) (b0Var.f2302c - b0Var.f2301b);
            b0Var = b0Var.f2305f;
            e3.f.b(b0Var);
            j4 = jC0;
        }
        return -1L;
    }

    public boolean R(long j4, g gVar) {
        e3.f.e(gVar, "bytes");
        return S(j4, gVar, 0, gVar.y());
    }

    public boolean S(long j4, g gVar, int i4, int i5) {
        e3.f.e(gVar, "bytes");
        if (j4 < 0 || i4 < 0 || i5 < 0 || c0() - j4 < i5 || gVar.y() - i4 < i5) {
            return false;
        }
        for (int i6 = 0; i6 < i5; i6++) {
            if (N(((long) i6) + j4) != gVar.e(i4 + i6)) {
                return false;
            }
        }
        return true;
    }

    public int T(byte[] bArr, int i4, int i5) {
        e3.f.e(bArr, "sink");
        b4.b.b(bArr.length, i4, i5);
        b0 b0Var = this.f2325b;
        if (b0Var == null) {
            return -1;
        }
        int iMin = Math.min(i5, b0Var.f2302c - b0Var.f2301b);
        byte[] bArr2 = b0Var.f2300a;
        int i6 = b0Var.f2301b;
        v2.i.d(bArr2, bArr, i4, i6, i6 + iMin);
        b0Var.f2301b += iMin;
        b0(c0() - ((long) iMin));
        if (b0Var.f2301b == b0Var.f2302c) {
            this.f2325b = b0Var.b();
            c0.b(b0Var);
        }
        return iMin;
    }

    public byte[] U() throws IOException {
        return C(c0());
    }

    public g V() throws IOException {
        return l(c0());
    }

    public void W(byte[] bArr) throws EOFException {
        e3.f.e(bArr, "sink");
        int i4 = 0;
        while (i4 < bArr.length) {
            int iT = T(bArr, i4, bArr.length - i4);
            if (iT == -1) {
                throw new EOFException();
            }
            i4 += iT;
        }
    }

    public long X() throws IOException {
        if (c0() < 8) {
            throw new EOFException();
        }
        b0 b0Var = this.f2325b;
        e3.f.b(b0Var);
        int i4 = b0Var.f2301b;
        int i5 = b0Var.f2302c;
        if (i5 - i4 < 8) {
            return ((((long) s()) & 4294967295L) << 32) | (4294967295L & ((long) s()));
        }
        byte[] bArr = b0Var.f2300a;
        int i6 = i4 + 1;
        long j4 = (((long) bArr[i4]) & 255) << 56;
        int i7 = i6 + 1;
        int i8 = i7 + 1;
        long j5 = j4 | ((((long) bArr[i6]) & 255) << 48) | ((((long) bArr[i7]) & 255) << 40);
        int i9 = i8 + 1;
        int i10 = i9 + 1;
        long j6 = j5 | ((((long) bArr[i8]) & 255) << 32) | ((((long) bArr[i9]) & 255) << 24);
        int i11 = i10 + 1;
        long j7 = j6 | ((((long) bArr[i10]) & 255) << 16);
        int i12 = i11 + 1;
        long j8 = j7 | ((((long) bArr[i11]) & 255) << 8);
        int i13 = i12 + 1;
        long j9 = j8 | (((long) bArr[i12]) & 255);
        b0(c0() - 8);
        if (i13 == i5) {
            this.f2325b = b0Var.b();
            c0.b(b0Var);
        } else {
            b0Var.f2301b = i13;
        }
        return j9;
    }

    public String Y(long j4, Charset charset) throws EOFException {
        e3.f.e(charset, "charset");
        if (!(j4 >= 0 && j4 <= 2147483647L)) {
            throw new IllegalArgumentException(("byteCount: " + j4).toString());
        }
        if (this.f2326c < j4) {
            throw new EOFException();
        }
        if (j4 == 0) {
            return "";
        }
        b0 b0Var = this.f2325b;
        e3.f.b(b0Var);
        int i4 = b0Var.f2301b;
        if (((long) i4) + j4 > b0Var.f2302c) {
            return new String(C(j4), charset);
        }
        int i5 = (int) j4;
        String str = new String(b0Var.f2300a, i4, i5, charset);
        int i6 = b0Var.f2301b + i5;
        b0Var.f2301b = i6;
        this.f2326c -= j4;
        if (i6 == b0Var.f2302c) {
            this.f2325b = b0Var.b();
            c0.b(b0Var);
        }
        return str;
    }

    public String Z() throws IOException {
        return Y(this.f2326c, j3.d.f4249b);
    }

    @Override // b4.f
    public d a() {
        return this;
    }

    public int a0() throws EOFException {
        int i4;
        int i5;
        int i6;
        if (c0() == 0) {
            throw new EOFException();
        }
        byte bN = N(0L);
        boolean z4 = false;
        if ((bN & 128) == 0) {
            i4 = bN & 127;
            i6 = 0;
            i5 = 1;
        } else if ((bN & 224) == 192) {
            i4 = bN & 31;
            i5 = 2;
            i6 = 128;
        } else if ((bN & 240) == 224) {
            i4 = bN & 15;
            i5 = 3;
            i6 = 2048;
        } else {
            if ((bN & 248) != 240) {
                o(1L);
                return 65533;
            }
            i4 = bN & 7;
            i5 = 4;
            i6 = 65536;
        }
        long j4 = i5;
        if (c0() < j4) {
            throw new EOFException("size < " + i5 + ": " + c0() + " (to read code point prefixed 0x" + b4.b.i(bN) + ')');
        }
        for (int i7 = 1; i7 < i5; i7++) {
            long j5 = i7;
            byte bN2 = N(j5);
            if ((bN2 & 192) != 128) {
                o(j5);
                return 65533;
            }
            i4 = (i4 << 6) | (bN2 & 63);
        }
        o(j4);
        if (i4 > 1114111) {
            return 65533;
        }
        if (55296 <= i4 && i4 < 57344) {
            z4 = true;
        }
        if (!z4 && i4 >= i6) {
            return i4;
        }
        return 65533;
    }

    @Override // b4.g0
    public h0 b() {
        return h0.f2350e;
    }

    public final void b0(long j4) {
        this.f2326c = j4;
    }

    public final long c0() {
        return this.f2326c;
    }

    @Override // b4.g0, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
    }

    public final g d0() {
        if (c0() <= 2147483647L) {
            return e0((int) c0());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + c0()).toString());
    }

    @Override // b4.f
    public String e(long j4) throws EOFException {
        return Y(j4, j3.d.f4249b);
    }

    public final g e0(int i4) {
        if (i4 == 0) {
            return g.f2338f;
        }
        b4.b.b(c0(), 0L, i4);
        b0 b0Var = this.f2325b;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i6 < i4) {
            e3.f.b(b0Var);
            int i8 = b0Var.f2302c;
            int i9 = b0Var.f2301b;
            if (i8 == i9) {
                throw new AssertionError("s.limit == s.pos");
            }
            i6 += i8 - i9;
            i7++;
            b0Var = b0Var.f2305f;
        }
        byte[][] bArr = new byte[i7][];
        int[] iArr = new int[i7 * 2];
        b0 b0Var2 = this.f2325b;
        int i10 = 0;
        while (i5 < i4) {
            e3.f.b(b0Var2);
            bArr[i10] = b0Var2.f2300a;
            i5 += b0Var2.f2302c - b0Var2.f2301b;
            iArr[i10] = Math.min(i5, i4);
            iArr[i10 + i7] = b0Var2.f2301b;
            b0Var2.f2303d = true;
            i10++;
            b0Var2 = b0Var2.f2305f;
        }
        return new d0(bArr, iArr);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (c0() != dVar.c0()) {
                return false;
            }
            if (c0() != 0) {
                b0 b0Var = this.f2325b;
                e3.f.b(b0Var);
                b0 b0Var2 = dVar.f2325b;
                e3.f.b(b0Var2);
                int i4 = b0Var.f2301b;
                int i5 = b0Var2.f2301b;
                long j4 = 0;
                while (j4 < c0()) {
                    long jMin = Math.min(b0Var.f2302c - i4, b0Var2.f2302c - i5);
                    long j5 = 0;
                    while (j5 < jMin) {
                        int i6 = i4 + 1;
                        int i7 = i5 + 1;
                        if (b0Var.f2300a[i4] != b0Var2.f2300a[i5]) {
                            return false;
                        }
                        j5++;
                        i4 = i6;
                        i5 = i7;
                    }
                    if (i4 == b0Var.f2302c) {
                        b0Var = b0Var.f2305f;
                        e3.f.b(b0Var);
                        i4 = b0Var.f2301b;
                    }
                    if (i5 == b0Var2.f2302c) {
                        b0Var2 = b0Var2.f2305f;
                        e3.f.b(b0Var2);
                        i5 = b0Var2.f2301b;
                    }
                    j4 += jMin;
                }
            }
        }
        return true;
    }

    @Override // b4.f
    public short f() throws IOException {
        return b4.b.h(p());
    }

    public final b0 f0(int i4) {
        if (!(i4 >= 1 && i4 <= 8192)) {
            throw new IllegalArgumentException("unexpected capacity".toString());
        }
        b0 b0Var = this.f2325b;
        if (b0Var != null) {
            e3.f.b(b0Var);
            b0 b0Var2 = b0Var.f2306g;
            e3.f.b(b0Var2);
            return (b0Var2.f2302c + i4 > 8192 || !b0Var2.f2304e) ? b0Var2.c(c0.c()) : b0Var2;
        }
        b0 b0VarC = c0.c();
        this.f2325b = b0VarC;
        b0VarC.f2306g = b0VarC;
        b0VarC.f2305f = b0VarC;
        return b0VarC;
    }

    @Override // b4.e, b4.e0, java.io.Flushable
    public void flush() {
    }

    @Override // b4.e
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public d A(g gVar) {
        e3.f.e(gVar, "byteString");
        gVar.E(this, 0, gVar.y());
        return this;
    }

    @Override // b4.e
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public d c(byte[] bArr) {
        e3.f.e(bArr, "source");
        return d(bArr, 0, bArr.length);
    }

    public int hashCode() {
        b0 b0Var = this.f2325b;
        if (b0Var == null) {
            return 0;
        }
        int i4 = 1;
        do {
            int i5 = b0Var.f2302c;
            for (int i6 = b0Var.f2301b; i6 < i5; i6++) {
                i4 = (i4 * 31) + b0Var.f2300a[i6];
            }
            b0Var = b0Var.f2305f;
            e3.f.b(b0Var);
        } while (b0Var != this.f2325b);
        return i4;
    }

    @Override // b4.e
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public d d(byte[] bArr, int i4, int i5) {
        e3.f.e(bArr, "source");
        long j4 = i5;
        b4.b.b(bArr.length, i4, j4);
        int i6 = i5 + i4;
        while (i4 < i6) {
            b0 b0VarF0 = f0(1);
            int iMin = Math.min(i6 - i4, 8192 - b0VarF0.f2302c);
            int i7 = i4 + iMin;
            v2.i.d(bArr, b0VarF0.f2300a, b0VarF0.f2302c, i4, i7);
            b0VarF0.f2302c += iMin;
            i4 = i7;
        }
        b0(c0() + j4);
        return this;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public long j0(g0 g0Var) throws IOException {
        e3.f.e(g0Var, "source");
        long j4 = 0;
        while (true) {
            long jU = g0Var.u(this, 8192L);
            if (jU == -1) {
                return j4;
            }
            j4 += jU;
        }
    }

    @Override // b4.f
    public int k(w wVar) throws EOFException {
        e3.f.e(wVar, "options");
        int iD = c4.a.d(this, wVar, false, 2, null);
        if (iD == -1) {
            return -1;
        }
        o(wVar.d()[iD].y());
        return iD;
    }

    @Override // b4.e
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public d B(int i4) {
        b0 b0VarF0 = f0(1);
        byte[] bArr = b0VarF0.f2300a;
        int i5 = b0VarF0.f2302c;
        b0VarF0.f2302c = i5 + 1;
        bArr[i5] = (byte) i4;
        b0(c0() + 1);
        return this;
    }

    @Override // b4.f
    public g l(long j4) throws IOException {
        if (!(j4 >= 0 && j4 <= 2147483647L)) {
            throw new IllegalArgumentException(("byteCount: " + j4).toString());
        }
        if (c0() < j4) {
            throw new EOFException();
        }
        if (j4 < 4096) {
            return new g(C(j4));
        }
        g gVarE0 = e0((int) j4);
        o(j4);
        return gVarE0;
    }

    public d l0(long j4) {
        if (j4 == 0) {
            return B(48);
        }
        boolean z4 = false;
        int i4 = 1;
        if (j4 < 0) {
            j4 = -j4;
            if (j4 < 0) {
                return x("-9223372036854775808");
            }
            z4 = true;
        }
        if (j4 < 100000000) {
            if (j4 < 10000) {
                if (j4 >= 100) {
                    i4 = j4 < 1000 ? 3 : 4;
                } else if (j4 >= 10) {
                    i4 = 2;
                }
            } else if (j4 < 1000000) {
                i4 = j4 < 100000 ? 5 : 6;
            } else {
                i4 = j4 < 10000000 ? 7 : 8;
            }
        } else if (j4 < 1000000000000L) {
            if (j4 < 10000000000L) {
                i4 = j4 < 1000000000 ? 9 : 10;
            } else {
                i4 = j4 < 100000000000L ? 11 : 12;
            }
        } else if (j4 < 1000000000000000L) {
            if (j4 < 10000000000000L) {
                i4 = 13;
            } else {
                i4 = j4 < 100000000000000L ? 14 : 15;
            }
        } else if (j4 < 100000000000000000L) {
            i4 = j4 < 10000000000000000L ? 16 : 17;
        } else {
            i4 = j4 < 1000000000000000000L ? 18 : 19;
        }
        if (z4) {
            i4++;
        }
        b0 b0VarF0 = f0(i4);
        byte[] bArr = b0VarF0.f2300a;
        int i5 = b0VarF0.f2302c + i4;
        while (j4 != 0) {
            long j5 = 10;
            i5--;
            bArr[i5] = c4.a.a()[(int) (j4 % j5)];
            j4 /= j5;
        }
        if (z4) {
            bArr[i5 - 1] = 45;
        }
        b0VarF0.f2302c += i4;
        b0(c0() + ((long) i4));
        return this;
    }

    @Override // b4.f
    public long m() throws IOException {
        return b4.b.g(X());
    }

    @Override // b4.e
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public d j(long j4) {
        if (j4 == 0) {
            return B(48);
        }
        long j5 = (j4 >>> 1) | j4;
        long j6 = j5 | (j5 >>> 2);
        long j7 = j6 | (j6 >>> 4);
        long j8 = j7 | (j7 >>> 8);
        long j9 = j8 | (j8 >>> 16);
        long j10 = j9 | (j9 >>> 32);
        long j11 = j10 - ((j10 >>> 1) & 6148914691236517205L);
        long j12 = ((j11 >>> 2) & 3689348814741910323L) + (j11 & 3689348814741910323L);
        long j13 = ((j12 >>> 4) + j12) & 1085102592571150095L;
        long j14 = j13 + (j13 >>> 8);
        long j15 = j14 + (j14 >>> 16);
        int i4 = (int) ((((j15 & 63) + ((j15 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        b0 b0VarF0 = f0(i4);
        byte[] bArr = b0VarF0.f2300a;
        int i5 = b0VarF0.f2302c;
        for (int i6 = (i5 + i4) - 1; i6 >= i5; i6--) {
            bArr[i6] = c4.a.a()[(int) (15 & j4)];
            j4 >>>= 4;
        }
        b0VarF0.f2302c += i4;
        b0(c0() + ((long) i4));
        return this;
    }

    @Override // b4.f
    public String n(long j4) throws IOException {
        if (!(j4 >= 0)) {
            throw new IllegalArgumentException(("limit < 0: " + j4).toString());
        }
        long j5 = j4 != Long.MAX_VALUE ? j4 + 1 : Long.MAX_VALUE;
        long jO = O((byte) 10, 0L, j5);
        if (jO != -1) {
            return c4.a.b(this, jO);
        }
        if (j5 < c0() && N(j5 - 1) == 13 && N(j5) == 10) {
            return c4.a.b(this, j5);
        }
        d dVar = new d();
        M(dVar, 0L, Math.min(32, c0()));
        throw new EOFException("\\n not found: limit=" + Math.min(c0(), j4) + " content=" + dVar.V().j() + (char) 8230);
    }

    @Override // b4.e
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public d t(int i4) {
        b0 b0VarF0 = f0(4);
        byte[] bArr = b0VarF0.f2300a;
        int i5 = b0VarF0.f2302c;
        int i6 = i5 + 1;
        bArr[i5] = (byte) ((i4 >>> 24) & 255);
        int i7 = i6 + 1;
        bArr[i6] = (byte) ((i4 >>> 16) & 255);
        int i8 = i7 + 1;
        bArr[i7] = (byte) ((i4 >>> 8) & 255);
        bArr[i8] = (byte) (i4 & 255);
        b0VarF0.f2302c = i8 + 1;
        b0(c0() + 4);
        return this;
    }

    @Override // b4.f
    public void o(long j4) throws EOFException {
        while (j4 > 0) {
            b0 b0Var = this.f2325b;
            if (b0Var == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j4, b0Var.f2302c - b0Var.f2301b);
            long j5 = iMin;
            b0(c0() - j5);
            j4 -= j5;
            int i4 = b0Var.f2301b + iMin;
            b0Var.f2301b = i4;
            if (i4 == b0Var.f2302c) {
                this.f2325b = b0Var.b();
                c0.b(b0Var);
            }
        }
    }

    @Override // b4.e
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public d q(int i4) {
        b0 b0VarF0 = f0(2);
        byte[] bArr = b0VarF0.f2300a;
        int i5 = b0VarF0.f2302c;
        int i6 = i5 + 1;
        bArr[i5] = (byte) ((i4 >>> 8) & 255);
        bArr[i6] = (byte) (i4 & 255);
        b0VarF0.f2302c = i6 + 1;
        b0(c0() + 2);
        return this;
    }

    @Override // b4.f
    public short p() throws IOException {
        if (c0() < 2) {
            throw new EOFException();
        }
        b0 b0Var = this.f2325b;
        e3.f.b(b0Var);
        int i4 = b0Var.f2301b;
        int i5 = b0Var.f2302c;
        if (i5 - i4 < 2) {
            return (short) (((H() & 255) << 8) | (H() & 255));
        }
        byte[] bArr = b0Var.f2300a;
        int i6 = i4 + 1;
        int i7 = i6 + 1;
        int i8 = ((bArr[i4] & 255) << 8) | (bArr[i6] & 255);
        b0(c0() - 2);
        if (i7 == i5) {
            this.f2325b = b0Var.b();
            c0.b(b0Var);
        } else {
            b0Var.f2301b = i7;
        }
        return (short) i8;
    }

    public d p0(String str, int i4, int i5, Charset charset) {
        e3.f.e(str, "string");
        e3.f.e(charset, "charset");
        if (!(i4 >= 0)) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i4).toString());
        }
        if (!(i5 >= i4)) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i5 + " < " + i4).toString());
        }
        if (!(i5 <= str.length())) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i5 + " > " + str.length()).toString());
        }
        if (e3.f.a(charset, j3.d.f4249b)) {
            return h(str, i4, i5);
        }
        String strSubstring = str.substring(i4, i5);
        e3.f.d(strSubstring, "substring(...)");
        byte[] bytes = strSubstring.getBytes(charset);
        e3.f.d(bytes, "getBytes(...)");
        return d(bytes, 0, bytes.length);
    }

    @Override // b4.e
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public d x(String str) {
        e3.f.e(str, "string");
        return h(str, 0, str.length());
    }

    @Override // b4.e
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public d h(String str, int i4, int i5) {
        char cCharAt;
        long jC0 = 0;
        long j4 = 0;
        e3.f.e(str, "string");
        if (!(i4 >= 0)) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i4).toString());
        }
        if (!(i5 >= i4)) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i5 + " < " + i4).toString());
        }
        if (!(i5 <= str.length())) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i5 + " > " + str.length()).toString());
        }
        while (i4 < i5) {
            char cCharAt2 = str.charAt(i4);
            if (cCharAt2 < 128) {
                b0 b0VarF0 = f0(1);
                byte[] bArr = b0VarF0.f2300a;
                int i6 = b0VarF0.f2302c - i4;
                int iMin = Math.min(i5, 8192 - i6);
                int i7 = i4 + 1;
                bArr[i4 + i6] = (byte) cCharAt2;
                while (true) {
                    i4 = i7;
                    if (i4 >= iMin || (cCharAt = str.charAt(i4)) >= 128) {
                        break;
                    }
                    i7 = i4 + 1;
                    bArr[i4 + i6] = (byte) cCharAt;
                }
                int i8 = b0VarF0.f2302c;
                int i9 = (i6 + i4) - i8;
                b0VarF0.f2302c = i8 + i9;
                b0(c0() + ((long) i9));
            } else {
                if (cCharAt2 < 2048) {
                    b0 b0VarF1 = f0(2);
                    byte[] bArr2 = b0VarF1.f2300a;
                    int i10 = b0VarF1.f2302c;
                    bArr2[i10] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i10 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    b0VarF1.f2302c = i10 + 2;
                    jC0 = c0();
                    j4 = 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    b0 b0VarF2 = f0(3);
                    byte[] bArr3 = b0VarF2.f2300a;
                    int i11 = b0VarF2.f2302c;
                    bArr3[i11] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i11 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i11 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    b0VarF2.f2302c = i11 + 3;
                    jC0 = c0();
                    j4 = 3;
                } else {
                    int i12 = i4 + 1;
                    char cCharAt3 = i12 < i5 ? str.charAt(i12) : (char) 0;
                    if (cCharAt2 <= 56319) {
                        if (56320 <= cCharAt3 && cCharAt3 < 57344) {
                            int i13 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                            b0 b0VarF3 = f0(4);
                            byte[] bArr4 = b0VarF3.f2300a;
                            int i14 = b0VarF3.f2302c;
                            bArr4[i14] = (byte) ((i13 >> 18) | 240);
                            bArr4[i14 + 1] = (byte) (((i13 >> 12) & 63) | 128);
                            bArr4[i14 + 2] = (byte) (((i13 >> 6) & 63) | 128);
                            bArr4[i14 + 3] = (byte) ((i13 & 63) | 128);
                            b0VarF3.f2302c = i14 + 4;
                            b0(c0() + 4);
                            i4 += 2;
                        }
                    }
                    B(63);
                    i4 = i12;
                }
                b0(jC0 + j4);
                i4++;
            }
        }
        return this;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        e3.f.e(byteBuffer, "sink");
        b0 b0Var = this.f2325b;
        if (b0Var == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), b0Var.f2302c - b0Var.f2301b);
        byteBuffer.put(b0Var.f2300a, b0Var.f2301b, iMin);
        int i4 = b0Var.f2301b + iMin;
        b0Var.f2301b = i4;
        this.f2326c -= (long) iMin;
        if (i4 == b0Var.f2302c) {
            this.f2325b = b0Var.b();
            c0.b(b0Var);
        }
        return iMin;
    }

    @Override // b4.f
    public int s() throws IOException {
        if (c0() < 4) {
            throw new EOFException();
        }
        b0 b0Var = this.f2325b;
        e3.f.b(b0Var);
        int i4 = b0Var.f2301b;
        int i5 = b0Var.f2302c;
        if (i5 - i4 < 4) {
            return ((H() & 255) << 24) | ((H() & 255) << 16) | ((H() & 255) << 8) | (H() & 255);
        }
        byte[] bArr = b0Var.f2300a;
        int i6 = i4 + 1;
        int i7 = i6 + 1;
        int i8 = ((bArr[i4] & 255) << 24) | ((bArr[i6] & 255) << 16);
        int i9 = i7 + 1;
        int i10 = i8 | ((bArr[i7] & 255) << 8);
        int i11 = i9 + 1;
        int i12 = i10 | (bArr[i9] & 255);
        b0(c0() - 4);
        if (i11 == i5) {
            this.f2325b = b0Var.b();
            c0.b(b0Var);
        } else {
            b0Var.f2301b = i11;
        }
        return i12;
    }

    @Override // b4.e
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public d r(int i4) {
        long jC0 = 0;
        long j4 = 0;
        if (i4 < 128) {
            B(i4);
        } else {
            if (i4 < 2048) {
                b0 b0VarF0 = f0(2);
                byte[] bArr = b0VarF0.f2300a;
                int i5 = b0VarF0.f2302c;
                bArr[i5] = (byte) ((i4 >> 6) | 192);
                bArr[i5 + 1] = (byte) ((i4 & 63) | 128);
                b0VarF0.f2302c = i5 + 2;
                jC0 = c0();
                j4 = 2;
            } else {
                boolean z4 = false;
                if (55296 <= i4 && i4 < 57344) {
                    z4 = true;
                }
                if (z4) {
                    B(63);
                } else if (i4 < 65536) {
                    b0 b0VarF1 = f0(3);
                    byte[] bArr2 = b0VarF1.f2300a;
                    int i6 = b0VarF1.f2302c;
                    bArr2[i6] = (byte) ((i4 >> 12) | 224);
                    bArr2[i6 + 1] = (byte) (((i4 >> 6) & 63) | 128);
                    bArr2[i6 + 2] = (byte) ((i4 & 63) | 128);
                    b0VarF1.f2302c = i6 + 3;
                    jC0 = c0();
                    j4 = 3;
                } else {
                    if (i4 > 1114111) {
                        throw new IllegalArgumentException("Unexpected code point: 0x" + b4.b.j(i4));
                    }
                    b0 b0VarF2 = f0(4);
                    byte[] bArr3 = b0VarF2.f2300a;
                    int i7 = b0VarF2.f2302c;
                    bArr3[i7] = (byte) ((i4 >> 18) | 240);
                    bArr3[i7 + 1] = (byte) (((i4 >> 12) & 63) | 128);
                    bArr3[i7 + 2] = (byte) (((i4 >> 6) & 63) | 128);
                    bArr3[i7 + 3] = (byte) ((i4 & 63) | 128);
                    b0VarF2.f2302c = i7 + 4;
                    jC0 = c0();
                    j4 = 4;
                }
            }
            b0(jC0 + j4);
        }
        return this;
    }

    public String toString() {
        return d0().toString();
    }

    @Override // b4.g0
    public long u(d dVar, long j4) {
        e3.f.e(dVar, "sink");
        if (!(j4 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j4).toString());
        }
        if (c0() == 0) {
            return -1L;
        }
        if (j4 > c0()) {
            j4 = c0();
        }
        dVar.F(this, j4);
        return j4;
    }

    @Override // b4.f
    public String v() throws IOException {
        return n(Long.MAX_VALUE);
    }

    @Override // b4.f
    public void w(long j4) throws EOFException {
        if (this.f2326c < j4) {
            throw new EOFException();
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        e3.f.e(byteBuffer, "source");
        int iRemaining = byteBuffer.remaining();
        int i4 = iRemaining;
        while (i4 > 0) {
            b0 b0VarF0 = f0(1);
            int iMin = Math.min(i4, 8192 - b0VarF0.f2302c);
            byteBuffer.get(b0VarF0.f2300a, b0VarF0.f2302c, iMin);
            i4 -= iMin;
            b0VarF0.f2302c += iMin;
        }
        this.f2326c += (long) iRemaining;
        return iRemaining;
    }

    @Override // b4.f
    public int y() throws IOException {
        return b4.b.f(s());
    }

    @Override // b4.f
    public boolean z() {
        return this.f2326c == 0;
    }
}
