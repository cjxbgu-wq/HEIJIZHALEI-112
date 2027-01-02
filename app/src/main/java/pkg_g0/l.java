package pkg_g0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public abstract class l implements Cloneable {
    private static final int[] H = {2, 1, 3, 4};
    private static final g I = new a();
    private static ThreadLocal<pkg_k.a<Animator, d>> J = new ThreadLocal<>();
    private e E;
    private pkg_k.a<String, String> F;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ArrayList<r> f3853u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ArrayList<r> f3854v;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3834b = getClass().getName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f3835c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long f3836d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TimeInterpolator f3837e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ArrayList<Integer> f3838f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ArrayList<View> f3839g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList<String> f3840h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList<Class<?>> f3841i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList<Integer> f3842j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ArrayList<View> f3843k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ArrayList<Class<?>> f3844l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ArrayList<String> f3845m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ArrayList<Integer> f3846n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ArrayList<View> f3847o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ArrayList<Class<?>> f3848p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private s f3849q = new s();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private s f3850r = new s();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    p f3851s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int[] f3852t = H;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ViewGroup f3855w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    boolean f3856x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    ArrayList<Animator> f3857y = new ArrayList<>();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f3858z = 0;
    private boolean A = false;
    private boolean B = false;
    private ArrayList<f> C = null;
    private ArrayList<Animator> D = new ArrayList<>();
    private g G = I;

    static class a extends g {
        a() {
        }

        @Override // g0.g
        public Path a(float f4, float f5, float f6, float f7) {
            Path path = new Path();
            path.moveTo(f4, f5);
            path.lineTo(f6, f7);
            return path;
        }
    }

    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ pkg_k.a f3859a;

        b(pkg_k.a aVar) {
            this.f3859a = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3859a.remove(animator);
            l.this.f3857y.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            l.this.f3857y.add(animator);
        }
    }

    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            l.this.q();
            animator.removeListener(this);
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        View f3862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f3863b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        r f3864c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        h0 f3865d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        l f3866e;

        d(View view, String str, l lVar, h0 h0Var, r rVar) {
            this.f3862a = view;
            this.f3863b = str;
            this.f3864c = rVar;
            this.f3865d = h0Var;
            this.f3866e = lVar;
        }
    }

    public static abstract class e {
    }

    public interface f {
        void a(l lVar);

        void b(l lVar);

        void c(l lVar);

        void d(l lVar);

        void e(l lVar);
    }

    private static boolean I(r rVar, r rVar2, String str) {
        Object obj = rVar.f3880a.get(str);
        Object obj2 = rVar2.f3880a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return true ^ obj.equals(obj2);
    }

    private void J(pkg_k.a<View, r> aVar, pkg_k.a<View, r> aVar2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i4 = 0; i4 < size; i4++) {
            View viewValueAt = sparseArray.valueAt(i4);
            if (viewValueAt != null && H(viewValueAt) && (view = sparseArray2.get(sparseArray.keyAt(i4))) != null && H(view)) {
                r rVar = aVar.get(viewValueAt);
                r rVar2 = aVar2.get(view);
                if (rVar != null && rVar2 != null) {
                    this.f3853u.add(rVar);
                    this.f3854v.add(rVar2);
                    aVar.remove(viewValueAt);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void K(pkg_k.a<View, r> aVar, pkg_k.a<View, r> aVar2) {
        r rVarRemove;
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View viewI = aVar.i(size);
            if (viewI != null && H(viewI) && (rVarRemove = aVar2.remove(viewI)) != null && H(rVarRemove.f3881b)) {
                this.f3853u.add(aVar.k(size));
                this.f3854v.add(rVarRemove);
            }
        }
    }

    private void L(pkg_k.a<View, r> aVar, pkg_k.a<View, r> aVar2, pkg_k.d<View> dVar, pkg_k.d<View> dVar2) {
        View viewE;
        int iM = dVar.m();
        for (int i4 = 0; i4 < iM; i4++) {
            View viewN = dVar.n(i4);
            if (viewN != null && H(viewN) && (viewE = dVar2.e(dVar.h(i4))) != null && H(viewE)) {
                r rVar = aVar.get(viewN);
                r rVar2 = aVar2.get(viewE);
                if (rVar != null && rVar2 != null) {
                    this.f3853u.add(rVar);
                    this.f3854v.add(rVar2);
                    aVar.remove(viewN);
                    aVar2.remove(viewE);
                }
            }
        }
    }

    private void M(pkg_k.a<View, r> aVar, pkg_k.a<View, r> aVar2, pkg_k.a<String, View> aVar3, pkg_k.a<String, View> aVar4) {
        View view;
        int size = aVar3.size();
        for (int i4 = 0; i4 < size; i4++) {
            View viewM = aVar3.m(i4);
            if (viewM != null && H(viewM) && (view = aVar4.get(aVar3.i(i4))) != null && H(view)) {
                r rVar = aVar.get(viewM);
                r rVar2 = aVar2.get(view);
                if (rVar != null && rVar2 != null) {
                    this.f3853u.add(rVar);
                    this.f3854v.add(rVar2);
                    aVar.remove(viewM);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void N(s sVar, s sVar2) {
        pkg_k.a<View, r> aVar = new pkg_k.a<>(sVar.f3883a);
        pkg_k.a<View, r> aVar2 = new pkg_k.a<>(sVar2.f3883a);
        int i4 = 0;
        while (true) {
            int[] iArr = this.f3852t;
            if (i4 >= iArr.length) {
                c(aVar, aVar2);
                return;
            }
            int i5 = iArr[i4];
            if (i5 == 1) {
                K(aVar, aVar2);
            } else if (i5 == 2) {
                M(aVar, aVar2, sVar.f3886d, sVar2.f3886d);
            } else if (i5 == 3) {
                J(aVar, aVar2, sVar.f3884b, sVar2.f3884b);
            } else if (i5 == 4) {
                L(aVar, aVar2, sVar.f3885c, sVar2.f3885c);
            }
            i4++;
        }
    }

    private void T(Animator animator, pkg_k.a<Animator, d> aVar) {
        if (animator != null) {
            animator.addListener(new b(aVar));
            e(animator);
        }
    }

    private void c(pkg_k.a<View, r> aVar, pkg_k.a<View, r> aVar2) {
        for (int i4 = 0; i4 < aVar.size(); i4++) {
            r rVarM = aVar.m(i4);
            if (H(rVarM.f3881b)) {
                this.f3853u.add(rVarM);
                this.f3854v.add(null);
            }
        }
        for (int i5 = 0; i5 < aVar2.size(); i5++) {
            r rVarM2 = aVar2.m(i5);
            if (H(rVarM2.f3881b)) {
                this.f3854v.add(rVarM2);
                this.f3853u.add(null);
            }
        }
    }

    private static void d(s sVar, View view, r rVar) {
        sVar.f3883a.put(view, rVar);
        int id = view.getId();
        if (id >= 0) {
            if (sVar.f3884b.indexOfKey(id) >= 0) {
                sVar.f3884b.put(id, null);
            } else {
                sVar.f3884b.put(id, view);
            }
        }
        String strZ = pkg_y.p.z(view);
        if (strZ != null) {
            if (sVar.f3886d.containsKey(strZ)) {
                sVar.f3886d.put(strZ, null);
            } else {
                sVar.f3886d.put(strZ, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (sVar.f3885c.g(itemIdAtPosition) < 0) {
                    pkg_y.p.i0(view, true);
                    sVar.f3885c.j(itemIdAtPosition, view);
                    return;
                }
                View viewE = sVar.f3885c.e(itemIdAtPosition);
                if (viewE != null) {
                    pkg_y.p.i0(viewE, false);
                    sVar.f3885c.j(itemIdAtPosition, null);
                }
            }
        }
    }

    private void h(View view, boolean z4) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList<Integer> arrayList = this.f3842j;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
            ArrayList<View> arrayList2 = this.f3843k;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList<Class<?>> arrayList3 = this.f3844l;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        if (this.f3844l.get(i4).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    r rVar = new r(view);
                    if (z4) {
                        k(rVar);
                    } else {
                        g(rVar);
                    }
                    rVar.f3882c.add(this);
                    j(rVar);
                    d(z4 ? this.f3849q : this.f3850r, view, rVar);
                }
                if (view instanceof ViewGroup) {
                    ArrayList<Integer> arrayList4 = this.f3846n;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                        ArrayList<View> arrayList5 = this.f3847o;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList<Class<?>> arrayList6 = this.f3848p;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i5 = 0; i5 < size2; i5++) {
                                    if (this.f3848p.get(i5).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                                h(viewGroup.getChildAt(i6), z4);
                            }
                        }
                    }
                }
            }
        }
    }

    private static pkg_k.a<Animator, d> y() {
        pkg_k.a<Animator, d> aVar = J.get();
        if (aVar != null) {
            return aVar;
        }
        pkg_k.a<Animator, d> aVar2 = new pkg_k.a<>();
        J.set(aVar2);
        return aVar2;
    }

    public List<Integer> A() {
        return this.f3838f;
    }

    public List<String> B() {
        return this.f3840h;
    }

    public List<Class<?>> C() {
        return this.f3841i;
    }

    public List<View> D() {
        return this.f3839g;
    }

    public String[] E() {
        return null;
    }

    public r F(View view, boolean z4) {
        p pVar = this.f3851s;
        if (pVar != null) {
            return pVar.F(view, z4);
        }
        return (z4 ? this.f3849q : this.f3850r).f3883a.get(view);
    }

    public boolean G(r rVar, r rVar2) {
        if (rVar == null || rVar2 == null) {
            return false;
        }
        String[] strArrE = E();
        if (strArrE == null) {
            Iterator<String> it = rVar.f3880a.keySet().iterator();
            while (it.hasNext()) {
                if (I(rVar, rVar2, it.next())) {
                    return true;
                }
            }
            return false;
        }
        for (String str : strArrE) {
            if (I(rVar, rVar2, str)) {
                return true;
            }
        }
        return false;
    }

    boolean H(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.f3842j;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.f3843k;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class<?>> arrayList5 = this.f3844l;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i4 = 0; i4 < size; i4++) {
                if (this.f3844l.get(i4).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.f3845m != null && pkg_y.p.z(view) != null && this.f3845m.contains(pkg_y.p.z(view))) {
            return false;
        }
        if ((this.f3838f.size() == 0 && this.f3839g.size() == 0 && (((arrayList = this.f3841i) == null || arrayList.isEmpty()) && ((arrayList2 = this.f3840h) == null || arrayList2.isEmpty()))) || this.f3838f.contains(Integer.valueOf(id)) || this.f3839g.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.f3840h;
        if (arrayList6 != null && arrayList6.contains(pkg_y.p.z(view))) {
            return true;
        }
        if (this.f3841i != null) {
            for (int i5 = 0; i5 < this.f3841i.size(); i5++) {
                if (this.f3841i.get(i5).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void O(View view) {
        if (this.B) {
            return;
        }
        pkg_k.a<Animator, d> aVarY = y();
        int size = aVarY.size();
        h0 h0VarD = y.d(view);
        for (int i4 = size - 1; i4 >= 0; i4--) {
            d dVarM = aVarY.m(i4);
            if (dVarM.f3862a != null && h0VarD.equals(dVarM.f3865d)) {
                pkg_g0.a.b(aVarY.i(i4));
            }
        }
        ArrayList<f> arrayList = this.C;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.C.clone();
            int size2 = arrayList2.size();
            for (int i5 = 0; i5 < size2; i5++) {
                ((f) arrayList2.get(i5)).d(this);
            }
        }
        this.A = true;
    }

    void P(ViewGroup viewGroup) {
        d dVar;
        this.f3853u = new ArrayList<>();
        this.f3854v = new ArrayList<>();
        N(this.f3849q, this.f3850r);
        pkg_k.a<Animator, d> aVarY = y();
        int size = aVarY.size();
        h0 h0VarD = y.d(viewGroup);
        for (int i4 = size - 1; i4 >= 0; i4--) {
            Animator animatorI = aVarY.i(i4);
            if (animatorI != null && (dVar = aVarY.get(animatorI)) != null && dVar.f3862a != null && h0VarD.equals(dVar.f3865d)) {
                r rVar = dVar.f3864c;
                View view = dVar.f3862a;
                r rVarF = F(view, true);
                r rVarU = u(view, true);
                if (rVarF == null && rVarU == null) {
                    rVarU = this.f3850r.f3883a.get(view);
                }
                if (!(rVarF == null && rVarU == null) && dVar.f3866e.G(rVar, rVarU)) {
                    if (animatorI.isRunning() || animatorI.isStarted()) {
                        animatorI.cancel();
                    } else {
                        aVarY.remove(animatorI);
                    }
                }
            }
        }
        p(viewGroup, this.f3849q, this.f3850r, this.f3853u, this.f3854v);
        U();
    }

    public l Q(f fVar) {
        ArrayList<f> arrayList = this.C;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(fVar);
        if (this.C.size() == 0) {
            this.C = null;
        }
        return this;
    }

    public l R(View view) {
        this.f3839g.remove(view);
        return this;
    }

    public void S(View view) {
        if (this.A) {
            if (!this.B) {
                pkg_k.a<Animator, d> aVarY = y();
                int size = aVarY.size();
                h0 h0VarD = y.d(view);
                for (int i4 = size - 1; i4 >= 0; i4--) {
                    d dVarM = aVarY.m(i4);
                    if (dVarM.f3862a != null && h0VarD.equals(dVarM.f3865d)) {
                        pkg_g0.a.c(aVarY.i(i4));
                    }
                }
                ArrayList<f> arrayList = this.C;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.C.clone();
                    int size2 = arrayList2.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        ((f) arrayList2.get(i5)).e(this);
                    }
                }
            }
            this.A = false;
        }
    }

    protected void U() {
        b0();
        pkg_k.a<Animator, d> aVarY = y();
        for (Animator animator : this.D) {
            if (aVarY.containsKey(animator)) {
                b0();
                T(animator, aVarY);
            }
        }
        this.D.clear();
        q();
    }

    public l V(long j4) {
        this.f3836d = j4;
        return this;
    }

    public void W(e eVar) {
        this.E = eVar;
    }

    public l X(TimeInterpolator timeInterpolator) {
        this.f3837e = timeInterpolator;
        return this;
    }

    public void Y(g gVar) {
        if (gVar == null) {
            gVar = I;
        }
        this.G = gVar;
    }

    public void Z(o oVar) {
    }

    public l a(f fVar) {
        if (this.C == null) {
            this.C = new ArrayList<>();
        }
        this.C.add(fVar);
        return this;
    }

    public l a0(long j4) {
        this.f3835c = j4;
        return this;
    }

    public l b(View view) {
        this.f3839g.add(view);
        return this;
    }

    protected void b0() {
        if (this.f3858z == 0) {
            ArrayList<f> arrayList = this.C;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.C.clone();
                int size = arrayList2.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ((f) arrayList2.get(i4)).a(this);
                }
            }
            this.B = false;
        }
        this.f3858z++;
    }

    String c0(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f3836d != -1) {
            str2 = str2 + "dur(" + this.f3836d + ") ";
        }
        if (this.f3835c != -1) {
            str2 = str2 + "dly(" + this.f3835c + ") ";
        }
        if (this.f3837e != null) {
            str2 = str2 + "interp(" + this.f3837e + ") ";
        }
        if (this.f3838f.size() <= 0 && this.f3839g.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (this.f3838f.size() > 0) {
            for (int i4 = 0; i4 < this.f3838f.size(); i4++) {
                if (i4 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f3838f.get(i4);
            }
        }
        if (this.f3839g.size() > 0) {
            for (int i5 = 0; i5 < this.f3839g.size(); i5++) {
                if (i5 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f3839g.get(i5);
            }
        }
        return str3 + ")";
    }

    protected void e(Animator animator) {
        if (animator == null) {
            q();
            return;
        }
        if (r() >= 0) {
            animator.setDuration(r());
        }
        if (z() >= 0) {
            animator.setStartDelay(z() + animator.getStartDelay());
        }
        if (t() != null) {
            animator.setInterpolator(t());
        }
        animator.addListener(new c());
        animator.start();
    }

    protected void f() {
        for (int size = this.f3857y.size() - 1; size >= 0; size--) {
            this.f3857y.get(size).cancel();
        }
        ArrayList<f> arrayList = this.C;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) this.C.clone();
        int size2 = arrayList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            ((f) arrayList2.get(i4)).b(this);
        }
    }

    public abstract void g(r rVar);

    void j(r rVar) {
    }

    public abstract void k(r rVar);

    void l(ViewGroup viewGroup, boolean z4) {
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        pkg_k.a<String, String> aVar;
        m(z4);
        if ((this.f3838f.size() > 0 || this.f3839g.size() > 0) && (((arrayList = this.f3840h) == null || arrayList.isEmpty()) && ((arrayList2 = this.f3841i) == null || arrayList2.isEmpty()))) {
            for (int i4 = 0; i4 < this.f3838f.size(); i4++) {
                View viewFindViewById = viewGroup.findViewById(this.f3838f.get(i4).intValue());
                if (viewFindViewById != null) {
                    r rVar = new r(viewFindViewById);
                    if (z4) {
                        k(rVar);
                    } else {
                        g(rVar);
                    }
                    rVar.f3882c.add(this);
                    j(rVar);
                    d(z4 ? this.f3849q : this.f3850r, viewFindViewById, rVar);
                }
            }
            for (int i5 = 0; i5 < this.f3839g.size(); i5++) {
                View view = this.f3839g.get(i5);
                r rVar2 = new r(view);
                if (z4) {
                    k(rVar2);
                } else {
                    g(rVar2);
                }
                rVar2.f3882c.add(this);
                j(rVar2);
                d(z4 ? this.f3849q : this.f3850r, view, rVar2);
            }
        } else {
            h(viewGroup, z4);
        }
        if (z4 || (aVar = this.F) == null) {
            return;
        }
        int size = aVar.size();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i6 = 0; i6 < size; i6++) {
            arrayList3.add(this.f3849q.f3886d.remove(this.F.i(i6)));
        }
        for (int i7 = 0; i7 < size; i7++) {
            View view2 = (View) arrayList3.get(i7);
            if (view2 != null) {
                this.f3849q.f3886d.put(this.F.m(i7), view2);
            }
        }
    }

    void m(boolean z4) {
        s sVar;
        if (z4) {
            this.f3849q.f3883a.clear();
            this.f3849q.f3884b.clear();
            sVar = this.f3849q;
        } else {
            this.f3850r.f3883a.clear();
            this.f3850r.f3884b.clear();
            sVar = this.f3850r;
        }
        sVar.f3885c.a();
    }

    @Override // 
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public l clone() {
        try {
            l lVar = (l) super.clone();
            lVar.D = new ArrayList<>();
            lVar.f3849q = new s();
            lVar.f3850r = new s();
            lVar.f3853u = null;
            lVar.f3854v = null;
            return lVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator o(ViewGroup viewGroup, r rVar, r rVar2) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0041  */
    protected void p(ViewGroup viewGroup, s sVar, s sVar2, ArrayList<r> arrayList, ArrayList<r> arrayList2) {
        int i4;
        View view;
        Animator animator;
        r rVar;
        Animator animator2;
        r rVar2;
        pkg_k.a<Animator, d> aVarY = y();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            r rVar3 = arrayList.get(i5);
            r rVar4 = arrayList2.get(i5);
            if (rVar3 != null && !rVar3.f3882c.contains(this)) {
                rVar3 = null;
            }
            if (rVar4 != null && !rVar4.f3882c.contains(this)) {
                rVar4 = null;
            }
            if (rVar3 == null && rVar4 == null) {
                i4 = size;
            } else {
                if (rVar3 == null || rVar4 == null || G(rVar3, rVar4)) {
                    Animator animatorO = o(viewGroup, rVar3, rVar4);
                    if (animatorO != null) {
                        if (rVar4 != null) {
                            View view2 = rVar4.f3881b;
                            String[] strArrE = E();
                            if (strArrE != null && strArrE.length > 0) {
                                rVar2 = new r(view2);
                                r rVar5 = sVar2.f3883a.get(view2);
                                if (rVar5 != null) {
                                    int i6 = 0;
                                    while (i6 < strArrE.length) {
                                        rVar2.f3880a.put(strArrE[i6], rVar5.f3880a.get(strArrE[i6]));
                                        i6++;
                                        animatorO = animatorO;
                                        size = size;
                                        rVar5 = rVar5;
                                    }
                                }
                                Animator animator3 = animatorO;
                                i4 = size;
                                int size2 = aVarY.size();
                                int i7 = 0;
                                while (true) {
                                    if (i7 >= size2) {
                                        animator2 = animator3;
                                        break;
                                    }
                                    d dVar = aVarY.get(aVarY.i(i7));
                                    if (dVar.f3864c != null && dVar.f3862a == view2 && dVar.f3863b.equals(v()) && dVar.f3864c.equals(rVar2)) {
                                        animator2 = null;
                                        break;
                                    }
                                    i7++;
                                }
                            } else {
                                i4 = size;
                                animator2 = animatorO;
                                rVar2 = null;
                            }
                            view = view2;
                            animator = animator2;
                            rVar = rVar2;
                        } else {
                            i4 = size;
                            view = rVar3.f3881b;
                            animator = animatorO;
                            rVar = null;
                        }
                        if (animator != null) {
                            aVarY.put(animator, new d(view, v(), this, y.d(viewGroup), rVar));
                            this.D.add(animator);
                        }
                    }
                }
                i4 = size;
            }
            i5++;
            size = i4;
        }
        if (sparseIntArray.size() != 0) {
            for (int i8 = 0; i8 < sparseIntArray.size(); i8++) {
                Animator animator4 = this.D.get(sparseIntArray.keyAt(i8));
                animator4.setStartDelay((((long) sparseIntArray.valueAt(i8)) - Long.MAX_VALUE) + animator4.getStartDelay());
            }
        }
    }

    protected void q() {
        int i4 = this.f3858z - 1;
        this.f3858z = i4;
        if (i4 == 0) {
            ArrayList<f> arrayList = this.C;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.C.clone();
                int size = arrayList2.size();
                for (int i5 = 0; i5 < size; i5++) {
                    ((f) arrayList2.get(i5)).c(this);
                }
            }
            for (int i6 = 0; i6 < this.f3849q.f3885c.m(); i6++) {
                View viewN = this.f3849q.f3885c.n(i6);
                if (viewN != null) {
                    pkg_y.p.i0(viewN, false);
                }
            }
            for (int i7 = 0; i7 < this.f3850r.f3885c.m(); i7++) {
                View viewN2 = this.f3850r.f3885c.n(i7);
                if (viewN2 != null) {
                    pkg_y.p.i0(viewN2, false);
                }
            }
            this.B = true;
        }
    }

    public long r() {
        return this.f3836d;
    }

    public e s() {
        return this.E;
    }

    public TimeInterpolator t() {
        return this.f3837e;
    }

    public String toString() {
        return c0("");
    }

    r u(View view, boolean z4) {
        p pVar = this.f3851s;
        if (pVar != null) {
            return pVar.u(view, z4);
        }
        ArrayList<r> arrayList = z4 ? this.f3853u : this.f3854v;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i4 = -1;
        for (int i5 = 0; i5 < size; i5++) {
            r rVar = arrayList.get(i5);
            if (rVar == null) {
                return null;
            }
            if (rVar.f3881b == view) {
                i4 = i5;
                break;
            }
        }
        if (i4 >= 0) {
            return (z4 ? this.f3854v : this.f3853u).get(i4);
        }
        return null;
    }

    public String v() {
        return this.f3834b;
    }

    public g w() {
        return this.G;
    }

    public o x() {
        return null;
    }

    public long z() {
        return this.f3835c;
    }
}
