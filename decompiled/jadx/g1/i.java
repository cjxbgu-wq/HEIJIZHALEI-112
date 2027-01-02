package g1;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class i extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j f3946c;

    public i(j jVar) {
        super(jVar.d(), jVar.a());
        this.f3946c = jVar;
    }

    @Override // g1.j
    public byte[] b() {
        byte[] bArrB = this.f3946c.b();
        int iD = d() * a();
        byte[] bArr = new byte[iD];
        for (int i4 = 0; i4 < iD; i4++) {
            bArr[i4] = (byte) (255 - (bArrB[i4] & 255));
        }
        return bArr;
    }

    @Override // g1.j
    public byte[] c(int i4, byte[] bArr) {
        byte[] bArrC = this.f3946c.c(i4, bArr);
        int iD = d();
        for (int i5 = 0; i5 < iD; i5++) {
            bArrC[i5] = (byte) (255 - (bArrC[i5] & 255));
        }
        return bArrC;
    }

    @Override // g1.j
    public j e() {
        return this.f3946c;
    }

    @Override // g1.j
    public boolean f() {
        return this.f3946c.f();
    }

    @Override // g1.j
    public j g() {
        return new i(this.f3946c.g());
    }
}
