package com.google.android.material.textfield;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import b1.k;
import y.p;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class d extends com.google.android.material.textfield.e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final boolean f3278o = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TextWatcher f3279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final TextInputLayout.e f3280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TextInputLayout.f f3281f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f3282g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3283h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f3284i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private StateListDrawable f3285j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private b1.g f3286k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private AccessibilityManager f3287l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ValueAnimator f3288m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ValueAnimator f3289n;

    class a implements TextWatcher {

        /* JADX INFO: renamed from: com.google.android.material.textfield.d$a$a, reason: collision with other inner class name */
        class RunnableC0034a implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ AutoCompleteTextView f3291b;

            RunnableC0034a(AutoCompleteTextView autoCompleteTextView) {
                this.f3291b = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean zIsPopupShowing = this.f3291b.isPopupShowing();
                d.this.A(zIsPopupShowing);
                d.this.f3282g = zIsPopupShowing;
            }
        }

        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            d dVar = d.this;
            AutoCompleteTextView autoCompleteTextViewV = dVar.v(dVar.f3302a.getEditText());
            autoCompleteTextViewV.post(new RunnableC0034a(autoCompleteTextViewV));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
        }
    }

    class b extends TextInputLayout.e {
        b(TextInputLayout textInputLayout) {
            super(textInputLayout);
        }

        @Override // com.google.android.material.textfield.TextInputLayout.e, y.a
        public void g(View view, z.c cVar) {
            super.g(view, cVar);
            cVar.W(Spinner.class.getName());
            if (cVar.J()) {
                cVar.g0(null);
            }
        }

        @Override // y.a
        public void h(View view, AccessibilityEvent accessibilityEvent) {
            super.h(view, accessibilityEvent);
            d dVar = d.this;
            AutoCompleteTextView autoCompleteTextViewV = dVar.v(dVar.f3302a.getEditText());
            if (accessibilityEvent.getEventType() == 1 && d.this.f3287l.isTouchExplorationEnabled()) {
                d.this.D(autoCompleteTextViewV);
            }
        }
    }

    class c implements TextInputLayout.f {
        c() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.f
        public void a(TextInputLayout textInputLayout) {
            AutoCompleteTextView autoCompleteTextViewV = d.this.v(textInputLayout.getEditText());
            d.this.B(autoCompleteTextViewV);
            d.this.s(autoCompleteTextViewV);
            d.this.C(autoCompleteTextViewV);
            autoCompleteTextViewV.setThreshold(0);
            autoCompleteTextViewV.removeTextChangedListener(d.this.f3279d);
            autoCompleteTextViewV.addTextChangedListener(d.this.f3279d);
            textInputLayout.setErrorIconDrawable((Drawable) null);
            textInputLayout.setTextInputAccessibilityDelegate(d.this.f3280e);
            textInputLayout.setEndIconVisible(true);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.d$d, reason: collision with other inner class name */
    class ViewOnClickListenerC0035d implements View.OnClickListener {
        ViewOnClickListenerC0035d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d.this.D((AutoCompleteTextView) d.this.f3302a.getEditText());
        }
    }

    class e implements View.OnTouchListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AutoCompleteTextView f3296b;

        e(AutoCompleteTextView autoCompleteTextView) {
            this.f3296b = autoCompleteTextView;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 1) {
                if (d.this.z()) {
                    d.this.f3282g = false;
                }
                d.this.D(this.f3296b);
                view.performClick();
            }
            return false;
        }
    }

    class f implements View.OnFocusChangeListener {
        f() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z4) {
            d.this.f3302a.setEndIconActivated(z4);
            if (z4) {
                return;
            }
            d.this.A(false);
            d.this.f3282g = false;
        }
    }

    class g implements AutoCompleteTextView.OnDismissListener {
        g() {
        }

        @Override // android.widget.AutoCompleteTextView.OnDismissListener
        public void onDismiss() {
            d.this.f3282g = true;
            d.this.f3284i = System.currentTimeMillis();
            d.this.A(false);
        }
    }

    class h extends AnimatorListenerAdapter {
        h() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            d dVar = d.this;
            dVar.f3304c.setChecked(dVar.f3283h);
            d.this.f3289n.start();
        }
    }

    class i implements ValueAnimator.AnimatorUpdateListener {
        i() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            d.this.f3304c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    d(TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.f3279d = new a();
        this.f3280e = new b(this.f3302a);
        this.f3281f = new c();
        this.f3282g = false;
        this.f3283h = false;
        this.f3284i = Long.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(boolean z4) {
        if (this.f3283h != z4) {
            this.f3283h = z4;
            this.f3289n.cancel();
            this.f3288m.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(AutoCompleteTextView autoCompleteTextView) {
        Drawable drawable;
        if (f3278o) {
            int boxBackgroundMode = this.f3302a.getBoxBackgroundMode();
            if (boxBackgroundMode == 2) {
                drawable = this.f3286k;
            } else if (boxBackgroundMode != 1) {
                return;
            } else {
                drawable = this.f3285j;
            }
            autoCompleteTextView.setDropDownBackgroundDrawable(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    public void C(AutoCompleteTextView autoCompleteTextView) {
        autoCompleteTextView.setOnTouchListener(new e(autoCompleteTextView));
        autoCompleteTextView.setOnFocusChangeListener(new f());
        if (f3278o) {
            autoCompleteTextView.setOnDismissListener(new g());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(AutoCompleteTextView autoCompleteTextView) {
        if (autoCompleteTextView == null) {
            return;
        }
        if (z()) {
            this.f3282g = false;
        }
        if (this.f3282g) {
            this.f3282g = false;
            return;
        }
        if (f3278o) {
            A(!this.f3283h);
        } else {
            this.f3283h = !this.f3283h;
            this.f3304c.toggle();
        }
        if (!this.f3283h) {
            autoCompleteTextView.dismissDropDown();
        } else {
            autoCompleteTextView.requestFocus();
            autoCompleteTextView.showDropDown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(AutoCompleteTextView autoCompleteTextView) {
        if (autoCompleteTextView.getKeyListener() != null) {
            return;
        }
        int boxBackgroundMode = this.f3302a.getBoxBackgroundMode();
        b1.g boxBackground = this.f3302a.getBoxBackground();
        int iC = s0.a.c(autoCompleteTextView, m0.b.f4939g);
        int[][] iArr = {new int[]{R.attr.state_pressed}, new int[0]};
        if (boxBackgroundMode == 2) {
            u(autoCompleteTextView, iC, iArr, boxBackground);
        } else if (boxBackgroundMode == 1) {
            t(autoCompleteTextView, iC, iArr, boxBackground);
        }
    }

    private void t(AutoCompleteTextView autoCompleteTextView, int i4, int[][] iArr, b1.g gVar) {
        int boxBackgroundColor = this.f3302a.getBoxBackgroundColor();
        int[] iArr2 = {s0.a.f(i4, boxBackgroundColor, 0.1f), boxBackgroundColor};
        if (f3278o) {
            p.d0(autoCompleteTextView, new RippleDrawable(new ColorStateList(iArr, iArr2), gVar, gVar));
            return;
        }
        b1.g gVar2 = new b1.g(gVar.C());
        gVar2.V(new ColorStateList(iArr, iArr2));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gVar, gVar2});
        int iY = p.y(autoCompleteTextView);
        int paddingTop = autoCompleteTextView.getPaddingTop();
        int iX = p.x(autoCompleteTextView);
        int paddingBottom = autoCompleteTextView.getPaddingBottom();
        p.d0(autoCompleteTextView, layerDrawable);
        p.m0(autoCompleteTextView, iY, paddingTop, iX, paddingBottom);
    }

    private void u(AutoCompleteTextView autoCompleteTextView, int i4, int[][] iArr, b1.g gVar) {
        LayerDrawable layerDrawable;
        int iC = s0.a.c(autoCompleteTextView, m0.b.f4943k);
        b1.g gVar2 = new b1.g(gVar.C());
        int iF = s0.a.f(i4, iC, 0.1f);
        gVar2.V(new ColorStateList(iArr, new int[]{iF, 0}));
        if (f3278o) {
            gVar2.setTint(iC);
            ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iF, iC});
            b1.g gVar3 = new b1.g(gVar.C());
            gVar3.setTint(-1);
            layerDrawable = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, gVar2, gVar3), gVar});
        } else {
            layerDrawable = new LayerDrawable(new Drawable[]{gVar2, gVar});
        }
        p.d0(autoCompleteTextView, layerDrawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AutoCompleteTextView v(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    private ValueAnimator w(int i4, float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(n0.a.f5238a);
        valueAnimatorOfFloat.setDuration(i4);
        valueAnimatorOfFloat.addUpdateListener(new i());
        return valueAnimatorOfFloat;
    }

    private b1.g x(float f4, float f5, float f6, int i4) {
        k kVarM = k.a().z(f4).D(f4).r(f5).v(f5).m();
        b1.g gVarM = b1.g.m(this.f3303b, f6);
        gVarM.setShapeAppearanceModel(kVarM);
        gVarM.X(0, i4, 0, i4);
        return gVarM;
    }

    private void y() {
        this.f3289n = w(67, 0.0f, 1.0f);
        ValueAnimator valueAnimatorW = w(50, 1.0f, 0.0f);
        this.f3288m = valueAnimatorW;
        valueAnimatorW.addListener(new h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean z() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f3284i;
        return jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300;
    }

    @Override // com.google.android.material.textfield.e
    void a() {
        float dimensionPixelOffset = this.f3303b.getResources().getDimensionPixelOffset(m0.d.f4977n);
        float dimensionPixelOffset2 = this.f3303b.getResources().getDimensionPixelOffset(m0.d.f4975l);
        int dimensionPixelOffset3 = this.f3303b.getResources().getDimensionPixelOffset(m0.d.f4976m);
        b1.g gVarX = x(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        b1.g gVarX2 = x(0.0f, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        this.f3286k = gVarX;
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.f3285j = stateListDrawable;
        stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, gVarX);
        this.f3285j.addState(new int[0], gVarX2);
        this.f3302a.setEndIconDrawable(c.a.b(this.f3303b, f3278o ? m0.e.f4984b : m0.e.f4985c));
        TextInputLayout textInputLayout = this.f3302a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(m0.i.f5028f));
        this.f3302a.setEndIconOnClickListener(new ViewOnClickListenerC0035d());
        this.f3302a.e(this.f3281f);
        y();
        p.j0(this.f3304c, 2);
        this.f3287l = (AccessibilityManager) this.f3303b.getSystemService("accessibility");
    }

    @Override // com.google.android.material.textfield.e
    boolean b(int i4) {
        return i4 != 0;
    }

    @Override // com.google.android.material.textfield.e
    boolean d() {
        return true;
    }
}
