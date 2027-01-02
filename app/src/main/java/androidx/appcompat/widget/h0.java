package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public abstract class h0 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f1003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final View f1006e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Runnable f1007f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Runnable f1008g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1009h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1010i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f1011j = new int[2];

    private class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = h0.this.f1006e.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h0.this.e();
        }
    }

    public h0(View view) {
        this.f1006e = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f1003b = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f1004c = tapTimeout;
        this.f1005d = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    private void a() {
        Runnable runnable = this.f1008g;
        if (runnable != null) {
            this.f1006e.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f1007f;
        if (runnable2 != null) {
            this.f1006e.removeCallbacks(runnable2);
        }
    }

    private boolean f(MotionEvent motionEvent) {
        f0 f0Var;
        View view = this.f1006e;
        g.e eVarB = b();
        if (eVarB == null || !eVarB.b() || (f0Var = (f0) eVarB.k()) == null || !f0Var.isShown()) {
            return false;
        }
        MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
        i(view, motionEventObtainNoHistory);
        j(f0Var, motionEventObtainNoHistory);
        boolean zE = f0Var.e(motionEventObtainNoHistory, this.f1010i);
        motionEventObtainNoHistory.recycle();
        int actionMasked = motionEvent.getActionMasked();
        return zE && (actionMasked != 1 && actionMasked != 3);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003f  */
    private boolean g(MotionEvent motionEvent) {
        View view = this.f1006e;
        if (!view.isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1010i = motionEvent.getPointerId(0);
            if (this.f1007f == null) {
                this.f1007f = new a();
            }
            view.postDelayed(this.f1007f, this.f1004c);
            if (this.f1008g == null) {
                this.f1008g = new b();
            }
            view.postDelayed(this.f1008g, this.f1005d);
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f1010i);
            if (iFindPointerIndex >= 0 && !h(view, motionEvent.getX(iFindPointerIndex), motionEvent.getY(iFindPointerIndex), this.f1003b)) {
                a();
                view.getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }
        } else if (actionMasked == 3) {
            a();
        }
        return false;
    }

    private static boolean h(View view, float f4, float f5, float f6) {
        float f7 = -f6;
        return f4 >= f7 && f5 >= f7 && f4 < ((float) (view.getRight() - view.getLeft())) + f6 && f5 < ((float) (view.getBottom() - view.getTop())) + f6;
    }

    private boolean i(View view, MotionEvent motionEvent) {
        int[] iArr = this.f1011j;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(iArr[0], iArr[1]);
        return true;
    }

    private boolean j(View view, MotionEvent motionEvent) {
        int[] iArr = this.f1011j;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(-iArr[0], -iArr[1]);
        return true;
    }

    public abstract g.e b();

    protected abstract boolean c();

    protected boolean d() {
        g.e eVarB = b();
        if (eVarB == null || !eVarB.b()) {
            return true;
        }
        eVarB.dismiss();
        return true;
    }

    void e() {
        a();
        View view = this.f1006e;
        if (view.isEnabled() && !view.isLongClickable() && c()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            this.f1009h = true;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z4;
        boolean z5 = this.f1009h;
        if (z5) {
            z4 = f(motionEvent) || !d();
        } else {
            z4 = g(motionEvent) && c();
            if (z4) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f1006e.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f1009h = z4;
        return z4 || z5;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f1009h = false;
        this.f1010i = -1;
        Runnable runnable = this.f1007f;
        if (runnable != null) {
            this.f1006e.removeCallbacks(runnable);
        }
    }
}
