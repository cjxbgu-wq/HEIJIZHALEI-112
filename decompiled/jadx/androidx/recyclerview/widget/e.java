package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class e implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final ThreadLocal<e> f2040f = new ThreadLocal<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static Comparator<c> f2041g = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f2043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long f2044d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ArrayList<RecyclerView> f2042b = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<c> f2045e = new ArrayList<>();

    static class a implements Comparator<c> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            RecyclerView recyclerView = cVar.f2053d;
            if ((recyclerView == null) != (cVar2.f2053d == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z4 = cVar.f2050a;
            if (z4 != cVar2.f2050a) {
                return z4 ? -1 : 1;
            }
            int i4 = cVar2.f2051b - cVar.f2051b;
            if (i4 != 0) {
                return i4;
            }
            int i5 = cVar.f2052c - cVar2.f2052c;
            if (i5 != 0) {
                return i5;
            }
            return 0;
        }
    }

    @SuppressLint({"VisibleForTests"})
    static class b implements RecyclerView.o.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f2046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f2047b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int[] f2048c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f2049d;

        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o.c
        public void a(int i4, int i5) {
            if (i4 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i5 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i6 = this.f2049d * 2;
            int[] iArr = this.f2048c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f2048c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i6 >= iArr.length) {
                int[] iArr3 = new int[i6 * 2];
                this.f2048c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f2048c;
            iArr4[i6] = i4;
            iArr4[i6 + 1] = i5;
            this.f2049d++;
        }

        void b() {
            int[] iArr = this.f2048c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f2049d = 0;
        }

        void c(RecyclerView recyclerView, boolean z4) {
            this.f2049d = 0;
            int[] iArr = this.f2048c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.o oVar = recyclerView.mLayout;
            if (recyclerView.mAdapter == null || oVar == null || !oVar.u0()) {
                return;
            }
            if (z4) {
                if (!recyclerView.mAdapterHelper.p()) {
                    oVar.p(recyclerView.mAdapter.c(), this);
                }
            } else if (!recyclerView.hasPendingAdapterUpdates()) {
                oVar.o(this.f2046a, this.f2047b, recyclerView.mState, this);
            }
            int i4 = this.f2049d;
            if (i4 > oVar.f1854m) {
                oVar.f1854m = i4;
                oVar.f1855n = z4;
                recyclerView.mRecycler.K();
            }
        }

        boolean d(int i4) {
            if (this.f2048c != null) {
                int i5 = this.f2049d * 2;
                for (int i6 = 0; i6 < i5; i6 += 2) {
                    if (this.f2048c[i6] == i4) {
                        return true;
                    }
                }
            }
            return false;
        }

        void e(int i4, int i5) {
            this.f2046a = i4;
            this.f2047b = i5;
        }
    }

    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2051b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2052c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public RecyclerView f2053d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2054e;

        c() {
        }

        public void a() {
            this.f2050a = false;
            this.f2051b = 0;
            this.f2052c = 0;
            this.f2053d = null;
            this.f2054e = 0;
        }
    }

    e() {
    }

    private void b() {
        c cVar;
        int size = this.f2042b.size();
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            RecyclerView recyclerView = this.f2042b.get(i5);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.mPrefetchRegistry.c(recyclerView, false);
                i4 += recyclerView.mPrefetchRegistry.f2049d;
            }
        }
        this.f2045e.ensureCapacity(i4);
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            RecyclerView recyclerView2 = this.f2042b.get(i7);
            if (recyclerView2.getWindowVisibility() == 0) {
                b bVar = recyclerView2.mPrefetchRegistry;
                int iAbs = Math.abs(bVar.f2046a) + Math.abs(bVar.f2047b);
                for (int i8 = 0; i8 < bVar.f2049d * 2; i8 += 2) {
                    if (i6 >= this.f2045e.size()) {
                        cVar = new c();
                        this.f2045e.add(cVar);
                    } else {
                        cVar = this.f2045e.get(i6);
                    }
                    int[] iArr = bVar.f2048c;
                    int i9 = iArr[i8 + 1];
                    cVar.f2050a = i9 <= iAbs;
                    cVar.f2051b = iAbs;
                    cVar.f2052c = i9;
                    cVar.f2053d = recyclerView2;
                    cVar.f2054e = iArr[i8];
                    i6++;
                }
            }
        }
        Collections.sort(this.f2045e, f2041g);
    }

    private void c(c cVar, long j4) {
        RecyclerView.d0 d0VarI = i(cVar.f2053d, cVar.f2054e, cVar.f2050a ? Long.MAX_VALUE : j4);
        if (d0VarI == null || d0VarI.f1810b == null || !d0VarI.s() || d0VarI.t()) {
            return;
        }
        h(d0VarI.f1810b.get(), j4);
    }

    private void d(long j4) {
        for (int i4 = 0; i4 < this.f2045e.size(); i4++) {
            c cVar = this.f2045e.get(i4);
            if (cVar.f2053d == null) {
                return;
            }
            c(cVar, j4);
            cVar.a();
        }
    }

    static boolean e(RecyclerView recyclerView, int i4) {
        int iJ = recyclerView.mChildHelper.j();
        for (int i5 = 0; i5 < iJ; i5++) {
            RecyclerView.d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.i(i5));
            if (childViewHolderInt.f1811c == i4 && !childViewHolderInt.t()) {
                return true;
            }
        }
        return false;
    }

    private void h(RecyclerView recyclerView, long j4) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.mDataSetHasChangedAfterLayout && recyclerView.mChildHelper.j() != 0) {
            recyclerView.removeAndRecycleViews();
        }
        b bVar = recyclerView.mPrefetchRegistry;
        bVar.c(recyclerView, true);
        if (bVar.f2049d != 0) {
            try {
                u.a.a("RV Nested Prefetch");
                recyclerView.mState.f(recyclerView.mAdapter);
                for (int i4 = 0; i4 < bVar.f2049d * 2; i4 += 2) {
                    i(recyclerView, bVar.f2048c[i4], j4);
                }
                u.a.b();
            } catch (Throwable th) {
                u.a.b();
                throw th;
            }
        }
    }

    private RecyclerView.d0 i(RecyclerView recyclerView, int i4, long j4) {
        if (e(recyclerView, i4)) {
            return null;
        }
        RecyclerView.v vVar = recyclerView.mRecycler;
        try {
            recyclerView.onEnterLayoutOrScroll();
            RecyclerView.d0 d0VarI = vVar.I(i4, false, j4);
            if (d0VarI != null) {
                if (!d0VarI.s() || d0VarI.t()) {
                    vVar.a(d0VarI, false);
                } else {
                    vVar.B(d0VarI.f1809a);
                }
            }
            return d0VarI;
        } finally {
            recyclerView.onExitLayoutOrScroll(false);
        }
    }

    public void a(RecyclerView recyclerView) {
        this.f2042b.add(recyclerView);
    }

    void f(RecyclerView recyclerView, int i4, int i5) {
        if (recyclerView.isAttachedToWindow() && this.f2043c == 0) {
            this.f2043c = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.mPrefetchRegistry.e(i4, i5);
    }

    void g(long j4) {
        b();
        d(j4);
    }

    public void j(RecyclerView recyclerView) {
        this.f2042b.remove(recyclerView);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            u.a.a("RV Prefetch");
            if (!this.f2042b.isEmpty()) {
                int size = this.f2042b.size();
                long jMax = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    RecyclerView recyclerView = this.f2042b.get(i4);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    g(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f2044d);
                }
            }
        } finally {
            this.f2043c = 0L;
            u.a.b();
        }
    }
}
