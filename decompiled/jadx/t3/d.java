package t3;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f6026d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b4.g f6027e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b4.g f6028f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b4.g f6029g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b4.g f6030h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b4.g f6031i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b4.g f6032j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b4.g f6033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b4.g f6034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6035c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(e3.d dVar) {
            this();
        }
    }

    static {
        b4.g.a aVar = b4.g.f2337e;
        f6027e = aVar.c(":");
        f6028f = aVar.c(":status");
        f6029g = aVar.c(":method");
        f6030h = aVar.c(":path");
        f6031i = aVar.c(":scheme");
        f6032j = aVar.c(":authority");
    }

    public d(b4.g gVar, b4.g gVar2) {
        e3.f.e(gVar, "name");
        e3.f.e(gVar2, "value");
        this.f6033a = gVar;
        this.f6034b = gVar2;
        this.f6035c = gVar.y() + 32 + gVar2.y();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(b4.g gVar, String str) {
        this(gVar, b4.g.f2337e.c(str));
        e3.f.e(gVar, "name");
        e3.f.e(str, "value");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d(String str, String str2) {
        e3.f.e(str, "name");
        e3.f.e(str2, "value");
        b4.g.a aVar = b4.g.f2337e;
        this(aVar.c(str), aVar.c(str2));
    }

    public final b4.g a() {
        return this.f6033a;
    }

    public final b4.g b() {
        return this.f6034b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return e3.f.a(this.f6033a, dVar.f6033a) && e3.f.a(this.f6034b, dVar.f6034b);
    }

    public int hashCode() {
        return (this.f6033a.hashCode() * 31) + this.f6034b.hashCode();
    }

    public String toString() {
        return this.f6033a.D() + ": " + this.f6034b.D();
    }
}
