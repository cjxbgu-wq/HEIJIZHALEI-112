package q3;

public final class e implements pkg_n.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final pkg_n.a f5664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f5665b;

    public e(Throwable th) {
        e3.f.e(th, "e");
        this.f5664a = new pkg_n.a(this, null, th, 2, null);
    }

    @Override // q3.n.b
    public /* bridge */ /* synthetic */ pkg_n.b a() {
        return (pkg_n.b) i();
    }

    @Override // q3.n.b
    public boolean b() {
        return this.f5665b;
    }

    @Override // q3.n.b, r3.d.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Void cancel() {
        throw new IllegalStateException("unexpected cancel".toString());
    }

    @Override // q3.n.b
    public pkg_n.a d() {
        return this.f5664a;
    }

    @Override // q3.n.b
    public pkg_n.a e() {
        return this.f5664a;
    }

    @Override // q3.n.b
    public /* bridge */ /* synthetic */ i f() {
        return (i) h();
    }

    public final pkg_n.a g() {
        return this.f5664a;
    }

    public Void h() {
        throw new IllegalStateException("unexpected call".toString());
    }

    public Void i() {
        throw new IllegalStateException("unexpected retry".toString());
    }
}
