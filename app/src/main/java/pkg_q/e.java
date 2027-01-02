package pkg_q;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;

public class e extends c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final Class<?> f5515g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final Constructor<?> f5516h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final Method f5517i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final Method f5518j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final Method f5519k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected final Method f5520l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final Method f5521m;

    public e() {
        Method methodT;
        Constructor<?> constructorV;
        Method methodR;
        Method methodS;
        Method methodW;
        Method methodQ;
        Class<?> cls = null;
        try {
            Class<?> clsU = u();
            constructorV = v(clsU);
            methodR = r(clsU);
            methodS = s(clsU);
            methodW = w(clsU);
            methodQ = q(clsU);
            methodT = t(clsU);
            cls = clsU;
        } catch (ClassNotFoundException | NoSuchMethodException e4) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class " + e4.getClass().getName(), e4);
            methodT = null;
            constructorV = null;
            methodR = null;
            methodS = null;
            methodW = null;
            methodQ = null;
        }
        this.f5515g = cls;
        this.f5516h = constructorV;
        this.f5517i = methodR;
        this.f5518j = methodS;
        this.f5519k = methodW;
        this.f5520l = methodQ;
        this.f5521m = methodT;
    }

    private Object k() {
        try {
            return this.f5516h.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    private void l(Object obj) {
        try {
            this.f5520l.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    private boolean m(Context context, Object obj, String str, int i4, int i5, int i6, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f5517i.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private boolean n(Object obj, ByteBuffer byteBuffer, int i4, int i5, int i6) {
        try {
            return ((Boolean) this.f5518j.invoke(obj, byteBuffer, Integer.valueOf(i4), null, Integer.valueOf(i5), Integer.valueOf(i6))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private boolean o(Object obj) {
        try {
            return ((Boolean) this.f5519k.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private boolean p() {
        if (this.f5517i == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.f5517i != null;
    }

    @Override // q.c, q.h
    public Typeface a(Context context, pkg_p.a.b bVar, Resources resources, int i4) {
        if (!p()) {
            return super.a(context, bVar, resources, i4);
        }
        Object objK = k();
        if (objK == null) {
            return null;
        }
        for (pkg_p.a.c cVar : bVar.a()) {
            if (!m(context, objK, cVar.a(), cVar.c(), cVar.e(), cVar.f() ? 1 : 0, FontVariationAxis.fromFontVariationSettings(cVar.d()))) {
                l(objK);
                return null;
            }
        }
        if (o(objK)) {
            return h(objK);
        }
        return null;
    }

    @Override // q.c, q.h
    public Typeface b(Context context, CancellationSignal cancellationSignal, v.b.f[] fVarArr, int i4) {
        Typeface typefaceH;
        if (fVarArr.length < 1) {
            return null;
        }
        if (!p()) {
            v.b.f fVarF = f(fVarArr, i4);
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(fVarF.c(), "r", cancellationSignal);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(fVarF.d()).setItalic(fVarF.e()).build();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceBuild;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
            } catch (IOException unused) {
                return null;
            }
        }
        Map<Uri, ByteBuffer> mapI = v.b.i(context, fVarArr, cancellationSignal);
        Object objK = k();
        if (objK == null) {
            return null;
        }
        boolean z4 = false;
        for (v.b.f fVar : fVarArr) {
            ByteBuffer byteBuffer = mapI.get(fVar.c());
            if (byteBuffer != null) {
                if (!n(objK, byteBuffer, fVar.b(), fVar.d(), fVar.e() ? 1 : 0)) {
                    l(objK);
                    return null;
                }
                z4 = true;
            }
        }
        if (!z4) {
            l(objK);
            return null;
        }
        if (o(objK) && (typefaceH = h(objK)) != null) {
            return Typeface.create(typefaceH, i4);
        }
        return null;
    }

    @Override // q.h
    public Typeface d(Context context, Resources resources, int i4, String str, int i5) {
        if (!p()) {
            return super.d(context, resources, i4, str, i5);
        }
        Object objK = k();
        if (objK == null) {
            return null;
        }
        if (!m(context, objK, str, 0, -1, -1, null)) {
            l(objK);
            return null;
        }
        if (o(objK)) {
            return h(objK);
        }
        return null;
    }

    protected Typeface h(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(this.f5515g, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f5521m.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    protected Method q(Class<?> cls) throws NoSuchMethodException {
        return cls.getMethod("abortCreation", new Class[0]);
    }

    protected Method r(Class<?> cls) throws NoSuchMethodException {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    protected Method s(Class<?> cls) throws NoSuchMethodException {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    protected Method t(Class<?> cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    protected Class<?> u() throws ClassNotFoundException {
        return Class.forName("android.graphics.FontFamily");
    }

    protected Constructor<?> v(Class<?> cls) throws NoSuchMethodException {
        return cls.getConstructor(new Class[0]);
    }

    protected Method w(Class<?> cls) throws NoSuchMethodException {
        return cls.getMethod("freeze", new Class[0]);
    }
}
