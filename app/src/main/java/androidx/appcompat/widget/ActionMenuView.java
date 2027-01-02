package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class ActionMenuView extends i0 implements androidx.appcompat.view.menu.e.b, androidx.appcompat.view.menu.k {
    private int A;
    e B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private androidx.appcompat.view.menu.e f783q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Context f784r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f785s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f786t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private androidx.appcompat.widget.c f787u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private androidx.appcompat.view.menu.j.a f788v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    androidx.appcompat.view.menu.e.a f789w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f790x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f791y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f792z;

    public interface a {
        boolean a();

        boolean b();
    }

    private static class b implements androidx.appcompat.view.menu.j.a {
        b() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void a(androidx.appcompat.view.menu.e eVar, boolean z4) {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean b(androidx.appcompat.view.menu.e eVar) {
            return false;
        }
    }

    public static class c extends i0.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f793c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public int f794d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public int f795e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f796f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f797g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f798h;

        public c(int i4, int i5) {
            super(i4, i5);
            this.f793c = false;
        }

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(c cVar) {
            super(cVar);
            this.f793c = cVar.f793c;
        }
    }

    private class d implements androidx.appcompat.view.menu.e.a {
        d() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            e eVar2 = ActionMenuView.this.B;
            return eVar2 != null && eVar2.onMenuItemClick(menuItem);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.e.a aVar = ActionMenuView.this.f789w;
            if (aVar != null) {
                aVar.b(eVar);
            }
        }
    }

    public interface e {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f4 = context.getResources().getDisplayMetrics().density;
        this.f792z = (int) (56.0f * f4);
        this.A = (int) (f4 * 4.0f);
        this.f784r = context;
        this.f785s = 0;
    }

    static int L(View view, int i4, int i5, int i6, int i7) {
        c cVar = (c) view.getLayoutParams();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i6) - i7, View.MeasureSpec.getMode(i6));
        ActionMenuItemView actionMenuItemView = view instanceof ActionMenuItemView ? (ActionMenuItemView) view : null;
        boolean z4 = actionMenuItemView != null && actionMenuItemView.f();
        int i8 = 2;
        if (i5 <= 0 || (z4 && i5 < 2)) {
            i8 = 0;
        } else {
            view.measure(View.MeasureSpec.makeMeasureSpec(i5 * i4, RecyclerView.UNDEFINED_DURATION), iMakeMeasureSpec);
            int measuredWidth = view.getMeasuredWidth();
            int i9 = measuredWidth / i4;
            if (measuredWidth % i4 != 0) {
                i9++;
            }
            if (!z4 || i9 >= 2) {
                i8 = i9;
            }
        }
        cVar.f796f = !cVar.f793c && z4;
        cVar.f794d = i8;
        view.measure(View.MeasureSpec.makeMeasureSpec(i4 * i8, 1073741824), iMakeMeasureSpec);
        return i8;
    }

    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v14 */
    private void M(int i4, int i5) {
        boolean z4;
        int i6;
        int i7;
        boolean z5;
        ?? r14;
        int mode = View.MeasureSpec.getMode(i5);
        int size = View.MeasureSpec.getSize(i4);
        int size2 = View.MeasureSpec.getSize(i5);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i5, paddingTop, -2);
        int i8 = size - paddingLeft;
        int i9 = this.f792z;
        int i10 = i8 / i9;
        int i11 = i8 % i9;
        if (i10 == 0) {
            setMeasuredDimension(i8, 0);
            return;
        }
        int i12 = i9 + (i11 / i10);
        int childCount = getChildCount();
        int iMax = 0;
        int i13 = 0;
        boolean z6 = false;
        int i14 = 0;
        int iMax2 = 0;
        int i15 = 0;
        long j4 = 0;
        while (i13 < childCount) {
            View childAt = getChildAt(i13);
            int i16 = size2;
            if (childAt.getVisibility() != 8) {
                boolean z7 = childAt instanceof ActionMenuItemView;
                int i17 = i14 + 1;
                if (z7) {
                    int i18 = this.A;
                    r14 = 0;
                    childAt.setPadding(i18, 0, i18, 0);
                } else {
                    r14 = 0;
                }
                c cVar = (c) childAt.getLayoutParams();
                cVar.f798h = r14;
                cVar.f795e = r14;
                cVar.f794d = r14;
                cVar.f796f = r14;
                ((ViewGroup.MarginLayoutParams) cVar).leftMargin = r14;
                ((ViewGroup.MarginLayoutParams) cVar).rightMargin = r14;
                cVar.f797g = z7 && ((ActionMenuItemView) childAt).f();
                int iL = L(childAt, i12, cVar.f793c ? 1 : i10, childMeasureSpec, paddingTop);
                iMax2 = Math.max(iMax2, iL);
                if (cVar.f796f) {
                    i15++;
                }
                if (cVar.f793c) {
                    z6 = true;
                }
                i10 -= iL;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (iL == 1) {
                    j4 |= (long) (1 << i13);
                    iMax = iMax;
                }
                i14 = i17;
            }
            i13++;
            size2 = i16;
        }
        int i19 = size2;
        boolean z8 = z6 && i14 == 2;
        boolean z9 = false;
        while (true) {
            if (i15 <= 0 || i10 <= 0) {
                z4 = z9;
                i6 = iMax;
                break;
            }
            int i20 = Integer.MAX_VALUE;
            int i21 = 0;
            int i22 = 0;
            long j5 = 0;
            while (i22 < childCount) {
                boolean z10 = z9;
                c cVar2 = (c) getChildAt(i22).getLayoutParams();
                int i23 = iMax;
                if (cVar2.f796f) {
                    int i24 = cVar2.f794d;
                    if (i24 < i20) {
                        j5 = 1 << i22;
                        i20 = i24;
                        i21 = 1;
                    } else if (i24 == i20) {
                        i21++;
                        j5 |= 1 << i22;
                    }
                }
                i22++;
                iMax = i23;
                z9 = z10;
            }
            z4 = z9;
            i6 = iMax;
            j4 |= j5;
            if (i21 > i10) {
                break;
            }
            int i25 = i20 + 1;
            int i26 = 0;
            while (i26 < childCount) {
                View childAt2 = getChildAt(i26);
                c cVar3 = (c) childAt2.getLayoutParams();
                int i27 = i8;
                int i28 = mode;
                long j6 = 1 << i26;
                if ((j5 & j6) == 0) {
                    if (cVar3.f794d == i25) {
                        j4 |= j6;
                    }
                    z8 = z8;
                } else {
                    if (z8 && cVar3.f797g && i10 == 1) {
                        int i29 = this.A;
                        childAt2.setPadding(i29 + i12, 0, i29, 0);
                    }
                    cVar3.f794d++;
                    cVar3.f798h = true;
                    i10--;
                }
                i26++;
                mode = i28;
                i8 = i27;
                z8 = z8;
            }
            iMax = i6;
            z9 = true;
        }
        boolean z11 = !z6 && i14 == 1;
        if (i10 <= 0 || j4 == 0 || (i10 >= i14 - 1 && !z11 && iMax2 <= 1)) {
            i7 = 0;
            z5 = z4;
        } else {
            float fBitCount = Long.bitCount(j4);
            if (z11) {
                i7 = 0;
            } else {
                i7 = 0;
                if ((j4 & 1) != 0 && !((c) getChildAt(0).getLayoutParams()).f797g) {
                    fBitCount -= 0.5f;
                }
                int i30 = childCount - 1;
                if ((j4 & ((long) (1 << i30))) != 0 && !((c) getChildAt(i30).getLayoutParams()).f797g) {
                    fBitCount -= 0.5f;
                }
            }
            int i31 = fBitCount > 0.0f ? (int) ((i10 * i12) / fBitCount) : i7;
            z5 = z4;
            for (int i32 = i7; i32 < childCount; i32++) {
                if ((j4 & ((long) (1 << i32))) != 0) {
                    View childAt3 = getChildAt(i32);
                    c cVar4 = (c) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        cVar4.f795e = i31;
                        cVar4.f798h = true;
                        if (i32 == 0 && !cVar4.f797g) {
                            ((ViewGroup.MarginLayoutParams) cVar4).leftMargin = (-i31) / 2;
                        }
                        z5 = true;
                    } else if (cVar4.f793c) {
                        cVar4.f795e = i31;
                        cVar4.f798h = true;
                        ((ViewGroup.MarginLayoutParams) cVar4).rightMargin = (-i31) / 2;
                        z5 = true;
                    } else {
                        if (i32 != 0) {
                            ((ViewGroup.MarginLayoutParams) cVar4).leftMargin = i31 / 2;
                        }
                        if (i32 != childCount - 1) {
                            ((ViewGroup.MarginLayoutParams) cVar4).rightMargin = i31 / 2;
                        }
                    }
                }
            }
        }
        if (z5) {
            for (int i33 = i7; i33 < childCount; i33++) {
                View childAt4 = getChildAt(i33);
                c cVar5 = (c) childAt4.getLayoutParams();
                if (cVar5.f798h) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((cVar5.f794d * i12) + cVar5.f795e, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i8, mode != 1073741824 ? i6 : i19);
    }

    public void B() {
        androidx.appcompat.widget.c cVar = this.f787u;
        if (cVar != null) {
            cVar.x();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.i0
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public c generateDefaultLayoutParams() {
        c cVar = new c(-2, -2);
        cVar.f1036b = 16;
        return cVar;
    }

    @Override // androidx.appcompat.widget.i0
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public c generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.i0
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public c generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return generateDefaultLayoutParams();
        }
        c cVar = layoutParams instanceof c ? new c((c) layoutParams) : new c(layoutParams);
        if (cVar.f1036b <= 0) {
            cVar.f1036b = 16;
        }
        return cVar;
    }

    public c F() {
        c cVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        cVarGenerateDefaultLayoutParams.f793c = true;
        return cVarGenerateDefaultLayoutParams;
    }

    protected boolean G(int i4) {
        boolean zA = false;
        if (i4 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i4 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i4);
        if (i4 < getChildCount() && (childAt instanceof a)) {
            zA = false | ((a) childAt).a();
        }
        return (i4 <= 0 || !(childAt2 instanceof a)) ? zA : zA | ((a) childAt2).b();
    }

    public boolean H() {
        androidx.appcompat.widget.c cVar = this.f787u;
        return cVar != null && cVar.A();
    }

    public boolean I() {
        androidx.appcompat.widget.c cVar = this.f787u;
        return cVar != null && cVar.C();
    }

    public boolean J() {
        androidx.appcompat.widget.c cVar = this.f787u;
        return cVar != null && cVar.D();
    }

    public boolean K() {
        return this.f786t;
    }

    public androidx.appcompat.view.menu.e N() {
        return this.f783q;
    }

    public void O(androidx.appcompat.view.menu.j.a aVar, androidx.appcompat.view.menu.e.a aVar2) {
        this.f788v = aVar;
        this.f789w = aVar2;
    }

    public boolean P() {
        androidx.appcompat.widget.c cVar = this.f787u;
        return cVar != null && cVar.J();
    }

    @Override // androidx.appcompat.view.menu.e.b
    public boolean a(androidx.appcompat.view.menu.g gVar) {
        return this.f783q.L(gVar, 0);
    }

    @Override // androidx.appcompat.view.menu.k
    public void b(androidx.appcompat.view.menu.e eVar) {
        this.f783q = eVar;
    }

    @Override // androidx.appcompat.widget.i0, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof c;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public Menu getMenu() {
        if (this.f783q == null) {
            Context context = getContext();
            androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(context);
            this.f783q = eVar;
            eVar.R(new d());
            androidx.appcompat.widget.c cVar = new androidx.appcompat.widget.c(context);
            this.f787u = cVar;
            cVar.I(true);
            androidx.appcompat.widget.c cVar2 = this.f787u;
            androidx.appcompat.view.menu.j.a bVar = this.f788v;
            if (bVar == null) {
                bVar = new b();
            }
            cVar2.g(bVar);
            this.f783q.c(this.f787u, this.f784r);
            this.f787u.G(this);
        }
        return this.f783q;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        return this.f787u.z();
    }

    public int getPopupTheme() {
        return this.f785s;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        androidx.appcompat.widget.c cVar = this.f787u;
        if (cVar != null) {
            cVar.i(false);
            if (this.f787u.D()) {
                this.f787u.A();
                this.f787u.J();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        B();
    }

    @Override // androidx.appcompat.widget.i0, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        int width;
        int paddingLeft;
        if (!this.f790x) {
            super.onLayout(z4, i4, i5, i6, i7);
            return;
        }
        int childCount = getChildCount();
        int i8 = (i7 - i5) / 2;
        int dividerWidth = getDividerWidth();
        int i9 = i6 - i4;
        int paddingRight = (i9 - getPaddingRight()) - getPaddingLeft();
        boolean zB = c1.b(this);
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                c cVar = (c) childAt.getLayoutParams();
                if (cVar.f793c) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (G(i12)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zB) {
                        paddingLeft = getPaddingLeft() + ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) cVar).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i13 = i8 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i13, width, measuredHeight + i13);
                    paddingRight -= measuredWidth;
                    i10 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) cVar).leftMargin) + ((ViewGroup.MarginLayoutParams) cVar).rightMargin;
                    G(i12);
                    i11++;
                }
            }
        }
        if (childCount == 1 && i10 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i14 = (i9 / 2) - (measuredWidth2 / 2);
            int i15 = i8 - (measuredHeight2 / 2);
            childAt2.layout(i14, i15, measuredWidth2 + i14, measuredHeight2 + i15);
            return;
        }
        int i16 = i11 - (i10 ^ 1);
        int iMax = Math.max(0, i16 > 0 ? paddingRight / i16 : 0);
        if (zB) {
            int width2 = getWidth() - getPaddingRight();
            for (int i17 = 0; i17 < childCount; i17++) {
                View childAt3 = getChildAt(i17);
                c cVar2 = (c) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !cVar2.f793c) {
                    int i18 = width2 - ((ViewGroup.MarginLayoutParams) cVar2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i19 = i8 - (measuredHeight3 / 2);
                    childAt3.layout(i18 - measuredWidth3, i19, i18, measuredHeight3 + i19);
                    width2 = i18 - ((measuredWidth3 + ((ViewGroup.MarginLayoutParams) cVar2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i20 = 0; i20 < childCount; i20++) {
            View childAt4 = getChildAt(i20);
            c cVar3 = (c) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !cVar3.f793c) {
                int i21 = paddingLeft2 + ((ViewGroup.MarginLayoutParams) cVar3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i22 = i8 - (measuredHeight4 / 2);
                childAt4.layout(i21, i22, i21 + measuredWidth4, measuredHeight4 + i22);
                paddingLeft2 = i21 + measuredWidth4 + ((ViewGroup.MarginLayoutParams) cVar3).rightMargin + iMax;
            }
        }
    }

    @Override // androidx.appcompat.widget.i0, android.view.View
    protected void onMeasure(int i4, int i5) {
        androidx.appcompat.view.menu.e eVar;
        boolean z4 = this.f790x;
        boolean z5 = View.MeasureSpec.getMode(i4) == 1073741824;
        this.f790x = z5;
        if (z4 != z5) {
            this.f791y = 0;
        }
        int size = View.MeasureSpec.getSize(i4);
        if (this.f790x && (eVar = this.f783q) != null && size != this.f791y) {
            this.f791y = size;
            eVar.K(true);
        }
        int childCount = getChildCount();
        if (this.f790x && childCount > 0) {
            M(i4, i5);
            return;
        }
        for (int i6 = 0; i6 < childCount; i6++) {
            c cVar = (c) getChildAt(i6).getLayoutParams();
            ((ViewGroup.MarginLayoutParams) cVar).rightMargin = 0;
            ((ViewGroup.MarginLayoutParams) cVar).leftMargin = 0;
        }
        super.onMeasure(i4, i5);
    }

    public void setExpandedActionViewsExclusive(boolean z4) {
        this.f787u.F(z4);
    }

    public void setOnMenuItemClickListener(e eVar) {
        this.B = eVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        this.f787u.H(drawable);
    }

    public void setOverflowReserved(boolean z4) {
        this.f786t = z4;
    }

    public void setPopupTheme(int i4) {
        if (this.f785s != i4) {
            this.f785s = i4;
            if (i4 == 0) {
                this.f784r = getContext();
            } else {
                this.f784r = new ContextThemeWrapper(getContext(), i4);
            }
        }
    }

    public void setPresenter(androidx.appcompat.widget.c cVar) {
        this.f787u = cVar;
        cVar.G(this);
    }
}
