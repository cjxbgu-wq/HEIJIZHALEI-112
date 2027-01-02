package p2;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class j {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f5441k = "j";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private q2.g f5442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HandlerThread f5443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f5444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private g f5445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f5446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Rect f5447f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f5448g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f5449h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Handler.Callback f5450i = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final q2.p f5451j = new b();

    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i4 = message.what;
            if (i4 == l1.k.f4524e) {
                j.this.g((r) message.obj);
                return true;
            }
            if (i4 != l1.k.f4528i) {
                return true;
            }
            j.this.h();
            return true;
        }
    }

    class b implements q2.p {
        b() {
        }

        @Override // q2.p
        public void a(Exception exc) {
            synchronized (j.this.f5449h) {
                if (j.this.f5448g) {
                    j.this.f5444c.obtainMessage(l1.k.f4528i).sendToTarget();
                }
            }
        }

        @Override // q2.p
        public void b(r rVar) {
            synchronized (j.this.f5449h) {
                if (j.this.f5448g) {
                    j.this.f5444c.obtainMessage(l1.k.f4524e, rVar).sendToTarget();
                }
            }
        }
    }

    public j(q2.g gVar, g gVar2, Handler handler) {
        s.a();
        this.f5442a = gVar;
        this.f5445d = gVar2;
        this.f5446e = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(r rVar) {
        Message messageObtain;
        long jCurrentTimeMillis = System.currentTimeMillis();
        rVar.d(this.f5447f);
        g1.j jVarF = f(rVar);
        g1.q qVarC = jVarF != null ? this.f5445d.c(jVarF) : null;
        if (qVarC != null) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Log.d(f5441k, "Found barcode in " + (jCurrentTimeMillis2 - jCurrentTimeMillis) + " ms");
            if (this.f5446e != null) {
                messageObtain = Message.obtain(this.f5446e, l1.k.f4526g, new c(qVarC, rVar));
                messageObtain.setData(new Bundle());
                messageObtain.sendToTarget();
            }
        } else {
            Handler handler = this.f5446e;
            if (handler != null) {
                messageObtain = Message.obtain(handler, l1.k.f4525f);
                messageObtain.sendToTarget();
            }
        }
        if (this.f5446e != null) {
            Message.obtain(this.f5446e, l1.k.f4527h, c.e(this.f5445d.d(), rVar)).sendToTarget();
        }
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        this.f5442a.v(this.f5451j);
    }

    protected g1.j f(r rVar) {
        if (this.f5447f == null) {
            return null;
        }
        return rVar.a();
    }

    public void i(Rect rect) {
        this.f5447f = rect;
    }

    public void j(g gVar) {
        this.f5445d = gVar;
    }

    public void k() {
        s.a();
        HandlerThread handlerThread = new HandlerThread(f5441k);
        this.f5443b = handlerThread;
        handlerThread.start();
        this.f5444c = new Handler(this.f5443b.getLooper(), this.f5450i);
        this.f5448g = true;
        h();
    }

    public void l() {
        s.a();
        synchronized (this.f5449h) {
            this.f5448g = false;
            this.f5444c.removeCallbacksAndMessages(null);
            this.f5443b.quit();
        }
    }
}
