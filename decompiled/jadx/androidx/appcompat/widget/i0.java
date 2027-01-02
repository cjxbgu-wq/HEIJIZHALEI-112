package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class i0 extends ViewGroup {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1022d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1023e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1024f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1025g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f1026h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1027i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f1028j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int[] f1029k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Drawable f1030l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f1031m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f1032n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f1033o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f1034p;

    public static class a extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f1035a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1036b;

        public a(int i4, int i5) {
            super(i4, i5);
            this.f1036b = -1;
            this.f1035a = 0.0f;
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1036b = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.j.f190l1);
            this.f1035a = typedArrayObtainStyledAttributes.getFloat(a.j.f200n1, 0.0f);
            this.f1036b = typedArrayObtainStyledAttributes.getInt(a.j.f195m1, -1);
            typedArrayObtainStyledAttributes.recycle();
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1036b = -1;
        }
    }

    public i0(Context context) {
        this(context, null);
    }

    public i0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public i0(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f1020b = true;
        this.f1021c = -1;
        this.f1022d = 0;
        this.f1024f = 8388659;
        w0 w0VarU = w0.u(context, attributeSet, a.j.f140b1, i4, 0);
        int iK = w0VarU.k(a.j.f150d1, -1);
        if (iK >= 0) {
            setOrientation(iK);
        }
        int iK2 = w0VarU.k(a.j.f145c1, -1);
        if (iK2 >= 0) {
            setGravity(iK2);
        }
        boolean zA = w0VarU.a(a.j.f155e1, true);
        if (!zA) {
            setBaselineAligned(zA);
        }
        this.f1026h = w0VarU.i(a.j.f165g1, -1.0f);
        this.f1021c = w0VarU.k(a.j.f160f1, -1);
        this.f1027i = w0VarU.a(a.j.f180j1, false);
        setDividerDrawable(w0VarU.g(a.j.f170h1));
        this.f1033o = w0VarU.k(a.j.f185k1, 0);
        this.f1034p = w0VarU.f(a.j.f175i1, 0);
        w0VarU.v();
    }

    private void A(View view, int i4, int i5, int i6, int i7) {
        view.layout(i4, i5, i6 + i4, i7 + i5);
    }

    private void k(int i4, int i5) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        for (int i6 = 0; i6 < i4; i6++) {
            View viewS = s(i6);
            if (viewS.getVisibility() != 8) {
                a aVar = (a) viewS.getLayoutParams();
                if (((ViewGroup.MarginLayoutParams) aVar).height == -1) {
                    int i7 = ((ViewGroup.MarginLayoutParams) aVar).width;
                    ((ViewGroup.MarginLayoutParams) aVar).width = viewS.getMeasuredWidth();
                    measureChildWithMargins(viewS, i5, 0, iMakeMeasureSpec, 0);
                    ((ViewGroup.MarginLayoutParams) aVar).width = i7;
                }
            }
        }
    }

    private void l(int i4, int i5) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        for (int i6 = 0; i6 < i4; i6++) {
            View viewS = s(i6);
            if (viewS.getVisibility() != 8) {
                a aVar = (a) viewS.getLayoutParams();
                if (((ViewGroup.MarginLayoutParams) aVar).width == -1) {
                    int i7 = ((ViewGroup.MarginLayoutParams) aVar).height;
                    ((ViewGroup.MarginLayoutParams) aVar).height = viewS.getMeasuredHeight();
                    measureChildWithMargins(viewS, iMakeMeasureSpec, 0, i5, 0);
                    ((ViewGroup.MarginLayoutParams) aVar).height = i7;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    void g(Canvas canvas) {
        int right;
        int left;
        int paddingRight;
        int virtualChildCount = getVirtualChildCount();
        boolean zB = c1.b(this);
        for (int i4 = 0; i4 < virtualChildCount; i4++) {
            View viewS = s(i4);
            if (viewS != null && viewS.getVisibility() != 8 && t(i4)) {
                a aVar = (a) viewS.getLayoutParams();
                j(canvas, zB ? viewS.getRight() + ((ViewGroup.MarginLayoutParams) aVar).rightMargin : (viewS.getLeft() - ((ViewGroup.MarginLayoutParams) aVar).leftMargin) - this.f1031m);
            }
        }
        if (t(virtualChildCount)) {
            View viewS2 = s(virtualChildCount - 1);
            if (viewS2 != null) {
                a aVar2 = (a) viewS2.getLayoutParams();
                if (zB) {
                    left = viewS2.getLeft();
                    paddingRight = ((ViewGroup.MarginLayoutParams) aVar2).leftMargin;
                    right = (left - paddingRight) - this.f1031m;
                } else {
                    right = viewS2.getRight() + ((ViewGroup.MarginLayoutParams) aVar2).rightMargin;
                }
            } else if (zB) {
                right = getPaddingLeft();
            } else {
                left = getWidth();
                paddingRight = getPaddingRight();
                right = (left - paddingRight) - this.f1031m;
            }
            j(canvas, right);
        }
    }

    @Override // android.view.View
    public int getBaseline() {
        int i4;
        if (this.f1021c < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i5 = this.f1021c;
        if (childCount <= i5) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i5);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f1021c == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.f1022d;
        if (this.f1023e == 1 && (i4 = this.f1024f & 112) != 48) {
            if (i4 == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f1025g) / 2;
            } else if (i4 == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.f1025g;
            }
        }
        return bottom + ((ViewGroup.MarginLayoutParams) ((a) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f1021c;
    }

    public Drawable getDividerDrawable() {
        return this.f1030l;
    }

    public int getDividerPadding() {
        return this.f1034p;
    }

    public int getDividerWidth() {
        return this.f1031m;
    }

    public int getGravity() {
        return this.f1024f;
    }

    public int getOrientation() {
        return this.f1023e;
    }

    public int getShowDividers() {
        return this.f1033o;
    }

    int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f1026h;
    }

    void h(Canvas canvas) {
        int virtualChildCount = getVirtualChildCount();
        for (int i4 = 0; i4 < virtualChildCount; i4++) {
            View viewS = s(i4);
            if (viewS != null && viewS.getVisibility() != 8 && t(i4)) {
                i(canvas, (viewS.getTop() - ((ViewGroup.MarginLayoutParams) ((a) viewS.getLayoutParams())).topMargin) - this.f1032n);
            }
        }
        if (t(virtualChildCount)) {
            View viewS2 = s(virtualChildCount - 1);
            i(canvas, viewS2 == null ? (getHeight() - getPaddingBottom()) - this.f1032n : viewS2.getBottom() + ((ViewGroup.MarginLayoutParams) ((a) viewS2.getLayoutParams())).bottomMargin);
        }
    }

    void i(Canvas canvas, int i4) {
        this.f1030l.setBounds(getPaddingLeft() + this.f1034p, i4, (getWidth() - getPaddingRight()) - this.f1034p, this.f1032n + i4);
        this.f1030l.draw(canvas);
    }

    void j(Canvas canvas, int i4) {
        this.f1030l.setBounds(i4, getPaddingTop() + this.f1034p, this.f1031m + i4, (getHeight() - getPaddingBottom()) - this.f1034p);
        this.f1030l.draw(canvas);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public a generateDefaultLayoutParams() {
        int i4 = this.f1023e;
        if (i4 == 0) {
            return new a(-2, -2);
        }
        if (i4 == 1) {
            return new a(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f1030l == null) {
            return;
        }
        if (this.f1023e == 1) {
            h(canvas);
        } else {
            g(canvas);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        if (this.f1023e == 1) {
            v(i4, i5, i6, i7);
        } else {
            u(i4, i5, i6, i7);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i4, int i5) {
        if (this.f1023e == 1) {
            z(i4, i5);
        } else {
            x(i4, i5);
        }
    }

    int p(View view, int i4) {
        return 0;
    }

    int q(View view) {
        return 0;
    }

    int r(View view) {
        return 0;
    }

    View s(int i4) {
        return getChildAt(i4);
    }

    public void setBaselineAligned(boolean z4) {
        this.f1020b = z4;
    }

    public void setBaselineAlignedChildIndex(int i4) {
        if (i4 >= 0 && i4 < getChildCount()) {
            this.f1021c = i4;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f1030l) {
            return;
        }
        this.f1030l = drawable;
        if (drawable != null) {
            this.f1031m = drawable.getIntrinsicWidth();
            this.f1032n = drawable.getIntrinsicHeight();
        } else {
            this.f1031m = 0;
            this.f1032n = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i4) {
        this.f1034p = i4;
    }

    public void setGravity(int i4) {
        if (this.f1024f != i4) {
            if ((8388615 & i4) == 0) {
                i4 |= 8388611;
            }
            if ((i4 & 112) == 0) {
                i4 |= 48;
            }
            this.f1024f = i4;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i4) {
        int i5 = i4 & 8388615;
        int i6 = this.f1024f;
        if ((8388615 & i6) != i5) {
            this.f1024f = i5 | ((-8388616) & i6);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z4) {
        this.f1027i = z4;
    }

    public void setOrientation(int i4) {
        if (this.f1023e != i4) {
            this.f1023e = i4;
            requestLayout();
        }
    }

    public void setShowDividers(int i4) {
        if (i4 != this.f1033o) {
            requestLayout();
        }
        this.f1033o = i4;
    }

    public void setVerticalGravity(int i4) {
        int i5 = i4 & 112;
        int i6 = this.f1024f;
        if ((i6 & 112) != i5) {
            this.f1024f = i5 | (i6 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f4) {
        this.f1026h = Math.max(0.0f, f4);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    protected boolean t(int i4) {
        if (i4 == 0) {
            return (this.f1033o & 1) != 0;
        }
        if (i4 == getChildCount()) {
            return (this.f1033o & 4) != 0;
        }
        if ((this.f1033o & 2) == 0) {
            return false;
        }
        for (int i5 = i4 - 1; i5 >= 0; i5--) {
            if (getChildAt(i5).getVisibility() != 8) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:47:0x0110  */
    void u(int i4, int i5, int i6, int i7) {
        int paddingLeft;
        int i8;
        int i9;
        boolean z4;
        int baseline;
        int i10;
        int i11;
        int measuredHeight;
        boolean zB = c1.b(this);
        int paddingTop = getPaddingTop();
        int i12 = i7 - i5;
        int paddingBottom = i12 - getPaddingBottom();
        int paddingBottom2 = (i12 - paddingTop) - getPaddingBottom();
        int virtualChildCount = getVirtualChildCount();
        int i13 = this.f1024f;
        int i14 = i13 & 112;
        boolean z5 = this.f1020b;
        int[] iArr = this.f1028j;
        int[] iArr2 = this.f1029k;
        int iB = y.c.b(8388615 & i13, y.p.t(this));
        boolean z6 = true;
        if (iB != 1) {
            paddingLeft = iB != 5 ? getPaddingLeft() : ((getPaddingLeft() + i6) - i4) - this.f1025g;
        } else {
            paddingLeft = getPaddingLeft() + (((i6 - i4) - this.f1025g) / 2);
        }
        if (zB) {
            i8 = virtualChildCount - 1;
            i9 = -1;
        } else {
            i8 = 0;
            i9 = 1;
        }
        int iP = 0;
        while (iP < virtualChildCount) {
            int i15 = i8 + (i9 * iP);
            View viewS = s(i15);
            if (viewS == null) {
                paddingLeft += y(i15);
                z4 = z6;
            } else {
                if (viewS.getVisibility() != 8) {
                    int measuredWidth = viewS.getMeasuredWidth();
                    int measuredHeight2 = viewS.getMeasuredHeight();
                    a aVar = (a) viewS.getLayoutParams();
                    int i16 = iP;
                    if (z5) {
                        virtualChildCount = virtualChildCount;
                        baseline = ((ViewGroup.MarginLayoutParams) aVar).height != -1 ? viewS.getBaseline() : -1;
                        i10 = aVar.f1036b;
                        if (i10 < 0) {
                            i10 = i14;
                        }
                        i11 = i10 & 112;
                        i14 = i14;
                        if (i11 != 16) {
                            if (i11 != 48) {
                                measuredHeight = ((ViewGroup.MarginLayoutParams) aVar).topMargin + paddingTop;
                                if (baseline != -1) {
                                    z4 = true;
                                    measuredHeight += iArr[1] - baseline;
                                }
                            } else if (i11 != 80) {
                                measuredHeight = paddingTop;
                            } else {
                                measuredHeight = (paddingBottom - measuredHeight2) - ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
                                if (baseline != -1) {
                                    measuredHeight -= iArr2[2] - (viewS.getMeasuredHeight() - baseline);
                                }
                            }
                            z4 = true;
                        } else {
                            z4 = true;
                            measuredHeight = ((((paddingBottom2 - measuredHeight2) / 2) + paddingTop) + ((ViewGroup.MarginLayoutParams) aVar).topMargin) - ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
                        }
                        if (t(i15)) {
                            paddingLeft += this.f1031m;
                        }
                        int i17 = ((ViewGroup.MarginLayoutParams) aVar).leftMargin + paddingLeft;
                        paddingTop = paddingTop;
                        A(viewS, i17 + q(viewS), measuredHeight, measuredWidth, measuredHeight2);
                        int iR = i17 + measuredWidth + ((ViewGroup.MarginLayoutParams) aVar).rightMargin + r(viewS);
                        iP = i16 + p(viewS, i15);
                        paddingLeft = iR;
                    } else {
                        virtualChildCount = virtualChildCount;
                    }
                    i10 = aVar.f1036b;
                    if (i10 < 0) {
                        i10 = i14;
                    }
                    i11 = i10 & 112;
                    i14 = i14;
                    if (i11 != 16) {
                        if (i11 != 48) {
                            measuredHeight = ((ViewGroup.MarginLayoutParams) aVar).topMargin + paddingTop;
                            if (baseline != -1) {
                                z4 = true;
                                measuredHeight += iArr[1] - baseline;
                            }
                        } else if (i11 != 80) {
                            measuredHeight = paddingTop;
                        } else {
                            measuredHeight = (paddingBottom - measuredHeight2) - ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
                            if (baseline != -1) {
                                measuredHeight -= iArr2[2] - (viewS.getMeasuredHeight() - baseline);
                            }
                        }
                        z4 = true;
                    } else {
                        z4 = true;
                        measuredHeight = ((((paddingBottom2 - measuredHeight2) / 2) + paddingTop) + ((ViewGroup.MarginLayoutParams) aVar).topMargin) - ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
                    }
                    if (t(i15)) {
                        paddingLeft += this.f1031m;
                    }
                    int i18 = ((ViewGroup.MarginLayoutParams) aVar).leftMargin + paddingLeft;
                    paddingTop = paddingTop;
                    A(viewS, i18 + q(viewS), measuredHeight, measuredWidth, measuredHeight2);
                    int iR2 = i18 + measuredWidth + ((ViewGroup.MarginLayoutParams) aVar).rightMargin + r(viewS);
                    iP = i16 + p(viewS, i15);
                    paddingLeft = iR2;
                } else {
                    z4 = true;
                }
                iP++;
                virtualChildCount = virtualChildCount;
                i14 = i14;
                z6 = z4;
                paddingTop = paddingTop;
            }
            iP++;
            virtualChildCount = virtualChildCount;
            i14 = i14;
            z6 = z4;
            paddingTop = paddingTop;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a6  */
    void v(int i4, int i5, int i6, int i7) {
        int paddingTop;
        int i8;
        int i9;
        int i10;
        int paddingLeft = getPaddingLeft();
        int i11 = i6 - i4;
        int paddingRight = i11 - getPaddingRight();
        int paddingRight2 = (i11 - paddingLeft) - getPaddingRight();
        int virtualChildCount = getVirtualChildCount();
        int i12 = this.f1024f;
        int i13 = i12 & 112;
        int i14 = i12 & 8388615;
        if (i13 != 16) {
            paddingTop = i13 != 80 ? getPaddingTop() : ((getPaddingTop() + i7) - i5) - this.f1025g;
        } else {
            paddingTop = getPaddingTop() + (((i7 - i5) - this.f1025g) / 2);
        }
        int iP = 0;
        while (iP < virtualChildCount) {
            View viewS = s(iP);
            if (viewS == null) {
                paddingTop += y(iP);
            } else {
                if (viewS.getVisibility() != 8) {
                    int measuredWidth = viewS.getMeasuredWidth();
                    int measuredHeight = viewS.getMeasuredHeight();
                    a aVar = (a) viewS.getLayoutParams();
                    int i15 = aVar.f1036b;
                    if (i15 < 0) {
                        i15 = i14;
                    }
                    int iB = y.c.b(i15, y.p.t(this)) & 7;
                    if (iB != 1) {
                        if (iB != 5) {
                            i9 = ((ViewGroup.MarginLayoutParams) aVar).leftMargin + paddingLeft;
                        } else {
                            i8 = paddingRight - measuredWidth;
                        }
                        int i16 = i9;
                        if (t(iP)) {
                            paddingTop += this.f1032n;
                        }
                        int i17 = paddingTop + ((ViewGroup.MarginLayoutParams) aVar).topMargin;
                        A(viewS, i16, i17 + q(viewS), measuredWidth, measuredHeight);
                        int iR = i17 + measuredHeight + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin + r(viewS);
                        iP += p(viewS, iP);
                        paddingTop = iR;
                        i10 = 1;
                    } else {
                        i8 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((ViewGroup.MarginLayoutParams) aVar).leftMargin;
                    }
                    i9 = i8 - ((ViewGroup.MarginLayoutParams) aVar).rightMargin;
                    int i18 = i9;
                    if (t(iP)) {
                        paddingTop += this.f1032n;
                    }
                    int i19 = paddingTop + ((ViewGroup.MarginLayoutParams) aVar).topMargin;
                    A(viewS, i18, i19 + q(viewS), measuredWidth, measuredHeight);
                    int iR2 = i19 + measuredHeight + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin + r(viewS);
                    iP += p(viewS, iP);
                    paddingTop = iR2;
                    i10 = 1;
                }
                iP += i10;
            }
            i10 = 1;
            iP += i10;
        }
    }

    void w(View view, int i4, int i5, int i6, int i7, int i8) {
        measureChildWithMargins(view, i5, i6, i7, i8);
    }

    /* JADX WARN: Code duplicated, block: B:169:0x03e4 A[PHI: r3
  0x03e4: PHI (r3v36 int) = (r3v32 int), (r3v37 int) binds: [B:168:0x03e2, B:164:0x03d5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:198:0x047c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0182  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:80:0x01da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x01df  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f0  */
    void x(int i4, int i5) {
        int[] iArr;
        int i6;
        int iMax;
        int iMax2;
        int i7;
        int i8;
        int baseline;
        int i9;
        int i10;
        byte b5;
        int i11;
        int i12;
        boolean z4;
        boolean z5;
        View view;
        int iMax3;
        int i13;
        boolean z6;
        int i14;
        int measuredHeight;
        int iP;
        int baseline2;
        int i15;
        this.f1025g = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i4);
        int mode2 = View.MeasureSpec.getMode(i5);
        if (this.f1028j == null || this.f1029k == null) {
            this.f1028j = new int[4];
            this.f1029k = new int[4];
        }
        int[] iArr2 = this.f1028j;
        int[] iArr3 = this.f1029k;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        iArr3[3] = -1;
        iArr3[2] = -1;
        iArr3[1] = -1;
        iArr3[0] = -1;
        boolean z7 = this.f1020b;
        boolean z8 = this.f1027i;
        int i16 = 1073741824;
        boolean z9 = mode == 1073741824;
        int iP2 = 0;
        int iMax4 = 0;
        int iMax5 = 0;
        int iMax6 = 0;
        int iMax7 = 0;
        boolean z10 = false;
        int iCombineMeasuredStates = 0;
        boolean z11 = false;
        boolean z12 = true;
        float f4 = 0.0f;
        while (true) {
            iArr = iArr3;
            if (iP2 >= virtualChildCount) {
                break;
            }
            View viewS = s(iP2);
            if (viewS == null) {
                this.f1025g += y(iP2);
            } else {
                if (viewS.getVisibility() == 8) {
                    iP2 += p(viewS, iP2);
                } else {
                    if (t(iP2)) {
                        this.f1025g += this.f1031m;
                    }
                    a aVar = (a) viewS.getLayoutParams();
                    float f5 = aVar.f1035a;
                    float f6 = f4 + f5;
                    if (mode == i16 && ((ViewGroup.MarginLayoutParams) aVar).width == 0 && f5 > 0.0f) {
                        int i17 = this.f1025g;
                        this.f1025g = z9 ? i17 + ((ViewGroup.MarginLayoutParams) aVar).leftMargin + ((ViewGroup.MarginLayoutParams) aVar).rightMargin : Math.max(i17, ((ViewGroup.MarginLayoutParams) aVar).leftMargin + i17 + ((ViewGroup.MarginLayoutParams) aVar).rightMargin);
                        if (z7) {
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                            viewS.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                            i12 = iP2;
                            z4 = z8;
                            z5 = z7;
                            view = viewS;
                        } else {
                            i12 = iP2;
                            z4 = z8;
                            z5 = z7;
                            view = viewS;
                            z10 = true;
                            i13 = 1073741824;
                        }
                        if (mode2 == i13 && ((ViewGroup.MarginLayoutParams) aVar).height == -1) {
                            z6 = true;
                            z11 = true;
                        } else {
                            z6 = false;
                        }
                        i14 = ((ViewGroup.MarginLayoutParams) aVar).topMargin + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
                        measuredHeight = view.getMeasuredHeight() + i14;
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                        if (z5 && (baseline2 = view.getBaseline()) != -1) {
                            i15 = aVar.f1036b;
                            if (i15 < 0) {
                                i15 = this.f1024f;
                            }
                            int i18 = (((i15 & 112) >> 4) & (-2)) >> 1;
                            iArr2[i18] = Math.max(iArr2[i18], baseline2);
                            iArr[i18] = Math.max(iArr[i18], measuredHeight - baseline2);
                        }
                        iMax5 = Math.max(iMax5, measuredHeight);
                        if (z12 || ((ViewGroup.MarginLayoutParams) aVar).height != -1) {
                            z12 = false;
                        } else {
                            z12 = true;
                        }
                        if (aVar.f1035a > 0.0f) {
                            if (!z6) {
                                i14 = measuredHeight;
                            }
                            iMax7 = Math.max(iMax7, i14);
                        } else {
                            int i19 = iMax7;
                            if (!z6) {
                                i14 = measuredHeight;
                            }
                            iMax6 = Math.max(iMax6, i14);
                            iMax7 = i19;
                        }
                        int i20 = i12;
                        iP = p(view, i20) + i20;
                        f4 = f6;
                    } else {
                        if (((ViewGroup.MarginLayoutParams) aVar).width != 0 || f5 <= 0.0f) {
                            b5 = -2;
                            i11 = RecyclerView.UNDEFINED_DURATION;
                        } else {
                            b5 = -2;
                            ((ViewGroup.MarginLayoutParams) aVar).width = -2;
                            i11 = 0;
                        }
                        i12 = iP2;
                        int i21 = i11;
                        z4 = z8;
                        z5 = z7;
                        w(viewS, i12, i4, f6 == 0.0f ? this.f1025g : 0, i5, 0);
                        if (i21 != Integer.MIN_VALUE) {
                            ((ViewGroup.MarginLayoutParams) aVar).width = i21;
                        }
                        int measuredWidth = viewS.getMeasuredWidth();
                        if (z9) {
                            view = viewS;
                            iMax3 = this.f1025g + ((ViewGroup.MarginLayoutParams) aVar).leftMargin + measuredWidth + ((ViewGroup.MarginLayoutParams) aVar).rightMargin + r(view);
                        } else {
                            view = viewS;
                            int i22 = this.f1025g;
                            iMax3 = Math.max(i22, i22 + measuredWidth + ((ViewGroup.MarginLayoutParams) aVar).leftMargin + ((ViewGroup.MarginLayoutParams) aVar).rightMargin + r(view));
                        }
                        this.f1025g = iMax3;
                        if (z4) {
                            iMax4 = Math.max(measuredWidth, iMax4);
                        }
                    }
                    i13 = 1073741824;
                    if (mode2 == i13) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    i14 = ((ViewGroup.MarginLayoutParams) aVar).topMargin + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
                    measuredHeight = view.getMeasuredHeight() + i14;
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    if (z5) {
                        i15 = aVar.f1036b;
                        if (i15 < 0) {
                            i15 = this.f1024f;
                        }
                        int i110 = (((i15 & 112) >> 4) & (-2)) >> 1;
                        iArr2[i110] = Math.max(iArr2[i110], baseline2);
                        iArr[i110] = Math.max(iArr[i110], measuredHeight - baseline2);
                    }
                    iMax5 = Math.max(iMax5, measuredHeight);
                    if (z12) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    if (aVar.f1035a > 0.0f) {
                        if (!z6) {
                            i14 = measuredHeight;
                        }
                        iMax7 = Math.max(iMax7, i14);
                    } else {
                        int i111 = iMax7;
                        if (!z6) {
                            i14 = measuredHeight;
                        }
                        iMax6 = Math.max(iMax6, i14);
                        iMax7 = i111;
                    }
                    int i23 = i12;
                    iP = p(view, i23) + i23;
                    f4 = f6;
                }
                int i24 = iP + 1;
                iArr3 = iArr;
                z8 = z4;
                z7 = z5;
                i16 = i13;
                iP2 = i24;
            }
            z4 = z8;
            z5 = z7;
            int i25 = i16;
            iP = iP2;
            i13 = i25;
            int i26 = iP + 1;
            iArr3 = iArr;
            z8 = z4;
            z7 = z5;
            i16 = i13;
            iP2 = i26;
        }
        boolean z13 = z8;
        boolean z14 = z7;
        int i27 = iMax5;
        int i28 = iMax6;
        int i29 = iMax7;
        int i30 = iCombineMeasuredStates;
        if (this.f1025g > 0 && t(virtualChildCount)) {
            this.f1025g += this.f1031m;
        }
        int iMax8 = (iArr2[1] == -1 && iArr2[0] == -1 && iArr2[2] == -1 && iArr2[3] == -1) ? i27 : Math.max(i27, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[3], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
        if (z13 && (mode == Integer.MIN_VALUE || mode == 0)) {
            this.f1025g = 0;
            int iP3 = 0;
            while (iP3 < virtualChildCount) {
                View viewS2 = s(iP3);
                if (viewS2 == null) {
                    this.f1025g += y(iP3);
                } else if (viewS2.getVisibility() == 8) {
                    iP3 += p(viewS2, iP3);
                } else {
                    a aVar2 = (a) viewS2.getLayoutParams();
                    int i31 = this.f1025g;
                    if (z9) {
                        this.f1025g = i31 + ((ViewGroup.MarginLayoutParams) aVar2).leftMargin + iMax4 + ((ViewGroup.MarginLayoutParams) aVar2).rightMargin + r(viewS2);
                    } else {
                        this.f1025g = Math.max(i31, i31 + iMax4 + ((ViewGroup.MarginLayoutParams) aVar2).leftMargin + ((ViewGroup.MarginLayoutParams) aVar2).rightMargin + r(viewS2));
                    }
                    iP3++;
                    iMax8 = iMax8;
                }
                iP3++;
                iMax8 = iMax8;
            }
        }
        int i32 = iMax8;
        int paddingLeft = this.f1025g + getPaddingLeft() + getPaddingRight();
        this.f1025g = paddingLeft;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i4, 0);
        int i33 = (16777215 & iResolveSizeAndState) - this.f1025g;
        if (z10 || (i33 != 0 && f4 > 0.0f)) {
            float f7 = this.f1026h;
            if (f7 > 0.0f) {
                f4 = f7;
            }
            iArr2[3] = -1;
            iArr2[2] = -1;
            iArr2[1] = -1;
            iArr2[0] = -1;
            iArr[3] = -1;
            iArr[2] = -1;
            iArr[1] = -1;
            iArr[0] = -1;
            this.f1025g = 0;
            int i34 = i28;
            int iMax9 = -1;
            int iCombineMeasuredStates2 = i30;
            int i35 = 0;
            while (i35 < virtualChildCount) {
                View viewS3 = s(i35);
                if (viewS3 == null || viewS3.getVisibility() == 8) {
                    i7 = i33;
                    virtualChildCount = virtualChildCount;
                } else {
                    a aVar3 = (a) viewS3.getLayoutParams();
                    float f8 = aVar3.f1035a;
                    if (f8 > 0.0f) {
                        int measuredWidth2 = (int) ((i33 * f8) / f4);
                        float f9 = f4 - f8;
                        int i36 = i33 - measuredWidth2;
                        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i5, getPaddingTop() + getPaddingBottom() + ((ViewGroup.MarginLayoutParams) aVar3).topMargin + ((ViewGroup.MarginLayoutParams) aVar3).bottomMargin, ((ViewGroup.MarginLayoutParams) aVar3).height);
                        if (((ViewGroup.MarginLayoutParams) aVar3).width == 0) {
                            i10 = 1073741824;
                            if (mode == 1073741824) {
                                if (measuredWidth2 <= 0) {
                                    measuredWidth2 = 0;
                                }
                            }
                            viewS3.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2, i10), childMeasureSpec);
                            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, viewS3.getMeasuredState() & (-16777216));
                            f4 = f9;
                            i7 = i36;
                        } else {
                            i10 = 1073741824;
                        }
                        measuredWidth2 = viewS3.getMeasuredWidth() + measuredWidth2;
                        if (measuredWidth2 < 0) {
                            measuredWidth2 = 0;
                        }
                        viewS3.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2, i10), childMeasureSpec);
                        iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, viewS3.getMeasuredState() & (-16777216));
                        f4 = f9;
                        i7 = i36;
                    } else {
                        i7 = i33;
                    }
                    int i37 = this.f1025g;
                    if (z9) {
                        this.f1025g = i37 + viewS3.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) aVar3).leftMargin + ((ViewGroup.MarginLayoutParams) aVar3).rightMargin + r(viewS3);
                    } else {
                        this.f1025g = Math.max(i37, viewS3.getMeasuredWidth() + i37 + ((ViewGroup.MarginLayoutParams) aVar3).leftMargin + ((ViewGroup.MarginLayoutParams) aVar3).rightMargin + r(viewS3));
                    }
                    boolean z15 = mode2 != 1073741824 && ((ViewGroup.MarginLayoutParams) aVar3).height == -1;
                    int i38 = ((ViewGroup.MarginLayoutParams) aVar3).topMargin + ((ViewGroup.MarginLayoutParams) aVar3).bottomMargin;
                    int measuredHeight2 = viewS3.getMeasuredHeight() + i38;
                    iMax9 = Math.max(iMax9, measuredHeight2);
                    if (!z15) {
                        i38 = measuredHeight2;
                    }
                    int iMax10 = Math.max(i34, i38);
                    if (z12) {
                        i8 = -1;
                        boolean z16 = ((ViewGroup.MarginLayoutParams) aVar3).height == -1;
                        if (z14 && (baseline = viewS3.getBaseline()) != i8) {
                            i9 = aVar3.f1036b;
                            if (i9 < 0) {
                                i9 = this.f1024f;
                            }
                            int i39 = (((i9 & 112) >> 4) & (-2)) >> 1;
                            iArr2[i39] = Math.max(iArr2[i39], baseline);
                            iArr[i39] = Math.max(iArr[i39], measuredHeight2 - baseline);
                        }
                        z12 = z16;
                        i34 = iMax10;
                        f4 = f4;
                    } else {
                        i8 = -1;
                    }
                    if (z14) {
                        i9 = aVar3.f1036b;
                        if (i9 < 0) {
                            i9 = this.f1024f;
                        }
                        int i310 = (((i9 & 112) >> 4) & (-2)) >> 1;
                        iArr2[i310] = Math.max(iArr2[i310], baseline);
                        iArr[i310] = Math.max(iArr[i310], measuredHeight2 - baseline);
                    }
                    z12 = z16;
                    i34 = iMax10;
                    f4 = f4;
                }
                i35++;
                i33 = i7;
                virtualChildCount = virtualChildCount;
            }
            i6 = virtualChildCount;
            this.f1025g += getPaddingLeft() + getPaddingRight();
            iMax = (iArr2[1] == -1 && iArr2[0] == -1 && iArr2[2] == -1 && iArr2[3] == -1) ? iMax9 : Math.max(iMax9, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[3], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
            iMax2 = i34;
            i30 = iCombineMeasuredStates2;
        } else {
            iMax2 = Math.max(i28, i29);
            if (z13 && mode != 1073741824) {
                for (int i40 = 0; i40 < virtualChildCount; i40++) {
                    View viewS4 = s(i40);
                    if (viewS4 != null && viewS4.getVisibility() != 8 && ((a) viewS4.getLayoutParams()).f1035a > 0.0f) {
                        viewS4.measure(View.MeasureSpec.makeMeasureSpec(iMax4, 1073741824), View.MeasureSpec.makeMeasureSpec(viewS4.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i6 = virtualChildCount;
            iMax = i32;
        }
        if (z12 || mode2 == 1073741824) {
            iMax2 = iMax;
        }
        setMeasuredDimension(iResolveSizeAndState | (i30 & (-16777216)), View.resolveSizeAndState(Math.max(iMax2 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i5, i30 << 16));
        if (z11) {
            k(i6, i4);
        }
    }

    int y(int i4) {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:136:0x0309 A[PHI: r10
  0x0309: PHI (r10v21 int) = (r10v19 int), (r10v22 int) binds: [B:135:0x0307, B:131:0x02fa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:148:0x034e  */
    /* JADX WARN: Code duplicated, block: B:154:0x035e  */
    void z(int i4, int i5) {
        int i6;
        int iCombineMeasuredStates;
        int iMax;
        int i7;
        int i8;
        int i9;
        boolean z4;
        boolean z5;
        int i10;
        int iMax2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        View view;
        int iMax3;
        boolean z6;
        int iMax4;
        this.f1025g = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i4);
        int mode2 = View.MeasureSpec.getMode(i5);
        int i19 = this.f1021c;
        boolean z7 = this.f1027i;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int iMax5 = 0;
        int i23 = 0;
        int iP = 0;
        boolean z8 = false;
        boolean z9 = false;
        float f4 = 0.0f;
        boolean z10 = true;
        while (true) {
            int i24 = 8;
            int i25 = iMax5;
            if (iP >= virtualChildCount) {
                int i26 = i20;
                int i27 = i22;
                int i28 = i23;
                int i29 = virtualChildCount;
                int i30 = mode2;
                int iMax6 = i21;
                if (this.f1025g > 0) {
                    i6 = i29;
                    if (t(i6)) {
                        this.f1025g += this.f1032n;
                    }
                } else {
                    i6 = i29;
                }
                if (z7 && (i30 == Integer.MIN_VALUE || i30 == 0)) {
                    this.f1025g = 0;
                    int iP2 = 0;
                    while (iP2 < i6) {
                        View viewS = s(iP2);
                        if (viewS == null) {
                            iMax2 = this.f1025g + y(iP2);
                        } else {
                            if (viewS.getVisibility() == i24) {
                                iP2 += p(viewS, iP2);
                            } else {
                                a aVar = (a) viewS.getLayoutParams();
                                int i31 = this.f1025g;
                                iMax2 = Math.max(i31, i31 + i27 + ((ViewGroup.MarginLayoutParams) aVar).topMargin + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin + r(viewS));
                            }
                            iP2++;
                            i24 = 8;
                        }
                        this.f1025g = iMax2;
                        iP2++;
                        i24 = 8;
                    }
                }
                int paddingTop = this.f1025g + getPaddingTop() + getPaddingBottom();
                this.f1025g = paddingTop;
                int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i5, 0);
                int i32 = (16777215 & iResolveSizeAndState) - this.f1025g;
                if (z8 || (i32 != 0 && f4 > 0.0f)) {
                    float f5 = this.f1026h;
                    if (f5 > 0.0f) {
                        f4 = f5;
                    }
                    this.f1025g = 0;
                    int i33 = i32;
                    int i34 = i28;
                    iCombineMeasuredStates = i26;
                    int i35 = 0;
                    while (i35 < i6) {
                        View viewS2 = s(i35);
                        if (viewS2.getVisibility() == 8) {
                            i7 = i33;
                        } else {
                            a aVar2 = (a) viewS2.getLayoutParams();
                            float f6 = aVar2.f1035a;
                            if (f6 > 0.0f) {
                                int measuredHeight = (int) ((i33 * f6) / f4);
                                float f7 = f4 - f6;
                                i7 = i33 - measuredHeight;
                                int childMeasureSpec = ViewGroup.getChildMeasureSpec(i4, getPaddingLeft() + getPaddingRight() + ((ViewGroup.MarginLayoutParams) aVar2).leftMargin + ((ViewGroup.MarginLayoutParams) aVar2).rightMargin, ((ViewGroup.MarginLayoutParams) aVar2).width);
                                if (((ViewGroup.MarginLayoutParams) aVar2).height == 0) {
                                    i10 = 1073741824;
                                    if (i30 == 1073741824) {
                                        if (measuredHeight <= 0) {
                                            measuredHeight = 0;
                                        }
                                    }
                                    viewS2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight, i10));
                                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewS2.getMeasuredState() & (-256));
                                    f4 = f7;
                                } else {
                                    i10 = 1073741824;
                                }
                                measuredHeight = viewS2.getMeasuredHeight() + measuredHeight;
                                if (measuredHeight < 0) {
                                    measuredHeight = 0;
                                }
                                viewS2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight, i10));
                                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewS2.getMeasuredState() & (-256));
                                f4 = f7;
                            } else {
                                i7 = i33;
                            }
                            int i36 = ((ViewGroup.MarginLayoutParams) aVar2).leftMargin + ((ViewGroup.MarginLayoutParams) aVar2).rightMargin;
                            int measuredWidth = viewS2.getMeasuredWidth() + i36;
                            iMax6 = Math.max(iMax6, measuredWidth);
                            float f8 = f4;
                            if (mode != 1073741824) {
                                i8 = iCombineMeasuredStates;
                                i9 = -1;
                                z4 = ((ViewGroup.MarginLayoutParams) aVar2).width == -1;
                                if (!z4) {
                                    i36 = measuredWidth;
                                }
                                int iMax7 = Math.max(i34, i36);
                                if (z10 || ((ViewGroup.MarginLayoutParams) aVar2).width != i9) {
                                    z5 = false;
                                } else {
                                    z5 = true;
                                }
                                int i37 = this.f1025g;
                                this.f1025g = Math.max(i37, viewS2.getMeasuredHeight() + i37 + ((ViewGroup.MarginLayoutParams) aVar2).topMargin + ((ViewGroup.MarginLayoutParams) aVar2).bottomMargin + r(viewS2));
                                z10 = z5;
                                iCombineMeasuredStates = i8;
                                i34 = iMax7;
                                f4 = f8;
                            } else {
                                i8 = iCombineMeasuredStates;
                                i9 = -1;
                            }
                            if (!z4) {
                                i36 = measuredWidth;
                            }
                            int iMax8 = Math.max(i34, i36);
                            if (z10) {
                                z5 = false;
                            } else {
                                z5 = false;
                            }
                            int i38 = this.f1025g;
                            this.f1025g = Math.max(i38, viewS2.getMeasuredHeight() + i38 + ((ViewGroup.MarginLayoutParams) aVar2).topMargin + ((ViewGroup.MarginLayoutParams) aVar2).bottomMargin + r(viewS2));
                            z10 = z5;
                            iCombineMeasuredStates = i8;
                            i34 = iMax8;
                            f4 = f8;
                        }
                        i35++;
                        i33 = i7;
                    }
                    this.f1025g += getPaddingTop() + getPaddingBottom();
                    iMax = i34;
                } else {
                    iMax = Math.max(i28, i25);
                    if (z7 && i30 != 1073741824) {
                        for (int i39 = 0; i39 < i6; i39++) {
                            View viewS3 = s(i39);
                            if (viewS3 != null && viewS3.getVisibility() != 8 && ((a) viewS3.getLayoutParams()).f1035a > 0.0f) {
                                viewS3.measure(View.MeasureSpec.makeMeasureSpec(viewS3.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i27, 1073741824));
                            }
                        }
                    }
                    iCombineMeasuredStates = i26;
                }
                if (z10 || mode == 1073741824) {
                    iMax = iMax6;
                }
                setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i4, iCombineMeasuredStates), iResolveSizeAndState);
                if (z9) {
                    l(i6, i5);
                    return;
                }
                return;
            }
            View viewS4 = s(iP);
            if (viewS4 == null) {
                this.f1025g += y(iP);
                i14 = virtualChildCount;
                i15 = mode2;
                iMax5 = i25;
            } else {
                int i40 = i20;
                if (viewS4.getVisibility() == 8) {
                    iP += p(viewS4, iP);
                    i14 = virtualChildCount;
                    iMax5 = i25;
                    i20 = i40;
                    i15 = mode2;
                } else {
                    if (t(iP)) {
                        this.f1025g += this.f1032n;
                    }
                    a aVar3 = (a) viewS4.getLayoutParams();
                    float f9 = aVar3.f1035a;
                    float f10 = f4 + f9;
                    if (mode2 == 1073741824 && ((ViewGroup.MarginLayoutParams) aVar3).height == 0 && f9 > 0.0f) {
                        int i41 = this.f1025g;
                        this.f1025g = Math.max(i41, ((ViewGroup.MarginLayoutParams) aVar3).topMargin + i41 + ((ViewGroup.MarginLayoutParams) aVar3).bottomMargin);
                        iMax3 = i22;
                        view = viewS4;
                        i17 = i23;
                        z8 = true;
                        i12 = i40;
                        i13 = i21;
                        i14 = virtualChildCount;
                        i15 = mode2;
                        i16 = i25;
                        i18 = iP;
                    } else {
                        int i42 = i21;
                        if (((ViewGroup.MarginLayoutParams) aVar3).height != 0 || f9 <= 0.0f) {
                            i11 = RecyclerView.UNDEFINED_DURATION;
                        } else {
                            ((ViewGroup.MarginLayoutParams) aVar3).height = -2;
                            i11 = 0;
                        }
                        i12 = i40;
                        int i43 = i11;
                        i13 = i42;
                        int i44 = i22;
                        i14 = virtualChildCount;
                        i15 = mode2;
                        i16 = i25;
                        i17 = i23;
                        i18 = iP;
                        w(viewS4, iP, i4, 0, i5, f10 == 0.0f ? this.f1025g : 0);
                        if (i43 != Integer.MIN_VALUE) {
                            ((ViewGroup.MarginLayoutParams) aVar3).height = i43;
                        }
                        int measuredHeight2 = viewS4.getMeasuredHeight();
                        int i45 = this.f1025g;
                        view = viewS4;
                        this.f1025g = Math.max(i45, i45 + measuredHeight2 + ((ViewGroup.MarginLayoutParams) aVar3).topMargin + ((ViewGroup.MarginLayoutParams) aVar3).bottomMargin + r(view));
                        iMax3 = z7 ? Math.max(measuredHeight2, i44) : i44;
                    }
                    if (i19 >= 0 && i19 == i18 + 1) {
                        this.f1022d = this.f1025g;
                    }
                    if (i18 < i19 && aVar3.f1035a > 0.0f) {
                        throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                    }
                    if (mode == 1073741824 || ((ViewGroup.MarginLayoutParams) aVar3).width != -1) {
                        z6 = false;
                    } else {
                        z6 = true;
                        z9 = true;
                    }
                    int i46 = ((ViewGroup.MarginLayoutParams) aVar3).leftMargin + ((ViewGroup.MarginLayoutParams) aVar3).rightMargin;
                    int measuredWidth2 = view.getMeasuredWidth() + i46;
                    int iMax9 = Math.max(i13, measuredWidth2);
                    int iCombineMeasuredStates2 = View.combineMeasuredStates(i12, view.getMeasuredState());
                    z10 = z10 && ((ViewGroup.MarginLayoutParams) aVar3).width == -1;
                    if (aVar3.f1035a > 0.0f) {
                        if (!z6) {
                            i46 = measuredWidth2;
                        }
                        iMax5 = Math.max(i16, i46);
                        iMax4 = i17;
                    } else {
                        if (!z6) {
                            i46 = measuredWidth2;
                        }
                        iMax4 = Math.max(i17, i46);
                        iMax5 = i16;
                    }
                    int iP3 = p(view, i18) + i18;
                    i22 = iMax3;
                    f4 = f10;
                    i23 = iMax4;
                    i20 = iCombineMeasuredStates2;
                    iP = iP3;
                    i21 = iMax9;
                }
            }
            iP++;
            mode2 = i15;
            virtualChildCount = i14;
        }
    }
}
