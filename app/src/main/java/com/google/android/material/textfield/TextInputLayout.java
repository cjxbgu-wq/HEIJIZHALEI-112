package com.google.android.material.textfield;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.e0;
import androidx.appcompat.widget.w0;
import androidx.appcompat.widget.z;
import b1.k;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.i;
import java.util.Iterator;
import java.util.LinkedHashSet;
import m0.j;
import pkg_y.p;

public class TextInputLayout extends LinearLayout {
    private static final int I0 = j.f5040f;
    private CharSequence A;
    private final int A0;
    private boolean B;
    private int B0;
    private b1.g C;
    private boolean C0;
    private b1.g D;
    final com.google.android.material.internal.a D0;
    private k E;
    private boolean E0;
    private final int F;
    private ValueAnimator F0;
    private int G;
    private boolean G0;
    private final int H;
    private boolean H0;
    private int I;
    private final int J;
    private final int K;
    private int L;
    private int M;
    private final Rect N;
    private final Rect O;
    private final RectF P;
    private Typeface Q;
    private final CheckableImageButton R;
    private ColorStateList S;
    private boolean T;
    private PorterDuff.Mode U;
    private boolean V;
    private Drawable W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private int f3207a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FrameLayout f3208b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private View.OnLongClickListener f3209b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final LinearLayout f3210c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private final LinkedHashSet<f> f3211c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LinearLayout f3212d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private int f3213d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final FrameLayout f3214e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private final SparseArray<com.google.android.material.textfield.e> f3215e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    EditText f3216f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final CheckableImageButton f3217f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CharSequence f3218g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final LinkedHashSet<g> f3219g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.material.textfield.f f3220h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private ColorStateList f3221h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f3222i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f3223i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f3224j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private PorterDuff.Mode f3225j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f3226k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private boolean f3227k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private TextView f3228l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private Drawable f3229l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f3230m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f3231m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f3232n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private Drawable f3233n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CharSequence f3234o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private View.OnLongClickListener f3235o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f3236p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final CheckableImageButton f3237p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f3238q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private ColorStateList f3239q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ColorStateList f3240r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private ColorStateList f3241r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f3242s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private ColorStateList f3243s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ColorStateList f3244t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private int f3245t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ColorStateList f3246u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private int f3247u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private CharSequence f3248v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private int f3249v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final TextView f3250w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private ColorStateList f3251w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CharSequence f3252x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private int f3253x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final TextView f3254y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private final int f3255y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f3256z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private final int f3257z0;

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.o0(!textInputLayout.H0);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.f3222i) {
                textInputLayout2.g0(editable.length());
            }
            if (TextInputLayout.this.f3236p) {
                TextInputLayout.this.s0(editable.length());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f3217f0.performClick();
            TextInputLayout.this.f3217f0.jumpDrawablesToCurrentState();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f3216f.requestLayout();
        }
    }

    class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.D0.V(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public static class e extends pkg_y.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final TextInputLayout f3262d;

        public e(TextInputLayout textInputLayout) {
            this.f3262d = textInputLayout;
        }

        @Override // y.a
        public void g(View view, pkg_z.c cVar) {
            super.g(view, cVar);
            EditText editText = this.f3262d.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f3262d.getHint();
            CharSequence helperText = this.f3262d.getHelperText();
            CharSequence error = this.f3262d.getError();
            int counterMaxLength = this.f3262d.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f3262d.getCounterOverflowDescription();
            boolean z4 = !TextUtils.isEmpty(text);
            boolean z5 = !TextUtils.isEmpty(hint);
            boolean z6 = !TextUtils.isEmpty(helperText);
            boolean z7 = !TextUtils.isEmpty(error);
            boolean z8 = z7 || !TextUtils.isEmpty(counterOverflowDescription);
            String string = z5 ? hint.toString() : "";
            StringBuilder sb = new StringBuilder();
            sb.append(string);
            sb.append(((z7 || z6) && !TextUtils.isEmpty(string)) ? ", " : "");
            String string2 = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string2);
            if (z7) {
                helperText = error;
            } else if (!z6) {
                helperText = "";
            }
            sb2.append((Object) helperText);
            String string3 = sb2.toString();
            if (z4) {
                cVar.q0(text);
            } else if (!TextUtils.isEmpty(string3)) {
                cVar.q0(string3);
            }
            if (!TextUtils.isEmpty(string3)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    cVar.g0(string3);
                } else {
                    if (z4) {
                        string3 = ((Object) text) + ", " + string3;
                    }
                    cVar.q0(string3);
                }
                cVar.o0(!z4);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            cVar.h0(counterMaxLength);
            if (z8) {
                if (!z7) {
                    error = counterOverflowDescription;
                }
                cVar.c0(error);
            }
        }
    }

    public interface f {
        void a(TextInputLayout textInputLayout);
    }

    public interface g {
        void a(TextInputLayout textInputLayout, int i4);
    }

    static class h extends pkg_b0.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        CharSequence f3263d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f3264e;

        static class a implements Parcelable.ClassLoaderCreator<h> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public h createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public h[] newArray(int i4) {
                return new h[i4];
            }
        }

        h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f3263d = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f3264e = parcel.readInt() == 1;
        }

        h(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f3263d) + "}";
        }

        @Override // b0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i4) {
            super.writeToParcel(parcel, i4);
            TextUtils.writeToParcel(this.f3263d, parcel, i4);
            parcel.writeInt(this.f3264e ? 1 : 0);
        }
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, m0.b.f4958z);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v74 */
    public TextInputLayout(Context context, AttributeSet attributeSet, int i4) {
        super(e1.a.c(context, attributeSet, i4, I0), attributeSet, i4);
        int r4 = 0;
        int colorForState;
        int i5 = I0;
        this.f3220h = new com.google.android.material.textfield.f(this);
        this.N = new Rect();
        this.O = new Rect();
        this.P = new RectF();
        this.f3211c0 = new LinkedHashSet<>();
        this.f3213d0 = 0;
        SparseArray<com.google.android.material.textfield.e> sparseArray = new SparseArray<>();
        this.f3215e0 = sparseArray;
        this.f3219g0 = new LinkedHashSet<>();
        com.google.android.material.internal.a aVar = new com.google.android.material.internal.a(this);
        this.D0 = aVar;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f3208b = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        addView(frameLayout);
        LinearLayout linearLayout = new LinearLayout(context2);
        this.f3210c = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        frameLayout.addView(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(context2);
        this.f3212d = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        frameLayout.addView(linearLayout2);
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.f3214e = frameLayout2;
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        TimeInterpolator timeInterpolator = n0.a.f5238a;
        aVar.a0(timeInterpolator);
        aVar.X(timeInterpolator);
        aVar.L(8388659);
        int[] iArr = m0.k.f5163v3;
        int i6 = m0.k.O3;
        int i7 = m0.k.M3;
        int i8 = m0.k.f5061b4;
        int i9 = m0.k.f4;
        int i10 = m0.k.j4;
        w0 w0VarI = i.i(context2, attributeSet, iArr, i4, i5, i6, i7, i8, i9, i10);
        this.f3256z = w0VarI.a(m0.k.i4, true);
        setHint(w0VarI.p(m0.k.f5178y3));
        this.E0 = w0VarI.a(m0.k.h4, true);
        this.E = k.e(context2, attributeSet, i4, i5).m();
        this.F = context2.getResources().getDimensionPixelOffset(m0.d.f4979p);
        this.H = w0VarI.e(m0.k.B3, 0);
        int iF = w0VarI.f(m0.k.I3, context2.getResources().getDimensionPixelSize(m0.d.f4980q));
        this.J = iF;
        this.K = w0VarI.f(m0.k.J3, context2.getResources().getDimensionPixelSize(m0.d.f4981r));
        this.I = iF;
        float fD = w0VarI.d(m0.k.F3, -1.0f);
        float fD2 = w0VarI.d(m0.k.E3, -1.0f);
        float fD3 = w0VarI.d(m0.k.C3, -1.0f);
        float fD4 = w0VarI.d(m0.k.D3, -1.0f);
        k.b bVarV = this.E.v();
        if (fD >= 0.0f) {
            bVarV.z(fD);
        }
        if (fD2 >= 0.0f) {
            bVarV.D(fD2);
        }
        if (fD3 >= 0.0f) {
            bVarV.v(fD3);
        }
        if (fD4 >= 0.0f) {
            bVarV.r(fD4);
        }
        this.E = bVarV.m();
        ColorStateList colorStateListB = y0.c.b(context2, w0VarI, m0.k.f5183z3);
        if (colorStateListB != null) {
            int defaultColor = colorStateListB.getDefaultColor();
            this.f3253x0 = defaultColor;
            this.M = defaultColor;
            if (colorStateListB.isStateful()) {
                this.f3255y0 = colorStateListB.getColorForState(new int[]{-16842910}, -1);
                this.f3257z0 = colorStateListB.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
                colorForState = colorStateListB.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
            } else {
                this.f3257z0 = this.f3253x0;
                ColorStateList colorStateListA = pkg_c.a.a(context2, m0.c.f4960b);
                this.f3255y0 = colorStateListA.getColorForState(new int[]{-16842910}, -1);
                colorForState = colorStateListA.getColorForState(new int[]{android.R.attr.state_hovered}, -1);
            }
            this.A0 = colorForState;
        } else {
            this.M = 0;
            this.f3253x0 = 0;
            this.f3255y0 = 0;
            this.f3257z0 = 0;
            this.A0 = 0;
        }
        int i11 = m0.k.f5173x3;
        if (w0VarI.r(i11)) {
            ColorStateList colorStateListC = w0VarI.c(i11);
            this.f3243s0 = colorStateListC;
            this.f3241r0 = colorStateListC;
        }
        int i12 = m0.k.G3;
        ColorStateList colorStateListB2 = y0.c.b(context2, w0VarI, i12);
        this.f3249v0 = w0VarI.b(i12, 0);
        this.f3245t0 = pkg_o.a.b(context2, m0.c.f4961c);
        this.B0 = pkg_o.a.b(context2, m0.c.f4962d);
        this.f3247u0 = pkg_o.a.b(context2, m0.c.f4963e);
        if (colorStateListB2 != null) {
            setBoxStrokeColorStateList(colorStateListB2);
        }
        int i13 = m0.k.H3;
        if (w0VarI.r(i13)) {
            setBoxStrokeErrorColor(y0.c.b(context2, w0VarI, i13));
        }
        if (w0VarI.n(i10, -1) != -1) {
            r4 = 0;
            setHintTextAppearance(w0VarI.n(i10, 0));
        } else {
            r4 = 0;
        }
        int iN = w0VarI.n(i8, r4);
        CharSequence charSequenceP = w0VarI.p(m0.k.W3);
        boolean zA = w0VarI.a(m0.k.X3, r4 != 0);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int i14 = m0.h.f5015b;
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflaterFrom.inflate(i14, linearLayout2, r4 != 0);
        this.f3237p0 = checkableImageButton;
        checkableImageButton.setVisibility(8);
        int i15 = m0.k.Y3;
        if (w0VarI.r(i15)) {
            setErrorIconDrawable(w0VarI.g(i15));
        }
        int i16 = m0.k.Z3;
        if (w0VarI.r(i16)) {
            setErrorIconTintList(y0.c.b(context2, w0VarI, i16));
        }
        int i17 = m0.k.f5055a4;
        if (w0VarI.r(i17)) {
            setErrorIconTintMode(com.google.android.material.internal.j.d(w0VarI.k(i17, -1), null));
        }
        checkableImageButton.setContentDescription(getResources().getText(m0.i.f5027e));
        p.j0(checkableImageButton, 2);
        checkableImageButton.setClickable(false);
        checkableImageButton.setPressable(false);
        checkableImageButton.setFocusable(false);
        int iN2 = w0VarI.n(i9, 0);
        boolean zA2 = w0VarI.a(m0.k.e4, false);
        CharSequence charSequenceP2 = w0VarI.p(m0.k.f5073d4);
        int iN3 = w0VarI.n(m0.k.r4, 0);
        CharSequence charSequenceP3 = w0VarI.p(m0.k.q4);
        int iN4 = w0VarI.n(m0.k.u4, 0);
        CharSequence charSequenceP4 = w0VarI.p(m0.k.t4);
        int iN5 = w0VarI.n(m0.k.C4, 0);
        CharSequence charSequenceP5 = w0VarI.p(m0.k.B4);
        boolean zA3 = w0VarI.a(m0.k.K3, false);
        setCounterMaxLength(w0VarI.k(m0.k.L3, -1));
        this.f3232n = w0VarI.n(i6, 0);
        this.f3230m = w0VarI.n(i7, 0);
        CheckableImageButton checkableImageButton2 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(m0.h.f5016c, (ViewGroup) linearLayout, false);
        this.R = checkableImageButton2;
        checkableImageButton2.setVisibility(8);
        setStartIconOnClickListener(null);
        setStartIconOnLongClickListener(null);
        int i18 = m0.k.y4;
        if (w0VarI.r(i18)) {
            setStartIconDrawable(w0VarI.g(i18));
            int i19 = m0.k.x4;
            if (w0VarI.r(i19)) {
                setStartIconContentDescription(w0VarI.p(i19));
            }
            setStartIconCheckable(w0VarI.a(m0.k.w4, true));
        }
        int i20 = m0.k.z4;
        if (w0VarI.r(i20)) {
            setStartIconTintList(y0.c.b(context2, w0VarI, i20));
        }
        int i21 = m0.k.A4;
        if (w0VarI.r(i21)) {
            setStartIconTintMode(com.google.android.material.internal.j.d(w0VarI.k(i21, -1), null));
        }
        setBoxBackgroundMode(w0VarI.k(m0.k.A3, 0));
        CheckableImageButton checkableImageButton3 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(i14, (ViewGroup) frameLayout2, false);
        this.f3217f0 = checkableImageButton3;
        frameLayout2.addView(checkableImageButton3);
        checkableImageButton3.setVisibility(8);
        sparseArray.append(-1, new com.google.android.material.textfield.b(this));
        sparseArray.append(0, new com.google.android.material.textfield.g(this));
        sparseArray.append(1, new com.google.android.material.textfield.h(this));
        sparseArray.append(2, new com.google.android.material.textfield.a(this));
        sparseArray.append(3, new com.google.android.material.textfield.d(this));
        int i22 = m0.k.T3;
        if (w0VarI.r(i22)) {
            setEndIconMode(w0VarI.k(i22, 0));
            int i23 = m0.k.S3;
            if (w0VarI.r(i23)) {
                setEndIconDrawable(w0VarI.g(i23));
            }
            int i24 = m0.k.R3;
            if (w0VarI.r(i24)) {
                setEndIconContentDescription(w0VarI.p(i24));
            }
            setEndIconCheckable(w0VarI.a(m0.k.Q3, true));
        } else {
            int i25 = m0.k.n4;
            if (w0VarI.r(i25)) {
                setEndIconMode(w0VarI.a(i25, false) ? 1 : 0);
                setEndIconDrawable(w0VarI.g(m0.k.m4));
                setEndIconContentDescription(w0VarI.p(m0.k.l4));
                int i26 = m0.k.o4;
                if (w0VarI.r(i26)) {
                    setEndIconTintList(y0.c.b(context2, w0VarI, i26));
                }
                int i27 = m0.k.p4;
                if (w0VarI.r(i27)) {
                    setEndIconTintMode(com.google.android.material.internal.j.d(w0VarI.k(i27, -1), null));
                }
            }
        }
        if (!w0VarI.r(m0.k.n4)) {
            int i28 = m0.k.U3;
            if (w0VarI.r(i28)) {
                setEndIconTintList(y0.c.b(context2, w0VarI, i28));
            }
            int i29 = m0.k.V3;
            if (w0VarI.r(i29)) {
                setEndIconTintMode(com.google.android.material.internal.j.d(w0VarI.k(i29, -1), null));
            }
        }
        z zVar = new z(context2);
        this.f3250w = zVar;
        zVar.setId(m0.f.f5010w);
        zVar.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        p.c0(zVar, 1);
        linearLayout.addView(checkableImageButton2);
        linearLayout.addView(zVar);
        z zVar2 = new z(context2);
        this.f3254y = zVar2;
        zVar2.setId(m0.f.f5011x);
        zVar2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 80));
        p.c0(zVar2, 1);
        linearLayout2.addView(zVar2);
        linearLayout2.addView(checkableImageButton);
        linearLayout2.addView(frameLayout2);
        setHelperTextEnabled(zA2);
        setHelperText(charSequenceP2);
        setHelperTextTextAppearance(iN2);
        setErrorEnabled(zA);
        setErrorTextAppearance(iN);
        setErrorContentDescription(charSequenceP);
        setCounterTextAppearance(this.f3232n);
        setCounterOverflowTextAppearance(this.f3230m);
        setPlaceholderText(charSequenceP3);
        setPlaceholderTextAppearance(iN3);
        setPrefixText(charSequenceP4);
        setPrefixTextAppearance(iN4);
        setSuffixText(charSequenceP5);
        setSuffixTextAppearance(iN5);
        int i30 = m0.k.f5067c4;
        if (w0VarI.r(i30)) {
            setErrorTextColor(w0VarI.c(i30));
        }
        int i31 = m0.k.g4;
        if (w0VarI.r(i31)) {
            setHelperTextColor(w0VarI.c(i31));
        }
        int i32 = m0.k.k4;
        if (w0VarI.r(i32)) {
            setHintTextColor(w0VarI.c(i32));
        }
        int i33 = m0.k.P3;
        if (w0VarI.r(i33)) {
            setCounterTextColor(w0VarI.c(i33));
        }
        int i34 = m0.k.N3;
        if (w0VarI.r(i34)) {
            setCounterOverflowTextColor(w0VarI.c(i34));
        }
        int i35 = m0.k.s4;
        if (w0VarI.r(i35)) {
            setPlaceholderTextColor(w0VarI.c(i35));
        }
        int i36 = m0.k.v4;
        if (w0VarI.r(i36)) {
            setPrefixTextColor(w0VarI.c(i36));
        }
        int i37 = m0.k.D4;
        if (w0VarI.r(i37)) {
            setSuffixTextColor(w0VarI.c(i37));
        }
        setCounterEnabled(zA3);
        setEnabled(w0VarI.a(m0.k.f5168w3, true));
        w0VarI.v();
        p.j0(this, 2);
    }

    private void A() {
        Iterator<f> it = this.f3211c0.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
    }

    private void B(int i4) {
        Iterator<g> it = this.f3219g0.iterator();
        while (it.hasNext()) {
            it.next().a(this, i4);
        }
    }

    private void C(Canvas canvas) {
        b1.g gVar = this.D;
        if (gVar != null) {
            Rect bounds = gVar.getBounds();
            bounds.top = bounds.bottom - this.I;
            this.D.draw(canvas);
        }
    }

    private void D(Canvas canvas) {
        if (this.f3256z) {
            this.D0.j(canvas);
        }
    }

    private void E(boolean z4) {
        ValueAnimator valueAnimator = this.F0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.F0.cancel();
        }
        if (z4 && this.E0) {
            h(0.0f);
        } else {
            this.D0.V(0.0f);
        }
        if (z() && ((com.google.android.material.textfield.c) this.C).g0()) {
            x();
        }
        this.C0 = true;
        I();
        u0();
        x0();
    }

    private int F(int i4, boolean z4) {
        int compoundPaddingLeft = i4 + this.f3216f.getCompoundPaddingLeft();
        return (this.f3248v == null || z4) ? compoundPaddingLeft : (compoundPaddingLeft - this.f3250w.getMeasuredWidth()) + this.f3250w.getPaddingLeft();
    }

    private int G(int i4, boolean z4) {
        int compoundPaddingRight = i4 - this.f3216f.getCompoundPaddingRight();
        return (this.f3248v == null || !z4) ? compoundPaddingRight : compoundPaddingRight + this.f3250w.getMeasuredWidth() + this.f3250w.getPaddingRight();
    }

    private boolean H() {
        return this.f3213d0 != 0;
    }

    private void I() {
        TextView textView = this.f3238q;
        if (textView == null || !this.f3236p) {
            return;
        }
        textView.setText((CharSequence) null);
        this.f3238q.setVisibility(4);
    }

    private boolean K() {
        return this.f3237p0.getVisibility() == 0;
    }

    private boolean O() {
        return this.G == 1 && this.f3216f.getMinLines() <= 1;
    }

    private void Q() {
        o();
        U();
        y0();
        if (this.G != 0) {
            n0();
        }
    }

    private void R() {
        if (z()) {
            RectF rectF = this.P;
            this.D0.m(rectF, this.f3216f.getWidth(), this.f3216f.getGravity());
            k(rectF);
            rectF.offset(-getPaddingLeft(), -getPaddingTop());
            ((com.google.android.material.textfield.c) this.C).m0(rectF);
        }
    }

    private static void S(ViewGroup viewGroup, boolean z4) {
        int childCount = viewGroup.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = viewGroup.getChildAt(i4);
            childAt.setEnabled(z4);
            if (childAt instanceof ViewGroup) {
                S((ViewGroup) childAt, z4);
            }
        }
    }

    private void T() {
        TextView textView = this.f3238q;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    private void U() {
        if (b0()) {
            p.d0(this.f3216f, this.C);
        }
    }

    private static void V(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean zC = p.C(checkableImageButton);
        boolean z4 = onLongClickListener != null;
        boolean z5 = zC || z4;
        checkableImageButton.setFocusable(z5);
        checkableImageButton.setClickable(zC);
        checkableImageButton.setPressable(zC);
        checkableImageButton.setLongClickable(z4);
        p.j0(checkableImageButton, z5 ? 1 : 2);
    }

    private static void W(CheckableImageButton checkableImageButton, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnClickListener(onClickListener);
        V(checkableImageButton, onLongClickListener);
    }

    private static void X(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        V(checkableImageButton, onLongClickListener);
    }

    private boolean Z() {
        return (this.f3237p0.getVisibility() == 0 || ((H() && J()) || this.f3252x != null)) && this.f3212d.getMeasuredWidth() > 0;
    }

    private boolean a0() {
        return !(getStartIconDrawable() == null && this.f3248v == null) && this.f3210c.getMeasuredWidth() > 0;
    }

    private boolean b0() {
        EditText editText = this.f3216f;
        return (editText == null || this.C == null || editText.getBackground() != null || this.G == 0) ? false : true;
    }

    private void c0() {
        TextView textView = this.f3238q;
        if (textView == null || !this.f3236p) {
            return;
        }
        textView.setText(this.f3234o);
        this.f3238q.setVisibility(0);
        this.f3238q.bringToFront();
    }

    private void d0(boolean z4) {
        if (!z4 || getEndIconDrawable() == null) {
            l();
            return;
        }
        Drawable drawableMutate = pkg_r.a.m(getEndIconDrawable()).mutate();
        pkg_r.a.i(drawableMutate, this.f3220h.o());
        this.f3217f0.setImageDrawable(drawableMutate);
    }

    private void e0(Rect rect) {
        b1.g gVar = this.D;
        if (gVar != null) {
            int i4 = rect.bottom;
            gVar.setBounds(rect.left, i4 - this.K, rect.right, i4);
        }
    }

    private void f0() {
        if (this.f3228l != null) {
            EditText editText = this.f3216f;
            g0(editText == null ? 0 : editText.getText().length());
        }
    }

    private void g() {
        TextView textView = this.f3238q;
        if (textView != null) {
            this.f3208b.addView(textView);
            this.f3238q.setVisibility(0);
        }
    }

    private com.google.android.material.textfield.e getEndIconDelegate() {
        com.google.android.material.textfield.e eVar = this.f3215e0.get(this.f3213d0);
        return eVar != null ? eVar : this.f3215e0.get(0);
    }

    private CheckableImageButton getEndIconToUpdateDummyDrawable() {
        if (this.f3237p0.getVisibility() == 0) {
            return this.f3237p0;
        }
        if (H() && J()) {
            return this.f3217f0;
        }
        return null;
    }

    private static void h0(Context context, TextView textView, int i4, int i5, boolean z4) {
        textView.setContentDescription(context.getString(z4 ? m0.i.f5024b : m0.i.f5023a, Integer.valueOf(i4), Integer.valueOf(i5)));
    }

    private void i() {
        b1.g gVar = this.C;
        if (gVar == null) {
            return;
        }
        gVar.setShapeAppearanceModel(this.E);
        if (v()) {
            this.C.Z(this.I, this.L);
        }
        int iP = p();
        this.M = iP;
        this.C.V(ColorStateList.valueOf(iP));
        if (this.f3213d0 == 3) {
            this.f3216f.getBackground().invalidateSelf();
        }
        j();
        invalidate();
    }

    private void i0() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.f3228l;
        if (textView != null) {
            Y(textView, this.f3226k ? this.f3230m : this.f3232n);
            if (!this.f3226k && (colorStateList2 = this.f3244t) != null) {
                this.f3228l.setTextColor(colorStateList2);
            }
            if (!this.f3226k || (colorStateList = this.f3246u) == null) {
                return;
            }
            this.f3228l.setTextColor(colorStateList);
        }
    }

    private void j() {
        if (this.D == null) {
            return;
        }
        if (w()) {
            this.D.V(ColorStateList.valueOf(this.L));
        }
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0066  */
    private boolean j0() {
        boolean z4;
        if (this.f3216f == null) {
            return false;
        }
        boolean z5 = true;
        if (a0()) {
            int measuredWidth = this.f3210c.getMeasuredWidth() - this.f3216f.getPaddingLeft();
            if (this.W == null || this.f3207a0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.W = colorDrawable;
                this.f3207a0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] drawableArrA = androidx.core.widget.i.a(this.f3216f);
            Drawable drawable = drawableArrA[0];
            Drawable drawable2 = this.W;
            if (drawable != drawable2) {
                androidx.core.widget.i.i(this.f3216f, drawable2, drawableArrA[1], drawableArrA[2], drawableArrA[3]);
                z4 = true;
            } else {
                z4 = false;
            }
        } else if (this.W != null) {
            Drawable[] drawableArrA2 = androidx.core.widget.i.a(this.f3216f);
            androidx.core.widget.i.i(this.f3216f, null, drawableArrA2[1], drawableArrA2[2], drawableArrA2[3]);
            this.W = null;
            z4 = true;
        } else {
            z4 = false;
        }
        if (Z()) {
            int measuredWidth2 = this.f3254y.getMeasuredWidth() - this.f3216f.getPaddingRight();
            CheckableImageButton endIconToUpdateDummyDrawable = getEndIconToUpdateDummyDrawable();
            if (endIconToUpdateDummyDrawable != null) {
                measuredWidth2 = measuredWidth2 + endIconToUpdateDummyDrawable.getMeasuredWidth() + pkg_y.f.b((ViewGroup.MarginLayoutParams) endIconToUpdateDummyDrawable.getLayoutParams());
            }
            Drawable[] drawableArrA3 = androidx.core.widget.i.a(this.f3216f);
            Drawable drawable3 = this.f3229l0;
            if (drawable3 == null || this.f3231m0 == measuredWidth2) {
                if (drawable3 == null) {
                    ColorDrawable colorDrawable2 = new ColorDrawable();
                    this.f3229l0 = colorDrawable2;
                    this.f3231m0 = measuredWidth2;
                    colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable4 = drawableArrA3[2];
                Drawable drawable5 = this.f3229l0;
                if (drawable4 != drawable5) {
                    this.f3233n0 = drawableArrA3[2];
                    androidx.core.widget.i.i(this.f3216f, drawableArrA3[0], drawableArrA3[1], drawable5, drawableArrA3[3]);
                } else {
                    z5 = z4;
                }
            } else {
                this.f3231m0 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                androidx.core.widget.i.i(this.f3216f, drawableArrA3[0], drawableArrA3[1], this.f3229l0, drawableArrA3[3]);
            }
        } else {
            if (this.f3229l0 == null) {
                return z4;
            }
            Drawable[] drawableArrA4 = androidx.core.widget.i.a(this.f3216f);
            if (drawableArrA4[2] == this.f3229l0) {
                androidx.core.widget.i.i(this.f3216f, drawableArrA4[0], drawableArrA4[1], this.f3233n0, drawableArrA4[3]);
            } else {
                z5 = z4;
            }
            this.f3229l0 = null;
        }
        return z5;
    }

    private void k(RectF rectF) {
        float f4 = rectF.left;
        int i4 = this.F;
        rectF.left = f4 - i4;
        rectF.top -= i4;
        rectF.right += i4;
        rectF.bottom += i4;
    }

    private void l() {
        m(this.f3217f0, this.f3223i0, this.f3221h0, this.f3227k0, this.f3225j0);
    }

    private boolean l0() {
        int iMax;
        if (this.f3216f == null || this.f3216f.getMeasuredHeight() >= (iMax = Math.max(this.f3212d.getMeasuredHeight(), this.f3210c.getMeasuredHeight()))) {
            return false;
        }
        this.f3216f.setMinimumHeight(iMax);
        return true;
    }

    private void m(CheckableImageButton checkableImageButton, boolean z4, ColorStateList colorStateList, boolean z5, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null && (z4 || z5)) {
            drawable = pkg_r.a.m(drawable).mutate();
            if (z4) {
                pkg_r.a.j(drawable, colorStateList);
            }
            if (z5) {
                pkg_r.a.k(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    private void m0(CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
        Drawable drawableMutate = pkg_r.a.m(drawable).mutate();
        pkg_r.a.j(drawableMutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    private void n() {
        m(this.R, this.T, this.S, this.V, this.U);
    }

    private void n0() {
        if (this.G != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f3208b.getLayoutParams();
            int iU = u();
            if (iU != layoutParams.topMargin) {
                layoutParams.topMargin = iU;
                this.f3208b.requestLayout();
            }
        }
    }

    private void o() {
        int i4 = this.G;
        if (i4 == 0) {
            this.C = null;
        } else if (i4 == 1) {
            this.C = new b1.g(this.E);
            this.D = new b1.g();
            return;
        } else {
            if (i4 != 2) {
                throw new IllegalArgumentException(this.G + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            this.C = (!this.f3256z || (this.C instanceof com.google.android.material.textfield.c)) ? new b1.g(this.E) : new com.google.android.material.textfield.c(this.E);
        }
        this.D = null;
    }

    private int p() {
        return this.G == 1 ? s0.a.e(s0.a.d(this, m0.b.f4943k, 0), this.M) : this.M;
    }

    private void p0(boolean z4, boolean z5) {
        ColorStateList textColors;
        com.google.android.material.internal.a aVar;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f3216f;
        boolean z6 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f3216f;
        boolean z7 = editText2 != null && editText2.hasFocus();
        boolean zK = this.f3220h.k();
        ColorStateList colorStateList = this.f3241r0;
        if (colorStateList != null) {
            this.D0.K(colorStateList);
            this.D0.R(this.f3241r0);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList2 = this.f3241r0;
            int colorForState = colorStateList2 != null ? colorStateList2.getColorForState(new int[]{-16842910}, this.B0) : this.B0;
            this.D0.K(ColorStateList.valueOf(colorForState));
            this.D0.R(ColorStateList.valueOf(colorForState));
        } else if (zK) {
            this.D0.K(this.f3220h.p());
        } else {
            if (this.f3226k && (textView = this.f3228l) != null) {
                aVar = this.D0;
                textColors = textView.getTextColors();
            } else if (z7 && (textColors = this.f3243s0) != null) {
                aVar = this.D0;
            }
            aVar.K(textColors);
        }
        if (z6 || (isEnabled() && (z7 || zK))) {
            if (z5 || this.C0) {
                y(z4);
                return;
            }
            return;
        }
        if (z5 || !this.C0) {
            E(z4);
        }
    }

    private Rect q(Rect rect) {
        int paddingTop;
        int iG;
        if (this.f3216f == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.O;
        boolean z4 = p.t(this) == 1;
        rect2.bottom = rect.bottom;
        int i4 = this.G;
        if (i4 != 1) {
            if (i4 != 2) {
                rect2.left = F(rect.left, z4);
                paddingTop = getPaddingTop();
            } else {
                rect2.left = rect.left + this.f3216f.getPaddingLeft();
                rect2.top = rect.top - u();
                iG = rect.right - this.f3216f.getPaddingRight();
            }
            rect2.right = iG;
            return rect2;
        }
        rect2.left = F(rect.left, z4);
        paddingTop = rect.top + this.H;
        rect2.top = paddingTop;
        iG = G(rect.right, z4);
        rect2.right = iG;
        return rect2;
    }

    private void q0() {
        EditText editText;
        if (this.f3238q == null || (editText = this.f3216f) == null) {
            return;
        }
        this.f3238q.setGravity((editText.getGravity() & (-113)) | 48);
        this.f3238q.setPadding(this.f3216f.getCompoundPaddingLeft(), this.f3216f.getCompoundPaddingTop(), this.f3216f.getCompoundPaddingRight(), this.f3216f.getCompoundPaddingBottom());
    }

    private int r(Rect rect, Rect rect2, float f4) {
        return O() ? (int) (rect2.top + f4) : rect.bottom - this.f3216f.getCompoundPaddingBottom();
    }

    private void r0() {
        EditText editText = this.f3216f;
        s0(editText == null ? 0 : editText.getText().length());
    }

    private int s(Rect rect, float f4) {
        return O() ? (int) (rect.centerY() - (f4 / 2.0f)) : rect.top + this.f3216f.getCompoundPaddingTop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s0(int i4) {
        if (i4 != 0 || this.C0) {
            I();
        } else {
            c0();
        }
    }

    private void setEditText(EditText editText) {
        if (this.f3216f != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (this.f3213d0 != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f3216f = editText;
        Q();
        setTextInputAccessibilityDelegate(new e(this));
        this.D0.b0(this.f3216f.getTypeface());
        this.D0.T(this.f3216f.getTextSize());
        int gravity = this.f3216f.getGravity();
        this.D0.L((gravity & (-113)) | 48);
        this.D0.S(gravity);
        this.f3216f.addTextChangedListener(new a());
        if (this.f3241r0 == null) {
            this.f3241r0 = this.f3216f.getHintTextColors();
        }
        if (this.f3256z) {
            if (TextUtils.isEmpty(this.A)) {
                CharSequence hint = this.f3216f.getHint();
                this.f3218g = hint;
                setHint(hint);
                this.f3216f.setHint((CharSequence) null);
            }
            this.B = true;
        }
        if (this.f3228l != null) {
            g0(this.f3216f.getText().length());
        }
        k0();
        this.f3220h.e();
        this.f3210c.bringToFront();
        this.f3212d.bringToFront();
        this.f3214e.bringToFront();
        this.f3237p0.bringToFront();
        A();
        t0();
        w0();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        p0(false, true);
    }

    private void setErrorIconVisible(boolean z4) {
        this.f3237p0.setVisibility(z4 ? 0 : 8);
        this.f3214e.setVisibility(z4 ? 8 : 0);
        w0();
        if (H()) {
            return;
        }
        j0();
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.A)) {
            return;
        }
        this.A = charSequence;
        this.D0.Z(charSequence);
        if (this.C0) {
            return;
        }
        R();
    }

    private void setPlaceholderTextEnabled(boolean z4) {
        if (this.f3236p == z4) {
            return;
        }
        if (z4) {
            z zVar = new z(getContext());
            this.f3238q = zVar;
            zVar.setId(m0.f.f5009v);
            p.c0(this.f3238q, 1);
            setPlaceholderTextAppearance(this.f3242s);
            setPlaceholderTextColor(this.f3240r);
            g();
        } else {
            T();
            this.f3238q = null;
        }
        this.f3236p = z4;
    }

    private Rect t(Rect rect) {
        if (this.f3216f == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.O;
        float fU = this.D0.u();
        rect2.left = rect.left + this.f3216f.getCompoundPaddingLeft();
        rect2.top = s(rect, fU);
        rect2.right = rect.right - this.f3216f.getCompoundPaddingRight();
        rect2.bottom = r(rect, rect2, fU);
        return rect2;
    }

    private void t0() {
        if (this.f3216f == null) {
            return;
        }
        this.f3250w.setPadding(P() ? 0 : this.f3216f.getPaddingLeft(), this.f3216f.getCompoundPaddingTop(), this.f3250w.getCompoundPaddingRight(), this.f3216f.getCompoundPaddingBottom());
    }

    private int u() {
        float fO;
        if (!this.f3256z) {
            return 0;
        }
        int i4 = this.G;
        if (i4 == 0 || i4 == 1) {
            fO = this.D0.o();
        } else {
            if (i4 != 2) {
                return 0;
            }
            fO = this.D0.o() / 2.0f;
        }
        return (int) fO;
    }

    private void u0() {
        this.f3250w.setVisibility((this.f3248v == null || M()) ? 8 : 0);
        j0();
    }

    private boolean v() {
        return this.G == 2 && w();
    }

    private void v0(boolean z4, boolean z5) {
        int defaultColor = this.f3251w0.getDefaultColor();
        int colorForState = this.f3251w0.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f3251w0.getColorForState(new int[]{android.R.attr.state_activated, android.R.attr.state_enabled}, defaultColor);
        if (z4) {
            this.L = colorForState2;
        } else if (z5) {
            this.L = colorForState;
        } else {
            this.L = defaultColor;
        }
    }

    private boolean w() {
        return this.I > -1 && this.L != 0;
    }

    private void w0() {
        if (this.f3216f == null) {
            return;
        }
        TextView textView = this.f3254y;
        textView.setPadding(textView.getPaddingLeft(), this.f3216f.getPaddingTop(), (J() || K()) ? 0 : this.f3216f.getPaddingRight(), this.f3216f.getPaddingBottom());
    }

    private void x() {
        if (z()) {
            ((com.google.android.material.textfield.c) this.C).j0();
        }
    }

    private void x0() {
        int visibility = this.f3254y.getVisibility();
        boolean z4 = (this.f3252x == null || M()) ? false : true;
        this.f3254y.setVisibility(z4 ? 0 : 8);
        if (visibility != this.f3254y.getVisibility()) {
            getEndIconDelegate().c(z4);
        }
        j0();
    }

    private void y(boolean z4) {
        ValueAnimator valueAnimator = this.F0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.F0.cancel();
        }
        if (z4 && this.E0) {
            h(1.0f);
        } else {
            this.D0.V(1.0f);
        }
        this.C0 = false;
        if (z()) {
            R();
        }
        c0();
        u0();
        x0();
    }

    private boolean z() {
        return this.f3256z && !TextUtils.isEmpty(this.A) && (this.C instanceof com.google.android.material.textfield.c);
    }

    public boolean J() {
        return this.f3214e.getVisibility() == 0 && this.f3217f0.getVisibility() == 0;
    }

    public boolean L() {
        return this.f3220h.x();
    }

    final boolean M() {
        return this.C0;
    }

    public boolean N() {
        return this.B;
    }

    public boolean P() {
        return this.R.getVisibility() == 0;
    }

    void Y(TextView textView, int i4) {
        boolean z4 = true;
        try {
            androidx.core.widget.i.n(textView, i4);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                z4 = false;
            }
        } catch (Exception unused) {
        }
        if (z4) {
            androidx.core.widget.i.n(textView, j.f5035a);
            textView.setTextColor(pkg_o.a.b(getContext(), m0.c.f4959a));
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i4, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i4, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.f3208b.addView(view, layoutParams2);
        this.f3208b.setLayoutParams(layoutParams);
        n0();
        setEditText((EditText) view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i4) {
        EditText editText;
        if (this.f3218g == null || (editText = this.f3216f) == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i4);
            return;
        }
        boolean z4 = this.B;
        this.B = false;
        CharSequence hint = editText.getHint();
        this.f3216f.setHint(this.f3218g);
        try {
            super.dispatchProvideAutofillStructure(viewStructure, i4);
        } finally {
            this.f3216f.setHint(hint);
            this.B = z4;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.H0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.H0 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        D(canvas);
        C(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.G0) {
            return;
        }
        this.G0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        com.google.android.material.internal.a aVar = this.D0;
        boolean zY = aVar != null ? aVar.Y(drawableState) | false : false;
        if (this.f3216f != null) {
            o0(p.H(this) && isEnabled());
        }
        k0();
        y0();
        if (zY) {
            invalidate();
        }
        this.G0 = false;
    }

    public void e(f fVar) {
        this.f3211c0.add(fVar);
        if (this.f3216f != null) {
            fVar.a(this);
        }
    }

    public void f(g gVar) {
        this.f3219g0.add(gVar);
    }

    void g0(int i4) {
        boolean z4 = this.f3226k;
        int i5 = this.f3224j;
        if (i5 == -1) {
            this.f3228l.setText(String.valueOf(i4));
            this.f3228l.setContentDescription(null);
            this.f3226k = false;
        } else {
            this.f3226k = i4 > i5;
            h0(getContext(), this.f3228l, i4, this.f3224j, this.f3226k);
            if (z4 != this.f3226k) {
                i0();
            }
            this.f3228l.setText(getContext().getString(m0.i.f5025c, Integer.valueOf(i4), Integer.valueOf(this.f3224j)));
        }
        if (this.f3216f == null || z4 == this.f3226k) {
            return;
        }
        o0(false);
        y0();
        k0();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f3216f;
        return editText != null ? editText.getBaseline() + getPaddingTop() + u() : super.getBaseline();
    }

    b1.g getBoxBackground() {
        int i4 = this.G;
        if (i4 == 1 || i4 == 2) {
            return this.C;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.M;
    }

    public int getBoxBackgroundMode() {
        return this.G;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return this.C.s();
    }

    public float getBoxCornerRadiusBottomStart() {
        return this.C.t();
    }

    public float getBoxCornerRadiusTopEnd() {
        return this.C.G();
    }

    public float getBoxCornerRadiusTopStart() {
        return this.C.F();
    }

    public int getBoxStrokeColor() {
        return this.f3249v0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f3251w0;
    }

    public int getCounterMaxLength() {
        return this.f3224j;
    }

    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.f3222i && this.f3226k && (textView = this.f3228l) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f3244t;
    }

    public ColorStateList getCounterTextColor() {
        return this.f3244t;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f3241r0;
    }

    public EditText getEditText() {
        return this.f3216f;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f3217f0.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f3217f0.getDrawable();
    }

    public int getEndIconMode() {
        return this.f3213d0;
    }

    CheckableImageButton getEndIconView() {
        return this.f3217f0;
    }

    public CharSequence getError() {
        if (this.f3220h.w()) {
            return this.f3220h.n();
        }
        return null;
    }

    public CharSequence getErrorContentDescription() {
        return this.f3220h.m();
    }

    public int getErrorCurrentTextColors() {
        return this.f3220h.o();
    }

    public Drawable getErrorIconDrawable() {
        return this.f3237p0.getDrawable();
    }

    final int getErrorTextCurrentColor() {
        return this.f3220h.o();
    }

    public CharSequence getHelperText() {
        if (this.f3220h.x()) {
            return this.f3220h.q();
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        return this.f3220h.r();
    }

    public CharSequence getHint() {
        if (this.f3256z) {
            return this.A;
        }
        return null;
    }

    final float getHintCollapsedTextHeight() {
        return this.D0.o();
    }

    final int getHintCurrentCollapsedTextColor() {
        return this.D0.r();
    }

    public ColorStateList getHintTextColor() {
        return this.f3243s0;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f3217f0.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f3217f0.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f3236p) {
            return this.f3234o;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f3242s;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f3240r;
    }

    public CharSequence getPrefixText() {
        return this.f3248v;
    }

    public ColorStateList getPrefixTextColor() {
        return this.f3250w.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.f3250w;
    }

    public CharSequence getStartIconContentDescription() {
        return this.R.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.R.getDrawable();
    }

    public CharSequence getSuffixText() {
        return this.f3252x;
    }

    public ColorStateList getSuffixTextColor() {
        return this.f3254y.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.f3254y;
    }

    public Typeface getTypeface() {
        return this.Q;
    }

    void h(float f4) {
        if (this.D0.v() == f4) {
            return;
        }
        if (this.F0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.F0 = valueAnimator;
            valueAnimator.setInterpolator(n0.a.f5239b);
            this.F0.setDuration(167L);
            this.F0.addUpdateListener(new d());
        }
        this.F0.setFloatValues(this.D0.v(), f4);
        this.F0.start();
    }

    void k0() {
        Drawable background;
        TextView textView;
        int currentTextColor;
        EditText editText = this.f3216f;
        if (editText == null || this.G != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (e0.a(background)) {
            background = background.mutate();
        }
        if (this.f3220h.k()) {
            currentTextColor = this.f3220h.o();
        } else {
            if (!this.f3226k || (textView = this.f3228l) == null) {
                pkg_r.a.a(background);
                this.f3216f.refreshDrawableState();
                return;
            }
            currentTextColor = textView.getCurrentTextColor();
        }
        background.setColorFilter(androidx.appcompat.widget.j.e(currentTextColor, PorterDuff.Mode.SRC_IN));
    }

    void o0(boolean z4) {
        p0(z4, false);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        super.onLayout(z4, i4, i5, i6, i7);
        EditText editText = this.f3216f;
        if (editText != null) {
            Rect rect = this.N;
            com.google.android.material.internal.b.a(this, editText, rect);
            e0(rect);
            if (this.f3256z) {
                this.D0.T(this.f3216f.getTextSize());
                int gravity = this.f3216f.getGravity();
                this.D0.L((gravity & (-113)) | 48);
                this.D0.S(gravity);
                this.D0.H(q(rect));
                this.D0.P(t(rect));
                this.D0.E();
                if (!z() || this.C0) {
                    return;
                }
                R();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i4, int i5) {
        super.onMeasure(i4, i5);
        boolean zL0 = l0();
        boolean zJ0 = j0();
        if (zL0 || zJ0) {
            this.f3216f.post(new c());
        }
        q0();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.f());
        setError(hVar.f3263d);
        if (hVar.f3264e) {
            this.f3217f0.post(new b());
        }
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        h hVar = new h(super.onSaveInstanceState());
        if (this.f3220h.k()) {
            hVar.f3263d = getError();
        }
        hVar.f3264e = H() && this.f3217f0.isChecked();
        return hVar;
    }

    public void setBoxBackgroundColor(int i4) {
        if (this.M != i4) {
            this.M = i4;
            this.f3253x0 = i4;
            i();
        }
    }

    public void setBoxBackgroundColorResource(int i4) {
        setBoxBackgroundColor(pkg_o.a.b(getContext(), i4));
    }

    public void setBoxBackgroundMode(int i4) {
        if (i4 == this.G) {
            return;
        }
        this.G = i4;
        if (this.f3216f != null) {
            Q();
        }
    }

    public void setBoxStrokeColor(int i4) {
        if (this.f3249v0 != i4) {
            this.f3249v0 = i4;
            y0();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        int defaultColor;
        if (!colorStateList.isStateful()) {
            if (this.f3249v0 != colorStateList.getDefaultColor()) {
                defaultColor = colorStateList.getDefaultColor();
            }
            y0();
        } else {
            this.f3245t0 = colorStateList.getDefaultColor();
            this.B0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f3247u0 = colorStateList.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
            defaultColor = colorStateList.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
        }
        this.f3249v0 = defaultColor;
        y0();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f3251w0 != colorStateList) {
            this.f3251w0 = colorStateList;
            y0();
        }
    }

    public void setCounterEnabled(boolean z4) {
        if (this.f3222i != z4) {
            if (z4) {
                z zVar = new z(getContext());
                this.f3228l = zVar;
                zVar.setId(m0.f.f5006s);
                Typeface typeface = this.Q;
                if (typeface != null) {
                    this.f3228l.setTypeface(typeface);
                }
                this.f3228l.setMaxLines(1);
                this.f3220h.d(this.f3228l, 2);
                pkg_y.f.c((ViewGroup.MarginLayoutParams) this.f3228l.getLayoutParams(), getResources().getDimensionPixelOffset(m0.d.f4982s));
                i0();
                f0();
            } else {
                this.f3220h.y(this.f3228l, 2);
                this.f3228l = null;
            }
            this.f3222i = z4;
        }
    }

    public void setCounterMaxLength(int i4) {
        if (this.f3224j != i4) {
            if (i4 <= 0) {
                i4 = -1;
            }
            this.f3224j = i4;
            if (this.f3222i) {
                f0();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i4) {
        if (this.f3230m != i4) {
            this.f3230m = i4;
            i0();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f3246u != colorStateList) {
            this.f3246u = colorStateList;
            i0();
        }
    }

    public void setCounterTextAppearance(int i4) {
        if (this.f3232n != i4) {
            this.f3232n = i4;
            i0();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f3244t != colorStateList) {
            this.f3244t = colorStateList;
            i0();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f3241r0 = colorStateList;
        this.f3243s0 = colorStateList;
        if (this.f3216f != null) {
            o0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z4) {
        S(this, z4);
        super.setEnabled(z4);
    }

    public void setEndIconActivated(boolean z4) {
        this.f3217f0.setActivated(z4);
    }

    public void setEndIconCheckable(boolean z4) {
        this.f3217f0.setCheckable(z4);
    }

    public void setEndIconContentDescription(int i4) {
        setEndIconContentDescription(i4 != 0 ? getResources().getText(i4) : null);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        if (getEndIconContentDescription() != charSequence) {
            this.f3217f0.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(int i4) {
        setEndIconDrawable(i4 != 0 ? pkg_c.a.b(getContext(), i4) : null);
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.f3217f0.setImageDrawable(drawable);
    }

    public void setEndIconMode(int i4) {
        int i5 = this.f3213d0;
        this.f3213d0 = i4;
        setEndIconVisible(i4 != 0);
        if (getEndIconDelegate().b(this.G)) {
            getEndIconDelegate().a();
            l();
            B(i5);
        } else {
            throw new IllegalStateException("The current box background mode " + this.G + " is not supported by the end icon mode " + i4);
        }
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        W(this.f3217f0, onClickListener, this.f3235o0);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f3235o0 = onLongClickListener;
        X(this.f3217f0, onLongClickListener);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        if (this.f3221h0 != colorStateList) {
            this.f3221h0 = colorStateList;
            this.f3223i0 = true;
            l();
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        if (this.f3225j0 != mode) {
            this.f3225j0 = mode;
            this.f3227k0 = true;
            l();
        }
    }

    public void setEndIconVisible(boolean z4) {
        if (J() != z4) {
            this.f3217f0.setVisibility(z4 ? 0 : 8);
            w0();
            j0();
        }
    }

    public void setError(CharSequence charSequence) {
        if (!this.f3220h.w()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.f3220h.s();
        } else {
            this.f3220h.L(charSequence);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        this.f3220h.A(charSequence);
    }

    public void setErrorEnabled(boolean z4) {
        this.f3220h.B(z4);
    }

    public void setErrorIconDrawable(int i4) {
        setErrorIconDrawable(i4 != 0 ? pkg_c.a.b(getContext(), i4) : null);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f3237p0.setImageDrawable(drawable);
        setErrorIconVisible(drawable != null && this.f3220h.w());
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.f3239q0 = colorStateList;
        Drawable drawable = this.f3237p0.getDrawable();
        if (drawable != null) {
            drawable = pkg_r.a.m(drawable).mutate();
            pkg_r.a.j(drawable, colorStateList);
        }
        if (this.f3237p0.getDrawable() != drawable) {
            this.f3237p0.setImageDrawable(drawable);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f3237p0.getDrawable();
        if (drawable != null) {
            drawable = pkg_r.a.m(drawable).mutate();
            pkg_r.a.k(drawable, mode);
        }
        if (this.f3237p0.getDrawable() != drawable) {
            this.f3237p0.setImageDrawable(drawable);
        }
    }

    public void setErrorTextAppearance(int i4) {
        this.f3220h.C(i4);
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        this.f3220h.D(colorStateList);
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (L()) {
                setHelperTextEnabled(false);
            }
        } else {
            if (!L()) {
                setHelperTextEnabled(true);
            }
            this.f3220h.M(charSequence);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        this.f3220h.G(colorStateList);
    }

    public void setHelperTextEnabled(boolean z4) {
        this.f3220h.F(z4);
    }

    public void setHelperTextTextAppearance(int i4) {
        this.f3220h.E(i4);
    }

    public void setHint(CharSequence charSequence) {
        if (this.f3256z) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z4) {
        this.E0 = z4;
    }

    public void setHintEnabled(boolean z4) {
        if (z4 != this.f3256z) {
            this.f3256z = z4;
            if (z4) {
                CharSequence hint = this.f3216f.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.A)) {
                        setHint(hint);
                    }
                    this.f3216f.setHint((CharSequence) null);
                }
                this.B = true;
            } else {
                this.B = false;
                if (!TextUtils.isEmpty(this.A) && TextUtils.isEmpty(this.f3216f.getHint())) {
                    this.f3216f.setHint(this.A);
                }
                setHintInternal(null);
            }
            if (this.f3216f != null) {
                n0();
            }
        }
    }

    public void setHintTextAppearance(int i4) {
        this.D0.I(i4);
        this.f3243s0 = this.D0.n();
        if (this.f3216f != null) {
            o0(false);
            n0();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f3243s0 != colorStateList) {
            if (this.f3241r0 == null) {
                this.D0.K(colorStateList);
            }
            this.f3243s0 = colorStateList;
            if (this.f3216f != null) {
                o0(false);
            }
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i4) {
        setPasswordVisibilityToggleContentDescription(i4 != 0 ? getResources().getText(i4) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f3217f0.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i4) {
        setPasswordVisibilityToggleDrawable(i4 != 0 ? pkg_c.a.b(getContext(), i4) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f3217f0.setImageDrawable(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z4) {
        if (z4 && this.f3213d0 != 1) {
            setEndIconMode(1);
        } else {
            if (z4) {
                return;
            }
            setEndIconMode(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.f3221h0 = colorStateList;
        this.f3223i0 = true;
        l();
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.f3225j0 = mode;
        this.f3227k0 = true;
        l();
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f3236p && TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f3236p) {
                setPlaceholderTextEnabled(true);
            }
            this.f3234o = charSequence;
        }
        r0();
    }

    public void setPlaceholderTextAppearance(int i4) {
        this.f3242s = i4;
        TextView textView = this.f3238q;
        if (textView != null) {
            androidx.core.widget.i.n(textView, i4);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f3240r != colorStateList) {
            this.f3240r = colorStateList;
            TextView textView = this.f3238q;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.f3248v = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f3250w.setText(charSequence);
        u0();
    }

    public void setPrefixTextAppearance(int i4) {
        androidx.core.widget.i.n(this.f3250w, i4);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f3250w.setTextColor(colorStateList);
    }

    public void setStartIconCheckable(boolean z4) {
        this.R.setCheckable(z4);
    }

    public void setStartIconContentDescription(int i4) {
        setStartIconContentDescription(i4 != 0 ? getResources().getText(i4) : null);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        if (getStartIconContentDescription() != charSequence) {
            this.R.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i4) {
        setStartIconDrawable(i4 != 0 ? pkg_c.a.b(getContext(), i4) : null);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.R.setImageDrawable(drawable);
        if (drawable != null) {
            setStartIconVisible(true);
            n();
        } else {
            setStartIconVisible(false);
            setStartIconOnClickListener(null);
            setStartIconOnLongClickListener(null);
            setStartIconContentDescription((CharSequence) null);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        W(this.R, onClickListener, this.f3209b0);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f3209b0 = onLongClickListener;
        X(this.R, onLongClickListener);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        if (this.S != colorStateList) {
            this.S = colorStateList;
            this.T = true;
            n();
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        if (this.U != mode) {
            this.U = mode;
            this.V = true;
            n();
        }
    }

    public void setStartIconVisible(boolean z4) {
        if (P() != z4) {
            this.R.setVisibility(z4 ? 0 : 8);
            t0();
            j0();
        }
    }

    public void setSuffixText(CharSequence charSequence) {
        this.f3252x = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f3254y.setText(charSequence);
        x0();
    }

    public void setSuffixTextAppearance(int i4) {
        androidx.core.widget.i.n(this.f3254y, i4);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f3254y.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(e eVar) {
        EditText editText = this.f3216f;
        if (editText != null) {
            p.a0(editText, eVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.Q) {
            this.Q = typeface;
            this.D0.b0(typeface);
            this.f3220h.I(typeface);
            TextView textView = this.f3228l;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0056  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:74:0x0102  */
    void y0() {
        int currentTextColor;
        TextView textView;
        int i4;
        int i5;
        EditText editText;
        EditText editText2;
        if (this.C == null || this.G == 0) {
            return;
        }
        boolean z4 = false;
        boolean z5 = isFocused() || ((editText2 = this.f3216f) != null && editText2.hasFocus());
        boolean z6 = isHovered() || ((editText = this.f3216f) != null && editText.isHovered());
        if (isEnabled()) {
            if (this.f3220h.k()) {
                if (this.f3251w0 != null) {
                    v0(z5, z6);
                } else {
                    currentTextColor = this.f3220h.o();
                }
            } else if (!this.f3226k || (textView = this.f3228l) == null) {
                if (z5) {
                    currentTextColor = this.f3249v0;
                } else {
                    currentTextColor = z6 ? this.f3247u0 : this.f3245t0;
                }
            } else if (this.f3251w0 != null) {
                v0(z5, z6);
            } else {
                currentTextColor = textView.getCurrentTextColor();
            }
            if (getErrorIconDrawable() != null && this.f3220h.w() && this.f3220h.k()) {
                z4 = true;
            }
            setErrorIconVisible(z4);
            m0(this.f3237p0, this.f3239q0);
            m0(this.R, this.S);
            m0(this.f3217f0, this.f3221h0);
            if (getEndIconDelegate().d()) {
                d0(this.f3220h.k());
            }
            if (z5 || !isEnabled()) {
                i4 = this.J;
            } else {
                i4 = this.K;
            }
            this.I = i4;
            if (this.G == 1) {
                if (!isEnabled()) {
                    i5 = this.f3255y0;
                } else if (!z6 && !z5) {
                    i5 = this.A0;
                } else if (z5) {
                    i5 = this.f3257z0;
                } else {
                    i5 = this.f3253x0;
                }
                this.M = i5;
            }
            i();
        }
        currentTextColor = this.B0;
        this.L = currentTextColor;
        if (getErrorIconDrawable() != null) {
            z4 = true;
        }
        setErrorIconVisible(z4);
        m0(this.f3237p0, this.f3239q0);
        m0(this.R, this.S);
        m0(this.f3217f0, this.f3221h0);
        if (getEndIconDelegate().d()) {
            d0(this.f3220h.k());
        }
        if (z5) {
            i4 = this.J;
        } else {
            i4 = this.J;
        }
        this.I = i4;
        if (this.G == 1) {
            if (!isEnabled()) {
                i5 = this.f3255y0;
            } else if (!z6) {
                if (z5) {
                    i5 = this.f3257z0;
                } else {
                    i5 = this.f3253x0;
                }
            } else if (z5) {
                i5 = this.f3257z0;
            } else {
                i5 = this.f3253x0;
            }
            this.M = i5;
        }
        i();
    }
}
