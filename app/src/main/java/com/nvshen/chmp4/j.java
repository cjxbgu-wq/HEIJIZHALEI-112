package com.nvshen.chmp4;

import android.app.Application;
import android.widget.Button;
import com.nmmedit.protect.NativeUtil;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class j implements n2.e.a<Button> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private n2.e.a<Button> f3523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f3525c;

    class a implements n2.e.a<Button> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Button f3526a;

        static {
            NativeUtil.classesInit0(45);
        }

        a(Button button) {
            this.f3526a = button;
        }

        @Override // n2.e.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(n2.e<?> eVar, Button button) {
            j.this.f3523a.a(m.f3535c0, this.f3526a);
        }
    }

    static {
        NativeUtil.classesInit0(13);
    }

    public j(n2.e.a<Button> aVar, String str, String str2) {
        this.f3523a = aVar;
        this.f3524b = str2;
        this.f3525c = str;
    }

    @Override // n2.e.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void a(n2.e<?> eVar, Button button) {
        m.z1((Application) m.f3535c0.g(), this.f3525c, this.f3524b, new a(button));
    }
}
