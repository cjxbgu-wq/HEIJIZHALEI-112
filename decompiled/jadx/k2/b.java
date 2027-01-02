package k2;

import android.app.Activity;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class b extends d {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final k f4396l;

    public b(Activity activity) {
        this.f4396l = new k(activity, (d) this);
    }

    @Override // l2.a
    public void cancel() {
        this.f4396l.g();
    }

    @Override // l2.a
    public void show() {
        this.f4396l.k();
    }
}
