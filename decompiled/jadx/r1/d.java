package r1;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p1.c f5774a = new p1.c(p1.a.f5417m);

    private void a(byte[] bArr, int i4) throws g1.d {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i5 = 0; i5 < length; i5++) {
            iArr[i5] = bArr[i5] & 255;
        }
        try {
            this.f5774a.a(iArr, bArr.length - i4);
            for (int i6 = 0; i6 < i4; i6++) {
                bArr[i6] = (byte) iArr[i6];
            }
        } catch (p1.e unused) {
            throw g1.d.a();
        }
    }

    public n1.e b(n1.b bVar) throws g1.d {
        a aVar = new a(bVar);
        b[] bVarArrB = b.b(aVar.c(), aVar.b());
        int iC = 0;
        for (b bVar2 : bVarArrB) {
            iC += bVar2.c();
        }
        byte[] bArr = new byte[iC];
        int length = bVarArrB.length;
        for (int i4 = 0; i4 < length; i4++) {
            b bVar3 = bVarArrB[i4];
            byte[] bArrA = bVar3.a();
            int iC2 = bVar3.c();
            a(bArrA, iC2);
            for (int i5 = 0; i5 < iC2; i5++) {
                bArr[(i5 * length) + i4] = bArrA[i5];
            }
        }
        return c.a(bArr);
    }
}
