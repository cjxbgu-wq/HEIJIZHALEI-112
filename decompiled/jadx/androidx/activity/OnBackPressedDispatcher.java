package androidx.activity;

import androidx.lifecycle.d;
import androidx.lifecycle.e;
import androidx.lifecycle.g;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class OnBackPressedDispatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayDeque<b> f327b = new ArrayDeque<>();

    private class LifecycleOnBackPressedCancellable implements e, androidx.activity.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f328a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b f329b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private androidx.activity.a f330c;

        LifecycleOnBackPressedCancellable(d dVar, b bVar) {
            this.f328a = dVar;
            this.f329b = bVar;
            dVar.a(this);
        }

        @Override // androidx.activity.a
        public void cancel() {
            this.f328a.c(this);
            this.f329b.e(this);
            androidx.activity.a aVar = this.f330c;
            if (aVar != null) {
                aVar.cancel();
                this.f330c = null;
            }
        }

        @Override // androidx.lifecycle.e
        public void d(g gVar, d.a aVar) {
            if (aVar == d.a.ON_START) {
                this.f330c = OnBackPressedDispatcher.this.b(this.f329b);
                return;
            }
            if (aVar != d.a.ON_STOP) {
                if (aVar == d.a.ON_DESTROY) {
                    cancel();
                }
            } else {
                androidx.activity.a aVar2 = this.f330c;
                if (aVar2 != null) {
                    aVar2.cancel();
                }
            }
        }
    }

    private class a implements androidx.activity.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f332a;

        a(b bVar) {
            this.f332a = bVar;
        }

        @Override // androidx.activity.a
        public void cancel() {
            OnBackPressedDispatcher.this.f327b.remove(this.f332a);
            this.f332a.e(this);
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this.f326a = runnable;
    }

    public void a(g gVar, b bVar) {
        d dVarA = gVar.a();
        if (dVarA.b() == d.b.DESTROYED) {
            return;
        }
        bVar.a(new LifecycleOnBackPressedCancellable(dVarA, bVar));
    }

    androidx.activity.a b(b bVar) {
        this.f327b.add(bVar);
        a aVar = new a(bVar);
        bVar.a(aVar);
        return aVar;
    }

    public void c() {
        Iterator<b> itDescendingIterator = this.f327b.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            b next = itDescendingIterator.next();
            if (next.c()) {
                next.b();
                return;
            }
        }
        Runnable runnable = this.f326a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
