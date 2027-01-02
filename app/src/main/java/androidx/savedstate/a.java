package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.d;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f2108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SavedStateRegistry f2109b = new SavedStateRegistry();

    private a(b bVar) {
        this.f2108a = bVar;
    }

    public static a a(b bVar) {
        return new a(bVar);
    }

    public SavedStateRegistry b() {
        return this.f2109b;
    }

    public void c(Bundle bundle) {
        d dVarA = this.f2108a.a();
        if (dVarA.b() != d.b.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        dVarA.a(new Recreator(this.f2108a));
        this.f2109b.b(dVarA, bundle);
    }

    public void d(Bundle bundle) {
        this.f2109b.c(bundle);
    }
}
