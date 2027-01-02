package r3;

import b4.t;
import j3.u;
import java.util.List;
import l3.a0;
import l3.b0;
import l3.c0;
import l3.d0;
import l3.n;
import l3.o;
import l3.w;
import l3.x;
import m3.s;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class a implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f5857a;

    public a(o oVar) {
        e3.f.e(oVar, "cookieJar");
        this.f5857a = oVar;
    }

    private final String b(List<n> list) {
        StringBuilder sb = new StringBuilder();
        int i4 = 0;
        for (Object obj : list) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                v2.o.q();
            }
            n nVar = (n) obj;
            if (i4 > 0) {
                sb.append("; ");
            }
            sb.append(nVar.e());
            sb.append('=');
            sb.append(nVar.g());
            i4 = i5;
        }
        String string = sb.toString();
        e3.f.d(string, "toString(...)");
        return string;
    }

    @Override // l3.w
    public c0 a(w.a aVar) {
        d0 d0VarI;
        e3.f.e(aVar, "chain");
        a0 a0VarB = aVar.b();
        a0.a aVarH = a0VarB.h();
        b0 b0VarA = a0VarB.a();
        if (b0VarA != null) {
            x xVarB = b0VarA.b();
            if (xVarB != null) {
                aVarH.h("Content-Type", xVarB.toString());
            }
            long jA = b0VarA.a();
            if (jA != -1) {
                aVarH.h("Content-Length", String.valueOf(jA));
                aVarH.l("Transfer-Encoding");
            } else {
                aVarH.h("Transfer-Encoding", "chunked");
                aVarH.l("Content-Length");
            }
        }
        boolean z4 = false;
        if (a0VarB.d("Host") == null) {
            aVarH.h("Host", s.s(a0VarB.i(), false, 1, null));
        }
        if (a0VarB.d("Connection") == null) {
            aVarH.h("Connection", "Keep-Alive");
        }
        if (a0VarB.d("Accept-Encoding") == null && a0VarB.d("Range") == null) {
            aVarH.h("Accept-Encoding", "gzip");
            z4 = true;
        }
        List<n> listA = this.f5857a.a(a0VarB.i());
        if (!listA.isEmpty()) {
            aVarH.h("Cookie", b(listA));
        }
        if (a0VarB.d("User-Agent") == null) {
            aVarH.h("User-Agent", "okhttp/5.0.0-alpha.12");
        }
        a0 a0VarB2 = aVarH.b();
        c0 c0VarA = aVar.a(a0VarB2);
        e.f(this.f5857a, a0VarB2.i(), c0VarA.S());
        c0.a aVarQ = c0VarA.V().q(a0VarB2);
        if (z4 && u.l("gzip", c0.R(c0VarA, "Content-Encoding", null, 2, null), true) && e.b(c0VarA) && (d0VarI = c0VarA.I()) != null) {
            b4.n nVar = new b4.n(d0VarI.L());
            aVarQ.j(c0VarA.S().d().f("Content-Encoding").f("Content-Length").d());
            aVarQ.b(new h(c0.R(c0VarA, "Content-Type", null, 2, null), -1L, t.b(nVar)));
        }
        return aVarQ.c();
    }
}
