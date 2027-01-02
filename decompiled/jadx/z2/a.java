package z2;

import e3.f;
import java.lang.reflect.Method;
import v2.j;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class a {

    /* JADX INFO: renamed from: z2.a$a, reason: collision with other inner class name */
    private static final class C0100a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0100a f6689a = new C0100a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Method f6690b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Method f6691c;

        /* JADX WARN: Code duplicated, block: B:10:0x003d  */
        static {
            Method method;
            Method method2;
            boolean z4;
            Method[] methods = Throwable.class.getMethods();
            f.b(methods);
            int length = methods.length;
            int i4 = 0;
            while (true) {
                method = null;
                if (i4 >= length) {
                    method2 = null;
                    break;
                }
                method2 = methods[i4];
                if (f.a(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    f.d(parameterTypes, "getParameterTypes(...)");
                    if (f.a(j.u(parameterTypes), Throwable.class)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                } else {
                    z4 = false;
                }
                if (z4) {
                    break;
                } else {
                    i4++;
                }
            }
            f6690b = method2;
            for (Method method3 : methods) {
                if (f.a(method3.getName(), "getSuppressed")) {
                    method = method3;
                    break;
                }
            }
            f6691c = method;
        }

        private C0100a() {
        }
    }

    public void a(Throwable th, Throwable th2) {
        f.e(th, "cause");
        f.e(th2, "exception");
        Method method = C0100a.f6690b;
        if (method != null) {
            method.invoke(th, th2);
        }
    }
}
