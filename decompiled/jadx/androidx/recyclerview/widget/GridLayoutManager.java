package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class GridLayoutManager extends LinearLayoutManager {
    boolean I;
    int J;
    int[] K;
    View[] L;
    final SparseIntArray M;
    final SparseIntArray N;
    c O;
    final Rect P;
    private boolean Q;

    public static final class a extends c {
        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int e(int i4, int i5) {
            return i4 % i5;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int f(int i4) {
            return 1;
        }
    }

    public static class b extends RecyclerView.p {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f1742e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f1743f;

        public b(int i4, int i5) {
            super(i4, i5);
            this.f1742e = -1;
            this.f1743f = 0;
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1742e = -1;
            this.f1743f = 0;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1742e = -1;
            this.f1743f = 0;
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1742e = -1;
            this.f1743f = 0;
        }

        public int e() {
            return this.f1742e;
        }

        public int f() {
            return this.f1743f;
        }
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final SparseIntArray f1744a = new SparseIntArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final SparseIntArray f1745b = new SparseIntArray();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f1746c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f1747d = false;

        static int a(SparseIntArray sparseIntArray, int i4) {
            int size = sparseIntArray.size() - 1;
            int i5 = 0;
            while (i5 <= size) {
                int i6 = (i5 + size) >>> 1;
                if (sparseIntArray.keyAt(i6) < i4) {
                    i5 = i6 + 1;
                } else {
                    size = i6 - 1;
                }
            }
            int i7 = i5 - 1;
            if (i7 < 0 || i7 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i7);
        }

        int b(int i4, int i5) {
            if (!this.f1747d) {
                return d(i4, i5);
            }
            int i6 = this.f1745b.get(i4, -1);
            if (i6 != -1) {
                return i6;
            }
            int iD = d(i4, i5);
            this.f1745b.put(i4, iD);
            return iD;
        }

        int c(int i4, int i5) {
            if (!this.f1746c) {
                return e(i4, i5);
            }
            int i6 = this.f1744a.get(i4, -1);
            if (i6 != -1) {
                return i6;
            }
            int iE = e(i4, i5);
            this.f1744a.put(i4, iE);
            return iE;
        }

        public int d(int i4, int i5) {
            int i6;
            int i7;
            int iC;
            int iA;
            if (!this.f1747d || (iA = a(this.f1745b, i4)) == -1) {
                i6 = 0;
                i7 = 0;
                iC = 0;
            } else {
                i6 = this.f1745b.get(iA);
                i7 = iA + 1;
                iC = c(iA, i5) + f(iA);
                if (iC == i5) {
                    i6++;
                    iC = 0;
                }
            }
            int iF = f(i4);
            while (i7 < i4) {
                int iF2 = f(i7);
                iC += iF2;
                if (iC == i5) {
                    i6++;
                    iC = 0;
                } else if (iC > i5) {
                    i6++;
                    iC = iF2;
                }
                i7++;
            }
            return iC + iF > i5 ? i6 + 1 : i6;
        }

        public abstract int e(int i4, int i5);

        public abstract int f(int i4);

        public void g() {
            this.f1745b.clear();
        }

        public void h() {
            this.f1744a.clear();
        }
    }

    public GridLayoutManager(Context context, int i4, int i5, boolean z4) {
        super(context, i5, z4);
        this.I = false;
        this.J = -1;
        this.M = new SparseIntArray();
        this.N = new SparseIntArray();
        this.O = new a();
        this.P = new Rect();
        e3(i4);
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i4, int i5) {
        super(context, attributeSet, i4, i5);
        this.I = false;
        this.J = -1;
        this.M = new SparseIntArray();
        this.N = new SparseIntArray();
        this.O = new a();
        this.P = new Rect();
        e3(RecyclerView.o.i0(context, attributeSet, i4, i5).f1863b);
    }

    private void N2(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i4, boolean z4) {
        int i5;
        int i6;
        int i7 = 0;
        int i8 = -1;
        if (z4) {
            i6 = 1;
            i8 = i4;
            i5 = 0;
        } else {
            i5 = i4 - 1;
            i6 = -1;
        }
        while (i5 != i8) {
            View view = this.L[i5];
            b bVar = (b) view.getLayoutParams();
            int iA3 = a3(vVar, a0Var, h0(view));
            bVar.f1743f = iA3;
            bVar.f1742e = i7;
            i7 += iA3;
            i5 += i6;
        }
    }

    private void O2() {
        int iJ = J();
        for (int i4 = 0; i4 < iJ; i4++) {
            b bVar = (b) I(i4).getLayoutParams();
            int iA = bVar.a();
            this.M.put(iA, bVar.f());
            this.N.put(iA, bVar.e());
        }
    }

    private void P2(int i4) {
        this.K = Q2(this.K, this.J, i4);
    }

    static int[] Q2(int[] iArr, int i4, int i5) {
        int i6;
        if (iArr == null || iArr.length != i4 + 1 || iArr[iArr.length - 1] != i5) {
            iArr = new int[i4 + 1];
        }
        int i7 = 0;
        iArr[0] = 0;
        int i8 = i5 / i4;
        int i9 = i5 % i4;
        int i10 = 0;
        for (int i11 = 1; i11 <= i4; i11++) {
            i7 += i9;
            if (i7 <= 0 || i4 - i7 >= i9) {
                i6 = i8;
            } else {
                i6 = i8 + 1;
                i7 -= i4;
            }
            i10 += i6;
            iArr[i11] = i10;
        }
        return iArr;
    }

    private void R2() {
        this.M.clear();
        this.N.clear();
    }

    private int S2(RecyclerView.a0 a0Var) {
        if (J() != 0 && a0Var.b() != 0) {
            T1();
            boolean zR2 = r2();
            View viewY1 = Y1(!zR2, true);
            View viewX1 = X1(!zR2, true);
            if (viewY1 != null && viewX1 != null) {
                int iB = this.O.b(h0(viewY1), this.J);
                int iB2 = this.O.b(h0(viewX1), this.J);
                int iMax = this.f1753x ? Math.max(0, ((this.O.b(a0Var.b() - 1, this.J) + 1) - Math.max(iB, iB2)) - 1) : Math.max(0, Math.min(iB, iB2));
                if (zR2) {
                    return Math.round((iMax * (Math.abs(this.f1750u.d(viewX1) - this.f1750u.g(viewY1)) / ((this.O.b(h0(viewX1), this.J) - this.O.b(h0(viewY1), this.J)) + 1))) + (this.f1750u.m() - this.f1750u.g(viewY1)));
                }
                return iMax;
            }
        }
        return 0;
    }

    private int T2(RecyclerView.a0 a0Var) {
        if (J() != 0 && a0Var.b() != 0) {
            T1();
            View viewY1 = Y1(!r2(), true);
            View viewX1 = X1(!r2(), true);
            if (viewY1 != null && viewX1 != null) {
                if (!r2()) {
                    return this.O.b(a0Var.b() - 1, this.J) + 1;
                }
                return (int) (((this.f1750u.d(viewX1) - this.f1750u.g(viewY1)) / ((this.O.b(h0(viewX1), this.J) - this.O.b(h0(viewY1), this.J)) + 1)) * (this.O.b(a0Var.b() - 1, this.J) + 1));
            }
        }
        return 0;
    }

    private void U2(RecyclerView.v vVar, RecyclerView.a0 a0Var, LinearLayoutManager.a aVar, int i4) {
        boolean z4 = i4 == 1;
        int iZ2 = Z2(vVar, a0Var, aVar.f1757b);
        if (z4) {
            while (iZ2 > 0) {
                int i5 = aVar.f1757b;
                if (i5 <= 0) {
                    return;
                }
                int i6 = i5 - 1;
                aVar.f1757b = i6;
                iZ2 = Z2(vVar, a0Var, i6);
            }
            return;
        }
        int iB = a0Var.b() - 1;
        int i7 = aVar.f1757b;
        while (i7 < iB) {
            int i8 = i7 + 1;
            int iZ3 = Z2(vVar, a0Var, i8);
            if (iZ3 <= iZ2) {
                break;
            }
            i7 = i8;
            iZ2 = iZ3;
        }
        aVar.f1757b = i7;
    }

    private void V2() {
        View[] viewArr = this.L;
        if (viewArr == null || viewArr.length != this.J) {
            this.L = new View[this.J];
        }
    }

    private int Y2(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i4) {
        if (!a0Var.e()) {
            return this.O.b(i4, this.J);
        }
        int iF = vVar.f(i4);
        if (iF != -1) {
            return this.O.b(iF, this.J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i4);
        return 0;
    }

    private int Z2(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i4) {
        if (!a0Var.e()) {
            return this.O.c(i4, this.J);
        }
        int i5 = this.N.get(i4, -1);
        if (i5 != -1) {
            return i5;
        }
        int iF = vVar.f(i4);
        if (iF != -1) {
            return this.O.c(iF, this.J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i4);
        return 0;
    }

    private int a3(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i4) {
        if (!a0Var.e()) {
            return this.O.f(i4);
        }
        int i5 = this.M.get(i4, -1);
        if (i5 != -1) {
            return i5;
        }
        int iF = vVar.f(i4);
        if (iF != -1) {
            return this.O.f(iF);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i4);
        return 1;
    }

    private void b3(float f4, int i4) {
        P2(Math.max(Math.round(f4 * this.J), i4));
    }

    private void c3(View view, int i4, boolean z4) {
        int iK;
        int iK2;
        b bVar = (b) view.getLayoutParams();
        Rect rect = bVar.f1867b;
        int i5 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        int i6 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        int iW2 = W2(bVar.f1742e, bVar.f1743f);
        if (this.f1748s == 1) {
            iK2 = RecyclerView.o.K(iW2, i4, i6, ((ViewGroup.MarginLayoutParams) bVar).width, false);
            iK = RecyclerView.o.K(this.f1750u.n(), X(), i5, ((ViewGroup.MarginLayoutParams) bVar).height, true);
        } else {
            int iK3 = RecyclerView.o.K(iW2, i4, i5, ((ViewGroup.MarginLayoutParams) bVar).height, false);
            int iK4 = RecyclerView.o.K(this.f1750u.n(), p0(), i6, ((ViewGroup.MarginLayoutParams) bVar).width, true);
            iK = iK3;
            iK2 = iK4;
        }
        d3(view, iK2, iK, z4);
    }

    private void d3(View view, int i4, int i5, boolean z4) {
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        if (z4 ? H1(view, i4, i5, pVar) : F1(view, i4, i5, pVar)) {
            view.measure(i4, i5);
        }
    }

    private void f3() {
        int iW;
        int iG0;
        if (p2() == 1) {
            iW = o0() - f0();
            iG0 = e0();
        } else {
            iW = W() - d0();
            iG0 = g0();
        }
        P2(iW - iG0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void C1(Rect rect, int i4, int i5) {
        int iN;
        int iN2;
        if (this.K == null) {
            super.C1(rect, i4, i5);
        }
        int iE0 = e0() + f0();
        int iG0 = g0() + d0();
        if (this.f1748s == 1) {
            iN2 = RecyclerView.o.n(i5, rect.height() + iG0, b0());
            int[] iArr = this.K;
            iN = RecyclerView.o.n(i4, iArr[iArr.length - 1] + iE0, c0());
        } else {
            iN = RecyclerView.o.n(i4, rect.width() + iE0, c0());
            int[] iArr2 = this.K;
            iN2 = RecyclerView.o.n(i5, iArr2[iArr2.length - 1] + iG0, b0());
        }
        B1(iN, iN2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p D() {
        return this.f1748s == 0 ? new b(-2, -1) : new b(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p E(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void E2(boolean z4) {
        if (z4) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.E2(false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p F(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new b((ViewGroup.MarginLayoutParams) layoutParams) : new b(layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:79:0x0122  */
    /* JADX WARN: Code duplicated, block: B:81:0x0128  */
    /* JADX WARN: Code duplicated, block: B:82:0x0140  */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e7, code lost:
    
        if (r13 == (r2 > r15)) goto L49;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View J0(View view, int i4, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        int iJ;
        int i5;
        int iJ2;
        View view2;
        View view3;
        int i6;
        int i7;
        boolean z4;
        int i8;
        int i9;
        RecyclerView.v vVar2 = vVar;
        RecyclerView.a0 a0Var2 = a0Var;
        View viewB = B(view);
        View view4 = null;
        if (viewB == null) {
            return null;
        }
        b bVar = (b) viewB.getLayoutParams();
        int i10 = bVar.f1742e;
        int i11 = bVar.f1743f + i10;
        if (super.J0(view, i4, vVar, a0Var) == null) {
            return null;
        }
        if ((R1(i4) == 1) != this.f1753x) {
            iJ2 = J() - 1;
            iJ = -1;
            i5 = -1;
        } else {
            iJ = J();
            i5 = 1;
            iJ2 = 0;
        }
        boolean z5 = this.f1748s == 1 && q2();
        int iY2 = Y2(vVar2, a0Var2, iJ2);
        int i12 = -1;
        int i13 = -1;
        int iMin = 0;
        int iMin2 = 0;
        int i14 = iJ2;
        View view5 = null;
        while (i14 != iJ) {
            int iY3 = Y2(vVar2, a0Var2, i14);
            View viewI = I(i14);
            if (viewI == viewB) {
                break;
            }
            if (!viewI.hasFocusable() || iY3 == iY2) {
                b bVar2 = (b) viewI.getLayoutParams();
                int i15 = bVar2.f1742e;
                view2 = viewB;
                int i16 = bVar2.f1743f + i15;
                if (viewI.hasFocusable() && i15 == i10 && i16 == i11) {
                    return viewI;
                }
                if (!(viewI.hasFocusable() && view4 == null) && (viewI.hasFocusable() || view5 != null)) {
                    view3 = view5;
                    int iMin3 = Math.min(i16, i11) - Math.max(i15, i10);
                    if (!viewI.hasFocusable()) {
                        if (view4 == null) {
                            i6 = iMin;
                            i7 = iJ;
                            z4 = true;
                            if (y0(viewI, false, true)) {
                                i8 = iMin2;
                                if (iMin3 > i8) {
                                    i9 = i13;
                                } else if (iMin3 == i8) {
                                    i9 = i13;
                                    if (z5 == (i15 > i9)) {
                                        z4 = true;
                                    }
                                } else {
                                    i9 = i13;
                                }
                                if (z4) {
                                    if (viewI.hasFocusable()) {
                                        i12 = bVar2.f1742e;
                                        i13 = i9;
                                        iMin2 = i8;
                                        view5 = view3;
                                        view4 = viewI;
                                        iMin = Math.min(i16, i11) - Math.max(i15, i10);
                                    } else {
                                        int i17 = bVar2.f1742e;
                                        iMin2 = Math.min(i16, i11) - Math.max(i15, i10);
                                        i13 = i17;
                                        iMin = i6;
                                        view5 = viewI;
                                    }
                                }
                                i14 += i5;
                                vVar2 = vVar;
                                a0Var2 = a0Var;
                                viewB = view2;
                                iJ = i7;
                            }
                            z4 = false;
                            if (z4) {
                                if (viewI.hasFocusable()) {
                                    i12 = bVar2.f1742e;
                                    i13 = i9;
                                    iMin2 = i8;
                                    view5 = view3;
                                    view4 = viewI;
                                    iMin = Math.min(i16, i11) - Math.max(i15, i10);
                                } else {
                                    int i18 = bVar2.f1742e;
                                    iMin2 = Math.min(i16, i11) - Math.max(i15, i10);
                                    i13 = i18;
                                    iMin = i6;
                                    view5 = viewI;
                                }
                            }
                            i14 += i5;
                            vVar2 = vVar;
                            a0Var2 = a0Var;
                            viewB = view2;
                            iJ = i7;
                        }
                        i9 = i13;
                        i8 = iMin2;
                        z4 = false;
                        if (z4) {
                            if (viewI.hasFocusable()) {
                                i12 = bVar2.f1742e;
                                i13 = i9;
                                iMin2 = i8;
                                view5 = view3;
                                view4 = viewI;
                                iMin = Math.min(i16, i11) - Math.max(i15, i10);
                            } else {
                                int i19 = bVar2.f1742e;
                                iMin2 = Math.min(i16, i11) - Math.max(i15, i10);
                                i13 = i19;
                                iMin = i6;
                                view5 = viewI;
                            }
                        }
                        i14 += i5;
                        vVar2 = vVar;
                        a0Var2 = a0Var;
                        viewB = view2;
                        iJ = i7;
                    } else if (iMin3 <= iMin) {
                        if (iMin3 == iMin) {
                        }
                    }
                    i6 = iMin;
                    i7 = iJ;
                    i9 = i13;
                    i8 = iMin2;
                    z4 = false;
                    if (z4) {
                        if (viewI.hasFocusable()) {
                            i12 = bVar2.f1742e;
                            i13 = i9;
                            iMin2 = i8;
                            view5 = view3;
                            view4 = viewI;
                            iMin = Math.min(i16, i11) - Math.max(i15, i10);
                        } else {
                            int i110 = bVar2.f1742e;
                            iMin2 = Math.min(i16, i11) - Math.max(i15, i10);
                            i13 = i110;
                            iMin = i6;
                            view5 = viewI;
                        }
                    }
                    i14 += i5;
                    vVar2 = vVar;
                    a0Var2 = a0Var;
                    viewB = view2;
                    iJ = i7;
                } else {
                    view3 = view5;
                }
                i6 = iMin;
                i7 = iJ;
                i9 = i13;
                i8 = iMin2;
                z4 = true;
                if (z4) {
                    if (viewI.hasFocusable()) {
                        i12 = bVar2.f1742e;
                        i13 = i9;
                        iMin2 = i8;
                        view5 = view3;
                        view4 = viewI;
                        iMin = Math.min(i16, i11) - Math.max(i15, i10);
                    } else {
                        int i111 = bVar2.f1742e;
                        iMin2 = Math.min(i16, i11) - Math.max(i15, i10);
                        i13 = i111;
                        iMin = i6;
                        view5 = viewI;
                    }
                }
                i14 += i5;
                vVar2 = vVar;
                a0Var2 = a0Var;
                viewB = view2;
                iJ = i7;
            } else {
                if (view4 != null) {
                    break;
                }
                view2 = viewB;
                view3 = view5;
                i6 = iMin;
                i7 = iJ;
                i9 = i13;
                i8 = iMin2;
            }
            i13 = i9;
            iMin2 = i8;
            iMin = i6;
            view5 = view3;
            i14 += i5;
            vVar2 = vVar;
            a0Var2 = a0Var;
            viewB = view2;
            iJ = i7;
        }
        return view4 != null ? view4 : view5;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public boolean L1() {
        return this.D == null && !this.I;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int N(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.f1748s == 1) {
            return this.J;
        }
        if (a0Var.b() < 1) {
            return 0;
        }
        return Y2(vVar, a0Var, a0Var.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void N1(RecyclerView.a0 a0Var, LinearLayoutManager.c cVar, RecyclerView.o.c cVar2) {
        int iF = this.J;
        for (int i4 = 0; i4 < this.J && cVar.c(a0Var) && iF > 0; i4++) {
            int i5 = cVar.f1768d;
            cVar2.a(i5, Math.max(0, cVar.f1771g));
            iF -= this.O.f(i5);
            cVar.f1768d += cVar.f1769e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void P0(RecyclerView.v vVar, RecyclerView.a0 a0Var, View view, z.c cVar) {
        int iF;
        int iE;
        int iF2;
        boolean z4;
        boolean z5;
        int iE2;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b)) {
            super.O0(view, cVar);
            return;
        }
        b bVar = (b) layoutParams;
        int iY2 = Y2(vVar, a0Var, bVar.a());
        if (this.f1748s == 0) {
            iE2 = bVar.e();
            iF = bVar.f();
            iF2 = 1;
            z4 = false;
            z5 = false;
            iE = iY2;
        } else {
            iF = 1;
            iE = bVar.e();
            iF2 = bVar.f();
            z4 = false;
            z5 = false;
            iE2 = iY2;
        }
        cVar.Z(z.c.C0097c.a(iE2, iF, iE, iF2, z4, z5));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void R0(RecyclerView recyclerView, int i4, int i5) {
        this.O.h();
        this.O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void S0(RecyclerView recyclerView) {
        this.O.h();
        this.O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void T0(RecyclerView recyclerView, int i4, int i5, int i6) {
        this.O.h();
        this.O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void U0(RecyclerView recyclerView, int i4, int i5) {
        this.O.h();
        this.O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void W0(RecyclerView recyclerView, int i4, int i5, Object obj) {
        this.O.h();
        this.O.g();
    }

    int W2(int i4, int i5) {
        if (this.f1748s != 1 || !q2()) {
            int[] iArr = this.K;
            return iArr[i5 + i4] - iArr[i4];
        }
        int[] iArr2 = this.K;
        int i6 = this.J;
        return iArr2[i6 - i4] - iArr2[(i6 - i4) - i5];
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public void X0(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (a0Var.e()) {
            O2();
        }
        super.X0(vVar, a0Var);
        R2();
    }

    public int X2() {
        return this.J;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public void Y0(RecyclerView.a0 a0Var) {
        super.Y0(a0Var);
        this.I = false;
    }

    public void e3(int i4) {
        if (i4 == this.J) {
            return;
        }
        this.I = true;
        if (i4 >= 1) {
            this.J = i4;
            this.O.h();
            t1();
        } else {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i4);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    View h2(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i4, int i5, int i6) {
        T1();
        int iM = this.f1750u.m();
        int i7 = this.f1750u.i();
        int i8 = i5 > i4 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i4 != i5) {
            View viewI = I(i4);
            int iH0 = h0(viewI);
            if (iH0 >= 0 && iH0 < i6 && Z2(vVar, a0Var, iH0) == 0) {
                if (((RecyclerView.p) viewI.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = viewI;
                    }
                } else {
                    if (this.f1750u.g(viewI) < i7 && this.f1750u.d(viewI) >= iM) {
                        return viewI;
                    }
                    if (view == null) {
                        view = viewI;
                    }
                }
            }
            i4 += i8;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int k0(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.f1748s == 0) {
            return this.J;
        }
        if (a0Var.b() < 1) {
            return 0;
        }
        return Y2(vVar, a0Var, a0Var.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean m(RecyclerView.p pVar) {
        return pVar instanceof b;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int r(RecyclerView.a0 a0Var) {
        return this.Q ? S2(a0Var) : super.r(a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int s(RecyclerView.a0 a0Var) {
        return this.Q ? T2(a0Var) : super.s(a0Var);
    }

    /* JADX WARN: Code duplicated, block: B:98:0x0242  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v19 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void s2(RecyclerView.v vVar, RecyclerView.a0 a0Var, LinearLayoutManager.c cVar, LinearLayoutManager.b bVar) {
        int i4;
        int iF;
        int i5;
        int i6;
        int i7;
        int iF2;
        int iF3;
        int i8;
        int iK;
        int iK2;
        View viewD;
        int iL = this.f1750u.l();
        ?? r5 = 0;
        boolean z4 = iL != 1073741824;
        int i9 = J() > 0 ? this.K[this.J] : 0;
        if (z4) {
            f3();
        }
        boolean z5 = cVar.f1769e == 1;
        int iZ2 = this.J;
        if (!z5) {
            iZ2 = Z2(vVar, a0Var, cVar.f1768d) + a3(vVar, a0Var, cVar.f1768d);
        }
        int i10 = 0;
        while (i10 < this.J && cVar.c(a0Var) && iZ2 > 0) {
            int i11 = cVar.f1768d;
            int iA3 = a3(vVar, a0Var, i11);
            if (iA3 > this.J) {
                throw new IllegalArgumentException("Item at position " + i11 + " requires " + iA3 + " spans but GridLayoutManager has only " + this.J + " spans.");
            }
            iZ2 -= iA3;
            if (iZ2 < 0 || (viewD = cVar.d(vVar)) == null) {
                break;
            }
            this.L[i10] = viewD;
            i10++;
        }
        if (i10 == 0) {
            bVar.f1762b = true;
            return;
        }
        float f4 = 0.0f;
        N2(vVar, a0Var, i10, z5);
        int i12 = 0;
        int i13 = 0;
        while (i12 < i10) {
            View view = this.L[i12];
            if (cVar.f1776l == null) {
                if (z5) {
                    d(view);
                } else {
                    e(view, r5);
                }
            } else if (z5) {
                b(view);
            } else {
                c(view, r5);
            }
            j(view, this.P);
            c3(view, iL, r5);
            int iE = this.f1750u.e(view);
            if (iE > i13) {
                i13 = iE;
            }
            float f5 = (this.f1750u.f(view) * 1.0f) / ((b) view.getLayoutParams()).f1743f;
            if (f5 > f4) {
                f4 = f5;
            }
            i12++;
            r5 = 0;
        }
        if (z4) {
            b3(f4, i9);
            i13 = 0;
            for (int i14 = 0; i14 < i10; i14++) {
                View view2 = this.L[i14];
                c3(view2, 1073741824, true);
                int iE2 = this.f1750u.e(view2);
                if (iE2 > i13) {
                    i13 = iE2;
                }
            }
        }
        for (int i15 = 0; i15 < i10; i15++) {
            View view3 = this.L[i15];
            if (this.f1750u.e(view3) != i13) {
                b bVar2 = (b) view3.getLayoutParams();
                Rect rect = bVar2.f1867b;
                int i16 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar2).topMargin + ((ViewGroup.MarginLayoutParams) bVar2).bottomMargin;
                int i17 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar2).leftMargin + ((ViewGroup.MarginLayoutParams) bVar2).rightMargin;
                int iW2 = W2(bVar2.f1742e, bVar2.f1743f);
                if (this.f1748s == 1) {
                    iK2 = RecyclerView.o.K(iW2, 1073741824, i17, ((ViewGroup.MarginLayoutParams) bVar2).width, false);
                    iK = View.MeasureSpec.makeMeasureSpec(i13 - i16, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i13 - i17, 1073741824);
                    iK = RecyclerView.o.K(iW2, 1073741824, i16, ((ViewGroup.MarginLayoutParams) bVar2).height, false);
                    iK2 = iMakeMeasureSpec;
                }
                d3(view3, iK2, iK, true);
            }
        }
        int i18 = 0;
        bVar.f1761a = i13;
        if (this.f1748s == 1) {
            if (cVar.f1770f == -1) {
                i5 = cVar.f1766b;
                i6 = i5 - i13;
            } else {
                int i19 = cVar.f1766b;
                i6 = i19;
                i5 = i13 + i19;
            }
            i4 = 0;
            iF = 0;
        } else if (cVar.f1770f == -1) {
            int i20 = cVar.f1766b;
            iF = i20 - i13;
            i6 = 0;
            i4 = i20;
            i5 = 0;
        } else {
            int i21 = cVar.f1766b;
            i4 = i13 + i21;
            iF = i21;
            i5 = 0;
            i6 = 0;
        }
        while (i18 < i10) {
            View view4 = this.L[i18];
            b bVar3 = (b) view4.getLayoutParams();
            if (this.f1748s == 1) {
                if (q2()) {
                    int iE0 = e0() + this.K[this.J - bVar3.f1742e];
                    iF = iE0 - this.f1750u.f(view4);
                    iF3 = i5;
                    iF2 = iE0;
                    i7 = i6;
                } else {
                    int iE1 = e0() + this.K[bVar3.f1742e];
                    iF3 = i5;
                    i8 = iE1;
                    i7 = i6;
                    iF2 = this.f1750u.f(view4) + iE1;
                }
                z0(view4, i8, i7, iF2, iF3);
                if (bVar3.c() || bVar3.b()) {
                    bVar.f1763c = true;
                }
                bVar.f1764d |= view4.hasFocusable();
                i18++;
                i5 = iF3;
                i4 = iF2;
                i6 = i7;
                iF = i8;
            } else {
                int iG0 = g0() + this.K[bVar3.f1742e];
                i7 = iG0;
                iF2 = i4;
                iF3 = this.f1750u.f(view4) + iG0;
            }
            i8 = iF;
            z0(view4, i8, i7, iF2, iF3);
            if (bVar3.c()) {
                bVar.f1763c = true;
            } else {
                bVar.f1763c = true;
            }
            bVar.f1764d |= view4.hasFocusable();
            i18++;
            i5 = iF3;
            i4 = iF2;
            i6 = i7;
            iF = i8;
        }
        Arrays.fill(this.L, (Object) null);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int u(RecyclerView.a0 a0Var) {
        return this.Q ? S2(a0Var) : super.u(a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void u2(RecyclerView.v vVar, RecyclerView.a0 a0Var, LinearLayoutManager.a aVar, int i4) {
        super.u2(vVar, a0Var, aVar, i4);
        f3();
        if (a0Var.b() > 0 && !a0Var.e()) {
            U2(vVar, a0Var, aVar, i4);
        }
        V2();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int v(RecyclerView.a0 a0Var) {
        return this.Q ? T2(a0Var) : super.v(a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int w1(int i4, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        f3();
        V2();
        return super.w1(i4, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int y1(int i4, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        f3();
        V2();
        return super.y1(i4, vVar, a0Var);
    }
}
