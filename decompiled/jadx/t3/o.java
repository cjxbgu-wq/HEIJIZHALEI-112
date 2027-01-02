package t3;

import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class o extends IOException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f6205b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(b bVar) {
        super("stream was reset: " + bVar);
        e3.f.e(bVar, "errorCode");
        this.f6205b = bVar;
    }
}
