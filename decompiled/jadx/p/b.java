package p;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;
import x.h;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class b {

    public static abstract class a {

        /* JADX INFO: renamed from: p.b$a$a, reason: collision with other inner class name */
        class RunnableC0066a implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Typeface f5404b;

            RunnableC0066a(Typeface typeface) {
                this.f5404b = typeface;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.d(this.f5404b);
            }
        }

        /* JADX INFO: renamed from: p.b$a$b, reason: collision with other inner class name */
        class RunnableC0067b implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f5406b;

            RunnableC0067b(int i4) {
                this.f5406b = i4;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.c(this.f5406b);
            }
        }

        public final void a(int i4, Handler handler) {
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
            }
            handler.post(new RunnableC0067b(i4));
        }

        public final void b(Typeface typeface, Handler handler) {
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
            }
            handler.post(new RunnableC0066a(typeface));
        }

        public abstract void c(int i4);

        public abstract void d(Typeface typeface);
    }

    public static Drawable a(Resources resources, int i4, Resources.Theme theme) {
        return resources.getDrawable(i4, theme);
    }

    public static Typeface b(Context context, int i4) {
        if (context.isRestricted()) {
            return null;
        }
        return e(context, i4, new TypedValue(), 0, null, null, false);
    }

    public static Typeface c(Context context, int i4, TypedValue typedValue, int i5, a aVar) {
        if (context.isRestricted()) {
            return null;
        }
        return e(context, i4, typedValue, i5, aVar, null, true);
    }

    public static void d(Context context, int i4, a aVar, Handler handler) {
        h.c(aVar);
        if (context.isRestricted()) {
            aVar.a(-4, handler);
        } else {
            e(context, i4, new TypedValue(), 0, aVar, handler, false);
        }
    }

    private static Typeface e(Context context, int i4, TypedValue typedValue, int i5, a aVar, Handler handler, boolean z4) {
        Resources resources = context.getResources();
        resources.getValue(i4, typedValue, true);
        Typeface typefaceF = f(context, resources, typedValue, i4, i5, aVar, handler, z4);
        if (typefaceF != null || aVar != null) {
            return typefaceF;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i4) + " could not be retrieved.");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a0  */
    private static Typeface f(Context context, Resources resources, TypedValue typedValue, int i4, int i5, a aVar, Handler handler, boolean z4) {
        StringBuilder sb;
        String str;
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i4) + "\" (" + Integer.toHexString(i4) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        if (!string.startsWith("res/")) {
            if (aVar != null) {
                aVar.a(-3, handler);
            }
            return null;
        }
        Typeface typefaceF = q.b.f(resources, i4, i5);
        if (typefaceF != null) {
            if (aVar != null) {
                aVar.b(typefaceF, handler);
            }
            return typefaceF;
        }
        try {
            if (!string.toLowerCase().endsWith(".xml")) {
                Typeface typefaceD = q.b.d(context, resources, i4, string, i5);
                if (aVar != null) {
                    if (typefaceD != null) {
                        aVar.b(typefaceD, handler);
                    } else {
                        aVar.a(-3, handler);
                    }
                }
                return typefaceD;
            }
            p.a.InterfaceC0065a interfaceC0065aB = p.a.b(resources.getXml(i4), resources);
            if (interfaceC0065aB != null) {
                return q.b.c(context, interfaceC0065aB, resources, i4, i5, aVar, handler, z4);
            }
            Log.e("ResourcesCompat", "Failed to find font-family tag");
            if (aVar != null) {
                aVar.a(-3, handler);
            }
            return null;
        } catch (IOException e4) {
            e = e4;
            sb = new StringBuilder();
            str = "Failed to read xml resource ";
            sb.append(str);
            sb.append(string);
            Log.e("ResourcesCompat", sb.toString(), e);
            if (aVar != null) {
                aVar.a(-3, handler);
            }
            return null;
        } catch (XmlPullParserException e5) {
            e = e5;
            sb = new StringBuilder();
            str = "Failed to parse xml resource ";
            sb.append(str);
            sb.append(string);
            Log.e("ResourcesCompat", sb.toString(), e);
            if (aVar != null) {
                aVar.a(-3, handler);
            }
            return null;
        }
    }
}
