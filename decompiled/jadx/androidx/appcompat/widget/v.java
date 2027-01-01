package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class v extends r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SeekBar f1182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f1183e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ColorStateList f1184f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PorterDuff.Mode f1185g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1186h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1187i;

    v(SeekBar seekBar) {
        super(seekBar);
        this.f1184f = null;
        this.f1185g = null;
        this.f1186h = false;
        this.f1187i = false;
        this.f1182d = seekBar;
    }

    private void f() {
        Drawable drawable = this.f1183e;
        if (drawable != null) {
            if (this.f1186h || this.f1187i) {
                Drawable drawableM = r.a.m(drawable.mutate());
                this.f1183e = drawableM;
                if (this.f1186h) {
                    r.a.j(drawableM, this.f1184f);
                }
                if (this.f1187i) {
                    r.a.k(this.f1183e, this.f1185g);
                }
                if (this.f1183e.isStateful()) {
                    this.f1183e.setState(this.f1182d.getDrawableState());
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.r
    void c(AttributeSet attributeSet, int i4) {
        super.c(attributeSet, i4);
        w0 w0VarU = w0.u(this.f1182d.getContext(), attributeSet, a.j.V, i4, 0);
        Drawable drawableH = w0VarU.h(a.j.W);
        if (drawableH != null) {
            this.f1182d.setThumb(drawableH);
        }
        j(w0VarU.g(a.j.X));
        int i5 = a.j.Z;
        if (w0VarU.r(i5)) {
            this.f1185g = e0.c(w0VarU.k(i5, -1), this.f1185g);
            this.f1187i = true;
        }
        int i6 = a.j.Y;
        if (w0VarU.r(i6)) {
            this.f1184f = w0VarU.c(i6);
            this.f1186h = true;
        }
        w0VarU.v();
        f();
    }

    void g(Canvas canvas) {
        if (this.f1183e != null) {
            int max = this.f1182d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f1183e.getIntrinsicWidth();
                int intrinsicHeight = this.f1183e.getIntrinsicHeight();
                int i4 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i5 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f1183e.setBounds(-i4, -i5, i4, i5);
                float width = ((this.f1182d.getWidth() - this.f1182d.getPaddingLeft()) - this.f1182d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f1182d.getPaddingLeft(), this.f1182d.getHeight() / 2);
                for (int i6 = 0; i6 <= max; i6++) {
                    this.f1183e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    void h() {
        Drawable drawable = this.f1183e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f1182d.getDrawableState())) {
            this.f1182d.invalidateDrawable(drawable);
        }
    }

    void i() {
        Drawable drawable = this.f1183e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void j(Drawable drawable) {
        Drawable drawable2 = this.f1183e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1183e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f1182d);
            r.a.h(drawable, y.p.t(this.f1182d));
            if (drawable.isStateful()) {
                drawable.setState(this.f1182d.getDrawableState());
            }
            f();
        }
        this.f1182d.invalidate();
    }
}
