package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImageView f1097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private u0 f1098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private u0 f1099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private u0 f1100d;

    public n(ImageView imageView) {
        this.f1097a = imageView;
    }

    private boolean a(Drawable drawable) {
        if (this.f1100d == null) {
            this.f1100d = new u0();
        }
        u0 u0Var = this.f1100d;
        u0Var.a();
        ColorStateList colorStateListA = androidx.core.widget.e.a(this.f1097a);
        if (colorStateListA != null) {
            u0Var.f1181d = true;
            u0Var.f1178a = colorStateListA;
        }
        PorterDuff.Mode modeB = androidx.core.widget.e.b(this.f1097a);
        if (modeB != null) {
            u0Var.f1180c = true;
            u0Var.f1179b = modeB;
        }
        if (!u0Var.f1181d && !u0Var.f1180c) {
            return false;
        }
        j.i(drawable, u0Var, this.f1097a.getDrawableState());
        return true;
    }

    private boolean j() {
        return this.f1098b != null;
    }

    void b() {
        Drawable drawable = this.f1097a.getDrawable();
        if (drawable != null) {
            e0.b(drawable);
        }
        if (drawable != null) {
            if (j() && a(drawable)) {
                return;
            }
            u0 u0Var = this.f1099c;
            if (u0Var != null) {
                j.i(drawable, u0Var, this.f1097a.getDrawableState());
                return;
            }
            u0 u0Var2 = this.f1098b;
            if (u0Var2 != null) {
                j.i(drawable, u0Var2, this.f1097a.getDrawableState());
            }
        }
    }

    ColorStateList c() {
        u0 u0Var = this.f1099c;
        if (u0Var != null) {
            return u0Var.f1178a;
        }
        return null;
    }

    PorterDuff.Mode d() {
        u0 u0Var = this.f1099c;
        if (u0Var != null) {
            return u0Var.f1179b;
        }
        return null;
    }

    boolean e() {
        return !(this.f1097a.getBackground() instanceof RippleDrawable);
    }

    public void f(AttributeSet attributeSet, int i4) {
        int iN;
        w0 w0VarU = w0.u(this.f1097a.getContext(), attributeSet, a.j.R, i4, 0);
        try {
            Drawable drawable = this.f1097a.getDrawable();
            if (drawable == null && (iN = w0VarU.n(a.j.S, -1)) != -1 && (drawable = c.a.b(this.f1097a.getContext(), iN)) != null) {
                this.f1097a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                e0.b(drawable);
            }
            int i5 = a.j.T;
            if (w0VarU.r(i5)) {
                androidx.core.widget.e.c(this.f1097a, w0VarU.c(i5));
            }
            int i6 = a.j.U;
            if (w0VarU.r(i6)) {
                androidx.core.widget.e.d(this.f1097a, e0.c(w0VarU.k(i6, -1), null));
            }
        } finally {
            w0VarU.v();
        }
    }

    public void g(int i4) {
        if (i4 != 0) {
            Drawable drawableB = c.a.b(this.f1097a.getContext(), i4);
            if (drawableB != null) {
                e0.b(drawableB);
            }
            this.f1097a.setImageDrawable(drawableB);
        } else {
            this.f1097a.setImageDrawable(null);
        }
        b();
    }

    void h(ColorStateList colorStateList) {
        if (this.f1099c == null) {
            this.f1099c = new u0();
        }
        u0 u0Var = this.f1099c;
        u0Var.f1178a = colorStateList;
        u0Var.f1181d = true;
        b();
    }

    void i(PorterDuff.Mode mode) {
        if (this.f1099c == null) {
            this.f1099c = new u0();
        }
        u0 u0Var = this.f1099c;
        u0Var.f1179b = mode;
        u0Var.f1180c = true;
        b();
    }
}
