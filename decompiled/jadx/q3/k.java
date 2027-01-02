package q3;

import java.io.IOException;
import java.net.Socket;
import java.net.UnknownServiceException;
import java.util.List;
import l3.a0;
import l3.c0;
import l3.e0;
import l3.v;
import l3.y;
import l3.z;
import m3.s;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class k implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y f5726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l3.a f5727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f5728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r3.g f5729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l3.k f5730e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f5731f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private o.b f5732g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private o f5733h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private e0 f5734i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final v2.e<n.b> f5735j;

    public k(y yVar, l3.a aVar, h hVar, r3.g gVar, l3.k kVar) {
        e3.f.e(yVar, "client");
        e3.f.e(aVar, "address");
        e3.f.e(hVar, "call");
        e3.f.e(gVar, "chain");
        e3.f.e(kVar, "connectionListener");
        this.f5726a = yVar;
        this.f5727b = aVar;
        this.f5728c = hVar;
        this.f5729d = gVar;
        this.f5730e = kVar;
        this.f5731f = !e3.f.a(gVar.j().g(), "GET");
        this.f5735j = new v2.e<>();
    }

    private final a0 h(e0 e0Var) {
        a0 a0VarB = new a0.a().q(e0Var.a().l()).j("CONNECT", null).h("Host", s.r(e0Var.a().l(), true)).h("Proxy-Connection", "Keep-Alive").h("User-Agent", "okhttp/5.0.0-alpha.12").b();
        a0 a0VarA = e0Var.a().h().a(e0Var, new c0.a().q(a0VarB).o(z.HTTP_1_1).e(407).l("Preemptive Authenticate").r(-1L).p(-1L).i("Proxy-Authenticate", "OkHttp-Preemptive").c());
        return a0VarA == null ? a0VarB : a0VarA;
    }

    private final b i() throws IOException {
        e0 e0Var = this.f5734i;
        if (e0Var != null) {
            this.f5734i = null;
            return k(this, e0Var, null, 2, null);
        }
        o.b bVar = this.f5732g;
        if (bVar != null && bVar.b()) {
            return k(this, bVar.c(), null, 2, null);
        }
        o oVar = this.f5733h;
        if (oVar == null) {
            oVar = new o(e(), this.f5728c.l().q(), this.f5728c, this.f5726a.n(), this.f5728c.n());
            this.f5733h = oVar;
        }
        if (!oVar.a()) {
            throw new IOException("exhausted all routes");
        }
        o.b bVarC = oVar.c();
        this.f5732g = bVarC;
        if (this.f5728c.u()) {
            throw new IOException("Canceled");
        }
        return j(bVarC.c(), bVarC.a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ b k(k kVar, e0 e0Var, List list, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            list = null;
        }
        return kVar.j(e0Var, list);
    }

    private final l l() {
        Socket socketY;
        boolean z4;
        i iVarM = this.f5728c.m();
        if (iVarM == null) {
            return null;
        }
        boolean zP = iVarM.p(this.f5731f);
        synchronized (iVarM) {
            try {
                if (zP) {
                    socketY = (iVarM.k() || !c(iVarM.t().a().l())) ? this.f5728c.y() : null;
                    z4 = false;
                } else {
                    z4 = !iVarM.k();
                    iVarM.w(true);
                    socketY = this.f5728c.y();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.f5728c.m() != null) {
            if (socketY == null) {
                return new l(iVarM);
            }
            throw new IllegalStateException("Check failed.".toString());
        }
        if (socketY != null) {
            s.f(socketY);
        }
        this.f5728c.n().k(this.f5728c, iVarM);
        iVarM.i().g(iVarM, this.f5728c);
        if (socketY != null) {
            iVarM.i().f(iVarM);
        } else if (z4) {
            iVarM.i().h(iVarM);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ l n(k kVar, b bVar, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            bVar = null;
        }
        if ((i4 & 2) != 0) {
            list = null;
        }
        return kVar.m(bVar, list);
    }

    private final e0 o(i iVar) {
        e0 e0VarT;
        synchronized (iVar) {
            e0VarT = null;
            if (iVar.l() == 0 && iVar.k() && s.e(iVar.t().a().l(), e().l())) {
                e0VarT = iVar.t();
            }
        }
        return e0VarT;
    }

    @Override // q3.n
    public v2.e<n.b> a() {
        return this.f5735j;
    }

    @Override // q3.n
    public n.b b() throws IOException {
        l lVarL = l();
        if (lVarL != null) {
            return lVarL;
        }
        l lVarN = n(this, null, null, 3, null);
        if (lVarN != null) {
            return lVarN;
        }
        if (!a().isEmpty()) {
            return a().l();
        }
        b bVarI = i();
        l lVarM = m(bVarI, bVarI.p());
        return lVarM != null ? lVarM : bVarI;
    }

    @Override // q3.n
    public boolean c(v vVar) {
        e3.f.e(vVar, "url");
        v vVarL = e().l();
        return vVar.o() == vVarL.o() && e3.f.a(vVar.j(), vVarL.j());
    }

    @Override // q3.n
    public l3.a e() {
        return this.f5727b;
    }

    @Override // q3.n
    public boolean f(i iVar) {
        o oVar;
        e0 e0VarO;
        if ((!a().isEmpty()) || this.f5734i != null) {
            return true;
        }
        if (iVar != null && (e0VarO = o(iVar)) != null) {
            this.f5734i = e0VarO;
            return true;
        }
        o.b bVar = this.f5732g;
        boolean z4 = false;
        if (bVar != null && bVar.b()) {
            z4 = true;
        }
        if (z4 || (oVar = this.f5733h) == null) {
            return true;
        }
        return oVar.a();
    }

    @Override // q3.n
    public boolean g() {
        return this.f5728c.u();
    }

    public final b j(e0 e0Var, List<e0> list) throws UnknownServiceException {
        e3.f.e(e0Var, "route");
        if (e0Var.a().k() == null) {
            if (!e0Var.a().b().contains(l3.m.f4746k)) {
                throw new UnknownServiceException("CLEARTEXT communication not enabled for client");
            }
            String strJ = e0Var.a().l().j();
            if (!w3.h.f6456a.g().i(strJ)) {
                throw new UnknownServiceException("CLEARTEXT communication to " + strJ + " not permitted by network security policy");
            }
        } else if (e0Var.a().f().contains(z.H2_PRIOR_KNOWLEDGE)) {
            throw new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS");
        }
        return new b(this.f5726a, this.f5728c, this.f5729d, this, e0Var, list, 0, e0Var.c() ? h(e0Var) : null, -1, false, this.f5730e);
    }

    public final l m(b bVar, List<e0> list) {
        i iVarA = this.f5726a.h().b().a(this.f5731f, e(), this.f5728c, list, bVar != null && bVar.b());
        if (iVarA == null) {
            return null;
        }
        if (bVar != null) {
            this.f5734i = bVar.c();
            bVar.i();
        }
        this.f5728c.n().j(this.f5728c, iVarA);
        iVarA.i().e(iVarA, this.f5728c);
        return new l(iVarA);
    }
}
