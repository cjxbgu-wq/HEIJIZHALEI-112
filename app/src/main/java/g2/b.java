package g2;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f3987b;

    private b(int i4, byte[] bArr) {
        this.f3986a = i4;
        this.f3987b = bArr;
    }

    static b[] b(byte[] bArr, j jVar, f fVar) {
        if (bArr.length != jVar.h()) {
            throw new IllegalArgumentException();
        }
        j.b bVarF = jVar.f(fVar);
        j.a[] aVarArrA = bVarF.a();
        int iA = 0;
        for (j.a aVar : aVarArrA) {
            iA += aVar.a();
        }
        b[] bVarArr = new b[iA];
        int i4 = 0;
        for (j.a aVar2 : aVarArrA) {
            int i5 = 0;
            while (i5 < aVar2.a()) {
                int iB = aVar2.b();
                bVarArr[i4] = new b(iB, new byte[bVarF.b() + iB]);
                i5++;
                i4++;
            }
        }
        int length = bVarArr[0].f3987b.length;
        int i6 = iA - 1;
        while (i6 >= 0 && bVarArr[i6].f3987b.length != length) {
            i6--;
        }
        int i7 = i6 + 1;
        int iB2 = length - bVarF.b();
        int i8 = 0;
        for (int i9 = 0; i9 < iB2; i9++) {
            int i10 = 0;
            while (i10 < i4) {
                bVarArr[i10].f3987b[i9] = bArr[i8];
                i10++;
                i8++;
            }
        }
        int i11 = i7;
        while (i11 < i4) {
            bVarArr[i11].f3987b[iB2] = bArr[i8];
            i11++;
            i8++;
        }
        int length2 = bVarArr[0].f3987b.length;
        while (iB2 < length2) {
            int i12 = 0;
            while (i12 < i4) {
                bVarArr[i12].f3987b[i12 < i7 ? iB2 : iB2 + 1] = bArr[i8];
                i12++;
                i8++;
            }
            iB2++;
        }
        return bVarArr;
    }

    byte[] a() {
        return this.f3987b;
    }

    int c() {
        return this.f3986a;
    }
}
