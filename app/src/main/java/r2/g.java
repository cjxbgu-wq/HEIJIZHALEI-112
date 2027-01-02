package r2;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.HttpAuthHandler;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.fragment.app.Fragment;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class g extends Fragment {

    class a implements Executor {
        a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    class c extends WebViewClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map f5844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f5845b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f5846c;

        c(Map map, String str, String str2) {
            this.f5844a = map;
            this.f5845b = str;
            this.f5846c = str2;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
            Log.e("HOOK", "onReceivedHttpAuthRequest" + this.f5845b);
            if (this.f5845b.isEmpty() || this.f5846c.isEmpty()) {
                return;
            }
            httpAuthHandler.proceed(this.f5845b, this.f5846c);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            webView.loadUrl(str, this.f5844a);
            return false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @SuppressLint({"SetJavaScriptEnabled"})
    public View d0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        View viewInflate = layoutInflater.inflate(2131492912, viewGroup, false);
        WebView webView = (WebView) viewInflate.findViewById(2131296622);
        String strS = com.nvshen.chmp4.d.B().s();
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setUserAgentString(com.nvshen.chmp4.d.B().E());
        String strC = com.nvshen.chmp4.d.B().C();
        String str2 = "";
        if (strC.indexOf("@") > 0) {
            String[] strArrSplit = strC.split("@");
            String[] strArrSplit2 = strArrSplit[0].split("://");
            String[] strArrSplit3 = strArrSplit2[1].split(":");
            if (strArrSplit3.length == 2) {
                str2 = strArrSplit3[0];
                str = strArrSplit3[1];
            } else {
                str = "";
            }
            strC = strArrSplit2[0] + "://" + strArrSplit[1];
        } else {
            str = "";
        }
        if (j0.c.a("PROXY_OVERRIDE") && !strC.isEmpty()) {
            j0.a aVarB = new j0.a.C0049a().a(strC).b();
            Log.e("HOOK", "webview proxy " + strC + ", " + str2 + ":" + str);
            j0.b.a().b(aVarB, new a(), new b());
        }
        HashMap map = new HashMap();
        map.put("deviceId", strS);
        map.put("pkgname", p().getPackageName());
        webView.loadUrl(com.nvshen.chmp4.d.B().o() + "/html/chmp4.html?t=4&lan=" + Locale.getDefault().getLanguage(), map);
        webView.setWebViewClient(new c(map, str2, str));
        return viewInflate;
    }
}
