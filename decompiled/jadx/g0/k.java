package g0;

import android.view.ViewGroup;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ViewGroup f3832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Runnable f3833b;

    public static k b(ViewGroup viewGroup) {
        return (k) viewGroup.getTag(i.f3830b);
    }

    static void c(ViewGroup viewGroup, k kVar) {
        viewGroup.setTag(i.f3830b, kVar);
    }

    public void a() {
        Runnable runnable;
        if (b(this.f3832a) != this || (runnable = this.f3833b) == null) {
            return;
        }
        runnable.run();
    }
}
