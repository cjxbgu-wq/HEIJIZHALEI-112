package z1;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
abstract class h extends j {
    h(n1.a aVar) {
        super(aVar);
    }

    private static void e(StringBuilder sb, int i4) {
        int i5 = 0;
        for (int i6 = 0; i6 < 13; i6++) {
            int iCharAt = sb.charAt(i6 + i4) - '0';
            if ((i6 & 1) == 0) {
                iCharAt *= 3;
            }
            i5 += iCharAt;
        }
        int i7 = 10 - (i5 % 10);
        sb.append(i7 != 10 ? i7 : 0);
    }

    final void f(StringBuilder sb, int i4) {
        sb.append("(01)");
        int length = sb.length();
        sb.append('9');
        g(sb, i4, length);
    }

    final void g(StringBuilder sb, int i4, int i5) {
        for (int i6 = 0; i6 < 4; i6++) {
            int iF = b().f((i6 * 10) + i4, 10);
            if (iF / 100 == 0) {
                sb.append('0');
            }
            if (iF / 10 == 0) {
                sb.append('0');
            }
            sb.append(iF);
        }
        e(sb, i5);
    }
}
