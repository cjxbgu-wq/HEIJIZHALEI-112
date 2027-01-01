package org.chromium.support_lib_boundary;

import java.io.OutputStream;
import java.util.Collection;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public interface TracingControllerBoundaryInterface {
    boolean isTracing();

    void start(int i4, Collection<String> collection, int i5);

    boolean stop(OutputStream outputStream, Executor executor);
}
