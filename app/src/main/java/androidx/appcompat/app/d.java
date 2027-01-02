package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public abstract class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f419b = -100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final k.b<WeakReference<d>> f420c = new k.b<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f421d = new Object();

    d() {
    }

    public static d e(Activity activity, b.a aVar) {
        return new e(activity, aVar);
    }

    public static d f(Dialog dialog, b.a aVar) {
        return new e(dialog, aVar);
    }

    public static int h() {
        return f419b;
    }

    static void n(d dVar) {
        synchronized (f421d) {
            x(dVar);
            f420c.add(new WeakReference<>(dVar));
        }
    }

    static void o(d dVar) {
        synchronized (f421d) {
            x(dVar);
        }
    }

    private static void x(d dVar) {
        synchronized (f421d) {
            Iterator<WeakReference<d>> it = f420c.iterator();
            while (it.hasNext()) {
                d dVar2 = it.next().get();
                if (dVar2 == dVar || dVar2 == null) {
                    it.remove();
                }
            }
        }
    }

    public abstract void A(View view);

    public abstract void B(View view, ViewGroup.LayoutParams layoutParams);

    public void C(int i4) {
    }

    public abstract void D(CharSequence charSequence);

    public abstract void c(View view, ViewGroup.LayoutParams layoutParams);

    public void d(Context context) {
    }

    public abstract <T extends View> T g(int i4);

    public int i() {
        return -100;
    }

    public abstract MenuInflater j();

    public abstract a k();

    public abstract void l();

    public abstract void m();

    public abstract void p(Configuration configuration);

    public abstract void q(Bundle bundle);

    public abstract void r();

    public abstract void s(Bundle bundle);

    public abstract void t();

    public abstract void u(Bundle bundle);

    public abstract void v();

    public abstract void w();

    public abstract boolean y(int i4);

    public abstract void z(int i4);
}
