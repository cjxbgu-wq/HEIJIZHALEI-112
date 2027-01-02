package o3;

import e3.d;
import e3.f;
import l3.a0;
import l3.c;
import l3.c0;
import l3.e;
import l3.s;
import l3.u;
import l3.w;
import l3.z;
import m3.o;
import m3.p;
import q3.h;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class a implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0063a f5378a = new C0063a(null);

    /* JADX INFO: renamed from: o3.a$a, reason: collision with other inner class name */
    public static final class C0063a {
        private C0063a() {
        }

        public /* synthetic */ C0063a(d dVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final u b(u uVar, u uVar2) {
            u.a aVar = new u.a();
            int size = uVar.size();
            for (int i4 = 0; i4 < size; i4++) {
                String strC = uVar.c(i4);
                String strE = uVar.e(i4);
                if ((!j3.u.l("Warning", strC, true) || !j3.u.x(strE, "1", false, 2, null)) && (c(strC) || !d(strC) || uVar2.a(strC) == null)) {
                    aVar.c(strC, strE);
                }
            }
            int size2 = uVar2.size();
            for (int i5 = 0; i5 < size2; i5++) {
                String strC2 = uVar2.c(i5);
                if (!c(strC2) && d(strC2)) {
                    aVar.c(strC2, uVar2.e(i5));
                }
            }
            return aVar.d();
        }

        private final boolean c(String str) {
            return j3.u.l("Content-Length", str, true) || j3.u.l("Content-Encoding", str, true) || j3.u.l("Content-Type", str, true);
        }

        private final boolean d(String str) {
            return (j3.u.l("Connection", str, true) || j3.u.l("Keep-Alive", str, true) || j3.u.l("Proxy-Authenticate", str, true) || j3.u.l("Proxy-Authorization", str, true) || j3.u.l("TE", str, true) || j3.u.l("Trailers", str, true) || j3.u.l("Transfer-Encoding", str, true) || j3.u.l("Upgrade", str, true)) ? false : true;
        }
    }

    public a(c cVar) {
    }

    @Override // l3.w
    public c0 a(w.a aVar) {
        s sVarN;
        f.e(aVar, "chain");
        e eVarCall = aVar.call();
        b bVarB = new b.C0064b(System.currentTimeMillis(), aVar.b(), null).b();
        a0 a0VarB = bVarB.b();
        c0 c0VarA = bVarB.a();
        h hVar = eVarCall instanceof h ? (h) eVarCall : null;
        if (hVar == null || (sVarN = hVar.n()) == null) {
            sVarN = s.f4785b;
        }
        if (a0VarB == null && c0VarA == null) {
            c0 c0VarC = new c0.a().q(aVar.b()).o(z.HTTP_1_1).e(504).l("Unsatisfiable Request (only-if-cached)").r(-1L).p(System.currentTimeMillis()).c();
            sVarN.z(eVarCall, c0VarC);
            return c0VarC;
        }
        if (a0VarB == null) {
            f.b(c0VarA);
            c0 c0VarC2 = c0VarA.V().d(o.u(c0VarA)).c();
            sVarN.b(eVarCall, c0VarC2);
            return c0VarC2;
        }
        if (c0VarA != null) {
            sVarN.a(eVarCall, c0VarA);
        }
        c0 c0VarA2 = aVar.a(a0VarB);
        if (c0VarA != null) {
            boolean z4 = false;
            if (c0VarA2 != null && c0VarA2.M() == 304) {
                z4 = true;
            }
            if (z4) {
                c0VarA.V().j(f5378a.b(c0VarA.S(), c0VarA2.S())).r(c0VarA2.a0()).p(c0VarA2.Y()).d(o.u(c0VarA)).m(o.u(c0VarA2)).c();
                c0VarA2.I().close();
                f.b(null);
                throw null;
            }
            p.f(c0VarA.I());
        }
        f.b(c0VarA2);
        return c0VarA2.V().d(c0VarA != null ? o.u(c0VarA) : null).m(o.u(c0VarA2)).c();
    }
}
