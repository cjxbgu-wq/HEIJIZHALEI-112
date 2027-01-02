package e3;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final m f3631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final h3.a[] f3632b;

    static {
        m mVar = null;
        try {
            mVar = (m) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (mVar == null) {
            mVar = new m();
        }
        f3631a = mVar;
        f3632b = new h3.a[0];
    }

    public static String a(g gVar) {
        return f3631a.b(gVar);
    }
}
