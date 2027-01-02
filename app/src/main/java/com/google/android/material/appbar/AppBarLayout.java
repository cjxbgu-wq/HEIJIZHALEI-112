package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import b1.g;
import b1.h;
import java.lang.ref.WeakReference;
import java.util.List;
import m0.j;
import m0.k;
import pkg_y.i;
import pkg_y.p;
import pkg_y.x;
import pkg_z.f;

public class AppBarLayout extends LinearLayout implements CoordinatorLayout.b {

    public AppBarLayout(Context context) {
        this(context, null);
    }

    public AppBarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppBarLayout(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        setOrientation(LinearLayout.VERTICAL);
        setWillNotDraw(false);
    }

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f2664s = j.f5036b;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2668e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2669f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2670g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private x f2671h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<b> f2672i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f2673j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f2674k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f2675l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f2676m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f2677n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private WeakReference<View> f2678o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ValueAnimator f2679p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int[] f2680q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Drawable f2681r;

    protected static class BaseBehavior<T extends AppBarLayout> extends com.google.android.material.appbar.a<T> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f2682k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f2683l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private ValueAnimator f2684m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f2685n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f2686o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private float f2687p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private WeakReference<View> f2688q;

        class a implements ValueAnimator.AnimatorUpdateListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CoordinatorLayout f2689a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ AppBarLayout f2690b;

