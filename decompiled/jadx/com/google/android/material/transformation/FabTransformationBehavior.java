package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;
import m0.f;
import n0.h;
import n0.i;
import n0.j;
import y.p;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rect f3347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final RectF f3348d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RectF f3349e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f3350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f3351g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f3352h;

    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f3353a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f3354b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f3355c;

        a(boolean z4, View view, View view2) {
            this.f3353a = z4;
            this.f3354b = view;
            this.f3355c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f3353a) {
                return;
            }
            this.f3354b.setVisibility(4);
            this.f3355c.setAlpha(1.0f);
            this.f3355c.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f3353a) {
                this.f3354b.setVisibility(0);
                this.f3355c.setAlpha(0.0f);
                this.f3355c.setVisibility(4);
            }
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f3357a;

        b(View view) {
            this.f3357a = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f3357a.invalidate();
        }
    }

    class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ q0.d f3359a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Drawable f3360b;

        c(q0.d dVar, Drawable drawable) {
            this.f3359a = dVar;
            this.f3360b = drawable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3359a.setCircularRevealOverlayDrawable(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f3359a.setCircularRevealOverlayDrawable(this.f3360b);
        }
    }

    class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ q0.d f3362a;

        d(q0.d dVar) {
            this.f3362a = dVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            q0.d.e revealInfo = this.f3362a.getRevealInfo();
            revealInfo.f5532c = Float.MAX_VALUE;
            this.f3362a.setRevealInfo(revealInfo);
        }
    }

    protected static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public h f3364a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public j f3365b;

        protected e() {
        }
    }

    public FabTransformationBehavior() {
        this.f3347c = new Rect();
        this.f3348d = new RectF();
        this.f3349e = new RectF();
        this.f3350f = new int[2];
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3347c = new Rect();
        this.f3348d = new RectF();
        this.f3349e = new RectF();
        this.f3350f = new int[2];
    }

    private ViewGroup K(View view) {
        View viewFindViewById = view.findViewById(f.f5001n);
        if (viewFindViewById != null) {
            return f0(viewFindViewById);
        }
        return ((view instanceof f1.b) || (view instanceof f1.a)) ? f0(((ViewGroup) view).getChildAt(0)) : f0(view);
    }

    private void L(View view, e eVar, i iVar, i iVar2, float f4, float f5, float f6, float f7, RectF rectF) {
        float fS = S(eVar, iVar, f4, f6);
        float fS2 = S(eVar, iVar2, f5, f7);
        Rect rect = this.f3347c;
        view.getWindowVisibleDisplayFrame(rect);
        RectF rectF2 = this.f3348d;
        rectF2.set(rect);
        RectF rectF3 = this.f3349e;
        T(view, rectF3);
        rectF3.offset(fS, fS2);
        rectF3.intersect(rectF2);
        rectF.set(rectF3);
    }

    private void M(View view, RectF rectF) {
        T(view, rectF);
        rectF.offset(this.f3351g, this.f3352h);
    }

    private Pair<i, i> N(float f4, float f5, boolean z4, e eVar) {
        i iVarE;
        h hVar;
        String str;
        if (f4 == 0.0f || f5 == 0.0f) {
            iVarE = eVar.f3364a.e("translationXLinear");
            hVar = eVar.f3364a;
            str = "translationYLinear";
        } else if ((!z4 || f5 >= 0.0f) && (z4 || f5 <= 0.0f)) {
            iVarE = eVar.f3364a.e("translationXCurveDownwards");
            hVar = eVar.f3364a;
            str = "translationYCurveDownwards";
        } else {
            iVarE = eVar.f3364a.e("translationXCurveUpwards");
            hVar = eVar.f3364a;
            str = "translationYCurveUpwards";
        }
        return new Pair<>(iVarE, hVar.e(str));
    }

    private float O(View view, View view2, j jVar) {
        RectF rectF = this.f3348d;
        RectF rectF2 = this.f3349e;
        M(view, rectF);
        T(view2, rectF2);
        rectF2.offset(-Q(view, view2, jVar), 0.0f);
        return rectF.centerX() - rectF2.left;
    }

    private float P(View view, View view2, j jVar) {
        RectF rectF = this.f3348d;
        RectF rectF2 = this.f3349e;
        M(view, rectF);
        T(view2, rectF2);
        rectF2.offset(0.0f, -R(view, view2, jVar));
        return rectF.centerY() - rectF2.top;
    }

    private float Q(View view, View view2, j jVar) {
        float fCenterX;
        float fCenterX2;
        float f4;
        RectF rectF = this.f3348d;
        RectF rectF2 = this.f3349e;
        M(view, rectF);
        T(view2, rectF2);
        int i4 = jVar.f5258a & 7;
        if (i4 == 1) {
            fCenterX = rectF2.centerX();
            fCenterX2 = rectF.centerX();
        } else {
            if (i4 != 3) {
                if (i4 != 5) {
                    f4 = 0.0f;
                } else {
                    fCenterX = rectF2.right;
                    fCenterX2 = rectF.right;
                }
                return f4 + jVar.f5259b;
            }
            fCenterX = rectF2.left;
            fCenterX2 = rectF.left;
        }
        f4 = fCenterX - fCenterX2;
        return f4 + jVar.f5259b;
    }

    private float R(View view, View view2, j jVar) {
        float fCenterY;
        float fCenterY2;
        float f4;
        RectF rectF = this.f3348d;
        RectF rectF2 = this.f3349e;
        M(view, rectF);
        T(view2, rectF2);
        int i4 = jVar.f5258a & 112;
        if (i4 == 16) {
            fCenterY = rectF2.centerY();
            fCenterY2 = rectF.centerY();
        } else {
            if (i4 != 48) {
                if (i4 != 80) {
                    f4 = 0.0f;
                } else {
                    fCenterY = rectF2.bottom;
                    fCenterY2 = rectF.bottom;
                }
                return f4 + jVar.f5260c;
            }
            fCenterY = rectF2.top;
            fCenterY2 = rectF.top;
        }
        f4 = fCenterY - fCenterY2;
        return f4 + jVar.f5260c;
    }

    private float S(e eVar, i iVar, float f4, float f5) {
        long jC = iVar.c();
        long jD = iVar.d();
        i iVarE = eVar.f3364a.e("expansion");
        return n0.a.a(f4, f5, iVar.e().getInterpolation((((iVarE.c() + iVarE.d()) + 17) - jC) / jD));
    }

    private void T(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.f3350f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    private void U(View view, View view2, boolean z4, boolean z5, e eVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ViewGroup viewGroupK;
        ObjectAnimator objectAnimatorOfFloat;
        if (view2 instanceof ViewGroup) {
            if (((view2 instanceof q0.d) && q0.c.f5525a == 0) || (viewGroupK = K(view2)) == null) {
                return;
            }
            if (z4) {
                if (!z5) {
                    n0.d.f5244a.set(viewGroupK, Float.valueOf(0.0f));
                }
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroupK, n0.d.f5244a, 1.0f);
            } else {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroupK, n0.d.f5244a, 0.0f);
            }
            eVar.f3364a.e("contentFade").a(objectAnimatorOfFloat);
            list.add(objectAnimatorOfFloat);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void V(View view, View view2, boolean z4, boolean z5, e eVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfInt;
        if (view2 instanceof q0.d) {
            q0.d dVar = (q0.d) view2;
            int iD0 = d0(view);
            int i4 = 16777215 & iD0;
            if (z4) {
                if (!z5) {
                    dVar.setCircularRevealScrimColor(iD0);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(dVar, q0.d.C0070d.f5529a, i4);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(dVar, q0.d.C0070d.f5529a, iD0);
            }
            objectAnimatorOfInt.setEvaluator(n0.c.b());
            eVar.f3364a.e("color").a(objectAnimatorOfInt);
            list.add(objectAnimatorOfInt);
        }
    }

    private void W(View view, View view2, boolean z4, e eVar, List<Animator> list) {
        float fQ = Q(view, view2, eVar.f3365b);
        float fR = R(view, view2, eVar.f3365b);
        Pair<i, i> pairN = N(fQ, fR, z4, eVar);
        i iVar = (i) pairN.first;
        i iVar2 = (i) pairN.second;
        Property property = View.TRANSLATION_X;
        float[] fArr = new float[1];
        if (!z4) {
            fQ = this.f3351g;
        }
        fArr[0] = fQ;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr);
        Property property2 = View.TRANSLATION_Y;
        float[] fArr2 = new float[1];
        if (!z4) {
            fR = this.f3352h;
        }
        fArr2[0] = fR;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fArr2);
        iVar.a(objectAnimatorOfFloat);
        iVar2.a(objectAnimatorOfFloat2);
        list.add(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat2);
    }

    @TargetApi(21)
    private void X(View view, View view2, boolean z4, boolean z5, e eVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfFloat;
        float fP = p.p(view2) - p.p(view);
        if (z4) {
            if (!z5) {
                view2.setTranslationZ(-fP);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -fP);
        }
        eVar.f3364a.e("elevation").a(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void Y(View view, View view2, boolean z4, boolean z5, e eVar, float f4, float f5, List<Animator> list, List<Animator.AnimatorListener> list2) {
        Animator animatorA;
        if (view2 instanceof q0.d) {
            q0.d dVar = (q0.d) view2;
            float fO = O(view, view2, eVar.f3365b);
            float fP = P(view, view2, eVar.f3365b);
            ((FloatingActionButton) view).i(this.f3347c);
            float fWidth = this.f3347c.width() / 2.0f;
            i iVarE = eVar.f3364a.e("expansion");
            if (z4) {
                if (!z5) {
                    dVar.setRevealInfo(new q0.d.e(fO, fP, fWidth));
                }
                if (z5) {
                    fWidth = dVar.getRevealInfo().f5532c;
                }
                animatorA = q0.a.a(dVar, fO, fP, w0.a.b(fO, fP, 0.0f, 0.0f, f4, f5));
                animatorA.addListener(new d(dVar));
                b0(view2, iVarE.c(), (int) fO, (int) fP, fWidth, list);
            } else {
                float f6 = dVar.getRevealInfo().f5532c;
                Animator animatorA2 = q0.a.a(dVar, fO, fP, fWidth);
                int i4 = (int) fO;
                int i5 = (int) fP;
                b0(view2, iVarE.c(), i4, i5, f6, list);
                a0(view2, iVarE.c(), iVarE.d(), eVar.f3364a.f(), i4, i5, fWidth, list);
                animatorA = animatorA2;
            }
            iVarE.a(animatorA);
            list.add(animatorA);
            list2.add(q0.a.b(dVar));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void Z(View view, View view2, boolean z4, boolean z5, e eVar, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfInt;
        if ((view2 instanceof q0.d) && (view instanceof ImageView)) {
            q0.d dVar = (q0.d) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable == null) {
                return;
            }
            drawable.mutate();
            if (z4) {
                if (!z5) {
                    drawable.setAlpha(255);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(drawable, n0.e.f5245b, 0);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(drawable, n0.e.f5245b, 255);
            }
            objectAnimatorOfInt.addUpdateListener(new b(view2));
            eVar.f3364a.e("iconFade").a(objectAnimatorOfInt);
            list.add(objectAnimatorOfInt);
            list2.add(new c(dVar, drawable));
        }
    }

    private void a0(View view, long j4, long j5, long j6, int i4, int i5, float f4, List<Animator> list) {
        long j7 = j4 + j5;
        if (j7 < j6) {
            Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, i4, i5, f4, f4);
            animatorCreateCircularReveal.setStartDelay(j7);
            animatorCreateCircularReveal.setDuration(j6 - j7);
            list.add(animatorCreateCircularReveal);
        }
    }

    private void b0(View view, long j4, int i4, int i5, float f4, List<Animator> list) {
        if (j4 > 0) {
            Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, i4, i5, f4, f4);
            animatorCreateCircularReveal.setStartDelay(0L);
            animatorCreateCircularReveal.setDuration(j4);
            list.add(animatorCreateCircularReveal);
        }
    }

    private void c0(View view, View view2, boolean z4, boolean z5, e eVar, List<Animator> list, List<Animator.AnimatorListener> list2, RectF rectF) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        float fQ = Q(view, view2, eVar.f3365b);
        float fR = R(view, view2, eVar.f3365b);
        Pair<i, i> pairN = N(fQ, fR, z4, eVar);
        i iVar = (i) pairN.first;
        i iVar2 = (i) pairN.second;
        if (z4) {
            if (!z5) {
                view2.setTranslationX(-fQ);
                view2.setTranslationY(-fR);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            L(view2, eVar, iVar, iVar2, -fQ, -fR, 0.0f, 0.0f, rectF);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -fQ);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -fR);
        }
        iVar.a(objectAnimatorOfFloat);
        iVar2.a(objectAnimatorOfFloat2);
        list.add(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat2);
    }

    private int d0(View view) {
        ColorStateList colorStateListL = p.l(view);
        if (colorStateListL != null) {
            return colorStateListL.getColorForState(view.getDrawableState(), colorStateListL.getDefaultColor());
        }
        return 0;
    }

    private ViewGroup f0(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    protected AnimatorSet J(View view, View view2, boolean z4, boolean z5) {
        e eVarE0 = e0(view2.getContext(), z4);
        if (z4) {
            this.f3351g = view.getTranslationX();
            this.f3352h = view.getTranslationY();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        X(view, view2, z4, z5, eVarE0, arrayList, arrayList2);
        RectF rectF = this.f3348d;
        c0(view, view2, z4, z5, eVarE0, arrayList, arrayList2, rectF);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        W(view, view2, z4, eVarE0, arrayList);
        Z(view, view2, z4, z5, eVarE0, arrayList, arrayList2);
        Y(view, view2, z4, z5, eVarE0, fWidth, fHeight, arrayList, arrayList2);
        V(view, view2, z4, z5, eVarE0, arrayList, arrayList2);
        U(view, view2, z4, z5, eVarE0, arrayList, arrayList2);
        AnimatorSet animatorSet = new AnimatorSet();
        n0.b.a(animatorSet, arrayList);
        animatorSet.addListener(new a(z4, view2, view));
        int size = arrayList2.size();
        for (int i4 = 0; i4 < size; i4++) {
            animatorSet.addListener(arrayList2.get(i4));
        }
        return animatorSet;
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean e(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
        return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
    }

    protected abstract e e0(Context context, boolean z4);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void g(CoordinatorLayout.f fVar) {
        if (fVar.f1310h == 0) {
            fVar.f1310h = 80;
        }
    }
}
