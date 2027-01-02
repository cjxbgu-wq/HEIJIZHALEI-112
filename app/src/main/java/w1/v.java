package w1;

import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f6398a = new int[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StringBuilder f6399b = new StringBuilder();

    v() {
    }

    private int a(n1.a aVar, int[] iArr, StringBuilder sb) throws g1.m {
        int[] iArr2 = this.f6398a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iL = aVar.l();
        int iK = iArr[1];
        int i4 = 0;
        for (int i5 = 0; i5 < 2 && iK < iL; i5++) {
            int iK2 = y.k(aVar, iArr2, iK, y.f6410h);
            sb.append((char) ((iK2 % 10) + 48));
            for (int i6 : iArr2) {
                iK += i6;
            }
            if (iK2 >= 10) {
                i4 |= 1 << (1 - i5);
            }
            if (i5 != 1) {
                iK = aVar.k(aVar.j(iK));
            }
        }
        if (sb.length() != 2) {
            throw g1.m.a();
        }
        if (Integer.parseInt(sb.toString()) % 4 == i4) {
            return iK;
        }
        throw g1.m.a();
    }

    private static Map<g1.r, Object> c(String str) {
        if (str.length() != 2) {
            return null;
        }
        EnumMap enumMap = new EnumMap(g1.r.class);
        enumMap.put(g1.r.ISSUE_NUMBER, Integer.valueOf(str));
        return enumMap;
    }

    g1.q b(int i4, n1.a aVar, int[] iArr) throws g1.m {
        StringBuilder sb = this.f6399b;
        sb.setLength(0);
        int iA = a(aVar, iArr, sb);
        String string = sb.toString();
        Map<g1.r, Object> mapC = c(string);
        float f4 = i4;
        g1.q qVar = new g1.q(string, null, new g1.s[]{new g1.s((iArr[0] + iArr[1]) / 2.0f, f4), new g1.s(iA, f4)}, g1.a.UPC_EAN_EXTENSION);
        if (mapC != null) {
            qVar.g(mapC);
        }
        return qVar;
    }
}
