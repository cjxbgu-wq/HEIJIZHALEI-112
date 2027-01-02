package k3;

import e3.f;
import g3.i;
import g3.l;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class c {
    /* JADX INFO: Access modifiers changed from: private */
    public static final long d(long j4, int i4) {
        return a.d((j4 << 1) + ((long) i4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long e(long j4) {
        return a.d((j4 << 1) + 1);
    }

    private static final long f(long j4) {
        return a.d(j4 << 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long g(long j4) {
        return j4 * ((long) 1000000);
    }

    public static final long h(int i4, d dVar) {
        f.e(dVar, "unit");
        return dVar.compareTo(d.SECONDS) <= 0 ? f(e.b(i4, dVar, d.NANOSECONDS)) : i(i4, dVar);
    }

    public static final long i(long j4, d dVar) {
        f.e(dVar, "unit");
        d dVar2 = d.NANOSECONDS;
        long jB = e.b(4611686018426999999L, dVar2, dVar);
        return new i(-jB, jB).d(j4) ? f(e.b(j4, dVar, dVar2)) : e(l.e(e.a(j4, dVar, d.MILLISECONDS), -4611686018427387903L, 4611686018427387903L));
    }
}
