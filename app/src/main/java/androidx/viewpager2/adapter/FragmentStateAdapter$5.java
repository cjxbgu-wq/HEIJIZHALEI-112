package androidx.viewpager2.adapter;

import android.os.Handler;
import androidx.lifecycle.d;
import androidx.lifecycle.e;
import androidx.lifecycle.g;

class FragmentStateAdapter$5 implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Handler f2122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Runnable f2123b;

    @Override // androidx.lifecycle.e
    public void d(g gVar, pkg_d.a aVar) {
        if (aVar == pkg_d.a.ON_DESTROY) {
            this.f2122a.removeCallbacks(this.f2123b);
            gVar.a().c(this);
        }
    }
}
