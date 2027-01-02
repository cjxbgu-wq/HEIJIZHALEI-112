package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import pkg_y.k;
import pkg_y.l;
import pkg_y.m;
import pkg_y.n;
import pkg_y.p;
import pkg_y.x;

public class CoordinatorLayout extends ViewGroup implements k, l {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final String f1276v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final Class<?>[] f1277w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final ThreadLocal<Map<String, Constructor<c>>> f1278x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final Comparator<View> f1279y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final pkg_x.e<Rect> f1280z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<View> f1281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.coordinatorlayout.widget.a<View> f1282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<View> f1283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<View> f1284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Paint f1285f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f1286g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int[] f1287h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1288i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f1289j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int[] f1290k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View f1291l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f1292m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private g f1293n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f1294o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private x f1295p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f1296q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Drawable f1297r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    ViewGroup.OnHierarchyChangeListener f1298s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private n f1299t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final m f1300u;

    class a implements n {
        a() {
        }

        @Override // y.n
        public x a(View view, x xVar) {
            return CoordinatorLayout.this.X(xVar);
        }
    }

    public interface b {
        c getBehavior();
    }

    public static abstract class c<V extends View> {
        public c() {
        }

        public c(Context context, AttributeSet attributeSet) {
        }

        public boolean A(CoordinatorLayout coordinatorLayout, V v4, View view, View view2, int i4, int i5) {
            if (i5 == 0) {
                return z(coordinatorLayout, v4, view, view2, i4);
            }
            return false;
        }

        @Deprecated
        public void B(CoordinatorLayout coordinatorLayout, V v4, View view) {
        }

        public void C(CoordinatorLayout coordinatorLayout, V v4, View view, int i4) {
            if (i4 == 0) {
                B(coordinatorLayout, v4, view);
            }
        }

        public boolean D(CoordinatorLayout coordinatorLayout, V v4, MotionEvent motionEvent) {
            return false;
        }

        public boolean a(CoordinatorLayout coordinatorLayout, V v4) {
            return d(coordinatorLayout, v4) > 0.0f;
        }

        public boolean b(CoordinatorLayout coordinatorLayout, V v4, Rect rect) {
            return false;
        }

        public int c(CoordinatorLayout coordinatorLayout, V v4) {
            return -16777216;
        }

        public float d(CoordinatorLayout coordinatorLayout, V v4) {
            return 0.0f;
        }

        public boolean e(CoordinatorLayout coordinatorLayout, V v4, View view) {
            return false;
        }

        public x f(CoordinatorLayout coordinatorLayout, V v4, x xVar) {
            return xVar;
        }

        public void g(f fVar) {
        }

        public boolean h(CoordinatorLayout coordinatorLayout, V v4, View view) {
            return false;
        }

        public void i(CoordinatorLayout coordinatorLayout, V v4, View view) {
        }

        public void j() {
        }

        public boolean k(CoordinatorLayout coordinatorLayout, V v4, MotionEvent motionEvent) {
            return false;
        }

        public boolean l(CoordinatorLayout coordinatorLayout, V v4, int i4) {
            return false;
        }

        public boolean m(CoordinatorLayout coordinatorLayout, V v4, int i4, int i5, int i6, int i7) {
            return false;
        }

        public boolean n(CoordinatorLayout coordinatorLayout, V v4, View view, float f4, float f5, boolean z4) {
            return false;
        }

        public boolean o(CoordinatorLayout coordinatorLayout, V v4, View view, float f4, float f5) {
            return false;
        }

        @Deprecated
        public void p(CoordinatorLayout coordinatorLayout, V v4, View view, int i4, int i5, int[] iArr) {
        }

        public void q(CoordinatorLayout coordinatorLayout, V v4, View view, int i4, int i5, int[] iArr, int i6) {
            if (i6 == 0) {
                p(coordinatorLayout, v4, view, i4, i5, iArr);
            }
        }

        @Deprecated
        public void r(CoordinatorLayout coordinatorLayout, V v4, View view, int i4, int i5, int i6, int i7) {
        }

        @Deprecated
        public void s(CoordinatorLayout coordinatorLayout, V v4, View view, int i4, int i5, int i6, int i7, int i8) {
            if (i8 == 0) {
                r(coordinatorLayout, v4, view, i4, i5, i6, i7);
            }
        }

        public void t(CoordinatorLayout coordinatorLayout, V v4, View view, int i4, int i5, int i6, int i7, int i8, int[] iArr) {
            iArr[0] = iArr[0] + i6;
            iArr[1] = iArr[1] + i7;
            s(coordinatorLayout, v4, view, i4, i5, i6, i7, i8);
        }

        @Deprecated
        public void u(CoordinatorLayout coordinatorLayout, V v4, View view, View view2, int i4) {
        }

        public void v(CoordinatorLayout coordinatorLayout, V v4, View view, View view2, int i4, int i5) {
            if (i5 == 0) {
                u(coordinatorLayout, v4, view, view2, i4);
            }
        }

        public boolean w(CoordinatorLayout coordinatorLayout, V v4, Rect rect, boolean z4) {
            return false;
        }

        public void x(CoordinatorLayout coordinatorLayout, V v4, Parcelable parcelable) {
        }

