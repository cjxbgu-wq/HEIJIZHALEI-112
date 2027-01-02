package n2;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class f implements ComponentCallbacks {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f5341c;

    interface a {
        default void a(int i4) {
        }
    }

    public f(Configuration configuration) {
        this.f5340b = configuration.orientation;
    }

    void a(Context context, a aVar) {
        context.getApplicationContext().registerComponentCallbacks(this);
        this.f5341c = aVar;
    }

    void b(Context context) {
        context.getApplicationContext().unregisterComponentCallbacks(this);
        this.f5341c = null;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        int i4 = this.f5340b;
        int i5 = configuration.orientation;
        if (i4 == i5) {
            return;
        }
        this.f5340b = i5;
        a aVar = this.f5341c;
        if (aVar == null) {
            return;
        }
        aVar.a(i5);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }
}
