package h1;

import g1.e;
import g1.h;
import g1.m;
import g1.o;
import g1.q;
import g1.r;
import g1.s;
import g1.t;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class b implements o {
    @Override // g1.o
    public q a(g1.c cVar, Map<e, ?> map) throws m, h {
        s[] sVarArrB;
        s[] sVarArrB2;
        h hVar;
        t tVar;
        j1.a aVar = new j1.a(cVar.a());
        n1.e eVarC = null;
        try {
            a aVarA = aVar.a(false);
            sVarArrB = aVarA.b();
            try {
                sVarArrB2 = sVarArrB;
                hVar = null;
                eVarC = new i1.a().c(aVarA);
                e = null;
            } catch (h e4) {
                e = e4;
                sVarArrB2 = sVarArrB;
                hVar = e;
                e = null;
            } catch (m e5) {
                e = e5;
                sVarArrB2 = sVarArrB;
                hVar = null;
            }
        } catch (h e6) {
            e = e6;
            sVarArrB = null;
        } catch (m e7) {
            e = e7;
            sVarArrB = null;
        }
        if (eVarC == null) {
            try {
                a aVarA2 = aVar.a(true);
                sVarArrB2 = aVarA2.b();
                eVarC = new i1.a().c(aVarA2);
            } catch (h | m e8) {
                if (e != null) {
                    throw e;
                }
                if (hVar != null) {
                    throw hVar;
                }
                throw e8;
            }
        }
        s[] sVarArr = sVarArrB2;
        if (map != null && (tVar = (t) map.get(e.NEED_RESULT_POINT_CALLBACK)) != null) {
            for (s sVar : sVarArr) {
                tVar.a(sVar);
            }
        }
        q qVar = new q(eVarC.h(), eVarC.e(), eVarC.c(), sVarArr, g1.a.AZTEC, System.currentTimeMillis());
        List<byte[]> listA = eVarC.a();
        if (listA != null) {
            qVar.h(r.BYTE_SEGMENTS, listA);
        }
        String strB = eVarC.b();
        if (strB != null) {
            qVar.h(r.ERROR_CORRECTION_LEVEL, strB);
        }
        return qVar;
    }

    @Override // g1.o
    public q b(g1.c cVar) {
        return a(cVar, null);
    }

    @Override // g1.o
    public void c() {
    }
}
