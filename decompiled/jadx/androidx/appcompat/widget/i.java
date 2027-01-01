package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CompoundButton f1014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f1015b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f1016c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1017d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1018e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1019f;

    i(CompoundButton compoundButton) {
        this.f1014a = compoundButton;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.c.a(this.f1014a);
        if (drawableA != null) {
            if (this.f1017d || this.f1018e) {
                Drawable drawableMutate = r.a.m(drawableA).mutate();
                if (this.f1017d) {
                    r.a.j(drawableMutate, this.f1015b);
                }
                if (this.f1018e) {
                    r.a.k(drawableMutate, this.f1016c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f1014a.getDrawableState());
                }
                this.f1014a.setButtonDrawable(drawableMutate);
            }
        }
    }

    int b(int i4) {
        return i4;
    }

    ColorStateList c() {
        return this.f1015b;
    }

    PorterDuff.Mode d() {
        return this.f1016c;
    }

    void e(AttributeSet attributeSet, int i4) {
        boolean z4;
        int resourceId;
        int resourceId2;
        TypedArray typedArrayObtainStyledAttributes = this.f1014a.getContext().obtainStyledAttributes(attributeSet, a.j.R0, i4, 0);
        try {
            int i5 = a.j.T0;
            if (!typedArrayObtainStyledAttributes.hasValue(i5) || (resourceId2 = typedArrayObtainStyledAttributes.getResourceId(i5, 0)) == 0) {
                z4 = false;
            } else {
                try {
                    CompoundButton compoundButton = this.f1014a;
                    compoundButton.setButtonDrawable(c.a.b(compoundButton.getContext(), resourceId2));
                    z4 = true;
                } catch (Resources.NotFoundException unused) {
                    z4 = false;
                }
            }
            if (!z4) {
                int i6 = a.j.S0;
                if (typedArrayObtainStyledAttributes.hasValue(i6) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(i6, 0)) != 0) {
                    CompoundButton compoundButton2 = this.f1014a;
                    compoundButton2.setButtonDrawable(c.a.b(compoundButton2.getContext(), resourceId));
                }
            }
            int i7 = a.j.U0;
            if (typedArrayObtainStyledAttributes.hasValue(i7)) {
                androidx.core.widget.c.c(this.f1014a, typedArrayObtainStyledAttributes.getColorStateList(i7));
            }
            int i8 = a.j.V0;
            if (typedArrayObtainStyledAttributes.hasValue(i8)) {
                androidx.core.widget.c.d(this.f1014a, e0.c(typedArrayObtainStyledAttributes.getInt(i8, -1), null));
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    void f() {
        if (this.f1019f) {
            this.f1019f = false;
        } else {
            this.f1019f = true;
            a();
        }
    }

    void g(ColorStateList colorStateList) {
        this.f1015b = colorStateList;
        this.f1017d = true;
        a();
    }

    void h(PorterDuff.Mode mode) {
        this.f1016c = mode;
        this.f1018e = true;
        a();
    }
}
