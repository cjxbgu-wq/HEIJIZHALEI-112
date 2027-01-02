package t2;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class d extends s2.b.d implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected List<String> f5955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected List<String> f5956c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected p f5958e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<q> f5957d = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f5959f = false;

    d() {
    }

    private m N() {
        List<String> listSynchronizedList;
        boolean z4 = !this.f5959f && this.f5958e.f5989f;
        if (z4) {
            this.f5956c = this.f5955b;
        }
        m mVar = new m();
        List<String> list = this.f5955b;
        if (list == null || list != this.f5956c || w.g(list)) {
            mVar.f5980a = this.f5955b;
            listSynchronizedList = this.f5956c;
        } else {
            listSynchronizedList = Collections.synchronizedList(this.f5955b);
            mVar.f5980a = listSynchronizedList;
        }
        mVar.f5981b = listSynchronizedList;
        try {
            try {
                this.f5958e.P(new t(this.f5957d, mVar));
                close();
                mVar.f5980a = this.f5955b;
                mVar.f5981b = z4 ? null : this.f5956c;
                return mVar;
            } catch (IOException e4) {
                if (e4 instanceof r) {
                    m mVar2 = m.f5979e;
                    close();
                    mVar.f5980a = this.f5955b;
                    mVar.f5981b = z4 ? null : this.f5956c;
                    return mVar2;
                }
                w.c(e4);
                m mVar3 = m.f5978d;
                close();
                mVar.f5980a = this.f5955b;
                mVar.f5981b = z4 ? null : this.f5956c;
                return mVar3;
            }
        } catch (Throwable th) {
            close();
            mVar.f5980a = this.f5955b;
            mVar.f5981b = z4 ? null : this.f5956c;
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(Executor executor, s2.b.f fVar) {
        N().e(executor, fVar);
    }

    @Override // s2.b.d
    public void I(final Executor executor, final s2.b.f fVar) {
        this.f5958e.f5988e.execute(new Runnable() { // from class: t2.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f5952b.O(executor, fVar);
            }
        });
    }

    @Override // s2.b.d
    public s2.b.d K(List<String> list) {
        this.f5955b = list;
        this.f5956c = null;
        this.f5959f = false;
        return this;
    }

    public s2.b.d M(String... strArr) {
        if (strArr != null && strArr.length > 0) {
            this.f5957d.add(new b(strArr));
        }
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Iterator<q> it = this.f5957d.iterator();
        while (it.hasNext()) {
            it.next().close();
        }
    }

    @Override // s2.b.d
    public s2.b.e i() {
        return N();
    }
}
