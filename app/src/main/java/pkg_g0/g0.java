package pkg_g0;

import android.view.View;
import android.view.WindowId;

class g0 implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WindowId f3828a;

    g0(View view) {
        this.f3828a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof g0) && ((g0) obj).f3828a.equals(this.f3828a);
    }

    public int hashCode() {
        return this.f3828a.hashCode();
    }
}
