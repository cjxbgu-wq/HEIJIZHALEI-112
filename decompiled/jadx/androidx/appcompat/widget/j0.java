package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class j0 implements g.e {
    private static Method I;
    private static Method J;
    private final e A;
    private final c B;
    private Runnable C;
    final Handler D;
    private final Rect E;
    private Rect F;
    private boolean G;
    PopupWindow H;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f1046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ListAdapter f1047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    f0 f1048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1050f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1051g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1052h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1053i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f1054j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f1055k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f1056l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f1057m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f1058n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f1059o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f1060p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f1061q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f1062r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f1063s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private DataSetObserver f1064t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private View f1065u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Drawable f1066v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private AdapterView.OnItemClickListener f1067w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private AdapterView.OnItemSelectedListener f1068x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final g f1069y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final f f1070z;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewS = j0.this.s();
            if (viewS == null || viewS.getWindowToken() == null) {
                return;
            }
            j0.this.show();
        }
    }

    class b implements AdapterView.OnItemSelectedListener {
        b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i4, long j4) {
            f0 f0Var;
            if (i4 == -1 || (f0Var = j0.this.f1048d) == null) {
                return;
            }
            f0Var.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    private class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j0.this.q();
        }
    }

    private class d extends DataSetObserver {
        d() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (j0.this.b()) {
                j0.this.show();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            j0.this.dismiss();
        }
    }

    private class e implements AbsListView.OnScrollListener {
        e() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i4, int i5, int i6) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i4) {
            if (i4 != 1 || j0.this.z() || j0.this.H.getContentView() == null) {
                return;
            }
            j0 j0Var = j0.this;
            j0Var.D.removeCallbacks(j0Var.f1069y);
            j0.this.f1069y.run();
        }
    }

    private class f implements View.OnTouchListener {
        f() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x4 = (int) motionEvent.getX();
            int y4 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = j0.this.H) != null && popupWindow.isShowing() && x4 >= 0 && x4 < j0.this.H.getWidth() && y4 >= 0 && y4 < j0.this.H.getHeight()) {
                j0 j0Var = j0.this;
                j0Var.D.postDelayed(j0Var.f1069y, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            j0 j0Var2 = j0.this;
            j0Var2.D.removeCallbacks(j0Var2.f1069y);
            return false;
        }
    }

    private class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f0 f0Var = j0.this.f1048d;
            if (f0Var == null || !y.p.G(f0Var) || j0.this.f1048d.getCount() <= j0.this.f1048d.getChildCount()) {
                return;
            }
            int childCount = j0.this.f1048d.getChildCount();
            j0 j0Var = j0.this;
            if (childCount <= j0Var.f1061q) {
                j0Var.H.setInputMethodMode(2);
                j0.this.show();
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                I = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                J = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public j0(Context context) {
        this(context, null, a.a.D);
    }

    public j0(Context context, AttributeSet attributeSet, int i4) {
        this(context, attributeSet, i4, 0);
    }

    public j0(Context context, AttributeSet attributeSet, int i4, int i5) {
        this.f1049e = -2;
        this.f1050f = -2;
        this.f1053i = 1002;
        this.f1055k = true;
        this.f1058n = 0;
        this.f1059o = false;
        this.f1060p = false;
        this.f1061q = Integer.MAX_VALUE;
        this.f1063s = 0;
        this.f1069y = new g();
        this.f1070z = new f();
        this.A = new e();
        this.B = new c();
        this.E = new Rect();
        this.f1046b = context;
        this.D = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.j.f205o1, i4, i5);
        this.f1051g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(a.j.f210p1, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(a.j.f215q1, 0);
        this.f1052h = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f1054j = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        q qVar = new q(context, attributeSet, i4, i5);
        this.H = qVar;
        qVar.setInputMethodMode(1);
    }

    private void B() {
        View view = this.f1062r;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f1062r);
            }
        }
    }

    private void M(boolean z4) {
        if (Build.VERSION.SDK_INT > 28) {
            this.H.setIsClippedToScreen(z4);
            return;
        }
        Method method = I;
        if (method != null) {
            try {
                method.invoke(this.H, Boolean.valueOf(z4));
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0140 A[PHI: r1
  0x0140: PHI (r1v1 int) = (r1v0 int), (r1v6 int) binds: [B:45:0x0133, B:47:0x0137] A[DONT_GENERATE, DONT_INLINE]] */
    private int p() {
        int measuredHeight;
        int i4;
        int iMakeMeasureSpec;
        View view;
        int i5;
        f0 f0Var = this.f1048d;
        int i6 = RecyclerView.UNDEFINED_DURATION;
        if (f0Var == null) {
            Context context = this.f1046b;
            this.C = new a();
            f0 f0VarR = r(context, !this.G);
            this.f1048d = f0VarR;
            Drawable drawable = this.f1066v;
            if (drawable != null) {
                f0VarR.setSelector(drawable);
            }
            this.f1048d.setAdapter(this.f1047c);
            this.f1048d.setOnItemClickListener(this.f1067w);
            this.f1048d.setFocusable(true);
            this.f1048d.setFocusableInTouchMode(true);
            this.f1048d.setOnItemSelectedListener(new b());
            this.f1048d.setOnScrollListener(this.A);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f1068x;
            if (onItemSelectedListener != null) {
                this.f1048d.setOnItemSelectedListener(onItemSelectedListener);
            }
            f0 f0Var2 = this.f1048d;
            View view2 = this.f1062r;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i7 = this.f1063s;
                if (i7 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(f0Var2, layoutParams);
                } else if (i7 != 1) {
                    Log.e("ListPopupWindow", "Invalid hint position " + this.f1063s);
                } else {
                    linearLayout.addView(f0Var2, layoutParams);
                    linearLayout.addView(view2);
                }
                int i8 = this.f1050f;
                if (i8 >= 0) {
                    i5 = Integer.MIN_VALUE;
                } else {
                    i8 = 0;
                    i5 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i8, i5), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
                view = f0Var2;
            }
            this.H.setContentView(view);
        } else {
            View view3 = this.f1062r;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.H.getBackground();
        if (background != null) {
            background.getPadding(this.E);
            Rect rect = this.E;
            int i9 = rect.top;
            i4 = rect.bottom + i9;
            if (!this.f1054j) {
                this.f1052h = -i9;
            }
        } else {
            this.E.setEmpty();
            i4 = 0;
        }
        int iT = t(s(), this.f1052h, this.H.getInputMethodMode() == 2);
        if (this.f1059o || this.f1049e == -1) {
            return iT + i4;
        }
        int i10 = this.f1050f;
        if (i10 != -2) {
            i6 = 1073741824;
            if (i10 != -1) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
            } else {
                int i11 = this.f1046b.getResources().getDisplayMetrics().widthPixels;
                Rect rect2 = this.E;
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11 - (rect2.left + rect2.right), i6);
            }
        } else {
            int i12 = this.f1046b.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.E;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12 - (rect3.left + rect3.right), i6);
        }
        int iD = this.f1048d.d(iMakeMeasureSpec, 0, -1, iT - measuredHeight, -1);
        if (iD > 0) {
            measuredHeight += i4 + this.f1048d.getPaddingTop() + this.f1048d.getPaddingBottom();
        }
        return iD + measuredHeight;
    }

    private int t(View view, int i4, boolean z4) {
        return this.H.getMaxAvailableHeight(view, i4, z4);
    }

    public boolean A() {
        return this.G;
    }

    public void C(View view) {
        this.f1065u = view;
    }

    public void D(int i4) {
        this.H.setAnimationStyle(i4);
    }

    public void E(int i4) {
        Drawable background = this.H.getBackground();
        if (background == null) {
            P(i4);
            return;
        }
        background.getPadding(this.E);
        Rect rect = this.E;
        this.f1050f = rect.left + rect.right + i4;
    }

    public void F(int i4) {
        this.f1058n = i4;
    }

    public void G(Rect rect) {
        this.F = rect != null ? new Rect(rect) : null;
    }

    public void H(int i4) {
        this.H.setInputMethodMode(i4);
    }

    public void I(boolean z4) {
        this.G = z4;
        this.H.setFocusable(z4);
    }

    public void J(PopupWindow.OnDismissListener onDismissListener) {
        this.H.setOnDismissListener(onDismissListener);
    }

    public void K(AdapterView.OnItemClickListener onItemClickListener) {
        this.f1067w = onItemClickListener;
    }

    public void L(boolean z4) {
        this.f1057m = true;
        this.f1056l = z4;
    }

    public void N(int i4) {
        this.f1063s = i4;
    }

    public void O(int i4) {
        f0 f0Var = this.f1048d;
        if (!b() || f0Var == null) {
            return;
        }
        f0Var.setListSelectionHidden(false);
        f0Var.setSelection(i4);
        if (f0Var.getChoiceMode() != 0) {
            f0Var.setItemChecked(i4, true);
        }
    }

    public void P(int i4) {
        this.f1050f = i4;
    }

    @Override // g.e
    public boolean b() {
        return this.H.isShowing();
    }

    public void c(Drawable drawable) {
        this.H.setBackgroundDrawable(drawable);
    }

    public void d(int i4) {
        this.f1051g = i4;
    }

    @Override // g.e
    public void dismiss() {
        this.H.dismiss();
        B();
        this.H.setContentView(null);
        this.f1048d = null;
        this.D.removeCallbacks(this.f1069y);
    }

    public int e() {
        return this.f1051g;
    }

    public int g() {
        if (this.f1054j) {
            return this.f1052h;
        }
        return 0;
    }

    public Drawable i() {
        return this.H.getBackground();
    }

    @Override // g.e
    public ListView k() {
        return this.f1048d;
    }

    public void m(int i4) {
        this.f1052h = i4;
        this.f1054j = true;
    }

    public void n(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f1064t;
        if (dataSetObserver == null) {
            this.f1064t = new d();
        } else {
            ListAdapter listAdapter2 = this.f1047c;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f1047c = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f1064t);
        }
        f0 f0Var = this.f1048d;
        if (f0Var != null) {
            f0Var.setAdapter(this.f1047c);
        }
    }

    public void q() {
        f0 f0Var = this.f1048d;
        if (f0Var != null) {
            f0Var.setListSelectionHidden(true);
            f0Var.requestLayout();
        }
    }

    f0 r(Context context, boolean z4) {
        return new f0(context, z4);
    }

    public View s() {
        return this.f1065u;
    }

    @Override // g.e
    public void show() {
        int iP = p();
        boolean z4 = z();
        androidx.core.widget.h.b(this.H, this.f1053i);
        if (this.H.isShowing()) {
            if (y.p.G(s())) {
                int width = this.f1050f;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = s().getWidth();
                }
                int i4 = this.f1049e;
                if (i4 == -1) {
                    if (!z4) {
                        iP = -1;
                    }
                    if (z4) {
                        this.H.setWidth(this.f1050f == -1 ? -1 : 0);
                        this.H.setHeight(0);
                    } else {
                        this.H.setWidth(this.f1050f == -1 ? -1 : 0);
                        this.H.setHeight(-1);
                    }
                } else if (i4 != -2) {
                    iP = i4;
                }
                this.H.setOutsideTouchable((this.f1060p || this.f1059o) ? false : true);
                this.H.update(s(), this.f1051g, this.f1052h, width < 0 ? -1 : width, iP < 0 ? -1 : iP);
                return;
            }
            return;
        }
        int width2 = this.f1050f;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = s().getWidth();
        }
        int i5 = this.f1049e;
        if (i5 == -1) {
            iP = -1;
        } else if (i5 != -2) {
            iP = i5;
        }
        this.H.setWidth(width2);
        this.H.setHeight(iP);
        M(true);
        this.H.setOutsideTouchable((this.f1060p || this.f1059o) ? false : true);
        this.H.setTouchInterceptor(this.f1070z);
        if (this.f1057m) {
            androidx.core.widget.h.a(this.H, this.f1056l);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = J;
            if (method != null) {
                try {
                    method.invoke(this.H, this.F);
                } catch (Exception e4) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e4);
                }
            }
        } else {
            this.H.setEpicenterBounds(this.F);
        }
        androidx.core.widget.h.c(this.H, s(), this.f1051g, this.f1052h, this.f1058n);
        this.f1048d.setSelection(-1);
        if (!this.G || this.f1048d.isInTouchMode()) {
            q();
        }
        if (this.G) {
            return;
        }
        this.D.post(this.B);
    }

    public Object u() {
        if (b()) {
            return this.f1048d.getSelectedItem();
        }
        return null;
    }

    public long v() {
        if (b()) {
            return this.f1048d.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    public int w() {
        if (b()) {
            return this.f1048d.getSelectedItemPosition();
        }
        return -1;
    }

    public View x() {
        if (b()) {
            return this.f1048d.getSelectedView();
        }
        return null;
    }

    public int y() {
        return this.f1050f;
    }

    public boolean z() {
        return this.H.getInputMethodMode() == 2;
    }
}
