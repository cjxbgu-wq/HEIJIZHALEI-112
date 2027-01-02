package n0;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f5253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f5254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TimeInterpolator f5255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5257e;

    public i(long j4, long j5) {
        this.f5255c = null;
        this.f5256d = 0;
        this.f5257e = 1;
        this.f5253a = j4;
        this.f5254b = j5;
    }

    public i(long j4, long j5, TimeInterpolator timeInterpolator) {
        this.f5256d = 0;
        this.f5257e = 1;
        this.f5253a = j4;
        this.f5254b = j5;
        this.f5255c = timeInterpolator;
    }

    static i b(ValueAnimator valueAnimator) {
        i iVar = new i(valueAnimator.getStartDelay(), valueAnimator.getDuration(), f(valueAnimator));
        iVar.f5256d = valueAnimator.getRepeatCount();
        iVar.f5257e = valueAnimator.getRepeatMode();
        return iVar;
    }

    private static TimeInterpolator f(ValueAnimator valueAnimator) {
        TimeInterpolator interpolator = valueAnimator.getInterpolator();
        if ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) {
            return a.f5239b;
        }
        if (interpolator instanceof AccelerateInterpolator) {
            return a.f5240c;
        }
        return interpolator instanceof DecelerateInterpolator ? a.f5241d : interpolator;
    }

    public void a(Animator animator) {
        animator.setStartDelay(c());
        animator.setDuration(d());
        animator.setInterpolator(e());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(g());
            valueAnimator.setRepeatMode(h());
        }
    }

    public long c() {
        return this.f5253a;
    }

    public long d() {
        return this.f5254b;
    }

    public TimeInterpolator e() {
        TimeInterpolator timeInterpolator = this.f5255c;
        return timeInterpolator != null ? timeInterpolator : a.f5239b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (c() == iVar.c() && d() == iVar.d() && g() == iVar.g() && h() == iVar.h()) {
            return e().getClass().equals(iVar.e().getClass());
        }
        return false;
    }

    public int g() {
        return this.f5256d;
    }

    public int h() {
        return this.f5257e;
    }

    public int hashCode() {
        return (((((((((int) (c() ^ (c() >>> 32))) * 31) + ((int) (d() ^ (d() >>> 32)))) * 31) + e().getClass().hashCode()) * 31) + g()) * 31) + h();
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + c() + " duration: " + d() + " interpolator: " + e().getClass() + " repeatCount: " + g() + " repeatMode: " + h() + "}\n";
    }
}
