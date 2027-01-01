package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class g extends RecyclerView.z {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected PointF f2066k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final DisplayMetrics f2067l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f2069n;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final LinearInterpolator f2064i = new LinearInterpolator();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final DecelerateInterpolator f2065j = new DecelerateInterpolator();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f2068m = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected int f2070o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected int f2071p = 0;

    public g(Context context) {
        this.f2067l = context.getResources().getDisplayMetrics();
    }

    private float A() {
        if (!this.f2068m) {
            this.f2069n = v(this.f2067l);
            this.f2068m = true;
        }
        return this.f2069n;
    }

    private int y(int i4, int i5) {
        int i6 = i4 - i5;
        if (i4 * i6 <= 0) {
            return 0;
        }
        return i6;
    }

    protected int B() {
        PointF pointF = this.f2066k;
        if (pointF != null) {
            float f4 = pointF.y;
            if (f4 != 0.0f) {
                return f4 > 0.0f ? 1 : -1;
            }
        }
        return 0;
    }

    protected void C(RecyclerView.z.a aVar) {
        PointF pointFA = a(f());
        if (pointFA == null || (pointFA.x == 0.0f && pointFA.y == 0.0f)) {
            aVar.b(f());
            r();
            return;
        }
        i(pointFA);
        this.f2066k = pointFA;
        this.f2070o = (int) (pointFA.x * 10000.0f);
        this.f2071p = (int) (pointFA.y * 10000.0f);
        aVar.d((int) (this.f2070o * 1.2f), (int) (this.f2071p * 1.2f), (int) (x(10000) * 1.2f), this.f2064i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z
    protected void l(int i4, int i5, RecyclerView.a0 a0Var, RecyclerView.z.a aVar) {
        if (c() == 0) {
            r();
            return;
        }
        this.f2070o = y(this.f2070o, i4);
        int iY = y(this.f2071p, i5);
        this.f2071p = iY;
        if (this.f2070o == 0 && iY == 0) {
            C(aVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z
    protected void m() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z
    protected void n() {
        this.f2071p = 0;
        this.f2070o = 0;
        this.f2066k = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z
    protected void o(View view, RecyclerView.a0 a0Var, RecyclerView.z.a aVar) {
        int iT = t(view, z());
        int iU = u(view, B());
        int iW = w((int) Math.sqrt((iT * iT) + (iU * iU)));
        if (iW > 0) {
            aVar.d(-iT, -iU, iW, this.f2065j);
        }
    }

    public int s(int i4, int i5, int i6, int i7, int i8) {
        if (i8 == -1) {
            return i6 - i4;
        }
        if (i8 != 0) {
            if (i8 == 1) {
                return i7 - i5;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i9 = i6 - i4;
        if (i9 > 0) {
            return i9;
        }
        int i10 = i7 - i5;
        if (i10 < 0) {
            return i10;
        }
        return 0;
    }

    public int t(View view, int i4) {
        RecyclerView.o oVarE = e();
        if (oVarE == null || !oVarE.k()) {
            return 0;
        }
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        return s(oVarE.Q(view) - ((ViewGroup.MarginLayoutParams) pVar).leftMargin, oVarE.T(view) + ((ViewGroup.MarginLayoutParams) pVar).rightMargin, oVarE.e0(), oVarE.o0() - oVarE.f0(), i4);
    }

    public int u(View view, int i4) {
        RecyclerView.o oVarE = e();
        if (oVarE == null || !oVarE.l()) {
            return 0;
        }
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        return s(oVarE.U(view) - ((ViewGroup.MarginLayoutParams) pVar).topMargin, oVarE.O(view) + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin, oVarE.g0(), oVarE.W() - oVarE.d0(), i4);
    }

    protected float v(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    protected int w(int i4) {
        return (int) Math.ceil(((double) x(i4)) / 0.3356d);
    }

    protected int x(int i4) {
        return (int) Math.ceil(Math.abs(i4) * A());
    }

    protected int z() {
        PointF pointF = this.f2066k;
        if (pointF != null) {
            float f4 = pointF.x;
            if (f4 != 0.0f) {
                return f4 > 0.0f ? 1 : -1;
            }
        }
        return 0;
    }
}
