package g2;

import java.util.Map;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p1.c f3999a = new p1.c(p1.a.f5416l);

    private void a(byte[] bArr, int i4) throws g1.d {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i5 = 0; i5 < length; i5++) {
            iArr[i5] = bArr[i5] & 255;
        }
        try {
            this.f3999a.a(iArr, bArr.length - i4);
            for (int i6 = 0; i6 < i4; i6++) {
                bArr[i6] = (byte) iArr[i6];
            }
        } catch (p1.e unused) {
            throw g1.d.a();
        }
    }

    private n1.e b(a aVar, Map<g1.e, ?> map) throws g1.h, g1.d {
        j jVarE = aVar.e();
        f fVarD = aVar.d().d();
        b[] bVarArrB = b.b(aVar.c(), jVarE, fVarD);
        int iC = 0;
        for (b bVar : bVarArrB) {
            iC += bVar.c();
        }
        byte[] bArr = new byte[iC];
        int i4 = 0;
        for (b bVar2 : bVarArrB) {
            byte[] bArrA = bVar2.a();
            int iC2 = bVar2.c();
            a(bArrA, iC2);
            int i5 = 0;
            while (i5 < iC2) {
                bArr[i4] = bArrA[i5];
                i5++;
                i4++;
            }
        }
        return d.a(bArr, jVarE, fVarD, map);
    }

    public n1.e c(n1.b bVar, Map<g1.e, ?> map) throws g1.h, g1.d {
        g1.d e4;
        a aVar = new a(bVar);
        g1.h hVar = null;
        try {
            return b(aVar, map);
        } catch (g1.d e5) {
            e4 = e5;
            try {
                aVar.f();
                aVar.g(true);
                aVar.e();
                aVar.d();
                aVar.b();
                n1.e eVarB = b(aVar, map);
                eVarB.m(new i(true));
                return eVarB;
            } catch (g1.d | g1.h unused) {
                if (hVar != null) {
                    throw hVar;
                }
                throw e4;
            }
        } catch (g1.h e6) {
            e4 = null;
            hVar = e6;
            aVar.f();
            aVar.g(true);
            aVar.e();
            aVar.d();
            aVar.b();
            n1.e eVarB2 = b(aVar, map);
            eVarB2.m(new i(true));
            return eVarB2;
        }
    }
}
