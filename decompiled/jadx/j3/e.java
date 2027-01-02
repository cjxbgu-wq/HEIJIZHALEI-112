package j3;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class e implements i3.c<g3.f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharSequence f4257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d3.c<CharSequence, Integer, u2.g<Integer, Integer>> f4260d;

    public static final class a implements Iterator<g3.f>, f3.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4261b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f4262c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f4263d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private g3.f f4264e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f4265f;

        a() {
            int iD = g3.l.d(e.this.f4258b, 0, e.this.f4257a.length());
            this.f4262c = iD;
            this.f4263d = iD;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0032 A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Code duplicated, block: B:19:0x0099  */
        /* JADX WARN: Code duplicated, block: B:9:0x0024  */
        private final void a() {
            u2.g gVar;
            g3.f fVar;
            if (this.f4263d < 0) {
                this.f4261b = 0;
                this.f4264e = null;
                return;
            }
            int i4 = -1;
            if (e.this.f4259c > 0) {
                int i5 = this.f4265f + 1;
                this.f4265f = i5;
                if (i5 >= e.this.f4259c) {
                    fVar = new g3.f(this.f4262c, v.H(e.this.f4257a));
                    this.f4264e = fVar;
                } else if (this.f4263d > e.this.f4257a.length() && (gVar = (u2.g) e.this.f4260d.a(e.this.f4257a, Integer.valueOf(this.f4263d))) != null) {
                    int iIntValue = ((Number) gVar.a()).intValue();
                    int iIntValue2 = ((Number) gVar.b()).intValue();
                    this.f4264e = g3.l.h(this.f4262c, iIntValue);
                    int i6 = iIntValue + iIntValue2;
                    this.f4262c = i6;
                    i4 = i6 + (iIntValue2 == 0 ? 1 : 0);
                } else {
                    fVar = new g3.f(this.f4262c, v.H(e.this.f4257a));
                    this.f4264e = fVar;
                }
            } else {
                if (this.f4263d > e.this.f4257a.length()) {
                    fVar = new g3.f(this.f4262c, v.H(e.this.f4257a));
                } else {
                    int iIntValue3 = ((Number) gVar.a()).intValue();
                    int iIntValue4 = ((Number) gVar.b()).intValue();
                    this.f4264e = g3.l.h(this.f4262c, iIntValue3);
                    int i7 = iIntValue3 + iIntValue4;
                    this.f4262c = i7;
                    i4 = i7 + (iIntValue4 == 0 ? 1 : 0);
                }
                this.f4264e = fVar;
            }
            this.f4263d = i4;
            this.f4261b = 1;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public g3.f next() {
            if (this.f4261b == -1) {
                a();
            }
            if (this.f4261b == 0) {
                throw new NoSuchElementException();
            }
            g3.f fVar = this.f4264e;
            e3.f.c(fVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.f4264e = null;
            this.f4261b = -1;
            return fVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f4261b == -1) {
                a();
            }
            return this.f4261b == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(CharSequence charSequence, int i4, int i5, d3.c<? super CharSequence, ? super Integer, u2.g<Integer, Integer>> cVar) {
        e3.f.e(charSequence, "input");
        e3.f.e(cVar, "getNextMatch");
        this.f4257a = charSequence;
        this.f4258b = i4;
        this.f4259c = i5;
        this.f4260d = cVar;
    }

    @Override // i3.c
    public Iterator<g3.f> iterator() {
        return new a();
    }
}
