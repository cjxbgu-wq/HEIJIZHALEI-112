package t2;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class b implements q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String[] f5951b;

    b(String[] strArr) {
        this.f5951b = strArr;
    }

    @Override // t2.q
    public void g(OutputStream outputStream) throws IOException {
        for (String str : this.f5951b) {
            outputStream.write(str.getBytes(StandardCharsets.UTF_8));
            outputStream.write(10);
        }
    }
}
