package q3;

public final class l implements pkg_n.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f5736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f5737b;

    public l(i iVar) {
        e3.f.e(iVar, "connection");
        this.f5736a = iVar;
        this.f5737b = true;
    }

    @Override // q3.n.b
    public /* bridge */ /* synthetic */ pkg_n.b a() {
        return (pkg_n.b) j();
    }

    @Override // q3.n.b
    public boolean b() {
        return this.f5737b;
    }

    @Override // q3.n.b, r3.d.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Void cancel() {
        throw new IllegalStateException("unexpected cancel".toString());
    }

    @Override // q3.n.b
    public /* bridge */ /* synthetic */ pkg_n.a d() {
        return (pkg_n.a) g();
    }

    @Override // q3.n.b
    public /* bridge */ /* synthetic */ pkg_n.a e() {
        return (pkg_n.a) h();
    }

    @Override // q3.n.b
    public i f() {
        return this.f5736a;
    }

    public Void g() {
        throw new IllegalStateException("already connected".toString());
    }

    public Void h() {
        throw new IllegalStateException("already connected".toString());
    }

    public final i i() {
        return this.f5736a;
    }

    public Void j() {
        throw new IllegalStateException("unexpected retry".toString());
    }
}
