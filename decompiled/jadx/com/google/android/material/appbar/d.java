package com.google.android.material.appbar;

import android.view.View;
import y.p;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f2724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2729f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f2730g = true;

    public d(View view) {
        this.f2724a = view;
    }

    void a() {
        View view = this.f2724a;
        p.N(view, this.f2727d - (view.getTop() - this.f2725b));
        View view2 = this.f2724a;
        p.M(view2, this.f2728e - (view2.getLeft() - this.f2726c));
    }

    public int b() {
        return this.f2727d;
    }

    void c() {
        this.f2725b = this.f2724a.getTop();
        this.f2726c = this.f2724a.getLeft();
    }

    public boolean d(int i4) {
        if (!this.f2730g || this.f2728e == i4) {
            return false;
        }
        this.f2728e = i4;
        a();
        return true;
    }

    public boolean e(int i4) {
        if (!this.f2729f || this.f2727d == i4) {
            return false;
        }
        this.f2727d = i4;
        a();
        return true;
    }
}
