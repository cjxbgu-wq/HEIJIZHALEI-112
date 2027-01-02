package m3;

import java.text.Normalizer;

public final class k {
    public static final String a(String str) {
        e3.f.e(str, "string");
        String strNormalize = Normalizer.normalize(str, Normalizer.Form.NFC);
        e3.f.d(strNormalize, "normalize(...)");
        return strNormalize;
    }
}
