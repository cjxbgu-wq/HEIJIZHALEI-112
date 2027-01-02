package com.nvshen.chmp4;

import android.content.Context;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import com.nmmedit.protect.NativeUtil;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class AutoFitTextureView extends TextureView {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3454c;

    static {
        NativeUtil.classesInit0(4);
    }

    public AutoFitTextureView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AutoFitTextureView(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f3453b = 0;
        this.f3454c = 0;
    }

    public void a(int i4, int i5) {
        if (i4 < 0 || i5 < 0) {
            throw new IllegalArgumentException("Size cannot be negative.");
        }
        this.f3453b = i4;
        this.f3454c = i5;
        requestLayout();
    }

    @Override // android.view.View
    protected void onMeasure(int i4, int i5) {
        int i6;
        super.onMeasure(i4, i5);
        int size = View.MeasureSpec.getSize(i4);
        int size2 = View.MeasureSpec.getSize(i5);
        int i7 = this.f3453b;
        if (i7 == 0 || (i6 = this.f3454c) == 0) {
            setMeasuredDimension(size, size2);
        } else if (size < (size2 * i7) / i6) {
            setMeasuredDimension(size, (i6 * size) / i7);
        } else {
            setMeasuredDimension((i7 * size2) / i6, size2);
        }
    }
}
