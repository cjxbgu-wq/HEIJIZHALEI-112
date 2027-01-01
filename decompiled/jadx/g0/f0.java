package g0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public abstract class f0 extends l {
    private static final String[] L = {"android:visibility:visibility", "android:visibility:parent"};
    private int K = 3;

    class a extends m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f3812a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f3813b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f3814c;

        a(ViewGroup viewGroup, View view, View view2) {
            this.f3812a = viewGroup;
            this.f3813b = view;
            this.f3814c = view2;
        }

        @Override // g0.l.f
        public void c(l lVar) {
            this.f3814c.setTag(i.f3829a, null);
            v.a(this.f3812a).c(this.f3813b);
            lVar.Q(this);
        }

        @Override // g0.m, g0.l.f
        public void d(l lVar) {
            v.a(this.f3812a).c(this.f3813b);
        }

        @Override // g0.m, g0.l.f
        public void e(l lVar) {
            if (this.f3813b.getParent() == null) {
                v.a(this.f3812a).a(this.f3813b);
            } else {
                f0.this.f();
            }
        }
    }

    private static class b extends AnimatorListenerAdapter implements l.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f3816a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f3817b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ViewGroup f3818c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f3819d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f3820e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f3821f = false;

        b(View view, int i4, boolean z4) {
            this.f3816a = view;
            this.f3817b = i4;
            this.f3818c = (ViewGroup) view.getParent();
            this.f3819d = z4;
            g(true);
        }

        private void f() {
            if (!this.f3821f) {
                y.h(this.f3816a, this.f3817b);
                ViewGroup viewGroup = this.f3818c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            g(false);
        }

        private void g(boolean z4) {
            ViewGroup viewGroup;
            if (!this.f3819d || this.f3820e == z4 || (viewGroup = this.f3818c) == null) {
                return;
            }
            this.f3820e = z4;
            v.c(viewGroup, z4);
        }

        @Override // g0.l.f
        public void a(l lVar) {
        }

        @Override // g0.l.f
        public void b(l lVar) {
        }

        @Override // g0.l.f
        public void c(l lVar) {
            f();
            lVar.Q(this);
        }

        @Override // g0.l.f
        public void d(l lVar) {
            g(false);
        }

        @Override // g0.l.f
        public void e(l lVar) {
            g(true);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f3821f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            if (this.f3821f) {
                return;
            }
            y.h(this.f3816a, this.f3817b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (this.f3821f) {
                return;
            }
            y.h(this.f3816a, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f3822a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f3823b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f3824c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f3825d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ViewGroup f3826e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        ViewGroup f3827f;

        c() {
        }
    }

    private void d0(r rVar) {
        rVar.f3880a.put("android:visibility:visibility", Integer.valueOf(rVar.f3881b.getVisibility()));
        rVar.f3880a.put("android:visibility:parent", rVar.f3881b.getParent());
        int[] iArr = new int[2];
        rVar.f3881b.getLocationOnScreen(iArr);
        rVar.f3880a.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a3  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007d, code lost:
    
        if (r9 == 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008b, code lost:
    
        if (r0.f3826e == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a1, code lost:
    
        if (r0.f3824c == 0) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private c e0(r rVar, r rVar2) {
        c cVar = new c();
        cVar.f3822a = false;
        cVar.f3823b = false;
        if (rVar == null || !rVar.f3880a.containsKey("android:visibility:visibility")) {
            cVar.f3824c = -1;
            cVar.f3826e = null;
        } else {
            cVar.f3824c = ((Integer) rVar.f3880a.get("android:visibility:visibility")).intValue();
            cVar.f3826e = (ViewGroup) rVar.f3880a.get("android:visibility:parent");
        }
        if (rVar2 == null || !rVar2.f3880a.containsKey("android:visibility:visibility")) {
            cVar.f3825d = -1;
            cVar.f3827f = null;
        } else {
            cVar.f3825d = ((Integer) rVar2.f3880a.get("android:visibility:visibility")).intValue();
            cVar.f3827f = (ViewGroup) rVar2.f3880a.get("android:visibility:parent");
        }
        if (rVar != null && rVar2 != null) {
            int i4 = cVar.f3824c;
            int i5 = cVar.f3825d;
            if (i4 == i5 && cVar.f3826e == cVar.f3827f) {
                return cVar;
            }
            if (i4 != i5) {
                if (i4 == 0) {
                    cVar.f3823b = false;
                    cVar.f3822a = true;
                }
            } else if (cVar.f3827f == null) {
                cVar.f3823b = false;
                cVar.f3822a = true;
            }
        } else if (rVar == null && cVar.f3825d == 0) {
            cVar.f3823b = true;
            cVar.f3822a = true;
        } else if (rVar2 == null) {
        }
        return cVar;
    }

    @Override // g0.l
    public String[] E() {
        return L;
    }

    @Override // g0.l
    public boolean G(r rVar, r rVar2) {
        if (rVar == null && rVar2 == null) {
            return false;
        }
        if (rVar != null && rVar2 != null && rVar2.f3880a.containsKey("android:visibility:visibility") != rVar.f3880a.containsKey("android:visibility:visibility")) {
            return false;
        }
        c cVarE0 = e0(rVar, rVar2);
        if (cVarE0.f3822a) {
            return cVarE0.f3824c == 0 || cVarE0.f3825d == 0;
        }
        return false;
    }

    public abstract Animator f0(ViewGroup viewGroup, View view, r rVar, r rVar2);

    @Override // g0.l
    public void g(r rVar) {
        d0(rVar);
    }

    public Animator g0(ViewGroup viewGroup, r rVar, int i4, r rVar2, int i5) {
        if ((this.K & 1) != 1 || rVar2 == null) {
            return null;
        }
        if (rVar == null) {
            View view = (View) rVar2.f3881b.getParent();
            if (e0(u(view, false), F(view, false)).f3822a) {
                return null;
            }
        }
        return f0(viewGroup, rVar2.f3881b, rVar, rVar2);
    }

    public abstract Animator h0(ViewGroup viewGroup, View view, r rVar, r rVar2);

    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    public Animator i0(ViewGroup viewGroup, r rVar, int i4, r rVar2, int i5) {
        View view;
        boolean z4;
        boolean z5;
        View view2;
        if ((this.K & 2) != 2 || rVar == null) {
            return null;
        }
        View view3 = rVar.f3881b;
        View viewA = rVar2 != null ? rVar2.f3881b : null;
        int i6 = i.f3829a;
        View view4 = (View) view3.getTag(i6);
        if (view4 != null) {
            view2 = null;
            z5 = true;
        } else {
            if (viewA == null || viewA.getParent() == null) {
                if (viewA != null) {
                    view = null;
                    z4 = false;
                } else {
                    viewA = null;
                    view = null;
                    z4 = true;
                }
            } else if (i5 == 4 || view3 == viewA) {
                view = viewA;
                z4 = false;
                viewA = null;
            } else {
                viewA = null;
                view = null;
                z4 = true;
            }
            if (z4) {
                if (view3.getParent() != null) {
                    if (view3.getParent() instanceof View) {
                        View view5 = (View) view3.getParent();
                        if (e0(F(view5, true), u(view5, true)).f3822a) {
                            int id = view5.getId();
                            if (view5.getParent() != null || id == -1 || viewGroup.findViewById(id) == null || !this.f3856x) {
                            }
                        } else {
                            viewA = q.a(viewGroup, view3, view5);
                        }
                    }
                    z5 = false;
                    View view6 = view;
                    view4 = viewA;
                    view2 = view6;
                }
                view2 = view;
                z5 = false;
                view4 = view3;
            } else {
                z5 = false;
                View view7 = view;
                view4 = viewA;
                view2 = view7;
            }
        }
        if (view4 == null) {
            if (view2 == null) {
                return null;
            }
            int visibility = view2.getVisibility();
            y.h(view2, 0);
            Animator animatorH0 = h0(viewGroup, view2, rVar, rVar2);
            if (animatorH0 != null) {
                b bVar = new b(view2, i5, true);
                animatorH0.addListener(bVar);
                g0.a.a(animatorH0, bVar);
                a(bVar);
            } else {
                y.h(view2, visibility);
            }
            return animatorH0;
        }
        if (!z5) {
            int[] iArr = (int[]) rVar.f3880a.get("android:visibility:screenLocation");
            int i7 = iArr[0];
            int i8 = iArr[1];
            int[] iArr2 = new int[2];
            viewGroup.getLocationOnScreen(iArr2);
            view4.offsetLeftAndRight((i7 - iArr2[0]) - view4.getLeft());
            view4.offsetTopAndBottom((i8 - iArr2[1]) - view4.getTop());
            v.a(viewGroup).a(view4);
        }
        Animator animatorH1 = h0(viewGroup, view4, rVar, rVar2);
        if (!z5) {
            if (animatorH1 == null) {
                v.a(viewGroup).c(view4);
            } else {
                view3.setTag(i6, view4);
                a(new a(viewGroup, view4, view3));
            }
        }
        return animatorH1;
    }

    public void j0(int i4) {
        if ((i4 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.K = i4;
    }

    @Override // g0.l
    public void k(r rVar) {
        d0(rVar);
    }

    @Override // g0.l
    public Animator o(ViewGroup viewGroup, r rVar, r rVar2) {
        c cVarE0 = e0(rVar, rVar2);
        if (!cVarE0.f3822a) {
            return null;
        }
        if (cVarE0.f3826e == null && cVarE0.f3827f == null) {
            return null;
        }
        return cVarE0.f3823b ? g0(viewGroup, rVar, cVarE0.f3824c, rVar2, cVarE0.f3825d) : i0(viewGroup, rVar, cVarE0.f3824c, rVar2, cVarE0.f3825d);
    }
}
