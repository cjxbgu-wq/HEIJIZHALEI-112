package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import y.p;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class c extends ViewGroup {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3148e;

    public c(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public c(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f3147d = false;
        d(context, attributeSet);
    }

    private static int a(int i4, int i5, int i6) {
        if (i5 != Integer.MIN_VALUE) {
            return i5 != 1073741824 ? i6 : i4;
        }
        return Math.min(i6, i4);
    }

    private void d(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, m0.k.U0, 0, 0);
        this.f3145b = typedArrayObtainStyledAttributes.getDimensionPixelSize(m0.k.W0, 0);
        this.f3146c = typedArrayObtainStyledAttributes.getDimensionPixelSize(m0.k.V0, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public int b(View view) {
        Object tag = view.getTag(m0.f.f5003p);
        if (tag instanceof Integer) {
            return ((Integer) tag).intValue();
        }
        return -1;
    }

    public boolean c() {
        return this.f3147d;
    }

    protected int getItemSpacing() {
        return this.f3146c;
    }

    protected int getLineSpacing() {
        return this.f3145b;
    }

    protected int getRowCount() {
        return this.f3148e;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        int iA;
        int iB;
        if (getChildCount() == 0) {
            this.f3148e = 0;
            return;
        }
        this.f3148e = 1;
        boolean z5 = p.t(this) == 1;
        int paddingRight = z5 ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = z5 ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int i8 = (i6 - i4) - paddingLeft;
        int measuredWidth = paddingRight;
        int i9 = paddingTop;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 8) {
                childAt.setTag(m0.f.f5003p, -1);
            } else {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    iB = y.f.b(marginLayoutParams);
                    iA = y.f.a(marginLayoutParams);
                } else {
                    iA = 0;
                    iB = 0;
                }
                int measuredWidth2 = measuredWidth + iB + childAt.getMeasuredWidth();
                if (!this.f3147d && measuredWidth2 > i8) {
                    i9 = this.f3145b + paddingTop;
                    this.f3148e++;
                    measuredWidth = paddingRight;
                }
                childAt.setTag(m0.f.f5003p, Integer.valueOf(this.f3148e - 1));
                int i11 = measuredWidth + iB;
                int measuredWidth3 = childAt.getMeasuredWidth() + i11;
                int measuredHeight = childAt.getMeasuredHeight() + i9;
                if (z5) {
                    i11 = i8 - measuredWidth3;
                    measuredWidth3 = (i8 - measuredWidth) - iB;
                }
                childAt.layout(i11, i9, measuredWidth3, measuredHeight);
                measuredWidth += iB + iA + childAt.getMeasuredWidth() + this.f3146c;
                paddingTop = measuredHeight;
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i4, int i5) {
        int i6;
        int i7;
        int paddingLeft;
        int size = View.MeasureSpec.getSize(i4);
        int mode = View.MeasureSpec.getMode(i4);
        int size2 = View.MeasureSpec.getSize(i5);
        int mode2 = View.MeasureSpec.getMode(i5);
        int i8 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size : Integer.MAX_VALUE;
        int paddingLeft2 = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = i8 - getPaddingRight();
        int i9 = paddingTop;
        int i10 = 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, i4, i5);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i6 = marginLayoutParams.leftMargin + 0;
                    i7 = marginLayoutParams.rightMargin + 0;
                } else {
                    i6 = 0;
                    i7 = 0;
                }
                int i12 = paddingLeft2;
                if (paddingLeft2 + i6 + childAt.getMeasuredWidth() <= paddingRight || c()) {
                    paddingLeft = i12;
                } else {
                    paddingLeft = getPaddingLeft();
                    i9 = this.f3145b + paddingTop;
                }
                int measuredWidth = paddingLeft + i6 + childAt.getMeasuredWidth();
                int measuredHeight = i9 + childAt.getMeasuredHeight();
                if (measuredWidth > i10) {
                    i10 = measuredWidth;
                }
                paddingLeft2 = paddingLeft + i6 + i7 + childAt.getMeasuredWidth() + this.f3146c;
                if (i11 == getChildCount() - 1) {
                    i10 += i7;
                }
                paddingTop = measuredHeight;
            }
        }
        setMeasuredDimension(a(size, mode, i10 + getPaddingRight()), a(size2, mode2, paddingTop + getPaddingBottom()));
    }

    protected void setItemSpacing(int i4) {
        this.f3146c = i4;
    }

    protected void setLineSpacing(int i4) {
        this.f3145b = i4;
    }

    public void setSingleLine(boolean z4) {
        this.f3147d = z4;
    }
}
