package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import m0.f;
import m0.k;
import y.p;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class SnackbarContentLayout extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f3183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Button f3184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3185d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3186e;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.P2);
        this.f3185d = typedArrayObtainStyledAttributes.getDimensionPixelSize(k.Q2, -1);
        this.f3186e = typedArrayObtainStyledAttributes.getDimensionPixelSize(k.X2, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    private static void a(View view, int i4, int i5) {
        if (p.J(view)) {
            p.m0(view, p.y(view), i4, p.x(view), i5);
        } else {
            view.setPadding(view.getPaddingLeft(), i4, view.getPaddingRight(), i5);
        }
    }

    private boolean b(int i4, int i5, int i6) {
        boolean z4;
        if (i4 != getOrientation()) {
            setOrientation(i4);
            z4 = true;
        } else {
            z4 = false;
        }
        if (this.f3183b.getPaddingTop() == i5 && this.f3183b.getPaddingBottom() == i6) {
            return z4;
        }
        a(this.f3183b, i5, i6);
        return true;
    }

    public Button getActionView() {
        return this.f3184c;
    }

    public TextView getMessageView() {
        return this.f3183b;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f3183b = (TextView) findViewById(f.f5005r);
        this.f3184c = (Button) findViewById(f.f5004q);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0066  */
    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i4, int i5) {
        super.onMeasure(i4, i5);
        if (this.f3185d > 0) {
            int measuredWidth = getMeasuredWidth();
            int i6 = this.f3185d;
            if (measuredWidth > i6) {
                i4 = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
                super.onMeasure(i4, i5);
            }
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(m0.d.f4970g);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(m0.d.f4969f);
        boolean z4 = false;
        boolean z5 = this.f3183b.getLayout().getLineCount() > 1;
        if (!z5 || this.f3186e <= 0 || this.f3184c.getMeasuredWidth() <= this.f3186e) {
            if (!z5) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (b(0, dimensionPixelSize, dimensionPixelSize)) {
                z4 = true;
            }
        } else if (b(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            z4 = true;
        }
        if (z4) {
            super.onMeasure(i4, i5);
        }
    }

    public void setMaxInlineActionWidth(int i4) {
        this.f3186e = i4;
    }
}
