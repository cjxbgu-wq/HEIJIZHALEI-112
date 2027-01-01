package r1;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f5759b;

    private b(int i4, byte[] bArr) {
        this.f5758a = i4;
        this.f5759b = bArr;
    }

    static b[] b(byte[] bArr, e eVar) {
        e.c cVarD = eVar.d();
        e.b[] bVarArrA = cVarD.a();
        int iA = 0;
        for (e.b bVar : bVarArrA) {
            iA += bVar.a();
        }
        b[] bVarArr = new b[iA];
        int i4 = 0;
        for (e.b bVar2 : bVarArrA) {
            int i5 = 0;
            while (i5 < bVar2.a()) {
                int iB = bVar2.b();
                bVarArr[i4] = new b(iB, new byte[cVarD.b() + iB]);
                i5++;
                i4++;
            }
        }
        int length = bVarArr[0].f5759b.length - cVarD.b();
        int i6 = length - 1;
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            int i9 = 0;
            while (i9 < i4) {
                bVarArr[i9].f5759b[i8] = bArr[i7];
                i9++;
                i7++;
            }
        }
        boolean z4 = eVar.i() == 24;
        int i10 = z4 ? 8 : i4;
        int i11 = 0;
        while (i11 < i10) {
            bVarArr[i11].f5759b[i6] = bArr[i7];
            i11++;
            i7++;
        }
        int length2 = bVarArr[0].f5759b.length;
        while (length < length2) {
            int i12 = 0;
            while (i12 < i4) {
                int i13 = z4 ? (i12 + 8) % i4 : i12;
                bVarArr[i13].f5759b[(!z4 || i13 <= 7) ? length : length - 1] = bArr[i7];
                i12++;
                i7++;
            }
            length++;
        }
        if (i7 == bArr.length) {
            return bVarArr;
        }
        throw new IllegalArgumentException();
    }

    byte[] a() {
        return this.f5759b;
    }

    int c() {
        return this.f5758a;
    }
}
