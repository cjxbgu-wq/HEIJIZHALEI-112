package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class d extends RecyclerView.n implements RecyclerView.s {
    private static final int[] D = {R.attr.state_pressed};
    private static final int[] E = new int[0];
    int A;
    private final Runnable B;
    private final RecyclerView.t C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final StateListDrawable f2011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Drawable f2012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f2013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f2014f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final StateListDrawable f2015g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Drawable f2016h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f2017i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f2018j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f2019k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f2020l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f2021m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f2022n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f2023o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f2024p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private RecyclerView f2027s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final ValueAnimator f2034z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f2025q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f2026r = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f2028t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f2029u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f2030v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f2031w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int[] f2032x = new int[2];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int[] f2033y = new int[2];

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.q(500);
        }
    }

    class b extends RecyclerView.t {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void b(RecyclerView recyclerView, int i4, int i5) {
            d.this.B(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    private class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f2037a = false;

        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f2037a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f2037a) {
                this.f2037a = false;
                return;
            }
            if (((Float) d.this.f2034z.getAnimatedValue()).floatValue() == 0.0f) {
                d dVar = d.this;
                dVar.A = 0;
                dVar.y(0);
            } else {
                d dVar2 = d.this;
                dVar2.A = 2;
                dVar2.v();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.d$d, reason: collision with other inner class name */
    private class C0018d implements ValueAnimator.AnimatorUpdateListener {
        C0018d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            d.this.f2011c.setAlpha(iFloatValue);
            d.this.f2012d.setAlpha(iFloatValue);
            d.this.v();
        }
    }

    d(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i4, int i5, int i6) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f2034z = valueAnimatorOfFloat;
        this.A = 0;
        this.B = new a();
        this.C = new b();
        this.f2011c = stateListDrawable;
        this.f2012d = drawable;
        this.f2015g = stateListDrawable2;
        this.f2016h = drawable2;
        this.f2013e = Math.max(i4, stateListDrawable.getIntrinsicWidth());
        this.f2014f = Math.max(i4, drawable.getIntrinsicWidth());
        this.f2017i = Math.max(i4, stateListDrawable2.getIntrinsicWidth());
        this.f2018j = Math.max(i4, drawable2.getIntrinsicWidth());
        this.f2009a = i5;
        this.f2010b = i6;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new c());
        valueAnimatorOfFloat.addUpdateListener(new C0018d());
        j(recyclerView);
    }

    private void C(float f4) {
        int[] iArrP = p();
        float fMax = Math.max(iArrP[0], Math.min(iArrP[1], f4));
        if (Math.abs(this.f2020l - fMax) < 2.0f) {
            return;
        }
        int iX = x(this.f2021m, fMax, iArrP, this.f2027s.computeVerticalScrollRange(), this.f2027s.computeVerticalScrollOffset(), this.f2026r);
        if (iX != 0) {
            this.f2027s.scrollBy(0, iX);
        }
        this.f2021m = fMax;
    }

    private void k() {
        this.f2027s.removeCallbacks(this.B);
    }

    private void l() {
        this.f2027s.removeItemDecoration(this);
        this.f2027s.removeOnItemTouchListener(this);
        this.f2027s.removeOnScrollListener(this.C);
        k();
    }

    private void m(Canvas canvas) {
        int i4 = this.f2026r;
        int i5 = this.f2017i;
        int i6 = i4 - i5;
        int i7 = this.f2023o;
        int i8 = this.f2022n;
        int i9 = i7 - (i8 / 2);
        this.f2015g.setBounds(0, 0, i8, i5);
        this.f2016h.setBounds(0, 0, this.f2025q, this.f2018j);
        canvas.translate(0.0f, i6);
        this.f2016h.draw(canvas);
        canvas.translate(i9, 0.0f);
        this.f2015g.draw(canvas);
        canvas.translate(-i9, -i6);
    }

    private void n(Canvas canvas) {
        int i4 = this.f2025q;
        int i5 = this.f2013e;
        int i6 = i4 - i5;
        int i7 = this.f2020l;
        int i8 = this.f2019k;
        int i9 = i7 - (i8 / 2);
        this.f2011c.setBounds(0, 0, i5, i8);
        this.f2012d.setBounds(0, 0, this.f2014f, this.f2026r);
        if (s()) {
            this.f2012d.draw(canvas);
            canvas.translate(this.f2013e, i9);
            canvas.scale(-1.0f, 1.0f);
            this.f2011c.draw(canvas);
            canvas.scale(1.0f, 1.0f);
            i6 = this.f2013e;
        } else {
            canvas.translate(i6, 0.0f);
            this.f2012d.draw(canvas);
            canvas.translate(0.0f, i9);
            this.f2011c.draw(canvas);
        }
        canvas.translate(-i6, -i9);
    }

    private int[] o() {
        int[] iArr = this.f2033y;
        int i4 = this.f2010b;
        iArr[0] = i4;
        iArr[1] = this.f2025q - i4;
        return iArr;
    }

    private int[] p() {
        int[] iArr = this.f2032x;
        int i4 = this.f2010b;
        iArr[0] = i4;
        iArr[1] = this.f2026r - i4;
        return iArr;
    }

    private void r(float f4) {
        int[] iArrO = o();
        float fMax = Math.max(iArrO[0], Math.min(iArrO[1], f4));
        if (Math.abs(this.f2023o - fMax) < 2.0f) {
            return;
        }
        int iX = x(this.f2024p, fMax, iArrO, this.f2027s.computeHorizontalScrollRange(), this.f2027s.computeHorizontalScrollOffset(), this.f2025q);
        if (iX != 0) {
            this.f2027s.scrollBy(iX, 0);
        }
        this.f2024p = fMax;
    }

    private boolean s() {
        return y.p.t(this.f2027s) == 1;
    }

    private void w(int i4) {
        k();
        this.f2027s.postDelayed(this.B, i4);
    }

    private int x(float f4, float f5, int[] iArr, int i4, int i5, int i6) {
        int i7 = iArr[1] - iArr[0];
        if (i7 == 0) {
            return 0;
        }
        int i8 = i4 - i6;
        int i9 = (int) (((f5 - f4) / i7) * i8);
        int i10 = i5 + i9;
        if (i10 >= i8 || i10 < 0) {
            return 0;
        }
        return i9;
    }

    private void z() {
        this.f2027s.addItemDecoration(this);
        this.f2027s.addOnItemTouchListener(this);
        this.f2027s.addOnScrollListener(this.C);
    }

    public void A() {
        int i4 = this.A;
        if (i4 != 0) {
            if (i4 != 3) {
                return;
            } else {
                this.f2034z.cancel();
            }
        }
        this.A = 1;
        ValueAnimator valueAnimator = this.f2034z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f2034z.setDuration(500L);
        this.f2034z.setStartDelay(0L);
        this.f2034z.start();
    }

    void B(int i4, int i5) {
        int iComputeVerticalScrollRange = this.f2027s.computeVerticalScrollRange();
        int i6 = this.f2026r;
        this.f2028t = iComputeVerticalScrollRange - i6 > 0 && i6 >= this.f2009a;
        int iComputeHorizontalScrollRange = this.f2027s.computeHorizontalScrollRange();
        int i7 = this.f2025q;
        boolean z4 = iComputeHorizontalScrollRange - i7 > 0 && i7 >= this.f2009a;
        this.f2029u = z4;
        boolean z5 = this.f2028t;
        if (!z5 && !z4) {
            if (this.f2030v != 0) {
                y(0);
                return;
            }
            return;
        }
        if (z5) {
            float f4 = i6;
            this.f2020l = (int) ((f4 * (i5 + (f4 / 2.0f))) / iComputeVerticalScrollRange);
            this.f2019k = Math.min(i6, (i6 * i6) / iComputeVerticalScrollRange);
        }
        if (this.f2029u) {
            float f5 = i7;
            this.f2023o = (int) ((f5 * (i4 + (f5 / 2.0f))) / iComputeHorizontalScrollRange);
            this.f2022n = Math.min(i7, (i7 * i7) / iComputeHorizontalScrollRange);
        }
        int i8 = this.f2030v;
        if (i8 == 0 || i8 == 1) {
            y(1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public boolean a(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i4 = this.f2030v;
        if (i4 == 1) {
            boolean zU = u(motionEvent.getX(), motionEvent.getY());
            boolean zT = t(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() != 0) {
                return false;
            }
            if (!zU && !zT) {
                return false;
            }
            if (zT) {
                this.f2031w = 1;
                this.f2024p = (int) motionEvent.getX();
            } else if (zU) {
                this.f2031w = 2;
                this.f2021m = (int) motionEvent.getY();
            }
            y(2);
        } else if (i4 != 2) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public void b(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f2030v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zU = u(motionEvent.getX(), motionEvent.getY());
            boolean zT = t(motionEvent.getX(), motionEvent.getY());
            if (zU || zT) {
                if (zT) {
                    this.f2031w = 1;
                    this.f2024p = (int) motionEvent.getX();
                } else if (zU) {
                    this.f2031w = 2;
                    this.f2021m = (int) motionEvent.getY();
                }
                y(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f2030v == 2) {
            this.f2021m = 0.0f;
            this.f2024p = 0.0f;
            y(1);
            this.f2031w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f2030v == 2) {
            A();
            if (this.f2031w == 1) {
                r(motionEvent.getX());
            }
            if (this.f2031w == 2) {
                C(motionEvent.getY());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public void c(boolean z4) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void i(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
        if (this.f2025q != this.f2027s.getWidth() || this.f2026r != this.f2027s.getHeight()) {
            this.f2025q = this.f2027s.getWidth();
            this.f2026r = this.f2027s.getHeight();
            y(0);
        } else if (this.A != 0) {
            if (this.f2028t) {
                n(canvas);
            }
            if (this.f2029u) {
                m(canvas);
            }
        }
    }

    public void j(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f2027s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            l();
        }
        this.f2027s = recyclerView;
        if (recyclerView != null) {
            z();
        }
    }

    void q(int i4) {
        int i5 = this.A;
        if (i5 == 1) {
            this.f2034z.cancel();
        } else if (i5 != 2) {
            return;
        }
        this.A = 3;
        ValueAnimator valueAnimator = this.f2034z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f2034z.setDuration(i4);
        this.f2034z.start();
    }

    boolean t(float f4, float f5) {
        if (f5 >= this.f2026r - this.f2017i) {
            int i4 = this.f2023o;
            int i5 = this.f2022n;
            if (f4 >= i4 - (i5 / 2) && f4 <= i4 + (i5 / 2)) {
                return true;
            }
        }
        return false;
    }

    boolean u(float f4, float f5) {
        if (!s() ? f4 >= this.f2025q - this.f2013e : f4 <= this.f2013e / 2) {
            int i4 = this.f2020l;
            int i5 = this.f2019k;
            if (f5 >= i4 - (i5 / 2) && f5 <= i4 + (i5 / 2)) {
                return true;
            }
        }
        return false;
    }

    void v() {
        this.f2027s.invalidate();
    }

    void y(int i4) {
        int i5;
        if (i4 == 2 && this.f2030v != 2) {
            this.f2011c.setState(D);
            k();
        }
        if (i4 == 0) {
            v();
        } else {
            A();
        }
        if (this.f2030v != 2 || i4 == 2) {
            i5 = i4 == 1 ? 1500 : 1200;
            this.f2030v = i4;
        }
        this.f2011c.setState(E);
        w(i5);
        this.f2030v = i4;
    }
}
