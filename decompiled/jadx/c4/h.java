package c4;

import b4.y;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y f2474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f2475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f2476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f2477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f2478e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f2479f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f2480g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Long f2481h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f2482i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List<y> f2483j;

    public h(y yVar, boolean z4, String str, long j4, long j5, long j6, int i4, Long l4, long j7) {
        e3.f.e(yVar, "canonicalPath");
        e3.f.e(str, "comment");
        this.f2474a = yVar;
        this.f2475b = z4;
        this.f2476c = str;
        this.f2477d = j4;
        this.f2478e = j5;
        this.f2479f = j6;
        this.f2480g = i4;
        this.f2481h = l4;
        this.f2482i = j7;
        this.f2483j = new ArrayList();
    }

    public /* synthetic */ h(y yVar, boolean z4, String str, long j4, long j5, long j6, int i4, Long l4, long j7, int i5, e3.d dVar) {
        this(yVar, (i5 & 2) != 0 ? false : z4, (i5 & 4) != 0 ? "" : str, (i5 & 8) != 0 ? -1L : j4, (i5 & 16) != 0 ? -1L : j5, (i5 & 32) != 0 ? -1L : j6, (i5 & 64) != 0 ? -1 : i4, (i5 & 128) != 0 ? null : l4, (i5 & 256) == 0 ? j7 : -1L);
    }

    public final y a() {
        return this.f2474a;
    }

    public final List<y> b() {
        return this.f2483j;
    }

    public final long c() {
        return this.f2478e;
    }

    public final int d() {
        return this.f2480g;
    }

    public final long e() {
        return this.f2482i;
    }

    public final long f() {
        return this.f2479f;
    }
}
