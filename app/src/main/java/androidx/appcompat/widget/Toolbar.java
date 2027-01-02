package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class Toolbar extends ViewGroup {
    private ColorStateList A;
    private ColorStateList B;
    private boolean C;
    private boolean D;
    private final ArrayList<View> E;
    private final ArrayList<View> F;
    private final int[] G;
    f H;
    private final ActionMenuView.e I;
    private x0 J;
    private androidx.appcompat.widget.c K;
    private d L;
    private androidx.appcompat.view.menu.j.a M;
    private androidx.appcompat.view.menu.e.a N;
    private boolean O;
    private final Runnable P;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ActionMenuView f867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageButton f870e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f871f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f872g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private CharSequence f873h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ImageButton f874i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    View f875j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Context f876k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f877l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f878m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f879n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f880o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f881p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f882q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f883r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f884s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f885t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private o0 f886u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f887v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f888w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f889x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private CharSequence f890y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private CharSequence f891z;

    class a implements ActionMenuView.e {
        a() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.e
        public boolean onMenuItemClick(MenuItem menuItem) {
            f fVar = Toolbar.this.H;
            if (fVar != null) {
                return fVar.onMenuItemClick(menuItem);
            }
            return false;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.N();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.e();
        }
    }

    private class d implements androidx.appcompat.view.menu.j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        androidx.appcompat.view.menu.e f895b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        androidx.appcompat.view.menu.g f896c;

        d() {
        }

        @Override // androidx.appcompat.view.menu.j
        public void g(androidx.appcompat.view.menu.j.a aVar) {
        }

        @Override // androidx.appcompat.view.menu.j
        public void a(androidx.appcompat.view.menu.e eVar, boolean z4) {
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean c() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public void d(Context context, androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.g gVar;
            androidx.appcompat.view.menu.e eVar2 = this.f895b;
            if (eVar2 != null && (gVar = this.f896c) != null) {
                eVar2.f(gVar);
            }
            this.f895b = eVar;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean e(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
            KeyEvent.Callback callback = Toolbar.this.f875j;
            if (callback instanceof pkg_f.c) {
                ((pkg_f.c) callback).f();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f875j);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f874i);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f875j = null;
            toolbar3.a();
            this.f896c = null;
            Toolbar.this.requestLayout();
            gVar.r(false);
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean f(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
            Toolbar.this.g();
            ViewParent parent = Toolbar.this.f874i.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f874i);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f874i);
            }
            Toolbar.this.f875j = gVar.getActionView();
            this.f896c = gVar;
            ViewParent parent2 = Toolbar.this.f875j.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f875j);
                }
                e eVarGenerateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                eVarGenerateDefaultLayoutParams.f413a = 8388611 | (toolbar4.f880o & 112);
                eVarGenerateDefaultLayoutParams.f898b = 2;
                toolbar4.f875j.setLayoutParams(eVarGenerateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f875j);
            }
            Toolbar.this.G();
            Toolbar.this.requestLayout();
            gVar.r(true);
            KeyEvent.Callback callback = Toolbar.this.f875j;
            if (callback instanceof pkg_f.c) {
                ((pkg_f.c) callback).c();
            }
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean h(androidx.appcompat.view.menu.m mVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public void i(boolean z4) {
            if (this.f896c != null) {
                androidx.appcompat.view.menu.e eVar = this.f895b;
                boolean z5 = false;
                if (eVar != null) {
                    int size = eVar.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        if (this.f895b.getItem(i4) == this.f896c) {
                            z5 = true;
                            break;
                        }
                    }
                }
                if (z5) {
                    return;
                }
                e(this.f895b, this.f896c);
            }
        }
    }

    public static class e extends androidx.appcompat.app.a.C0004a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f898b;

        public e(int i4, int i5) {
            super(i4, i5);
            this.f898b = 0;
            this.f413a = 8388627;
        }

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f898b = 0;
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f898b = 0;
        }

        public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f898b = 0;
            a(marginLayoutParams);
        }

        public e(androidx.appcompat.app.a.C0004a c0004a) {
            super(c0004a);
            this.f898b = 0;
        }

        public e(e eVar) {
            super((androidx.appcompat.app.a.C0004a) eVar);
            this.f898b = 0;
            this.f898b = eVar.f898b;
        }

        void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }
    }

    public interface f {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public static class g extends pkg_b0.a {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f899d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f900e;

        static class a implements Parcelable.ClassLoaderCreator<g> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public g createFromParcel(Parcel parcel) {
                return new g(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new g(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public g[] newArray(int i4) {
                return new g[i4];
            }
        }

        public g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f899d = parcel.readInt();
            this.f900e = parcel.readInt() != 0;
        }

        public g(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // b0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i4) {
            super.writeToParcel(parcel, i4);
            parcel.writeInt(this.f899d);
            parcel.writeInt(this.f900e ? 1 : 0);
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, pkg_a.a.M);
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f889x = 8388627;
        this.E = new ArrayList<>();
        this.F = new ArrayList<>();
        this.G = new int[2];
        this.I = new a();
        this.P = new b();
        w0 w0VarU = w0.u(getContext(), attributeSet, pkg_a.j.T2, i4, 0);
        this.f878m = w0VarU.n(pkg_a.j.f242v3, 0);
        this.f879n = w0VarU.n(pkg_a.j.f197m3, 0);
        this.f889x = w0VarU.l(pkg_a.j.U2, this.f889x);
        this.f880o = w0VarU.l(pkg_a.j.V2, 48);
        int iE = w0VarU.e(pkg_a.j.f212p3, 0);
        int i5 = pkg_a.j.f237u3;
        iE = w0VarU.r(i5) ? w0VarU.e(i5, iE) : iE;
        this.f885t = iE;
        this.f884s = iE;
        this.f883r = iE;
        this.f882q = iE;
        int iE2 = w0VarU.e(pkg_a.j.f227s3, -1);
        if (iE2 >= 0) {
            this.f882q = iE2;
        }
        int iE3 = w0VarU.e(pkg_a.j.f222r3, -1);
        if (iE3 >= 0) {
            this.f883r = iE3;
        }
        int iE4 = w0VarU.e(pkg_a.j.f232t3, -1);
        if (iE4 >= 0) {
            this.f884s = iE4;
        }
        int iE5 = w0VarU.e(pkg_a.j.f217q3, -1);
        if (iE5 >= 0) {
            this.f885t = iE5;
        }
        this.f881p = w0VarU.f(pkg_a.j.f167g3, -1);
        int iE6 = w0VarU.e(pkg_a.j.f147c3, RecyclerView.UNDEFINED_DURATION);
        int iE7 = w0VarU.e(pkg_a.j.Y2, RecyclerView.UNDEFINED_DURATION);
        int iF = w0VarU.f(pkg_a.j.f137a3, 0);
        int iF2 = w0VarU.f(pkg_a.j.f142b3, 0);
        h();
        this.f886u.e(iF, iF2);
        if (iE6 != Integer.MIN_VALUE || iE7 != Integer.MIN_VALUE) {
            this.f886u.g(iE6, iE7);
        }
        this.f887v = w0VarU.e(pkg_a.j.f152d3, RecyclerView.UNDEFINED_DURATION);
        this.f888w = w0VarU.e(pkg_a.j.Z2, RecyclerView.UNDEFINED_DURATION);
        this.f872g = w0VarU.g(pkg_a.j.X2);
        this.f873h = w0VarU.p(pkg_a.j.W2);
        CharSequence charSequenceP = w0VarU.p(pkg_a.j.f207o3);
        if (!TextUtils.isEmpty(charSequenceP)) {
            setTitle(charSequenceP);
        }
        CharSequence charSequenceP2 = w0VarU.p(pkg_a.j.f192l3);
        if (!TextUtils.isEmpty(charSequenceP2)) {
            setSubtitle(charSequenceP2);
        }
        this.f876k = getContext();
        setPopupTheme(w0VarU.n(pkg_a.j.f187k3, 0));
        Drawable drawableG = w0VarU.g(pkg_a.j.f182j3);
        if (drawableG != null) {
            setNavigationIcon(drawableG);
        }
        CharSequence charSequenceP3 = w0VarU.p(pkg_a.j.f177i3);
        if (!TextUtils.isEmpty(charSequenceP3)) {
            setNavigationContentDescription(charSequenceP3);
        }
        Drawable drawableG2 = w0VarU.g(pkg_a.j.f157e3);
        if (drawableG2 != null) {
            setLogo(drawableG2);
        }
        CharSequence charSequenceP4 = w0VarU.p(pkg_a.j.f162f3);
        if (!TextUtils.isEmpty(charSequenceP4)) {
            setLogoDescription(charSequenceP4);
        }
        int i6 = pkg_a.j.f247w3;
        if (w0VarU.r(i6)) {
            setTitleTextColor(w0VarU.c(i6));
        }
        int i7 = pkg_a.j.f202n3;
        if (w0VarU.r(i7)) {
            setSubtitleTextColor(w0VarU.c(i7));
        }
        int i8 = pkg_a.j.f172h3;
        if (w0VarU.r(i8)) {
            x(w0VarU.n(i8, 0));
        }
        w0VarU.v();
    }

    private int B(View view, int i4, int[] iArr, int i5) {
        e eVar = (e) view.getLayoutParams();
        int i6 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin - iArr[0];
        int iMax = i4 + Math.max(0, i6);
        iArr[0] = Math.max(0, -i6);
        int iQ = q(view, i5);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iQ, iMax + measuredWidth, view.getMeasuredHeight() + iQ);
        return iMax + measuredWidth + ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
    }

    private int C(View view, int i4, int[] iArr, int i5) {
        e eVar = (e) view.getLayoutParams();
        int i6 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin - iArr[1];
        int iMax = i4 - Math.max(0, i6);
        iArr[1] = Math.max(0, -i6);
        int iQ = q(view, i5);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iQ, iMax, view.getMeasuredHeight() + iQ);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) eVar).leftMargin);
    }

    private int D(View view, int i4, int i5, int i6, int i7, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i8 = marginLayoutParams.leftMargin - iArr[0];
        int i9 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i8) + Math.max(0, i9);
        iArr[0] = Math.max(0, -i8);
        iArr[1] = Math.max(0, -i9);
        view.measure(ViewGroup.getChildMeasureSpec(i4, getPaddingLeft() + getPaddingRight() + iMax + i5, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i6, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i7, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    private void E(View view, int i4, int i5, int i6, int i7, int i8) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i4, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i5, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i6, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i7, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i8 >= 0) {
            if (mode != 0) {
                i8 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i8);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    private void F() {
        removeCallbacks(this.P);
        post(this.P);
    }

    private boolean L() {
        if (!this.O) {
            return false;
        }
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (M(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean M(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    private void b(List<View> list, int i4) {
        boolean z4 = pkg_y.p.t(this) == 1;
        int childCount = getChildCount();
        int iB = pkg_y.c.b(i4, pkg_y.p.t(this));
        list.clear();
        if (!z4) {
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.f898b == 0 && M(childAt) && p(eVar.f413a) == iB) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i6 = childCount - 1; i6 >= 0; i6--) {
            View childAt2 = getChildAt(i6);
            e eVar2 = (e) childAt2.getLayoutParams();
            if (eVar2.f898b == 0 && M(childAt2) && p(eVar2.f413a) == iB) {
                list.add(childAt2);
            }
        }
    }

    private void c(View view, boolean z4) {
        e eVarGenerateLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            eVarGenerateLayoutParams = generateDefaultLayoutParams();
        } else {
            eVarGenerateLayoutParams = !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (e) layoutParams;
        }
        eVarGenerateLayoutParams.f898b = 1;
        if (!z4 || this.f875j == null) {
            addView(view, eVarGenerateLayoutParams);
        } else {
            view.setLayoutParams(eVarGenerateLayoutParams);
            this.F.add(view);
        }
    }

    private MenuInflater getMenuInflater() {
        return new pkg_f.g(getContext());
    }

    private void h() {
        if (this.f886u == null) {
            this.f886u = new o0();
        }
    }

    private void i() {
        if (this.f871f == null) {
            this.f871f = new o(getContext());
        }
    }

    private void j() {
        k();
        if (this.f867b.N() == null) {
            androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) this.f867b.getMenu();
            if (this.L == null) {
                this.L = new d();
            }
            this.f867b.setExpandedActionViewsExclusive(true);
            eVar.c(this.L, this.f876k);
        }
    }

    private void k() {
        if (this.f867b == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f867b = actionMenuView;
            actionMenuView.setPopupTheme(this.f877l);
            this.f867b.setOnMenuItemClickListener(this.I);
            this.f867b.O(this.M, this.N);
            e eVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            eVarGenerateDefaultLayoutParams.f413a = 8388613 | (this.f880o & 112);
            this.f867b.setLayoutParams(eVarGenerateDefaultLayoutParams);
            c(this.f867b, false);
        }
    }

    private void l() {
        if (this.f870e == null) {
            this.f870e = new m(getContext(), null, pkg_a.a.L);
            e eVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            eVarGenerateDefaultLayoutParams.f413a = 8388611 | (this.f880o & 112);
            this.f870e.setLayoutParams(eVarGenerateDefaultLayoutParams);
        }
    }

    private int p(int i4) {
        int iT = pkg_y.p.t(this);
        int iB = pkg_y.c.b(i4, iT) & 7;
        if (iB == 1 || iB == 3 || iB == 5) {
            return iB;
        }
        return iT == 1 ? 5 : 3;
    }

    private int q(View view, int i4) {
        e eVar = (e) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i5 = i4 > 0 ? (measuredHeight - i4) / 2 : 0;
        int iR = r(eVar.f413a);
        if (iR == 48) {
            return getPaddingTop() - i5;
        }
        if (iR == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin) - i5;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i6 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
        if (iMax < i6) {
            iMax = i6;
        } else {
            int i7 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i8 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            if (i7 < i8) {
                iMax = Math.max(0, iMax - (i8 - i7));
            }
        }
        return paddingTop + iMax;
    }

    private int r(int i4) {
        int i5 = i4 & 112;
        return (i5 == 16 || i5 == 48 || i5 == 80) ? i5 : this.f889x & 112;
    }

    private int s(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return pkg_y.f.b(marginLayoutParams) + pkg_y.f.a(marginLayoutParams);
    }

    private int t(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private int u(List<View> list, int[] iArr) {
        int i4 = iArr[0];
        int i5 = iArr[1];
        int size = list.size();
        int i6 = 0;
        int measuredWidth = 0;
        while (i6 < size) {
            View view = list.get(i6);
            e eVar = (e) view.getLayoutParams();
            int i7 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin - i4;
            int i8 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin - i5;
            int iMax = Math.max(0, i7);
            int iMax2 = Math.max(0, i8);
            int iMax3 = Math.max(0, -i7);
            int iMax4 = Math.max(0, -i8);
            measuredWidth += iMax + view.getMeasuredWidth() + iMax2;
            i6++;
            i5 = iMax4;
            i4 = iMax3;
        }
        return measuredWidth;
    }

    private boolean y(View view) {
        return view.getParent() == this || this.F.contains(view);
    }

    public boolean A() {
        ActionMenuView actionMenuView = this.f867b;
        return actionMenuView != null && actionMenuView.J();
    }

    void G() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((e) childAt.getLayoutParams()).f898b != 2 && childAt != this.f867b) {
                removeViewAt(childCount);
                this.F.add(childAt);
            }
        }
    }

    public void H(int i4, int i5) {
        h();
        this.f886u.g(i4, i5);
    }

    public void I(androidx.appcompat.view.menu.e eVar, androidx.appcompat.widget.c cVar) {
        if (eVar == null && this.f867b == null) {
            return;
        }
        k();
        androidx.appcompat.view.menu.e eVarN = this.f867b.N();
        if (eVarN == eVar) {
            return;
        }
        if (eVarN != null) {
            eVarN.O(this.K);
            eVarN.O(this.L);
        }
        if (this.L == null) {
            this.L = new d();
        }
        cVar.F(true);
        if (eVar != null) {
            eVar.c(cVar, this.f876k);
            eVar.c(this.L, this.f876k);
        } else {
            cVar.d(this.f876k, null);
            this.L.d(this.f876k, null);
            cVar.i(true);
            this.L.i(true);
        }
        this.f867b.setPopupTheme(this.f877l);
        this.f867b.setPresenter(cVar);
        this.K = cVar;
    }

    public void J(Context context, int i4) {
        this.f879n = i4;
        TextView textView = this.f869d;
        if (textView != null) {
            textView.setTextAppearance(context, i4);
        }
    }

    public void K(Context context, int i4) {
        this.f878m = i4;
        TextView textView = this.f868c;
        if (textView != null) {
            textView.setTextAppearance(context, i4);
        }
    }

    public boolean N() {
        ActionMenuView actionMenuView = this.f867b;
        return actionMenuView != null && actionMenuView.P();
    }

    void a() {
        for (int size = this.F.size() - 1; size >= 0; size--) {
            addView(this.F.get(size));
        }
        this.F.clear();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof e);
    }

    public boolean d() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f867b) != null && actionMenuView.K();
    }

    public void e() {
        d dVar = this.L;
        androidx.appcompat.view.menu.g gVar = dVar == null ? null : dVar.f896c;
        if (gVar != null) {
            gVar.collapseActionView();
        }
    }

    public void f() {
        ActionMenuView actionMenuView = this.f867b;
        if (actionMenuView != null) {
            actionMenuView.B();
        }
    }

    void g() {
        if (this.f874i == null) {
            m mVar = new m(getContext(), null, pkg_a.a.L);
            this.f874i = mVar;
            mVar.setImageDrawable(this.f872g);
            this.f874i.setContentDescription(this.f873h);
            e eVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            eVarGenerateDefaultLayoutParams.f413a = 8388611 | (this.f880o & 112);
            eVarGenerateDefaultLayoutParams.f898b = 2;
            this.f874i.setLayoutParams(eVarGenerateDefaultLayoutParams);
            this.f874i.setOnClickListener(new c());
        }
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f874i;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f874i;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        o0 o0Var = this.f886u;
        if (o0Var != null) {
            return o0Var.a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i4 = this.f888w;
        return i4 != Integer.MIN_VALUE ? i4 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        o0 o0Var = this.f886u;
        if (o0Var != null) {
            return o0Var.b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        o0 o0Var = this.f886u;
        if (o0Var != null) {
            return o0Var.c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        o0 o0Var = this.f886u;
        if (o0Var != null) {
            return o0Var.d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i4 = this.f887v;
        return i4 != Integer.MIN_VALUE ? i4 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        androidx.appcompat.view.menu.e eVarN;
        ActionMenuView actionMenuView = this.f867b;
        return actionMenuView != null && (eVarN = actionMenuView.N()) != null && eVarN.hasVisibleItems() ? Math.max(getContentInsetEnd(), Math.max(this.f888w, 0)) : getContentInsetEnd();
    }

    public int getCurrentContentInsetLeft() {
        return pkg_y.p.t(this) == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return pkg_y.p.t(this) == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f887v, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f871f;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f871f;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        j();
        return this.f867b.getMenu();
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f870e;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f870e;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    androidx.appcompat.widget.c getOuterActionMenuPresenter() {
        return this.K;
    }

    public Drawable getOverflowIcon() {
        j();
        return this.f867b.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.f876k;
    }

    public int getPopupTheme() {
        return this.f877l;
    }

    public CharSequence getSubtitle() {
        return this.f891z;
    }

    final TextView getSubtitleTextView() {
        return this.f869d;
    }

    public CharSequence getTitle() {
        return this.f890y;
    }

    public int getTitleMarginBottom() {
        return this.f885t;
    }

    public int getTitleMarginEnd() {
        return this.f883r;
    }

    public int getTitleMarginStart() {
        return this.f882q;
    }

    public int getTitleMarginTop() {
        return this.f884s;
    }

    final TextView getTitleTextView() {
        return this.f868c;
    }

    public d0 getWrapper() {
        if (this.J == null) {
            this.J = new x0(this, true);
        }
        return this.J;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public e generateDefaultLayoutParams() {
        return new e(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public e generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof e) {
            return new e((e) layoutParams);
        }
        if (layoutParams instanceof androidx.appcompat.app.a.C0004a) {
            return new e((androidx.appcompat.app.a.C0004a) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new e((ViewGroup.MarginLayoutParams) layoutParams) : new e(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.P);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.D = false;
        }
        if (!this.D) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.D = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.D = false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0263  */
    /* JADX WARN: Code duplicated, block: B:102:0x0288  */
    /* JADX WARN: Code duplicated, block: B:104:0x028b  */
    /* JADX WARN: Code duplicated, block: B:105:0x02af  */
    /* JADX WARN: Code duplicated, block: B:107:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:110:0x02c5 A[LOOP:0: B:109:0x02c3->B:110:0x02c5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x02e9 A[LOOP:1: B:112:0x02e7->B:113:0x02e9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:117:0x0317 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x0319  */
    /* JADX WARN: Code duplicated, block: B:119:0x031f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0328 A[LOOP:2: B:121:0x0326->B:122:0x0328, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:20:0x0065  */
    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    /* JADX WARN: Code duplicated, block: B:23:0x0070  */
    /* JADX WARN: Code duplicated, block: B:26:0x007c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x0087  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00db  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:45:0x0108  */
    /* JADX WARN: Code duplicated, block: B:47:0x010d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0127  */
    /* JADX WARN: Code duplicated, block: B:54:0x0138 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x013a  */
    /* JADX WARN: Code duplicated, block: B:56:0x013f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0143  */
    /* JADX WARN: Code duplicated, block: B:59:0x0148  */
    /* JADX WARN: Code duplicated, block: B:62:0x0158  */
    /* JADX WARN: Code duplicated, block: B:64:0x0160 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:71:0x017b  */
    /* JADX WARN: Code duplicated, block: B:73:0x017f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0191  */
    /* JADX WARN: Code duplicated, block: B:76:0x0196  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:80:0x01af  */
    /* JADX WARN: Code duplicated, block: B:81:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:88:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:89:0x0211  */
    /* JADX WARN: Code duplicated, block: B:91:0x0214  */
    /* JADX WARN: Code duplicated, block: B:92:0x023a  */
    /* JADX WARN: Code duplicated, block: B:94:0x023d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0247 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0249  */
    /* JADX WARN: Code duplicated, block: B:98:0x024f  */
    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        int iB;
        int iC = 0;
        int iMax;
        int iMin;
        boolean zM;
        boolean zM2;
        int measuredHeight;
        TextView textView;
        TextView textView2;
        e eVar;
        e eVar2;
        boolean z5 = false;
        int i8;
        int i9;
        int paddingTop;
        int i10 = 0;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int iMax2;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int size;
        int i22 = 0;
        int i23;
        int size2;
        int i24 = 0;
        int i25;
        int i26;
        int size3;
        ImageView imageView;
        View view;
        ActionMenuView actionMenuView;
        ImageButton imageButton;
        boolean z6 = pkg_y.p.t(this) == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i27 = width - paddingRight;
        int[] iArr = this.G;
        iArr[1] = 0;
        iArr[0] = 0;
        int iU = pkg_y.p.u(this);
        int iMin2 = iU >= 0 ? Math.min(iU, i7 - i5) : 0;
        if (M(this.f870e)) {
            ImageButton imageButton2 = this.f870e;
            if (z6) {
                iC = C(imageButton2, i27, iArr, iMin2);
                iB = paddingLeft;
            } else {
                iB = B(imageButton2, paddingLeft, iArr, iMin2);
            }
            if (M(this.f874i)) {
                imageButton = this.f874i;
                if (z6) {
                    iC = C(imageButton, iC, iArr, iMin2);
                } else {
                    iB = B(imageButton, iB, iArr, iMin2);
                }
            }
            if (M(this.f867b)) {
                actionMenuView = this.f867b;
                if (z6) {
                    iB = B(actionMenuView, iB, iArr, iMin2);
                } else {
                    iC = C(actionMenuView, iC, iArr, iMin2);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iB);
            iArr[1] = Math.max(0, currentContentInsetRight - (i27 - iC));
            iMax = Math.max(iB, currentContentInsetLeft);
            iMin = Math.min(iC, i27 - currentContentInsetRight);
            if (M(this.f875j)) {
                view = this.f875j;
                if (z6) {
                    iMin = C(view, iMin, iArr, iMin2);
                } else {
                    iMax = B(view, iMax, iArr, iMin2);
                }
            }
            if (M(this.f871f)) {
                imageView = this.f871f;
                if (z6) {
                    iMin = C(imageView, iMin, iArr, iMin2);
                } else {
                    iMax = B(imageView, iMax, iArr, iMin2);
                }
            }
            zM = M(this.f868c);
            zM2 = M(this.f869d);
            if (zM) {
                e eVar3 = (e) this.f868c.getLayoutParams();
                measuredHeight = ((ViewGroup.MarginLayoutParams) eVar3).topMargin + this.f868c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar3).bottomMargin + 0;
            } else {
                measuredHeight = 0;
            }
            if (zM2) {
                e eVar4 = (e) this.f869d.getLayoutParams();
                measuredHeight += ((ViewGroup.MarginLayoutParams) eVar4).topMargin + this.f869d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar4).bottomMargin;
            }
            if (!zM || zM2) {
                if (zM) {
                    textView = this.f868c;
                } else {
                    textView = this.f869d;
                }
                if (zM2) {
                    textView2 = this.f869d;
                } else {
                    textView2 = this.f868c;
                }
                eVar = (e) textView.getLayoutParams();
                eVar2 = (e) textView2.getLayoutParams();
                z5 = (!zM && this.f868c.getMeasuredWidth() > 0) || (zM2 && this.f869d.getMeasuredWidth() > 0);
                i8 = this.f889x & 112;
                i9 = paddingLeft;
                if (i8 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + this.f884s;
                } else if (i8 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                    i17 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                    i18 = this.f884s;
                    if (iMax2 < i17 + i18) {
                        iMax2 = i17 + i18;
                    } else {
                        i19 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                        i20 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                        i21 = this.f885t;
                        if (i19 < i20 + i21) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) eVar2).bottomMargin + i21) - i19));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin) - this.f885t) - measuredHeight;
                }
                if (z6) {
                    if (z5) {
                        i14 = this.f882q;
                    } else {
                        i14 = 0;
                    }
                    int i28 = i14 - iArr[1];
                    iMin -= Math.max(0, i28);
                    iArr[1] = Math.max(0, -i28);
                    if (zM) {
                        e eVar5 = (e) this.f868c.getLayoutParams();
                        int measuredWidth = iMin - this.f868c.getMeasuredWidth();
                        int measuredHeight2 = this.f868c.getMeasuredHeight() + paddingTop;
                        this.f868c.layout(measuredWidth, paddingTop, iMin, measuredHeight2);
                        i15 = measuredWidth - this.f883r;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) eVar5).bottomMargin;
                    } else {
                        i15 = iMin;
                    }
                    if (zM2) {
                        int i29 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f869d.getLayoutParams())).topMargin;
                        this.f869d.layout(iMin - this.f869d.getMeasuredWidth(), i29, iMin, this.f869d.getMeasuredHeight() + i29);
                        i16 = iMin - this.f883r;
                    } else {
                        i16 = iMin;
                    }
                    if (z5) {
                        iMin = Math.min(i15, i16);
                    }
                    iMax = iMax;
                } else {
                    if (z5) {
                        i11 = this.f882q;
                        i10 = 0;
                    } else {
                        i10 = 0;
                        i11 = 0;
                    }
                    int i30 = i11 - iArr[i10];
                    iMax += Math.max(i10, i30);
                    iArr[i10] = Math.max(i10, -i30);
                    if (zM) {
                        e eVar6 = (e) this.f868c.getLayoutParams();
                        int measuredWidth2 = this.f868c.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.f868c.getMeasuredHeight() + paddingTop;
                        this.f868c.layout(iMax, paddingTop, measuredWidth2, measuredHeight3);
                        i12 = measuredWidth2 + this.f883r;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) eVar6).bottomMargin;
                    } else {
                        i12 = iMax;
                    }
                    if (zM2) {
                        int i31 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f869d.getLayoutParams())).topMargin;
                        int measuredWidth3 = this.f869d.getMeasuredWidth() + iMax;
                        this.f869d.layout(iMax, i31, measuredWidth3, this.f869d.getMeasuredHeight() + i31);
                        i13 = measuredWidth3 + this.f883r;
                    } else {
                        i13 = iMax;
                    }
                    if (z5) {
                        iMax = Math.max(i12, i13);
                    }
                }
                b(this.E, 3);
                size = this.E.size();
                for (i22 = i10; i22 < size; i22++) {
                    iMax = B(this.E.get(i22), iMax, iArr, iMin2);
                }
                i23 = iMin2;
                b(this.E, 5);
                size2 = this.E.size();
                for (i24 = i10; i24 < size2; i24++) {
                    iMin = C(this.E.get(i24), iMin, iArr, i23);
                }
                b(this.E, 1);
                int iU2 = u(this.E, iArr);
                i25 = (i9 + (((width - i9) - paddingRight) / 2)) - (iU2 / 2);
                i26 = iU2 + i25;
                if (i25 >= iMax) {
                    if (i26 > iMin) {
                        iMax = i25 - (i26 - iMin);
                    } else {
                        iMax = i25;
                    }
                }
                size3 = this.E.size();
                while (i10 < size3) {
                    iMax = B(this.E.get(i10), iMax, iArr, i23);
                    i10++;
                }
                this.E.clear();
            }
            i9 = paddingLeft;
            iMin2 = iMin2;
            i10 = 0;
            b(this.E, 3);
            size = this.E.size();
            while (i22 < size) {
                iMax = B(this.E.get(i22), iMax, iArr, iMin2);
            }
            i23 = iMin2;
            b(this.E, 5);
            size2 = this.E.size();
            while (i24 < size2) {
                iMin = C(this.E.get(i24), iMin, iArr, i23);
            }
            b(this.E, 1);
            int iU3 = u(this.E, iArr);
            i25 = (i9 + (((width - i9) - paddingRight) / 2)) - (iU3 / 2);
            i26 = iU3 + i25;
            if (i25 >= iMax) {
                if (i26 > iMin) {
                    iMax = i25 - (i26 - iMin);
                } else {
                    iMax = i25;
                }
            }
            size3 = this.E.size();
            while (i10 < size3) {
                iMax = B(this.E.get(i10), iMax, iArr, i23);
                i10++;
            }
            this.E.clear();
        }
        iB = paddingLeft;
        iC = i27;
        if (M(this.f874i)) {
            imageButton = this.f874i;
            if (z6) {
                iC = C(imageButton, iC, iArr, iMin2);
            } else {
                iB = B(imageButton, iB, iArr, iMin2);
            }
        }
        if (M(this.f867b)) {
            actionMenuView = this.f867b;
            if (z6) {
                iB = B(actionMenuView, iB, iArr, iMin2);
            } else {
                iC = C(actionMenuView, iC, iArr, iMin2);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iB);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i27 - iC));
        iMax = Math.max(iB, currentContentInsetLeft2);
        iMin = Math.min(iC, i27 - currentContentInsetRight2);
        if (M(this.f875j)) {
            view = this.f875j;
            if (z6) {
                iMin = C(view, iMin, iArr, iMin2);
            } else {
                iMax = B(view, iMax, iArr, iMin2);
            }
        }
        if (M(this.f871f)) {
            imageView = this.f871f;
            if (z6) {
                iMin = C(imageView, iMin, iArr, iMin2);
            } else {
                iMax = B(imageView, iMax, iArr, iMin2);
            }
        }
        zM = M(this.f868c);
        zM2 = M(this.f869d);
        if (zM) {
            e eVar7 = (e) this.f868c.getLayoutParams();
            measuredHeight = ((ViewGroup.MarginLayoutParams) eVar7).topMargin + this.f868c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar7).bottomMargin + 0;
        } else {
            measuredHeight = 0;
        }
        if (zM2) {
            e eVar8 = (e) this.f869d.getLayoutParams();
            measuredHeight += ((ViewGroup.MarginLayoutParams) eVar8).topMargin + this.f869d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar8).bottomMargin;
        }
        if (zM) {
            if (zM) {
                textView = this.f868c;
            } else {
                textView = this.f869d;
            }
            if (zM2) {
                textView2 = this.f869d;
            } else {
                textView2 = this.f868c;
            }
            eVar = (e) textView.getLayoutParams();
            eVar2 = (e) textView2.getLayoutParams();
            if (zM) {
            }
            i8 = this.f889x & 112;
            i9 = paddingLeft;
            if (i8 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + this.f884s;
            } else if (i8 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i17 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                i18 = this.f884s;
                if (iMax2 < i17 + i18) {
                    iMax2 = i17 + i18;
                } else {
                    i19 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                    i20 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                    i21 = this.f885t;
                    if (i19 < i20 + i21) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) eVar2).bottomMargin + i21) - i19));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin) - this.f885t) - measuredHeight;
            }
            if (z6) {
                if (z5) {
                    i14 = this.f882q;
                } else {
                    i14 = 0;
                }
                int i210 = i14 - iArr[1];
                iMin -= Math.max(0, i210);
                iArr[1] = Math.max(0, -i210);
                if (zM) {
                    e eVar9 = (e) this.f868c.getLayoutParams();
                    int measuredWidth4 = iMin - this.f868c.getMeasuredWidth();
                    int measuredHeight4 = this.f868c.getMeasuredHeight() + paddingTop;
                    this.f868c.layout(measuredWidth4, paddingTop, iMin, measuredHeight4);
                    i15 = measuredWidth4 - this.f883r;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) eVar9).bottomMargin;
                } else {
                    i15 = iMin;
                }
                if (zM2) {
                    int i211 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f869d.getLayoutParams())).topMargin;
                    this.f869d.layout(iMin - this.f869d.getMeasuredWidth(), i211, iMin, this.f869d.getMeasuredHeight() + i211);
                    i16 = iMin - this.f883r;
                } else {
                    i16 = iMin;
                }
                if (z5) {
                    iMin = Math.min(i15, i16);
                }
                iMax = iMax;
                i10 = 0;
            } else {
                if (z5) {
                    i11 = this.f882q;
                    i10 = 0;
                } else {
                    i10 = 0;
                    i11 = 0;
                }
                int i32 = i11 - iArr[i10];
                iMax += Math.max(i10, i32);
                iArr[i10] = Math.max(i10, -i32);
                if (zM) {
                    e eVar10 = (e) this.f868c.getLayoutParams();
                    int measuredWidth5 = this.f868c.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.f868c.getMeasuredHeight() + paddingTop;
                    this.f868c.layout(iMax, paddingTop, measuredWidth5, measuredHeight5);
                    i12 = measuredWidth5 + this.f883r;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) eVar10).bottomMargin;
                } else {
                    i12 = iMax;
                }
                if (zM2) {
                    int i33 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f869d.getLayoutParams())).topMargin;
                    int measuredWidth6 = this.f869d.getMeasuredWidth() + iMax;
                    this.f869d.layout(iMax, i33, measuredWidth6, this.f869d.getMeasuredHeight() + i33);
                    i13 = measuredWidth6 + this.f883r;
                } else {
                    i13 = iMax;
                }
                if (z5) {
                    iMax = Math.max(i12, i13);
                }
            }
        } else {
            if (zM) {
                textView = this.f868c;
            } else {
                textView = this.f869d;
            }
            if (zM2) {
                textView2 = this.f869d;
            } else {
                textView2 = this.f868c;
            }
            eVar = (e) textView.getLayoutParams();
            eVar2 = (e) textView2.getLayoutParams();
            if (zM) {
            }
            i8 = this.f889x & 112;
            i9 = paddingLeft;
            if (i8 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + this.f884s;
            } else if (i8 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i17 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                i18 = this.f884s;
                if (iMax2 < i17 + i18) {
                    iMax2 = i17 + i18;
                } else {
                    i19 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                    i20 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                    i21 = this.f885t;
                    if (i19 < i20 + i21) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) eVar2).bottomMargin + i21) - i19));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin) - this.f885t) - measuredHeight;
            }
            if (z6) {
                if (z5) {
                    i14 = this.f882q;
                } else {
                    i14 = 0;
                }
                int i212 = i14 - iArr[1];
                iMin -= Math.max(0, i212);
                iArr[1] = Math.max(0, -i212);
                if (zM) {
                    e eVar11 = (e) this.f868c.getLayoutParams();
                    int measuredWidth7 = iMin - this.f868c.getMeasuredWidth();
                    int measuredHeight6 = this.f868c.getMeasuredHeight() + paddingTop;
                    this.f868c.layout(measuredWidth7, paddingTop, iMin, measuredHeight6);
                    i15 = measuredWidth7 - this.f883r;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) eVar11).bottomMargin;
                } else {
                    i15 = iMin;
                }
                if (zM2) {
                    int i213 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f869d.getLayoutParams())).topMargin;
                    this.f869d.layout(iMin - this.f869d.getMeasuredWidth(), i213, iMin, this.f869d.getMeasuredHeight() + i213);
                    i16 = iMin - this.f883r;
                } else {
                    i16 = iMin;
                }
                if (z5) {
                    iMin = Math.min(i15, i16);
                }
                iMax = iMax;
                i10 = 0;
            } else {
                if (z5) {
                    i11 = this.f882q;
                    i10 = 0;
                } else {
                    i10 = 0;
                    i11 = 0;
                }
                int i34 = i11 - iArr[i10];
                iMax += Math.max(i10, i34);
                iArr[i10] = Math.max(i10, -i34);
                if (zM) {
                    e eVar12 = (e) this.f868c.getLayoutParams();
                    int measuredWidth8 = this.f868c.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.f868c.getMeasuredHeight() + paddingTop;
                    this.f868c.layout(iMax, paddingTop, measuredWidth8, measuredHeight7);
                    i12 = measuredWidth8 + this.f883r;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) eVar12).bottomMargin;
                } else {
                    i12 = iMax;
                }
                if (zM2) {
                    int i35 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f869d.getLayoutParams())).topMargin;
                    int measuredWidth9 = this.f869d.getMeasuredWidth() + iMax;
                    this.f869d.layout(iMax, i35, measuredWidth9, this.f869d.getMeasuredHeight() + i35);
                    i13 = measuredWidth9 + this.f883r;
                } else {
                    i13 = iMax;
                }
                if (z5) {
                    iMax = Math.max(i12, i13);
                }
            }
        }
        b(this.E, 3);
        size = this.E.size();
        while (i22 < size) {
            iMax = B(this.E.get(i22), iMax, iArr, iMin2);
        }
        i23 = iMin2;
        b(this.E, 5);
        size2 = this.E.size();
        while (i24 < size2) {
            iMin = C(this.E.get(i24), iMin, iArr, i23);
        }
        b(this.E, 1);
        int iU4 = u(this.E, iArr);
        i25 = (i9 + (((width - i9) - paddingRight) / 2)) - (iU4 / 2);
        i26 = iU4 + i25;
        if (i25 >= iMax) {
            if (i26 > iMin) {
                iMax = i25 - (i26 - iMin);
            } else {
                iMax = i25;
            }
        }
        size3 = this.E.size();
        while (i10 < size3) {
            iMax = B(this.E.get(i10), iMax, iArr, i23);
            i10++;
        }
        this.E.clear();
    }

    @Override // android.view.View
    protected void onMeasure(int i4, int i5) {
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int measuredWidth2;
        int measuredHeight;
        int iCombineMeasuredStates2;
        int iMax2;
        int[] iArr = this.G;
        boolean zB = c1.b(this);
        int i6 = !zB ? 1 : 0;
        if (M(this.f870e)) {
            E(this.f870e, i4, 0, i5, 0, this.f881p);
            measuredWidth = this.f870e.getMeasuredWidth() + s(this.f870e);
            iMax = Math.max(0, this.f870e.getMeasuredHeight() + t(this.f870e));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f870e.getMeasuredState());
        } else {
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (M(this.f874i)) {
            E(this.f874i, i4, 0, i5, 0, this.f881p);
            measuredWidth = this.f874i.getMeasuredWidth() + s(this.f874i);
            iMax = Math.max(iMax, this.f874i.getMeasuredHeight() + t(this.f874i));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f874i.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = 0 + Math.max(currentContentInsetStart, measuredWidth);
        iArr[zB ? 1 : 0] = Math.max(0, currentContentInsetStart - measuredWidth);
        if (M(this.f867b)) {
            E(this.f867b, i4, iMax3, i5, 0, this.f881p);
            measuredWidth2 = this.f867b.getMeasuredWidth() + s(this.f867b);
            iMax = Math.max(iMax, this.f867b.getMeasuredHeight() + t(this.f867b));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f867b.getMeasuredState());
        } else {
            measuredWidth2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = iMax3 + Math.max(currentContentInsetEnd, measuredWidth2);
        iArr[i6] = Math.max(0, currentContentInsetEnd - measuredWidth2);
        if (M(this.f875j)) {
            iMax4 += D(this.f875j, i4, iMax4, i5, 0, iArr);
            iMax = Math.max(iMax, this.f875j.getMeasuredHeight() + t(this.f875j));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f875j.getMeasuredState());
        }
        if (M(this.f871f)) {
            iMax4 += D(this.f871f, i4, iMax4, i5, 0, iArr);
            iMax = Math.max(iMax, this.f871f.getMeasuredHeight() + t(this.f871f));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f871f.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (((e) childAt.getLayoutParams()).f898b == 0 && M(childAt)) {
                iMax4 += D(childAt, i4, iMax4, i5, 0, iArr);
                iMax = Math.max(iMax, childAt.getMeasuredHeight() + t(childAt));
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i8 = this.f884s + this.f885t;
        int i9 = this.f882q + this.f883r;
        if (M(this.f868c)) {
            D(this.f868c, i4, iMax4 + i9, i5, i8, iArr);
            int measuredWidth3 = this.f868c.getMeasuredWidth() + s(this.f868c);
            measuredHeight = this.f868c.getMeasuredHeight() + t(this.f868c);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f868c.getMeasuredState());
            iMax2 = measuredWidth3;
        } else {
            measuredHeight = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (M(this.f869d)) {
            iMax2 = Math.max(iMax2, D(this.f869d, i4, iMax4 + i9, i5, measuredHeight + i8, iArr));
            measuredHeight += this.f869d.getMeasuredHeight() + t(this.f869d);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f869d.getMeasuredState());
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax4 + iMax2 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i4, (-16777216) & iCombineMeasuredStates2), L() ? 0 : View.resolveSizeAndState(Math.max(Math.max(iMax, measuredHeight) + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i5, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.f());
        ActionMenuView actionMenuView = this.f867b;
        androidx.appcompat.view.menu.e eVarN = actionMenuView != null ? actionMenuView.N() : null;
        int i4 = gVar.f899d;
        if (i4 != 0 && this.L != null && eVarN != null && (menuItemFindItem = eVarN.findItem(i4)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (gVar.f900e) {
            F();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i4) {
        super.onRtlPropertiesChanged(i4);
        h();
        this.f886u.f(i4 == 1);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        androidx.appcompat.view.menu.g gVar;
        g gVar2 = new g(super.onSaveInstanceState());
        d dVar = this.L;
        if (dVar != null && (gVar = dVar.f896c) != null) {
            gVar2.f899d = gVar.getItemId();
        }
        gVar2.f900e = A();
        return gVar2;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.C = false;
        }
        if (!this.C) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.C = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.C = false;
        }
        return true;
    }

    public void setCollapseContentDescription(int i4) {
        setCollapseContentDescription(i4 != 0 ? getContext().getText(i4) : null);
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        ImageButton imageButton = this.f874i;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(int i4) {
        setCollapseIcon(pkg_c.a.b(getContext(), i4));
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            this.f874i.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.f874i;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f872g);
            }
        }
    }

    public void setCollapsible(boolean z4) {
        this.O = z4;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i4) {
        if (i4 < 0) {
            i4 = RecyclerView.UNDEFINED_DURATION;
        }
        if (i4 != this.f888w) {
            this.f888w = i4;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i4) {
        if (i4 < 0) {
            i4 = RecyclerView.UNDEFINED_DURATION;
        }
        if (i4 != this.f887v) {
            this.f887v = i4;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i4) {
        setLogo(pkg_c.a.b(getContext(), i4));
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            i();
            if (!y(this.f871f)) {
                c(this.f871f, true);
            }
        } else {
            ImageView imageView = this.f871f;
            if (imageView != null && y(imageView)) {
                removeView(this.f871f);
                this.F.remove(this.f871f);
            }
        }
        ImageView imageView2 = this.f871f;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(int i4) {
        setLogoDescription(getContext().getText(i4));
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            i();
        }
        ImageView imageView = this.f871f;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(int i4) {
        setNavigationContentDescription(i4 != 0 ? getContext().getText(i4) : null);
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            l();
        }
        ImageButton imageButton = this.f870e;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setNavigationIcon(int i4) {
        setNavigationIcon(pkg_c.a.b(getContext(), i4));
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            l();
            if (!y(this.f870e)) {
                c(this.f870e, true);
            }
        } else {
            ImageButton imageButton = this.f870e;
            if (imageButton != null && y(imageButton)) {
                removeView(this.f870e);
                this.F.remove(this.f870e);
            }
        }
        ImageButton imageButton2 = this.f870e;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        l();
        this.f870e.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(f fVar) {
        this.H = fVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        j();
        this.f867b.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i4) {
        if (this.f877l != i4) {
            this.f877l = i4;
            if (i4 == 0) {
                this.f876k = getContext();
            } else {
                this.f876k = new ContextThemeWrapper(getContext(), i4);
            }
        }
    }

    public void setSubtitle(int i4) {
        setSubtitle(getContext().getText(i4));
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f869d;
            if (textView != null && y(textView)) {
                removeView(this.f869d);
                this.F.remove(this.f869d);
            }
        } else {
            if (this.f869d == null) {
                Context context = getContext();
                z zVar = new z(context);
                this.f869d = zVar;
                zVar.setSingleLine();
                this.f869d.setEllipsize(TextUtils.TruncateAt.END);
                int i4 = this.f879n;
                if (i4 != 0) {
                    this.f869d.setTextAppearance(context, i4);
                }
                ColorStateList colorStateList = this.B;
                if (colorStateList != null) {
                    this.f869d.setTextColor(colorStateList);
                }
            }
            if (!y(this.f869d)) {
                c(this.f869d, true);
            }
        }
        TextView textView2 = this.f869d;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f891z = charSequence;
    }

    public void setSubtitleTextColor(int i4) {
        setSubtitleTextColor(ColorStateList.valueOf(i4));
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.B = colorStateList;
        TextView textView = this.f869d;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(int i4) {
        setTitle(getContext().getText(i4));
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f868c;
            if (textView != null && y(textView)) {
                removeView(this.f868c);
                this.F.remove(this.f868c);
            }
        } else {
            if (this.f868c == null) {
                Context context = getContext();
                z zVar = new z(context);
                this.f868c = zVar;
                zVar.setSingleLine();
                this.f868c.setEllipsize(TextUtils.TruncateAt.END);
                int i4 = this.f878m;
                if (i4 != 0) {
                    this.f868c.setTextAppearance(context, i4);
                }
                ColorStateList colorStateList = this.A;
                if (colorStateList != null) {
                    this.f868c.setTextColor(colorStateList);
                }
            }
            if (!y(this.f868c)) {
                c(this.f868c, true);
            }
        }
        TextView textView2 = this.f868c;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f890y = charSequence;
    }

    public void setTitleMarginBottom(int i4) {
        this.f885t = i4;
        requestLayout();
    }

    public void setTitleMarginEnd(int i4) {
        this.f883r = i4;
        requestLayout();
    }

    public void setTitleMarginStart(int i4) {
        this.f882q = i4;
        requestLayout();
    }

    public void setTitleMarginTop(int i4) {
        this.f884s = i4;
        requestLayout();
    }

    public void setTitleTextColor(int i4) {
        setTitleTextColor(ColorStateList.valueOf(i4));
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.A = colorStateList;
        TextView textView = this.f868c;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public boolean v() {
        d dVar = this.L;
        return (dVar == null || dVar.f896c == null) ? false : true;
    }

    public boolean w() {
        ActionMenuView actionMenuView = this.f867b;
        return actionMenuView != null && actionMenuView.H();
    }

    public void x(int i4) {
        getMenuInflater().inflate(i4, getMenu());
    }

    public boolean z() {
        ActionMenuView actionMenuView = this.f867b;
        return actionMenuView != null && actionMenuView.I();
    }
}
