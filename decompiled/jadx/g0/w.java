package g0;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class w implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewOverlay f3889a;

    w(View view) {
        this.f3889a = view.getOverlay();
    }

    @Override // g0.x
    public void b(Drawable drawable) {
        this.f3889a.add(drawable);
    }

    @Override // g0.x
    public void d(Drawable drawable) {
        this.f3889a.remove(drawable);
    }
}
