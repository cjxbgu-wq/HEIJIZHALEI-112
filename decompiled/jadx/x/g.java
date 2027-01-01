package x;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class g<T> extends f<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f6465c;

    public g(int i4) {
        super(i4);
        this.f6465c = new Object();
    }

    @Override // x.f, x.e
    public boolean a(T t4) {
        boolean zA;
        synchronized (this.f6465c) {
            zA = super.a(t4);
        }
        return zA;
    }

    @Override // x.f, x.e
    public T b() {
        T t4;
        synchronized (this.f6465c) {
            t4 = (T) super.b();
        }
        return t4;
    }
}
