package l1;

import android.content.Intent;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f4496a = Pattern.compile(",");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Set<g1.a> f4497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Set<g1.a> f4498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set<g1.a> f4499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Set<g1.a> f4500e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Set<g1.a> f4501f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final Set<g1.a> f4502g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final Set<g1.a> f4503h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Map<String, Set<g1.a>> f4504i;

    static {
        EnumSet enumSetOf = EnumSet.of(g1.a.QR_CODE);
        f4500e = enumSetOf;
        EnumSet enumSetOf2 = EnumSet.of(g1.a.DATA_MATRIX);
        f4501f = enumSetOf2;
        EnumSet enumSetOf3 = EnumSet.of(g1.a.AZTEC);
        f4502g = enumSetOf3;
        EnumSet enumSetOf4 = EnumSet.of(g1.a.PDF_417);
        f4503h = enumSetOf4;
        EnumSet enumSetOf5 = EnumSet.of(g1.a.UPC_A, g1.a.UPC_E, g1.a.EAN_13, g1.a.EAN_8, g1.a.RSS_14, g1.a.RSS_EXPANDED);
        f4497b = enumSetOf5;
        EnumSet enumSetOf6 = EnumSet.of(g1.a.CODE_39, g1.a.CODE_93, g1.a.CODE_128, g1.a.ITF, g1.a.CODABAR);
        f4498c = enumSetOf6;
        EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) enumSetOf5);
        f4499d = enumSetCopyOf;
        enumSetCopyOf.addAll(enumSetOf6);
        HashMap map = new HashMap();
        f4504i = map;
        map.put("ONE_D_MODE", enumSetCopyOf);
        map.put("PRODUCT_MODE", enumSetOf5);
        map.put("QR_CODE_MODE", enumSetOf);
        map.put("DATA_MATRIX_MODE", enumSetOf2);
        map.put("AZTEC_MODE", enumSetOf3);
        map.put("PDF417_MODE", enumSetOf4);
    }

    public static Set<g1.a> a(Intent intent) {
        String stringExtra = intent.getStringExtra("SCAN_FORMATS");
        return b(stringExtra != null ? Arrays.asList(f4496a.split(stringExtra)) : null, intent.getStringExtra("SCAN_MODE"));
    }

    private static Set<g1.a> b(Iterable<String> iterable, String str) {
        if (iterable != null) {
            EnumSet enumSetNoneOf = EnumSet.noneOf(g1.a.class);
            try {
                Iterator<String> it = iterable.iterator();
                while (it.hasNext()) {
                    enumSetNoneOf.add(g1.a.valueOf(it.next()));
                }
                return enumSetNoneOf;
            } catch (IllegalArgumentException unused) {
            }
        }
        if (str != null) {
            return f4504i.get(str);
        }
        return null;
    }
}
