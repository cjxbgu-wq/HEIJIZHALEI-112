package com.google.android.material.textfield;

import android.content.Context;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    TextInputLayout f3302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Context f3303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    CheckableImageButton f3304c;

    e(TextInputLayout textInputLayout) {
        this.f3302a = textInputLayout;
        this.f3303b = textInputLayout.getContext();
        this.f3304c = textInputLayout.getEndIconView();
    }

    abstract void a();

    boolean b(int i4) {
        return true;
    }

    void c(boolean z4) {
    }

    boolean d() {
        return false;
    }
}
