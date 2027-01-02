package e3;

import java.io.Serializable;

public abstract class g<R> implements e<R>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3626b;

    public g(int i4) {
        this.f3626b = i4;
    }

    public String toString() {
        String strA = l.a(this);
        f.d(strA, "renderLambdaToString(...)");
        return strA;
    }
}
