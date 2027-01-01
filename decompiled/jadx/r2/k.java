package r2;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final TimeUnit f5849c = TimeUnit.SECONDS;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BlockingQueue<Runnable> f5850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ThreadPoolExecutor f5851b;

    class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ byte[] f5852b;

        a(byte[] bArr) {
            this.f5852b = bArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            k.this.c(this.f5852b);
        }
    }

    public k() {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        this.f5850a = new LinkedBlockingQueue();
        this.f5851b = new ThreadPoolExecutor(iAvailableProcessors, iAvailableProcessors * 2, 10L, f5849c, this.f5850a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(byte[] bArr) {
    }

    public synchronized void b(byte[] bArr) {
        this.f5851b.execute(new a(bArr));
    }
}
