package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f2948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b f2949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final b f2950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final b f2951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final b f2952e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final b f2953f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final b f2954g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Paint f2955h;

    c(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(y0.b.c(context, m0.b.f4949q, g.class.getCanonicalName()), m0.k.F1);
        this.f2948a = b.a(context, typedArrayObtainStyledAttributes.getResourceId(m0.k.I1, 0));
        this.f2954g = b.a(context, typedArrayObtainStyledAttributes.getResourceId(m0.k.G1, 0));
        this.f2949b = b.a(context, typedArrayObtainStyledAttributes.getResourceId(m0.k.H1, 0));
        this.f2950c = b.a(context, typedArrayObtainStyledAttributes.getResourceId(m0.k.J1, 0));
        ColorStateList colorStateListA = y0.c.a(context, typedArrayObtainStyledAttributes, m0.k.K1);
        this.f2951d = b.a(context, typedArrayObtainStyledAttributes.getResourceId(m0.k.M1, 0));
        this.f2952e = b.a(context, typedArrayObtainStyledAttributes.getResourceId(m0.k.L1, 0));
        this.f2953f = b.a(context, typedArrayObtainStyledAttributes.getResourceId(m0.k.N1, 0));
        Paint paint = new Paint();
        this.f2955h = paint;
        paint.setColor(colorStateListA.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
