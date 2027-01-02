package j0;

import java.util.concurrent.Executor;

public abstract class b {

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f4179a = new k0.c();
    }

    public static b a() {
        if (c.a("PROXY_OVERRIDE")) {
            return a.f4179a;
        }
        throw new UnsupportedOperationException("Proxy override not supported");
    }

    public abstract void b(j0.a aVar, Executor executor, Runnable runnable);
}
