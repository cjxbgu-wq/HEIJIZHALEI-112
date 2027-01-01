package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import y.p;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
abstract class a<V extends View> extends c<V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Runnable f2707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    OverScroller f2708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2709f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2710g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2711h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f2712i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private VelocityTracker f2713j;

    /* JADX INFO: renamed from: com.google.android.material.appbar.a$a, reason: collision with other inner class name */
    private class RunnableC0025a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CoordinatorLayout f2714b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final V f2715c;

        RunnableC0025a(CoordinatorLayout coordinatorLayout, V v4) {
            this.f2714b = coordinatorLayout;
            this.f2715c = v4;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f2715c == null || (overScroller = a.this.f2708e) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                a.this.N(this.f2714b, this.f2715c);
                return;
            }
            a aVar = a.this;
            aVar.P(this.f2714b, this.f2715c, aVar.f2708e.getCurrY());
            p.T(this.f2715c, this);
        }
    }

    public a() {
        this.f2710g = -1;
        this.f2712i = -1;
    }

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2710g = -1;
        this.f2712i = -1;
    }

    private void I() {
        if (this.f2713j == null) {
            this.f2713j = VelocityTracker.obtain();
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0085  */
    /* JADX WARN: Code duplicated, block: B:30:0x008f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0096 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:37:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, V v4, MotionEvent motionEvent) {
        boolean z4;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            VelocityTracker velocityTracker3 = this.f2713j;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
                this.f2713j.computeCurrentVelocity(1000);
                J(coordinatorLayout, v4, -L(v4), 0, this.f2713j.getYVelocity(this.f2710g));
                z4 = true;
            }
            this.f2709f = false;
            this.f2710g = -1;
            velocityTracker = this.f2713j;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f2713j = null;
            }
            velocityTracker2 = this.f2713j;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            if (this.f2709f) {
                return true;
            }
        }
        if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f2710g);
            if (iFindPointerIndex == -1) {
                return false;
            }
            int y4 = (int) motionEvent.getY(iFindPointerIndex);
            int i4 = this.f2711h - y4;
            this.f2711h = y4;
            O(coordinatorLayout, v4, i4, K(v4), 0);
        } else if (actionMasked != 3) {
            if (actionMasked == 6) {
                int i5 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                this.f2710g = motionEvent.getPointerId(i5);
                this.f2711h = (int) (motionEvent.getY(i5) + 0.5f);
            }
        }
        z4 = false;
        velocityTracker2 = this.f2713j;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return !this.f2709f || z4;
        z4 = false;
        this.f2709f = false;
        this.f2710g = -1;
        velocityTracker = this.f2713j;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f2713j = null;
        }
        velocityTracker2 = this.f2713j;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.f2709f) {
            return true;
        }
    }

    boolean H(V v4) {
        return false;
    }

    final boolean J(CoordinatorLayout coordinatorLayout, V v4, int i4, int i5, float f4) {
        Runnable runnable = this.f2707d;
        if (runnable != null) {
            v4.removeCallbacks(runnable);
            this.f2707d = null;
        }
        if (this.f2708e == null) {
            this.f2708e = new OverScroller(v4.getContext());
        }
        this.f2708e.fling(0, E(), 0, Math.round(f4), 0, 0, i4, i5);
        if (!this.f2708e.computeScrollOffset()) {
            N(coordinatorLayout, v4);
            return false;
        }
        RunnableC0025a runnableC0025a = new RunnableC0025a(coordinatorLayout, v4);
        this.f2707d = runnableC0025a;
        p.T(v4, runnableC0025a);
        return true;
    }

    int K(V v4) {
        return -v4.getHeight();
    }

    int L(V v4) {
        return v4.getHeight();
    }

    int M() {
        return E();
    }

    void N(CoordinatorLayout coordinatorLayout, V v4) {
    }

    final int O(CoordinatorLayout coordinatorLayout, V v4, int i4, int i5, int i6) {
        return Q(coordinatorLayout, v4, M() - i4, i5, i6);
    }

    int P(CoordinatorLayout coordinatorLayout, V v4, int i4) {
        return Q(coordinatorLayout, v4, i4, RecyclerView.UNDEFINED_DURATION, Integer.MAX_VALUE);
    }

    int Q(CoordinatorLayout coordinatorLayout, V v4, int i4, int i5, int i6) {
        int iB;
        int iE = E();
        if (i5 == 0 || iE < i5 || iE > i6 || iE == (iB = t.a.b(i4, i5, i6))) {
            return 0;
        }
        G(iB);
        return iE - iB;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, V v4, MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.f2712i < 0) {
            this.f2712i = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f2709f) {
            int i4 = this.f2710g;
            if (i4 == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i4)) == -1) {
                return false;
            }
            int y4 = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y4 - this.f2711h) > this.f2712i) {
                this.f2711h = y4;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f2710g = -1;
            int x4 = (int) motionEvent.getX();
            int y5 = (int) motionEvent.getY();
            boolean z4 = H(v4) && coordinatorLayout.C(v4, x4, y5);
            this.f2709f = z4;
            if (z4) {
                this.f2711h = y5;
                this.f2710g = motionEvent.getPointerId(0);
                I();
                OverScroller overScroller = this.f2708e;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f2708e.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f2713j;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }
}
