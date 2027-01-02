package m3;

import java.text.Normalizer;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class k {
    public static final String a(String str) {
        e3.f.e(str, "string");
        String strNormalize = Normalizer.normalize(str, Normalizer.Form.NFC);
        e3.f.d(strNormalize, "normalize(...)");
        return strNormalize;
    }
}
