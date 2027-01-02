package x3;

import java.util.List;
import javax.net.ssl.SSLSocket;
import l3.z;

/**
 * BouncyCastle TLS provider probe. The original APK did not bundle the
 * BouncyCastle JSSE provider, so this platform adapter is never selected.
 */
public final class g implements j {

    public static final b f6510a = new b(null);
    private static final pkg_i.a f6511b = new a();

    public static final class a implements pkg_i.a {
        a() {
        }

        @Override // x3.i.a
        public boolean a(SSLSocket sSLSocket) {
            return false;
        }

        @Override // x3.i.a
        public j b(SSLSocket sSLSocket) {
            return new g();
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(e3.d dVar) {
            this();
        }

        public final pkg_i.a a() {
            return g.f6511b;
        }
    }

    @Override // x3.j
    public boolean a(SSLSocket sSLSocket) {
        return false;
    }

    @Override // x3.j
    public boolean b() {
        return false;
    }

    @Override // x3.j
    public String c(SSLSocket sSLSocket) {
        return null;
    }

    @Override // x3.j
    public void d(SSLSocket sSLSocket, String str, List<? extends z> list) {
    }
}
