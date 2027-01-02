package com.google.android.material.snackbar;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.internal.j;
import m0.k;
import y.p;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class d extends FrameLayout {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final View.OnTouchListener f3188i = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f3189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f3190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f3192e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f3193f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ColorStateList f3194g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private PorterDuff.Mode f3195h;

    static class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    protected d(Context context, AttributeSet attributeSet) {
        super(e1.a.c(context, attributeSet, 0, 0), attributeSet);
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, k.P2);
        int i4 = k.W2;
        if (typedArrayObtainStyledAttributes.hasValue(i4)) {
            p.h0(this, typedArrayObtainStyledAttributes.getDimensionPixelSize(i4, 0));
        }
        this.f3191d = typedArrayObtainStyledAttributes.getInt(k.S2, 0);
        this.f3192e = typedArrayObtainStyledAttributes.getFloat(k.T2, 1.0f);
        setBackgroundTintList(y0.c.a(context2, typedArrayObtainStyledAttributes, k.U2));
        setBackgroundTintMode(j.d(typedArrayObtainStyledAttributes.getInt(k.V2, -1), PorterDuff.Mode.SRC_IN));
        this.f3193f = typedArrayObtainStyledAttributes.getFloat(k.R2, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        setOnTouchListener(f3188i);
        setFocusable(true);
        if (getBackground() == null) {
            p.d0(this, a());
        }
    }

    private Drawable a() {
        float dimension = getResources().getDimension(m0.d.f4978o);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(s0.a.g(this, m0.b.f4943k, m0.b.f4940h, getBackgroundOverlayColorAlpha()));
        if (this.f3194g == null) {
            return r.a.m(gradientDrawable);
        }
        Drawable drawableM = r.a.m(gradientDrawable);
        r.a.j(drawableM, this.f3194g);
        return drawableM;
    }

    float getActionTextColorAlpha() {
        return this.f3193f;
    }

    int getAnimationMode() {
        return this.f3191d;
    }

    float getBackgroundOverlayColorAlpha() {
        return this.f3192e;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        b bVar = this.f3190c;
        if (bVar != null) {
            bVar.onViewAttachedToWindow(this);
        }
        p.Y(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b bVar = this.f3190c;
        if (bVar != null) {
            bVar.onViewDetachedFromWindow(this);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        super.onLayout(z4, i4, i5, i6, i7);
        c cVar = this.f3189b;
        if (cVar != null) {
            cVar.a(this, i4, i5, i6, i7);
        }
    }

    void setAnimationMode(int i4) {
        this.f3191d = i4;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != null && this.f3194g != null) {
            drawable = r.a.m(drawable.mutate());
            r.a.j(drawable, this.f3194g);
            r.a.k(drawable, this.f3195h);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        this.f3194g = colorStateList;
        if (getBackground() != null) {
            Drawable drawableM = r.a.m(getBackground().mutate());
            r.a.j(drawableM, colorStateList);
            r.a.k(drawableM, this.f3195h);
            if (drawableM != getBackground()) {
                super.setBackgroundDrawable(drawableM);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.f3195h = mode;
        if (getBackground() != null) {
            Drawable drawableM = r.a.m(getBackground().mutate());
            r.a.k(drawableM, mode);
            if (drawableM != getBackground()) {
                super.setBackgroundDrawable(drawableM);
            }
        }
    }

    void setOnAttachStateChangeListener(b bVar) {
        this.f3190c = bVar;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        setOnTouchListener(onClickListener != null ? null : f3188i);
        super.setOnClickListener(onClickListener);
    }

    void setOnLayoutChangeListener(c cVar) {
        this.f3189b = cVar;
    }
}
