package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f2056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f2057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f2058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f2059e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f2062h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f2063i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f2055a = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f2060f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f2061g = 0;

    f() {
    }

    boolean a(RecyclerView.a0 a0Var) {
        int i4 = this.f2057c;
        return i4 >= 0 && i4 < a0Var.b();
    }

    View b(RecyclerView.v vVar) {
        View viewO = vVar.o(this.f2057c);
        this.f2057c += this.f2058d;
        return viewO;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f2056b + ", mCurrentPosition=" + this.f2057c + ", mItemDirection=" + this.f2058d + ", mLayoutDirection=" + this.f2059e + ", mStartLine=" + this.f2060f + ", mEndLine=" + this.f2061g + '}';
    }
}
