package q;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class c extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Class<?> f5506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Constructor<?> f5507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Method f5508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Method f5509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f5510f;

    c() {
    }

    private static boolean g(Object obj, String str, int i4, boolean z4) throws NoSuchMethodException {
        j();
        try {
            return ((Boolean) f5508d.invoke(obj, str, Integer.valueOf(i4), Boolean.valueOf(z4))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e4) {
            throw new RuntimeException(e4);
        }
    }

    private static Typeface h(Object obj) throws NoSuchMethodException {
        j();
        try {
            Object objNewInstance = Array.newInstance(f5506b, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f5509e.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException e4) {
            throw new RuntimeException(e4);
        }
    }

    private File i(ParcelFileDescriptor parcelFileDescriptor) {
        try {
            String str = Os.readlink("/proc/self/fd/" + parcelFileDescriptor.getFd());
            if (OsConstants.S_ISREG(Os.stat(str).st_mode)) {
                return new File(str);
            }
        } catch (ErrnoException unused) {
        }
        return null;
    }

    private static void j() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (f5510f) {
            return;
        }
        f5510f = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(new Class[0]);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e4) {
            Log.e("TypefaceCompatApi21Impl", e4.getClass().getName(), e4);
            method = null;
            cls = null;
            method2 = null;
        }
        f5507c = constructor;
        f5506b = cls;
        f5508d = method2;
        f5509e = method;
    }

    private static Object k() throws NoSuchMethodException {
        j();
        try {
            return f5507c.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e4) {
            throw new RuntimeException(e4);
        }
    }

    @Override // q.h
    public Typeface a(Context context, p.a.b bVar, Resources resources, int i4) throws NoSuchMethodException {
        Object objK = k();
        for (p.a.c cVar : bVar.a()) {
            File fileE = i.e(context);
            if (fileE == null) {
                return null;
            }
            try {
                if (!i.c(fileE, resources, cVar.b())) {
                    fileE.delete();
                    return null;
                }
                boolean zG = g(objK, fileE.getPath(), cVar.e(), cVar.f());
                fileE.delete();
                if (!zG) {
                    return null;
                }
            } catch (RuntimeException unused) {
                fileE.delete();
                return null;
            } catch (Throwable th) {
                fileE.delete();
                throw th;
            }
        }
        return h(objK);
    }

    @Override // q.h
    public Typeface b(Context context, CancellationSignal cancellationSignal, v.b.f[] fVarArr, int i4) {
        if (fVarArr.length < 1) {
            return null;
        }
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
                File fileI = i(parcelFileDescriptorOpenFileDescriptor);
                if (fileI != null && fileI.canRead()) {
                    Typeface typefaceCreateFromFile = Typeface.createFromFile(fileI);
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceCreateFromFile;
                }
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    Typeface typefaceC = super.c(context, fileInputStream);
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceC;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (Throwable th6) {
                        th4.addSuppressed(th6);
                    }
                    throw th5;
                }
            }
        } catch (IOException unused) {
            return null;
        }
    }
}
