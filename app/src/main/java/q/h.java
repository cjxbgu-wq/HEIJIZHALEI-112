package q;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import java.io.File;
import java.io.InputStream;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ConcurrentHashMap<Long, p.a.b> f5522a = new ConcurrentHashMap<>();

    class a implements b<v.b.f> {
        a() {
        }

        @Override // q.h.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int a(v.b.f fVar) {
            return fVar.d();
        }

        @Override // q.h.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean b(v.b.f fVar) {
            return fVar.e();
        }
    }

    private interface b<T> {
        int a(T t4);

        boolean b(T t4);
    }

    h() {
    }

    private static <T> T e(T[] tArr, int i4, b<T> bVar) {
        int i5 = (i4 & 1) == 0 ? 400 : 700;
        boolean z4 = (i4 & 2) != 0;
        T t4 = null;
        int i6 = Integer.MAX_VALUE;
        for (T t5 : tArr) {
            int iAbs = (Math.abs(bVar.a(t5) - i5) * 2) + (bVar.b(t5) == z4 ? 0 : 1);
            if (t4 == null || i6 > iAbs) {
                t4 = t5;
                i6 = iAbs;
            }
        }
        return t4;
    }

    public Typeface a(Context context, p.a.b bVar, Resources resources, int i4) {
        throw null;
    }

    public Typeface b(Context context, CancellationSignal cancellationSignal, v.b.f[] fVarArr, int i4) {
        throw null;
    }

    protected Typeface c(Context context, InputStream inputStream) {
        File fileE = i.e(context);
        if (fileE == null) {
            return null;
        }
        try {
            if (i.d(fileE, inputStream)) {
                return Typeface.createFromFile(fileE.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileE.delete();
        }
    }

    public Typeface d(Context context, Resources resources, int i4, String str, int i5) {
        File fileE = i.e(context);
        if (fileE == null) {
            return null;
        }
        try {
            if (i.c(fileE, resources, i4)) {
                return Typeface.createFromFile(fileE.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileE.delete();
        }
    }

    protected v.b.f f(v.b.f[] fVarArr, int i4) {
        return (v.b.f) e(fVarArr, i4, new a());
    }
}
