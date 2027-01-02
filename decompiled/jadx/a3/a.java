package a3;

import e3.f;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class a extends z2.a {

    /* JADX INFO: renamed from: a3.a$a, reason: collision with other inner class name */
    private static final class C0001a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0001a f304a = new C0001a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Integer f305b;

        static {
            Integer num;
            Integer num2 = null;
            try {
                Object obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
                num = obj instanceof Integer ? (Integer) obj : null;
            } catch (Throwable unused) {
            }
            if (num != null) {
                if (num.intValue() > 0) {
                    num2 = num;
                }
            }
            f305b = num2;
        }

        private C0001a() {
        }
    }

    private final boolean b(int i4) {
        Integer num = C0001a.f305b;
        return num == null || num.intValue() >= i4;
    }

    @Override // z2.a
    public void a(Throwable th, Throwable th2) {
        f.e(th, "cause");
        f.e(th2, "exception");
        if (b(19)) {
            th.addSuppressed(th2);
        } else {
            super.a(th, th2);
        }
    }
}
