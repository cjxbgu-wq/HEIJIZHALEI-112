package f;

import a.j;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.widget.e0;
import androidx.appcompat.widget.w0;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class g extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Class<?>[] f3655e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Class<?>[] f3656f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object[] f3657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object[] f3658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Context f3659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f3660d;

    private static class a implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Class<?>[] f3661c = {MenuItem.class};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f3662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Method f3663b;

        public a(Object obj, String str) {
            this.f3662a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f3663b = cls.getMethod(str, f3661c);
            } catch (Exception e4) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e4);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f3663b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f3663b.invoke(this.f3662a, menuItem)).booleanValue();
                }
                this.f3663b.invoke(this.f3662a, menuItem);
                return true;
            } catch (Exception e4) {
                throw new RuntimeException(e4);
            }
        }
    }

    private class b {
        y.b A;
        private CharSequence B;
        private CharSequence C;
        private ColorStateList D = null;
        private PorterDuff.Mode E = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Menu f3664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f3665b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f3666c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f3667d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f3668e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f3669f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f3670g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f3671h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f3672i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f3673j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private CharSequence f3674k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private CharSequence f3675l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f3676m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private char f3677n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f3678o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private char f3679p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f3680q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f3681r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f3682s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f3683t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f3684u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f3685v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f3686w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private String f3687x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private String f3688y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private String f3689z;

        public b(Menu menu) {
            this.f3664a = menu;
            h();
        }

        private char c(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        private <T> T e(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, g.this.f3659c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e4) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e4);
                return null;
            }
        }

        private void i(MenuItem menuItem) {
            boolean z4 = false;
            menuItem.setChecked(this.f3682s).setVisible(this.f3683t).setEnabled(this.f3684u).setCheckable(this.f3681r >= 1).setTitleCondensed(this.f3675l).setIcon(this.f3676m);
            int i4 = this.f3685v;
            if (i4 >= 0) {
                menuItem.setShowAsAction(i4);
            }
            if (this.f3689z != null) {
                if (g.this.f3659c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(g.this.b(), this.f3689z));
            }
            boolean z5 = menuItem instanceof androidx.appcompat.view.menu.g;
            if (z5) {
            }
            if (this.f3681r >= 2) {
                if (z5) {
                    ((androidx.appcompat.view.menu.g) menuItem).t(true);
                } else if (menuItem instanceof g.c) {
                    ((g.c) menuItem).h(true);
                }
            }
            String str = this.f3687x;
            if (str != null) {
                menuItem.setActionView((View) e(str, g.f3655e, g.this.f3657a));
                z4 = true;
            }
            int i5 = this.f3686w;
            if (i5 > 0) {
                if (z4) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i5);
                }
            }
            y.b bVar = this.A;
            if (bVar != null) {
                y.g.a(menuItem, bVar);
            }
            y.g.c(menuItem, this.B);
            y.g.g(menuItem, this.C);
            y.g.b(menuItem, this.f3677n, this.f3678o);
            y.g.f(menuItem, this.f3679p, this.f3680q);
            PorterDuff.Mode mode = this.E;
            if (mode != null) {
                y.g.e(menuItem, mode);
            }
            ColorStateList colorStateList = this.D;
            if (colorStateList != null) {
                y.g.d(menuItem, colorStateList);
            }
        }

        public void a() {
            this.f3671h = true;
            i(this.f3664a.add(this.f3665b, this.f3672i, this.f3673j, this.f3674k));
        }

        public SubMenu b() {
            this.f3671h = true;
            SubMenu subMenuAddSubMenu = this.f3664a.addSubMenu(this.f3665b, this.f3672i, this.f3673j, this.f3674k);
            i(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        public boolean d() {
            return this.f3671h;
        }

        public void f(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = g.this.f3659c.obtainStyledAttributes(attributeSet, j.f220r1);
            this.f3665b = typedArrayObtainStyledAttributes.getResourceId(j.f230t1, 0);
            this.f3666c = typedArrayObtainStyledAttributes.getInt(j.f240v1, 0);
            this.f3667d = typedArrayObtainStyledAttributes.getInt(j.f245w1, 0);
            this.f3668e = typedArrayObtainStyledAttributes.getInt(j.f250x1, 0);
            this.f3669f = typedArrayObtainStyledAttributes.getBoolean(j.f235u1, true);
            this.f3670g = typedArrayObtainStyledAttributes.getBoolean(j.f225s1, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void g(AttributeSet attributeSet) {
            w0 w0VarT = w0.t(g.this.f3659c, attributeSet, j.f255y1);
            this.f3672i = w0VarT.n(j.B1, 0);
            this.f3673j = (w0VarT.k(j.E1, this.f3666c) & (-65536)) | (w0VarT.k(j.F1, this.f3667d) & 65535);
            this.f3674k = w0VarT.p(j.G1);
            this.f3675l = w0VarT.p(j.H1);
            this.f3676m = w0VarT.n(j.f260z1, 0);
            this.f3677n = c(w0VarT.o(j.I1));
            this.f3678o = w0VarT.k(j.P1, 4096);
            this.f3679p = c(w0VarT.o(j.J1));
            this.f3680q = w0VarT.k(j.T1, 4096);
            int i4 = j.K1;
            this.f3681r = w0VarT.r(i4) ? w0VarT.a(i4, false) : this.f3668e;
            this.f3682s = w0VarT.a(j.C1, false);
            this.f3683t = w0VarT.a(j.D1, this.f3669f);
            this.f3684u = w0VarT.a(j.A1, this.f3670g);
            this.f3685v = w0VarT.k(j.U1, -1);
            this.f3689z = w0VarT.o(j.L1);
            this.f3686w = w0VarT.n(j.M1, 0);
            this.f3687x = w0VarT.o(j.O1);
            String strO = w0VarT.o(j.N1);
            this.f3688y = strO;
            boolean z4 = strO != null;
            if (z4 && this.f3686w == 0 && this.f3687x == null) {
                this.A = (y.b) e(strO, g.f3656f, g.this.f3658b);
            } else {
                if (z4) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.A = null;
            }
            this.B = w0VarT.p(j.Q1);
            this.C = w0VarT.p(j.V1);
            int i5 = j.S1;
            if (w0VarT.r(i5)) {
                this.E = e0.c(w0VarT.k(i5, -1), this.E);
            } else {
                this.E = null;
            }
            int i6 = j.R1;
            if (w0VarT.r(i6)) {
                this.D = w0VarT.c(i6);
            } else {
                this.D = null;
            }
            w0VarT.v();
            this.f3671h = false;
        }

        public void h() {
            this.f3665b = 0;
            this.f3666c = 0;
            this.f3667d = 0;
            this.f3668e = 0;
            this.f3669f = true;
            this.f3670g = true;
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f3655e = clsArr;
        f3656f = clsArr;
    }

    public g(Context context) {
        super(context);
        this.f3659c = context;
        Object[] objArr = {context};
        this.f3657a = objArr;
        this.f3658b = objArr;
    }

    private Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    private void c(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        do {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                    break;
                }
                throw new RuntimeException("Expecting menu, got " + name);
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        String str = null;
        boolean z4 = false;
        boolean z5 = false;
        while (!z4) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z5 && name2.equals(str)) {
                        str = null;
                        z5 = false;
                    } else if (name2.equals("group")) {
                        bVar.h();
                    } else if (name2.equals("item")) {
                        if (!bVar.d()) {
                            y.b bVar2 = bVar.A;
                            if (bVar2 == null || !bVar2.a()) {
                                bVar.a();
                            } else {
                                bVar.b();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z4 = true;
                    }
                }
            } else if (!z5) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    bVar.f(attributeSet);
                } else if (name3.equals("item")) {
                    bVar.g(attributeSet);
                } else if (name3.equals("menu")) {
                    c(xmlPullParser, attributeSet, bVar.b());
                } else {
                    str = name3;
                    z5 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    Object b() {
        if (this.f3660d == null) {
            this.f3660d = a(this.f3659c);
        }
        return this.f3660d;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i4, Menu menu) {
        if (!(menu instanceof s.a)) {
            super.inflate(i4, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                layout = this.f3659c.getResources().getLayout(i4);
                c(layout, Xml.asAttributeSet(layout), menu);
                if (layout != null) {
                    layout.close();
                }
            } catch (IOException e4) {
                throw new InflateException("Error inflating menu XML", e4);
            } catch (XmlPullParserException e5) {
                throw new InflateException("Error inflating menu XML", e5);
            }
        } catch (Throwable th) {
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
