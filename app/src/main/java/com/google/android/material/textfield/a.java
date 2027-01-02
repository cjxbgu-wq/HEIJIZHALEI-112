package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import m0.i;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class a extends com.google.android.material.textfield.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TextWatcher f3265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final TextInputLayout.f f3266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AnimatorSet f3267f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ValueAnimator f3268g;

    /* JADX INFO: renamed from: com.google.android.material.textfield.a$a, reason: collision with other inner class name */
    class C0032a implements TextWatcher {
        C0032a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (a.this.f3302a.getSuffixText() != null) {
                return;
            }
            a.this.h(a.k(editable));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
        }
    }

    class b implements TextInputLayout.f {

        /* JADX INFO: renamed from: com.google.android.material.textfield.a$b$a, reason: collision with other inner class name */
        class ViewOnFocusChangeListenerC0033a implements View.OnFocusChangeListener {
            ViewOnFocusChangeListenerC0033a() {
            }

            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z4) {
                a.this.h((TextUtils.isEmpty(((EditText) view).getText()) ^ true) && z4);
            }
        }

        b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.f
        public void a(TextInputLayout textInputLayout) {
            EditText editText = textInputLayout.getEditText();
            textInputLayout.setEndIconVisible(a.k(editText.getText()));
            textInputLayout.setEndIconCheckable(false);
            editText.setOnFocusChangeListener(new ViewOnFocusChangeListenerC0033a());
            editText.removeTextChangedListener(a.this.f3265d);
            editText.addTextChangedListener(a.this.f3265d);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.f3302a.getEditText().setText((CharSequence) null);
        }
    }

    class d extends AnimatorListenerAdapter {
        d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            a.this.f3302a.setEndIconVisible(true);
        }
    }

    class e extends AnimatorListenerAdapter {
        e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.f3302a.setEndIconVisible(false);
        }
    }

    class f implements ValueAnimator.AnimatorUpdateListener {
        f() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            a.this.f3304c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    class g implements ValueAnimator.AnimatorUpdateListener {
        g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            a.this.f3304c.setScaleX(fFloatValue);
            a.this.f3304c.setScaleY(fFloatValue);
        }
    }

    a(TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.f3265d = new C0032a();
        this.f3266e = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(boolean z4) {
        boolean z5 = this.f3302a.J() == z4;
        if (z4) {
            this.f3268g.cancel();
            this.f3267f.start();
            if (z5) {
                this.f3267f.end();
                return;
            }
            return;
        }
        this.f3267f.cancel();
        this.f3268g.start();
        if (z5) {
            this.f3268g.end();
        }
    }

    private ValueAnimator i(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(n0.a.f5238a);
        valueAnimatorOfFloat.setDuration(100L);
        valueAnimatorOfFloat.addUpdateListener(new f());
        return valueAnimatorOfFloat;
    }

    private ValueAnimator j() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(n0.a.f5241d);
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.addUpdateListener(new g());
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean k(Editable editable) {
        return editable.length() > 0;
    }

    private void l() {
        ValueAnimator valueAnimatorJ = j();
        ValueAnimator valueAnimatorI = i(0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f3267f = animatorSet;
        animatorSet.playTogether(valueAnimatorJ, valueAnimatorI);
        this.f3267f.addListener(new d());
        ValueAnimator valueAnimatorI2 = i(1.0f, 0.0f);
        this.f3268g = valueAnimatorI2;
        valueAnimatorI2.addListener(new e());
    }

    @Override // com.google.android.material.textfield.e
    void a() {
        this.f3302a.setEndIconDrawable(c.a.b(this.f3303b, m0.e.f4986d));
        TextInputLayout textInputLayout = this.f3302a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(i.f5026d));
        this.f3302a.setEndIconOnClickListener(new c());
        this.f3302a.e(this.f3266e);
        l();
    }

    @Override // com.google.android.material.textfield.e
    void c(boolean z4) {
        if (this.f3302a.getSuffixText() == null) {
            return;
        }
        h(z4);
    }
}
