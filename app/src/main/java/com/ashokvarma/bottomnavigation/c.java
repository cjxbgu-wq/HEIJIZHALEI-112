package com.ashokvarma.bottomnavigation;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f2537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Drawable f2538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Drawable f2540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2541e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2542f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f2543g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2544h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f2545i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f2546j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f2547k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f2548l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f2549m;

    public c(int i4, String str) {
        this.f2537a = i4;
        this.f2543g = str;
    }

    int a(Context context) {
        int i4 = this.f2544h;
        if (i4 != 0) {
            return o.a.b(context, i4);
        }
        if (!TextUtils.isEmpty(this.f2545i)) {
            return Color.parseColor(this.f2545i);
        }
        int i5 = this.f2546j;
        if (i5 != 0) {
            return i5;
        }
        return 0;
    }

    a b() {
        return null;
    }

    Drawable c(Context context) {
        int i4 = this.f2537a;
        return i4 != 0 ? o.a.c(context, i4) : this.f2538b;
    }

    int d(Context context) {
        int i4 = this.f2547k;
        if (i4 != 0) {
            return o.a.b(context, i4);
        }
        if (!TextUtils.isEmpty(this.f2548l)) {
            return Color.parseColor(this.f2548l);
        }
        int i5 = this.f2549m;
        if (i5 != 0) {
            return i5;
        }
        return 0;
    }

    Drawable e(Context context) {
        int i4 = this.f2539c;
        return i4 != 0 ? o.a.c(context, i4) : this.f2540d;
    }

    String f(Context context) {
        int i4 = this.f2542f;
        return i4 != 0 ? context.getString(i4) : this.f2543g;
    }

    boolean g() {
        return this.f2541e;
    }
}
