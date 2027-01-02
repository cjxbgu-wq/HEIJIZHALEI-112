package com.nvshen.chmp4;

import android.app.Application;
import com.nmmedit.protect.NativeUtil;
import k2.o;

public class MyApplication extends Application {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3474b;

    static {
        NativeUtil.classesInit0(40);
    }

    public void a(String str) {
        this.f3474b = str;
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        a("Harvey");
        o.b(this);
    }
}
