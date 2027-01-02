package p0;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.g;
import androidx.core.widget.c;
import com.google.android.material.internal.i;
import m0.b;
import m0.j;
import m0.k;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class a extends g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f5408g = j.f5046l;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[][] f5409h = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ColorStateList f5410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f5411f;

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.f4935c);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context, AttributeSet attributeSet, int i4) {
        int i5 = f5408g;
        super(e1.a.c(context, attributeSet, i4, i5), attributeSet, i4);
        Context context2 = getContext();
        TypedArray typedArrayH = i.h(context2, attributeSet, k.f5053a2, i4, i5, new int[0]);
        int i6 = k.f5059b2;
        if (typedArrayH.hasValue(i6)) {
            c.c(this, y0.c.a(context2, typedArrayH, i6));
        }
        this.f5411f = typedArrayH.getBoolean(k.f5065c2, false);
        typedArrayH.recycle();
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f5410e == null) {
            int[][] iArr = f5409h;
            int[] iArr2 = new int[iArr.length];
            int iC = s0.a.c(this, b.f4938f);
            int iC2 = s0.a.c(this, b.f4943k);
            int iC3 = s0.a.c(this, b.f4940h);
            iArr2[0] = s0.a.f(iC2, iC, 1.0f);
            iArr2[1] = s0.a.f(iC2, iC3, 0.54f);
            iArr2[2] = s0.a.f(iC2, iC3, 0.38f);
            iArr2[3] = s0.a.f(iC2, iC3, 0.38f);
            this.f5410e = new ColorStateList(iArr, iArr2);
        }
        return this.f5410e;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f5411f && c.b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z4) {
        this.f5411f = z4;
        c.c(this, z4 ? getMaterialThemeColorsTintList() : null);
    }
}
