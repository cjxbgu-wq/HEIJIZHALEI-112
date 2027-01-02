package l3;

import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public enum z {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic"),
    HTTP_3("h3");


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4881b;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ y2.a f4880l = y2.b.a(a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f4871c = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(e3.d dVar) {
            this();
        }

        public final z a(String str) throws IOException {
            e3.f.e(str, "protocol");
            z zVar = z.HTTP_1_0;
            if (!e3.f.a(str, zVar.f4881b)) {
                zVar = z.HTTP_1_1;
                if (!e3.f.a(str, zVar.f4881b)) {
                    zVar = z.H2_PRIOR_KNOWLEDGE;
                    if (!e3.f.a(str, zVar.f4881b)) {
                        zVar = z.HTTP_2;
                        if (!e3.f.a(str, zVar.f4881b)) {
                            zVar = z.SPDY_3;
                            if (!e3.f.a(str, zVar.f4881b)) {
                                zVar = z.QUIC;
                                if (!e3.f.a(str, zVar.f4881b)) {
                                    zVar = z.HTTP_3;
                                    if (!j3.u.x(str, zVar.f4881b, false, 2, null)) {
                                        throw new IOException("Unexpected protocol: " + str);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return zVar;
        }
    }

    z(String str) {
        this.f4881b = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f4881b;
    }
}
