package q2;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static k f5606e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f5607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HandlerThread f5608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5609c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f5610d = new Object();

    private k() {
    }

    private void a() {
        synchronized (this.f5610d) {
            if (this.f5607a == null) {
                if (this.f5609c <= 0) {
                    throw new IllegalStateException("CameraThread is not open");
                }
                HandlerThread handlerThread = new HandlerThread("CameraThread");
                this.f5608b = handlerThread;
                handlerThread.start();
                this.f5607a = new Handler(this.f5608b.getLooper());
            }
        }
    }

    public static k d() {
        if (f5606e == null) {
            f5606e = new k();
        }
        return f5606e;
    }

    private void f() {
        synchronized (this.f5610d) {
            this.f5608b.quit();
            this.f5608b = null;
            this.f5607a = null;
        }
    }

    protected void b() {
        synchronized (this.f5610d) {
            int i4 = this.f5609c - 1;
            this.f5609c = i4;
            if (i4 == 0) {
                f();
            }
        }
    }

    protected void c(Runnable runnable) {
        synchronized (this.f5610d) {
            a();
            this.f5607a.post(runnable);
        }
    }

    protected void e(Runnable runnable) {
        synchronized (this.f5610d) {
            this.f5609c++;
            c(runnable);
        }
    }
}
