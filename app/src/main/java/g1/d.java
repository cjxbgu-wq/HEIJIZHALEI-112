package g1;

public final class d extends p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final d f3915d;

    static {
        d dVar = new d();
        f3915d = dVar;
        dVar.setStackTrace(p.f3960c);
    }

    private d() {
    }

    public static d a() {
        return p.f3959b ? new d() : f3915d;
    }
}
