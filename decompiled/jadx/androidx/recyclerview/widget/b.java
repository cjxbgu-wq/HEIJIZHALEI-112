package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final InterfaceC0016b f1953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final a f1954b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final List<View> f1955c = new ArrayList();

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f1956a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        a f1957b;

        a() {
        }

        private void c() {
            if (this.f1957b == null) {
                this.f1957b = new a();
            }
        }

        void a(int i4) {
            if (i4 < 64) {
                this.f1956a &= ~(1 << i4);
                return;
            }
            a aVar = this.f1957b;
            if (aVar != null) {
                aVar.a(i4 - 64);
            }
        }

        int b(int i4) {
            a aVar = this.f1957b;
            if (aVar == null) {
                return i4 >= 64 ? Long.bitCount(this.f1956a) : Long.bitCount(this.f1956a & ((1 << i4) - 1));
            }
            return i4 < 64 ? Long.bitCount(this.f1956a & ((1 << i4) - 1)) : aVar.b(i4 - 64) + Long.bitCount(this.f1956a);
        }

        boolean d(int i4) {
            if (i4 < 64) {
                return (this.f1956a & (1 << i4)) != 0;
            }
            c();
            return this.f1957b.d(i4 - 64);
        }

        void e(int i4, boolean z4) {
            if (i4 >= 64) {
                c();
                this.f1957b.e(i4 - 64, z4);
                return;
            }
            long j4 = this.f1956a;
            boolean z5 = (Long.MIN_VALUE & j4) != 0;
            long j5 = (1 << i4) - 1;
            this.f1956a = ((j4 & (~j5)) << 1) | (j4 & j5);
            if (z4) {
                h(i4);
            } else {
                a(i4);
            }
            if (z5 || this.f1957b != null) {
                c();
                this.f1957b.e(0, z5);
            }
        }

        boolean f(int i4) {
            if (i4 >= 64) {
                c();
                return this.f1957b.f(i4 - 64);
            }
            long j4 = 1 << i4;
            long j5 = this.f1956a;
            boolean z4 = (j5 & j4) != 0;
            long j6 = j5 & (~j4);
            this.f1956a = j6;
            long j7 = j4 - 1;
            this.f1956a = (j6 & j7) | Long.rotateRight((~j7) & j6, 1);
            a aVar = this.f1957b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f1957b.f(0);
            }
            return z4;
        }

        void g() {
            this.f1956a = 0L;
            a aVar = this.f1957b;
            if (aVar != null) {
                aVar.g();
            }
        }

        void h(int i4) {
            if (i4 < 64) {
                this.f1956a |= 1 << i4;
            } else {
                c();
                this.f1957b.h(i4 - 64);
            }
        }

        public String toString() {
            if (this.f1957b == null) {
                return Long.toBinaryString(this.f1956a);
            }
            return this.f1957b.toString() + "xx" + Long.toBinaryString(this.f1956a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.b$b, reason: collision with other inner class name */
    interface InterfaceC0016b {
        View a(int i4);

        void b(View view);

        void c(int i4);

        void d();

        RecyclerView.d0 e(View view);

        void f(int i4);

        void g(View view);

        void h(View view, int i4, ViewGroup.LayoutParams layoutParams);

        void i(View view, int i4);

        int j(View view);

        int k();
    }

    b(InterfaceC0016b interfaceC0016b) {
        this.f1953a = interfaceC0016b;
    }

    private int h(int i4) {
        if (i4 < 0) {
            return -1;
        }
        int iK = this.f1953a.k();
        int i5 = i4;
        while (i5 < iK) {
            int iB = i4 - (i5 - this.f1954b.b(i5));
            if (iB == 0) {
                while (this.f1954b.d(i5)) {
                    i5++;
                }
                return i5;
            }
            i5 += iB;
        }
        return -1;
    }

    private void l(View view) {
        this.f1955c.add(view);
        this.f1953a.b(view);
    }

    private boolean t(View view) {
        if (!this.f1955c.remove(view)) {
            return false;
        }
        this.f1953a.g(view);
        return true;
    }

    void a(View view, int i4, boolean z4) {
        int iK = i4 < 0 ? this.f1953a.k() : h(i4);
        this.f1954b.e(iK, z4);
        if (z4) {
            l(view);
        }
        this.f1953a.i(view, iK);
    }

    void b(View view, boolean z4) {
        a(view, -1, z4);
    }

    void c(View view, int i4, ViewGroup.LayoutParams layoutParams, boolean z4) {
        int iK = i4 < 0 ? this.f1953a.k() : h(i4);
        this.f1954b.e(iK, z4);
        if (z4) {
            l(view);
        }
        this.f1953a.h(view, iK, layoutParams);
    }

    void d(int i4) {
        int iH = h(i4);
        this.f1954b.f(iH);
        this.f1953a.f(iH);
    }

    View e(int i4) {
        int size = this.f1955c.size();
        for (int i5 = 0; i5 < size; i5++) {
            View view = this.f1955c.get(i5);
            RecyclerView.d0 d0VarE = this.f1953a.e(view);
            if (d0VarE.m() == i4 && !d0VarE.t() && !d0VarE.v()) {
                return view;
            }
        }
        return null;
    }

    View f(int i4) {
        return this.f1953a.a(h(i4));
    }

    int g() {
        return this.f1953a.k() - this.f1955c.size();
    }

    View i(int i4) {
        return this.f1953a.a(i4);
    }

    int j() {
        return this.f1953a.k();
    }

    void k(View view) {
        int iJ = this.f1953a.j(view);
        if (iJ >= 0) {
            this.f1954b.h(iJ);
            l(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    int m(View view) {
        int iJ = this.f1953a.j(view);
        if (iJ == -1 || this.f1954b.d(iJ)) {
            return -1;
        }
        return iJ - this.f1954b.b(iJ);
    }

    boolean n(View view) {
        return this.f1955c.contains(view);
    }

    void o() {
        this.f1954b.g();
        for (int size = this.f1955c.size() - 1; size >= 0; size--) {
            this.f1953a.g(this.f1955c.get(size));
            this.f1955c.remove(size);
        }
        this.f1953a.d();
    }

    void p(View view) {
        int iJ = this.f1953a.j(view);
        if (iJ < 0) {
            return;
        }
        if (this.f1954b.f(iJ)) {
            t(view);
        }
        this.f1953a.c(iJ);
    }

    void q(int i4) {
        int iH = h(i4);
        View viewA = this.f1953a.a(iH);
        if (viewA == null) {
            return;
        }
        if (this.f1954b.f(iH)) {
            t(viewA);
        }
        this.f1953a.c(iH);
    }

    boolean r(View view) {
        int iJ = this.f1953a.j(view);
        if (iJ == -1) {
            t(view);
            return true;
        }
        if (!this.f1954b.d(iJ)) {
            return false;
        }
        this.f1954b.f(iJ);
        t(view);
        this.f1953a.c(iJ);
        return true;
    }

    void s(View view) {
        int iJ = this.f1953a.j(view);
        if (iJ < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.f1954b.d(iJ)) {
            this.f1954b.a(iJ);
            t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public String toString() {
        return this.f1954b.toString() + ", hidden list:" + this.f1955c.size();
    }
}
