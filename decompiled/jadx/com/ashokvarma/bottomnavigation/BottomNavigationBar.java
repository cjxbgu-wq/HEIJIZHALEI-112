package com.ashokvarma.bottomnavigation;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.ashokvarma.bottomnavigation.behaviour.BottomNavBarFabBehaviour;
import com.ashokvarma.bottomnavigation.behaviour.BottomVerticalScrollBehavior;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import y.p;
import y.t;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
@CoordinatorLayout.d(BottomVerticalScrollBehavior.class)
public class BottomNavigationBar extends FrameLayout {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Interpolator f2497v = new d0.c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private t f2500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ArrayList<com.ashokvarma.bottomnavigation.c> f2502f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ArrayList<d> f2503g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2504h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f2505i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c f2506j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f2507k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f2508l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f2509m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private FrameLayout f2510n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private FrameLayout f2511o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private LinearLayout f2512p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f2513q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f2514r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f2515s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f2516t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f2517u;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BottomNavigationBar.this.p(((d) view).b(), false, true, false);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f2519b;

        b(d dVar) {
            this.f2519b = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.ashokvarma.bottomnavigation.b.d(this.f2519b, BottomNavigationBar.this.f2511o, BottomNavigationBar.this.f2510n, this.f2519b.a(), BottomNavigationBar.this.f2514r);
        }
    }

    public interface c {
        void a(int i4);

        void b(int i4);

        void c(int i4);
    }

    public BottomNavigationBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BottomNavigationBar(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f2498b = 0;
        this.f2499c = 0;
        this.f2501e = false;
        this.f2502f = new ArrayList<>();
        this.f2503g = new ArrayList<>();
        this.f2504h = -1;
        this.f2505i = 0;
        this.f2513q = 200;
        this.f2514r = 500;
        this.f2517u = false;
        m(context, attributeSet);
        i();
    }

    private void f(int i4) {
        t tVar = this.f2500d;
        if (tVar == null) {
            t tVarC = p.c(this);
            this.f2500d = tVarC;
            tVarC.d(this.f2514r);
            this.f2500d.e(f2497v);
        } else {
            tVar.b();
        }
        this.f2500d.k(i4).j();
    }

    private void i() {
        setLayoutParams(new ViewGroup.LayoutParams(new ViewGroup.LayoutParams(-1, -2)));
        View viewInflate = LayoutInflater.from(getContext()).inflate(i.f2605a, (ViewGroup) this, true);
        this.f2510n = (FrameLayout) viewInflate.findViewById(h.f2594c);
        this.f2511o = (FrameLayout) viewInflate.findViewById(h.f2592a);
        this.f2512p = (LinearLayout) viewInflate.findViewById(h.f2593b);
        setOutlineProvider(ViewOutlineProvider.BOUNDS);
        p.h0(this, this.f2515s);
        setClipToPadding(false);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x006b A[PHI: r2
  0x006b: PHI (r2v4 int) = (r2v3 int), (r2v5 int) binds: [B:8:0x0061, B:10:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    private void m(Context context, AttributeSet attributeSet) {
        if (attributeSet == null) {
            this.f2507k = l0.a.a(context, f.f2572a);
            this.f2508l = -3355444;
            this.f2509m = -1;
            this.f2515s = getResources().getDimension(g.f2573a);
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, j.f2648u, 0, 0);
        this.f2507k = typedArrayObtainStyledAttributes.getColor(j.f2650v, l0.a.a(context, f.f2572a));
        this.f2508l = typedArrayObtainStyledAttributes.getColor(j.B, -3355444);
        this.f2509m = typedArrayObtainStyledAttributes.getColor(j.f2656y, -1);
        this.f2516t = typedArrayObtainStyledAttributes.getBoolean(j.f2654x, true);
        this.f2515s = typedArrayObtainStyledAttributes.getDimension(j.A, getResources().getDimension(g.f2573a));
        r(typedArrayObtainStyledAttributes.getInt(j.f2652w, 200));
        int i4 = typedArrayObtainStyledAttributes.getInt(j.C, 0);
        if (i4 == 1) {
            this.f2498b = 1;
        } else if (i4 != 2) {
            int i5 = 3;
            if (i4 != 3) {
                i5 = 4;
                if (i4 != 4) {
                    this.f2498b = 0;
                } else {
                    this.f2498b = i5;
                }
            } else {
                this.f2498b = i5;
            }
        } else {
            this.f2498b = 2;
        }
        int i6 = typedArrayObtainStyledAttributes.getInt(j.f2658z, 0);
        if (i6 == 1) {
            this.f2499c = 1;
        } else if (i6 != 2) {
            this.f2499c = 0;
        } else {
            this.f2499c = 2;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(int i4, boolean z4, boolean z5, boolean z6) {
        int i5 = this.f2504h;
        if (i5 != i4) {
            int i6 = this.f2499c;
            if (i6 == 1) {
                if (i5 != -1) {
                    this.f2503g.get(i5).r(true, this.f2513q);
                }
                this.f2503g.get(i4).e(true, this.f2513q);
            } else if (i6 == 2) {
                if (i5 != -1) {
                    this.f2503g.get(i5).r(false, this.f2513q);
                }
                this.f2503g.get(i4).e(false, this.f2513q);
                d dVar = this.f2503g.get(i4);
                if (z4) {
                    this.f2511o.setBackgroundColor(dVar.a());
                    this.f2510n.setVisibility(8);
                } else {
                    this.f2510n.post(new b(dVar));
                }
            }
            this.f2504h = i4;
        }
        if (z5) {
            q(i5, i4, z6);
        }
    }

    private void q(int i4, int i5, boolean z4) {
        c cVar = this.f2506j;
        if (cVar != null) {
            if (z4) {
                cVar.a(i5);
                return;
            }
            if (i4 == i5) {
                cVar.c(i5);
                return;
            }
            cVar.a(i5);
            if (i4 != -1) {
                this.f2506j.b(i4);
            }
        }
    }

    private void t(int i4, boolean z4) {
        if (z4) {
            f(i4);
            return;
        }
        t tVar = this.f2500d;
        if (tVar != null) {
            tVar.b();
        }
        setTranslationY(i4);
    }

    private void u(boolean z4, d dVar, com.ashokvarma.bottomnavigation.c cVar, int i4, int i5) {
        dVar.l(z4);
        dVar.k(i4);
        dVar.g(i5);
        dVar.q(this.f2502f.indexOf(cVar));
        dVar.setOnClickListener(new a());
        this.f2503g.add(dVar);
        com.ashokvarma.bottomnavigation.b.a(cVar, dVar, this);
        dVar.d(this.f2499c == 1);
        this.f2512p.addView(dVar);
    }

    public BottomNavigationBar e(com.ashokvarma.bottomnavigation.c cVar) {
        this.f2502f.add(cVar);
        return this;
    }

    public void g() {
        h(true);
    }

    public int getActiveColor() {
        return this.f2507k;
    }

    public int getAnimationDuration() {
        return this.f2513q;
    }

    public int getBackgroundColor() {
        return this.f2509m;
    }

    public int getCurrentSelectedPosition() {
        return this.f2504h;
    }

    public int getInActiveColor() {
        return this.f2508l;
    }

    public void h(boolean z4) {
        this.f2517u = true;
        t(getHeight(), z4);
    }

    public void j() {
        this.f2504h = -1;
        this.f2503g.clear();
        if (this.f2502f.isEmpty()) {
            return;
        }
        this.f2512p.removeAllViews();
        if (this.f2498b == 0) {
            if (this.f2502f.size() <= 3) {
                this.f2498b = 1;
            } else {
                this.f2498b = 2;
            }
        }
        if (this.f2499c == 0) {
            if (this.f2498b == 1) {
                this.f2499c = 1;
            } else {
                this.f2499c = 2;
            }
        }
        if (this.f2499c == 1) {
            this.f2510n.setVisibility(8);
            this.f2511o.setBackgroundColor(this.f2509m);
        }
        int iB = l0.a.b(getContext());
        int i4 = this.f2498b;
        if (i4 == 1 || i4 == 3) {
            int i5 = com.ashokvarma.bottomnavigation.b.b(getContext(), iB, this.f2502f.size(), this.f2501e)[0];
            for (com.ashokvarma.bottomnavigation.c cVar : this.f2502f) {
                u(this.f2498b == 3, new e(getContext()), cVar, i5, i5);
            }
        } else if (i4 == 2 || i4 == 4) {
            int[] iArrC = com.ashokvarma.bottomnavigation.b.c(getContext(), iB, this.f2502f.size(), this.f2501e);
            int i6 = iArrC[0];
            int i7 = iArrC[1];
            for (com.ashokvarma.bottomnavigation.c cVar2 : this.f2502f) {
                u(this.f2498b == 4, new k(getContext()), cVar2, i6, i7);
            }
        }
        int size = this.f2503g.size();
        int i8 = this.f2505i;
        if (size > i8) {
            p(i8, true, false, false);
        } else {
            if (this.f2503g.isEmpty()) {
                return;
            }
            p(0, true, false, false);
        }
    }

    public boolean k() {
        return this.f2516t;
    }

    public boolean l() {
        return this.f2517u;
    }

    public void n(int i4) {
        o(i4, true);
    }

    public void o(int i4, boolean z4) {
        p(i4, false, z4, z4);
    }

    public BottomNavigationBar r(int i4) {
        this.f2513q = i4;
        this.f2514r = (int) (((double) i4) * 2.5d);
        return this;
    }

    public BottomNavigationBar s(c cVar) {
        this.f2506j = cVar;
        return this;
    }

    public void setAutoHideEnabled(boolean z4) {
        this.f2516t = z4;
    }

    public void setFab(FloatingActionButton floatingActionButton) {
        ViewGroup.LayoutParams layoutParams = floatingActionButton.getLayoutParams();
        if (layoutParams == null || !(layoutParams instanceof CoordinatorLayout.f)) {
            return;
        }
        ((CoordinatorLayout.f) layoutParams).o(new BottomNavBarFabBehaviour());
    }

    public void v() {
        w(true);
    }

    public void w(boolean z4) {
        this.f2517u = false;
        t(0, z4);
    }
}