        public Parcelable y(CoordinatorLayout coordinatorLayout, V v4) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        @Deprecated
        public boolean z(CoordinatorLayout coordinatorLayout, V v4, View view, View view2, int i4) {
            return false;
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    public @interface d {
        Class<? extends c> value();
    }

    private class e implements ViewGroup.OnHierarchyChangeListener {
        e() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f1298s;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.I(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f1298s;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    public static class f extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c f1303a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f1304b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1305c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1306d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1307e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f1308f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f1309g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f1310h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f1311i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f1312j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        View f1313k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        View f1314l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f1315m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f1316n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f1317o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f1318p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final Rect f1319q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Object f1320r;

        public f(int i4, int i5) {
            super(i4, i5);
            this.f1304b = false;
            this.f1305c = 0;
            this.f1306d = 0;
            this.f1307e = -1;
            this.f1308f = -1;
            this.f1309g = 0;
            this.f1310h = 0;
            this.f1319q = new Rect();
        }

        f(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1304b = false;
            this.f1305c = 0;
            this.f1306d = 0;
            this.f1307e = -1;
            this.f1308f = -1;
            this.f1309g = 0;
            this.f1310h = 0;
            this.f1319q = new Rect();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, pkg_l.c.f4471e);
            this.f1305c = typedArrayObtainStyledAttributes.getInteger(pkg_l.c.f4472f, 0);
            this.f1308f = typedArrayObtainStyledAttributes.getResourceId(pkg_l.c.f4473g, -1);
            this.f1306d = typedArrayObtainStyledAttributes.getInteger(pkg_l.c.f4474h, 0);
            this.f1307e = typedArrayObtainStyledAttributes.getInteger(pkg_l.c.f4478l, -1);
            this.f1309g = typedArrayObtainStyledAttributes.getInt(pkg_l.c.f4477k, 0);
            this.f1310h = typedArrayObtainStyledAttributes.getInt(pkg_l.c.f4476j, 0);
            int i4 = pkg_l.c.f4475i;
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i4);
            this.f1304b = zHasValue;
            if (zHasValue) {
                this.f1303a = CoordinatorLayout.L(context, attributeSet, typedArrayObtainStyledAttributes.getString(i4));
            }
            typedArrayObtainStyledAttributes.recycle();
            c cVar = this.f1303a;
            if (cVar != null) {
                cVar.g(this);
            }
        }

        public f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1304b = false;
            this.f1305c = 0;
            this.f1306d = 0;
            this.f1307e = -1;
            this.f1308f = -1;
            this.f1309g = 0;
            this.f1310h = 0;
            this.f1319q = new Rect();
        }

        public f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1304b = false;
            this.f1305c = 0;
            this.f1306d = 0;
            this.f1307e = -1;
            this.f1308f = -1;
            this.f1309g = 0;
            this.f1310h = 0;
            this.f1319q = new Rect();
        }

        public f(f fVar) {
            super((ViewGroup.MarginLayoutParams) fVar);
            this.f1304b = false;
            this.f1305c = 0;
            this.f1306d = 0;
            this.f1307e = -1;
            this.f1308f = -1;
            this.f1309g = 0;
            this.f1310h = 0;
            this.f1319q = new Rect();
        }

