package f;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;
import y.t;
import y.u;
import y.v;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Interpolator f3692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    u f3693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3694e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f3691b = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final v f3695f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ArrayList<t> f3690a = new ArrayList<>();

    class a extends v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f3696a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f3697b = 0;

        a() {
        }

        @Override // y.u
        public void a(View view) {
            int i4 = this.f3697b + 1;
            this.f3697b = i4;
            if (i4 == h.this.f3690a.size()) {
                u uVar = h.this.f3693d;
                if (uVar != null) {
                    uVar.a(null);
                }
                d();
            }
        }

        @Override // y.v, y.u
        public void b(View view) {
            if (this.f3696a) {
                return;
            }
            this.f3696a = true;
            u uVar = h.this.f3693d;
            if (uVar != null) {
                uVar.b(null);
            }
        }

        void d() {
            this.f3697b = 0;
            this.f3696a = false;
            h.this.b();
        }
    }

    public void a() {
        if (this.f3694e) {
            Iterator<t> it = this.f3690a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            this.f3694e = false;
        }
    }

    void b() {
        this.f3694e = false;
    }

    public h c(t tVar) {
        if (!this.f3694e) {
            this.f3690a.add(tVar);
        }
        return this;
    }

    public h d(t tVar, t tVar2) {
        this.f3690a.add(tVar);
        tVar2.h(tVar.c());
        this.f3690a.add(tVar2);
        return this;
    }

    public h e(long j4) {
        if (!this.f3694e) {
            this.f3691b = j4;
        }
        return this;
    }

    public h f(Interpolator interpolator) {
        if (!this.f3694e) {
            this.f3692c = interpolator;
        }
        return this;
    }

    public h g(u uVar) {
        if (!this.f3694e) {
            this.f3693d = uVar;
        }
        return this;
    }

    public void h() {
        if (this.f3694e) {
            return;
        }
        for (t tVar : this.f3690a) {
            long j4 = this.f3691b;
            if (j4 >= 0) {
                tVar.d(j4);
            }
            Interpolator interpolator = this.f3692c;
            if (interpolator != null) {
                tVar.e(interpolator);
            }
            if (this.f3693d != null) {
                tVar.f(this.f3695f);
            }
            tVar.j();
        }
        this.f3694e = true;
    }
}
