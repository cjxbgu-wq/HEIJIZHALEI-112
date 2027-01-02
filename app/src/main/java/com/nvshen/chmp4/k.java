package com.nvshen.chmp4;

import android.content.Context;
import android.os.IBinder;
import android.util.Log;

/**
 * Compatibility facade for the original settings UI.
 *
 * The original implementation talked to a native Binder service named by
 * d.B().p(). The source-rebuilt engine is controlled through local state and
 * root commands, so these methods keep the same signatures and success/status
 * conventions without depending on the removed CHMP4 Binder service.
 */
public class k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static k f3528d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IBinder f3529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3530b = 0;

    static k c() {
        k kVar = f3528d;
        if (kVar != null) {
            return kVar;
        }
        k kVar2 = new k();
        f3528d = kVar2;
        return kVar2;
    }

    public IBinder b() {
        return null;
    }

    public int d() {
        int i4 = VideoEngine.isRunning() ? 257 : 0;
        Log.d("BINDER", "engine status = " + i4);
        return i4;
    }

    public String e(IBinder iBinder) {
        return "success";
    }

    public String g(String str) {
        VideoEngine.setSource(str);
        return "success";
    }

    public String h(String str) {
        VideoEngine.setFilter(str);
        return "success";
    }

    public int i(int i4) {
        return 0;
    }

    public String j(int i4) {
        return VideoEngine.isRunning() ? "0" : "not running";
    }

    public String k(int i4) {
        Context context = com.nvshen.chmp4.d.B().r();
        if (context == null) {
            return "context not ready";
        }
        if (i4 == 1) {
            VideoEngine.startAsync(context, VideoEngine.getSource(), VideoEngine.getFilter());
        } else {
            VideoEngine.stopAsync(context);
        }
        return "success";
    }

    public int l() {
        return VideoEngine.isRunning() ? 0 : -1;
    }
}
