package androidx.appcompat.widget;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1104a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1105b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1106c = RecyclerView.UNDEFINED_DURATION;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1107d = RecyclerView.UNDEFINED_DURATION;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1108e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1109f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1110g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1111h = false;

    o0() {
    }

    public int a() {
        return this.f1110g ? this.f1104a : this.f1105b;
    }

    public int b() {
        return this.f1104a;
    }

    public int c() {
        return this.f1105b;
    }

    public int d() {
        return this.f1110g ? this.f1105b : this.f1104a;
    }

    public void e(int i4, int i5) {
        this.f1111h = false;
        if (i4 != Integer.MIN_VALUE) {
            this.f1108e = i4;
            this.f1104a = i4;
        }
        if (i5 != Integer.MIN_VALUE) {
            this.f1109f = i5;
            this.f1105b = i5;
        }
    }

    public void f(boolean z4) {
        int i4;
        if (z4 == this.f1110g) {
            return;
        }
        this.f1110g = z4;
        if (this.f1111h) {
            if (z4) {
                int i5 = this.f1107d;
                if (i5 == Integer.MIN_VALUE) {
                    i5 = this.f1108e;
                }
                this.f1104a = i5;
                i4 = this.f1106c;
                if (i4 == Integer.MIN_VALUE) {
                }
            } else {
                int i6 = this.f1106c;
                if (i6 == Integer.MIN_VALUE) {
                    i6 = this.f1108e;
                }
                this.f1104a = i6;
                i4 = this.f1107d;
                if (i4 == Integer.MIN_VALUE) {
                }
            }
            this.f1105b = i4;
        }
        this.f1104a = this.f1108e;
        i4 = this.f1109f;
        this.f1105b = i4;
    }

    public void g(int i4, int i5) {
        this.f1106c = i4;
        this.f1107d = i5;
        this.f1111h = true;
        if (this.f1110g) {
            if (i5 != Integer.MIN_VALUE) {
                this.f1104a = i5;
            }
            if (i4 != Integer.MIN_VALUE) {
                this.f1105b = i4;
                return;
            }
            return;
        }
        if (i4 != Integer.MIN_VALUE) {
            this.f1104a = i4;
        }
        if (i5 != Integer.MIN_VALUE) {
            this.f1105b = i5;
        }
    }
}
