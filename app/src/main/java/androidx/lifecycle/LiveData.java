package androidx.lifecycle;

public abstract class LiveData<T> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final Object f1679j = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f1680a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private pkg_i.b<m<? super T>, LiveData<T>.b> f1681b = new pkg_i.b<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f1682c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Object f1683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    volatile Object f1684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1685f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1686g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1687h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Runnable f1688i;

    class LifecycleBoundObserver extends LiveData<T>.b implements e {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final g f1689e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ LiveData f1690f;

        LifecycleBoundObserver(g gVar, m<? super T> mVar) {
            super(mVar);
            this.f1690f = LiveData.this;
            this.f1689e = gVar;
        }

        @Override // androidx.lifecycle.e
        public void d(g gVar, d.a aVar) {
            if (this.f1689e.a().b() == d.b.DESTROYED) {
                this.f1690f.f(this.f1692a);
            } else {
                h(j());
            }
        }

        @Override // androidx.lifecycle.LiveData.b
        void i() {
            this.f1689e.a().c(this);
        }

        @Override // androidx.lifecycle.LiveData.b
        boolean j() {
            return this.f1689e.a().b().a(d.b.STARTED);
        }
    }

    class a implements Runnable {
        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (LiveData.this.f1680a) {
                obj = LiveData.this.f1684e;
                LiveData.this.f1684e = LiveData.f1679j;
            }
            LiveData.this.g((T) obj);
        }
    }

    private abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final m<? super T> f1692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f1693b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1694c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ LiveData f1695d;

        b(m<? super T> mVar) {
            this.f1695d = LiveData.this;
            this.f1692a = mVar;
        }

        void h(boolean z4) {
            if (z4 == this.f1693b) {
                return;
            }
            this.f1693b = z4;
            LiveData liveData = this.f1695d;
            int i4 = liveData.f1682c;
            boolean z5 = i4 == 0;
            liveData.f1682c = i4 + (z4 ? 1 : -1);
            if (z5 && z4) {
                liveData.d();
            }
            LiveData liveData2 = this.f1695d;
            if (liveData2.f1682c == 0 && !this.f1693b) {
                liveData2.e();
            }
            if (this.f1693b) {
                this.f1695d.c(this);
            }
        }

        void i() {
        }

        abstract boolean j();
    }

    public LiveData() {
        Object obj = f1679j;
        this.f1683d = obj;
        this.f1684e = obj;
        this.f1685f = -1;
        this.f1688i = new a();
    }

    private static void a(String str) {
        if (pkg_h.a.d().b()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    private void b(LiveData<T>.b bVar) {
        if (bVar.f1693b) {
            if (!bVar.j()) {
                bVar.h(false);
                return;
            }
            int i4 = bVar.f1694c;
            int i5 = this.f1685f;
            if (i4 >= i5) {
                return;
            }
            bVar.f1694c = i5;
            bVar.f1692a.a((T) this.f1683d);
        }
    }

    void c(LiveData<T>.b bVar) {
        if (this.f1686g) {
            this.f1687h = true;
            return;
        }
        this.f1686g = true;
        do {
            this.f1687h = false;
            if (bVar != null) {
                b(bVar);
                bVar = null;
            } else {
                pkg_i.b<m<? super T>, LiveData<T>.b>.d dVarD = this.f1681b.d();
                while (dVarD.hasNext()) {
                    b((b) dVarD.next().getValue());
                    if (this.f1687h) {
                        break;
                    }
                }
            }
        } while (this.f1687h);
        this.f1686g = false;
    }

    protected void d() {
    }

    protected void e() {
    }

    public void f(m<? super T> mVar) {
        a("removeObserver");
        LiveData<T>.b bVarG = this.f1681b.g(mVar);
        if (bVarG == null) {
            return;
        }
        bVarG.i();
        bVarG.h(false);
    }

    protected void g(T t4) {
        a("setValue");
        this.f1685f++;
        this.f1683d = t4;
        c(null);
    }
}
