package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import y.p;
import z.f;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    c0.c f2737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    c f2738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2739c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2741e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f2740d = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f2742f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f2743g = 0.5f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f2744h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f2745i = 0.5f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final c0.c.AbstractC0023c f2746j = new a();

    class a extends c0.c.AbstractC0023c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f2747a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f2748b = -1;

        a() {
        }

        private boolean n(View view, float f4) {
            if (f4 == 0.0f) {
                return Math.abs(view.getLeft() - this.f2747a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f2743g);
            }
            boolean z4 = p.t(view) == 1;
            int i4 = SwipeDismissBehavior.this.f2742f;
            if (i4 == 2) {
                return true;
            }
            if (i4 == 0) {
                if (z4) {
                    if (f4 >= 0.0f) {
                        return false;
                    }
                } else if (f4 <= 0.0f) {
                    return false;
                }
                return true;
            }
            if (i4 != 1) {
                return false;
            }
            if (z4) {
                if (f4 <= 0.0f) {
                    return false;
                }
            } else if (f4 >= 0.0f) {
                return false;
            }
            return true;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0020  */
        /* JADX WARN: Code duplicated, block: B:9:0x0014  */
        @Override // c0.c.AbstractC0023c
        public int a(View view, int i4, int i5) {
            int width;
            int width2;
            boolean z4 = p.t(view) == 1;
            int i6 = SwipeDismissBehavior.this.f2742f;
            if (i6 == 0) {
                if (z4) {
                    width = this.f2747a - view.getWidth();
                    width2 = this.f2747a;
                } else {
                    width = this.f2747a;
                    width2 = view.getWidth() + width;
                }
            } else if (i6 != 1) {
                width = this.f2747a - view.getWidth();
                width2 = view.getWidth() + this.f2747a;
            } else if (z4) {
                width = this.f2747a;
                width2 = view.getWidth() + width;
            } else {
                width = this.f2747a - view.getWidth();
                width2 = this.f2747a;
            }
            return SwipeDismissBehavior.G(width, i4, width2);
        }

        @Override // c0.c.AbstractC0023c
        public int b(View view, int i4, int i5) {
            return view.getTop();
        }

        @Override // c0.c.AbstractC0023c
        public int d(View view) {
            return view.getWidth();
        }

        @Override // c0.c.AbstractC0023c
        public void i(View view, int i4) {
            this.f2748b = i4;
            this.f2747a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        @Override // c0.c.AbstractC0023c
        public void j(int i4) {
            c cVar = SwipeDismissBehavior.this.f2738b;
            if (cVar != null) {
                cVar.b(i4);
            }
        }

        @Override // c0.c.AbstractC0023c
        public void k(View view, int i4, int i5, int i6, int i7) {
            float width = this.f2747a + (view.getWidth() * SwipeDismissBehavior.this.f2744h);
            float width2 = this.f2747a + (view.getWidth() * SwipeDismissBehavior.this.f2745i);
            float f4 = i4;
            if (f4 <= width) {
                view.setAlpha(1.0f);
            } else if (f4 >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.F(0.0f, 1.0f - SwipeDismissBehavior.I(width, width2, f4), 1.0f));
            }
        }

        @Override // c0.c.AbstractC0023c
        public void l(View view, float f4, float f5) {
            int i4;
            boolean z4;
            c cVar;
            this.f2748b = -1;
            int width = view.getWidth();
            if (n(view, f4)) {
                int left = view.getLeft();
                int i5 = this.f2747a;
                i4 = left < i5 ? i5 - width : i5 + width;
                z4 = true;
            } else {
                i4 = this.f2747a;
                z4 = false;
            }
            if (SwipeDismissBehavior.this.f2737a.F(i4, view.getTop())) {
                p.T(view, new d(view, z4));
            } else {
                if (!z4 || (cVar = SwipeDismissBehavior.this.f2738b) == null) {
                    return;
                }
                cVar.a(view);
            }
        }

        @Override // c0.c.AbstractC0023c
        public boolean m(View view, int i4) {
            int i5 = this.f2748b;
            return (i5 == -1 || i5 == i4) && SwipeDismissBehavior.this.E(view);
        }
    }

    class b implements f {
        b() {
        }

        @Override // z.f
        public boolean a(View view, f.a aVar) {
            boolean z4 = false;
            if (!SwipeDismissBehavior.this.E(view)) {
                return false;
            }
            boolean z5 = p.t(view) == 1;
            int i4 = SwipeDismissBehavior.this.f2742f;
            if ((i4 == 0 && z5) || (i4 == 1 && !z5)) {
                z4 = true;
            }
            int width = view.getWidth();
            if (z4) {
                width = -width;
            }
            p.M(view, width);
            view.setAlpha(0.0f);
            c cVar = SwipeDismissBehavior.this.f2738b;
            if (cVar != null) {
                cVar.a(view);
            }
            return true;
        }
    }

    public interface c {
        void a(View view);

        void b(int i4);
    }

    private class d implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final View f2751b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f2752c;

        d(View view, boolean z4) {
            this.f2751b = view;
            this.f2752c = z4;
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar;
            c0.c cVar2 = SwipeDismissBehavior.this.f2737a;
            if (cVar2 != null && cVar2.k(true)) {
                p.T(this.f2751b, this);
            } else {
                if (!this.f2752c || (cVar = SwipeDismissBehavior.this.f2738b) == null) {
                    return;
                }
                cVar.a(this.f2751b);
            }
        }
    }

    static float F(float f4, float f5, float f6) {
        return Math.min(Math.max(f4, f5), f6);
    }

    static int G(int i4, int i5, int i6) {
        return Math.min(Math.max(i4, i5), i6);
    }

    private void H(ViewGroup viewGroup) {
        if (this.f2737a == null) {
            this.f2737a = this.f2741e ? c0.c.l(viewGroup, this.f2740d, this.f2746j) : c0.c.m(viewGroup, this.f2746j);
        }
    }

    static float I(float f4, float f5, float f6) {
        return (f6 - f4) / (f5 - f4);
    }

    private void M(View view) {
        p.V(view, 1048576);
        if (E(view)) {
            p.X(view, z.c.a.f6636y, null, new b());
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, V v4, MotionEvent motionEvent) {
        c0.c cVar = this.f2737a;
        if (cVar == null) {
            return false;
        }
        cVar.z(motionEvent);
        return true;
    }

    public boolean E(View view) {
        return true;
    }

    public void J(float f4) {
        this.f2745i = F(0.0f, f4, 1.0f);
    }

    public void K(float f4) {
        this.f2744h = F(0.0f, f4, 1.0f);
    }

    public void L(int i4) {
        this.f2742f = i4;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, V v4, MotionEvent motionEvent) {
        boolean zC = this.f2739c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zC = coordinatorLayout.C(v4, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f2739c = zC;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f2739c = false;
        }
        if (!zC) {
            return false;
        }
        H(coordinatorLayout);
        return this.f2737a.G(motionEvent);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, V v4, int i4) {
        boolean zL = super.l(coordinatorLayout, v4, i4);
        if (p.r(v4) == 0) {
            p.j0(v4, 1);
            M(v4);
        }
        return zL;
    }
}
