package m3;

import b4.g0;
import b4.h0;
import j3.v;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import l3.b0;
import l3.c0;
import l3.d0;
import l3.u;
import l3.y;
import v2.w;

public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f5209a = p.k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b0 f5210b = p.l();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d0 f5211c = p.m();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final TimeZone f5212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f5213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f5214f;

    static {
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        e3.f.b(timeZone);
        f5212d = timeZone;
        f5213e = false;
        String name = y.class.getName();
        e3.f.d(name, "getName(...)");
        f5214f = v.e0(v.d0(name, "okhttp3."), "Client");
    }

    public static final l3.s.c c(final l3.s sVar) {
        e3.f.e(sVar, "<this>");
        return new l3.s.c() { // from class: m3.r
            @Override // l3.s.c
            public final l3.s a(l3.e eVar) {
                return s.d(sVar, eVar);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l3.s d(l3.s sVar, l3.e eVar) {
        e3.f.e(sVar, "$this_asFactory");
        e3.f.e(eVar, "it");
        return sVar;
    }

    public static final boolean e(l3.v vVar, l3.v vVar2) {
        e3.f.e(vVar, "<this>");
        e3.f.e(vVar2, "other");
        return e3.f.a(vVar.j(), vVar2.j()) && vVar.o() == vVar2.o() && e3.f.a(vVar.s(), vVar2.s());
    }

    public static final void f(Socket socket) {
        e3.f.e(socket, "<this>");
        try {
            socket.close();
        } catch (AssertionError e4) {
            throw e4;
        } catch (RuntimeException e5) {
            if (!e3.f.a(e5.getMessage(), "bio == null")) {
                throw e5;
            }
        } catch (Exception unused) {
        }
    }

    public static final boolean g(g0 g0Var, int i4, TimeUnit timeUnit) {
        e3.f.e(g0Var, "<this>");
        e3.f.e(timeUnit, "timeUnit");
        try {
            return m(g0Var, i4, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static final String h(String str, Object... objArr) {
        e3.f.e(str, "format");
        e3.f.e(objArr, "args");
        e3.n nVar = e3.n.f3633a;
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        String str2 = String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        e3.f.d(str2, "format(...)");
        return str2;
    }

    public static final long i(c0 c0Var) {
        e3.f.e(c0Var, "<this>");
        String strA = c0Var.S().a("Content-Length");
        if (strA != null) {
            return p.D(strA, -1L);
        }
        return -1L;
    }

    @SafeVarargs
    public static final <T> List<T> j(T... tArr) {
        e3.f.e(tArr, "elements");
        Object[] objArr = (Object[]) tArr.clone();
        List<T> listUnmodifiableList = (List<T>) (List<?>) Collections.unmodifiableList(v2.o.l(Arrays.copyOf(objArr, objArr.length)));
        e3.f.d(listUnmodifiableList, "unmodifiableList(...)");
        return listUnmodifiableList;
    }

    public static final boolean k(Socket socket, b4.f fVar) {
        e3.f.e(socket, "<this>");
        e3.f.e(fVar, "source");
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                return !fVar.z();
            } finally {
                socket.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public static final Charset l(b4.f fVar, Charset charset) {
        e3.f.e(fVar, "<this>");
        e3.f.e(charset, "default");
        int iK;
        try {
            iK = fVar.k(p.n());
        } catch (java.io.IOException e4) {
            throw e3.Throwables.sneaky(e4);
        }
        if (iK == -1) {
            return charset;
        }
        if (iK == 0) {
            return j3.d.f4249b;
        }
        if (iK == 1) {
            return j3.d.f4251d;
        }
        if (iK == 2) {
            return j3.d.f4252e;
        }
        if (iK == 3) {
            return j3.d.f4248a.a();
        }
        if (iK == 4) {
            return j3.d.f4248a.b();
        }
        throw new AssertionError();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0063 A[PHI: r12
  0x0063: PHI (r12v6 boolean) = (r12v5 boolean), (r12v10 boolean) binds: [B:23:0x0085, B:13:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Undo finally extract visitor
    java.lang.NullPointerException: Cannot invoke "Object.hashCode()" because "this.second" is null
    	at jadx.core.utils.Pair.hashCode(Pair.java:35)
    	at java.base/java.util.HashMap.hash(Unknown Source)
    	at java.base/java.util.HashMap.getNode(Unknown Source)
    	at java.base/java.util.HashMap.containsKey(Unknown Source)
    	at jadx.core.dex.visitors.finaly.traverser.state.TraverserGlobalCommonState.hasBlocksBeenCached(TraverserGlobalCommonState.java:35)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.MergePathActivePathTraverserHandler.handle(MergePathActivePathTraverserHandler.java:174)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.AbstractActivePathTraverserHandler.process(AbstractActivePathTraverserHandler.java:19)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.processHandlerImplementations(TraverserController.java:43)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.advance(TraverserController.java:156)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.process(TraverserController.java:79)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.findCommonInsns(MarkFinallyVisitor.java:404)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.extractFinally(MarkFinallyVisitor.java:284)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.processTryBlock(MarkFinallyVisitor.java:202)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.visit(MarkFinallyVisitor.java:135)
     */
    public static final boolean m(g0 g0Var, int i4, TimeUnit timeUnit) throws java.io.IOException {
        boolean z4;
        e3.f.e(g0Var, "<this>");
        e3.f.e(timeUnit, "timeUnit");
        long jNanoTime = System.nanoTime();
        long jC = g0Var.b().e() ? g0Var.b().c() - jNanoTime : Long.MAX_VALUE;
        g0Var.b().d(Math.min(jC, timeUnit.toNanos(i4)) + jNanoTime);
        try {
            b4.d dVar = new b4.d();
            while (g0Var.u(dVar, 8192L) != -1) {
                dVar.I();
            }
            z4 = true;
            if (jC == Long.MAX_VALUE) {
                g0Var.b().a();
            } else {
                g0Var.b().d(jNanoTime + jC);
            }
        } catch (InterruptedIOException unused) {
            z4 = false;
            if (jC != Long.MAX_VALUE) {
                g0Var.b().d(jNanoTime + jC);
            }
        } catch (Throwable th) {
            h0 h0VarB = g0Var.b();
            if (jC == Long.MAX_VALUE) {
                h0VarB.a();
            } else {
                h0VarB.d(jNanoTime + jC);
            }
            throw e3.Throwables.sneaky(th);
        }
        return z4;
    }

    public static final ThreadFactory n(final String str, final boolean z4) {
        e3.f.e(str, "name");
        return new ThreadFactory() { // from class: m3.q
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return s.o(str, z4, runnable);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread o(String str, boolean z4, Runnable runnable) {
        e3.f.e(str, "$name");
        Thread thread = new Thread(runnable, str);
        thread.setDaemon(z4);
        return thread;
    }

    public static final List<t3.d> p(u uVar) {
        e3.f.e(uVar, "<this>");
        g3.f fVarH = g3.l.h(0, uVar.size());
        ArrayList arrayList = new ArrayList(v2.p.r(fVarH, 10));
        Iterator<Integer> it = fVarH.iterator();
        while (it.hasNext()) {
            int iA = ((v2.b0) it).a();
            arrayList.add(new t3.d(uVar.c(iA), uVar.e(iA)));
        }
        return arrayList;
    }

    public static final u q(List<t3.d> list) {
        e3.f.e(list, "<this>");
        u.a aVar = new u.a();
        for (t3.d dVar : list) {
            aVar.c(dVar.a().D(), dVar.b().D());
        }
        return aVar.d();
    }

    public static final String r(l3.v vVar, boolean z4) {
        String strJ;
        e3.f.e(vVar, "<this>");
        if (v.C(vVar.j(), ":", false, 2, null)) {
            strJ = '[' + vVar.j() + ']';
        } else {
            strJ = vVar.j();
        }
        if (!z4 && vVar.o() == a.b(vVar.s())) {
            return strJ;
        }
        return strJ + ':' + vVar.o();
    }

    public static /* synthetic */ String s(l3.v vVar, boolean z4, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            z4 = false;
        }
        return r(vVar, z4);
    }

    public static final <T> List<T> t(List<? extends T> list) {
        e3.f.e(list, "<this>");
        List<T> listUnmodifiableList = Collections.unmodifiableList(w.P(list));
        e3.f.d(listUnmodifiableList, "unmodifiableList(...)");
        return listUnmodifiableList;
    }
}
