package p1;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f5430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<b> f5431b;

    public d(a aVar) {
        this.f5430a = aVar;
        ArrayList arrayList = new ArrayList();
        this.f5431b = arrayList;
        arrayList.add(new b(aVar, new int[]{1}));
    }

    private b a(int i4) {
        if (i4 >= this.f5431b.size()) {
            List<b> list = this.f5431b;
            b bVarI = list.get(list.size() - 1);
            for (int size = this.f5431b.size(); size <= i4; size++) {
                a aVar = this.f5430a;
                bVarI = bVarI.i(new b(aVar, new int[]{1, aVar.c((size - 1) + aVar.d())}));
                this.f5431b.add(bVarI);
            }
        }
        return this.f5431b.get(i4);
    }

    public void b(int[] iArr, int i4) {
        if (i4 == 0) {
            throw new IllegalArgumentException("No error correction bytes");
        }
        int length = iArr.length - i4;
        if (length <= 0) {
            throw new IllegalArgumentException("No data bytes provided");
        }
        b bVarA = a(i4);
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        int[] iArrE = new b(this.f5430a, iArr2).j(i4, 1).b(bVarA)[1].e();
        int length2 = i4 - iArrE.length;
        for (int i5 = 0; i5 < length2; i5++) {
            iArr[length + i5] = 0;
        }
        System.arraycopy(iArrE, 0, iArr, length + length2, iArrE.length);
    }
}
