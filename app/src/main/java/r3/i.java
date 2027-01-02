package r3;

import java.net.Proxy;
import l3.a0;
import l3.v;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f5877a = new i();

    private i() {
    }

    private final boolean b(a0 a0Var, Proxy.Type type) {
        return !a0Var.f() && type == Proxy.Type.HTTP;
    }

    public final String a(a0 a0Var, Proxy.Type type) {
        e3.f.e(a0Var, "request");
        e3.f.e(type, "proxyType");
        StringBuilder sb = new StringBuilder();
        sb.append(a0Var.g());
        sb.append(' ');
        i iVar = f5877a;
        boolean zB = iVar.b(a0Var, type);
        v vVarI = a0Var.i();
        if (zB) {
            sb.append(vVarI);
        } else {
            sb.append(iVar.c(vVarI));
        }
        sb.append(" HTTP/1.1");
        String string = sb.toString();
        e3.f.d(string, "toString(...)");
        return string;
    }

    public final String c(v vVar) {
        e3.f.e(vVar, "url");
        String strC = vVar.c();
        String strE = vVar.e();
        if (strE == null) {
            return strC;
        }
        return strC + '?' + strE;
    }
}
