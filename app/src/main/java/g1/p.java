package g1;

public abstract class p extends RuntimeException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final boolean f3959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final StackTraceElement[] f3960c;

    static {
        f3959b = System.getProperty("surefire.test.class.path") != null;
        f3960c = new StackTraceElement[0];
    }

    p() {
    }

    p(Throwable th) {
        super(th);
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return null;
    }
}
