package l3;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

public abstract class d0 implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f4640b = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(e3.d dVar) {
            this();
        }

        public static /* synthetic */ d0 c(a aVar, byte[] bArr, x xVar, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                xVar = null;
            }
            return aVar.b(bArr, xVar);
        }

        public final d0 a(b4.f fVar, x xVar, long j4) {
            e3.f.e(fVar, "<this>");
            return m3.n.a(fVar, xVar, j4);
        }

        public final d0 b(byte[] bArr, x xVar) {
            e3.f.e(bArr, "<this>");
            return m3.n.c(bArr, xVar);
        }
    }

    private final Charset I() {
        return m3.c.a(K());
    }

    public abstract long J();

    public abstract x K();

    public abstract b4.f L();

    public final String M() throws IOException {
        b4.f fVarL = L();
        try {
            String strE = fVarL.E(m3.s.l(fVarL, I()));
            c3.a.a(fVarL, null);
            return strE;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                c3.a.a(fVarL, th);
                throw th2;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m3.n.b(this);
    }

    public final InputStream i() {
        try {
            return L().G();
        } catch (IOException e) {
            throw e3.Throwables.sneaky(e);
        }
    }
}
