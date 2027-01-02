package k0;

import org.chromium.support_lib_boundary.ProxyControllerBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class g implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    WebViewProviderFactoryBoundaryInterface f4370a;

    public g(WebViewProviderFactoryBoundaryInterface webViewProviderFactoryBoundaryInterface) {
        this.f4370a = webViewProviderFactoryBoundaryInterface;
    }

    @Override // k0.f
    public String[] a() {
        return this.f4370a.getSupportedFeatures();
    }

    @Override // k0.f
    public ProxyControllerBoundaryInterface getProxyController() {
        return (ProxyControllerBoundaryInterface) d4.a.a(ProxyControllerBoundaryInterface.class, this.f4370a.getProxyController());
    }
}
