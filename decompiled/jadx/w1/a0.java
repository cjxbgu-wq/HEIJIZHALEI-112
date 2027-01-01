package w1;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class a0 extends y {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int[] f6355j = {1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final int[][] f6356k = {new int[]{56, 52, 50, 49, 44, 38, 35, 42, 41, 37}, new int[]{7, 11, 13, 14, 19, 25, 28, 21, 22, 26}};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int[] f6357i = new int[4];

    public static String t(String str) {
        char[] cArr = new char[6];
        str.getChars(1, 7, cArr, 0);
        StringBuilder sb = new StringBuilder(12);
        sb.append(str.charAt(0));
        char c5 = cArr[5];
        switch (c5) {
            case '0':
            case '1':
            case '2':
                sb.append(cArr, 0, 2);
                sb.append(c5);
                sb.append("0000");
                sb.append(cArr, 2, 3);
                break;
            case '3':
                sb.append(cArr, 0, 3);
                sb.append("00000");
                sb.append(cArr, 3, 2);
                break;
            case '4':
                sb.append(cArr, 0, 4);
                sb.append("00000");
                sb.append(cArr[4]);
                break;
            default:
                sb.append(cArr, 0, 5);
                sb.append("0000");
                sb.append(c5);
                break;
        }
        if (str.length() >= 8) {
            sb.append(str.charAt(7));
        }
        return sb.toString();
    }

    private static void u(StringBuilder sb, int i4) throws g1.m {
        for (int i5 = 0; i5 <= 1; i5++) {
            for (int i6 = 0; i6 < 10; i6++) {
                if (i4 == f6356k[i5][i6]) {
                    sb.insert(0, (char) (i5 + 48));
                    sb.append((char) (i6 + 48));
                    return;
                }
            }
        }
        throw g1.m.a();
    }

    @Override // w1.y
    protected boolean i(String str) {
        return super.i(t(str));
    }

    @Override // w1.y
    protected int[] l(n1.a aVar, int i4) {
        return y.o(aVar, i4, true, f6355j);
    }

    @Override // w1.y
    protected int m(n1.a aVar, int[] iArr, StringBuilder sb) throws g1.m {
        int[] iArr2 = this.f6357i;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iL = aVar.l();
        int i4 = iArr[1];
        int i5 = 0;
        for (int i6 = 0; i6 < 6 && i4 < iL; i6++) {
            int iK = y.k(aVar, iArr2, i4, y.f6410h);
            sb.append((char) ((iK % 10) + 48));
            for (int i7 : iArr2) {
                i4 += i7;
            }
            if (iK >= 10) {
                i5 |= 1 << (5 - i6);
            }
        }
        u(sb, i5);
        return i4;
    }

    @Override // w1.y
    g1.a r() {
        return g1.a.UPC_E;
    }
}
