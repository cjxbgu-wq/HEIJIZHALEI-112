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

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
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

    /* JADX WARN: Code duplicated, block: B:28:0x00a1 A[Catch: IOException -> 0x00a8, TRY_LEAVE, TryCatch #0 {IOException -> 0x00a8, blocks: (B:15:0x0059, B:17:0x005f, B:26:0x009b, B:28:0x00a1, B:18:0x0070, B:19:0x0081, B:21:0x008e), top: B:76:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22, types: [l3.c0$a] */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.Object, l3.c0$a] */
    /* JADX WARN: Type inference failed for: r9v5, types: [l3.c0$a] */
    @Override // l3.w
    public c0 a(w.a aVar) throws IOException {
        ?? A;
        boolean z4;
        ?? Q;
        ?? r9;
        e3.f.e(aVar, "chain");
        g gVar = (g) aVar;
        q3.c cVarH = gVar.h();
        e3.f.b(cVarH);
        a0 a0VarJ = gVar.j();
        b0 b0VarA = a0VarJ.a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            cVarH.v(a0VarJ);
            A = f.a(a0VarJ.g());
            try {
                if (A == 0 || b0VarA == null) {
                    cVarH.o();
                    A = 0;
                    z4 = true;
                } else {
                    if (u.l("100-continue", a0VarJ.d("Expect"), true)) {
                        cVarH.f();
                        A = cVarH.q(true);
                        try {
                            cVarH.s();
                            z4 = false;
                            r9 = A;
                        } catch (IOException e4) {
                            e = e4;
                            z4 = true;
                            if (!(e instanceof t3.a)) {
                                throw e;
                            }
                            if (!cVarH.k()) {
                                Q = A;
                                throw e;
                            }
                        }
                    } else {
                        r9 = 0;
                        z4 = true;
                    }
                    if (r9 != 0) {
                        cVarH.o();
                        if (!cVarH.h().q()) {
                            A = r9;
                            cVarH.n();
                            A = r9;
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
                    A = r9;
                    if (!b0VarA.d()) {
                        A = r9;
                        A = r9;
                        A = r9;
                        cVarH.e();
                    }
                } else {
                    A = r9;
                    A = r9;
                    A = r9;
                    cVarH.e();
                }
                A = r9;
                e = null;
                Q = A;
            } catch (IOException e5) {
                e = e5;
                if (!(e instanceof t3.a)) {
                    throw e;
                }
                if (!cVarH.k()) {
                    Q = A;
                    throw e;
                }
            }
        } catch (IOException e6) {
            e = e6;
            A = 0;
        }
        if (Q == 0) {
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
