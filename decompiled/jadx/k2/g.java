package k2;

import android.os.Handler;
import android.os.Message;
import android.view.WindowManager;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class g extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f4411a;

    g(Handler handler) {
        this.f4411a = handler;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            this.f4411a.handleMessage(message);
        } catch (WindowManager.BadTokenException | IllegalStateException e4) {
            e4.printStackTrace();
        }
    }
}
