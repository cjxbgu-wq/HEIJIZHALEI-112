package u2;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class h<T> implements c<T>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d3.a<? extends T> f6219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile Object f6220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f6221d;

    public h(d3.a<? extends T> aVar, Object obj) {
        e3.f.e(aVar, "initializer");
        this.f6219b = aVar;
        this.f6220c = j.f6222a;
        this.f6221d = obj == null ? this : obj;
    }

    public /* synthetic */ h(d3.a aVar, Object obj, int i4, e3.d dVar) {
        this(aVar, (i4 & 2) != 0 ? null : obj);
    }

    public boolean a() {
        return this.f6220c != j.f6222a;
    }

    @Override // u2.c
    public T getValue() {
        T tD;
        T t4 = (T) this.f6220c;
        j jVar = j.f6222a;
        if (t4 != jVar) {
            return t4;
        }
        synchronized (this.f6221d) {
            tD = (T) this.f6220c;
            if (tD == jVar) {
                d3.a<? extends T> aVar = this.f6219b;
                e3.f.b(aVar);
                tD = aVar.d();
                this.f6220c = tD;
                this.f6219b = null;
            }
        }
        return tD;
    }

    public String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
