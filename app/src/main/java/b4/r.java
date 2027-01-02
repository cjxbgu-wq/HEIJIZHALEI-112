package b4;

import java.io.RandomAccessFile;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class r extends j {
    @Override // b4.j
    public h a(y yVar) {
        e3.f.e(yVar, "file");
        return new q(false, new RandomAccessFile(yVar.m(), "r"));
    }

    @Override // b4.j
    public g0 b(y yVar) {
        e3.f.e(yVar, "file");
        return t.e(yVar.m());
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }
}
