package androidx.fragment.app;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class r implements androidx.lifecycle.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.lifecycle.h f1673b = null;

    r() {
    }

    @Override // androidx.lifecycle.g
    public androidx.lifecycle.d a() {
        e();
        return this.f1673b;
    }

    void b(androidx.lifecycle.d.a aVar) {
        this.f1673b.i(aVar);
    }

    void e() {
        if (this.f1673b == null) {
            this.f1673b = new androidx.lifecycle.h(this);
        }
    }

    boolean f() {
        return this.f1673b != null;
    }
}
