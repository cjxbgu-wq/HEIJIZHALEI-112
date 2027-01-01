package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class f0 extends ListView {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f984d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f985e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f986f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f987g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Field f988h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f989i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f990j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f991k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f992l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private y.t f993m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private androidx.core.widget.f f994n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    b f995o;

    private static class a extends d.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f996c;

        a(Drawable drawable) {
            super(drawable);
            this.f996c = true;
        }

        void c(boolean z4) {
            this.f996c = z4;
        }

        @Override // d.a, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.f996c) {
                super.draw(canvas);
            }
        }

        @Override // d.a, android.graphics.drawable.Drawable
        public void setHotspot(float f4, float f5) {
            if (this.f996c) {
                super.setHotspot(f4, f5);
            }
        }

        @Override // d.a, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i4, int i5, int i6, int i7) {
            if (this.f996c) {
                super.setHotspotBounds(i4, i5, i6, i7);
            }
        }

        @Override // d.a, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.f996c) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // d.a, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z4, boolean z5) {
            if (this.f996c) {
                return super.setVisible(z4, z5);
            }
            return false;
        }
    }

    private class b implements Runnable {
        b() {
        }

        public void a() {
            f0 f0Var = f0.this;
            f0Var.f995o = null;
            f0Var.removeCallbacks(this);
        }

        public void b() {
            f0.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            f0 f0Var = f0.this;
            f0Var.f995o = null;
            f0Var.drawableStateChanged();
        }
    }

    f0(Context context, boolean z4) {
        super(context, null, a.a.f25z);
        this.f982b = new Rect();
        this.f983c = 0;
        this.f984d = 0;
        this.f985e = 0;
        this.f986f = 0;
        this.f991k = z4;
        setCacheColorHint(0);
        try {
            Field declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            this.f988h = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e4) {
            e4.printStackTrace();
        }
    }

    private void a() {
        this.f992l = false;
        setPressed(false);
        drawableStateChanged();
        View childAt = getChildAt(this.f987g - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
        y.t tVar = this.f993m;
        if (tVar != null) {
            tVar.b();
            this.f993m = null;
        }
    }

    private void b(View view, int i4) {
        performItemClick(view, i4, getItemIdAtPosition(i4));
    }

    private void c(Canvas canvas) {
        Drawable selector;
        if (this.f982b.isEmpty() || (selector = getSelector()) == null) {
            return;
        }
        selector.setBounds(this.f982b);
        selector.draw(canvas);
    }

    private void f(int i4, View view) {
        Rect rect = this.f982b;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.f983c;
        rect.top -= this.f984d;
        rect.right += this.f985e;
        rect.bottom += this.f986f;
        try {
            boolean z4 = this.f988h.getBoolean(this);
            if (view.isEnabled() != z4) {
                this.f988h.set(this, Boolean.valueOf(!z4));
                if (i4 != -1) {
                    refreshDrawableState();
                }
            }
        } catch (IllegalAccessException e4) {
            e4.printStackTrace();
        }
    }

    private void g(int i4, View view) {
        Drawable selector = getSelector();
        boolean z4 = (selector == null || i4 == -1) ? false : true;
        if (z4) {
            selector.setVisible(false, false);
        }
        f(i4, view);
        if (z4) {
            Rect rect = this.f982b;
            float fExactCenterX = rect.exactCenterX();
            float fExactCenterY = rect.exactCenterY();
            selector.setVisible(getVisibility() == 0, false);
            r.a.f(selector, fExactCenterX, fExactCenterY);
        }
    }

    private void h(int i4, View view, float f4, float f5) {
        g(i4, view);
        Drawable selector = getSelector();
        if (selector == null || i4 == -1) {
            return;
        }
        r.a.f(selector, f4, f5);
    }

    private void i(View view, int i4, float f4, float f5) {
        View childAt;
        this.f992l = true;
        drawableHotspotChanged(f4, f5);
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i5 = this.f987g;
        if (i5 != -1 && (childAt = getChildAt(i5 - getFirstVisiblePosition())) != null && childAt != view && childAt.isPressed()) {
            childAt.setPressed(false);
        }
        this.f987g = i4;
        view.drawableHotspotChanged(f4 - view.getLeft(), f5 - view.getTop());
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        h(i4, view, f4, f5);
        setSelectorEnabled(false);
        refreshDrawableState();
    }

    private boolean j() {
        return this.f992l;
    }

    private void k() {
        Drawable selector = getSelector();
        if (selector != null && j() && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    private void setSelectorEnabled(boolean z4) {
        a aVar = this.f989i;
        if (aVar != null) {
            aVar.c(z4);
        }
    }

    public int d(int i4, int i5, int i6, int i7, int i8) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        getListPaddingLeft();
        getListPaddingRight();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (adapter == null) {
            return measuredHeight;
        }
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        View view = null;
        while (i9 < count) {
            int itemViewType = adapter.getItemViewType(i9);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            view = adapter.getView(i9, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i12 = layoutParams.height;
            view.measure(i4, i12 > 0 ? View.MeasureSpec.makeMeasureSpec(i12, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i9 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i7) {
                return (i8 < 0 || i9 <= i8 || i11 <= 0 || measuredHeight == i7) ? i7 : i11;
            }
            if (i8 >= 0 && i9 >= i8) {
                i11 = measuredHeight;
            }
            i9++;
        }
        return measuredHeight;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        c(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f995o != null) {
            return;
        }
        super.drawableStateChanged();
        setSelectorEnabled(true);
        k();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0056  */
    /* JADX WARN: Code duplicated, block: B:25:0x005b  */
    /* JADX WARN: Code duplicated, block: B:27:0x005f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0073  */
    /* JADX WARN: Code duplicated, block: B:31:0x0077  */
    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    public boolean e(MotionEvent motionEvent, int i4) {
        boolean z4;
        boolean z5;
        androidx.core.widget.f fVar;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            z4 = false;
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    z5 = false;
                    z4 = true;
                } else {
                    z5 = false;
                    z4 = false;
                }
                if (z4 || z5) {
                    a();
                }
                if (z4) {
                    if (this.f994n == null) {
                        this.f994n = new androidx.core.widget.f(this);
                    }
                    this.f994n.m(true);
                    this.f994n.onTouch(this, motionEvent);
                } else {
                    fVar = this.f994n;
                    if (fVar != null) {
                        fVar.m(false);
                    }
                }
                return z4;
            }
            z4 = true;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i4);
        if (iFindPointerIndex < 0) {
            z5 = false;
            z4 = false;
        } else {
            int x4 = (int) motionEvent.getX(iFindPointerIndex);
            int y4 = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x4, y4);
            if (iPointToPosition == -1) {
                z5 = true;
            } else {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                i(childAt, iPointToPosition, x4, y4);
                if (actionMasked == 1) {
                    b(childAt, iPointToPosition);
                }
                z5 = false;
                z4 = true;
            }
        }
        if (z4) {
            a();
        } else {
            a();
        }
        if (z4) {
            if (this.f994n == null) {
                this.f994n = new androidx.core.widget.f(this);
            }
            this.f994n.m(true);
            this.f994n.onTouch(this, motionEvent);
        } else {
            fVar = this.f994n;
            if (fVar != null) {
                fVar.m(false);
            }
        }
        return z4;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.f991k || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.f991k || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.f991k || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.f991k && this.f990j) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f995o = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        if (Build.VERSION.SDK_INT < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f995o == null) {
            b bVar = new b();
            this.f995o = bVar;
            bVar.b();
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                }
                k();
            }
        } else {
            setSelection(-1);
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f987g = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        b bVar = this.f995o;
        if (bVar != null) {
            bVar.a();
        }
        return super.onTouchEvent(motionEvent);
    }

    void setListSelectionHidden(boolean z4) {
        this.f990j = z4;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        a aVar = drawable != null ? new a(drawable) : null;
        this.f989i = aVar;
        super.setSelector(aVar);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f983c = rect.left;
        this.f984d = rect.top;
        this.f985e = rect.right;
        this.f986f = rect.bottom;
    }
}
