package n3;

import e3.d;
import e3.f;
import j3.u;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.util.List;
import l3.a0;
import l3.b;
import l3.c0;
import l3.e0;
import l3.h;
import l3.p;
import l3.r;
import l3.v;
import v2.w;

public final class a implements b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r f5345d;

    /* JADX INFO: renamed from: n3.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C0062a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5346a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f5346a = iArr;
        }
    }

    public a(r rVar) {
        f.e(rVar, "defaultDns");
        this.f5345d = rVar;
    }

    public /* synthetic */ a(r rVar, int i4, d dVar) {
        this((i4 & 1) != 0 ? r.f4782b : rVar);
    }

    private final InetAddress b(Proxy proxy, v vVar, r rVar) {
        Proxy.Type type = proxy.type();
        if ((type == null ? -1 : C0062a.f5346a[type.ordinal()]) == 1) {
            try {
                return (InetAddress) w.A(rVar.a(vVar.j()));
            } catch (java.net.UnknownHostException e) {
                throw e3.Throwables.sneaky(e);
            }
        }
        SocketAddress socketAddressAddress = proxy.address();
        f.c(socketAddressAddress, "null cannot be cast to non-null type java.net.InetSocketAddress");
        InetAddress address = ((InetSocketAddress) socketAddressAddress).getAddress();
        f.d(address, "getAddress(...)");
        return address;
    }

    @Override // l3.b
    public a0 a(e0 e0Var, c0 c0Var) {
        Proxy proxyB;
        r rVarC;
        PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication;
        l3.a aVarA;
        f.e(c0Var, "response");
        List<h> listL = c0Var.L();
        a0 a0VarZ = c0Var.Z();
        v vVarI = a0VarZ.i();
        boolean z4 = c0Var.M() == 407;
        if (e0Var == null || (proxyB = e0Var.b()) == null) {
            proxyB = Proxy.NO_PROXY;
        }
        for (h hVar : listL) {
            if (u.l("Basic", hVar.d(), true)) {
                if (e0Var == null || (aVarA = e0Var.a()) == null || (rVarC = aVarA.c()) == null) {
                    rVarC = this.f5345d;
                }
                if (z4) {
                    SocketAddress socketAddressAddress = proxyB.address();
                    f.c(socketAddressAddress, "null cannot be cast to non-null type java.net.InetSocketAddress");
                    InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                    String hostName = inetSocketAddress.getHostName();
                    f.b(proxyB);
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(hostName, b(proxyB, vVarI, rVarC), inetSocketAddress.getPort(), vVarI.s(), hVar.c(), hVar.d(), vVarI.u(), Authenticator.RequestorType.PROXY);
                } else {
                    String strJ = vVarI.j();
                    f.b(proxyB);
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(strJ, b(proxyB, vVarI, rVarC), vVarI.o(), vVarI.s(), hVar.c(), hVar.d(), vVarI.u(), Authenticator.RequestorType.SERVER);
                }
                if (passwordAuthenticationRequestPasswordAuthentication != null) {
                    String str = z4 ? "Proxy-Authorization" : "Authorization";
                    String userName = passwordAuthenticationRequestPasswordAuthentication.getUserName();
                    f.d(userName, "getUserName(...)");
                    char[] password = passwordAuthenticationRequestPasswordAuthentication.getPassword();
                    f.d(password, "getPassword(...)");
                    return a0VarZ.h().h(str, p.b(userName, new String(password), hVar.b())).b();
                }
            }
        }
        return null;
    }
}
