package q;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
@SuppressLint({"NewApi"})
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final h f5504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final k.e<String, Typeface> f5505b;

    static {
        h dVar;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 29) {
            dVar = new g();
        } else if (i4 >= 28) {
            dVar = new f();
        } else if (i4 >= 26) {
            dVar = new e();
        } else {
            dVar = d.i() ? new d() : new c();
        }
        f5504a = dVar;
        f5505b = new k.e<>(16);
    }

    public static Typeface a(Context context, Typeface typeface, int i4) {
        if (context != null) {
            return Typeface.create(typeface, i4);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    public static Typeface b(Context context, CancellationSignal cancellationSignal, v.b.f[] fVarArr, int i4) {
        return f5504a.b(context, cancellationSignal, fVarArr, i4);
    }

    public static Typeface c(Context context, p.a.InterfaceC0065a interfaceC0065a, Resources resources, int i4, int i5, p.b.a aVar, Handler handler, boolean z4) {
        Typeface typefaceA;
        if (interfaceC0065a instanceof p.a.d) {
            p.a.d dVar = (p.a.d) interfaceC0065a;
            boolean z5 = false;
            if (!z4 ? aVar == null : dVar.a() == 0) {
                z5 = true;
            }
            typefaceA = v.b.g(context, dVar.b(), aVar, handler, z5, z4 ? dVar.c() : -1, i5);
        } else {
            typefaceA = f5504a.a(context, (p.a.b) interfaceC0065a, resources, i5);
            if (aVar != null) {
                if (typefaceA != null) {
                    aVar.b(typefaceA, handler);
                } else {
                    aVar.a(-3, handler);
                }
            }
        }
        if (typefaceA != null) {
            f5505b.d(e(resources, i4, i5), typefaceA);
        }
        return typefaceA;
    }

    public static Typeface d(Context context, Resources resources, int i4, String str, int i5) {
        Typeface typefaceD = f5504a.d(context, resources, i4, str, i5);
        if (typefaceD != null) {
            f5505b.d(e(resources, i4, i5), typefaceD);
        }
        return typefaceD;
    }

    private static String e(Resources resources, int i4, int i5) {
        return resources.getResourcePackageName(i4) + "-" + i4 + "-" + i5;
    }

    public static Typeface f(Resources resources, int i4, int i5) {
        return f5505b.c(e(resources, i4, i5));
    }
}
