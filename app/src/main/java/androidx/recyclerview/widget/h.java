package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class h extends n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private j f2072d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private j f2073e;

    private float m(RecyclerView.o oVar, j jVar) {
        int iJ = oVar.J();
        if (iJ == 0) {
            return 1.0f;
        }
        View view = null;
        int i4 = Integer.MIN_VALUE;
        int i5 = Integer.MAX_VALUE;
        View view2 = null;
        for (int i6 = 0; i6 < iJ; i6++) {
            View viewI = oVar.I(i6);
            int iH0 = oVar.h0(viewI);
            if (iH0 != -1) {
                if (iH0 < i5) {
                    view = viewI;
                    i5 = iH0;
                }
                if (iH0 > i4) {
                    view2 = viewI;
                    i4 = iH0;
                }
            }
        }
        if (view == null || view2 == null) {
            return 1.0f;
        }
        int iMax = Math.max(jVar.d(view), jVar.d(view2)) - Math.min(jVar.g(view), jVar.g(view2));
        if (iMax == 0) {
            return 1.0f;
        }
        return (iMax * 1.0f) / ((i4 - i5) + 1);
    }

    private int n(RecyclerView.o oVar, View view, j jVar) {
        return (jVar.g(view) + (jVar.e(view) / 2)) - (jVar.m() + (jVar.n() / 2));
    }

    private int o(RecyclerView.o oVar, j jVar, int i4, int i5) {
        int[] iArrD = d(i4, i5);
        float fM = m(oVar, jVar);
        if (fM <= 0.0f) {
            return 0;
        }
        return Math.round((Math.abs(iArrD[0]) > Math.abs(iArrD[1]) ? iArrD[0] : iArrD[1]) / fM);
    }

    private View p(RecyclerView.o oVar, j jVar) {
        int iJ = oVar.J();
        View view = null;
        if (iJ == 0) {
            return null;
        }
        int iM = jVar.m() + (jVar.n() / 2);
        int i4 = Integer.MAX_VALUE;
        for (int i5 = 0; i5 < iJ; i5++) {
            View viewI = oVar.I(i5);
            int iAbs = Math.abs((jVar.g(viewI) + (jVar.e(viewI) / 2)) - iM);
            if (iAbs < i4) {
                view = viewI;
                i4 = iAbs;
            }
        }
        return view;
    }

    private j q(RecyclerView.o oVar) {
        j jVar = this.f2073e;
        if (jVar == null || jVar.f2075a != oVar) {
            this.f2073e = j.a(oVar);
        }
        return this.f2073e;
    }

    private j r(RecyclerView.o oVar) {
        j jVar = this.f2072d;
        if (jVar == null || jVar.f2075a != oVar) {
            this.f2072d = j.c(oVar);
        }
        return this.f2072d;
    }

    @Override // androidx.recyclerview.widget.n
    public int[] c(RecyclerView.o oVar, View view) {
        int[] iArr = new int[2];
        if (oVar.k()) {
            iArr[0] = n(oVar, view, q(oVar));
        } else {
            iArr[0] = 0;
        }
        if (oVar.l()) {
            iArr[1] = n(oVar, view, r(oVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.n
    public View h(RecyclerView.o oVar) {
        j jVarQ;
        if (oVar.l()) {
            jVarQ = r(oVar);
        } else {
            if (!oVar.k()) {
                return null;
            }
            jVarQ = q(oVar);
        }
        return p(oVar, jVarQ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.n
    public int i(RecyclerView.o oVar, int i4, int i5) {
        int iY;
        View viewH;
        int iH0;
        int i6;
        PointF pointFA;
        int iO;
        int iO2;
        if (!(oVar instanceof RecyclerView.z.b) || (iY = oVar.Y()) == 0 || (viewH = h(oVar)) == null || (iH0 = oVar.h0(viewH)) == -1 || (pointFA = ((RecyclerView.z.b) oVar).a((i6 = iY - 1))) == null) {
            return -1;
        }
        if (oVar.k()) {
            iO = o(oVar, q(oVar), i4, 0);
            if (pointFA.x < 0.0f) {
                iO = -iO;
            }
        } else {
            iO = 0;
        }
        if (oVar.l()) {
            iO2 = o(oVar, r(oVar), 0, i5);
            if (pointFA.y < 0.0f) {
                iO2 = -iO2;
            }
        } else {
            iO2 = 0;
        }
        if (oVar.l()) {
            iO = iO2;
        }
        if (iO == 0) {
            return -1;
        }
        int i7 = iH0 + iO;
        int i8 = i7 >= 0 ? i7 : 0;
        return i8 >= iY ? i6 : i8;
    }
}
