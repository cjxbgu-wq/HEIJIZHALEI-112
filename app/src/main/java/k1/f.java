package k1;

import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final f f4387e = new f(g.f4392b, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f4389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4391d;

    private f(g gVar, int i4, int i5, int i6) {
        this.f4389b = gVar;
        this.f4388a = i4;
        this.f4390c = i5;
        this.f4391d = i6;
    }

    private static int b(f fVar) {
        int i4 = fVar.f4390c;
        if (i4 > 62) {
            return 21;
        }
        if (i4 > 31) {
            return 20;
        }
        return i4 > 0 ? 10 : 0;
    }

    f a(int i4) {
        int i5;
        g gVarA = this.f4389b;
        int i6 = this.f4388a;
        int i7 = this.f4391d;
        if (i6 == 4 || i6 == 2) {
            int i8 = d.f4380c[i6][0];
            int i9 = 65535 & i8;
            int i10 = i8 >> 16;
            gVarA = gVarA.a(i9, i10);
            i7 += i10;
            i6 = 0;
        }
        int i11 = this.f4390c;
        if (i11 == 0 || i11 == 31) {
            i5 = 18;
        } else {
            i5 = i11 == 62 ? 9 : 8;
        }
        f fVar = new f(gVarA, i6, i11 + 1, i7 + i5);
        return fVar.f4390c == 2078 ? fVar.c(i4 + 1) : fVar;
    }

    f c(int i4) {
        int i5 = this.f4390c;
        return i5 == 0 ? this : new f(this.f4389b.b(i4 - i5, i5), this.f4388a, 0, this.f4391d);
    }

    int d() {
        return this.f4390c;
    }

    int e() {
        return this.f4391d;
    }

    int f() {
        return this.f4388a;
    }

    boolean g(f fVar) {
        int iB = this.f4391d + (d.f4380c[this.f4388a][fVar.f4388a] >> 16);
        int i4 = this.f4390c;
        int i5 = fVar.f4390c;
        if (i4 < i5) {
            iB += b(fVar) - b(this);
        } else if (i4 > i5 && i5 > 0) {
            iB += 10;
        }
        return iB <= fVar.f4391d;
    }

    f h(int i4, int i5) {
        int i6 = this.f4391d;
        g gVarA = this.f4389b;
        int i7 = this.f4388a;
        if (i4 != i7) {
            int i8 = d.f4380c[i7][i4];
            int i9 = 65535 & i8;
            int i10 = i8 >> 16;
            gVarA = gVarA.a(i9, i10);
            i6 += i10;
        }
        int i11 = i4 == 2 ? 4 : 5;
        return new f(gVarA.a(i5, i11), i4, 0, i6 + i11);
    }

    f i(int i4, int i5) {
        g gVar = this.f4389b;
        int i6 = this.f4388a;
        int i7 = i6 == 2 ? 4 : 5;
        return new f(gVar.a(d.f4382e[i6][i4], i7).a(i5, 5), this.f4388a, 0, this.f4391d + i7 + 5);
    }

    n1.a j(byte[] bArr) {
        LinkedList linkedList = new LinkedList();
        for (g gVarD = c(bArr.length).f4389b; gVarD != null; gVarD = gVarD.d()) {
            linkedList.addFirst(gVarD);
        }
        n1.a aVar = new n1.a();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((g) it.next()).c(aVar, bArr);
        }
        return aVar;
    }

    public String toString() {
        return String.format("%s bits=%d bytes=%d", d.f4379b[this.f4388a], Integer.valueOf(this.f4391d), Integer.valueOf(this.f4390c));
    }
}
