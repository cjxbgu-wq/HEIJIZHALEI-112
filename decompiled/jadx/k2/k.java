package k2;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.Toast;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class k {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Handler f4415h = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f4416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p f4417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f4419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f4420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Runnable f4421f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Runnable f4422g;

    class a implements Runnable {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            k.this.g();
        }

        @Override // java.lang.Runnable
        @SuppressLint({"WrongConstant"})
        public void run() {
            WindowManager windowManagerA = k.this.f4417b.a();
            if (windowManagerA == null) {
                return;
            }
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.height = -2;
            layoutParams.width = -2;
            layoutParams.format = -3;
            layoutParams.flags = 152;
            layoutParams.packageName = k.this.f4418c;
            layoutParams.gravity = k.this.f4416a.d();
            layoutParams.x = k.this.f4416a.j();
            layoutParams.y = k.this.f4416a.k();
            layoutParams.verticalMargin = k.this.f4416a.h();
            layoutParams.horizontalMargin = k.this.f4416a.e();
            layoutParams.windowAnimations = k.this.f4416a.b();
            if (k.this.f4420e) {
                layoutParams.type = Build.VERSION.SDK_INT >= 26 ? 2038 : 2003;
            }
            try {
                windowManagerA.addView(k.this.f4416a.i(), layoutParams);
                k.f4415h.postDelayed(new Runnable() { // from class: k2.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4414b.b();
                    }
                }, k.this.f4416a.c() == 1 ? k.this.f4416a.f() : k.this.f4416a.g());
                k.this.f4417b.b(k.this);
                k.this.j(true);
                k kVar = k.this;
                kVar.l(kVar.f4416a.i());
            } catch (WindowManager.BadTokenException | IllegalStateException e4) {
                e4.printStackTrace();
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    WindowManager windowManagerA = k.this.f4417b.a();
                    if (windowManagerA == null) {
                    } else {
                        windowManagerA.removeViewImmediate(k.this.f4416a.i());
                    }
                } catch (IllegalArgumentException e4) {
                    e4.printStackTrace();
                }
            } finally {
                k.this.f4417b.c();
                k.this.j(false);
            }
        }
    }

    k(Activity activity, d dVar) {
        this((Context) activity, dVar);
        this.f4420e = false;
        this.f4417b = new p(activity);
    }

    k(Application application, d dVar) {
        this((Context) application, dVar);
        this.f4420e = true;
        this.f4417b = new p(application);
    }

    private k(Context context, d dVar) {
        this.f4421f = new a();
        this.f4422g = new b();
        this.f4416a = dVar;
        this.f4418c = context.getPackageName();
    }

    private boolean h() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(View view) {
        Context context = view.getContext();
        AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(64);
            accessibilityEventObtain.setClassName(Toast.class.getName());
            accessibilityEventObtain.setPackageName(context.getPackageName());
            view.dispatchPopulateAccessibilityEvent(accessibilityEventObtain);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    void g() {
        if (i()) {
            Handler handler = f4415h;
            handler.removeCallbacks(this.f4421f);
            if (h()) {
                this.f4422g.run();
            } else {
                handler.removeCallbacks(this.f4422g);
                handler.post(this.f4422g);
            }
        }
    }

    boolean i() {
        return this.f4419d;
    }

    void j(boolean z4) {
        this.f4419d = z4;
    }

    void k() {
        if (i()) {
            return;
        }
        if (h()) {
            this.f4421f.run();
            return;
        }
        Handler handler = f4415h;
        handler.removeCallbacks(this.f4421f);
        handler.post(this.f4421f);
    }
}
