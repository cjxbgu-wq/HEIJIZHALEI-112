package p2;

import android.graphics.Bitmap;
import g1.v;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class b {
    public Bitmap a(n1.b bVar) {
        int iL = bVar.l();
        int iH = bVar.h();
        int[] iArr = new int[iL * iH];
        for (int i4 = 0; i4 < iH; i4++) {
            int i5 = i4 * iL;
            for (int i6 = 0; i6 < iL; i6++) {
                iArr[i5 + i6] = bVar.e(i6, i4) ? -16777216 : -1;
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iL, iH, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.setPixels(iArr, 0, iL, 0, 0, iL, iH);
        return bitmapCreateBitmap;
    }

    public n1.b b(String str, g1.a aVar, int i4, int i5, Map<g1.g, ?> map) throws v {
        try {
            return new g1.l().a(str, aVar, i4, i5, map);
        } catch (v e4) {
            throw e4;
        } catch (Exception e5) {
            throw new v(e5);
        }
    }

    public Bitmap c(String str, g1.a aVar, int i4, int i5, Map<g1.g, ?> map) {
        return a(b(str, aVar, i4, i5, map));
    }
}
