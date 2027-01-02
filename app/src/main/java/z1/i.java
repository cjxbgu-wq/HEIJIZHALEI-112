package z1;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
abstract class i extends h {
    i(n1.a aVar) {
        super(aVar);
    }

    protected abstract void h(StringBuilder sb, int i4);

    protected abstract int i(int i4);

    final void j(StringBuilder sb, int i4, int i5) {
        int iF = b().f(i4, i5);
        h(sb, iF);
        int i6 = i(iF);
        int i7 = 100000;
        for (int i8 = 0; i8 < 5; i8++) {
            if (i6 / i7 == 0) {
                sb.append('0');
            }
            i7 /= 10;
        }
        sb.append(i6);
    }
}
