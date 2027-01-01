package b4;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c0 f2320a = new c0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f2321b = 65536;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b0 f2322c = new b0(new byte[0], 0, 0, false, false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f2323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicReference<b0>[] f2324e;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f2323d = iHighestOneBit;
        AtomicReference<b0>[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i4 = 0; i4 < iHighestOneBit; i4++) {
            atomicReferenceArr[i4] = new AtomicReference<>();
        }
        f2324e = atomicReferenceArr;
    }

    private c0() {
    }

    private final AtomicReference<b0> a() {
        return f2324e[(int) (Thread.currentThread().getId() & (((long) f2323d) - 1))];
    }

    public static final void b(b0 b0Var) {
        AtomicReference<b0> atomicReferenceA;
        b0 b0Var2;
        b0 andSet;
        e3.f.e(b0Var, "segment");
        if (!(b0Var.f2305f == null && b0Var.f2306g == null)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (b0Var.f2303d || (andSet = (atomicReferenceA = f2320a.a()).getAndSet((b0Var2 = f2322c))) == b0Var2) {
            return;
        }
        int i4 = andSet != null ? andSet.f2302c : 0;
        if (i4 >= f2321b) {
            atomicReferenceA.set(andSet);
            return;
        }
        b0Var.f2305f = andSet;
        b0Var.f2301b = 0;
        b0Var.f2302c = i4 + 8192;
        atomicReferenceA.set(b0Var);
    }

    public static final b0 c() {
        AtomicReference<b0> atomicReferenceA = f2320a.a();
        b0 b0Var = f2322c;
        b0 andSet = atomicReferenceA.getAndSet(b0Var);
        if (andSet == b0Var) {
            return new b0();
        }
        if (andSet == null) {
            atomicReferenceA.set(null);
            return new b0();
        }
        atomicReferenceA.set(andSet.f2305f);
        andSet.f2305f = null;
        andSet.f2302c = 0;
        return andSet;
    }
}
