package q2;

import android.graphics.Rect;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class o extends q {
    private static float e(float f4) {
        return f4 < 1.0f ? 1.0f / f4 : f4;
    }

    @Override // q2.q
    protected float c(p2.q qVar, p2.q qVar2) {
        int i4 = qVar.f5467b;
        if (i4 <= 0 || qVar.f5468c <= 0) {
            return 0.0f;
        }
        float fE = (1.0f / e((i4 * 1.0f) / qVar2.f5467b)) / e((qVar.f5468c * 1.0f) / qVar2.f5468c);
        float fE2 = e(((qVar.f5467b * 1.0f) / qVar.f5468c) / ((qVar2.f5467b * 1.0f) / qVar2.f5468c));
        return fE * (((1.0f / fE2) / fE2) / fE2);
    }

    @Override // q2.q
    public Rect d(p2.q qVar, p2.q qVar2) {
        return new Rect(0, 0, qVar2.f5467b, qVar2.f5468c);
    }
}
