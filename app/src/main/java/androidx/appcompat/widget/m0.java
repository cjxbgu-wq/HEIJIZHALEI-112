package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public final class m0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static m0 f1088i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakHashMap<Context, pkg_k.h<ColorStateList>> f1090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private pkg_k.a<String, b> f1091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private pkg_k.h<String> f1092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final WeakHashMap<Context, pkg_k.d<WeakReference<Drawable.ConstantState>>> f1093d = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TypedValue f1094e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1095f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c f1096g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final PorterDuff.Mode f1087h = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final a f1089j = new a(6);

    private static class a extends pkg_k.e<Integer, PorterDuffColorFilter> {
        public a(int i4) {
            super(i4);
        }

        private static int h(int i4, PorterDuff.Mode mode) {
            return ((i4 + 31) * 31) + mode.hashCode();
        }

        PorterDuffColorFilter i(int i4, PorterDuff.Mode mode) {
            return c(Integer.valueOf(h(i4, mode)));
        }

        PorterDuffColorFilter j(int i4, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return d(Integer.valueOf(h(i4, mode)), porterDuffColorFilter);
        }
    }

    private interface b {
        Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    interface c {
        Drawable a(m0 m0Var, Context context, int i4);

        boolean b(Context context, int i4, Drawable drawable);

        ColorStateList c(Context context, int i4);

        boolean d(Context context, int i4, Drawable drawable);

        PorterDuff.Mode e(int i4);
    }

    private synchronized boolean a(Context context, long j4, Drawable drawable) {
        boolean z4;
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState != null) {
            pkg_k.d<WeakReference<Drawable.ConstantState>> dVar = this.f1093d.get(context);
            if (dVar == null) {
                dVar = new pkg_k.d<>();
                this.f1093d.put(context, dVar);
            }
            dVar.j(j4, new WeakReference<>(constantState));
            z4 = true;
        } else {
            z4 = false;
        }
        return z4;
    }

    private void b(Context context, int i4, ColorStateList colorStateList) {
        if (this.f1090a == null) {
            this.f1090a = new WeakHashMap<>();
        }
        pkg_k.h<ColorStateList> hVar = this.f1090a.get(context);
        if (hVar == null) {
            hVar = new pkg_k.h<>();
            this.f1090a.put(context, hVar);
        }
        hVar.a(i4, colorStateList);
    }

    private void c(Context context) {
        if (this.f1095f) {
            return;
        }
        this.f1095f = true;
        Drawable drawableI = i(context, pkg_e.a.f3589a);
        if (drawableI == null || !p(drawableI)) {
            this.f1095f = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    private static long d(TypedValue typedValue) {
        return (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
    }

    private Drawable e(Context context, int i4) {
        if (this.f1094e == null) {
            this.f1094e = new TypedValue();
        }
        TypedValue typedValue = this.f1094e;
        context.getResources().getValue(i4, typedValue, true);
        long jD = d(typedValue);
        Drawable drawableH = h(context, jD);
        if (drawableH != null) {
            return drawableH;
        }
        c cVar = this.f1096g;
        Drawable drawableA = cVar == null ? null : cVar.a(this, context, i4);
        if (drawableA != null) {
            drawableA.setChangingConfigurations(typedValue.changingConfigurations);
            a(context, jD, drawableA);
        }
        return drawableA;
    }

    private static PorterDuffColorFilter f(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return k(colorStateList.getColorForState(iArr, 0), mode);
    }

    public static synchronized m0 g() {
        if (f1088i == null) {
            m0 m0Var = new m0();
            f1088i = m0Var;
            o(m0Var);
        }
        return f1088i;
    }

    private synchronized Drawable h(Context context, long j4) {
        pkg_k.d<WeakReference<Drawable.ConstantState>> dVar = this.f1093d.get(context);
        if (dVar == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> weakReferenceE = dVar.e(j4);
        if (weakReferenceE != null) {
            Drawable.ConstantState constantState = weakReferenceE.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            dVar.c(j4);
        }
        return null;
    }

    public static synchronized PorterDuffColorFilter k(int i4, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterI;
        a aVar = f1089j;
        porterDuffColorFilterI = aVar.i(i4, mode);
        if (porterDuffColorFilterI == null) {
            porterDuffColorFilterI = new PorterDuffColorFilter(i4, mode);
            aVar.j(i4, mode, porterDuffColorFilterI);
        }
        return porterDuffColorFilterI;
    }

    private ColorStateList m(Context context, int i4) {
        pkg_k.h<ColorStateList> hVar;
        WeakHashMap<Context, pkg_k.h<ColorStateList>> weakHashMap = this.f1090a;
        if (weakHashMap == null || (hVar = weakHashMap.get(context)) == null) {
            return null;
        }
        return hVar.e(i4);
    }

    private static void o(m0 m0Var) {
    }

    private static boolean p(Drawable drawable) {
        return (drawable instanceof pkg_h0.b) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    private Drawable q(Context context, int i4) {
        int next;
        pkg_k.a<String, b> aVar = this.f1091b;
        if (aVar == null || aVar.isEmpty()) {
            return null;
        }
        pkg_k.h<String> hVar = this.f1092c;
        if (hVar != null) {
            String strE = hVar.e(i4);
            if ("appcompat_skip_skip".equals(strE) || (strE != null && this.f1091b.get(strE) == null)) {
                return null;
            }
        } else {
            this.f1092c = new pkg_k.h<>();
        }
        if (this.f1094e == null) {
            this.f1094e = new TypedValue();
        }
        TypedValue typedValue = this.f1094e;
        Resources resources = context.getResources();
        resources.getValue(i4, typedValue, true);
        long jD = d(typedValue);
        Drawable drawableH = h(context, jD);
        if (drawableH != null) {
            return drawableH;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i4);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.f1092c.a(i4, name);
                b bVar = this.f1091b.get(name);
                if (bVar != null) {
                    drawableH = bVar.a(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableH != null) {
                    drawableH.setChangingConfigurations(typedValue.changingConfigurations);
                    a(context, jD, drawableH);
                }
            } catch (Exception e4) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e4);
            }
        }
        if (drawableH == null) {
            this.f1092c.a(i4, "appcompat_skip_skip");
        }
        return drawableH;
    }

    private Drawable u(Context context, int i4, boolean z4, Drawable drawable) {
        ColorStateList colorStateListL = l(context, i4);
        if (colorStateListL == null) {
            c cVar = this.f1096g;
            if ((cVar == null || !cVar.d(context, i4, drawable)) && !w(context, i4, drawable) && z4) {
                return null;
            }
            return drawable;
        }
        if (e0.a(drawable)) {
            drawable = drawable.mutate();
        }
        Drawable drawableM = pkg_r.a.m(drawable);
        pkg_r.a.j(drawableM, colorStateListL);
        PorterDuff.Mode modeN = n(i4);
        if (modeN == null) {
            return drawableM;
        }
        pkg_r.a.k(drawableM, modeN);
        return drawableM;
    }

    static void v(Drawable drawable, u0 u0Var, int[] iArr) {
        if (e0.a(drawable) && drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        boolean z4 = u0Var.f1181d;
        if (z4 || u0Var.f1180c) {
            drawable.setColorFilter(f(z4 ? u0Var.f1178a : null, u0Var.f1180c ? u0Var.f1179b : f1087h, iArr));
        } else {
            drawable.clearColorFilter();
        }
    }

    public synchronized Drawable i(Context context, int i4) {
        return j(context, i4, false);
    }

    synchronized Drawable j(Context context, int i4, boolean z4) {
        Drawable drawableQ;
        c(context);
        drawableQ = q(context, i4);
        if (drawableQ == null) {
            drawableQ = e(context, i4);
        }
        if (drawableQ == null) {
            drawableQ = pkg_o.a.c(context, i4);
        }
        if (drawableQ != null) {
            drawableQ = u(context, i4, z4, drawableQ);
        }
        if (drawableQ != null) {
            e0.b(drawableQ);
        }
        return drawableQ;
    }

    synchronized ColorStateList l(Context context, int i4) {
        ColorStateList colorStateListM;
        colorStateListM = m(context, i4);
        if (colorStateListM == null) {
            c cVar = this.f1096g;
            colorStateListM = cVar == null ? null : cVar.c(context, i4);
            if (colorStateListM != null) {
                b(context, i4, colorStateListM);
            }
        }
        return colorStateListM;
    }

    PorterDuff.Mode n(int i4) {
        c cVar = this.f1096g;
        if (cVar == null) {
            return null;
        }
        return cVar.e(i4);
    }

    public synchronized void r(Context context) {
        pkg_k.d<WeakReference<Drawable.ConstantState>> dVar = this.f1093d.get(context);
        if (dVar != null) {
            dVar.a();
        }
    }

    synchronized Drawable s(Context context, b1 b1Var, int i4) {
        Drawable drawableQ = q(context, i4);
        if (drawableQ == null) {
            drawableQ = b1Var.c(i4);
        }
        if (drawableQ == null) {
            return null;
        }
        return u(context, i4, false, drawableQ);
    }

    public synchronized void t(c cVar) {
        this.f1096g = cVar;
    }

    boolean w(Context context, int i4, Drawable drawable) {
        c cVar = this.f1096g;
        return cVar != null && cVar.b(context, i4, drawable);
    }
}
