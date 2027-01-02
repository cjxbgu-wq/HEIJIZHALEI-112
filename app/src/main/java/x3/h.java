package x3;

import java.util.List;
import javax.net.ssl.SSLSocket;
import l3.z;

/**
 * Conscrypt TLS provider probe. The original APK did not bundle Conscrypt,
 * so this platform adapter is never selected.
 */
public final class h implements j {

    public static final b f6512a = new b(null);
    private static final pkg_i.a f6513b = new a();

    public static final class a implements pkg_i.a {
        a() {
        }

        @Override // x3.i.a
        public boolean a(SSLSocket sSLSocket) {
            return false;
        }

        @Override // x3.i.a
        public j b(SSLSocket sSLSocket) {
            return new h();
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(e3.d dVar) {
            this();
        }

        public final pkg_i.a a() {
            return h.f6513b;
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
