package k0;

import org.chromium.support_lib_boundary.ProxyControllerBoundaryInterface;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f4341a = new String[0];

    @Override // k0.f
    public String[] a() {
        return f4341a;
    }

    @Override // k0.f
    public ProxyControllerBoundaryInterface getProxyController() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }
}
