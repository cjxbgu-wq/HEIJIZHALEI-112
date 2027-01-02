package w1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class q extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final y[] f6393b = new y[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y[] f6394a;

    /* JADX WARN: Code duplicated, block: B:17:0x0043  */
    /* JADX WARN: Code duplicated, block: B:20:0x0053  */
    public q(Map<g1.e, ?> map) {
        y tVar;
        Collection collection = map == null ? null : (Collection) map.get(g1.e.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(g1.a.EAN_13)) {
                tVar = new i();
            } else if (collection.contains(g1.a.UPC_A)) {
                tVar = new t();
            } else {
                if (collection.contains(g1.a.EAN_8)) {
                    arrayList.add(new k());
                }
                if (collection.contains(g1.a.UPC_E)) {
                    arrayList.add(new a0());
                }
            }
            arrayList.add(tVar);
            if (collection.contains(g1.a.EAN_8)) {
                arrayList.add(new k());
            }
            if (collection.contains(g1.a.UPC_E)) {
                arrayList.add(new a0());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new i());
            arrayList.add(new k());
            arrayList.add(new a0());
        }
        this.f6394a = (y[]) arrayList.toArray(f6393b);
    }

    @Override // w1.r, g1.o
    public void c() {
        for (y yVar : this.f6394a) {
            yVar.c();
        }
    }

    @Override // w1.r
    public g1.q d(int i4, n1.a aVar, Map<g1.e, ?> map) throws g1.m {
        int[] iArrQ = y.q(aVar);
        for (y yVar : this.f6394a) {
            try {
                g1.q qVarN = yVar.n(i4, aVar, iArrQ, map);
                boolean z4 = qVarN.b() == g1.a.EAN_13 && qVarN.f().charAt(0) == '0';
                Collection collection = map == null ? null : (Collection) map.get(g1.e.POSSIBLE_FORMATS);
                boolean z5 = collection == null || collection.contains(g1.a.UPC_A);
                if (!z4 || !z5) {
                    return qVarN;
                }
                g1.q qVar = new g1.q(qVarN.f().substring(1), qVarN.c(), qVarN.e(), g1.a.UPC_A);
                qVar.g(qVarN.d());
                return qVar;
            } catch (g1.p unused) {
            }
        }
        throw g1.m.a();
    }
}
