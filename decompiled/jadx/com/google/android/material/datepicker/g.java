package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class g<S> extends m<S> {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    static final Object f2960k0 = "MONTHS_VIEW_GROUP_TAG";

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    static final Object f2961l0 = "NAVIGATION_PREV_TAG";

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    static final Object f2962m0 = "NAVIGATION_NEXT_TAG";

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    static final Object f2963n0 = "SELECTOR_TOGGLE_TAG";

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private int f2964a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private com.google.android.material.datepicker.d<S> f2965b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private com.google.android.material.datepicker.a f2966c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private com.google.android.material.datepicker.i f2967d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private k f2968e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private com.google.android.material.datepicker.c f2969f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private RecyclerView f2970g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private RecyclerView f2971h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private View f2972i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private View f2973j0;

    class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2974b;

        a(int i4) {
            this.f2974b = i4;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.f2971h0.smoothScrollToPosition(this.f2974b);
        }
    }

    class b extends y.a {
        b() {
        }

        @Override // y.a
        public void g(View view, z.c cVar) {
            super.g(view, cVar);
            cVar.Y(null);
        }
    }

    class c extends n {
        final /* synthetic */ int I;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context, int i4, boolean z4, int i5) {
            super(context, i4, z4);
            this.I = i5;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        protected void M1(RecyclerView.a0 a0Var, int[] iArr) {
            if (this.I == 0) {
                iArr[0] = g.this.f2971h0.getWidth();
                iArr[1] = g.this.f2971h0.getWidth();
            } else {
                iArr[0] = g.this.f2971h0.getHeight();
                iArr[1] = g.this.f2971h0.getHeight();
            }
        }
    }

    class d implements l {
        d() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.datepicker.g.l
        public void a(long j4) {
            if (g.this.f2966c0.g().c(j4)) {
                g.this.f2965b0.d(j4);
                Iterator<com.google.android.material.datepicker.l<S>> it = g.this.Z.iterator();
                while (it.hasNext()) {
                    it.next().a(g.this.f2965b0.a());
                }
                g.this.f2971h0.getAdapter().h();
                if (g.this.f2970g0 != null) {
                    g.this.f2970g0.getAdapter().h();
                }
            }
        }
    }

    class e extends RecyclerView.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Calendar f2978a = o.i();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Calendar f2979b = o.i();

        e() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void g(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
            if ((recyclerView.getAdapter() instanceof p) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                p pVar = (p) recyclerView.getAdapter();
                GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                for (x.d<Long, Long> dVar : g.this.f2965b0.b()) {
                    Long l4 = dVar.f6461a;
                    if (l4 != null && dVar.f6462b != null) {
                        this.f2978a.setTimeInMillis(l4.longValue());
                        this.f2979b.setTimeInMillis(dVar.f6462b.longValue());
                        int iW = pVar.w(this.f2978a.get(1));
                        int iW2 = pVar.w(this.f2979b.get(1));
                        View viewC = gridLayoutManager.C(iW);
                        View viewC2 = gridLayoutManager.C(iW2);
                        int iX2 = iW / gridLayoutManager.X2();
                        int iX3 = iW2 / gridLayoutManager.X2();
                        int i4 = iX2;
                        while (i4 <= iX3) {
                            View viewC3 = gridLayoutManager.C(gridLayoutManager.X2() * i4);
                            if (viewC3 != null) {
                                canvas.drawRect(i4 == iX2 ? viewC.getLeft() + (viewC.getWidth() / 2) : 0, viewC3.getTop() + g.this.f2969f0.f2951d.c(), i4 == iX3 ? viewC2.getLeft() + (viewC2.getWidth() / 2) : recyclerView.getWidth(), viewC3.getBottom() - g.this.f2969f0.f2951d.b(), g.this.f2969f0.f2955h);
                            }
                            i4++;
                        }
                    }
                }
            }
        }
    }

    class f extends y.a {
        f() {
        }

        @Override // y.a
        public void g(View view, z.c cVar) {
            g gVar;
            int i4;
            super.g(view, cVar);
            if (g.this.f2973j0.getVisibility() == 0) {
                gVar = g.this;
                i4 = m0.i.f5033k;
            } else {
                gVar = g.this;
                i4 = m0.i.f5032j;
            }
            cVar.g0(gVar.I(i4));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.g$g, reason: collision with other inner class name */
    class C0029g extends RecyclerView.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.android.material.datepicker.k f2982a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaterialButton f2983b;

        C0029g(com.google.android.material.datepicker.k kVar, MaterialButton materialButton) {
            this.f2982a = kVar;
            this.f2983b = materialButton;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void a(RecyclerView recyclerView, int i4) {
            if (i4 == 0) {
                recyclerView.announceForAccessibility(this.f2983b.getText());
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void b(RecyclerView recyclerView, int i4, int i5) {
            LinearLayoutManager linearLayoutManagerC1 = g.this.C1();
            int iZ1 = i4 < 0 ? linearLayoutManagerC1.Z1() : linearLayoutManagerC1.c2();
            g.this.f2967d0 = this.f2982a.v(iZ1);
            this.f2983b.setText(this.f2982a.w(iZ1));
        }
    }

    class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            g.this.G1();
        }
    }

    class i implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.android.material.datepicker.k f2986b;

        i(com.google.android.material.datepicker.k kVar) {
            this.f2986b = kVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iZ1 = g.this.C1().Z1() + 1;
            if (iZ1 < g.this.f2971h0.getAdapter().c()) {
                g.this.E1(this.f2986b.v(iZ1));
            }
        }
    }

    class j implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.android.material.datepicker.k f2988b;

        j(com.google.android.material.datepicker.k kVar) {
            this.f2988b = kVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iC2 = g.this.C1().c2() - 1;
            if (iC2 >= 0) {
                g.this.E1(this.f2988b.v(iC2));
            }
        }
    }

    enum k {
        DAY,
        YEAR
    }

    interface l {
        void a(long j4);
    }

    static int B1(Context context) {
        return context.getResources().getDimensionPixelSize(m0.d.f4973j);
    }

    private void D1(int i4) {
        this.f2971h0.post(new a(i4));
    }

    private void v1(View view, com.google.android.material.datepicker.k kVar) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(m0.f.f4993f);
        materialButton.setTag(f2963n0);
        y.p.a0(materialButton, new f());
        MaterialButton materialButton2 = (MaterialButton) view.findViewById(m0.f.f4995h);
        materialButton2.setTag(f2961l0);
        MaterialButton materialButton3 = (MaterialButton) view.findViewById(m0.f.f4994g);
        materialButton3.setTag(f2962m0);
        this.f2972i0 = view.findViewById(m0.f.f5000m);
        this.f2973j0 = view.findViewById(m0.f.f4997j);
        F1(k.DAY);
        materialButton.setText(this.f2967d0.j());
        this.f2971h0.addOnScrollListener(new C0029g(kVar, materialButton));
        materialButton.setOnClickListener(new h());
        materialButton3.setOnClickListener(new i(kVar));
        materialButton2.setOnClickListener(new j(kVar));
    }

    private RecyclerView.n w1() {
        return new e();
    }

    public com.google.android.material.datepicker.d<S> A1() {
        return this.f2965b0;
    }

    LinearLayoutManager C1() {
        return (LinearLayoutManager) this.f2971h0.getLayoutManager();
    }

    void E1(com.google.android.material.datepicker.i iVar) {
        RecyclerView recyclerView;
        int i4;
        com.google.android.material.datepicker.k kVar = (com.google.android.material.datepicker.k) this.f2971h0.getAdapter();
        int iX = kVar.x(iVar);
        int iX2 = iX - kVar.x(this.f2967d0);
        boolean z4 = Math.abs(iX2) > 3;
        boolean z5 = iX2 > 0;
        this.f2967d0 = iVar;
        if (!z4 || !z5) {
            if (z4) {
                recyclerView = this.f2971h0;
                i4 = iX + 3;
            }
            D1(iX);
        }
        recyclerView = this.f2971h0;
        i4 = iX - 3;
        recyclerView.scrollToPosition(i4);
        D1(iX);
    }

    void F1(k kVar) {
        this.f2968e0 = kVar;
        if (kVar == k.YEAR) {
            this.f2970g0.getLayoutManager().x1(((p) this.f2970g0.getAdapter()).w(this.f2967d0.f2999e));
            this.f2972i0.setVisibility(0);
            this.f2973j0.setVisibility(8);
        } else if (kVar == k.DAY) {
            this.f2972i0.setVisibility(8);
            this.f2973j0.setVisibility(0);
            E1(this.f2967d0);
        }
    }

    void G1() {
        k kVar = this.f2968e0;
        k kVar2 = k.YEAR;
        if (kVar == kVar2) {
            F1(k.DAY);
        } else if (kVar == k.DAY) {
            F1(kVar2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void Z(Bundle bundle) {
        super.Z(bundle);
        if (bundle == null) {
            bundle = n();
        }
        this.f2964a0 = bundle.getInt("THEME_RES_ID_KEY");
        this.f2965b0 = (com.google.android.material.datepicker.d) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f2966c0 = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f2967d0 = (com.google.android.material.datepicker.i) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View d0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i4;
        int i5;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(p(), this.f2964a0);
        this.f2969f0 = new com.google.android.material.datepicker.c(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        com.google.android.material.datepicker.i iVarK = this.f2966c0.k();
        if (com.google.android.material.datepicker.h.s1(contextThemeWrapper)) {
            i4 = m0.h.f5021h;
            i5 = 1;
        } else {
            i4 = m0.h.f5019f;
            i5 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i4, viewGroup, false);
        GridView gridView = (GridView) viewInflate.findViewById(m0.f.f4998k);
        y.p.a0(gridView, new b());
        gridView.setAdapter((ListAdapter) new com.google.android.material.datepicker.f());
        gridView.setNumColumns(iVarK.f3000f);
        gridView.setEnabled(false);
        this.f2971h0 = (RecyclerView) viewInflate.findViewById(m0.f.f4999l);
        this.f2971h0.setLayoutManager(new c(p(), i5, false, i5));
        this.f2971h0.setTag(f2960k0);
        com.google.android.material.datepicker.k kVar = new com.google.android.material.datepicker.k(contextThemeWrapper, this.f2965b0, this.f2966c0, new d());
        this.f2971h0.setAdapter(kVar);
        int integer = contextThemeWrapper.getResources().getInteger(m0.g.f5013b);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(m0.f.f5000m);
        this.f2970g0 = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f2970g0.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f2970g0.setAdapter(new p(this));
            this.f2970g0.addItemDecoration(w1());
        }
        if (viewInflate.findViewById(m0.f.f4993f) != null) {
            v1(viewInflate, kVar);
        }
        if (!com.google.android.material.datepicker.h.s1(contextThemeWrapper)) {
            new androidx.recyclerview.widget.h().b(this.f2971h0);
        }
        this.f2971h0.scrollToPosition(kVar.x(this.f2967d0));
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void v0(Bundle bundle) {
        super.v0(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f2964a0);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f2965b0);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f2966c0);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f2967d0);
    }

    com.google.android.material.datepicker.a x1() {
        return this.f2966c0;
    }

    com.google.android.material.datepicker.c y1() {
        return this.f2969f0;
    }

    com.google.android.material.datepicker.i z1() {
        return this.f2967d0;
    }
}
