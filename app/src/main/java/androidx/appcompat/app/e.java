package androidx.appcompat.app;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.b1;
import androidx.appcompat.widget.c0;
import androidx.appcompat.widget.c1;
import androidx.appcompat.widget.w0;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import pkg_y.p;
import pkg_y.t;
import pkg_y.v;
import pkg_y.x;

class e extends androidx.appcompat.app.d implements androidx.appcompat.view.menu.e.a, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final Map<Class<?>, Integer> f422b0 = new pkg_k.a();

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final boolean f423c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final int[] f424d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final boolean f425e0;
    private boolean A;
    boolean B;
    boolean C;
    boolean D;
    boolean E;
    boolean F;
    private boolean G;
    private m[] H;
    private m I;
    private boolean J;
    private boolean K;
    private boolean L;
    private boolean M;
    boolean N;
    private int O;
    private int P;
    private boolean Q;
    private boolean R;
    private j S;
    private j T;
    boolean U;
    int V;
    private final Runnable W;
    private boolean X;
    private Rect Y;
    private Rect Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private AppCompatViewInflater f426a0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Object f427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Context f428f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Window f429g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private h f430h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final pkg_b.a f431i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    androidx.appcompat.app.a f432j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    MenuInflater f433k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private CharSequence f434l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private c0 f435m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private f f436n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private n f437o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    pkg_f.b f438p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ActionBarContextView f439q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    PopupWindow f440r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    Runnable f441s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    t f442t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f443u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f444v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ViewGroup f445w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TextView f446x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View f447y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f448z;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e eVar = e.this;
            if ((eVar.V & 1) != 0) {
                eVar.S(0);
            }
            e eVar2 = e.this;
            if ((eVar2.V & 4096) != 0) {
                eVar2.S(108);
            }
            e eVar3 = e.this;
            eVar3.U = false;
            eVar3.V = 0;
        }
    }

    class b implements pkg_y.n {
        b() {
        }

        @Override // y.n
        public x a(View view, x xVar) {
            int iD = xVar.d();
            int iI0 = e.this.I0(iD);
            if (iD != iI0) {
                xVar = xVar.f(xVar.b(), iI0, xVar.c(), xVar.a());
            }
            return p.O(view, xVar);
        }
    }

    class c implements ContentFrameLayout.a {
        c() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void a() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void onDetachedFromWindow() {
            e.this.Q();
        }
    }

    class d implements Runnable {

        class a extends v {
            a() {
            }

            @Override // y.u
            public void a(View view) {
                e.this.f439q.setAlpha(1.0f);
                e.this.f442t.f(null);
                e.this.f442t = null;
            }

            @Override // y.v, y.u
            public void b(View view) {
                e.this.f439q.setVisibility(0);
            }
        }

        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e eVar = e.this;
            eVar.f440r.showAtLocation(eVar.f439q, 55, 0, 0);
            e.this.T();
            if (!e.this.A0()) {
                e.this.f439q.setAlpha(1.0f);
                e.this.f439q.setVisibility(0);
            } else {
                e.this.f439q.setAlpha(0.0f);
                e eVar2 = e.this;
                eVar2.f442t = p.c(eVar2.f439q).a(1.0f);
                e.this.f442t.f(new a());
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.e$e, reason: collision with other inner class name */
    class C0005e extends v {
        C0005e() {
        }

        @Override // y.u
        public void a(View view) {
            e.this.f439q.setAlpha(1.0f);
            e.this.f442t.f(null);
            e.this.f442t = null;
        }

        @Override // y.v, y.u
        public void b(View view) {
            e.this.f439q.setVisibility(0);
            e.this.f439q.sendAccessibilityEvent(32);
            if (e.this.f439q.getParent() instanceof View) {
                p.Y((View) e.this.f439q.getParent());
            }
        }
    }

    private final class f implements androidx.appcompat.view.menu.j.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void a(androidx.appcompat.view.menu.e eVar, boolean z4) {
            e.this.K(eVar);
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean b(androidx.appcompat.view.menu.e eVar) {
            Window.Callback callbackC0 = e.this.c0();
            if (callbackC0 == null) {
                return true;
            }
            callbackC0.onMenuOpened(108, eVar);
            return true;
        }
    }

    class g implements pkg_f.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private pkg_f.b.a f456a;

        class a extends v {
            a() {
            }

            @Override // y.u
            public void a(View view) {
                e.this.f439q.setVisibility(8);
                e eVar = e.this;
                PopupWindow popupWindow = eVar.f440r;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (eVar.f439q.getParent() instanceof View) {
                    p.Y((View) e.this.f439q.getParent());
                }
                e.this.f439q.removeAllViews();
                e.this.f442t.f(null);
                e.this.f442t = null;
            }
        }

        public g(pkg_f.b.a aVar) {
            this.f456a = aVar;
        }

        @Override // f.b.a
        public boolean a(pkg_f.b bVar, MenuItem menuItem) {
            return this.f456a.a(bVar, menuItem);
        }

        @Override // f.b.a
        public boolean b(pkg_f.b bVar, Menu menu) {
            return this.f456a.b(bVar, menu);
        }

        @Override // f.b.a
        public void c(pkg_f.b bVar) {
            this.f456a.c(bVar);
            e eVar = e.this;
            if (eVar.f440r != null) {
                eVar.f429g.getDecorView().removeCallbacks(e.this.f441s);
            }
            e eVar2 = e.this;
            if (eVar2.f439q != null) {
                eVar2.T();
                e eVar3 = e.this;
                eVar3.f442t = p.c(eVar3.f439q).a(0.0f);
                e.this.f442t.f(new a());
            }
            e eVar4 = e.this;
            pkg_b.a aVar = eVar4.f431i;
            if (aVar != null) {
                aVar.e(eVar4.f438p);
            }
            e.this.f438p = null;
        }

        @Override // f.b.a
        public boolean d(pkg_f.b bVar, Menu menu) {
            return this.f456a.d(bVar, menu);
        }
    }

    class h extends pkg_f.i {
        h(Window.Callback callback) {
            super(callback);
        }

        final ActionMode b(ActionMode.Callback callback) {
            pkg_f.f.a aVar = new pkg_f.f.a(e.this.f428f, callback);
            pkg_f.b bVarC0 = e.this.C0(aVar);
            if (bVarC0 != null) {
                return aVar.e(bVarC0);
            }
            return null;
        }

        @Override // f.i, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return e.this.R(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // f.i, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || e.this.o0(keyEvent.getKeyCode(), keyEvent);
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
        }

        @Override // f.i, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i4, Menu menu) {
            if (i4 != 0 || (menu instanceof androidx.appcompat.view.menu.e)) {
                return super.onCreatePanelMenu(i4, menu);
            }
            return false;
        }

        @Override // f.i, android.view.Window.Callback
        public boolean onMenuOpened(int i4, Menu menu) {
            super.onMenuOpened(i4, menu);
            e.this.r0(i4);
            return true;
        }

        @Override // f.i, android.view.Window.Callback
        public void onPanelClosed(int i4, Menu menu) {
            super.onPanelClosed(i4, menu);
            e.this.s0(i4);
        }

        @Override // f.i, android.view.Window.Callback
        public boolean onPreparePanel(int i4, View view, Menu menu) {
            androidx.appcompat.view.menu.e eVar = menu instanceof androidx.appcompat.view.menu.e ? (androidx.appcompat.view.menu.e) menu : null;
            if (i4 == 0 && eVar == null) {
                return false;
            }
            if (eVar != null) {
                eVar.a0(true);
            }
            boolean zOnPreparePanel = super.onPreparePanel(i4, view, menu);
            if (eVar != null) {
                eVar.a0(false);
            }
            return zOnPreparePanel;
        }

        @Override // f.i, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i4) {
            androidx.appcompat.view.menu.e eVar;
            m mVarA0 = e.this.a0(0, true);
            if (mVarA0 == null || (eVar = mVarA0.f477j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i4);
            } else {
                super.onProvideKeyboardShortcuts(list, eVar, i4);
            }
        }

        @Override // android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }

        @Override // f.i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i4) {
            return (e.this.j0() && i4 == 0) ? b(callback) : super.onWindowStartingActionMode(callback, i4);
        }
    }

    private class i extends j {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final PowerManager f460c;

        i(Context context) {
            super();
            this.f460c = (PowerManager) context.getSystemService("power");
        }

        @Override // androidx.appcompat.app.e.j
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.e.j
        public int c() {
            return this.f460c.isPowerSaveMode() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.e.j
        public void d() {
            e.this.E();
        }
    }

    abstract class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private BroadcastReceiver f462a;

        class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                j.this.d();
            }
        }

        j() {
        }

        void a() {
            BroadcastReceiver broadcastReceiver = this.f462a;
            if (broadcastReceiver != null) {
                try {
                    e.this.f428f.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f462a = null;
            }
        }

        abstract IntentFilter b();

        abstract int c();

        abstract void d();

        void e() {
            a();
            IntentFilter intentFilterB = b();
            if (intentFilterB == null || intentFilterB.countActions() == 0) {
                return;
            }
            if (this.f462a == null) {
                this.f462a = new a();
            }
            e.this.f428f.registerReceiver(this.f462a, intentFilterB);
        }
    }

    private class k extends j {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.appcompat.app.h f465c;

        k(androidx.appcompat.app.h hVar) {
            super();
            this.f465c = hVar;
        }

        @Override // androidx.appcompat.app.e.j
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.e.j
        public int c() {
            return this.f465c.d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.e.j
        public void d() {
            e.this.E();
        }
    }

    private class l extends ContentFrameLayout {
        public l(Context context) {
            super(context);
        }

        private boolean c(int i4, int i5) {
            return i4 < -5 || i5 < -5 || i4 > getWidth() + 5 || i5 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return e.this.R(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !c((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            e.this.M(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i4) {
            setBackgroundDrawable(pkg_c.a.b(getContext(), i4));
        }
    }

    protected static final class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f468a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f469b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f470c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f471d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f472e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f473f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ViewGroup f474g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        View f475h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        View f476i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        androidx.appcompat.view.menu.e f477j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        androidx.appcompat.view.menu.c f478k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Context f479l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f480m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f481n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f482o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f483p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f484q = false;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f485r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Bundle f486s;

        m(int i4) {
            this.f468a = i4;
        }

        androidx.appcompat.view.menu.k a(androidx.appcompat.view.menu.j.a aVar) {
            if (this.f477j == null) {
                return null;
            }
            if (this.f478k == null) {
                androidx.appcompat.view.menu.c cVar = new androidx.appcompat.view.menu.c(this.f479l, pkg_a.g.f107j);
                this.f478k = cVar;
                cVar.g(aVar);
                this.f477j.b(this.f478k);
            }
            return this.f478k.j(this.f474g);
        }

        public boolean b() {
            if (this.f475h == null) {
                return false;
            }
            return this.f476i != null || this.f478k.b().getCount() > 0;
        }

        void c(androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.c cVar;
            androidx.appcompat.view.menu.e eVar2 = this.f477j;
            if (eVar == eVar2) {
                return;
            }
            if (eVar2 != null) {
                eVar2.O(this.f478k);
            }
            this.f477j = eVar;
            if (eVar == null || (cVar = this.f478k) == null) {
                return;
            }
            eVar.b(cVar);
        }

        void d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(pkg_a.a.f0a, typedValue, true);
            int i4 = typedValue.resourceId;
            if (i4 != 0) {
                themeNewTheme.applyStyle(i4, true);
            }
            themeNewTheme.resolveAttribute(pkg_a.a.E, typedValue, true);
            int i5 = typedValue.resourceId;
            if (i5 == 0) {
                i5 = pkg_a.i.f131b;
            }
            themeNewTheme.applyStyle(i5, true);
            pkg_f.d dVar = new pkg_f.d(context, 0);
            dVar.getTheme().setTo(themeNewTheme);
            this.f479l = dVar;
            TypedArray typedArrayObtainStyledAttributes = dVar.obtainStyledAttributes(pkg_a.j.f259z0);
            this.f469b = typedArrayObtainStyledAttributes.getResourceId(pkg_a.j.C0, 0);
            this.f473f = typedArrayObtainStyledAttributes.getResourceId(pkg_a.j.B0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private final class n implements androidx.appcompat.view.menu.j.a {
        n() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void a(androidx.appcompat.view.menu.e eVar, boolean z4) {
            androidx.appcompat.view.menu.e eVarD = eVar.D();
            boolean z5 = eVarD != eVar;
            e eVar2 = e.this;
            if (z5) {
                eVar = eVarD;
            }
            m mVarW = eVar2.W(eVar);
            if (mVarW != null) {
                if (!z5) {
                    e.this.N(mVarW, z4);
                } else {
                    e.this.J(mVarW.f468a, mVarW, eVarD);
                    e.this.N(mVarW, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean b(androidx.appcompat.view.menu.e eVar) {
            Window.Callback callbackC0;
            if (eVar != null) {
                return true;
            }
            e eVar2 = e.this;
            if (!eVar2.B || (callbackC0 = eVar2.c0()) == null || e.this.N) {
                return true;
            }
            callbackC0.onMenuOpened(108, eVar);
            return true;
        }
    }

    static {
        int i4 = Build.VERSION.SDK_INT;
        f423c0 = false;
        f424d0 = new int[]{android.R.attr.windowBackground};
        f425e0 = i4 <= 25;
    }

    e(Activity activity, pkg_b.a aVar) {
        this(activity, null, aVar, activity);
    }

    e(Dialog dialog, pkg_b.a aVar) {
        this(dialog.getContext(), dialog.getWindow(), aVar, dialog);
    }

    private e(Context context, Window window, pkg_b.a aVar, Object obj) {
        Map<Class<?>, Integer> map;
        Integer num;
        androidx.appcompat.app.c cVarF0;
        this.f442t = null;
        this.f443u = true;
        this.O = -100;
        this.W = new a();
        this.f428f = context;
        this.f431i = aVar;
        this.f427e = obj;
        if (this.O == -100 && (obj instanceof Dialog) && (cVarF0 = F0()) != null) {
            this.O = cVarF0.x().i();
        }
        if (this.O == -100 && (num = (map = f422b0).get(obj.getClass())) != null) {
            this.O = num.intValue();
            map.remove(obj.getClass());
        }
        if (window != null) {
            H(window);
        }
        androidx.appcompat.widget.j.h();
    }

    private boolean B0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f429g.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || p.G((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private void E0() {
        if (this.f444v) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    private boolean F(boolean z4) {
        if (this.N) {
            return false;
        }
        int I = I();
        boolean zG0 = G0(k0(I), z4);
        if (I == 0) {
            Z().e();
        } else {
            j jVar = this.S;
            if (jVar != null) {
                jVar.a();
            }
        }
        if (I == 3) {
            Y().e();
        } else {
            j jVar2 = this.T;
            if (jVar2 != null) {
                jVar2.a();
            }
        }
        return zG0;
    }

    private androidx.appcompat.app.c F0() {
        for (Context baseContext = this.f428f; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof androidx.appcompat.app.c) {
                return (androidx.appcompat.app.c) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    private void G() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.f445w.findViewById(android.R.id.content);
        View decorView = this.f429g.getDecorView();
        contentFrameLayout.b(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.f428f.obtainStyledAttributes(pkg_a.j.f259z0);
        typedArrayObtainStyledAttributes.getValue(pkg_a.j.L0, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(pkg_a.j.M0, contentFrameLayout.getMinWidthMinor());
        int i4 = pkg_a.j.J0;
        if (typedArrayObtainStyledAttributes.hasValue(i4)) {
            typedArrayObtainStyledAttributes.getValue(i4, contentFrameLayout.getFixedWidthMajor());
        }
        int i5 = pkg_a.j.K0;
        if (typedArrayObtainStyledAttributes.hasValue(i5)) {
            typedArrayObtainStyledAttributes.getValue(i5, contentFrameLayout.getFixedWidthMinor());
        }
        int i6 = pkg_a.j.H0;
        if (typedArrayObtainStyledAttributes.hasValue(i6)) {
            typedArrayObtainStyledAttributes.getValue(i6, contentFrameLayout.getFixedHeightMajor());
        }
        int i7 = pkg_a.j.I0;
        if (typedArrayObtainStyledAttributes.hasValue(i7)) {
            typedArrayObtainStyledAttributes.getValue(i7, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    private boolean G0(int i4, boolean z4) {
        int i5;
        int i6 = this.f428f.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        boolean z5 = true;
        if (i4 != 1) {
            i5 = i4 != 2 ? i6 : 32;
        } else {
            i5 = 16;
        }
        boolean zI0 = i0();
        boolean z6 = false;
        if ((f425e0 || i5 != i6) && !zI0 && !this.K && (this.f427e instanceof ContextThemeWrapper)) {
            Configuration configuration = new Configuration();
            configuration.uiMode = (configuration.uiMode & (-49)) | i5;
            try {
                ((ContextThemeWrapper) this.f427e).applyOverrideConfiguration(configuration);
                z6 = true;
            } catch (IllegalStateException e4) {
                Log.e("AppCompatDelegate", "updateForNightMode. Calling applyOverrideConfiguration() failed with an exception. Will fall back to using Resources.updateConfiguration()", e4);
            }
        }
        int i7 = this.f428f.getResources().getConfiguration().uiMode & 48;
        if (!z6 && i7 != i5 && z4 && !zI0 && this.K) {
            Object obj = this.f427e;
            if (obj instanceof Activity) {
                pkg_n.a.g((Activity) obj);
                z6 = true;
            }
        }
        if (z6 || i7 == i5) {
            z5 = z6;
        } else {
            H0(i5, zI0);
        }
        if (z5) {
            Object obj2 = this.f427e;
            if (obj2 instanceof androidx.appcompat.app.c) {
                ((androidx.appcompat.app.c) obj2).A(i4);
            }
        }
        return z5;
    }

    private void H(Window window) {
        if (this.f429g != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof h) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        h hVar = new h(callback);
        this.f430h = hVar;
        window.setCallback(hVar);
        w0 w0VarT = w0.t(this.f428f, null, f424d0);
        Drawable drawableH = w0VarT.h(0);
        if (drawableH != null) {
            window.setBackgroundDrawable(drawableH);
        }
        w0VarT.v();
        this.f429g = window;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void H0(int i4, boolean z4) {
        Resources resources = this.f428f.getResources();
        Configuration configuration = new Configuration(resources.getConfiguration());
        configuration.uiMode = i4 | (resources.getConfiguration().uiMode & (-49));
        resources.updateConfiguration(configuration, null);
        if (Build.VERSION.SDK_INT < 26) {
            androidx.appcompat.app.f.a(resources);
        }
        int i5 = this.P;
        if (i5 != 0) {
            this.f428f.setTheme(i5);
            this.f428f.getTheme().applyStyle(this.P, true);
        }
        if (z4) {
            Object obj = this.f427e;
            if (obj instanceof Activity) {
                Activity activity = (Activity) obj;
                if (activity instanceof androidx.lifecycle.g) {
                    if (!((androidx.lifecycle.g) activity).a().b().a(androidx.lifecycle.d.b.STARTED)) {
                        return;
                    }
                } else if (!this.M) {
                    return;
                }
                activity.onConfigurationChanged(configuration);
            }
        }
    }

    private int I() {
        int i4 = this.O;
        return i4 != -100 ? i4 : androidx.appcompat.app.d.h();
    }

    private void L() {
        j jVar = this.S;
        if (jVar != null) {
            jVar.a();
        }
        j jVar2 = this.T;
        if (jVar2 != null) {
            jVar2.a();
        }
    }

    private ViewGroup O() {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.f428f.obtainStyledAttributes(pkg_a.j.f259z0);
        int i4 = pkg_a.j.E0;
        if (!typedArrayObtainStyledAttributes.hasValue(i4)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(pkg_a.j.N0, false)) {
            y(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(i4, false)) {
            y(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(pkg_a.j.F0, false)) {
            y(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(pkg_a.j.G0, false)) {
            y(10);
        }
        this.E = typedArrayObtainStyledAttributes.getBoolean(pkg_a.j.A0, false);
        typedArrayObtainStyledAttributes.recycle();
        V();
        this.f429g.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f428f);
        if (this.F) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(this.D ? pkg_a.g.f112o : pkg_a.g.f111n, (ViewGroup) null);
            p.l0(viewGroup, new b());
        } else if (this.E) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(pkg_a.g.f103f, (ViewGroup) null);
            this.C = false;
            this.B = false;
        } else if (this.B) {
            TypedValue typedValue = new TypedValue();
            this.f428f.getTheme().resolveAttribute(pkg_a.a.f5f, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new pkg_f.d(this.f428f, typedValue.resourceId) : this.f428f).inflate(pkg_a.g.f113p, (ViewGroup) null);
            c0 c0Var = (c0) viewGroup.findViewById(pkg_a.f.f87p);
            this.f435m = c0Var;
            c0Var.setWindowCallback(c0());
            if (this.C) {
                this.f435m.k(109);
            }
            if (this.f448z) {
                this.f435m.k(2);
            }
            if (this.A) {
                this.f435m.k(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.B + ", windowActionBarOverlay: " + this.C + ", android:windowIsFloating: " + this.E + ", windowActionModeOverlay: " + this.D + ", windowNoTitle: " + this.F + " }");
        }
        if (this.f435m == null) {
            this.f446x = (TextView) viewGroup.findViewById(pkg_a.f.M);
        }
        c1.c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(pkg_a.f.f73b);
        ViewGroup viewGroup2 = (ViewGroup) this.f429g.findViewById(android.R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(android.R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f429g.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new c());
        return viewGroup;
    }

    private void U() {
        if (this.f444v) {
            return;
        }
        this.f445w = O();
        CharSequence charSequenceB0 = b0();
        if (!TextUtils.isEmpty(charSequenceB0)) {
            c0 c0Var = this.f435m;
            if (c0Var != null) {
                c0Var.setWindowTitle(charSequenceB0);
            } else if (v0() != null) {
                v0().u(charSequenceB0);
            } else {
                TextView textView = this.f446x;
                if (textView != null) {
                    textView.setText(charSequenceB0);
                }
            }
        }
        G();
        t0(this.f445w);
        this.f444v = true;
        m mVarA0 = a0(0, false);
        if (this.N) {
            return;
        }
        if (mVarA0 == null || mVarA0.f477j == null) {
            h0(108);
        }
    }

    private void V() {
        if (this.f429g == null) {
            Object obj = this.f427e;
            if (obj instanceof Activity) {
                H(((Activity) obj).getWindow());
            }
        }
        if (this.f429g == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    private j Y() {
        if (this.T == null) {
            this.T = new i(this.f428f);
        }
        return this.T;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    private void d0() {
        androidx.appcompat.app.i iVar;
        androidx.appcompat.app.a aVar;
        U();
        if (this.B && this.f432j == null) {
            Object obj = this.f427e;
            if (!(obj instanceof Activity)) {
                if (obj instanceof Dialog) {
                    iVar = new androidx.appcompat.app.i((Dialog) this.f427e);
                }
                aVar = this.f432j;
                if (aVar != null) {
                    aVar.s(this.X);
                }
            }
            iVar = new androidx.appcompat.app.i((Activity) this.f427e, this.C);
            this.f432j = iVar;
            aVar = this.f432j;
            if (aVar != null) {
                aVar.s(this.X);
            }
        }
    }

    private boolean e0(m mVar) {
        View view = mVar.f476i;
        if (view != null) {
            mVar.f475h = view;
            return true;
        }
        if (mVar.f477j == null) {
            return false;
        }
        if (this.f437o == null) {
            this.f437o = new n();
        }
        View view2 = (View) mVar.a(this.f437o);
        mVar.f475h = view2;
        return view2 != null;
    }

    private boolean f0(m mVar) {
        mVar.d(X());
        mVar.f474g = new l(mVar.f479l);
        mVar.f470c = 81;
        return true;
    }

    private boolean g0(m mVar) {
        Context context = this.f428f;
        int i4 = mVar.f468a;
        if ((i4 == 0 || i4 == 108) && this.f435m != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(pkg_a.a.f5f, typedValue, true);
            Resources.Theme themeNewTheme = null;
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(pkg_a.a.f6g, typedValue, true);
            } else {
                theme.resolveAttribute(pkg_a.a.f6g, typedValue, true);
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                pkg_f.d dVar = new pkg_f.d(context, 0);
                dVar.getTheme().setTo(themeNewTheme);
                context = dVar;
            }
        }
        androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(context);
        eVar.R(this);
        mVar.c(eVar);
        return true;
    }

    private void h0(int i4) {
        this.V = (1 << i4) | this.V;
        if (this.U) {
            return;
        }
        p.T(this.f429g.getDecorView(), this.W);
        this.U = true;
    }

    private boolean i0() {
        if (!this.R && (this.f427e instanceof Activity)) {
            PackageManager packageManager = this.f428f.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(this.f428f, this.f427e.getClass()), 0);
                this.Q = (activityInfo == null || (activityInfo.configChanges & 512) == 0) ? false : true;
            } catch (PackageManager.NameNotFoundException e4) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e4);
                this.Q = false;
            }
        }
        this.R = true;
        return this.Q;
    }

    private boolean n0(int i4, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        m mVarA0 = a0(i4, true);
        if (mVarA0.f482o) {
            return false;
        }
        return x0(mVarA0, keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006c  */
    private boolean q0(int i4, KeyEvent keyEvent) {
        boolean zX0;
        c0 c0Var;
        if (this.f438p != null) {
            return false;
        }
        boolean zD = true;
        m mVarA0 = a0(i4, true);
        if (i4 != 0 || (c0Var = this.f435m) == null || !c0Var.g() || ViewConfiguration.get(this.f428f).hasPermanentMenuKey()) {
            boolean z4 = mVarA0.f482o;
            if (z4 || mVarA0.f481n) {
                N(mVarA0, true);
                zD = z4;
            } else if (mVarA0.f480m) {
                if (mVarA0.f485r) {
                    mVarA0.f480m = false;
                    zX0 = x0(mVarA0, keyEvent);
                } else {
                    zX0 = true;
                }
                if (zX0) {
                    u0(mVarA0, keyEvent);
                } else {
                    zD = false;
                }
            } else {
                zD = false;
            }
        } else if (this.f435m.c()) {
            zD = this.f435m.d();
        } else if (this.N || !x0(mVarA0, keyEvent)) {
            zD = false;
        } else {
            zD = this.f435m.e();
        }
        if (zD) {
            AudioManager audioManager = (AudioManager) this.f428f.getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
            } else {
                Log.w("AppCompatDelegate", "Couldn't get audio manager");
            }
        }
        return zD;
    }

    private void u0(m mVar, KeyEvent keyEvent) {
        int i4;
        ViewGroup.LayoutParams layoutParams;
        if (mVar.f482o || this.N) {
            return;
        }
        if (mVar.f468a == 0) {
            if ((this.f428f.getResources().getConfiguration().screenLayout & 15) == 4) {
                return;
            }
        }
        Window.Callback callbackC0 = c0();
        if (callbackC0 != null && !callbackC0.onMenuOpened(mVar.f468a, mVar.f477j)) {
            N(mVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f428f.getSystemService("window");
        if (windowManager != null && x0(mVar, keyEvent)) {
            ViewGroup viewGroup = mVar.f474g;
            if (viewGroup != null && !mVar.f484q) {
                View view = mVar.f476i;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i4 = -1;
                }
                mVar.f481n = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i4, -2, mVar.f471d, mVar.f472e, 1002, 8519680, -3);
                layoutParams2.gravity = mVar.f470c;
                layoutParams2.windowAnimations = mVar.f473f;
                windowManager.addView(mVar.f474g, layoutParams2);
                mVar.f482o = true;
            }
            if (viewGroup == null) {
                if (!f0(mVar) || mVar.f474g == null) {
                    return;
                }
            } else if (mVar.f484q && viewGroup.getChildCount() > 0) {
                mVar.f474g.removeAllViews();
            }
            if (!e0(mVar) || !mVar.b()) {
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = mVar.f475h.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            mVar.f474g.setBackgroundResource(mVar.f469b);
            ViewParent parent = mVar.f475h.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(mVar.f475h);
            }
            mVar.f474g.addView(mVar.f475h, layoutParams3);
            if (!mVar.f475h.hasFocus()) {
                mVar.f475h.requestFocus();
            }
            i4 = -2;
            mVar.f481n = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i4, -2, mVar.f471d, mVar.f472e, 1002, 8519680, -3);
            layoutParams4.gravity = mVar.f470c;
            layoutParams4.windowAnimations = mVar.f473f;
            windowManager.addView(mVar.f474g, layoutParams4);
            mVar.f482o = true;
        }
    }

    private boolean w0(m mVar, int i4, KeyEvent keyEvent, int i5) {
        androidx.appcompat.view.menu.e eVar;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((mVar.f480m || x0(mVar, keyEvent)) && (eVar = mVar.f477j) != null) {
            zPerformShortcut = eVar.performShortcut(i4, keyEvent, i5);
        }
        if (zPerformShortcut && (i5 & 1) == 0 && this.f435m == null) {
            N(mVar, true);
        }
        return zPerformShortcut;
    }

    private boolean x0(m mVar, KeyEvent keyEvent) {
        c0 c0Var;
        c0 c0Var2;
        c0 c0Var3;
        if (this.N) {
            return false;
        }
        if (mVar.f480m) {
            return true;
        }
        m mVar2 = this.I;
        if (mVar2 != null && mVar2 != mVar) {
            N(mVar2, false);
        }
        Window.Callback callbackC0 = c0();
        if (callbackC0 != null) {
            mVar.f476i = callbackC0.onCreatePanelView(mVar.f468a);
        }
        int i4 = mVar.f468a;
        boolean z4 = i4 == 0 || i4 == 108;
        if (z4 && (c0Var3 = this.f435m) != null) {
            c0Var3.f();
        }
        if (mVar.f476i == null) {
            if (z4) {
                v0();
            }
            androidx.appcompat.view.menu.e eVar = mVar.f477j;
            if (eVar == null || mVar.f485r) {
                if (eVar == null && (!g0(mVar) || mVar.f477j == null)) {
                    return false;
                }
                if (z4 && this.f435m != null) {
                    if (this.f436n == null) {
                        this.f436n = new f();
                    }
                    this.f435m.a(mVar.f477j, this.f436n);
                }
                mVar.f477j.d0();
                if (!callbackC0.onCreatePanelMenu(mVar.f468a, mVar.f477j)) {
                    mVar.c(null);
                    if (z4 && (c0Var = this.f435m) != null) {
                        c0Var.a(null, this.f436n);
                    }
                    return false;
                }
                mVar.f485r = false;
            }
            mVar.f477j.d0();
            Bundle bundle = mVar.f486s;
            if (bundle != null) {
                mVar.f477j.P(bundle);
                mVar.f486s = null;
            }
            if (!callbackC0.onPreparePanel(0, mVar.f476i, mVar.f477j)) {
                if (z4 && (c0Var2 = this.f435m) != null) {
                    c0Var2.a(null, this.f436n);
                }
                mVar.f477j.c0();
                return false;
            }
            boolean z5 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            mVar.f483p = z5;
            mVar.f477j.setQwertyMode(z5);
            mVar.f477j.c0();
        }
        mVar.f480m = true;
        mVar.f481n = false;
        this.I = mVar;
        return true;
    }

    private void y0(androidx.appcompat.view.menu.e eVar, boolean z4) {
        c0 c0Var = this.f435m;
        if (c0Var == null || !c0Var.g() || (ViewConfiguration.get(this.f428f).hasPermanentMenuKey() && !this.f435m.b())) {
            m mVarA0 = a0(0, true);
            mVarA0.f484q = true;
            N(mVarA0, false);
            u0(mVarA0, null);
            return;
        }
        Window.Callback callbackC0 = c0();
        if (this.f435m.c() && z4) {
            this.f435m.d();
            if (this.N) {
                return;
            }
            callbackC0.onPanelClosed(108, a0(0, true).f477j);
            return;
        }
        if (callbackC0 == null || this.N) {
            return;
        }
        if (this.U && (this.V & 1) != 0) {
            this.f429g.getDecorView().removeCallbacks(this.W);
            this.W.run();
        }
        m mVarA1 = a0(0, true);
        androidx.appcompat.view.menu.e eVar2 = mVarA1.f477j;
        if (eVar2 == null || mVarA1.f485r || !callbackC0.onPreparePanel(0, mVarA1.f476i, eVar2)) {
            return;
        }
        callbackC0.onMenuOpened(108, mVarA1.f477j);
        this.f435m.e();
    }

    private int z0(int i4) {
        if (i4 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        }
        if (i4 != 9) {
            return i4;
        }
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return 109;
    }

    @Override // androidx.appcompat.app.d
    public void A(View view) {
        U();
        ViewGroup viewGroup = (ViewGroup) this.f445w.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f430h.a().onContentChanged();
    }

    final boolean A0() {
        ViewGroup viewGroup;
        return this.f444v && (viewGroup = this.f445w) != null && p.H(viewGroup);
    }

    @Override // androidx.appcompat.app.d
    public void B(View view, ViewGroup.LayoutParams layoutParams) {
        U();
        ViewGroup viewGroup = (ViewGroup) this.f445w.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f430h.a().onContentChanged();
    }

    @Override // androidx.appcompat.app.d
    public void C(int i4) {
        this.P = i4;
    }

    public pkg_f.b C0(pkg_f.b.a aVar) {
        pkg_b.a aVar2;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        pkg_f.b bVar = this.f438p;
        if (bVar != null) {
            bVar.c();
        }
        g gVar = new g(aVar);
        androidx.appcompat.app.a aVarK = k();
        if (aVarK != null) {
            pkg_f.b bVarV = aVarK.v(gVar);
            this.f438p = bVarV;
            if (bVarV != null && (aVar2 = this.f431i) != null) {
                aVar2.j(bVarV);
            }
        }
        if (this.f438p == null) {
            this.f438p = D0(gVar);
        }
        return this.f438p;
    }

    @Override // androidx.appcompat.app.d
    public final void D(CharSequence charSequence) {
        this.f434l = charSequence;
        c0 c0Var = this.f435m;
        if (c0Var != null) {
            c0Var.setWindowTitle(charSequence);
            return;
        }
        if (v0() != null) {
            v0().u(charSequence);
            return;
        }
        TextView textView = this.f446x;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    pkg_f.b D0(pkg_f.b.a aVar) {
        pkg_f.b bVarI;
        Context dVar;
        pkg_b.a aVar2;
        T();
        pkg_f.b bVar = this.f438p;
        if (bVar != null) {
            bVar.c();
        }
        if (!(aVar instanceof g)) {
            aVar = new g(aVar);
        }
        pkg_b.a aVar3 = this.f431i;
        if (aVar3 == null || this.N) {
            bVarI = null;
        } else {
            try {
                bVarI = aVar3.i(aVar);
            } catch (AbstractMethodError unused) {
                bVarI = null;
            }
        }
        if (bVarI != null) {
            this.f438p = bVarI;
        } else {
            if (this.f439q == null) {
                if (this.E) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.f428f.getTheme();
                    theme.resolveAttribute(pkg_a.a.f5f, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.f428f.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        dVar = new pkg_f.d(this.f428f, 0);
                        dVar.getTheme().setTo(themeNewTheme);
                    } else {
                        dVar = this.f428f;
                    }
                    this.f439q = new ActionBarContextView(dVar);
                    PopupWindow popupWindow = new PopupWindow(dVar, (AttributeSet) null, pkg_a.a.f8i);
                    this.f440r = popupWindow;
                    androidx.core.widget.h.b(popupWindow, 2);
                    this.f440r.setContentView(this.f439q);
                    this.f440r.setWidth(-1);
                    dVar.getTheme().resolveAttribute(pkg_a.a.f1b, typedValue, true);
                    this.f439q.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, dVar.getResources().getDisplayMetrics()));
                    this.f440r.setHeight(-2);
                    this.f441s = new d();
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.f445w.findViewById(pkg_a.f.f79h);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(X()));
                        this.f439q = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (this.f439q != null) {
                T();
                this.f439q.k();
                pkg_f.e eVar = new pkg_f.e(this.f439q.getContext(), this.f439q, aVar, this.f440r == null);
                if (aVar.b(eVar, eVar.e())) {
                    eVar.k();
                    this.f439q.h(eVar);
                    this.f438p = eVar;
                    if (A0()) {
                        this.f439q.setAlpha(0.0f);
                        t tVarA = p.c(this.f439q).a(1.0f);
                        this.f442t = tVarA;
                        tVarA.f(new C0005e());
                    } else {
                        this.f439q.setAlpha(1.0f);
                        this.f439q.setVisibility(0);
                        this.f439q.sendAccessibilityEvent(32);
                        if (this.f439q.getParent() instanceof View) {
                            p.Y((View) this.f439q.getParent());
                        }
                    }
                    if (this.f440r != null) {
                        this.f429g.getDecorView().post(this.f441s);
                    }
                } else {
                    this.f438p = null;
                }
            }
        }
        pkg_f.b bVar2 = this.f438p;
        if (bVar2 != null && (aVar2 = this.f431i) != null) {
            aVar2.j(bVar2);
        }
        return this.f438p;
    }

    public boolean E() {
        return F(true);
    }

    int I0(int i4) {
        boolean z4;
        boolean z5;
        ActionBarContextView actionBarContextView = this.f439q;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z4 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f439q.getLayoutParams();
            boolean z6 = true;
            if (this.f439q.isShown()) {
                if (this.Y == null) {
                    this.Y = new Rect();
                    this.Z = new Rect();
                }
                Rect rect = this.Y;
                Rect rect2 = this.Z;
                rect.set(0, i4, 0, 0);
                c1.a(this.f445w, rect, rect2);
                if (marginLayoutParams.topMargin != (rect2.top == 0 ? i4 : 0)) {
                    marginLayoutParams.topMargin = i4;
                    View view = this.f447y;
                    if (view == null) {
                        View view2 = new View(this.f428f);
                        this.f447y = view2;
                        view2.setBackgroundColor(this.f428f.getResources().getColor(pkg_a.c.f27a));
                        this.f445w.addView(this.f447y, -1, new ViewGroup.LayoutParams(-1, i4));
                    } else {
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams.height != i4) {
                            layoutParams.height = i4;
                            this.f447y.setLayoutParams(layoutParams);
                        }
                    }
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = this.f447y != null;
                if (!this.D && z6) {
                    i4 = 0;
                }
                boolean z7 = z6;
                z6 = z5;
                z4 = z7;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z4 = false;
            } else {
                z4 = false;
                z6 = false;
            }
            if (z6) {
                this.f439q.setLayoutParams(marginLayoutParams);
            }
        }
        View view3 = this.f447y;
        if (view3 != null) {
            view3.setVisibility(z4 ? 0 : 8);
        }
        return i4;
    }

    void J(int i4, m mVar, Menu menu) {
        if (menu == null) {
            if (mVar == null && i4 >= 0) {
                m[] mVarArr = this.H;
                if (i4 < mVarArr.length) {
                    mVar = mVarArr[i4];
                }
            }
            if (mVar != null) {
                menu = mVar.f477j;
            }
        }
        if ((mVar == null || mVar.f482o) && !this.N) {
            this.f430h.a().onPanelClosed(i4, menu);
        }
    }

    void K(androidx.appcompat.view.menu.e eVar) {
        if (this.G) {
            return;
        }
        this.G = true;
        this.f435m.l();
        Window.Callback callbackC0 = c0();
        if (callbackC0 != null && !this.N) {
            callbackC0.onPanelClosed(108, eVar);
        }
        this.G = false;
    }

    void M(int i4) {
        N(a0(i4, true), true);
    }

    void N(m mVar, boolean z4) {
        ViewGroup viewGroup;
        c0 c0Var;
        if (z4 && mVar.f468a == 0 && (c0Var = this.f435m) != null && c0Var.c()) {
            K(mVar.f477j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f428f.getSystemService("window");
        if (windowManager != null && mVar.f482o && (viewGroup = mVar.f474g) != null) {
            windowManager.removeView(viewGroup);
            if (z4) {
                J(mVar.f468a, mVar, null);
            }
        }
        mVar.f480m = false;
        mVar.f481n = false;
        mVar.f482o = false;
        mVar.f475h = null;
        mVar.f484q = true;
        if (this.I == mVar) {
            this.I = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View P(View view, String str, Context context, AttributeSet attributeSet) {
        AppCompatViewInflater appCompatViewInflater;
        boolean zB0 = false;
        if (this.f426a0 == null) {
            String string = this.f428f.obtainStyledAttributes(pkg_a.j.f259z0).getString(pkg_a.j.D0);
            if (string == null || AppCompatViewInflater.class.getName().equals(string)) {
                appCompatViewInflater = new AppCompatViewInflater();
            } else {
                try {
                    this.f426a0 = (AppCompatViewInflater) Class.forName(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    appCompatViewInflater = new AppCompatViewInflater();
                    this.f426a0 = appCompatViewInflater;
                }
            }
            this.f426a0 = appCompatViewInflater;
        }
        boolean z4 = f423c0;
        if (z4) {
            if (!(attributeSet instanceof XmlPullParser)) {
                zB0 = B0((ViewParent) view);
            } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                zB0 = true;
            }
        }
        return this.f426a0.q(view, str, context, attributeSet, zB0, z4, true, b1.b());
    }

    void Q() {
        androidx.appcompat.view.menu.e eVar;
        c0 c0Var = this.f435m;
        if (c0Var != null) {
            c0Var.l();
        }
        if (this.f440r != null) {
            this.f429g.getDecorView().removeCallbacks(this.f441s);
            if (this.f440r.isShowing()) {
                try {
                    this.f440r.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f440r = null;
        }
        T();
        m mVarA0 = a0(0, false);
        if (mVarA0 == null || (eVar = mVarA0.f477j) == null) {
            return;
        }
        eVar.close();
    }

    boolean R(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f427e;
        if (((obj instanceof pkg_y.d.a) || (obj instanceof pkg_b.b)) && (decorView = this.f429g.getDecorView()) != null && pkg_y.d.d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f430h.a().dispatchKeyEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? m0(keyCode, keyEvent) : p0(keyCode, keyEvent);
    }

    void S(int i4) {
        m mVarA0;
        m mVarA1 = a0(i4, true);
        if (mVarA1.f477j != null) {
            Bundle bundle = new Bundle();
            mVarA1.f477j.Q(bundle);
            if (bundle.size() > 0) {
                mVarA1.f486s = bundle;
            }
            mVarA1.f477j.d0();
            mVarA1.f477j.clear();
        }
        mVarA1.f485r = true;
        mVarA1.f484q = true;
        if ((i4 != 108 && i4 != 0) || this.f435m == null || (mVarA0 = a0(0, false)) == null) {
            return;
        }
        mVarA0.f480m = false;
        x0(mVarA0, null);
    }

    void T() {
        t tVar = this.f442t;
        if (tVar != null) {
            tVar.b();
        }
    }

    m W(Menu menu) {
        m[] mVarArr = this.H;
        int length = mVarArr != null ? mVarArr.length : 0;
        for (int i4 = 0; i4 < length; i4++) {
            m mVar = mVarArr[i4];
            if (mVar != null && mVar.f477j == menu) {
                return mVar;
            }
        }
        return null;
    }

    final Context X() {
        androidx.appcompat.app.a aVarK = k();
        Context contextK = aVarK != null ? aVarK.k() : null;
        return contextK == null ? this.f428f : contextK;
    }

    final j Z() {
        if (this.S == null) {
            this.S = new k(androidx.appcompat.app.h.a(this.f428f));
        }
        return this.S;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        m mVarW;
        Window.Callback callbackC0 = c0();
        if (callbackC0 == null || this.N || (mVarW = W(eVar.D())) == null) {
            return false;
        }
        return callbackC0.onMenuItemSelected(mVarW.f468a, menuItem);
    }

    protected m a0(int i4, boolean z4) {
        m[] mVarArr = this.H;
        if (mVarArr == null || mVarArr.length <= i4) {
            m[] mVarArr2 = new m[i4 + 1];
            if (mVarArr != null) {
                System.arraycopy(mVarArr, 0, mVarArr2, 0, mVarArr.length);
            }
            this.H = mVarArr2;
            mVarArr = mVarArr2;
        }
        m mVar = mVarArr[i4];
        if (mVar != null) {
            return mVar;
        }
        m mVar2 = new m(i4);
        mVarArr[i4] = mVar2;
        return mVar2;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(androidx.appcompat.view.menu.e eVar) {
        y0(eVar, true);
    }

    final CharSequence b0() {
        Object obj = this.f427e;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f434l;
    }

    @Override // androidx.appcompat.app.d
    public void c(View view, ViewGroup.LayoutParams layoutParams) {
        U();
        ((ViewGroup) this.f445w.findViewById(android.R.id.content)).addView(view, layoutParams);
        this.f430h.a().onContentChanged();
    }

    final Window.Callback c0() {
        return this.f429g.getCallback();
    }

    @Override // androidx.appcompat.app.d
    public void d(Context context) {
        F(false);
        this.K = true;
    }

    @Override // androidx.appcompat.app.d
    public <T extends View> T g(int i4) {
        U();
        return (T) this.f429g.findViewById(i4);
    }

    @Override // androidx.appcompat.app.d
    public int i() {
        return this.O;
    }

    @Override // androidx.appcompat.app.d
    public MenuInflater j() {
        if (this.f433k == null) {
            d0();
            androidx.appcompat.app.a aVar = this.f432j;
            this.f433k = new pkg_f.g(aVar != null ? aVar.k() : this.f428f);
        }
        return this.f433k;
    }

    public boolean j0() {
        return this.f443u;
    }

    @Override // androidx.appcompat.app.d
    public androidx.appcompat.app.a k() {
        d0();
        return this.f432j;
    }

    int k0(int i4) {
        j jVarZ;
        if (i4 == -100) {
            return -1;
        }
        if (i4 != -1) {
            if (i4 != 0) {
                if (i4 != 1 && i4 != 2) {
                    if (i4 != 3) {
                        throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                    }
                    jVarZ = Y();
                }
            } else {
                if (((UiModeManager) this.f428f.getSystemService(UiModeManager.class)).getNightMode() == 0) {
                    return -1;
                }
                jVarZ = Z();
            }
            return jVarZ.c();
        }
        return i4;
    }

    @Override // androidx.appcompat.app.d
    public void l() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f428f);
        if (layoutInflaterFrom.getFactory() == null) {
            pkg_y.e.a(layoutInflaterFrom, this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof e) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    boolean l0() {
        pkg_f.b bVar = this.f438p;
        if (bVar != null) {
            bVar.c();
            return true;
        }
        androidx.appcompat.app.a aVarK = k();
        return aVarK != null && aVarK.h();
    }

    @Override // androidx.appcompat.app.d
    public void m() {
        androidx.appcompat.app.a aVarK = k();
        if (aVarK == null || !aVarK.m()) {
            h0(0);
        }
    }

    boolean m0(int i4, KeyEvent keyEvent) {
        if (i4 == 4) {
            this.J = (keyEvent.getFlags() & 128) != 0;
        } else if (i4 == 82) {
            n0(0, keyEvent);
            return true;
        }
        return false;
    }

    boolean o0(int i4, KeyEvent keyEvent) {
        androidx.appcompat.app.a aVarK = k();
        if (aVarK != null && aVarK.p(i4, keyEvent)) {
            return true;
        }
        m mVar = this.I;
        if (mVar != null && w0(mVar, keyEvent.getKeyCode(), keyEvent, 1)) {
            m mVar2 = this.I;
            if (mVar2 != null) {
                mVar2.f481n = true;
            }
            return true;
        }
        if (this.I == null) {
            m mVarA0 = a0(0, true);
            x0(mVarA0, keyEvent);
            boolean zW0 = w0(mVarA0, keyEvent.getKeyCode(), keyEvent, 1);
            mVarA0.f480m = false;
            if (zW0) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return P(view, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // androidx.appcompat.app.d
    public void p(Configuration configuration) {
        androidx.appcompat.app.a aVarK;
        if (this.B && this.f444v && (aVarK = k()) != null) {
            aVarK.n(configuration);
        }
        androidx.appcompat.widget.j.b().g(this.f428f);
        F(false);
    }

    boolean p0(int i4, KeyEvent keyEvent) {
        if (i4 == 4) {
            boolean z4 = this.J;
            this.J = false;
            m mVarA0 = a0(0, false);
            if (mVarA0 != null && mVarA0.f482o) {
                if (!z4) {
                    N(mVarA0, true);
                }
                return true;
            }
            if (l0()) {
                return true;
            }
        } else if (i4 == 82) {
            q0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.d
    public void q(Bundle bundle) {
        this.K = true;
        F(false);
        V();
        Object obj = this.f427e;
        if (obj instanceof Activity) {
            String strC = null;
            try {
                strC = pkg_n.e.c((Activity) obj);
            } catch (IllegalArgumentException unused) {
            }
            if (strC != null) {
                androidx.appcompat.app.a aVarV0 = v0();
                if (aVarV0 == null) {
                    this.X = true;
                } else {
                    aVarV0.s(true);
                }
            }
        }
        this.L = true;
    }

    @Override // androidx.appcompat.app.d
    public void r() {
        androidx.appcompat.app.d.o(this);
        if (this.U) {
            this.f429g.getDecorView().removeCallbacks(this.W);
        }
        this.M = false;
        this.N = true;
        androidx.appcompat.app.a aVar = this.f432j;
        if (aVar != null) {
            aVar.o();
        }
        L();
    }

    void r0(int i4) {
        androidx.appcompat.app.a aVarK;
        if (i4 != 108 || (aVarK = k()) == null) {
            return;
        }
        aVarK.i(true);
    }

    @Override // androidx.appcompat.app.d
    public void s(Bundle bundle) {
        U();
    }

    void s0(int i4) {
        if (i4 == 108) {
            androidx.appcompat.app.a aVarK = k();
            if (aVarK != null) {
                aVarK.i(false);
                return;
            }
            return;
        }
        if (i4 == 0) {
            m mVarA0 = a0(i4, true);
            if (mVarA0.f482o) {
                N(mVarA0, false);
            }
        }
    }

    @Override // androidx.appcompat.app.d
    public void t() {
        androidx.appcompat.app.a aVarK = k();
        if (aVarK != null) {
            aVarK.t(true);
        }
    }

    void t0(ViewGroup viewGroup) {
    }

    @Override // androidx.appcompat.app.d
    public void u(Bundle bundle) {
        if (this.O != -100) {
            f422b0.put(this.f427e.getClass(), Integer.valueOf(this.O));
        }
    }

    @Override // androidx.appcompat.app.d
    public void v() {
        this.M = true;
        E();
        androidx.appcompat.app.d.n(this);
    }

    final androidx.appcompat.app.a v0() {
        return this.f432j;
    }

    @Override // androidx.appcompat.app.d
    public void w() {
        this.M = false;
        androidx.appcompat.app.d.o(this);
        androidx.appcompat.app.a aVarK = k();
        if (aVarK != null) {
            aVarK.t(false);
        }
        if (this.f427e instanceof Dialog) {
            L();
        }
    }

    @Override // androidx.appcompat.app.d
    public boolean y(int i4) {
        int iZ0 = z0(i4);
        if (this.F && iZ0 == 108) {
            return false;
        }
        if (this.B && iZ0 == 1) {
            this.B = false;
        }
        if (iZ0 == 1) {
            E0();
            this.F = true;
            return true;
        }
        if (iZ0 == 2) {
            E0();
            this.f448z = true;
            return true;
        }
        if (iZ0 == 5) {
            E0();
            this.A = true;
            return true;
        }
        if (iZ0 == 10) {
            E0();
            this.D = true;
            return true;
        }
        if (iZ0 == 108) {
            E0();
            this.B = true;
            return true;
        }
        if (iZ0 != 109) {
            return this.f429g.requestFeature(iZ0);
        }
        E0();
        this.C = true;
        return true;
    }

    @Override // androidx.appcompat.app.d
    public void z(int i4) {
        U();
        ViewGroup viewGroup = (ViewGroup) this.f445w.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f428f).inflate(i4, viewGroup);
        this.f430h.a().onContentChanged();
    }
}
