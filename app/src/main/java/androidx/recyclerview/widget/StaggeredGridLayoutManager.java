package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

public class StaggeredGridLayoutManager extends RecyclerView.o implements RecyclerView.z.b {
    private BitSet B;
    private boolean G;
    private boolean H;
    private e I;
    private int J;
    private int[] O;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    f[] f1902t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    j f1903u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    j f1904v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f1905w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f1906x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final androidx.recyclerview.widget.f f1907y;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f1901s = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    boolean f1908z = false;
    boolean A = false;
    int C = -1;
    int D = RecyclerView.UNDEFINED_DURATION;
    d E = new d();
    private int F = 2;
    private final Rect K = new Rect();
    private final b L = new b();
    private boolean M = false;
    private boolean N = true;
    private final Runnable P = new a();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.S1();
        }
    }

    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1911b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f1912c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f1913d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f1914e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int[] f1915f;

        b() {
            c();
        }

        void a() {
            this.f1911b = this.f1912c ? StaggeredGridLayoutManager.this.f1903u.i() : StaggeredGridLayoutManager.this.f1903u.m();
        }

        void b(int i4) {
            this.f1911b = this.f1912c ? StaggeredGridLayoutManager.this.f1903u.i() - i4 : StaggeredGridLayoutManager.this.f1903u.m() + i4;
        }

        void c() {
            this.f1910a = -1;
            this.f1911b = RecyclerView.UNDEFINED_DURATION;
            this.f1912c = false;
            this.f1913d = false;
            this.f1914e = false;
            int[] iArr = this.f1915f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        void d(f[] fVarArr) {
            int length = fVarArr.length;
            int[] iArr = this.f1915f;
            if (iArr == null || iArr.length < length) {
                this.f1915f = new int[StaggeredGridLayoutManager.this.f1902t.length];
            }
            for (int i4 = 0; i4 < length; i4++) {
                this.f1915f[i4] = fVarArr[i4].p(RecyclerView.UNDEFINED_DURATION);
            }
        }
    }

    public static class c extends RecyclerView.p {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        f f1917e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f1918f;

        public c(int i4, int i5) {
            super(i4, i5);
        }

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public final int e() {
            f fVar = this.f1917e;
            if (fVar == null) {
                return -1;
            }
            return fVar.f1939e;
        }

        public boolean f() {
            return this.f1918f;
        }
    }

    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int[] f1919a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        List<a> f1920b;

        @SuppressLint({"BanParcelableUsage"})
        static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C0014a();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f1921b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f1922c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int[] f1923d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            boolean f1924e;

            /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a, reason: collision with other inner class name */
            static class C0014a implements Parcelable.Creator<a> {
                C0014a() {
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public a createFromParcel(Parcel parcel) {
                    return new a(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public a[] newArray(int i4) {
                    return new a[i4];
                }
            }

            a() {
            }

            a(Parcel parcel) {
                this.f1921b = parcel.readInt();
                this.f1922c = parcel.readInt();
                this.f1924e = parcel.readInt() == 1;
                int i4 = parcel.readInt();
                if (i4 > 0) {
                    int[] iArr = new int[i4];
                    this.f1923d = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            int f(int i4) {
                int[] iArr = this.f1923d;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i4];
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f1921b + ", mGapDir=" + this.f1922c + ", mHasUnwantedGapAfter=" + this.f1924e + ", mGapPerSpan=" + Arrays.toString(this.f1923d) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i4) {
                parcel.writeInt(this.f1921b);
                parcel.writeInt(this.f1922c);
                parcel.writeInt(this.f1924e ? 1 : 0);
                int[] iArr = this.f1923d;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f1923d);
                }
            }
        }

        d() {
        }

        private int i(int i4) {
            if (this.f1920b == null) {
                return -1;
            }
            a aVarF = f(i4);
            if (aVarF != null) {
                this.f1920b.remove(aVarF);
            }
            int size = this.f1920b.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    i5 = -1;
                    break;
                }
                if (this.f1920b.get(i5).f1921b >= i4) {
                    break;
                }
                i5++;
            }
            if (i5 == -1) {
                return -1;
            }
            a aVar = this.f1920b.get(i5);
            this.f1920b.remove(i5);
            return aVar.f1921b;
        }

        private void l(int i4, int i5) {
            List<a> list = this.f1920b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f1920b.get(size);
                int i6 = aVar.f1921b;
                if (i6 >= i4) {
                    aVar.f1921b = i6 + i5;
                }
            }
        }

        private void m(int i4, int i5) {
            List<a> list = this.f1920b;
            if (list == null) {
                return;
            }
            int i6 = i4 + i5;
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f1920b.get(size);
                int i7 = aVar.f1921b;
                if (i7 >= i4) {
                    if (i7 < i6) {
                        this.f1920b.remove(size);
                    } else {
                        aVar.f1921b = i7 - i5;
                    }
                }
            }
        }

        public void a(a aVar) {
            if (this.f1920b == null) {
                this.f1920b = new ArrayList();
            }
            int size = this.f1920b.size();
            for (int i4 = 0; i4 < size; i4++) {
                a aVar2 = this.f1920b.get(i4);
                if (aVar2.f1921b == aVar.f1921b) {
                    this.f1920b.remove(i4);
                }
                if (aVar2.f1921b >= aVar.f1921b) {
                    this.f1920b.add(i4, aVar);
                    return;
                }
            }
            this.f1920b.add(aVar);
        }

        void b() {
            int[] iArr = this.f1919a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f1920b = null;
        }

        void c(int i4) {
            int[] iArr = this.f1919a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i4, 10) + 1];
                this.f1919a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i4 >= iArr.length) {
                int[] iArr3 = new int[o(i4)];
                this.f1919a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f1919a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        int d(int i4) {
            List<a> list = this.f1920b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.f1920b.get(size).f1921b >= i4) {
                        this.f1920b.remove(size);
                    }
                }
            }
            return h(i4);
        }

        public a e(int i4, int i5, int i6, boolean z4) {
            List<a> list = this.f1920b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                a aVar = this.f1920b.get(i7);
                int i8 = aVar.f1921b;
                if (i8 >= i5) {
                    return null;
                }
                if (i8 >= i4 && (i6 == 0 || aVar.f1922c == i6 || (z4 && aVar.f1924e))) {
                    return aVar;
                }
            }
            return null;
        }

        public a f(int i4) {
            List<a> list = this.f1920b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f1920b.get(size);
                if (aVar.f1921b == i4) {
                    return aVar;
                }
            }
            return null;
        }

        int g(int i4) {
            int[] iArr = this.f1919a;
            if (iArr == null || i4 >= iArr.length) {
                return -1;
            }
            return iArr[i4];
        }

        int h(int i4) {
            int[] iArr = this.f1919a;
            if (iArr == null || i4 >= iArr.length) {
                return -1;
            }
            int i5 = i(i4);
            if (i5 == -1) {
                int[] iArr2 = this.f1919a;
                Arrays.fill(iArr2, i4, iArr2.length, -1);
                return this.f1919a.length;
            }
            int i6 = i5 + 1;
            Arrays.fill(this.f1919a, i4, i6, -1);
            return i6;
        }

        void j(int i4, int i5) {
            int[] iArr = this.f1919a;
            if (iArr == null || i4 >= iArr.length) {
                return;
            }
            int i6 = i4 + i5;
            c(i6);
            int[] iArr2 = this.f1919a;
            System.arraycopy(iArr2, i4, iArr2, i6, (iArr2.length - i4) - i5);
            Arrays.fill(this.f1919a, i4, i6, -1);
            l(i4, i5);
        }

        void k(int i4, int i5) {
            int[] iArr = this.f1919a;
            if (iArr == null || i4 >= iArr.length) {
                return;
            }
            int i6 = i4 + i5;
            c(i6);
            int[] iArr2 = this.f1919a;
            System.arraycopy(iArr2, i6, iArr2, i4, (iArr2.length - i4) - i5);
            int[] iArr3 = this.f1919a;
            Arrays.fill(iArr3, iArr3.length - i5, iArr3.length, -1);
            m(i4, i5);
        }

        void n(int i4, f fVar) {
            c(i4);
            this.f1919a[i4] = fVar.f1939e;
        }

        int o(int i4) {
            int length = this.f1919a.length;
            while (length <= i4) {
                length *= 2;
            }
            return length;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1925b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1926c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f1927d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int[] f1928e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f1929f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int[] f1930g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        List<d.a> f1931h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f1932i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f1933j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f1934k;

        static class a implements Parcelable.Creator<e> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public e[] newArray(int i4) {
                return new e[i4];
            }
        }

        public e() {
        }

        e(Parcel parcel) {
            this.f1925b = parcel.readInt();
            this.f1926c = parcel.readInt();
            int i4 = parcel.readInt();
            this.f1927d = i4;
            if (i4 > 0) {
                int[] iArr = new int[i4];
                this.f1928e = iArr;
                parcel.readIntArray(iArr);
            }
            int i5 = parcel.readInt();
            this.f1929f = i5;
            if (i5 > 0) {
                int[] iArr2 = new int[i5];
                this.f1930g = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f1932i = parcel.readInt() == 1;
            this.f1933j = parcel.readInt() == 1;
            this.f1934k = parcel.readInt() == 1;
            this.f1931h = parcel.readArrayList(d.a.class.getClassLoader());
        }

        public e(e eVar) {
            this.f1927d = eVar.f1927d;
            this.f1925b = eVar.f1925b;
            this.f1926c = eVar.f1926c;
            this.f1928e = eVar.f1928e;
            this.f1929f = eVar.f1929f;
            this.f1930g = eVar.f1930g;
            this.f1932i = eVar.f1932i;
            this.f1933j = eVar.f1933j;
            this.f1934k = eVar.f1934k;
            this.f1931h = eVar.f1931h;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        void f() {
            this.f1928e = null;
            this.f1927d = 0;
            this.f1925b = -1;
            this.f1926c = -1;
        }

        void g() {
            this.f1928e = null;
            this.f1927d = 0;
            this.f1929f = 0;
            this.f1930g = null;
            this.f1931h = null;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i4) {
            parcel.writeInt(this.f1925b);
            parcel.writeInt(this.f1926c);
            parcel.writeInt(this.f1927d);
            if (this.f1927d > 0) {
                parcel.writeIntArray(this.f1928e);
            }
            parcel.writeInt(this.f1929f);
            if (this.f1929f > 0) {
                parcel.writeIntArray(this.f1930g);
            }
            parcel.writeInt(this.f1932i ? 1 : 0);
            parcel.writeInt(this.f1933j ? 1 : 0);
            parcel.writeInt(this.f1934k ? 1 : 0);
            parcel.writeList(this.f1931h);
        }
    }

    class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ArrayList<View> f1935a = new ArrayList<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1936b = RecyclerView.UNDEFINED_DURATION;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1937c = RecyclerView.UNDEFINED_DURATION;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f1938d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f1939e;

        f(int i4) {
            this.f1939e = i4;
        }

        void a(View view) {
            c cVarN = n(view);
            cVarN.f1917e = this;
            this.f1935a.add(view);
            this.f1937c = RecyclerView.UNDEFINED_DURATION;
            if (this.f1935a.size() == 1) {
                this.f1936b = RecyclerView.UNDEFINED_DURATION;
            }
            if (cVarN.c() || cVarN.b()) {
                this.f1938d += StaggeredGridLayoutManager.this.f1903u.e(view);
            }
        }

        void b(boolean z4, int i4) {
            int iL = z4 ? l(RecyclerView.UNDEFINED_DURATION) : p(RecyclerView.UNDEFINED_DURATION);
            e();
            if (iL == Integer.MIN_VALUE) {
                return;
            }
            if (!z4 || iL >= StaggeredGridLayoutManager.this.f1903u.i()) {
                if (z4 || iL <= StaggeredGridLayoutManager.this.f1903u.m()) {
                    if (i4 != Integer.MIN_VALUE) {
                        iL += i4;
                    }
                    this.f1937c = iL;
                    this.f1936b = iL;
                }
            }
        }

        void c() {
            d.a aVarF;
            ArrayList<View> arrayList = this.f1935a;
            View view = arrayList.get(arrayList.size() - 1);
            c cVarN = n(view);
            this.f1937c = StaggeredGridLayoutManager.this.f1903u.d(view);
            if (cVarN.f1918f && (aVarF = StaggeredGridLayoutManager.this.E.f(cVarN.a())) != null && aVarF.f1922c == 1) {
                this.f1937c += aVarF.f(this.f1939e);
            }
        }

        void d() {
            d.a aVarF;
            View view = this.f1935a.get(0);
            c cVarN = n(view);
            this.f1936b = StaggeredGridLayoutManager.this.f1903u.g(view);
            if (cVarN.f1918f && (aVarF = StaggeredGridLayoutManager.this.E.f(cVarN.a())) != null && aVarF.f1922c == -1) {
                this.f1936b -= aVarF.f(this.f1939e);
            }
        }

        void e() {
            this.f1935a.clear();
            q();
            this.f1938d = 0;
        }

        public int f() {
            int size;
            int size2;
            if (StaggeredGridLayoutManager.this.f1908z) {
                size = this.f1935a.size() - 1;
                size2 = -1;
            } else {
                size = 0;
                size2 = this.f1935a.size();
            }
            return i(size, size2, true);
        }

        public int g() {
            int size;
            int size2;
            if (StaggeredGridLayoutManager.this.f1908z) {
                size = 0;
                size2 = this.f1935a.size();
            } else {
                size = this.f1935a.size() - 1;
                size2 = -1;
            }
            return i(size, size2, true);
        }

        int h(int i4, int i5, boolean z4, boolean z5, boolean z6) {
            int iM = StaggeredGridLayoutManager.this.f1903u.m();
            int i6 = StaggeredGridLayoutManager.this.f1903u.i();
            int i7 = i5 > i4 ? 1 : -1;
            while (i4 != i5) {
                View view = this.f1935a.get(i4);
                int iG = StaggeredGridLayoutManager.this.f1903u.g(view);
                int iD = StaggeredGridLayoutManager.this.f1903u.d(view);
                boolean z7 = false;
                boolean z8 = !z6 ? iG >= i6 : iG > i6;
                if (!z6 ? iD > iM : iD >= iM) {
                    z7 = true;
                }
                if (z8 && z7) {
                    if (z4 && z5) {
                        if (iG >= iM && iD <= i6) {
                            return StaggeredGridLayoutManager.this.h0(view);
                        }
                    } else if (z5 || iG < iM || iD > i6) {
                        return StaggeredGridLayoutManager.this.h0(view);
                    }
                }
                i4 += i7;
            }
            return -1;
        }

        int i(int i4, int i5, boolean z4) {
            return h(i4, i5, false, false, z4);
        }

        public int j() {
            return this.f1938d;
        }

        int k() {
            int i4 = this.f1937c;
            if (i4 != Integer.MIN_VALUE) {
                return i4;
            }
            c();
            return this.f1937c;
        }

        int l(int i4) {
            int i5 = this.f1937c;
            if (i5 != Integer.MIN_VALUE) {
                return i5;
            }
            if (this.f1935a.size() == 0) {
                return i4;
            }
            c();
            return this.f1937c;
        }

        public View m(int i4, int i5) {
            View view = null;
            if (i5 != -1) {
                int size = this.f1935a.size() - 1;
                while (size >= 0) {
                    View view2 = this.f1935a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f1908z && staggeredGridLayoutManager.h0(view2) >= i4) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f1908z && staggeredGridLayoutManager2.h0(view2) <= i4) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = this.f1935a.size();
                int i6 = 0;
                while (i6 < size2) {
                    View view3 = this.f1935a.get(i6);
                    StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager3.f1908z && staggeredGridLayoutManager3.h0(view3) <= i4) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager4.f1908z && staggeredGridLayoutManager4.h0(view3) >= i4) || !view3.hasFocusable()) {
                        break;
                    }
                    i6++;
                    view = view3;
                }
            }
            return view;
        }

        c n(View view) {
            return (c) view.getLayoutParams();
        }

        int o() {
            int i4 = this.f1936b;
            if (i4 != Integer.MIN_VALUE) {
                return i4;
            }
            d();
            return this.f1936b;
        }

        int p(int i4) {
            int i5 = this.f1936b;
            if (i5 != Integer.MIN_VALUE) {
                return i5;
            }
            if (this.f1935a.size() == 0) {
                return i4;
            }
            d();
            return this.f1936b;
        }

        void q() {
            this.f1936b = RecyclerView.UNDEFINED_DURATION;
            this.f1937c = RecyclerView.UNDEFINED_DURATION;
        }

        void r(int i4) {
            int i5 = this.f1936b;
            if (i5 != Integer.MIN_VALUE) {
                this.f1936b = i5 + i4;
            }
            int i6 = this.f1937c;
            if (i6 != Integer.MIN_VALUE) {
                this.f1937c = i6 + i4;
            }
        }

        void s() {
            int size = this.f1935a.size();
            View viewRemove = this.f1935a.remove(size - 1);
            c cVarN = n(viewRemove);
            cVarN.f1917e = null;
            if (cVarN.c() || cVarN.b()) {
                this.f1938d -= StaggeredGridLayoutManager.this.f1903u.e(viewRemove);
            }
            if (size == 1) {
                this.f1936b = RecyclerView.UNDEFINED_DURATION;
            }
            this.f1937c = RecyclerView.UNDEFINED_DURATION;
        }

        void t() {
            View viewRemove = this.f1935a.remove(0);
            c cVarN = n(viewRemove);
            cVarN.f1917e = null;
            if (this.f1935a.size() == 0) {
                this.f1937c = RecyclerView.UNDEFINED_DURATION;
            }
            if (cVarN.c() || cVarN.b()) {
                this.f1938d -= StaggeredGridLayoutManager.this.f1903u.e(viewRemove);
            }
            this.f1936b = RecyclerView.UNDEFINED_DURATION;
        }

        void u(View view) {
            c cVarN = n(view);
            cVarN.f1917e = this;
            this.f1935a.add(0, view);
            this.f1936b = RecyclerView.UNDEFINED_DURATION;
            if (this.f1935a.size() == 1) {
                this.f1937c = RecyclerView.UNDEFINED_DURATION;
            }
            if (cVarN.c() || cVarN.b()) {
                this.f1938d += StaggeredGridLayoutManager.this.f1903u.e(view);
            }
        }

        void v(int i4) {
            this.f1936b = i4;
            this.f1937c = i4;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i4, int i5) {
        RecyclerView.o.d dVarI0 = RecyclerView.o.i0(context, attributeSet, i4, i5);
        H2(dVarI0.f1862a);
        J2(dVarI0.f1863b);
        I2(dVarI0.f1864c);
        this.f1907y = new androidx.recyclerview.widget.f();
        a2();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0012, code lost:
    
        if (r4.f2059e == (-1)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A2(RecyclerView.v vVar, androidx.recyclerview.widget.f fVar) {
        int iMin;
        if (!fVar.f2055a || fVar.f2063i) {
            return;
        }
        if (fVar.f2056b != 0) {
            if (fVar.f2059e == -1) {
                int i4 = fVar.f2060f;
                int iM2 = i4 - m2(i4);
                int iMin2 = iM2 < 0 ? fVar.f2061g : fVar.f2061g - Math.min(iM2, fVar.f2056b);
                B2(vVar, iMin2);
                return;
            }
            int iN2 = n2(fVar.f2061g) - fVar.f2061g;
            if (iN2 < 0) {
                iMin = fVar.f2060f;
            } else {
                iMin = Math.min(iN2, fVar.f2056b) + fVar.f2060f;
            }
            C2(vVar, iMin);
        }
    }

    private void B2(RecyclerView.v vVar, int i4) {
        for (int iJ = J() - 1; iJ >= 0; iJ--) {
            View viewI = I(iJ);
            if (this.f1903u.g(viewI) < i4 || this.f1903u.q(viewI) < i4) {
                return;
            }
            c cVar = (c) viewI.getLayoutParams();
            if (cVar.f1918f) {
                for (int i5 = 0; i5 < this.f1901s; i5++) {
                    if (this.f1902t[i5].f1935a.size() == 1) {
                        return;
                    }
                }
                for (int i6 = 0; i6 < this.f1901s; i6++) {
                    this.f1902t[i6].s();
                }
            } else if (cVar.f1917e.f1935a.size() == 1) {
                return;
            } else {
                cVar.f1917e.s();
            }
            m1(viewI, vVar);
        }
    }

    private void C2(RecyclerView.v vVar, int i4) {
        while (J() > 0) {
            View viewI = I(0);
            if (this.f1903u.d(viewI) > i4 || this.f1903u.p(viewI) > i4) {
                return;
            }
            c cVar = (c) viewI.getLayoutParams();
            if (cVar.f1918f) {
                for (int i5 = 0; i5 < this.f1901s; i5++) {
                    if (this.f1902t[i5].f1935a.size() == 1) {
                        return;
                    }
                }
                for (int i6 = 0; i6 < this.f1901s; i6++) {
                    this.f1902t[i6].t();
                }
            } else if (cVar.f1917e.f1935a.size() == 1) {
                return;
            } else {
                cVar.f1917e.t();
            }
            m1(viewI, vVar);
        }
    }

    private void D2() {
        if (this.f1904v.k() == 1073741824) {
            return;
        }
        float fMax = 0.0f;
        int iJ = J();
        for (int i4 = 0; i4 < iJ; i4++) {
            View viewI = I(i4);
            float fE = this.f1904v.e(viewI);
            if (fE >= fMax) {
                if (((c) viewI.getLayoutParams()).f()) {
                    fE = (fE * 1.0f) / this.f1901s;
                }
                fMax = Math.max(fMax, fE);
            }
        }
        int i5 = this.f1906x;
        int iRound = Math.round(fMax * this.f1901s);
        if (this.f1904v.k() == Integer.MIN_VALUE) {
            iRound = Math.min(iRound, this.f1904v.n());
        }
        P2(iRound);
        if (this.f1906x == i5) {
            return;
        }
        for (int i6 = 0; i6 < iJ; i6++) {
            View viewI2 = I(i6);
            c cVar = (c) viewI2.getLayoutParams();
            if (!cVar.f1918f) {
                if (t2() && this.f1905w == 1) {
                    int i7 = this.f1901s;
                    int i8 = cVar.f1917e.f1939e;
                    viewI2.offsetLeftAndRight(((-((i7 - 1) - i8)) * this.f1906x) - ((-((i7 - 1) - i8)) * i5));
                } else {
                    int i9 = cVar.f1917e.f1939e;
                    int i10 = this.f1905w;
                    int i11 = (this.f1906x * i9) - (i9 * i5);
                    if (i10 == 1) {
                        viewI2.offsetLeftAndRight(i11);
                    } else {
                        viewI2.offsetTopAndBottom(i11);
                    }
                }
            }
        }
    }

    private void E2() {
        this.A = (this.f1905w == 1 || !t2()) ? this.f1908z : !this.f1908z;
    }

    private void G2(int i4) {
        androidx.recyclerview.widget.f fVar = this.f1907y;
        fVar.f2059e = i4;
        fVar.f2058d = this.A != (i4 == -1) ? -1 : 1;
    }

    private void K2(int i4, int i5) {
        for (int i6 = 0; i6 < this.f1901s; i6++) {
            if (!this.f1902t[i6].f1935a.isEmpty()) {
                Q2(this.f1902t[i6], i4, i5);
            }
        }
    }

    private boolean L2(RecyclerView.a0 a0Var, b bVar) {
        boolean z4 = this.G;
        int iB = a0Var.b();
        bVar.f1910a = z4 ? g2(iB) : c2(iB);
        bVar.f1911b = RecyclerView.UNDEFINED_DURATION;
        return true;
    }

    private void M1(View view) {
        for (int i4 = this.f1901s - 1; i4 >= 0; i4--) {
            this.f1902t[i4].a(view);
        }
    }

    private void N1(b bVar) {
        boolean z4;
        e eVar = this.I;
        int i4 = eVar.f1927d;
        if (i4 > 0) {
            if (i4 == this.f1901s) {
                for (int i5 = 0; i5 < this.f1901s; i5++) {
                    this.f1902t[i5].e();
                    e eVar2 = this.I;
                    int i6 = eVar2.f1928e[i5];
                    if (i6 != Integer.MIN_VALUE) {
                        i6 += eVar2.f1933j ? this.f1903u.i() : this.f1903u.m();
                    }
                    this.f1902t[i5].v(i6);
                }
            } else {
                eVar.g();
                e eVar3 = this.I;
                eVar3.f1925b = eVar3.f1926c;
            }
        }
        e eVar4 = this.I;
        this.H = eVar4.f1934k;
        I2(eVar4.f1932i);
        E2();
        e eVar5 = this.I;
        int i7 = eVar5.f1925b;
        if (i7 != -1) {
            this.C = i7;
            z4 = eVar5.f1933j;
        } else {
            z4 = this.A;
        }
        bVar.f1912c = z4;
        if (eVar5.f1929f > 1) {
            d dVar = this.E;
            dVar.f1919a = eVar5.f1930g;
            dVar.f1920b = eVar5.f1931h;
        }
    }

    private void O2(int i4, RecyclerView.a0 a0Var) {
        int iN;
        int iN2;
        int iC;
        androidx.recyclerview.widget.f fVar = this.f1907y;
        boolean z4 = false;
        fVar.f2056b = 0;
        fVar.f2057c = i4;
        if (!x0() || (iC = a0Var.c()) == -1) {
            iN = 0;
            iN2 = 0;
        } else {
            if (this.A == (iC < i4)) {
                iN = this.f1903u.n();
                iN2 = 0;
            } else {
                iN2 = this.f1903u.n();
                iN = 0;
            }
        }
        if (M()) {
            this.f1907y.f2060f = this.f1903u.m() - iN2;
            this.f1907y.f2061g = this.f1903u.i() + iN;
        } else {
            this.f1907y.f2061g = this.f1903u.h() + iN;
            this.f1907y.f2060f = -iN2;
        }
        androidx.recyclerview.widget.f fVar2 = this.f1907y;
        fVar2.f2062h = false;
        fVar2.f2055a = true;
        if (this.f1903u.k() == 0 && this.f1903u.h() == 0) {
            z4 = true;
        }
        fVar2.f2063i = z4;
    }

    private void Q1(View view, c cVar, androidx.recyclerview.widget.f fVar) {
        if (fVar.f2059e == 1) {
            if (cVar.f1918f) {
                M1(view);
                return;
            } else {
                cVar.f1917e.a(view);
                return;
            }
        }
        if (cVar.f1918f) {
            z2(view);
        } else {
            cVar.f1917e.u(view);
        }
    }

    private void Q2(f fVar, int i4, int i5) {
        int iJ = fVar.j();
        if (i4 == -1) {
            if (fVar.o() + iJ > i5) {
                return;
            }
        } else if (fVar.k() - iJ < i5) {
            return;
        }
        this.B.set(fVar.f1939e, false);
    }

    private int R1(int i4) {
        if (J() == 0) {
            return this.A ? 1 : -1;
        }
        return (i4 < j2()) != this.A ? -1 : 1;
    }

    private int R2(int i4, int i5, int i6) {
        if (i5 == 0 && i6 == 0) {
            return i4;
        }
        int mode = View.MeasureSpec.getMode(i4);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i4) - i5) - i6), mode) : i4;
    }

    private boolean T1(f fVar) {
        if (this.A) {
            if (fVar.k() < this.f1903u.i()) {
                ArrayList<View> arrayList = fVar.f1935a;
                return !fVar.n(arrayList.get(arrayList.size() - 1)).f1918f;
            }
        } else if (fVar.o() > this.f1903u.m()) {
            return !fVar.n(fVar.f1935a.get(0)).f1918f;
        }
        return false;
    }

    private int U1(RecyclerView.a0 a0Var) {
        if (J() == 0) {
            return 0;
        }
        return l.a(a0Var, this.f1903u, e2(!this.N), d2(!this.N), this, this.N);
    }

    private int V1(RecyclerView.a0 a0Var) {
        if (J() == 0) {
            return 0;
        }
        return l.b(a0Var, this.f1903u, e2(!this.N), d2(!this.N), this, this.N, this.A);
    }

    private int W1(RecyclerView.a0 a0Var) {
        if (J() == 0) {
            return 0;
        }
        return l.c(a0Var, this.f1903u, e2(!this.N), d2(!this.N), this, this.N);
    }

    private int X1(int i4) {
        if (i4 == 1) {
            return (this.f1905w != 1 && t2()) ? 1 : -1;
        }
        if (i4 == 2) {
            return (this.f1905w != 1 && t2()) ? -1 : 1;
        }
        if (i4 == 17) {
            if (this.f1905w == 0) {
                return -1;
            }
            return RecyclerView.UNDEFINED_DURATION;
        }
        if (i4 == 33) {
            if (this.f1905w == 1) {
                return -1;
            }
            return RecyclerView.UNDEFINED_DURATION;
        }
        if (i4 == 66) {
            if (this.f1905w == 0) {
                return 1;
            }
            return RecyclerView.UNDEFINED_DURATION;
        }
        if (i4 == 130 && this.f1905w == 1) {
            return 1;
        }
        return RecyclerView.UNDEFINED_DURATION;
    }

    private d.a Y1(int i4) {
        d.a aVar = new d.a();
        aVar.f1923d = new int[this.f1901s];
        for (int i5 = 0; i5 < this.f1901s; i5++) {
            aVar.f1923d[i5] = i4 - this.f1902t[i5].l(i4);
        }
        return aVar;
    }

    private d.a Z1(int i4) {
        d.a aVar = new d.a();
        aVar.f1923d = new int[this.f1901s];
        for (int i5 = 0; i5 < this.f1901s; i5++) {
            aVar.f1923d[i5] = this.f1902t[i5].p(i4) - i4;
        }
        return aVar;
    }

    private void a2() {
        this.f1903u = j.b(this, this.f1905w);
        this.f1904v = j.b(this, 1 - this.f1905w);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r16v0, types: [androidx.recyclerview.widget.RecyclerView$o, androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    private int b2(RecyclerView.v vVar, androidx.recyclerview.widget.f fVar, RecyclerView.a0 a0Var) {
        int i4;
        int iL2;
        f fVarP2;
        int iE;
        int i5;
        int iE2;
        int iE3;
        int i6;
        int i7;
        boolean z4;
        int r9 = 0;
        this.B.set(0, this.f1901s, true);
        if (this.f1907y.f2063i) {
            i4 = fVar.f2059e == 1 ? Integer.MAX_VALUE : RecyclerView.UNDEFINED_DURATION;
        } else {
            i4 = fVar.f2059e == 1 ? fVar.f2061g + fVar.f2056b : fVar.f2060f - fVar.f2056b;
        }
        int i8 = i4;
        K2(fVar.f2059e, i8);
        int i9 = this.A ? this.f1903u.i() : this.f1903u.m();
        boolean r4 = false;
        while (fVar.a(a0Var) && (this.f1907y.f2063i || !this.B.isEmpty())) {
            View viewB = fVar.b(vVar);
            c cVar = (c) viewB.getLayoutParams();
            int iA = cVar.a();
            int iG = this.E.g(iA);
            int r5 = iG == -1 ? 1 : r9;
            if (r5 != 0) {
                fVarP2 = cVar.f1918f ? this.f1902t[r9] : p2(fVar);
                this.E.n(iA, fVarP2);
            } else {
                fVarP2 = this.f1902t[iG];
            }
            f fVar2 = fVarP2;
            cVar.f1917e = fVar2;
            if (fVar.f2059e == 1) {
                d(viewB);
            } else {
                e(viewB, r9);
            }
            v2(viewB, cVar, r9 != 0);
            if (fVar.f2059e == 1) {
                int iL3 = cVar.f1918f ? l2(i9) : fVar2.l(i9);
                int iE4 = this.f1903u.e(viewB) + iL3;
                if (r5 != 0 && cVar.f1918f) {
                    d.a aVarY1 = Y1(iL3);
                    aVarY1.f1922c = -1;
                    aVarY1.f1921b = iA;
                    this.E.a(aVarY1);
                }
                i5 = iE4;
                iE = iL3;
            } else {
                int iO2 = cVar.f1918f ? o2(i9) : fVar2.p(i9);
                iE = iO2 - this.f1903u.e(viewB);
                if (r5 != 0 && cVar.f1918f) {
                    d.a aVarZ1 = Z1(iO2);
                    aVarZ1.f1922c = 1;
                    aVarZ1.f1921b = iA;
                    this.E.a(aVarZ1);
                }
                i5 = iO2;
            }
            if (cVar.f1918f && fVar.f2058d == -1) {
                if (r5 == 0) {
                    if (!(fVar.f2059e == 1 ? O1() : P1())) {
                        d.a aVarF = this.E.f(iA);
                        if (aVarF != null) {
                            aVarF.f1924e = true;
                        }
                        this.M = true;
                    }
                } else {
                    this.M = true;
                }
            }
            Q1(viewB, cVar, fVar);
            if (t2() && this.f1905w == 1) {
                int i10 = cVar.f1918f ? this.f1904v.i() : this.f1904v.i() - (((this.f1901s - 1) - fVar2.f1939e) * this.f1906x);
                iE3 = i10;
                iE2 = i10 - this.f1904v.e(viewB);
            } else {
                int iM = cVar.f1918f ? this.f1904v.m() : (fVar2.f1939e * this.f1906x) + this.f1904v.m();
                iE2 = iM;
                iE3 = this.f1904v.e(viewB) + iM;
            }
            if (this.f1905w == 1) {
                i6 = iE2;
                iE2 = iE;
                i7 = iE3;
            } else {
                i6 = iE;
                i7 = i5;
                i5 = iE3;
            }
            z0(viewB, i6, iE2, i7, i5);
            if (cVar.f1918f) {
                K2(this.f1907y.f2059e, i8);
            } else {
                Q2(fVar2, this.f1907y.f2059e, i8);
            }
            A2(vVar, this.f1907y);
            if (!this.f1907y.f2062h || !viewB.hasFocusable()) {
                z4 = false;
            } else if (cVar.f1918f) {
                this.B.clear();
                z4 = false;
            } else {
                z4 = false;
                this.B.set(fVar2.f1939e, false);
            }
            r9 = z4 ? 1 : 0;
            r4 = true;
        }
        boolean r6 = r9 != 0;
        if (r4 == false) {
            A2(vVar, this.f1907y);
        }
        if (this.f1907y.f2059e == -1) {
            iL2 = this.f1903u.m() - o2(this.f1903u.m());
        } else {
            iL2 = l2(this.f1903u.i()) - this.f1903u.i();
        }
        return iL2 > 0 ? Math.min(fVar.f2056b, iL2) : r6 == true ? 1 : 0;
    }

    private int c2(int i4) {
        int iJ = J();
        for (int i5 = 0; i5 < iJ; i5++) {
            int iH0 = h0(I(i5));
            if (iH0 >= 0 && iH0 < i4) {
                return iH0;
            }
        }
        return 0;
    }

    private int g2(int i4) {
        for (int iJ = J() - 1; iJ >= 0; iJ--) {
            int iH0 = h0(I(iJ));
            if (iH0 >= 0 && iH0 < i4) {
                return iH0;
            }
        }
        return 0;
    }

    private void h2(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z4) {
        int i4;
        int iL2 = l2(RecyclerView.UNDEFINED_DURATION);
        if (iL2 != Integer.MIN_VALUE && (i4 = this.f1903u.i() - iL2) > 0) {
            int i5 = i4 - (-F2(-i4, vVar, a0Var));
            if (!z4 || i5 <= 0) {
                return;
            }
            this.f1903u.r(i5);
        }
    }

    private void i2(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z4) {
        int iM;
        int iO2 = o2(Integer.MAX_VALUE);
        if (iO2 != Integer.MAX_VALUE && (iM = iO2 - this.f1903u.m()) > 0) {
            int iF2 = iM - F2(iM, vVar, a0Var);
            if (!z4 || iF2 <= 0) {
                return;
            }
            this.f1903u.r(-iF2);
        }
    }

    private int l2(int i4) {
        int iL = this.f1902t[0].l(i4);
        for (int i5 = 1; i5 < this.f1901s; i5++) {
            int iL2 = this.f1902t[i5].l(i4);
            if (iL2 > iL) {
                iL = iL2;
            }
        }
        return iL;
    }

    private int m2(int i4) {
        int iP = this.f1902t[0].p(i4);
        for (int i5 = 1; i5 < this.f1901s; i5++) {
            int iP2 = this.f1902t[i5].p(i4);
            if (iP2 > iP) {
                iP = iP2;
            }
        }
        return iP;
    }

    private int n2(int i4) {
        int iL = this.f1902t[0].l(i4);
        for (int i5 = 1; i5 < this.f1901s; i5++) {
            int iL2 = this.f1902t[i5].l(i4);
            if (iL2 < iL) {
                iL = iL2;
            }
        }
        return iL;
    }

    private int o2(int i4) {
        int iP = this.f1902t[0].p(i4);
        for (int i5 = 1; i5 < this.f1901s; i5++) {
            int iP2 = this.f1902t[i5].p(i4);
            if (iP2 < iP) {
                iP = iP2;
            }
        }
        return iP;
    }

    private f p2(androidx.recyclerview.widget.f fVar) {
        int i4;
        int i5;
        int i6 = -1;
        if (x2(fVar.f2059e)) {
            i4 = this.f1901s - 1;
            i5 = -1;
        } else {
            i4 = 0;
            i6 = this.f1901s;
            i5 = 1;
        }
        f fVar2 = null;
        if (fVar.f2059e == 1) {
            int i7 = Integer.MAX_VALUE;
            int iM = this.f1903u.m();
            while (i4 != i6) {
                f fVar3 = this.f1902t[i4];
                int iL = fVar3.l(iM);
                if (iL < i7) {
                    fVar2 = fVar3;
                    i7 = iL;
                }
                i4 += i5;
            }
            return fVar2;
        }
        int i8 = RecyclerView.UNDEFINED_DURATION;
        int i9 = this.f1903u.i();
        while (i4 != i6) {
            f fVar4 = this.f1902t[i4];
            int iP = fVar4.p(i9);
            if (iP > i8) {
                fVar2 = fVar4;
                i8 = iP;
            }
            i4 += i5;
        }
        return fVar2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002b  */
    /* JADX WARN: Code duplicated, block: B:17:0x002e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0033  */
    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    /* JADX WARN: Code duplicated, block: B:23:0x004f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0050  */
    /* JADX WARN: Code duplicated, block: B:26:0x0054  */
    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0061  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    private void q2(int i4, int i5, int i6) {
        int i7;
        int i8;
        int iK2;
        int iK3 = this.A ? k2() : j2();
        if (i6 == 8) {
            if (i4 < i5) {
                i7 = i5 + 1;
                i8 = i4;
            } else {
                i7 = i4 + 1;
                i8 = i5;
            }
            this.E.h(i8);
            if (i6 != 1) {
                this.E.j(i4, i5);
            } else if (i6 != 2) {
                this.E.k(i4, i5);
            } else if (i6 == 8) {
                this.E.k(i4, 1);
                this.E.j(i5, 1);
            }
            if (i7 <= iK3) {
                return;
            }
            if (this.A) {
                iK2 = j2();
            } else {
                iK2 = k2();
            }
            if (i8 <= iK2) {
                t1();
            }
        }
        i7 = i4 + i5;
        i8 = i4;
        this.E.h(i8);
        if (i6 != 1) {
            this.E.j(i4, i5);
        } else if (i6 != 2) {
            this.E.k(i4, i5);
        } else if (i6 == 8) {
            this.E.k(i4, 1);
            this.E.j(i5, 1);
        }
        if (i7 <= iK3) {
            return;
        }
        if (this.A) {
            iK2 = j2();
        } else {
            iK2 = k2();
        }
        if (i8 <= iK2) {
            t1();
        }
    }

    private void u2(View view, int i4, int i5, boolean z4) {
        j(view, this.K);
        c cVar = (c) view.getLayoutParams();
        int i6 = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
        Rect rect = this.K;
        int iR2 = R2(i4, i6 + rect.left, ((ViewGroup.MarginLayoutParams) cVar).rightMargin + rect.right);
        int i7 = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
        Rect rect2 = this.K;
        int iR3 = R2(i5, i7 + rect2.top, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin + rect2.bottom);
        if (z4 ? H1(view, iR2, iR3, cVar) : F1(view, iR2, iR3, cVar)) {
            view.measure(iR2, iR3);
        }
    }

    private void v2(View view, c cVar, boolean z4) {
        int iK;
        int iK2;
        if (!cVar.f1918f) {
            if (this.f1905w == 1) {
                iK = RecyclerView.o.K(this.f1906x, p0(), 0, ((ViewGroup.MarginLayoutParams) cVar).width, false);
                iK2 = RecyclerView.o.K(this.f1906x, X(), 0, ((ViewGroup.MarginLayoutParams) cVar).height, false);
            } else {
                iK = RecyclerView.o.K(o0(), p0(), e0() + f0(), ((ViewGroup.MarginLayoutParams) cVar).width, true);
                iK2 = RecyclerView.o.K(this.f1906x, X(), 0, ((ViewGroup.MarginLayoutParams) cVar).height, false);
            }
            u2(view, iK, iK2, z4);
        }
        if (this.f1905w != 1) {
            u2(view, RecyclerView.o.K(o0(), p0(), e0() + f0(), ((ViewGroup.MarginLayoutParams) cVar).width, true), this.J, z4);
            return;
        }
        iK = this.J;
        iK2 = RecyclerView.o.K(W(), X(), g0() + d0(), ((ViewGroup.MarginLayoutParams) cVar).height, true);
        u2(view, iK, iK2, z4);
    }

    /* JADX WARN: Code duplicated, block: B:89:0x0164  */
    private void w2(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z4) {
        boolean z5 = false;
        e eVar;
        b bVar = this.L;
        if (!(this.I == null && this.C == -1) && a0Var.b() == 0) {
            k1(vVar);
            bVar.c();
            return;
        }
        boolean z6 = (bVar.f1914e && this.C == -1 && this.I == null) ? false : true;
        if (z6) {
            bVar.c();
            if (this.I != null) {
                N1(bVar);
            } else {
                E2();
                bVar.f1912c = this.A;
            }
            N2(a0Var, bVar);
            bVar.f1914e = true;
        }
        if (this.I == null && this.C == -1 && (bVar.f1912c != this.G || t2() != this.H)) {
            this.E.b();
            bVar.f1913d = true;
        }
        if (J() > 0 && ((eVar = this.I) == null || eVar.f1927d < 1)) {
            if (bVar.f1913d) {
                for (int i4 = 0; i4 < this.f1901s; i4++) {
                    this.f1902t[i4].e();
                    int i5 = bVar.f1911b;
                    if (i5 != Integer.MIN_VALUE) {
                        this.f1902t[i4].v(i5);
                    }
                }
            } else if (z6 || this.L.f1915f == null) {
                for (int i6 = 0; i6 < this.f1901s; i6++) {
                    this.f1902t[i6].b(this.A, bVar.f1911b);
                }
                this.L.d(this.f1902t);
            } else {
                for (int i7 = 0; i7 < this.f1901s; i7++) {
                    f fVar = this.f1902t[i7];
                    fVar.e();
                    fVar.v(this.L.f1915f[i7]);
                }
            }
        }
        w(vVar);
        this.f1907y.f2055a = false;
        this.M = false;
        P2(this.f1904v.n());
        O2(bVar.f1910a, a0Var);
        if (bVar.f1912c) {
            G2(-1);
            b2(vVar, this.f1907y, a0Var);
            G2(1);
        } else {
            G2(1);
            b2(vVar, this.f1907y, a0Var);
            G2(-1);
        }
        androidx.recyclerview.widget.f fVar2 = this.f1907y;
        fVar2.f2057c = bVar.f1910a + fVar2.f2058d;
        b2(vVar, fVar2, a0Var);
        D2();
        if (J() > 0) {
            if (this.A) {
                h2(vVar, a0Var, true);
                i2(vVar, a0Var, false);
            } else {
                i2(vVar, a0Var, true);
                h2(vVar, a0Var, false);
            }
        }
        if (z4 && !a0Var.e()) {
            if (this.F != 0 && J() > 0 && (this.M || r2() != null)) {
                o1(this.P);
                z5 = S1();
            }
        }
        if (a0Var.e()) {
            this.L.c();
        }
        this.G = bVar.f1912c;
        this.H = t2();
        if (z5) {
            this.L.c();
            w2(vVar, a0Var, false);
        }
    }

    private boolean x2(int i4) {
        if (this.f1905w == 0) {
            return (i4 == -1) != this.A;
        }
        return ((i4 == -1) == this.A) == t2();
    }

    private void z2(View view) {
        for (int i4 = this.f1901s - 1; i4 >= 0; i4--) {
            this.f1902t[i4].u(view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void C0(int i4) {
        super.C0(i4);
        for (int i5 = 0; i5 < this.f1901s; i5++) {
            this.f1902t[i5].r(i4);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void C1(Rect rect, int i4, int i5) {
        int iN;
        int iN2;
        int iE0 = e0() + f0();
        int iG0 = g0() + d0();
        if (this.f1905w == 1) {
            iN2 = RecyclerView.o.n(i5, rect.height() + iG0, b0());
            iN = RecyclerView.o.n(i4, (this.f1906x * this.f1901s) + iE0, c0());
        } else {
            iN = RecyclerView.o.n(i4, rect.width() + iE0, c0());
            iN2 = RecyclerView.o.n(i5, (this.f1906x * this.f1901s) + iG0, b0());
        }
        B1(iN, iN2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p D() {
        return this.f1905w == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void D0(int i4) {
        super.D0(i4);
        for (int i5 = 0; i5 < this.f1901s; i5++) {
            this.f1902t[i5].r(i4);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p E(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p F(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    int F2(int i4, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (J() == 0 || i4 == 0) {
            return 0;
        }
        y2(i4, a0Var);
        int iB2 = b2(vVar, this.f1907y, a0Var);
        if (this.f1907y.f2056b >= iB2) {
            i4 = i4 < 0 ? -iB2 : iB2;
        }
        this.f1903u.r(-i4);
        this.G = this.A;
        androidx.recyclerview.widget.f fVar = this.f1907y;
        fVar.f2056b = 0;
        A2(vVar, fVar);
        return i4;
    }

    public void H2(int i4) {
        if (i4 != 0 && i4 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        g(null);
        if (i4 == this.f1905w) {
            return;
        }
        this.f1905w = i4;
        j jVar = this.f1903u;
        this.f1903u = this.f1904v;
        this.f1904v = jVar;
        t1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void I0(RecyclerView recyclerView, RecyclerView.v vVar) {
        super.I0(recyclerView, vVar);
        o1(this.P);
        for (int i4 = 0; i4 < this.f1901s; i4++) {
            this.f1902t[i4].e();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void I1(RecyclerView recyclerView, RecyclerView.a0 a0Var, int i4) {
        g gVar = new g(recyclerView.getContext());
        gVar.p(i4);
        J1(gVar);
    }

    public void I2(boolean z4) {
        g(null);
        e eVar = this.I;
        if (eVar != null && eVar.f1932i != z4) {
            eVar.f1932i = z4;
        }
        this.f1908z = z4;
        t1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View J0(View view, int i4, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        View viewB;
        View viewM;
        if (J() == 0 || (viewB = B(view)) == null) {
            return null;
        }
        E2();
        int iX1 = X1(i4);
        if (iX1 == Integer.MIN_VALUE) {
            return null;
        }
        c cVar = (c) viewB.getLayoutParams();
        boolean z4 = cVar.f1918f;
        f fVar = cVar.f1917e;
        int iK2 = iX1 == 1 ? k2() : j2();
        O2(iK2, a0Var);
        G2(iX1);
        androidx.recyclerview.widget.f fVar2 = this.f1907y;
        fVar2.f2057c = fVar2.f2058d + iK2;
        fVar2.f2056b = (int) (this.f1903u.n() * 0.33333334f);
        androidx.recyclerview.widget.f fVar3 = this.f1907y;
        fVar3.f2062h = true;
        fVar3.f2055a = false;
        b2(vVar, fVar3, a0Var);
        this.G = this.A;
        if (!z4 && (viewM = fVar.m(iK2, iX1)) != null && viewM != viewB) {
            return viewM;
        }
        if (x2(iX1)) {
            for (int i5 = this.f1901s - 1; i5 >= 0; i5--) {
                View viewM2 = this.f1902t[i5].m(iK2, iX1);
                if (viewM2 != null && viewM2 != viewB) {
                    return viewM2;
                }
            }
        } else {
            for (int i6 = 0; i6 < this.f1901s; i6++) {
                View viewM3 = this.f1902t[i6].m(iK2, iX1);
                if (viewM3 != null && viewM3 != viewB) {
                    return viewM3;
                }
            }
        }
        boolean z5 = (this.f1908z ^ true) == (iX1 == -1);
        if (!z4) {
            View viewC = C(z5 ? fVar.f() : fVar.g());
            if (viewC != null && viewC != viewB) {
                return viewC;
            }
        }
        if (x2(iX1)) {
            for (int i7 = this.f1901s - 1; i7 >= 0; i7--) {
                if (i7 != fVar.f1939e) {
                    f[] fVarArr = this.f1902t;
                    View viewC2 = C(z5 ? fVarArr[i7].f() : fVarArr[i7].g());
                    if (viewC2 != null && viewC2 != viewB) {
                        return viewC2;
                    }
                }
            }
        } else {
            for (int i8 = 0; i8 < this.f1901s; i8++) {
                f[] fVarArr2 = this.f1902t;
                View viewC3 = C(z5 ? fVarArr2[i8].f() : fVarArr2[i8].g());
                if (viewC3 != null && viewC3 != viewB) {
                    return viewC3;
                }
            }
        }
        return null;
    }

    public void J2(int i4) {
        g(null);
        if (i4 != this.f1901s) {
            s2();
            this.f1901s = i4;
            this.B = new BitSet(this.f1901s);
            this.f1902t = new f[this.f1901s];
            for (int i5 = 0; i5 < this.f1901s; i5++) {
                this.f1902t[i5] = new f(i5);
            }
            t1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void K0(AccessibilityEvent accessibilityEvent) {
        super.K0(accessibilityEvent);
        if (J() > 0) {
            View viewE2 = e2(false);
            View viewD2 = d2(false);
            if (viewE2 == null || viewD2 == null) {
                return;
            }
            int iH0 = h0(viewE2);
            int iH1 = h0(viewD2);
            if (iH0 < iH1) {
                accessibilityEvent.setFromIndex(iH0);
                accessibilityEvent.setToIndex(iH1);
            } else {
                accessibilityEvent.setFromIndex(iH1);
                accessibilityEvent.setToIndex(iH0);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean L1() {
        return this.I == null;
    }

    boolean M2(RecyclerView.a0 a0Var, b bVar) {
        int i4;
        int iM;
        int iG;
        if (!a0Var.e() && (i4 = this.C) != -1) {
            if (i4 >= 0 && i4 < a0Var.b()) {
                e eVar = this.I;
                if (eVar == null || eVar.f1925b == -1 || eVar.f1927d < 1) {
                    View viewC = C(this.C);
                    if (viewC != null) {
                        bVar.f1910a = this.A ? k2() : j2();
                        if (this.D != Integer.MIN_VALUE) {
                            if (bVar.f1912c) {
                                iM = this.f1903u.i() - this.D;
                                iG = this.f1903u.d(viewC);
                            } else {
                                iM = this.f1903u.m() + this.D;
                                iG = this.f1903u.g(viewC);
                            }
                            bVar.f1911b = iM - iG;
                            return true;
                        }
                        if (this.f1903u.e(viewC) > this.f1903u.n()) {
                            bVar.f1911b = bVar.f1912c ? this.f1903u.i() : this.f1903u.m();
                            return true;
                        }
                        int iG2 = this.f1903u.g(viewC) - this.f1903u.m();
                        if (iG2 < 0) {
                            bVar.f1911b = -iG2;
                            return true;
                        }
                        int i5 = this.f1903u.i() - this.f1903u.d(viewC);
                        if (i5 < 0) {
                            bVar.f1911b = i5;
                            return true;
                        }
                        bVar.f1911b = RecyclerView.UNDEFINED_DURATION;
                    } else {
                        int i6 = this.C;
                        bVar.f1910a = i6;
                        int i7 = this.D;
                        if (i7 == Integer.MIN_VALUE) {
                            bVar.f1912c = R1(i6) == 1;
                            bVar.a();
                        } else {
                            bVar.b(i7);
                        }
                        bVar.f1913d = true;
                    }
                } else {
                    bVar.f1911b = RecyclerView.UNDEFINED_DURATION;
                    bVar.f1910a = this.C;
                }
                return true;
            }
            this.C = -1;
            this.D = RecyclerView.UNDEFINED_DURATION;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int N(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return this.f1905w == 1 ? this.f1901s : super.N(vVar, a0Var);
    }

    void N2(RecyclerView.a0 a0Var, b bVar) {
        if (M2(a0Var, bVar) || L2(a0Var, bVar)) {
            return;
        }
        bVar.a();
        bVar.f1910a = 0;
    }

    boolean O1() {
        int iL = this.f1902t[0].l(RecyclerView.UNDEFINED_DURATION);
        for (int i4 = 1; i4 < this.f1901s; i4++) {
            if (this.f1902t[i4].l(RecyclerView.UNDEFINED_DURATION) != iL) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void P0(RecyclerView.v vVar, RecyclerView.a0 a0Var, View view, pkg_z.c cVar) {
        int iE;
        int i4;
        int iE2;
        int i5;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof c)) {
            super.O0(view, cVar);
            return;
        }
        c cVar2 = (c) layoutParams;
        if (this.f1905w == 0) {
            iE = cVar2.e();
            i4 = cVar2.f1918f ? this.f1901s : 1;
            iE2 = -1;
            i5 = -1;
        } else {
            iE = -1;
            i4 = -1;
            iE2 = cVar2.e();
            i5 = cVar2.f1918f ? this.f1901s : 1;
        }
        cVar.Z(pkg_z.c.C0097c.a(iE, i4, iE2, i5, false, false));
    }

    boolean P1() {
        int iP = this.f1902t[0].p(RecyclerView.UNDEFINED_DURATION);
        for (int i4 = 1; i4 < this.f1901s; i4++) {
            if (this.f1902t[i4].p(RecyclerView.UNDEFINED_DURATION) != iP) {
                return false;
            }
        }
        return true;
    }

    void P2(int i4) {
        this.f1906x = i4 / this.f1901s;
        this.J = View.MeasureSpec.makeMeasureSpec(i4, this.f1904v.k());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void R0(RecyclerView recyclerView, int i4, int i5) {
        q2(i4, i5, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void S0(RecyclerView recyclerView) {
        this.E.b();
        t1();
    }

    boolean S1() {
        int iJ2;
        int iK2;
        if (J() == 0 || this.F == 0 || !r0()) {
            return false;
        }
        if (this.A) {
            iJ2 = k2();
            iK2 = j2();
        } else {
            iJ2 = j2();
            iK2 = k2();
        }
        if (iJ2 == 0 && r2() != null) {
            this.E.b();
        } else {
            if (!this.M) {
                return false;
            }
            int i4 = this.A ? -1 : 1;
            int i5 = iK2 + 1;
            d.a aVarE = this.E.e(iJ2, i5, i4, true);
            if (aVarE == null) {
                this.M = false;
                this.E.d(i5);
                return false;
            }
            d.a aVarE2 = this.E.e(iJ2, aVarE.f1921b, i4 * (-1), true);
            if (aVarE2 == null) {
                this.E.d(aVarE.f1921b);
            } else {
                this.E.d(aVarE2.f1921b + 1);
            }
        }
        u1();
        t1();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void T0(RecyclerView recyclerView, int i4, int i5, int i6) {
        q2(i4, i5, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void U0(RecyclerView recyclerView, int i4, int i5) {
        q2(i4, i5, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void W0(RecyclerView recyclerView, int i4, int i5, Object obj) {
        q2(i4, i5, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void X0(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        w2(vVar, a0Var, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void Y0(RecyclerView.a0 a0Var) {
        super.Y0(a0Var);
        this.C = -1;
        this.D = RecyclerView.UNDEFINED_DURATION;
        this.I = null;
        this.L.c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z.b
    public PointF a(int i4) {
        int iR1 = R1(i4);
        PointF pointF = new PointF();
        if (iR1 == 0) {
            return null;
        }
        if (this.f1905w == 0) {
            pointF.x = iR1;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = iR1;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void c1(Parcelable parcelable) {
        if (parcelable instanceof e) {
            this.I = (e) parcelable;
            t1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public Parcelable d1() {
        int iP;
        int iM;
        int[] iArr;
        if (this.I != null) {
            return new e(this.I);
        }
        e eVar = new e();
        eVar.f1932i = this.f1908z;
        eVar.f1933j = this.G;
        eVar.f1934k = this.H;
        d dVar = this.E;
        if (dVar == null || (iArr = dVar.f1919a) == null) {
            eVar.f1929f = 0;
        } else {
            eVar.f1930g = iArr;
            eVar.f1929f = iArr.length;
            eVar.f1931h = dVar.f1920b;
        }
        if (J() > 0) {
            eVar.f1925b = this.G ? k2() : j2();
            eVar.f1926c = f2();
            int i4 = this.f1901s;
            eVar.f1927d = i4;
            eVar.f1928e = new int[i4];
            for (int i5 = 0; i5 < this.f1901s; i5++) {
                if (this.G) {
                    iP = this.f1902t[i5].l(RecyclerView.UNDEFINED_DURATION);
                    if (iP != Integer.MIN_VALUE) {
                        iM = this.f1903u.i();
                        iP -= iM;
                    }
                } else {
                    iP = this.f1902t[i5].p(RecyclerView.UNDEFINED_DURATION);
                    if (iP != Integer.MIN_VALUE) {
                        iM = this.f1903u.m();
                        iP -= iM;
                    }
                }
                eVar.f1928e[i5] = iP;
            }
        } else {
            eVar.f1925b = -1;
            eVar.f1926c = -1;
            eVar.f1927d = 0;
        }
        return eVar;
    }

    View d2(boolean z4) {
        int iM = this.f1903u.m();
        int i4 = this.f1903u.i();
        View view = null;
        for (int iJ = J() - 1; iJ >= 0; iJ--) {
            View viewI = I(iJ);
            int iG = this.f1903u.g(viewI);
            int iD = this.f1903u.d(viewI);
            if (iD > iM && iG < i4) {
                if (iD <= i4 || !z4) {
                    return viewI;
                }
                if (view == null) {
                    view = viewI;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void e1(int i4) {
        if (i4 == 0) {
            S1();
        }
    }

    View e2(boolean z4) {
        int iM = this.f1903u.m();
        int i4 = this.f1903u.i();
        int iJ = J();
        View view = null;
        for (int i5 = 0; i5 < iJ; i5++) {
            View viewI = I(i5);
            int iG = this.f1903u.g(viewI);
            if (this.f1903u.d(viewI) > iM && iG < i4) {
                if (iG >= iM || !z4) {
                    return viewI;
                }
                if (view == null) {
                    view = viewI;
                }
            }
        }
        return view;
    }

    int f2() {
        View viewD2 = this.A ? d2(true) : e2(true);
        if (viewD2 == null) {
            return -1;
        }
        return h0(viewD2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void g(String str) {
        if (this.I == null) {
            super.g(str);
        }
    }

    int j2() {
        if (J() == 0) {
            return 0;
        }
        return h0(I(0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean k() {
        return this.f1905w == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int k0(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return this.f1905w == 0 ? this.f1901s : super.k0(vVar, a0Var);
    }

    int k2() {
        int iJ = J();
        if (iJ == 0) {
            return 0;
        }
        return h0(I(iJ - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean l() {
        return this.f1905w == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean m(RecyclerView.p pVar) {
        return pVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void o(int i4, int i5, RecyclerView.a0 a0Var, RecyclerView.o.c cVar) {
        int iL;
        int iP;
        if (this.f1905w != 0) {
            i4 = i5;
        }
        if (J() == 0 || i4 == 0) {
            return;
        }
        y2(i4, a0Var);
        int[] iArr = this.O;
        if (iArr == null || iArr.length < this.f1901s) {
            this.O = new int[this.f1901s];
        }
        int i6 = 0;
        for (int i7 = 0; i7 < this.f1901s; i7++) {
            androidx.recyclerview.widget.f fVar = this.f1907y;
            if (fVar.f2058d == -1) {
                iL = fVar.f2060f;
                iP = this.f1902t[i7].p(iL);
            } else {
                iL = this.f1902t[i7].l(fVar.f2061g);
                iP = this.f1907y.f2061g;
            }
            int i8 = iL - iP;
            if (i8 >= 0) {
                this.O[i6] = i8;
                i6++;
            }
        }
        Arrays.sort(this.O, 0, i6);
        for (int i9 = 0; i9 < i6 && this.f1907y.a(a0Var); i9++) {
            cVar.a(this.f1907y.f2057c, this.O[i9]);
            androidx.recyclerview.widget.f fVar2 = this.f1907y;
            fVar2.f2057c += fVar2.f2058d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int q(RecyclerView.a0 a0Var) {
        return U1(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int r(RecyclerView.a0 a0Var) {
        return V1(a0Var);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0090  */
    /* JADX WARN: Code duplicated, block: B:38:0x0094  */
    View r2() {
        int i4;
        int i5;
        boolean z4;
        int iJ = J() - 1;
        BitSet bitSet = new BitSet(this.f1901s);
        bitSet.set(0, this.f1901s, true);
        byte b5 = (this.f1905w == 1 && t2()) ? (byte) 1 : (byte) -1;
        if (this.A) {
            i4 = -1;
        } else {
            i4 = iJ + 1;
            iJ = 0;
        }
        int i6 = iJ < i4 ? 1 : -1;
        while (iJ != i4) {
            View viewI = I(iJ);
            c cVar = (c) viewI.getLayoutParams();
            if (bitSet.get(cVar.f1917e.f1939e)) {
                if (T1(cVar.f1917e)) {
                    return viewI;
                }
                bitSet.clear(cVar.f1917e.f1939e);
            }
            if (!cVar.f1918f && (i5 = iJ + i6) != i4) {
                View viewI2 = I(i5);
                if (this.A) {
                    int iD = this.f1903u.d(viewI);
                    int iD2 = this.f1903u.d(viewI2);
                    if (iD < iD2) {
                        return viewI;
                    }
                    if (iD == iD2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                } else {
                    int iG = this.f1903u.g(viewI);
                    int iG2 = this.f1903u.g(viewI2);
                    if (iG > iG2) {
                        return viewI;
                    }
                    if (iG == iG2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
                if (z4) {
                    if ((cVar.f1917e.f1939e - ((c) viewI2.getLayoutParams()).f1917e.f1939e < 0) != (b5 < 0)) {
                        return viewI;
                    }
                } else {
                    continue;
                }
            }
            iJ += i6;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int s(RecyclerView.a0 a0Var) {
        return W1(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean s0() {
        return this.F != 0;
    }

    public void s2() {
        this.E.b();
        t1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int t(RecyclerView.a0 a0Var) {
        return U1(a0Var);
    }

    boolean t2() {
        return Z() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int u(RecyclerView.a0 a0Var) {
        return V1(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int v(RecyclerView.a0 a0Var) {
        return W1(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int w1(int i4, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return F2(i4, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void x1(int i4) {
        e eVar = this.I;
        if (eVar != null && eVar.f1925b != i4) {
            eVar.f();
        }
        this.C = i4;
        this.D = RecyclerView.UNDEFINED_DURATION;
        t1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int y1(int i4, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return F2(i4, vVar, a0Var);
    }

    void y2(int i4, RecyclerView.a0 a0Var) {
        int i5;
        int iJ2;
        if (i4 > 0) {
            iJ2 = k2();
            i5 = 1;
        } else {
            i5 = -1;
            iJ2 = j2();
        }
        this.f1907y.f2055a = true;
        O2(iJ2, a0Var);
        G2(i5);
        androidx.recyclerview.widget.f fVar = this.f1907y;
        fVar.f2057c = iJ2 + fVar.f2058d;
        fVar.f2056b = Math.abs(i4);
    }
}
