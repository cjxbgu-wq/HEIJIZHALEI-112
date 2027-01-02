package r3;

import b4.t;
import j3.u;
import java.io.IOException;
import java.net.ProtocolException;
import l3.a0;
import l3.b0;
import l3.c0;
import l3.w;
import m3.o;

public final class b implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f5858a;

    public b(boolean z4) {
        this.f5858a = z4;
    }

    private final boolean b(int i4, q3.c cVar) {
        if (i4 != 100) {
            if (!(102 <= i4 && i4 < 200)) {
                return false;
            }
        }
        return true;
    }

    @Override // l3.w
    public c0 a(w.a aVar) throws java.io.IOException {
        try {
            return a0(aVar);
        } catch (IOException e) {
            throw e3.Throwables.sneaky(e);
        }
    }

    public c0 a0(w.a aVar) throws IOException {
        boolean hasRequestBody;
        boolean z4 = true;
        c0.a responseBuilder = null;
        IOException e = null;
        e3.f.e(aVar, "chain");
        g gVar = (g) aVar;
        q3.c cVarH = gVar.h();
        e3.f.b(cVarH);
        a0 a0VarJ = gVar.j();
        b0 b0VarA = a0VarJ.a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            cVarH.v(a0VarJ);
            hasRequestBody = f.a(a0VarJ.g());
            try {
                if (!hasRequestBody || b0VarA == null) {
                    cVarH.o();
                    z4 = true;
                } else {
                    if (u.l("100-continue", a0VarJ.d("Expect"), true)) {
                        cVarH.f();
                        try {
                            responseBuilder = cVarH.q(true);
                            cVarH.s();
                            z4 = false;
                        } catch (IOException e4) {
                            z4 = true;
                            if (!(e4 instanceof t3.a)) {
                                throw e4;
                            }
                            if (!cVarH.k()) {
                                throw e4;
                            }
                        }
                    } else {
                        responseBuilder = null;
                        z4 = true;
                    }
                    if (responseBuilder != null) {
                        cVarH.o();
                        if (!cVarH.h().q()) {
                            cVarH.n();
                        }
                    } else if (b0VarA.d()) {
                        cVarH.f();
                        b0VarA.f(t.a(cVarH.c(a0VarJ, true)));
                    } else {
                        b4.e eVarA = t.a(cVarH.c(a0VarJ, false));
                        b0VarA.f(eVarA);
                        eVarA.close();
                    }
                }
                if (b0VarA != null) {
                    if (!b0VarA.d()) {
                        cVarH.e();
                    }
                } else {
                    cVarH.e();
                }
                e = null;
            } catch (IOException e5) {
                if (!(e5 instanceof t3.a)) {
                    throw e5;
                }
                if (!cVarH.k()) {
                    throw e5;
                }
            }
        } catch (IOException e6) {
            responseBuilder = null;
        }
        c0.a Q = responseBuilder;
        if (Q == null) {
            try {
                Q = cVarH.q(false);
                e3.f.b(Q);
                if (z4) {
                    cVarH.s();
                    z4 = false;
                }
            } catch (IOException e7) {
                if (e == null) {
                    throw e7;
                }
                u2.b.a(e, e7);
                throw e;
            }
        }
        c0 c0VarC = Q.q(a0VarJ).h(cVarH.h().m()).r(jCurrentTimeMillis).p(System.currentTimeMillis()).c();
        int iM = c0VarC.M();
        if (b(iM, cVarH)) {
            c0.a aVarQ = cVarH.q(false);
            e3.f.b(aVarQ);
            if (z4) {
                cVarH.s();
            }
            c0VarC = aVarQ.q(a0VarJ).h(cVarH.h().m()).r(jCurrentTimeMillis).p(System.currentTimeMillis()).c();
            iM = c0VarC.M();
        }
        cVarH.r(c0VarC);
        c0 c0VarU = (this.f5858a && iM == 101) ? o.u(c0VarC) : c0VarC.V().b(cVarH.p(c0VarC)).c();
        if (u.l("close", c0VarU.Z().d("Connection"), true) || u.l("close", c0.R(c0VarU, "Connection", null, 2, null), true)) {
            cVarH.n();
        }
        if ((iM != 204 && iM != 205) || c0VarU.I().J() <= 0) {
            return c0VarU;
        }
        throw new ProtocolException("HTTP " + iM + " had non-zero Content-Length: " + c0VarU.I().J());
    }
}
