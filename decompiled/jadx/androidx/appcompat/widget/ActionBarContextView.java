package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class ActionBarContextView extends androidx.appcompat.widget.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CharSequence f742j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CharSequence f743k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View f744l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f745m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private LinearLayout f746n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f747o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f748p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f749q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f750r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f751s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f752t;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f.b f753b;

        a(f.b bVar) {
            this.f753b = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f753b.c();
        }
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.a.f9j);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        w0 w0VarU = w0.u(context, attributeSet, a.j.f253y, i4, 0);
        y.p.d0(this, w0VarU.g(a.j.f258z));
        this.f749q = w0VarU.n(a.j.D, 0);
        this.f750r = w0VarU.n(a.j.C, 0);
        this.f910f = w0VarU.m(a.j.B, 0);
        this.f752t = w0VarU.n(a.j.A, a.g.f101d);
        w0VarU.v();
    }

    private void i() {
        if (this.f746n == null) {
            LayoutInflater.from(getContext()).inflate(a.g.f98a, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f746n = linearLayout;
            this.f747o = (TextView) linearLayout.findViewById(a.f.f76e);
            this.f748p = (TextView) this.f746n.findViewById(a.f.f75d);
            if (this.f749q != 0) {
                this.f747o.setTextAppearance(getContext(), this.f749q);
            }
            if (this.f750r != 0) {
                this.f748p.setTextAppearance(getContext(), this.f750r);
            }
        }
        this.f747o.setText(this.f742j);
        this.f748p.setText(this.f743k);
        boolean z4 = !TextUtils.isEmpty(this.f742j);
        boolean z5 = !TextUtils.isEmpty(this.f743k);
        int i4 = 0;
        this.f748p.setVisibility(z5 ? 0 : 8);
        LinearLayout linearLayout2 = this.f746n;
        if (!z4 && !z5) {
            i4 = 8;
        }
        linearLayout2.setVisibility(i4);
        if (this.f746n.getParent() == null) {
            addView(this.f746n);
        }
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ y.t f(int i4, long j4) {
        return super.f(i4, j4);
    }

    public void g() {
        if (this.f744l == null) {
            k();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f743k;
    }

    public CharSequence getTitle() {
        return this.f742j;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0040  */
    public void h(f.b bVar) {
        View viewInflate;
        c cVar;
        View view = this.f744l;
        if (view != null) {
            if (view.getParent() == null) {
                viewInflate = this.f744l;
            }
            this.f744l.findViewById(a.f.f80i).setOnClickListener(new a(bVar));
            androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) bVar.e();
            cVar = this.f909e;
            if (cVar != null) {
                cVar.x();
            }
            c cVar2 = new c(getContext());
            this.f909e = cVar2;
            cVar2.I(true);
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
            eVar.c(this.f909e, this.f907c);
            ActionMenuView actionMenuView = (ActionMenuView) this.f909e.o(this);
            this.f908d = actionMenuView;
            y.p.d0(actionMenuView, null);
            addView(this.f908d, layoutParams);
        }
        viewInflate = LayoutInflater.from(getContext()).inflate(this.f752t, (ViewGroup) this, false);
        this.f744l = viewInflate;
        addView(viewInflate);
        this.f744l.findViewById(a.f.f80i).setOnClickListener(new a(bVar));
        androidx.appcompat.view.menu.e eVar2 = (androidx.appcompat.view.menu.e) bVar.e();
        cVar = this.f909e;
        if (cVar != null) {
            cVar.x();
        }
        c cVar3 = new c(getContext());
        this.f909e = cVar3;
        cVar3.I(true);
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-2, -1);
        eVar2.c(this.f909e, this.f907c);
        ActionMenuView actionMenuView2 = (ActionMenuView) this.f909e.o(this);
        this.f908d = actionMenuView2;
        y.p.d0(actionMenuView2, null);
        addView(this.f908d, layoutParams2);
    }

    public boolean j() {
        return this.f751s;
    }

    public void k() {
        removeAllViews();
        this.f745m = null;
        this.f908d = null;
    }

    public boolean l() {
        c cVar = this.f909e;
        if (cVar != null) {
            return cVar.J();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c cVar = this.f909e;
        if (cVar != null) {
            cVar.A();
            this.f909e.B();
        }
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() != 32) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            return;
        }
        accessibilityEvent.setSource(this);
        accessibilityEvent.setClassName(getClass().getName());
        accessibilityEvent.setPackageName(getContext().getPackageName());
        accessibilityEvent.setContentDescription(this.f742j);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        boolean zB = c1.b(this);
        int paddingRight = zB ? (i6 - i4) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i7 - i5) - getPaddingTop()) - getPaddingBottom();
        View view = this.f744l;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f744l.getLayoutParams();
            int i8 = zB ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i9 = zB ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int iD = androidx.appcompat.widget.a.d(paddingRight, i8, zB);
            paddingRight = androidx.appcompat.widget.a.d(iD + e(this.f744l, iD, paddingTop, paddingTop2, zB), i9, zB);
        }
        int iE = paddingRight;
        LinearLayout linearLayout = this.f746n;
        if (linearLayout != null && this.f745m == null && linearLayout.getVisibility() != 8) {
            iE += e(this.f746n, iE, paddingTop, paddingTop2, zB);
        }
        int i10 = iE;
        View view2 = this.f745m;
        if (view2 != null) {
            e(view2, i10, paddingTop, paddingTop2, zB);
        }
        int paddingLeft = zB ? getPaddingLeft() : (i6 - i4) - getPaddingRight();
        ActionMenuView actionMenuView = this.f908d;
        if (actionMenuView != null) {
            e(actionMenuView, paddingLeft, paddingTop, paddingTop2, !zB);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i4, int i5) {
        if (View.MeasureSpec.getMode(i4) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (View.MeasureSpec.getMode(i5) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = View.MeasureSpec.getSize(i4);
        int size2 = this.f910f;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i5);
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingTop;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, RecyclerView.UNDEFINED_DURATION);
        View view = this.f744l;
        if (view != null) {
            int iC = c(view, paddingLeft, iMakeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f744l.getLayoutParams();
            paddingLeft = iC - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f908d;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = c(this.f908d, paddingLeft, iMakeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.f746n;
        if (linearLayout != null && this.f745m == null) {
            if (this.f751s) {
                this.f746n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f746n.getMeasuredWidth();
                boolean z4 = measuredWidth <= paddingLeft;
                if (z4) {
                    paddingLeft -= measuredWidth;
                }
                this.f746n.setVisibility(z4 ? 0 : 8);
            } else {
                paddingLeft = c(linearLayout, paddingLeft, iMakeMeasureSpec, 0);
            }
        }
        View view2 = this.f745m;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i6 = layoutParams.width;
            int i7 = i6 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i6 >= 0) {
                paddingLeft = Math.min(i6, paddingLeft);
            }
            int i8 = layoutParams.height;
            int i9 = i8 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i8 >= 0) {
                iMin = Math.min(i8, iMin);
            }
            this.f745m.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i7), View.MeasureSpec.makeMeasureSpec(iMin, i9));
        }
        if (this.f910f > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            int measuredHeight = getChildAt(i11).getMeasuredHeight() + paddingTop;
            if (measuredHeight > i10) {
                i10 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i10);
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.a
    public void setContentHeight(int i4) {
        this.f910f = i4;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f745m;
        if (view2 != null) {
            removeView(view2);
        }
        this.f745m = view;
        if (view != null && (linearLayout = this.f746n) != null) {
            removeView(linearLayout);
            this.f746n = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f743k = charSequence;
        i();
    }

    public void setTitle(CharSequence charSequence) {
        this.f742j = charSequence;
        i();
    }

    public void setTitleOptional(boolean z4) {
        if (z4 != this.f751s) {
            requestLayout();
        }
        this.f751s = z4;
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i4) {
        super.setVisibility(i4);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
