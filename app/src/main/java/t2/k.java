package t2;

import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class k extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f5974g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f5975h = true;

    k(boolean z4) {
        this.f5974g = z4;
        K(h.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(Executor executor, s2.b.f fVar, s2.b.e eVar) {
        if (this.f5975h && eVar == m.f5979e) {
            this.f5975h = false;
            I(executor, fVar);
        } else if (fVar != null) {
            fVar.a(eVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(final Executor executor, final s2.b.f fVar, s2.b bVar) {
        if (this.f5974g && !bVar.M()) {
            close();
            m.f5978d.e(executor, fVar);
        } else {
            if (this.f5955b instanceof h) {
                this.f5955b = fVar == null ? null : new ArrayList();
            }
            this.f5958e = (p) bVar;
            super.I(executor, new s2.b.f() { // from class: t2.j
                @Override // s2.b.f
                public final void a(s2.b.e eVar) {
                    this.f5971a.R(executor, fVar, eVar);
                }
            });
        }
    }

    @Override // t2.d, s2.b.d
    public void I(final Executor executor, final s2.b.f fVar) {
        g.d(null, new s2.b.InterfaceC0076b() { // from class: t2.i
            @Override // s2.b.InterfaceC0076b
            public final void a(s2.b bVar) {
                this.f5968a.S(executor, fVar, bVar);
            }
        });
    }

    @Override // t2.d, s2.b.d
    public s2.b.e i() {
        try {
            p pVarC = g.c();
            this.f5958e = pVarC;
            if (this.f5974g && !pVarC.M()) {
                close();
                return m.f5978d;
            }
            if (this.f5955b instanceof h) {
                this.f5955b = new ArrayList();
            }
            s2.b.e eVarI = super.i();
            if (!this.f5975h || eVarI != m.f5979e) {
                return eVarI;
            }
            this.f5975h = false;
            return i();
        } catch (s2.a unused) {
            close();
            return m.f5978d;
        }
    }
}