            a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
                this.f2689a = coordinatorLayout;
                this.f2690b = appBarLayout;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BaseBehavior.this.P(this.f2689a, (T) this.f2690b, ((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        }

        class b implements f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CoordinatorLayout f2692a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ AppBarLayout f2693b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ View f2694c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ int f2695d;

            b(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i4) {
                this.f2692a = coordinatorLayout;
                this.f2693b = appBarLayout;
                this.f2694c = view;
                this.f2695d = i4;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // z.f
            public boolean a(View view, f.a aVar) {
                BaseBehavior.this.q(this.f2692a, (T) this.f2693b, this.f2694c, 0, this.f2695d, new int[]{0, 0}, 1);
                return true;
            }
        }

        class c implements f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ AppBarLayout f2697a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f2698b;

            c(AppBarLayout appBarLayout, boolean z4) {
                this.f2697a = appBarLayout;
                this.f2698b = z4;
            }

            @Override // z.f
            public boolean a(View view, f.a aVar) {
                this.f2697a.setExpanded(this.f2698b);
                return true;
            }
        }

        protected static class d extends pkg_b0.a {
            public static final Parcelable.Creator<d> CREATOR = new a();

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f2700d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            float f2701e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            boolean f2702f;

            static class a implements Parcelable.ClassLoaderCreator<d> {
                a() {
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public d createFromParcel(Parcel parcel) {
                    return new d(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public d createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return new d(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public d[] newArray(int i4) {
                    return new d[i4];
                }
            }

            public d(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f2700d = parcel.readInt();
                this.f2701e = parcel.readFloat();
                this.f2702f = parcel.readByte() != 0;
            }

            public d(Parcelable parcelable) {
                super(parcelable);
            }

            @Override // b0.a, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i4) {
                super.writeToParcel(parcel, i4);
                parcel.writeInt(this.f2700d);
                parcel.writeFloat(this.f2701e);
                parcel.writeByte(this.f2702f ? (byte) 1 : (byte) 0);
            }
        }

        public BaseBehavior() {
            this.f2685n = -1;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2685n = -1;
        }

        private void S(CoordinatorLayout coordinatorLayout, T t4, View view) {
            if (M() != (-t4.getTotalScrollRange()) && view.canScrollVertically(1)) {
                T(coordinatorLayout, t4, pkg_z.c.a.f6628q, false);
            }
            if (M() != 0) {
                if (!view.canScrollVertically(-1)) {
                    T(coordinatorLayout, t4, pkg_z.c.a.f6629r, true);
                    return;
                }
                int i4 = -t4.getDownNestedPreScrollRange();
                if (i4 != 0) {
                    p.X(coordinatorLayout, pkg_z.c.a.f6629r, null, new b(coordinatorLayout, t4, view, i4));
                }
            }
        }

        private void T(CoordinatorLayout coordinatorLayout, T t4, pkg_z.c.a aVar, boolean z4) {
            p.X(coordinatorLayout, aVar, null, new c(t4, z4));
        }

        private void U(CoordinatorLayout coordinatorLayout, T t4, int i4, float f4) {
            int iAbs = Math.abs(M() - i4);
            float fAbs = Math.abs(f4);
            V(coordinatorLayout, t4, i4, fAbs > 0.0f ? Math.round((iAbs / fAbs) * 1000.0f) * 3 : (int) (((iAbs / t4.getHeight()) + 1.0f) * 150.0f));
        }

        private void V(CoordinatorLayout coordinatorLayout, T t4, int i4, int i5) {
            int iM = M();
            if (iM == i4) {
                ValueAnimator valueAnimator = this.f2684m;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.f2684m.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.f2684m;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f2684m = valueAnimator3;
                valueAnimator3.setInterpolator(n0.a.f5242e);
                this.f2684m.addUpdateListener(new a(coordinatorLayout, t4));
            } else {
                valueAnimator2.cancel();
            }
            this.f2684m.setDuration(Math.min(i5, 600));
            this.f2684m.setIntValues(iM, i4);
            this.f2684m.start();
        }

        private boolean X(CoordinatorLayout coordinatorLayout, T t4, View view) {
            return t4.h() && coordinatorLayout.getHeight() - view.getHeight() <= t4.getHeight();
        }

        private static boolean Y(int i4, int i5) {
            return (i4 & i5) == i5;
        }

        private View Z(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = coordinatorLayout.getChildAt(i4);
                if ((childAt instanceof i) || (childAt instanceof ListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        private static View a0(AppBarLayout appBarLayout, int i4) {
            int iAbs = Math.abs(i4);
            int childCount = appBarLayout.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = appBarLayout.getChildAt(i5);
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    return childAt;
                }
            }
            return null;
        }

        private int b0(T t4, int i4) {
            int childCount = t4.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = t4.getChildAt(i5);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                AppBarLayout.c cVar = (AppBarLayout.c) childAt.getLayoutParams();
                if (Y(cVar.a(), 32)) {
                    top -= ((LinearLayout.LayoutParams) cVar).topMargin;
                    bottom += ((LinearLayout.LayoutParams) cVar).bottomMargin;
                }
                int i6 = -i4;
                if (top <= i6 && bottom >= i6) {
                    return i5;
                }
            }
            return -1;
        }

        private int e0(T t4, int i4) {
            int iAbs = Math.abs(i4);
            int childCount = t4.getChildCount();
            int topInset = 0;
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = t4.getChildAt(i5);
                AppBarLayout.c cVar = (AppBarLayout.c) childAt.getLayoutParams();
                Interpolator interpolatorB = cVar.b();
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    if (interpolatorB == null) {
                        break;
                    }
                    int iA = cVar.a();
                    if ((iA & 1) != 0) {
                        topInset = 0 + childAt.getHeight() + ((LinearLayout.LayoutParams) cVar).topMargin + ((LinearLayout.LayoutParams) cVar).bottomMargin;
                        if ((iA & 2) != 0) {
                            topInset -= p.u(childAt);
                        }
                    }
                    if (p.q(childAt)) {
                        topInset -= t4.getTopInset();
                    }
                    if (topInset <= 0) {
                        break;
                    }
                    float f4 = topInset;
                    return Integer.signum(i4) * (childAt.getTop() + Math.round(f4 * interpolatorB.getInterpolation((iAbs - childAt.getTop()) / f4)));
                }
            }
            return i4;
        }

        private boolean p0(CoordinatorLayout coordinatorLayout, T t4) {
            List<View> listT = coordinatorLayout.t(t4);
            int size = listT.size();
            for (int i4 = 0; i4 < size; i4++) {
                CoordinatorLayout.c cVarF = ((CoordinatorLayout.f) listT.get(i4).getLayoutParams()).f();
                if (cVarF instanceof ScrollingViewBehavior) {
                    return ((ScrollingViewBehavior) cVarF).K() != 0;
                }
            }
            return false;
        }

        private void q0(CoordinatorLayout coordinatorLayout, T t4) {
            int iM = M();
            int iB0 = b0(t4, iM);
            if (iB0 >= 0) {
                View childAt = t4.getChildAt(iB0);
                AppBarLayout.c cVar = (AppBarLayout.c) childAt.getLayoutParams();
                int iA = cVar.a();
                if ((iA & 17) == 17) {
                    int i4 = -childAt.getTop();
                    int iU = -childAt.getBottom();
                    if (iB0 == t4.getChildCount() - 1) {
                        iU += t4.getTopInset();
                    }
                    if (Y(iA, 2)) {
                        iU += p.u(childAt);
                    } else if (Y(iA, 5)) {
                        int iU2 = p.u(childAt) + iU;
                        if (iM < iU2) {
                            i4 = iU2;
                        } else {
                            iU = iU2;
                        }
                    }
                    if (Y(iA, 32)) {
                        i4 += ((LinearLayout.LayoutParams) cVar).topMargin;
                        iU -= ((LinearLayout.LayoutParams) cVar).bottomMargin;
                    }
                    if (iM < (iU + i4) / 2) {
                        i4 = iU;
                    }
                    U(coordinatorLayout, t4, t.a.b(i4, -t4.getTotalScrollRange(), 0), 0.0f);
                }
            }
        }

        private void r0(CoordinatorLayout coordinatorLayout, T t4) {
            p.V(coordinatorLayout, pkg_z.c.a.f6628q.b());
            p.V(coordinatorLayout, pkg_z.c.a.f6629r.b());
            View viewZ = Z(coordinatorLayout);
            if (viewZ == null || t4.getTotalScrollRange() == 0 || !(((CoordinatorLayout.f) viewZ.getLayoutParams()).f() instanceof ScrollingViewBehavior)) {
                return;
            }
            S(coordinatorLayout, t4, viewZ);
        }

        private void s0(CoordinatorLayout coordinatorLayout, T t4, int i4, int i5, boolean z4) {
            View viewA0 = a0(t4, i4);
            if (viewA0 != null) {
                int iA = ((AppBarLayout.c) viewA0.getLayoutParams()).a();
                boolean zR = false;
                if ((iA & 1) != 0) {
                    int iU = p.u(viewA0);
                    if (i5 <= 0 || (iA & 12) == 0 ? !((iA & 2) == 0 || (-i4) < (viewA0.getBottom() - iU) - t4.getTopInset()) : (-i4) >= (viewA0.getBottom() - iU) - t4.getTopInset()) {
                        zR = true;
                    }
                }
                if (t4.j()) {
                    zR = t4.r(Z(coordinatorLayout));
                }
                boolean zP = t4.p(zR);
                if (z4 || (zP && p0(coordinatorLayout, t4))) {
                    t4.jumpDrawablesToCurrentState();
                }
            }
        }

        @Override // com.google.android.material.appbar.a
        int M() {
            return E() + this.f2682k;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.a
        /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
        public boolean H(T t4) {
            WeakReference<View> weakReference = this.f2688q;
            if (weakReference == null) {
                return true;
            }
            View view = weakReference.get();
            return (view == null || !view.isShown() || view.canScrollVertically(-1)) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.a
        /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
        public int K(T t4) {
            return -t4.getDownNestedScrollRange();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.a
        /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
        public int L(T t4) {
            return t4.getTotalScrollRange();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.a
        /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
        public void N(CoordinatorLayout coordinatorLayout, T t4) {
            q0(coordinatorLayout, t4);
            if (t4.j()) {
                t4.p(t4.r(Z(coordinatorLayout)));
            }
        }

        @Override // com.google.android.material.appbar.c, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
        public boolean l(CoordinatorLayout coordinatorLayout, T t4, int i4) {
            boolean zL = super.l(coordinatorLayout, t4, i4);
            int pendingAction = t4.getPendingAction();
            int i5 = this.f2685n;
            if (i5 >= 0 && (pendingAction & 8) == 0) {
                View childAt = t4.getChildAt(i5);
                P(coordinatorLayout, t4, (-childAt.getBottom()) + (this.f2686o ? p.u(childAt) + t4.getTopInset() : Math.round(childAt.getHeight() * this.f2687p)));
            } else if (pendingAction != 0) {
                boolean z4 = (pendingAction & 4) != 0;
                if ((pendingAction & 2) != 0) {
                    int i6 = -t4.getUpNestedPreScrollRange();
                    if (z4) {
                        U(coordinatorLayout, t4, i6, 0.0f);
                    } else {
                        P(coordinatorLayout, t4, i6);
                    }
                } else if ((pendingAction & 1) != 0) {
                    if (z4) {
                        U(coordinatorLayout, t4, 0, 0.0f);
                    } else {
                        P(coordinatorLayout, t4, 0);
                    }
                }
            }
            t4.l();
            this.f2685n = -1;
            G(t.a.b(E(), -t4.getTotalScrollRange(), 0));
            s0(coordinatorLayout, t4, E(), 0, true);
            t4.k(E());
            r0(coordinatorLayout, t4);
            return zL;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
        public boolean m(CoordinatorLayout coordinatorLayout, T t4, int i4, int i5, int i6, int i7) {
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) t4.getLayoutParams())).height != -2) {
                return super.m(coordinatorLayout, t4, i4, i5, i6, i7);
            }
            coordinatorLayout.K(t4, i4, i5, View.MeasureSpec.makeMeasureSpec(0, 0), i7);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
        public void q(CoordinatorLayout coordinatorLayout, T t4, View view, int i4, int i5, int[] iArr, int i6) {
            int i7;
            int downNestedPreScrollRange;
            if (i5 != 0) {
                if (i5 < 0) {
                    i7 = -t4.getTotalScrollRange();
                    downNestedPreScrollRange = t4.getDownNestedPreScrollRange() + i7;
                } else {
                    i7 = -t4.getUpNestedPreScrollRange();
                    downNestedPreScrollRange = 0;
                }
                int i8 = i7;
                int i9 = downNestedPreScrollRange;
                if (i8 != i9) {
                    iArr[1] = O(coordinatorLayout, t4, i5, i8, i9);
                }
            }
            if (t4.j()) {
                t4.p(t4.r(view));
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
        public void t(CoordinatorLayout coordinatorLayout, T t4, View view, int i4, int i5, int i6, int i7, int i8, int[] iArr) {
            if (i7 < 0) {
                iArr[1] = O(coordinatorLayout, t4, i7, -t4.getDownNestedScrollRange(), 0);
            }
            if (i7 == 0) {
                r0(coordinatorLayout, t4);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
        public void x(CoordinatorLayout coordinatorLayout, T t4, Parcelable parcelable) {
            if (!(parcelable instanceof d)) {
                super.x(coordinatorLayout, t4, parcelable);
                this.f2685n = -1;
                return;
            }
            d dVar = (d) parcelable;
            super.x(coordinatorLayout, t4, dVar.f());
            this.f2685n = dVar.f2700d;
            this.f2687p = dVar.f2701e;
            this.f2686o = dVar.f2702f;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
        public Parcelable y(CoordinatorLayout coordinatorLayout, T t4) {
            Parcelable parcelableY = super.y(coordinatorLayout, t4);
            int iE = E();
            int childCount = t4.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = t4.getChildAt(i4);
                int bottom = childAt.getBottom() + iE;
                if (childAt.getTop() + iE <= 0 && bottom >= 0) {
                    d dVar = new d(parcelableY);
                    dVar.f2700d = i4;
                    dVar.f2702f = bottom == p.u(childAt) + t4.getTopInset();
                    dVar.f2701e = bottom / childAt.getHeight();
                    return dVar;
                }
            }
            return parcelableY;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
        public boolean A(CoordinatorLayout coordinatorLayout, T t4, View view, View view2, int i4, int i5) {
            ValueAnimator valueAnimator;
            boolean z4 = (i4 & 2) != 0 && (t4.j() || X(coordinatorLayout, t4, view));
            if (z4 && (valueAnimator = this.f2684m) != null) {
                valueAnimator.cancel();
            }
            this.f2688q = null;
            this.f2683l = i5;
            return z4;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
        public void C(CoordinatorLayout coordinatorLayout, T t4, View view, int i4) {
            if (this.f2683l == 0 || i4 == 1) {
                q0(coordinatorLayout, t4);
                if (t4.j()) {
                    t4.p(t4.r(view));
                }
            }
            this.f2688q = new WeakReference<>(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.a
        /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
        public int Q(CoordinatorLayout coordinatorLayout, T t4, int i4, int i5, int i6) {
            int iM = M();
            int i7 = 0;
            if (i5 == 0 || iM < i5 || iM > i6) {
                this.f2682k = 0;
            } else {
                int iB = t.a.b(i4, i5, i6);
                if (iM != iB) {
                    int iE0 = t4.f() ? e0(t4, iB) : iB;
                    boolean zG = G(iE0);
                    i7 = iM - iB;
                    this.f2682k = iB - iE0;
                    if (!zG && t4.f()) {
                        coordinatorLayout.f(t4);
                    }
                    t4.k(E());
                    s0(coordinatorLayout, t4, iB, iB < iM ? -1 : 1, false);
                }
            }
            r0(coordinatorLayout, t4);
            return i7;
        }
    }

    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // com.google.android.material.appbar.c
        public /* bridge */ /* synthetic */ int E() {
            return super.E();
        }

        @Override // com.google.android.material.appbar.c
        public /* bridge */ /* synthetic */ boolean G(int i4) {
            return super.G(i4);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: g0 */
        public /* bridge */ /* synthetic */ boolean l(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i4) {
            return super.l(coordinatorLayout, appBarLayout, i4);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: h0 */
        public /* bridge */ /* synthetic */ boolean m(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i4, int i5, int i6, int i7) {
            return super.m(coordinatorLayout, appBarLayout, i4, i5, i6, i7);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: i0 */
        public /* bridge */ /* synthetic */ void q(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i4, int i5, int[] iArr, int i6) {
            super.q(coordinatorLayout, appBarLayout, view, i4, i5, iArr, i6);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: j0 */
        public /* bridge */ /* synthetic */ void t(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i4, int i5, int i6, int i7, int i8, int[] iArr) {
            super.t(coordinatorLayout, appBarLayout, view, i4, i5, i6, i7, i8, iArr);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: k0 */
        public /* bridge */ /* synthetic */ void x(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            super.x(coordinatorLayout, appBarLayout, parcelable);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: l0 */
        public /* bridge */ /* synthetic */ Parcelable y(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            return super.y(coordinatorLayout, appBarLayout);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: m0 */
        public /* bridge */ /* synthetic */ boolean A(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i4, int i5) {
            return super.A(coordinatorLayout, appBarLayout, view, view2, i4, i5);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: n0 */
        public /* bridge */ /* synthetic */ void C(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i4) {
            super.C(coordinatorLayout, appBarLayout, view, i4);
        }
    }

    public static class ScrollingViewBehavior extends com.google.android.material.appbar.b {
        public ScrollingViewBehavior() {
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.f5177y2);
            O(typedArrayObtainStyledAttributes.getDimensionPixelSize(k.f5182z2, 0));
            typedArrayObtainStyledAttributes.recycle();
        }

        private static int R(AppBarLayout appBarLayout) {
            CoordinatorLayout.c cVarF = ((CoordinatorLayout.f) appBarLayout.getLayoutParams()).f();
            if (cVarF instanceof BaseBehavior) {
                return ((BaseBehavior) cVarF).M();
            }
            return 0;
        }

        private void S(View view, View view2) {
            CoordinatorLayout.c cVarF = ((CoordinatorLayout.f) view2.getLayoutParams()).f();
            if (cVarF instanceof BaseBehavior) {
                p.N(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) cVarF).f2682k) + M()) - I(view2));
            }
        }

        private void T(View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.j()) {
                    appBarLayout.p(appBarLayout.r(view));
                }
            }
        }

        @Override // com.google.android.material.appbar.b
        float J(View view) {
            int i4;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                int iR = R(appBarLayout);
                if ((downNestedPreScrollRange == 0 || totalScrollRange + iR > downNestedPreScrollRange) && (i4 = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (iR / i4) + 1.0f;
                }
            }
            return 0.0f;
        }

        @Override // com.google.android.material.appbar.b
        int L(View view) {
            return view instanceof AppBarLayout ? ((AppBarLayout) view).getTotalScrollRange() : super.L(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.b
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public AppBarLayout H(List<View> list) {
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = list.get(i4);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean e(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            S(view, view2);
            T(view, view2);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public void i(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                p.V(coordinatorLayout, pkg_z.c.a.f6628q.b());
                p.V(coordinatorLayout, pkg_z.c.a.f6629r.b());
            }
        }

        @Override // com.google.android.material.appbar.c, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean l(CoordinatorLayout coordinatorLayout, View view, int i4) {
            return super.l(coordinatorLayout, view, i4);
        }

        @Override // com.google.android.material.appbar.b, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean m(CoordinatorLayout coordinatorLayout, View view, int i4, int i5, int i6, int i7) {
            return super.m(coordinatorLayout, view, i4, i5, i6, i7);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean w(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z4) {
            AppBarLayout appBarLayoutH = H(coordinatorLayout.s(view));
            if (appBarLayoutH != null) {
                rect.offset(view.getLeft(), view.getTop());
                Rect rect2 = this.f2717d;
                rect2.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect2.contains(rect)) {
                    appBarLayoutH.m(false, !z4);
                    return true;
                }
            }
            return false;
        }
    }

    class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f2703a;

        a(g gVar) {
            this.f2703a = gVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f2703a.U(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public interface b<T extends AppBarLayout> {
        void a(T t4, int i4);
    }

    public static class c extends LinearLayout.LayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f2705a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Interpolator f2706b;

        public c(int i4, int i5) {
            super(i4, i5);
            this.f2705a = 1;
        }

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2705a = 1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.f5114m);
            this.f2705a = typedArrayObtainStyledAttributes.getInt(k.f5119n, 0);
            int i4 = k.f5124o;
            if (typedArrayObtainStyledAttributes.hasValue(i4)) {
                this.f2706b = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(i4, 0));
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2705a = 1;
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f2705a = 1;
        }

        public c(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2705a = 1;
        }

        public int a() {
            return this.f2705a;
        }

        public Interpolator b() {
            return this.f2706b;
        }

        boolean c() {
            int i4 = this.f2705a;
            return (i4 & 1) == 1 && (i4 & 10) != 0;
        }
    }

    private void a() {
        WeakReference<View> weakReference = this.f2678o;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f2678o = null;
    }

    private View b(View view) {
        int i4;
        if (this.f2678o == null && (i4 = this.f2677n) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i4) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.f2677n);
            }
            if (viewFindViewById != null) {
                this.f2678o = new WeakReference<>(viewFindViewById);
            }
        }
        WeakReference<View> weakReference = this.f2678o;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    private boolean g() {
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            if (((c) getChildAt(i4).getLayoutParams()).c()) {
                return true;
            }
        }
        return false;
    }

    private void i() {
        this.f2666c = -1;
        this.f2667d = -1;
        this.f2668e = -1;
    }

    private void n(boolean z4, boolean z5, boolean z6) {
        this.f2670g = (z4 ? 1 : 2) | (z5 ? 4 : 0) | (z6 ? 8 : 0);
        requestLayout();
    }

    private boolean o(boolean z4) {
        if (this.f2674k == z4) {
            return false;
        }
        this.f2674k = z4;
        refreshDrawableState();
        return true;
    }

    private boolean q() {
        return this.f2681r != null && getTopInset() > 0;
    }

    private boolean s() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        return (childAt.getVisibility() == 8 || p.q(childAt)) ? false : true;
    }

    private void t(g gVar, boolean z4) {
        float dimension = getResources().getDimension(m0.d.f4964a);
        float f4 = z4 ? 0.0f : dimension;
        if (!z4) {
            dimension = 0.0f;
        }
        ValueAnimator valueAnimator = this.f2679p;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f4, dimension);
        this.f2679p = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(getResources().getInteger(m0.g.f5012a));
        this.f2679p.setInterpolator(n0.a.f5238a);
        this.f2679p.addUpdateListener(new a(gVar));
        this.f2679p.start();
    }

    private void u() {
        setWillNotDraw(!q());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public c generateDefaultLayoutParams() {
        return new c(-1, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof c;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public c generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (q()) {
            int iSave = canvas.save();
            canvas.translate(0.0f, -this.f2665b);
            this.f2681r.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f2681r;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public c generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            return new c((LinearLayout.LayoutParams) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    boolean f() {
        return this.f2669f;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public CoordinatorLayout.c<AppBarLayout> getBehavior() {
        return new Behavior();
    }

    int getDownNestedPreScrollRange() {
        int iMin;
        int iU;
        int i4 = this.f2667d;
        if (i4 != -1) {
            return i4;
        }
        int i5 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            AppBarLayout.c cVar = (AppBarLayout.c) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i6 = cVar.f2705a;
            if ((i6 & 5) != 5) {
                if (i5 > 0) {
                    break;
                }
            } else {
                int i7 = ((LinearLayout.LayoutParams) cVar).topMargin + ((LinearLayout.LayoutParams) cVar).bottomMargin;
                if ((i6 & 8) != 0) {
                    iU = p.u(childAt);
                } else {
                    if ((i6 & 2) != 0) {
                        iU = measuredHeight - p.u(childAt);
                    } else {
                        iMin = i7 + measuredHeight;
                    }
                    if (childCount == 0 && p.q(childAt)) {
                        iMin = Math.min(iMin, measuredHeight - getTopInset());
                    }
                    i5 += iMin;
                }
                iMin = i7 + iU;
                if (childCount == 0) {
                    iMin = Math.min(iMin, measuredHeight - getTopInset());
                }
                i5 += iMin;
            }
        }
        int iMax = Math.max(0, i5);
        this.f2667d = iMax;
        return iMax;
    }

    int getDownNestedScrollRange() {
        int i4 = this.f2668e;
        if (i4 != -1) {
            return i4;
        }
        int childCount = getChildCount();
        int iU = 0;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            AppBarLayout.c cVar = (AppBarLayout.c) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight() + ((LinearLayout.LayoutParams) cVar).topMargin + ((LinearLayout.LayoutParams) cVar).bottomMargin;
            int i6 = cVar.f2705a;
            if ((i6 & 1) == 0) {
                break;
            }
            iU += measuredHeight;
            if ((i6 & 2) != 0) {
                iU -= p.u(childAt);
                break;
            }
        }
        int iMax = Math.max(0, iU);
        this.f2668e = iMax;
        return iMax;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f2677n;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        int iU = p.u(this);
        if (iU == 0) {
            int childCount = getChildCount();
            iU = childCount >= 1 ? p.u(getChildAt(childCount - 1)) : 0;
            if (iU == 0) {
                return getHeight() / 3;
            }
        }
        return (iU * 2) + topInset;
    }

    int getPendingAction() {
        return this.f2670g;
    }

    public Drawable getStatusBarForeground() {
        return this.f2681r;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    final int getTopInset() {
        x xVar = this.f2671h;
        if (xVar != null) {
            return xVar.d();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i4 = this.f2666c;
        if (i4 != -1) {
            return i4;
        }
        int childCount = getChildCount();
        int iU = 0;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            AppBarLayout.c cVar = (AppBarLayout.c) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i6 = cVar.f2705a;
            if ((i6 & 1) == 0) {
                break;
            }
            iU += measuredHeight + ((LinearLayout.LayoutParams) cVar).topMargin + ((LinearLayout.LayoutParams) cVar).bottomMargin;
            if (i5 == 0 && p.q(childAt)) {
                iU -= getTopInset();
            }
            if ((i6 & 2) != 0) {
                iU -= p.u(childAt);
                break;
            }
        }
        int iMax = Math.max(0, iU);
        this.f2666c = iMax;
        return iMax;
    }

    int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    boolean h() {
        return getTotalScrollRange() != 0;
    }

    public boolean j() {
        return this.f2676m;
    }

    void k(int i4) {
        this.f2665b = i4;
        if (!willNotDraw()) {
            p.S(this);
        }
        List<b> list = this.f2672i;
        if (list != null) {
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                b bVar = this.f2672i.get(i5);
                if (bVar != null) {
                    bVar.a(this, i4);
                }
            }
        }
    }

    void l() {
        this.f2670g = 0;
    }

    public void m(boolean z4, boolean z5) {
        n(z4, z5, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        h.e(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i4) {
        if (this.f2680q == null) {
            this.f2680q = new int[4];
        }
        int[] iArr = this.f2680q;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i4 + iArr.length);
        boolean z4 = this.f2674k;
        int i5 = m0.b.f4955w;
        if (!z4) {
            i5 = -i5;
        }
        iArr[0] = i5;
        iArr[1] = (z4 && this.f2675l) ? m0.b.f4956x : -m0.b.f4956x;
        int i6 = m0.b.f4953u;
        if (!z4) {
            i6 = -i6;
        }
        iArr[2] = i6;
        iArr[3] = (z4 && this.f2675l) ? m0.b.f4952t : -m0.b.f4952t;
        return LinearLayout.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        super.onLayout(z4, i4, i5, i6, i7);
        boolean z5 = true;
        if (p.q(this) && s()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                p.N(getChildAt(childCount), topInset);
            }
        }
        i();
        this.f2669f = false;
        int childCount2 = getChildCount();
        for (int i8 = 0; i8 < childCount2; i8++) {
            if (((c) getChildAt(i8).getLayoutParams()).b() != null) {
                this.f2669f = true;
                break;
            }
        }
        Drawable drawable = this.f2681r;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.f2673j) {
            return;
        }
        if (!this.f2676m && !g()) {
            z5 = false;
        }
        o(z5);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i4, int i5) {
        super.onMeasure(i4, i5);
        int mode = View.MeasureSpec.getMode(i5);
        if (mode != 1073741824 && p.q(this) && s()) {
            int measuredHeight = getMeasuredHeight();
            if (mode == Integer.MIN_VALUE) {
                measuredHeight = t.a.b(getMeasuredHeight() + getTopInset(), 0, View.MeasureSpec.getSize(i5));
            } else if (mode == 0) {
                measuredHeight += getTopInset();
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
        i();
    }

    boolean p(boolean z4) {
        if (this.f2675l == z4) {
            return false;
        }
        this.f2675l = z4;
        refreshDrawableState();
        if (!this.f2676m || !(getBackground() instanceof g)) {
            return true;
        }
        t((g) getBackground(), z4);
        return true;
    }

    boolean r(View view) {
        View viewB = b(view);
        if (viewB != null) {
            view = viewB;
        }
        return view != null && (view.canScrollVertically(-1) || view.getScrollY() > 0);
    }

    @Override // android.view.View
    public void setElevation(float f4) {
        super.setElevation(f4);
        h.d(this, f4);
    }

    public void setExpanded(boolean z4) {
        m(z4, p.H(this));
    }

    public void setLiftOnScroll(boolean z4) {
        this.f2676m = z4;
    }

    public void setLiftOnScrollTargetViewId(int i4) {
        this.f2677n = i4;
        a();
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i4) {
        if (i4 != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i4);
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.f2681r;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f2681r = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f2681r.setState(getDrawableState());
                }
                pkg_r.a.h(this.f2681r, p.t(this));
                this.f2681r.setVisible(getVisibility() == 0, false);
                this.f2681r.setCallback(this);
            }
            u();
            p.S(this);
        }
    }

    public void setStatusBarForegroundColor(int i4) {
        setStatusBarForeground(new ColorDrawable(i4));
    }

    public void setStatusBarForegroundResource(int i4) {
        setStatusBarForeground(pkg_c.a.b(getContext(), i4));
    }

    @Deprecated
    public void setTargetElevation(float f4) {
        e.a(this, f4);
    }

    @Override // android.view.View
    public void setVisibility(int i4) {
        super.setVisibility(i4);
        boolean z4 = i4 == 0;
        Drawable drawable = this.f2681r;
        if (drawable != null) {
            drawable.setVisible(z4, false);
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f2681r;
    }
}
