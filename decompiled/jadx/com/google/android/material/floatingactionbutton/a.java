package com.google.android.material.floatingactionbutton;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import b1.n;
import java.util.ArrayList;
import java.util.Iterator;
import y.p;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class a {
    static final TimeInterpolator E = n0.a.f5240c;
    static final int[] F = {R.attr.state_pressed, R.attr.state_enabled};
    static final int[] G = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};
    static final int[] H = {R.attr.state_focused, R.attr.state_enabled};
    static final int[] I = {R.attr.state_hovered, R.attr.state_enabled};
    static final int[] J = {R.attr.state_enabled};
    static final int[] K = new int[0];
    private ViewTreeObserver.OnPreDrawListener D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    b1.k f3058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    b1.g f3059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Drawable f3060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Drawable f3061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f3062e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f3064g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f3065h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f3066i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f3067j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.material.internal.f f3068k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private n0.h f3069l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private n0.h f3070m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Animator f3071n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private n0.h f3072o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private n0.h f3073p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f3074q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f3076s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ArrayList<Animator.AnimatorListener> f3078u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ArrayList<Animator.AnimatorListener> f3079v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ArrayList<i> f3080w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final FloatingActionButton f3081x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final a1.b f3082y;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f3063f = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f3075r = 1.0f;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f3077t = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Rect f3083z = new Rect();
    private final RectF A = new RectF();
    private final RectF B = new RectF();
    private final Matrix C = new Matrix();

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$a, reason: collision with other inner class name */
    class C0030a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f3084a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f3085b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ j f3086c;

        C0030a(boolean z4, j jVar) {
            this.f3085b = z4;
            this.f3086c = jVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f3084a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.f3077t = 0;
            a.this.f3071n = null;
            if (this.f3084a) {
                return;
            }
            FloatingActionButton floatingActionButton = a.this.f3081x;
            boolean z4 = this.f3085b;
            floatingActionButton.b(z4 ? 8 : 4, z4);
            j jVar = this.f3086c;
            if (jVar != null) {
                jVar.b();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            a.this.f3081x.b(0, this.f3085b);
            a.this.f3077t = 1;
            a.this.f3071n = animator;
            this.f3084a = false;
        }
    }

    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f3088a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j f3089b;

        b(boolean z4, j jVar) {
            this.f3088a = z4;
            this.f3089b = jVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.f3077t = 0;
            a.this.f3071n = null;
            j jVar = this.f3089b;
            if (jVar != null) {
                jVar.a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            a.this.f3081x.b(0, this.f3088a);
            a.this.f3077t = 2;
            a.this.f3071n = animator;
        }
    }

    class c extends n0.g {
        c() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Matrix evaluate(float f4, Matrix matrix, Matrix matrix2) {
            a.this.f3075r = f4;
            return super.evaluate(f4, matrix, matrix2);
        }
    }

    class d implements TypeEvaluator<Float> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        FloatEvaluator f3092a = new FloatEvaluator();

        d() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float evaluate(float f4, Float f5, Float f6) {
            float fFloatValue = this.f3092a.evaluate(f4, (Number) f5, (Number) f6).floatValue();
            if (fFloatValue < 0.1f) {
                fFloatValue = 0.0f;
            }
            return Float.valueOf(fFloatValue);
        }
    }

    class e implements ViewTreeObserver.OnPreDrawListener {
        e() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a.this.F();
            return true;
        }
    }

    private class f extends l {
        f() {
            super(a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.a.l
        protected float a() {
            return 0.0f;
        }
    }

    private class g extends l {
        g() {
            super(a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.a.l
        protected float a() {
            a aVar = a.this;
            return aVar.f3064g + aVar.f3065h;
        }
    }

    private class h extends l {
        h() {
            super(a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.a.l
        protected float a() {
            a aVar = a.this;
            return aVar.f3064g + aVar.f3066i;
        }
    }

    interface i {
        void a();

        void b();
    }

    interface j {
        void a();

        void b();
    }

    private class k extends l {
        k() {
            super(a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.a.l
        protected float a() {
            return a.this.f3064g;
        }
    }

    private abstract class l extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f3099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f3100b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f3101c;

        private l() {
        }

        /* synthetic */ l(a aVar, C0030a c0030a) {
            this();
        }

        protected abstract float a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.c0((int) this.f3101c);
            this.f3099a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (!this.f3099a) {
                b1.g gVar = a.this.f3059b;
                this.f3100b = gVar == null ? 0.0f : gVar.w();
                this.f3101c = a();
                this.f3099a = true;
            }
            a aVar = a.this;
            float f4 = this.f3100b;
            aVar.c0((int) (f4 + ((this.f3101c - f4) * valueAnimator.getAnimatedFraction())));
        }
    }

    a(FloatingActionButton floatingActionButton, a1.b bVar) {
        this.f3081x = floatingActionButton;
        this.f3082y = bVar;
        com.google.android.material.internal.f fVar = new com.google.android.material.internal.f();
        this.f3068k = fVar;
        fVar.a(F, i(new h()));
        fVar.a(G, i(new g()));
        fVar.a(H, i(new g()));
        fVar.a(I, i(new g()));
        fVar.a(J, i(new k()));
        fVar.a(K, i(new f()));
        this.f3074q = floatingActionButton.getRotation();
    }

    private boolean W() {
        return p.H(this.f3081x) && !this.f3081x.isInEditMode();
    }

    private void d0(ObjectAnimator objectAnimator) {
        if (Build.VERSION.SDK_INT != 26) {
            return;
        }
        objectAnimator.setEvaluator(new d());
    }

    private void g(float f4, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f3081x.getDrawable();
        if (drawable == null || this.f3076s == 0) {
            return;
        }
        RectF rectF = this.A;
        RectF rectF2 = this.B;
        rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        int i4 = this.f3076s;
        rectF2.set(0.0f, 0.0f, i4, i4);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i5 = this.f3076s;
        matrix.postScale(f4, f4, i5 / 2.0f, i5 / 2.0f);
    }

    private AnimatorSet h(n0.h hVar, float f4, float f5, float f6) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f3081x, (Property<FloatingActionButton, Float>) View.ALPHA, f4);
        hVar.e("opacity").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f3081x, (Property<FloatingActionButton, Float>) View.SCALE_X, f5);
        hVar.e("scale").a(objectAnimatorOfFloat2);
        d0(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f3081x, (Property<FloatingActionButton, Float>) View.SCALE_Y, f5);
        hVar.e("scale").a(objectAnimatorOfFloat3);
        d0(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat3);
        g(f6, this.C);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(this.f3081x, new n0.f(), new c(), new Matrix(this.C));
        hVar.e("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        n0.b.a(animatorSet, arrayList);
        return animatorSet;
    }

    private ValueAnimator i(l lVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(E);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(lVar);
        valueAnimator.addUpdateListener(lVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    private n0.h k() {
        if (this.f3070m == null) {
            this.f3070m = n0.h.c(this.f3081x.getContext(), m0.a.f4929a);
        }
        return (n0.h) x.h.c(this.f3070m);
    }

    private n0.h l() {
        if (this.f3069l == null) {
            this.f3069l = n0.h.c(this.f3081x.getContext(), m0.a.f4930b);
        }
        return (n0.h) x.h.c(this.f3069l);
    }

    private ViewTreeObserver.OnPreDrawListener q() {
        if (this.D == null) {
            this.D = new e();
        }
        return this.D;
    }

    void A() {
        throw null;
    }

    void B() {
        ViewTreeObserver viewTreeObserver = this.f3081x.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.D;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.D = null;
        }
    }

    void C(int[] iArr) {
        throw null;
    }

    void D(float f4, float f5, float f6) {
        throw null;
    }

    void E(Rect rect) {
        a1.b bVar;
        Drawable insetDrawable;
        x.h.d(this.f3061d, "Didn't initialize content background");
        if (V()) {
            insetDrawable = new InsetDrawable(this.f3061d, rect.left, rect.top, rect.right, rect.bottom);
            bVar = this.f3082y;
        } else {
            bVar = this.f3082y;
            insetDrawable = this.f3061d;
        }
        bVar.c(insetDrawable);
    }

    void F() {
        float rotation = this.f3081x.getRotation();
        if (this.f3074q != rotation) {
            this.f3074q = rotation;
            Z();
        }
    }

    void G() {
        ArrayList<i> arrayList = this.f3080w;
        if (arrayList != null) {
            Iterator<i> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    void H() {
        ArrayList<i> arrayList = this.f3080w;
        if (arrayList != null) {
            Iterator<i> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    boolean I() {
        throw null;
    }

    void J(ColorStateList colorStateList) {
        b1.g gVar = this.f3059b;
        if (gVar != null) {
            gVar.setTintList(colorStateList);
        }
    }

    void K(PorterDuff.Mode mode) {
        b1.g gVar = this.f3059b;
        if (gVar != null) {
            gVar.setTintMode(mode);
        }
    }

    final void L(float f4) {
        if (this.f3064g != f4) {
            this.f3064g = f4;
            D(f4, this.f3065h, this.f3066i);
        }
    }

    void M(boolean z4) {
        this.f3062e = z4;
    }

    final void N(n0.h hVar) {
        this.f3073p = hVar;
    }

    final void O(float f4) {
        if (this.f3065h != f4) {
            this.f3065h = f4;
            D(this.f3064g, f4, this.f3066i);
        }
    }

    final void P(float f4) {
        this.f3075r = f4;
        Matrix matrix = this.C;
        g(f4, matrix);
        this.f3081x.setImageMatrix(matrix);
    }

    final void Q(float f4) {
        if (this.f3066i != f4) {
            this.f3066i = f4;
            D(this.f3064g, this.f3065h, f4);
        }
    }

    void R(ColorStateList colorStateList) {
        Drawable drawable = this.f3060c;
        if (drawable != null) {
            r.a.j(drawable, z0.b.a(colorStateList));
        }
    }

    void S(boolean z4) {
        this.f3063f = z4;
        b0();
    }

    final void T(b1.k kVar) {
        this.f3058a = kVar;
        b1.g gVar = this.f3059b;
        if (gVar != null) {
            gVar.setShapeAppearanceModel(kVar);
        }
        Object obj = this.f3060c;
        if (obj instanceof n) {
            ((n) obj).setShapeAppearanceModel(kVar);
        }
    }

    final void U(n0.h hVar) {
        this.f3072o = hVar;
    }

    boolean V() {
        throw null;
    }

    final boolean X() {
        return !this.f3062e || this.f3081x.getSizeDimension() >= this.f3067j;
    }

    void Y(j jVar, boolean z4) {
        if (x()) {
            return;
        }
        Animator animator = this.f3071n;
        if (animator != null) {
            animator.cancel();
        }
        if (!W()) {
            this.f3081x.b(0, z4);
            this.f3081x.setAlpha(1.0f);
            this.f3081x.setScaleY(1.0f);
            this.f3081x.setScaleX(1.0f);
            P(1.0f);
            if (jVar != null) {
                jVar.a();
                return;
            }
            return;
        }
        if (this.f3081x.getVisibility() != 0) {
            this.f3081x.setAlpha(0.0f);
            this.f3081x.setScaleY(0.0f);
            this.f3081x.setScaleX(0.0f);
            P(0.0f);
        }
        n0.h hVarL = this.f3072o;
        if (hVarL == null) {
            hVarL = l();
        }
        AnimatorSet animatorSetH = h(hVarL, 1.0f, 1.0f, 1.0f);
        animatorSetH.addListener(new b(z4, jVar));
        ArrayList<Animator.AnimatorListener> arrayList = this.f3078u;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetH.addListener(it.next());
            }
        }
        animatorSetH.start();
    }

    void Z() {
        throw null;
    }

    final void a0() {
        P(this.f3075r);
    }

    final void b0() {
        Rect rect = this.f3083z;
        r(rect);
        E(rect);
        this.f3082y.a(rect.left, rect.top, rect.right, rect.bottom);
    }

    void c0(float f4) {
        b1.g gVar = this.f3059b;
        if (gVar != null) {
            gVar.U(f4);
        }
    }

    public void d(Animator.AnimatorListener animatorListener) {
        if (this.f3079v == null) {
            this.f3079v = new ArrayList<>();
        }
        this.f3079v.add(animatorListener);
    }

    void e(Animator.AnimatorListener animatorListener) {
        if (this.f3078u == null) {
            this.f3078u = new ArrayList<>();
        }
        this.f3078u.add(animatorListener);
    }

    void f(i iVar) {
        if (this.f3080w == null) {
            this.f3080w = new ArrayList<>();
        }
        this.f3080w.add(iVar);
    }

    final Drawable j() {
        return this.f3061d;
    }

    float m() {
        throw null;
    }

    boolean n() {
        return this.f3062e;
    }

    final n0.h o() {
        return this.f3073p;
    }

    float p() {
        return this.f3065h;
    }

    void r(Rect rect) {
        int sizeDimension = this.f3062e ? (this.f3067j - this.f3081x.getSizeDimension()) / 2 : 0;
        float fM = this.f3063f ? m() + this.f3066i : 0.0f;
        int iMax = Math.max(sizeDimension, (int) Math.ceil(fM));
        int iMax2 = Math.max(sizeDimension, (int) Math.ceil(fM * 1.5f));
        rect.set(iMax, iMax2, iMax, iMax2);
    }

    float s() {
        return this.f3066i;
    }

    final b1.k t() {
        return this.f3058a;
    }

    final n0.h u() {
        return this.f3072o;
    }

    void v(j jVar, boolean z4) {
        if (w()) {
            return;
        }
        Animator animator = this.f3071n;
        if (animator != null) {
            animator.cancel();
        }
        if (!W()) {
            this.f3081x.b(z4 ? 8 : 4, z4);
            if (jVar != null) {
                jVar.b();
                return;
            }
            return;
        }
        n0.h hVarK = this.f3073p;
        if (hVarK == null) {
            hVarK = k();
        }
        AnimatorSet animatorSetH = h(hVarK, 0.0f, 0.0f, 0.0f);
        animatorSetH.addListener(new C0030a(z4, jVar));
        ArrayList<Animator.AnimatorListener> arrayList = this.f3079v;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetH.addListener(it.next());
            }
        }
        animatorSetH.start();
    }

    boolean w() {
        if (this.f3081x.getVisibility() == 0) {
            return this.f3077t == 1;
        }
        return this.f3077t != 2;
    }

    boolean x() {
        if (this.f3081x.getVisibility() != 0) {
            return this.f3077t == 2;
        }
        return this.f3077t != 1;
    }

    void y() {
        throw null;
    }

    void z() {
        b1.g gVar = this.f3059b;
        if (gVar != null) {
            b1.h.f(this.f3081x, gVar);
        }
        if (I()) {
            this.f3081x.getViewTreeObserver().addOnPreDrawListener(q());
        }
    }
}
