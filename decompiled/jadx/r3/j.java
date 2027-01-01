package r3;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import l3.a0;
import l3.b0;
import l3.c0;
import l3.e0;
import l3.v;
import l3.w;
import l3.y;
import m3.p;
import m3.s;
import v2.o;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class j implements w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f5878b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y f5879a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(e3.d dVar) {
            this();
        }
    }

    public j(y yVar) {
        e3.f.e(yVar, "client");
        this.f5879a = yVar;
    }

    private final a0 b(c0 c0Var, String str) {
        String strR;
        v vVarR;
        b0 b0VarA = null;
        if (!this.f5879a.o() || (strR = c0.R(c0Var, "Location", null, 2, null)) == null || (vVarR = c0Var.Z().i().r(strR)) == null) {
            return null;
        }
        if (!e3.f.a(vVarR.s(), c0Var.Z().i().s()) && !this.f5879a.p()) {
            return null;
        }
        a0.a aVarH = c0Var.Z().h();
        if (f.a(str)) {
            int iM = c0Var.M();
            f fVar = f.f5864a;
            boolean z4 = fVar.c(str) || iM == 308 || iM == 307;
            if (fVar.b(str) && iM != 308 && iM != 307) {
                str = "GET";
            } else if (z4) {
                b0VarA = c0Var.Z().a();
            }
            aVarH.j(str, b0VarA);
            if (!z4) {
                aVarH.l("Transfer-Encoding");
                aVarH.l("Content-Length");
                aVarH.l("Content-Type");
            }
        }
        if (!s.e(c0Var.Z().i(), vVarR)) {
            aVarH.l("Authorization");
        }
        return aVarH.q(vVarR).b();
    }

    private final a0 c(c0 c0Var, q3.c cVar) throws ProtocolException {
        q3.i iVarH;
        e0 e0VarT = (cVar == null || (iVarH = cVar.h()) == null) ? null : iVarH.t();
        int iM = c0Var.M();
        String strG = c0Var.Z().g();
        if (iM != 307 && iM != 308) {
            if (iM == 401) {
                return this.f5879a.c().a(e0VarT, c0Var);
            }
            if (iM == 421) {
                b0 b0VarA = c0Var.Z().a();
                if ((b0VarA != null && b0VarA.e()) || cVar == null || !cVar.l()) {
                    return null;
                }
                cVar.h().s();
                return c0Var.Z();
            }
            if (iM == 503) {
                c0 c0VarW = c0Var.W();
                if ((c0VarW == null || c0VarW.M() != 503) && g(c0Var, Integer.MAX_VALUE) == 0) {
                    return c0Var.Z();
                }
                return null;
            }
            if (iM == 407) {
                e3.f.b(e0VarT);
                if (e0VarT.b().type() == Proxy.Type.HTTP) {
                    return this.f5879a.z().a(e0VarT, c0Var);
                }
                throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
            }
            if (iM == 408) {
                if (!this.f5879a.C()) {
                    return null;
                }
                b0 b0VarA2 = c0Var.Z().a();
                if (b0VarA2 != null && b0VarA2.e()) {
                    return null;
                }
                c0 c0VarW2 = c0Var.W();
                if ((c0VarW2 == null || c0VarW2.M() != 408) && g(c0Var, 0) <= 0) {
                    return c0Var.Z();
                }
                return null;
            }
            switch (iM) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        return b(c0Var, strG);
    }

    private final boolean d(IOException iOException, boolean z4) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            return (iOException instanceof SocketTimeoutException) && !z4;
        }
        return (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    private final boolean e(IOException iOException, q3.h hVar, a0 a0Var, boolean z4) {
        if (this.f5879a.C()) {
            return !(z4 && f(iOException, a0Var)) && d(iOException, z4) && hVar.z();
        }
        return false;
    }

    private final boolean f(IOException iOException, a0 a0Var) {
        b0 b0VarA = a0Var.a();
        return (b0VarA != null && b0VarA.e()) || (iOException instanceof FileNotFoundException);
    }

    private final int g(c0 c0Var, int i4) {
        String strR = c0.R(c0Var, "Retry-After", null, 2, null);
        if (strR == null) {
            return i4;
        }
        if (!new j3.j("\\d+").b(strR)) {
            return Integer.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strR);
        e3.f.d(numValueOf, "valueOf(...)");
        return numValueOf.intValue();
    }

    @Override // l3.w
    public c0 a(w.a aVar) {
        e3.f.e(aVar, "chain");
        g gVar = (g) aVar;
        a0 a0VarJ = gVar.j();
        q3.h hVarG = gVar.g();
        List listI = o.i();
        c0 c0VarC = null;
        boolean z4 = true;
        int i4 = 0;
        while (true) {
            hVarG.j(a0VarJ, z4, gVar);
            try {
                if (hVarG.u()) {
                    throw new IOException("Canceled");
                }
                try {
                    c0VarC = gVar.a(a0VarJ).V().q(a0VarJ).n(c0VarC != null ? m3.o.u(c0VarC) : null).c();
                    q3.c cVarP = hVarG.p();
                    a0 a0VarC = c(c0VarC, cVarP);
                    if (a0VarC == null) {
                        if (cVarP != null && cVarP.m()) {
                            hVarG.A();
                        }
                        hVarG.k(false);
                        return c0VarC;
                    }
                    b0 b0VarA = a0VarC.a();
                    if (b0VarA != null && b0VarA.e()) {
                        hVarG.k(false);
                        return c0VarC;
                    }
                    p.f(c0VarC.I());
                    i4++;
                    if (i4 > 20) {
                        throw new ProtocolException("Too many follow-up requests: " + i4);
                    }
                    hVarG.k(true);
                    a0VarJ = a0VarC;
                    z4 = true;
                } catch (IOException e4) {
                    if (!e(e4, hVarG, a0VarJ, !(e4 instanceof t3.a))) {
                        throw p.H(e4, listI);
                    }
                    listI = v2.w.H(listI, e4);
                    hVarG.k(true);
                    z4 = false;
                }
            } catch (Throwable th) {
                hVarG.k(true);
                throw th;
            }
        }
    }
}
