package com.ashokvarma.bottomnavigation.behaviour;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.ashokvarma.bottomnavigation.BottomNavigationBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar$SnackbarLayout;
import d0.b;
import java.util.List;
import y.p;
import y.t;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class BottomNavBarFabBehaviour extends CoordinatorLayout.c<FloatingActionButton> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Interpolator f2524b = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    t f2525a;

    private void E(FloatingActionButton floatingActionButton) {
        t tVar = this.f2525a;
        if (tVar != null) {
            tVar.b();
            return;
        }
        t tVarC = p.c(floatingActionButton);
        this.f2525a = tVarC;
        tVarC.d(400L);
        this.f2525a.e(f2524b);
    }

    private float[] F(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton) {
        List<View> listS = coordinatorLayout.s(floatingActionButton);
        int size = listS.size();
        float fMin = 0.0f;
        float height = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            View view = listS.get(i4);
            if (view instanceof BottomNavigationBar) {
                height = view.getHeight();
                fMin = Math.min(fMin, view.getTranslationY() - height);
            }
        }
        return new float[]{fMin, height};
    }

    private float G(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton) {
        List<View> listS = coordinatorLayout.s(floatingActionButton);
        int size = listS.size();
        float fMin = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            View view = listS.get(i4);
            if ((view instanceof Snackbar$SnackbarLayout) && coordinatorLayout.g(floatingActionButton, view)) {
                fMin = Math.min(fMin, view.getTranslationY() - view.getHeight());
            }
        }
        return fMin;
    }

    private boolean H(View view) {
        return (view instanceof BottomNavigationBar) || (view instanceof Snackbar$SnackbarLayout);
    }

    private void M(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
        float fG = G(coordinatorLayout, floatingActionButton);
        float[] fArrF = F(coordinatorLayout, floatingActionButton);
        float f4 = fArrF[0];
        float f5 = fArrF[1];
        if (fG >= f4) {
            fG = f4;
        }
        float translationY = floatingActionButton.getTranslationY();
        E(floatingActionButton);
        if (!floatingActionButton.isShown() || Math.abs(translationY - fG) <= floatingActionButton.getHeight() * 0.667f) {
            floatingActionButton.setTranslationY(fG);
        } else {
            this.f2525a.k(fG).j();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public boolean e(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
        return H(view) || super.e(coordinatorLayout, floatingActionButton, view);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public boolean h(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
        if (!H(view)) {
            return super.h(coordinatorLayout, floatingActionButton, view);
        }
        M(coordinatorLayout, floatingActionButton, view);
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public void i(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
        if (H(view)) {
            M(coordinatorLayout, floatingActionButton, view);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public boolean l(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i4) {
        coordinatorLayout.J(floatingActionButton, i4);
        M(coordinatorLayout, floatingActionButton, null);
        return super.l(coordinatorLayout, floatingActionButton, i4);
    }
}
