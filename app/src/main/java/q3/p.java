package q3;

import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class p implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f5754a;

    public p(n nVar) {
        e3.f.e(nVar, "routePlanner");
        this.f5754a = nVar;
    }

    @Override // q3.d
    public i a() throws Throwable {
        IOException iOException = null;
        while (!b().g()) {
            try {
                n.b bVarB = b().b();
                if (!bVarB.b()) {
                    n.a aVarD = bVarB.d();
                    if (aVarD.f()) {
                        aVarD = bVarB.e();
                    }
                    n.b bVarA = aVarD.a();
                    Throwable thB = aVarD.b();
                    if (thB != null) {
                        throw thB;
                    }
                    if (bVarA != null) {
                        b().a().c(bVarA);
                    }
                }
                return bVarB.f();
            } catch (IOException e4) {
                if (iOException == null) {
                    iOException = e4;
                } else {
                    u2.b.a(iOException, e4);
                }
                if (!n.d(b(), null, 1, null)) {
                    throw iOException;
                }
            }
        }
        throw new IOException("Canceled");
    }

    @Override // q3.d
    public n b() {
        return this.f5754a;
    }
}
