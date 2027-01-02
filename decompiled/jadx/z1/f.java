package z1;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
abstract class f extends i {
    f(n1.a aVar) {
        super(aVar);
    }

    @Override // z1.j
    public String d() throws g1.m {
        if (c().l() != 60) {
            throw g1.m.a();
        }
        StringBuilder sb = new StringBuilder();
        f(sb, 5);
        j(sb, 45, 15);
        return sb.toString();
    }
}
