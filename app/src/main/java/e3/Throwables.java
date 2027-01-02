package e3;

/**
 * Kotlin code throws any Throwable without declaring checked exceptions at the JVM
 * level. When that code is expressed in Java, checked exceptions need a bridge so
 * overriding methods can keep the signatures of the decompiled interfaces.
 */
public final class Throwables {
    private Throwables() {
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void throwUnchecked(Throwable th) throws T {
        throw (T) th;
    }

    public static RuntimeException sneaky(Throwable th) {
        Throwables.<RuntimeException>throwUnchecked(th);
        return null;
    }
}
