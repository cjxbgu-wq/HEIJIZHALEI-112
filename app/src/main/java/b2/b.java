package b2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Integer, Integer> f2256a = new HashMap();

    b() {
    }

    int[] a() {
        ArrayList arrayList = new ArrayList();
        int iIntValue = -1;
        for (Map.Entry<Integer, Integer> entry : this.f2256a.entrySet()) {
            if (entry.getValue().intValue() > iIntValue) {
                iIntValue = entry.getValue().intValue();
                arrayList.clear();
            } else if (entry.getValue().intValue() == iIntValue) {
            }
            arrayList.add(entry.getKey());
        }
        return a2.a.b(arrayList);
    }

    void b(int i4) {
        Integer num = this.f2256a.get(Integer.valueOf(i4));
        if (num == null) {
            num = 0;
        }
        this.f2256a.put(Integer.valueOf(i4), Integer.valueOf(num.intValue() + 1));
    }
}
