package t2;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p[] f5964a = new p[1];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f5965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f5966c;

    public static synchronized p c() {
        p pVarE;
        pVarE = e();
        if (pVarE == null) {
            f5965b = true;
            if (f5966c == null) {
                f5966c = new a();
            }
            pVarE = f5966c.d();
            f5965b = false;
        }
        return pVarE;
    }

    public static void d(final Executor executor, final s2.b.InterfaceC0076b interfaceC0076b) {
        p pVarE = e();
        if (pVarE != null) {
            i(pVarE, executor, interfaceC0076b);
        } else {
            s2.b.f5886b.execute(new Runnable() { // from class: t2.e
                @Override // java.lang.Runnable
                public final void run() {
                    g.f(executor, interfaceC0076b);
                }
            });
        }
    }

    public static p e() {
        p pVar;
        p[] pVarArr = f5964a;
        synchronized (pVarArr) {
            pVar = pVarArr[0];
            if (pVar != null && pVar.L() < 0) {
                pVarArr[0] = null;
            }
        }
        return pVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f(Executor executor, s2.b.InterfaceC0076b interfaceC0076b) {
        try {
            i(c(), executor, interfaceC0076b);
        } catch (s2.a unused) {
        }
    }

    public static s2.b.d h(boolean z4, String... strArr) {
        return new k(z4).M(strArr);
    }

    private static void i(final s2.b bVar, Executor executor, final s2.b.InterfaceC0076b interfaceC0076b) {
        if (executor == null) {
            interfaceC0076b.a(bVar);
        } else {
            executor.execute(new Runnable() { // from class: t2.f
                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC0076b.a(bVar);
                }
            });
        }
    }

    public static synchronized void j(s2.b.a aVar) {
        if (f5965b || e() != null) {
            throw new IllegalStateException("The main shell was already created");
        }
        f5966c = (a) aVar;
    }

    static synchronized void k(p pVar) {
        if (f5965b) {
            p[] pVarArr = f5964a;
            synchronized (pVarArr) {
                pVarArr[0] = pVar;
            }
        }
    }
}
