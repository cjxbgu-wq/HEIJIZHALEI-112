package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Drawable f736f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Drawable f737g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    Drawable f738h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f739i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f740j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f741k;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        y.p.d0(this, new b(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.j.f133a);
        this.f736f = typedArrayObtainStyledAttributes.getDrawable(a.j.f138b);
        this.f737g = typedArrayObtainStyledAttributes.getDrawable(a.j.f148d);
        this.f741k = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.j.f178j, -1);
        boolean z4 = true;
        if (getId() == a.f.H) {
            this.f739i = true;
            this.f738h = typedArrayObtainStyledAttributes.getDrawable(a.j.f143c);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f739i ? this.f736f != null || this.f737g != null : this.f738h != null) {
            z4 = false;
        }
        setWillNotDraw(z4);
    }

    private int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    private boolean b(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f736f;
        if (drawable != null && drawable.isStateful()) {
            this.f736f.setState(getDrawableState());
        }
        Drawable drawable2 = this.f737g;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f737g.setState(getDrawableState());
        }
        Drawable drawable3 = this.f738h;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f738h.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f733c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f736f;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f737g;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f738h;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f734d = findViewById(a.f.f72a);
        this.f735e = findViewById(a.f.f77f);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f732b || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004b A[PHI: r0
  0x004b: PHI (r0v9 boolean) = (r0v1 boolean), (r0v1 boolean), (r0v0 boolean) binds: [B:32:0x00a6, B:34:0x00aa, B:15:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        Drawable drawable;
        Drawable drawable2;
        int left;
        int top;
        int right;
        View view;
        super.onLayout(z4, i4, i5, i6, i7);
        View view2 = this.f733c;
        boolean z5 = true;
        boolean z6 = false;
        boolean z7 = (view2 == null || view2.getVisibility() == 8) ? false : true;
        if (view2 != null && view2.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view2.getLayoutParams();
            int measuredHeight2 = measuredHeight - view2.getMeasuredHeight();
            int i8 = layoutParams.bottomMargin;
            view2.layout(i4, measuredHeight2 - i8, i6, measuredHeight - i8);
        }
        if (this.f739i) {
            Drawable drawable3 = this.f738h;
            if (drawable3 != null) {
                drawable3.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z5 = z6;
            }
        } else {
            if (this.f736f != null) {
                if (this.f734d.getVisibility() == 0) {
                    drawable2 = this.f736f;
                    left = this.f734d.getLeft();
                    top = this.f734d.getTop();
                    right = this.f734d.getRight();
                    view = this.f734d;
                } else {
                    View view3 = this.f735e;
                    if (view3 == null || view3.getVisibility() != 0) {
                        this.f736f.setBounds(0, 0, 0, 0);
                    } else {
                        drawable2 = this.f736f;
                        left = this.f735e.getLeft();
                        top = this.f735e.getTop();
                        right = this.f735e.getRight();
                        view = this.f735e;
                    }
                    z6 = true;
                }
                drawable2.setBounds(left, top, right, view.getBottom());
                z6 = true;
            }
            this.f740j = z7;
            if (!z7 || (drawable = this.f737g) == null) {
                z5 = z6;
            } else {
                drawable.setBounds(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            }
        }
        if (z5) {
            invalidate();
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:28:0x0060  */
    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i4, int i5) {
        int iA;
        View view;
        int size;
        int i6;
        if (this.f734d == null && View.MeasureSpec.getMode(i5) == Integer.MIN_VALUE && (i6 = this.f741k) >= 0) {
            i5 = View.MeasureSpec.makeMeasureSpec(Math.min(i6, View.MeasureSpec.getSize(i5)), RecyclerView.UNDEFINED_DURATION);
        }
        super.onMeasure(i4, i5);
        if (this.f734d == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i5);
        View view2 = this.f733c;
        if (view2 == null || view2.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        if (b(this.f734d)) {
            if (b(this.f735e)) {
                iA = 0;
            } else {
                view = this.f735e;
            }
            if (mode == Integer.MIN_VALUE) {
                size = View.MeasureSpec.getSize(i5);
            } else {
                size = Integer.MAX_VALUE;
            }
            setMeasuredDimension(getMeasuredWidth(), Math.min(iA + a(this.f733c), size));
        }
        view = this.f734d;
        iA = a(view);
        if (mode == Integer.MIN_VALUE) {
            size = View.MeasureSpec.getSize(i5);
        } else {
            size = Integer.MAX_VALUE;
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min(iA + a(this.f733c), size));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f736f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f736f);
        }
        this.f736f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f734d;
            if (view != null) {
                this.f736f.setBounds(view.getLeft(), this.f734d.getTop(), this.f734d.getRight(), this.f734d.getBottom());
            }
        }
        boolean z4 = true;
        if (!this.f739i ? this.f736f != null || this.f737g != null : this.f738h != null) {
            z4 = false;
        }
        setWillNotDraw(z4);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f738h;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f738h);
        }
        this.f738h = drawable;
        boolean z4 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f739i && (drawable2 = this.f738h) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f739i ? !(this.f736f != null || this.f737g != null) : this.f738h == null) {
            z4 = true;
        }
        setWillNotDraw(z4);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f737g;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f737g);
        }
        this.f737g = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f740j && (drawable2 = this.f737g) != null) {
                drawable2.setBounds(this.f733c.getLeft(), this.f733c.getTop(), this.f733c.getRight(), this.f733c.getBottom());
            }
        }
        boolean z4 = true;
        if (!this.f739i ? this.f736f != null || this.f737g != null : this.f738h != null) {
            z4 = false;
        }
        setWillNotDraw(z4);
        invalidate();
        invalidateOutline();
    }

    public void setTabContainer(p0 p0Var) {
        View view = this.f733c;
        if (view != null) {
            removeView(view);
        }
        this.f733c = p0Var;
        if (p0Var != null) {
            addView(p0Var);
            ViewGroup.LayoutParams layoutParams = p0Var.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            p0Var.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z4) {
        this.f732b = z4;
        setDescendantFocusability(z4 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i4) {
        super.setVisibility(i4);
        boolean z4 = i4 == 0;
        Drawable drawable = this.f736f;
        if (drawable != null) {
            drawable.setVisible(z4, false);
        }
        Drawable drawable2 = this.f737g;
        if (drawable2 != null) {
            drawable2.setVisible(z4, false);
        }
        Drawable drawable3 = this.f738h;
        if (drawable3 != null) {
            drawable3.setVisible(z4, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i4) {
        if (i4 != 0) {
            return super.startActionModeForChild(view, callback, i4);
        }
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return (drawable == this.f736f && !this.f739i) || (drawable == this.f737g && this.f740j) || ((drawable == this.f738h && this.f739i) || super.verifyDrawable(drawable));
    }
}
