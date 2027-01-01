package s3;

import b4.f;
import e3.d;
import l3.u;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0077a f5888c = new C0077a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f5889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f5890b;

    /* JADX INFO: renamed from: s3.a$a, reason: collision with other inner class name */
    public static final class C0077a {
        private C0077a() {
        }

        public /* synthetic */ C0077a(d dVar) {
            this();
        }
    }

    public a(f fVar) {
        e3.f.e(fVar, "source");
        this.f5889a = fVar;
        this.f5890b = 262144L;
    }

    public final u a() {
        u.a aVar = new u.a();
        while (true) {
            String strB = b();
            if (strB.length() == 0) {
                return aVar.d();
            }
            aVar.b(strB);
        }
    }

    public final String b() {
        String strN = this.f5889a.n(this.f5890b);
        this.f5890b -= (long) strN.length();
        return strN;
    }
}
