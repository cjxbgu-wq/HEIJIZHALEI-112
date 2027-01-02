package l3;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public abstract class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f4582a = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(e3.d dVar) {
            this();
        }

        public static /* synthetic */ b0 d(a aVar, byte[] bArr, x xVar, int i4, int i5, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                xVar = null;
            }
            if ((i6 & 2) != 0) {
                i4 = 0;
            }
            if ((i6 & 4) != 0) {
                i5 = bArr.length;
            }
            return aVar.c(bArr, xVar, i4, i5);
        }

        public final b0 a(String str, x xVar) {
            e3.f.e(str, "<this>");
            u2.g<Charset, x> gVarB = m3.c.b(xVar);
            Charset charsetA = gVarB.a();
            x xVarB = gVarB.b();
            byte[] bytes = str.getBytes(charsetA);
            e3.f.d(bytes, "getBytes(...)");
            return c(bytes, xVarB, 0, bytes.length);
        }

        public final b0 b(x xVar, String str) {
            e3.f.e(str, "content");
            return a(str, xVar);
        }

        public final b0 c(byte[] bArr, x xVar, int i4, int i5) {
            e3.f.e(bArr, "<this>");
            return m3.l.c(bArr, xVar, i4, i5);
        }
    }

    public static final b0 c(x xVar, String str) {
        return f4582a.b(xVar, str);
    }

    public abstract long a();

    public abstract x b();

    public boolean d() {
        return m3.l.a(this);
    }

    public boolean e() {
        return m3.l.b(this);
    }

    public abstract void f(b4.e eVar);
}