        private void n(View view, CoordinatorLayout coordinatorLayout) {
            View viewFindViewById = coordinatorLayout.findViewById(this.f1308f);
            this.f1313k = viewFindViewById;
            if (viewFindViewById != null) {
                if (viewFindViewById != coordinatorLayout) {
                    for (ViewParent parent = viewFindViewById.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                        if (parent != view) {
                            if (parent instanceof View) {
                                viewFindViewById = (View) parent;
                            }
                        } else if (!coordinatorLayout.isInEditMode()) {
                            throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                        }
                    }
                    this.f1314l = viewFindViewById;
                    return;
                }
                if (!coordinatorLayout.isInEditMode()) {
                    throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                }
            } else if (!coordinatorLayout.isInEditMode()) {
                throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + coordinatorLayout.getResources().getResourceName(this.f1308f) + " to anchor view " + view);
            }
            this.f1314l = null;
            this.f1313k = null;
        }

        private boolean s(View view, int i4) {
            int iB = pkg_y.c.b(((f) view.getLayoutParams()).f1309g, i4);
            return iB != 0 && (pkg_y.c.b(this.f1310h, i4) & iB) == iB;
        }

        private boolean t(View view, CoordinatorLayout coordinatorLayout) {
            if (this.f1313k.getId() != this.f1308f) {
                return false;
            }
            View view2 = this.f1313k;
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.f1314l = null;
                    this.f1313k = null;
                    return false;
                }
                if (parent instanceof View) {
                    view2 = (View) parent;
                }
            }
            this.f1314l = view2;
            return true;
        }

        boolean a() {
            return this.f1313k == null && this.f1308f != -1;
        }

        boolean b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            c cVar;
            return view2 == this.f1314l || s(view2, p.t(coordinatorLayout)) || ((cVar = this.f1303a) != null && cVar.e(coordinatorLayout, view, view2));
        }

        boolean c() {
            if (this.f1303a == null) {
                this.f1315m = false;
            }
            return this.f1315m;
        }

        View d(CoordinatorLayout coordinatorLayout, View view) {
            if (this.f1308f == -1) {
                this.f1314l = null;
                this.f1313k = null;
                return null;
            }
            if (this.f1313k == null || !t(view, coordinatorLayout)) {
                n(view, coordinatorLayout);
            }
            return this.f1313k;
        }

        public int e() {
            return this.f1308f;
        }

        public c f() {
            return this.f1303a;
        }

        boolean g() {
            return this.f1318p;
        }

        Rect h() {
            return this.f1319q;
        }

        boolean i(CoordinatorLayout coordinatorLayout, View view) {
            boolean z4 = this.f1315m;
            if (z4) {
                return true;
            }
            c cVar = this.f1303a;
            boolean zA = (cVar != null ? cVar.a(coordinatorLayout, view) : false) | z4;
            this.f1315m = zA;
            return zA;
        }

        boolean j(int i4) {
            if (i4 == 0) {
                return this.f1316n;
            }
            if (i4 != 1) {
                return false;
            }
            return this.f1317o;
        }

        void k() {
            this.f1318p = false;
        }

        void l(int i4) {
            r(i4, false);
        }

        void m() {
            this.f1315m = false;
        }

        public void o(c cVar) {
            c cVar2 = this.f1303a;
            if (cVar2 != cVar) {
                if (cVar2 != null) {
                    cVar2.j();
                }
                this.f1303a = cVar;
                this.f1320r = null;
                this.f1304b = true;
                if (cVar != null) {
                    cVar.g(this);
                }
            }
        }

        void p(boolean z4) {
            this.f1318p = z4;
        }

        void q(Rect rect) {
            this.f1319q.set(rect);
        }

        void r(int i4, boolean z4) {
            if (i4 == 0) {
                this.f1316n = z4;
            } else {
                if (i4 != 1) {
                    return;
                }
                this.f1317o = z4;
            }
        }
    }

    class g implements ViewTreeObserver.OnPreDrawListener {
        g() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.I(0);
            return true;
        }
    }

    protected static class h extends pkg_b0.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        SparseArray<Parcelable> f1322d;

        static class a implements Parcelable.ClassLoaderCreator<h> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public h createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public h[] newArray(int i4) {
                return new h[i4];
            }
        }

        public h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int i4 = parcel.readInt();
            int[] iArr = new int[i4];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            this.f1322d = new SparseArray<>(i4);
            for (int i5 = 0; i5 < i4; i5++) {
                this.f1322d.append(iArr[i5], parcelableArray[i5]);
            }
        }

        public h(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // b0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i4) {
            super.writeToParcel(parcel, i4);
            SparseArray<Parcelable> sparseArray = this.f1322d;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i5 = 0; i5 < size; i5++) {
                iArr[i5] = this.f1322d.keyAt(i5);
                parcelableArr[i5] = this.f1322d.valueAt(i5);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i4);
        }
    }

    static class i implements Comparator<View> {
        i() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            float fB = p.B(view);
            float fB2 = p.B(view2);
            if (fB > fB2) {
                return -1;
            }
            return fB < fB2 ? 1 : 0;
        }
    }

    static {
        Package r4 = CoordinatorLayout.class.getPackage();
        f1276v = r4 != null ? r4.getName() : null;
        f1279y = new i();
        f1277w = new Class[]{Context.class, AttributeSet.class};
        f1278x = new ThreadLocal<>();
        f1280z = new pkg_x.g(12);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, pkg_l.a.f4465a);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f1281b = new ArrayList();
        this.f1282c = new androidx.coordinatorlayout.widget.a<>();
        this.f1283d = new ArrayList();
        this.f1284e = new ArrayList();
        this.f1286g = new int[2];
        this.f1287h = new int[2];
        this.f1300u = new m(this);
        int[] iArr = pkg_l.c.f4468b;
        TypedArray typedArrayObtainStyledAttributes = i4 == 0 ? context.obtainStyledAttributes(attributeSet, iArr, 0, pkg_l.b.f4466a) : context.obtainStyledAttributes(attributeSet, iArr, i4, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            int[] iArr2 = pkg_l.c.f4468b;
            if (i4 == 0) {
                saveAttributeDataForStyleable(context, iArr2, attributeSet, typedArrayObtainStyledAttributes, 0, pkg_l.b.f4466a);
            } else {
                saveAttributeDataForStyleable(context, iArr2, attributeSet, typedArrayObtainStyledAttributes, i4, 0);
            }
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(pkg_l.c.f4469c, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            this.f1290k = resources.getIntArray(resourceId);
            float f4 = resources.getDisplayMetrics().density;
            int length = this.f1290k.length;
            for (int i5 = 0; i5 < length; i5++) {
                int[] iArr3 = this.f1290k;
                iArr3[i5] = (int) (iArr3[i5] * f4);
            }
        }
        this.f1297r = typedArrayObtainStyledAttributes.getDrawable(pkg_l.c.f4470d);
        typedArrayObtainStyledAttributes.recycle();
        Y();
        super.setOnHierarchyChangeListener(new e());
        if (p.r(this) == 0) {
            p.j0(this, 1);
        }
    }

    private void A(List<View> list) {
        list.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i4 = childCount - 1; i4 >= 0; i4--) {
            list.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i4) : i4));
        }
        Comparator<View> comparator = f1279y;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
    }

    private boolean B(View view) {
        return this.f1282c.j(view);
    }

    private void D(View view, int i4) {
        f fVar = (f) view.getLayoutParams();
        Rect rectA = a();
        rectA.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
        if (this.f1295p != null && p.q(this) && !p.q(view)) {
            rectA.left += this.f1295p.b();
            rectA.top += this.f1295p.d();
            rectA.right -= this.f1295p.c();
            rectA.bottom -= this.f1295p.a();
        }
        Rect rectA2 = a();
        pkg_y.c.a(T(fVar.f1305c), view.getMeasuredWidth(), view.getMeasuredHeight(), rectA, rectA2, i4);
        view.layout(rectA2.left, rectA2.top, rectA2.right, rectA2.bottom);
        P(rectA);
        P(rectA2);
    }

    private void E(View view, View view2, int i4) {
        Rect rectA = a();
        Rect rectA2 = a();
        try {
            u(view2, rectA);
            v(view, i4, rectA, rectA2);
            view.layout(rectA2.left, rectA2.top, rectA2.right, rectA2.bottom);
        } finally {
            P(rectA);
            P(rectA2);
        }
    }

    private void F(View view, int i4, int i5) {
        f fVar = (f) view.getLayoutParams();
        int iB = pkg_y.c.b(U(fVar.f1305c), i5);
        int i6 = iB & 7;
        int i7 = iB & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i5 == 1) {
            i4 = width - i4;
        }
        int iX = x(i4) - measuredWidth;
        int i8 = 0;
        if (i6 == 1) {
            iX += measuredWidth / 2;
        } else if (i6 == 5) {
            iX += measuredWidth;
        }
        if (i7 == 16) {
            i8 = 0 + (measuredHeight / 2);
        } else if (i7 == 80) {
            i8 = measuredHeight + 0;
        }
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(iX, ((width - getPaddingRight()) - measuredWidth) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(i8, ((height - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth + iMax, measuredHeight + iMax2);
    }

    private void G(View view, Rect rect, int i4) {
        boolean z4;
        boolean z5;
        int width;
        int i5;
        int i6;
        int i7;
        int height;
        int i8;
        int i9;
        int i10;
        if (p.H(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            f fVar = (f) view.getLayoutParams();
            c cVarF = fVar.f();
            Rect rectA = a();
            Rect rectA2 = a();
            rectA2.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (cVarF == null || !cVarF.b(this, view, rectA)) {
                rectA.set(rectA2);
            } else if (!rectA2.contains(rectA)) {
                throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + rectA.toShortString() + " | Bounds:" + rectA2.toShortString());
            }
            P(rectA2);
            if (rectA.isEmpty()) {
                P(rectA);
                return;
            }
            int iB = pkg_y.c.b(fVar.f1310h, i4);
            boolean z6 = true;
            if ((iB & 48) != 48 || (i9 = (rectA.top - ((ViewGroup.MarginLayoutParams) fVar).topMargin) - fVar.f1312j) >= (i10 = rect.top)) {
                z4 = false;
            } else {
                W(view, i10 - i9);
                z4 = true;
            }
            if ((iB & 80) == 80 && (height = ((getHeight() - rectA.bottom) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin) + fVar.f1312j) < (i8 = rect.bottom)) {
                W(view, height - i8);
                z4 = true;
            }
            if (!z4) {
                W(view, 0);
            }
            if ((iB & 3) != 3 || (i6 = (rectA.left - ((ViewGroup.MarginLayoutParams) fVar).leftMargin) - fVar.f1311i) >= (i7 = rect.left)) {
                z5 = false;
            } else {
                V(view, i7 - i6);
                z5 = true;
            }
            if ((iB & 5) != 5 || (width = ((getWidth() - rectA.right) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin) + fVar.f1311i) >= (i5 = rect.right)) {
                z6 = z5;
            } else {
                V(view, width - i5);
            }
            if (!z6) {
                V(view, 0);
            }
            P(rectA);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static c L(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0) {
            String str2 = f1276v;
            if (!TextUtils.isEmpty(str2)) {
                str = str2 + '.' + str;
            }
        }
        try {
            ThreadLocal<Map<String, Constructor<c>>> threadLocal = f1278x;
            Map<String, Constructor<c>> map = threadLocal.get();
            if (map == null) {
                map = new HashMap<>();
                threadLocal.set(map);
            }
            Constructor<c> constructor = map.get(str);
            if (constructor == null) {
                constructor = (Constructor<c>) Class.forName(str, false, context.getClassLoader()).getConstructor(f1277w);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return constructor.newInstance(context, attributeSet);
        } catch (Exception e4) {
            throw new RuntimeException("Could not inflate Behavior subclass " + str, e4);
        }
    }

    private boolean M(MotionEvent motionEvent, int i4) {
        int actionMasked = motionEvent.getActionMasked();
        List<View> list = this.f1283d;
        A(list);
        int size = list.size();
        MotionEvent motionEventObtain = null;
        boolean zK = false;
        boolean z4 = false;
        for (int i5 = 0; i5 < size; i5++) {
            View view = list.get(i5);
            f fVar = (f) view.getLayoutParams();
            c cVarF = fVar.f();
            if (!(zK || z4) || actionMasked == 0) {
                if (!zK && cVarF != null) {
                    if (i4 == 0) {
                        zK = cVarF.k(this, view, motionEvent);
                    } else if (i4 == 1) {
                        zK = cVarF.D(this, view, motionEvent);
                    }
                    if (zK) {
                        this.f1291l = view;
                    }
                }
                boolean zC = fVar.c();
                boolean zI = fVar.i(this, view);
                z4 = zI && !zC;
                if (zI && !z4) {
                    break;
                }
            } else if (cVarF != null) {
                if (motionEventObtain == null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i4 == 0) {
                    cVarF.k(this, view, motionEventObtain);
                } else if (i4 == 1) {
                    cVarF.D(this, view, motionEventObtain);
                }
            }
        }
        list.clear();
        return zK;
    }

    private void N() {
        this.f1281b.clear();
        this.f1282c.c();
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            f fVarZ = z(childAt);
            fVarZ.d(this, childAt);
            this.f1282c.b(childAt);
            for (int i5 = 0; i5 < childCount; i5++) {
                if (i5 != i4) {
                    View childAt2 = getChildAt(i5);
                    if (fVarZ.b(this, childAt, childAt2)) {
                        if (!this.f1282c.d(childAt2)) {
                            this.f1282c.b(childAt2);
                        }
                        this.f1282c.a(childAt2, childAt);
                    }
                }
            }
        }
        this.f1281b.addAll(this.f1282c.i());
        Collections.reverse(this.f1281b);
    }

    private static void P(Rect rect) {
        rect.setEmpty();
        f1280z.a(rect);
    }

    private void R(boolean z4) {
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            c cVarF = ((f) childAt.getLayoutParams()).f();
            if (cVarF != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z4) {
                    cVarF.k(this, childAt, motionEventObtain);
                } else {
                    cVarF.D(this, childAt, motionEventObtain);
                }
                motionEventObtain.recycle();
            }
        }
        for (int i5 = 0; i5 < childCount; i5++) {
            ((f) getChildAt(i5).getLayoutParams()).m();
        }
        this.f1291l = null;
        this.f1288i = false;
    }

    private static int S(int i4) {
        if (i4 == 0) {
            return 17;
        }
        return i4;
    }

    private static int T(int i4) {
        if ((i4 & 7) == 0) {
            i4 |= 8388611;
        }
        return (i4 & 112) == 0 ? i4 | 48 : i4;
    }

    private static int U(int i4) {
        if (i4 == 0) {
            return 8388661;
        }
        return i4;
    }

    private void V(View view, int i4) {
        f fVar = (f) view.getLayoutParams();
        int i5 = fVar.f1311i;
        if (i5 != i4) {
            p.M(view, i4 - i5);
            fVar.f1311i = i4;
        }
    }

    private void W(View view, int i4) {
        f fVar = (f) view.getLayoutParams();
        int i5 = fVar.f1312j;
        if (i5 != i4) {
            p.N(view, i4 - i5);
            fVar.f1312j = i4;
        }
    }

    private void Y() {
        if (!p.q(this)) {
            p.l0(this, null);
            return;
        }
        if (this.f1299t == null) {
            this.f1299t = new a();
        }
        p.l0(this, this.f1299t);
        setSystemUiVisibility(1280);
    }

    private static Rect a() {
        Rect rectB = f1280z.b();
        return rectB == null ? new Rect() : rectB;
    }

    private static int c(int i4, int i5, int i6) {
        if (i4 < i5) {
            return i5;
        }
        return i4 > i6 ? i6 : i4;
    }

    private void d(f fVar, Rect rect, int i4, int i5) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i4) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i5) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        rect.set(iMax, iMax2, i4 + iMax, i5 + iMax2);
    }

    private x e(x xVar) {
        c cVarF;
        if (xVar.e()) {
            return xVar;
        }
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (p.q(childAt) && (cVarF = ((f) childAt.getLayoutParams()).f()) != null) {
                xVar = cVarF.f(this, childAt, xVar);
                if (xVar.e()) {
                    break;
                }
            }
        }
        return xVar;
    }

    private void w(View view, int i4, Rect rect, Rect rect2, f fVar, int i5, int i6) {
        int iWidth;
        int iHeight;
        int iB = pkg_y.c.b(S(fVar.f1305c), i4);
        int iB2 = pkg_y.c.b(T(fVar.f1306d), i4);
        int i7 = iB & 7;
        int i8 = iB & 112;
        int i9 = iB2 & 7;
        int i10 = iB2 & 112;
        if (i9 != 1) {
            iWidth = i9 != 5 ? rect.left : rect.right;
        } else {
            iWidth = rect.left + (rect.width() / 2);
        }
        if (i10 != 16) {
            iHeight = i10 != 80 ? rect.top : rect.bottom;
        } else {
            iHeight = rect.top + (rect.height() / 2);
        }
        if (i7 == 1) {
            iWidth -= i5 / 2;
        } else if (i7 != 5) {
            iWidth -= i5;
        }
        if (i8 == 16) {
            iHeight -= i6 / 2;
        } else if (i8 != 80) {
            iHeight -= i6;
        }
        rect2.set(iWidth, iHeight, i5 + iWidth, i6 + iHeight);
    }

    private int x(int i4) {
        StringBuilder sb;
        int[] iArr = this.f1290k;
        if (iArr == null) {
            sb = new StringBuilder();
            sb.append("No keylines defined for ");
            sb.append(this);
            sb.append(" - attempted index lookup ");
            sb.append(i4);
        } else {
            if (i4 >= 0 && i4 < iArr.length) {
                return iArr[i4];
            }
            sb = new StringBuilder();
            sb.append("Keyline index ");
            sb.append(i4);
            sb.append(" out of range for ");
            sb.append(this);
        }
        Log.e("CoordinatorLayout", sb.toString());
        return 0;
    }

    public boolean C(View view, int i4, int i5) {
        Rect rectA = a();
        u(view, rectA);
        try {
            return rectA.contains(i4, i5);
        } finally {
            P(rectA);
        }
    }

    void H(View view, int i4) {
        c cVarF;
        f fVar = (f) view.getLayoutParams();
        if (fVar.f1313k != null) {
            Rect rectA = a();
            Rect rectA2 = a();
            Rect rectA3 = a();
            u(fVar.f1313k, rectA);
            r(view, false, rectA2);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            w(view, i4, rectA, rectA3, fVar, measuredWidth, measuredHeight);
            boolean z4 = (rectA3.left == rectA2.left && rectA3.top == rectA2.top) ? false : true;
            d(fVar, rectA3, measuredWidth, measuredHeight);
            int i5 = rectA3.left - rectA2.left;
            int i6 = rectA3.top - rectA2.top;
            if (i5 != 0) {
                p.M(view, i5);
            }
            if (i6 != 0) {
                p.N(view, i6);
            }
            if (z4 && (cVarF = fVar.f()) != null) {
                cVarF.h(this, view, fVar.f1313k);
            }
            P(rectA);
            P(rectA2);
            P(rectA3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00d7  */
    final void I(int i4) {
        int i5;
        c cVarF;
        boolean zH;
        int iT = p.t(this);
        int size = this.f1281b.size();
        Rect rectA = a();
        Rect rectA2 = a();
        Rect rectA3 = a();
        for (int i6 = 0; i6 < size; i6++) {
            View view = this.f1281b.get(i6);
            f fVar = (f) view.getLayoutParams();
            if (i4 != 0 || view.getVisibility() != 8) {
                for (int i7 = 0; i7 < i6; i7++) {
                    if (fVar.f1314l == this.f1281b.get(i7)) {
                        H(view, iT);
                    }
                }
                r(view, true, rectA2);
                if (fVar.f1309g != 0 && !rectA2.isEmpty()) {
                    int iB = pkg_y.c.b(fVar.f1309g, iT);
                    int i8 = iB & 112;
                    if (i8 == 48) {
                        rectA.top = Math.max(rectA.top, rectA2.bottom);
                    } else if (i8 == 80) {
                        rectA.bottom = Math.max(rectA.bottom, getHeight() - rectA2.top);
                    }
                    int i9 = iB & 7;
                    if (i9 == 3) {
                        rectA.left = Math.max(rectA.left, rectA2.right);
                    } else if (i9 == 5) {
                        rectA.right = Math.max(rectA.right, getWidth() - rectA2.left);
                    }
                }
                if (fVar.f1310h != 0 && view.getVisibility() == 0) {
                    G(view, rectA, iT);
                }
                if (i4 != 2) {
                    y(view, rectA3);
                    if (!rectA3.equals(rectA2)) {
                        O(view, rectA2);
                        for (i5 = i6 + 1; i5 < size; i5++) {
                            View view2 = this.f1281b.get(i5);
                            f fVar2 = (f) view2.getLayoutParams();
                            cVarF = fVar2.f();
                            if (cVarF == null && cVarF.e(this, view2, view)) {
                                if (i4 == 0 && fVar2.g()) {
                                    fVar2.k();
                                } else {
                                    if (i4 != 2) {
                                        zH = cVarF.h(this, view2, view);
                                    } else {
                                        cVarF.i(this, view2, view);
                                        zH = true;
                                    }
                                    if (i4 == 1) {
                                        fVar2.p(zH);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    for (int i51 = 0; i51 < size; i51++) {
                        View view3 = this.f1281b.get(i51);
                        f fVar3 = (f) view3.getLayoutParams();
                        cVarF = fVar3.f();
                        if (cVarF == null) {
                        }
                    }
                }
            }
        }
        P(rectA);
        P(rectA2);
        P(rectA3);
    }

    public void J(View view, int i4) {
        f fVar = (f) view.getLayoutParams();
        if (fVar.a()) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        View view2 = fVar.f1313k;
        if (view2 != null) {
            E(view, view2, i4);
            return;
        }
        int i5 = fVar.f1307e;
        if (i5 >= 0) {
            F(view, i5, i4);
        } else {
            D(view, i4);
        }
    }

    public void K(View view, int i4, int i5, int i6, int i7) {
        measureChildWithMargins(view, i4, i5, i6, i7);
    }

    void O(View view, Rect rect) {
        ((f) view.getLayoutParams()).q(rect);
    }

    void Q() {
        if (this.f1289j && this.f1293n != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f1293n);
        }
        this.f1294o = false;
    }

    final x X(x xVar) {
        if (pkg_x.c.a(this.f1295p, xVar)) {
            return xVar;
        }
        this.f1295p = xVar;
        boolean z4 = xVar != null && xVar.d() > 0;
        this.f1296q = z4;
        setWillNotDraw(!z4 && getBackground() == null);
        x xVarE = e(xVar);
        requestLayout();
        return xVarE;
    }

    void b() {
        if (this.f1289j) {
            if (this.f1293n == null) {
                this.f1293n = new g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f1293n);
        }
        this.f1294o = true;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j4) {
        f fVar = (f) view.getLayoutParams();
        c cVar = fVar.f1303a;
        if (cVar != null) {
            float fD = cVar.d(this, view);
            if (fD > 0.0f) {
                if (this.f1285f == null) {
                    this.f1285f = new Paint();
                }
                this.f1285f.setColor(fVar.f1303a.c(this, view));
                this.f1285f.setAlpha(c(Math.round(fD * 255.0f), 0, 255));
                int iSave = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.f1285f);
                canvas.restoreToCount(iSave);
            }
        }
        return super.drawChild(canvas, view, j4);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f1297r;
        boolean state = false;
        if (drawable != null && drawable.isStateful()) {
            state = false | drawable.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    public void f(View view) {
        List listG = this.f1282c.g(view);
        if (listG == null || listG.isEmpty()) {
            return;
        }
        for (int i4 = 0; i4 < listG.size(); i4++) {
            View view2 = (View) listG.get(i4);
            c cVarF = ((f) view2.getLayoutParams()).f();
            if (cVarF != null) {
                cVarF.h(this, view2, view);
            }
        }
    }

    public boolean g(View view, View view2) {
        boolean z4 = false;
        if (view.getVisibility() != 0 || view2.getVisibility() != 0) {
            return false;
        }
        Rect rectA = a();
        r(view, view.getParent() != this, rectA);
        Rect rectA2 = a();
        r(view2, view2.getParent() != this, rectA2);
        try {
            if (rectA.left <= rectA2.right && rectA.top <= rectA2.bottom && rectA.right >= rectA2.left && rectA.bottom >= rectA2.top) {
                z4 = true;
            }
            return z4;
        } finally {
            P(rectA);
            P(rectA2);
        }
    }

    final List<View> getDependencySortedChildren() {
        N();
        return Collections.unmodifiableList(this.f1281b);
    }

    public final x getLastWindowInsets() {
        return this.f1295p;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f1300u.a();
    }

    public Drawable getStatusBarBackground() {
        return this.f1297r;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    @Override // y.k
    public void h(View view, View view2, int i4, int i5) {
        c cVarF;
        this.f1300u.c(view, view2, i4, i5);
        this.f1292m = view2;
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.j(i5) && (cVarF = fVar.f()) != null) {
                cVarF.v(this, childAt, view, view2, i4, i5);
            }
        }
    }

    @Override // y.k
    public void i(View view, int i4) {
        this.f1300u.d(view, i4);
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.j(i4)) {
                c cVarF = fVar.f();
                if (cVarF != null) {
                    cVarF.C(this, childAt, view, i4);
                }
                fVar.l(i4);
                fVar.k();
            }
        }
        this.f1292m = null;
    }

    @Override // y.k
    public void j(View view, int i4, int i5, int[] iArr, int i6) {
        c cVarF;
        int childCount = getChildCount();
        boolean z4 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.j(i6) && (cVarF = fVar.f()) != null) {
                    int[] iArr2 = this.f1286g;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVarF.q(this, childAt, view, i4, i5, iArr2, i6);
                    int[] iArr3 = this.f1286g;
                    iMax = i4 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    int[] iArr4 = this.f1286g;
                    iMax2 = i5 > 0 ? Math.max(iMax2, iArr4[1]) : Math.min(iMax2, iArr4[1]);
                    z4 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z4) {
            I(1);
        }
    }

    void k() {
        int childCount = getChildCount();
        boolean z4 = false;
        for (int i4 = 0; i4 < childCount; i4++) {
            if (B(getChildAt(i4))) {
                z4 = true;
                break;
            }
        }
        if (z4 != this.f1294o) {
            if (z4) {
                b();
            } else {
                Q();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public f generateDefaultLayoutParams() {
        return new f(-2, -2);
    }

    @Override // y.l
    public void m(View view, int i4, int i5, int i6, int i7, int i8, int[] iArr) {
        c cVarF;
        boolean z4;
        int iMin;
        int childCount = getChildCount();
        boolean z5 = false;
        int iMax = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.j(i8) && (cVarF = fVar.f()) != null) {
                    int[] iArr2 = this.f1286g;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVarF.t(this, childAt, view, i4, i5, i6, i7, i8, iArr2);
                    int[] iArr3 = this.f1286g;
                    iMax = i6 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    if (i7 > 0) {
                        z4 = true;
                        iMin = Math.max(i9, this.f1286g[1]);
                    } else {
                        z4 = true;
                        iMin = Math.min(i9, this.f1286g[1]);
                    }
                    i9 = iMin;
                    z5 = z4;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + i9;
        if (z5) {
            I(1);
        }
    }

    @Override // y.k
    public void n(View view, int i4, int i5, int i6, int i7, int i8) {
        m(view, i4, i5, i6, i7, 0, this.f1287h);
    }

    @Override // y.k
    public boolean o(View view, View view2, int i4, int i5) {
        int childCount = getChildCount();
        boolean z4 = false;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                c cVarF = fVar.f();
                if (cVarF != null) {
                    boolean zA = cVarF.A(this, childAt, view, view2, i4, i5);
                    z4 |= zA;
                    fVar.r(i5, zA);
                } else {
                    fVar.r(i5, false);
                }
            }
        }
        return z4;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        R(false);
        if (this.f1294o) {
            if (this.f1293n == null) {
                this.f1293n = new g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f1293n);
        }
        if (this.f1295p == null && p.q(this)) {
            p.Y(this);
        }
        this.f1289j = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        R(false);
        if (this.f1294o && this.f1293n != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f1293n);
        }
        View view = this.f1292m;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f1289j = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f1296q || this.f1297r == null) {
            return;
        }
        x xVar = this.f1295p;
        int iD = xVar != null ? xVar.d() : 0;
        if (iD > 0) {
            this.f1297r.setBounds(0, 0, getWidth(), iD);
            this.f1297r.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            R(true);
        }
        boolean zM = M(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            R(true);
        }
        return zM;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        c cVarF;
        int iT = p.t(this);
        int size = this.f1281b.size();
        for (int i8 = 0; i8 < size; i8++) {
            View view = this.f1281b.get(i8);
            if (view.getVisibility() != 8 && ((cVarF = ((f) view.getLayoutParams()).f()) == null || !cVarF.l(this, view, iT))) {
                J(view, iT);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:42:0x0106  */
    /* JADX WARN: Code duplicated, block: B:45:0x012a  */
    @Override // android.view.View
    protected void onMeasure(int i4, int i5) {
        int i6;
        int iMax = 0;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        c cVarF;
        f fVar;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        N();
        k();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int iT = p.t(this);
        boolean z4 = iT == 1;
        int mode = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i4);
        int mode2 = View.MeasureSpec.getMode(i5);
        int size2 = View.MeasureSpec.getSize(i5);
        int i13 = paddingLeft + paddingRight;
        int i14 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        boolean z5 = this.f1295p != null && p.q(this);
        int size3 = this.f1281b.size();
        int i15 = suggestedMinimumWidth;
        int i16 = suggestedMinimumHeight;
        int iCombineMeasuredStates = 0;
        int i17 = 0;
        while (i17 < size3) {
            View view = this.f1281b.get(i17);
            if (view.getVisibility() == 8) {
                i11 = i17;
                i8 = size3;
                i9 = paddingLeft;
            } else {
                f fVar2 = (f) view.getLayoutParams();
                int i18 = fVar2.f1307e;
                if (i18 < 0 || mode == 0) {
                    i6 = iCombineMeasuredStates;
                } else {
                    int iX = x(i18);
                    int iB = pkg_y.c.b(U(fVar2.f1305c), iT) & 7;
                    i6 = iCombineMeasuredStates;
                    if ((iB == 3 && !z4) || (iB == 5 && z4)) {
                        iMax = Math.max(0, (size - paddingRight) - iX);
                    } else if ((iB == 5 && !z4) || (iB == 3 && z4)) {
                        iMax = Math.max(0, iX - paddingLeft);
                    }
                    if (z5 || p.q(view)) {
                        iMakeMeasureSpec = i4;
                        iMakeMeasureSpec2 = i5;
                    } else {
                        int iB2 = this.f1295p.b() + this.f1295p.c();
                        int iD = this.f1295p.d() + this.f1295p.a();
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iB2, mode);
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iD, mode2);
                    }
                    cVarF = fVar2.f();
                    if (cVarF != null) {
                        fVar = fVar2;
                        i10 = i6;
                        i11 = i17;
                        i7 = i16;
                        i9 = paddingLeft;
                        i12 = i15;
                        i8 = size3;
                        if (!cVarF.m(this, view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0)) {
                        }
                        f fVar3 = fVar;
                        int iMax2 = Math.max(i12, i13 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar3).leftMargin + ((ViewGroup.MarginLayoutParams) fVar3).rightMargin);
                        int iMax3 = Math.max(i7, i14 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar3).topMargin + ((ViewGroup.MarginLayoutParams) fVar3).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(i10, view.getMeasuredState());
                        i15 = iMax2;
                        i16 = iMax3;
                    } else {
                        fVar = fVar2;
                        i7 = i16;
                        i8 = size3;
                        i9 = paddingLeft;
                        i10 = i6;
                        i11 = i17;
                        i12 = i15;
                    }
                    K(view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0);
                    f fVar4 = fVar;
                    int iMax4 = Math.max(i12, i13 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar4).leftMargin + ((ViewGroup.MarginLayoutParams) fVar4).rightMargin);
                    int iMax5 = Math.max(i7, i14 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar4).topMargin + ((ViewGroup.MarginLayoutParams) fVar4).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i10, view.getMeasuredState());
                    i15 = iMax4;
                    i16 = iMax5;
                }
                iMax = 0;
                if (z5) {
                    iMakeMeasureSpec = i4;
                    iMakeMeasureSpec2 = i5;
                } else {
                    iMakeMeasureSpec = i4;
                    iMakeMeasureSpec2 = i5;
                }
                cVarF = fVar2.f();
                if (cVarF != null) {
                    fVar = fVar2;
                    i10 = i6;
                    i11 = i17;
                    i7 = i16;
                    i9 = paddingLeft;
                    i12 = i15;
                    i8 = size3;
                    if (!cVarF.m(this, view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0)) {
                    }
                    f fVar5 = fVar;
                    int iMax6 = Math.max(i12, i13 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar5).leftMargin + ((ViewGroup.MarginLayoutParams) fVar5).rightMargin);
                    int iMax7 = Math.max(i7, i14 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar5).topMargin + ((ViewGroup.MarginLayoutParams) fVar5).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i10, view.getMeasuredState());
                    i15 = iMax6;
                    i16 = iMax7;
                } else {
                    fVar = fVar2;
                    i7 = i16;
                    i8 = size3;
                    i9 = paddingLeft;
                    i10 = i6;
                    i11 = i17;
                    i12 = i15;
                }
                K(view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0);
                f fVar6 = fVar;
                int iMax8 = Math.max(i12, i13 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar6).leftMargin + ((ViewGroup.MarginLayoutParams) fVar6).rightMargin);
                int iMax9 = Math.max(i7, i14 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar6).topMargin + ((ViewGroup.MarginLayoutParams) fVar6).bottomMargin);
                iCombineMeasuredStates = View.combineMeasuredStates(i10, view.getMeasuredState());
                i15 = iMax8;
                i16 = iMax9;
            }
            i17 = i11 + 1;
            paddingLeft = i9;
            size3 = i8;
        }
        int i19 = iCombineMeasuredStates;
        setMeasuredDimension(View.resolveSizeAndState(i15, i4, (-16777216) & i19), View.resolveSizeAndState(i16, i5, i19 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f4, float f5, boolean z4) {
        c cVarF;
        int childCount = getChildCount();
        boolean zN = false;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.j(0) && (cVarF = fVar.f()) != null) {
                    zN |= cVarF.n(this, childAt, view, f4, f5, z4);
                }
            }
        }
        if (zN) {
            I(1);
        }
        return zN;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f4, float f5) {
        c cVarF;
        int childCount = getChildCount();
        boolean zO = false;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.j(0) && (cVarF = fVar.f()) != null) {
                    zO |= cVarF.o(this, childAt, view, f4, f5);
                }
            }
        }
        return zO;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i4, int i5, int[] iArr) {
        j(view, i4, i5, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i4, int i5, int i6, int i7) {
        n(view, i4, i5, i6, i7, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i4) {
        h(view, view2, i4, 0);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.f());
        SparseArray<Parcelable> sparseArray = hVar.f1322d;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            int id = childAt.getId();
            c cVarF = z(childAt).f();
            if (id != -1 && cVarF != null && (parcelable2 = sparseArray.get(id)) != null) {
                cVarF.x(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableY;
        h hVar = new h(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            int id = childAt.getId();
            c cVarF = ((f) childAt.getLayoutParams()).f();
            if (id != -1 && cVarF != null && (parcelableY = cVarF.y(this, childAt)) != null) {
                sparseArray.append(id, parcelableY);
            }
        }
        hVar.f1322d = sparseArray;
        return hVar;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i4) {
        return o(view, view2, i4, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        i(view, 0);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002f A[PHI: r3
  0x002f: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:9:0x0024, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Code duplicated, block: B:15:0x003d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x003f  */
    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zM;
        boolean zD = false;
        MotionEvent motionEventObtain;
        int actionMasked = motionEvent.getActionMasked();
        if (this.f1291l == null) {
            zM = M(motionEvent, 1);
            if (!zM) {
                zD = false;
            }
            motionEventObtain = null;
            if (this.f1291l == null) {
                zD |= super.onTouchEvent(motionEvent);
            } else if (zM) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEventObtain);
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
            if (actionMasked != 1 || actionMasked == 3) {
                R(false);
            }
            return zD;
        }
        zM = false;
        c cVarF = ((f) this.f1291l.getLayoutParams()).f();
        if (cVarF != null) {
            zD = cVarF.D(this, this.f1291l, motionEvent);
        } else {
            zD = false;
        }
        motionEventObtain = null;
        if (this.f1291l == null) {
            zD |= super.onTouchEvent(motionEvent);
        } else if (zM) {
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            motionEventObtain = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, 0.0f, 0.0f, 0);
            super.onTouchEvent(motionEventObtain);
        }
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
        if (actionMasked != 1) {
            R(false);
        } else {
            R(false);
        }
        return zD;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public f generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public f generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof f) {
            return new f((f) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new f((ViewGroup.MarginLayoutParams) layoutParams) : new f(layoutParams);
    }

    void r(View view, boolean z4, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z4) {
            u(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z4) {
        c cVarF = ((f) view.getLayoutParams()).f();
        if (cVarF == null || !cVarF.w(this, view, rect, z4)) {
            return super.requestChildRectangleOnScreen(view, rect, z4);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z4) {
        super.requestDisallowInterceptTouchEvent(z4);
        if (!z4 || this.f1288i) {
            return;
        }
        R(false);
        this.f1288i = true;
    }

    public List<View> s(View view) {
        List<View> listH = this.f1282c.h(view);
        this.f1284e.clear();
        if (listH != null) {
            this.f1284e.addAll(listH);
        }
        return this.f1284e;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z4) {
        super.setFitsSystemWindows(z4);
        Y();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f1298s = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f1297r;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f1297r = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f1297r.setState(getDrawableState());
                }
                pkg_r.a.h(this.f1297r, p.t(this));
                this.f1297r.setVisible(getVisibility() == 0, false);
                this.f1297r.setCallback(this);
            }
            p.S(this);
        }
    }

    public void setStatusBarBackgroundColor(int i4) {
        setStatusBarBackground(new ColorDrawable(i4));
    }

    public void setStatusBarBackgroundResource(int i4) {
        setStatusBarBackground(i4 != 0 ? pkg_o.a.c(getContext(), i4) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i4) {
        super.setVisibility(i4);
        boolean z4 = i4 == 0;
        Drawable drawable = this.f1297r;
        if (drawable == null || drawable.isVisible() == z4) {
            return;
        }
        this.f1297r.setVisible(z4, false);
    }

    public List<View> t(View view) {
        List listG = this.f1282c.g(view);
        this.f1284e.clear();
        if (listG != null) {
            this.f1284e.addAll(listG);
        }
        return this.f1284e;
    }

    void u(View view, Rect rect) {
        androidx.coordinatorlayout.widget.b.a(this, view, rect);
    }

    void v(View view, int i4, Rect rect, Rect rect2) {
        f fVar = (f) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        w(view, i4, rect, rect2, fVar, measuredWidth, measuredHeight);
        d(fVar, rect2, measuredWidth, measuredHeight);
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1297r;
    }

    void y(View view, Rect rect) {
        rect.set(((f) view.getLayoutParams()).h());
    }

    /* JADX WARN: Multi-variable type inference failed */
    f z(View view) {
        f fVar = (f) view.getLayoutParams();
        if (!fVar.f1304b) {
            if (view instanceof b) {
                c behavior = ((b) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                fVar.o(behavior);
            } else {
                d dVar = null;
                for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                    dVar = (d) superclass.getAnnotation(d.class);
                    if (dVar != null) {
                        break;
                    }
                }
                if (dVar != null) {
                    try {
                        fVar.o(dVar.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                    } catch (Exception e4) {
                        Log.e("CoordinatorLayout", "Default behavior class " + dVar.value().getName() + " could not be instantiated. Did you forget a default constructor?", e4);
                    }
                }
            }
            fVar.f1304b = true;
        }
        return fVar;
    }
}
