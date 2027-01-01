package g2;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n1.b f3982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j f3983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g f3984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3985d;

    a(n1.b bVar) throws g1.h {
        int iH = bVar.h();
        if (iH < 21 || (iH & 3) != 1) {
            throw g1.h.a();
        }
        this.f3982a = bVar;
    }

    private int a(int i4, int i5, int i6) {
        return this.f3985d ? this.f3982a.e(i5, i4) : this.f3982a.e(i4, i5) ? (i6 << 1) | 1 : i6 << 1;
    }

    void b() {
        int i4 = 0;
        while (i4 < this.f3982a.l()) {
            int i5 = i4 + 1;
            for (int i6 = i5; i6 < this.f3982a.h(); i6++) {
                if (this.f3982a.e(i4, i6) != this.f3982a.e(i6, i4)) {
                    this.f3982a.d(i6, i4);
                    this.f3982a.d(i4, i6);
                }
            }
            i4 = i5;
        }
    }

    byte[] c() throws g1.h {
        g gVarD = d();
        j jVarE = e();
        c cVar = c.values()[gVarD.c()];
        int iH = this.f3982a.h();
        cVar.b(this.f3982a, iH);
        n1.b bVarA = jVarE.a();
        byte[] bArr = new byte[jVarE.h()];
        int i4 = iH - 1;
        boolean z4 = true;
        int i5 = i4;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i5 > 0) {
            if (i5 == 6) {
                i5--;
            }
            for (int i9 = 0; i9 < iH; i9++) {
                int i10 = z4 ? i4 - i9 : i9;
                for (int i11 = 0; i11 < 2; i11++) {
                    int i12 = i5 - i11;
                    if (!bVarA.e(i12, i10)) {
                        i7++;
                        i8 <<= 1;
                        if (this.f3982a.e(i12, i10)) {
                            i8 |= 1;
                        }
                        if (i7 == 8) {
                            bArr[i6] = (byte) i8;
                            i6++;
                            i7 = 0;
                            i8 = 0;
                        }
                    }
                }
            }
            z4 = !z4;
            i5 -= 2;
        }
        if (i6 == jVarE.h()) {
            return bArr;
        }
        throw g1.h.a();
    }

    g d() throws g1.h {
        g gVar = this.f3984c;
        if (gVar != null) {
            return gVar;
        }
        int iA = 0;
        int iA2 = 0;
        for (int i4 = 0; i4 < 6; i4++) {
            iA2 = a(i4, 8, iA2);
        }
        int iA3 = a(8, 7, a(8, 8, a(7, 8, iA2)));
        for (int i5 = 5; i5 >= 0; i5--) {
            iA3 = a(8, i5, iA3);
        }
        int iH = this.f3982a.h();
        int i6 = iH - 7;
        for (int i7 = iH - 1; i7 >= i6; i7--) {
            iA = a(8, i7, iA);
        }
        for (int i8 = iH - 8; i8 < iH; i8++) {
            iA = a(i8, 8, iA);
        }
        g gVarA = g.a(iA3, iA);
        this.f3984c = gVarA;
        if (gVarA != null) {
            return gVarA;
        }
        throw g1.h.a();
    }

    j e() throws g1.h {
        j jVar = this.f3983b;
        if (jVar != null) {
            return jVar;
        }
        int iH = this.f3982a.h();
        int i4 = (iH - 17) / 4;
        if (i4 <= 6) {
            return j.i(i4);
        }
        int i5 = iH - 11;
        int iA = 0;
        int iA2 = 0;
        for (int i6 = 5; i6 >= 0; i6--) {
            for (int i7 = iH - 9; i7 >= i5; i7--) {
                iA2 = a(i7, i6, iA2);
            }
        }
        j jVarC = j.c(iA2);
        if (jVarC != null && jVarC.e() == iH) {
            this.f3983b = jVarC;
            return jVarC;
        }
        for (int i8 = 5; i8 >= 0; i8--) {
            for (int i9 = iH - 9; i9 >= i5; i9--) {
                iA = a(i8, i9, iA);
            }
        }
        j jVarC2 = j.c(iA);
        if (jVarC2 == null || jVarC2.e() != iH) {
            throw g1.h.a();
        }
        this.f3983b = jVarC2;
        return jVarC2;
    }

    void f() {
        if (this.f3984c == null) {
            return;
        }
        c.values()[this.f3984c.c()].b(this.f3982a, this.f3982a.h());
    }

    void g(boolean z4) {
        this.f3983b = null;
        this.f3984c = null;
        this.f3985d = z4;
    }
}
