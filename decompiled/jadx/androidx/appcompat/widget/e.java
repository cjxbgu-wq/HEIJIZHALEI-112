package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f970a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private u0 f973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private u0 f974e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private u0 f975f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f972c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f971b = j.b();

    e(View view) {
        this.f970a = view;
    }

    private boolean a(Drawable drawable) {
        if (this.f975f == null) {
            this.f975f = new u0();
        }
        u0 u0Var = this.f975f;
        u0Var.a();
        ColorStateList colorStateListL = y.p.l(this.f970a);
        if (colorStateListL != null) {
            u0Var.f1181d = true;
            u0Var.f1178a = colorStateListL;
        }
        PorterDuff.Mode modeM = y.p.m(this.f970a);
        if (modeM != null) {
            u0Var.f1180c = true;
            u0Var.f1179b = modeM;
        }
        if (!u0Var.f1181d && !u0Var.f1180c) {
            return false;
        }
        j.i(drawable, u0Var, this.f970a.getDrawableState());
        return true;
    }

    private boolean k() {
        return this.f973d != null;
    }

    void b() {
        Drawable background = this.f970a.getBackground();
        if (background != null) {
            if (k() && a(background)) {
                return;
            }
            u0 u0Var = this.f974e;
            if (u0Var != null) {
                j.i(background, u0Var, this.f970a.getDrawableState());
                return;
            }
            u0 u0Var2 = this.f973d;
            if (u0Var2 != null) {
                j.i(background, u0Var2, this.f970a.getDrawableState());
            }
        }
    }

    ColorStateList c() {
        u0 u0Var = this.f974e;
        if (u0Var != null) {
            return u0Var.f1178a;
        }
        return null;
    }

    PorterDuff.Mode d() {
        u0 u0Var = this.f974e;
        if (u0Var != null) {
            return u0Var.f1179b;
        }
        return null;
    }

    void e(AttributeSet attributeSet, int i4) {
        w0 w0VarU = w0.u(this.f970a.getContext(), attributeSet, a.j.A3, i4, 0);
        try {
            int i5 = a.j.B3;
            if (w0VarU.r(i5)) {
                this.f972c = w0VarU.n(i5, -1);
                ColorStateList colorStateListF = this.f971b.f(this.f970a.getContext(), this.f972c);
                if (colorStateListF != null) {
                    h(colorStateListF);
                }
            }
            int i6 = a.j.C3;
            if (w0VarU.r(i6)) {
                y.p.e0(this.f970a, w0VarU.c(i6));
            }
            int i7 = a.j.D3;
            if (w0VarU.r(i7)) {
                y.p.f0(this.f970a, e0.c(w0VarU.k(i7, -1), null));
            }
        } finally {
            w0VarU.v();
        }
    }

    void f(Drawable drawable) {
        this.f972c = -1;
        h(null);
        b();
    }

    void g(int i4) {
        this.f972c = i4;
        j jVar = this.f971b;
        h(jVar != null ? jVar.f(this.f970a.getContext(), i4) : null);
        b();
    }

    void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f973d == null) {
                this.f973d = new u0();
            }
            u0 u0Var = this.f973d;
            u0Var.f1178a = colorStateList;
            u0Var.f1181d = true;
        } else {
            this.f973d = null;
        }
        b();
    }

    void i(ColorStateList colorStateList) {
        if (this.f974e == null) {
            this.f974e = new u0();
        }
        u0 u0Var = this.f974e;
        u0Var.f1178a = colorStateList;
        u0Var.f1181d = true;
        b();
    }

    void j(PorterDuff.Mode mode) {
        if (this.f974e == null) {
            this.f974e = new u0();
        }
        u0 u0Var = this.f974e;
        u0Var.f1179b = mode;
        u0Var.f1180c = true;
        b();
    }
}
