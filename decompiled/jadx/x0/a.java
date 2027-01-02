package x0;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.s;
import androidx.core.widget.c;
import com.google.android.material.internal.i;
import m0.b;
import m0.j;
import m0.k;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class a extends s {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f6466g = j.f5047m;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[][] f6467h = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ColorStateList f6468e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f6469f;

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.f4951s);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context, AttributeSet attributeSet, int i4) {
        int i5 = f6466g;
        super(e1.a.c(context, attributeSet, i4, i5), attributeSet, i4);
        TypedArray typedArrayH = i.h(getContext(), attributeSet, k.f5071d2, i4, i5, new int[0]);
        this.f6469f = typedArrayH.getBoolean(k.f5077e2, false);
        typedArrayH.recycle();
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f6468e == null) {
            int iC = s0.a.c(this, b.f4938f);
            int iC2 = s0.a.c(this, b.f4940h);
            int iC3 = s0.a.c(this, b.f4943k);
            int[][] iArr = f6467h;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = s0.a.f(iC3, iC, 1.0f);
            iArr2[1] = s0.a.f(iC3, iC2, 0.54f);
            iArr2[2] = s0.a.f(iC3, iC2, 0.38f);
            iArr2[3] = s0.a.f(iC3, iC2, 0.38f);
            this.f6468e = new ColorStateList(iArr, iArr2);
        }
        return this.f6468e;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f6469f && c.b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z4) {
        this.f6469f = z4;
        c.c(this, z4 ? getMaterialThemeColorsTintList() : null);
    }
}
