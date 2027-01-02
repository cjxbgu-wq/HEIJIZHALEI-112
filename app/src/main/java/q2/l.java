package q2;

import android.graphics.Rect;
import android.util.Log;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class l extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f5611b = "l";

    @Override // q2.q
    protected float c(p2.q qVar, p2.q qVar2) {
        if (qVar.f5467b <= 0 || qVar.f5468c <= 0) {
            return 0.0f;
        }
        p2.q qVarC = qVar.c(qVar2);
        float fPow = (qVarC.f5467b * 1.0f) / qVar.f5467b;
        if (fPow > 1.0f) {
            fPow = (float) Math.pow(1.0f / fPow, 1.1d);
        }
        float f4 = ((qVarC.f5467b * 1.0f) / qVar2.f5467b) + ((qVarC.f5468c * 1.0f) / qVar2.f5468c);
        return fPow * ((1.0f / f4) / f4);
    }

    @Override // q2.q
    public Rect d(p2.q qVar, p2.q qVar2) {
        p2.q qVarC = qVar.c(qVar2);
        Log.i(f5611b, "Preview: " + qVar + "; Scaled: " + qVarC + "; Want: " + qVar2);
        int i4 = (qVarC.f5467b - qVar2.f5467b) / 2;
        int i5 = (qVarC.f5468c - qVar2.f5468c) / 2;
        return new Rect(-i4, -i5, qVarC.f5467b - i4, qVarC.f5468c - i5);
    }
}
