package o2;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class g extends d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f5374k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f5375l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f5376m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f5377n;

    public g(int i4) {
        this.f5376m = i4;
        if (i4 != 0 && i4 != 1) {
            throw new IllegalArgumentException("You cannot pass in directions other than horizontal or vertical");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(float f4, ValueAnimator valueAnimator) {
        p(((Float) valueAnimator.getAnimatedValue()).floatValue(), f4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(float f4, ValueAnimator valueAnimator) {
        p(f4, ((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x000f, code lost:
    
        if (r0 != 3) goto L56;
     */
    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            float f4 = 0.0f;
            if (action != 1) {
                if (action == 2) {
                    float rawX = motionEvent.getRawX() - h();
                    float rawY = motionEvent.getRawY() - g();
                    float f5 = rawX - this.f5374k;
                    float f6 = rawY - this.f5375l;
                    if (f5 < 0.0f) {
                        f5 = 0.0f;
                    }
                    p(f5, f6 >= 0.0f ? f6 : 0.0f);
                    if (!this.f5377n && j(this.f5374k, motionEvent.getX(), this.f5375l, motionEvent.getY())) {
                        this.f5377n = true;
                    }
                }
            }
            float rawX2 = motionEvent.getRawX() - h();
            float rawY2 = motionEvent.getRawY() - g();
            int i4 = this.f5376m;
            if (i4 == 0) {
                float f7 = rawX2 - this.f5374k;
                if (f7 < 0.0f) {
                    f7 = 0.0f;
                }
                int i5 = i();
                if (rawX2 >= i5 / 2.0f) {
                    float width = i5 - view.getWidth();
                    if (width >= 0.0f) {
                        f4 = width;
                    }
                }
                w(f7, f4, rawY2 - this.f5375l);
            } else if (i4 == 1) {
                float f8 = rawX2 - this.f5374k;
                float f9 = rawY2 - this.f5375l;
                if (f9 < 0.0f) {
                    f9 = 0.0f;
                }
                int iF = f();
                if (rawY2 >= iF / 2.0f) {
                    float height = iF - view.getHeight();
                    if (height >= 0.0f) {
                        f4 = height;
                    }
                }
                y(f8, f9, f4);
            }
            try {
                return this.f5377n;
            } finally {
                this.f5377n = false;
            }
        }
        this.f5374k = motionEvent.getX();
        this.f5375l = motionEvent.getY();
        this.f5377n = false;
        return false;
    }

    public long t(float f4, float f5) {
        long jAbs = (long) (Math.abs(f5 - f4) / 2.0f);
        if (jAbs > 800) {
            return 800L;
        }
        return jAbs;
    }

    protected void w(float f4, float f5, float f6) {
        x(f4, f5, f6, t(f4, f5));
    }

    protected void x(float f4, float f5, final float f6, long j4) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f4, f5);
        valueAnimatorOfFloat.setDuration(j4);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o2.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f5370a.u(f6, valueAnimator);
            }
        });
        valueAnimatorOfFloat.start();
    }

    protected void y(float f4, float f5, float f6) {
        z(f4, f5, f6, t(f5, f6));
    }

    protected void z(final float f4, float f5, float f6, long j4) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f5, f6);
        valueAnimatorOfFloat.setDuration(j4);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o2.f
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f5372a.v(f4, valueAnimator);
            }
        });
        valueAnimatorOfFloat.start();
    }
}
