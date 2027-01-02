package b4;

import java.io.Closeable;
import java.io.Flushable;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public interface e0 extends Closeable, Flushable {
    void F(d dVar, long j4);

    h0 b();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void flush();
}
