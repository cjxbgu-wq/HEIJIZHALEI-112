package androidx.fragment.app;

import android.util.Log;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class l extends androidx.lifecycle.p {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final androidx.lifecycle.q.a f1563i = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f1567f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashSet<Fragment> f1564c = new HashSet<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashMap<String, l> f1565d = new HashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap<String, androidx.lifecycle.r> f1566e = new HashMap<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1568g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1569h = false;

    static class a implements androidx.lifecycle.q.a {
        a() {
        }

        @Override // androidx.lifecycle.q.a
        public <T extends androidx.lifecycle.p> T a(Class<T> cls) {
            return new l(true);
        }
    }

    l(boolean z4) {
        this.f1567f = z4;
    }

    static l g(androidx.lifecycle.r rVar) {
        return (l) new androidx.lifecycle.q(rVar, f1563i).a(l.class);
    }

    @Override // androidx.lifecycle.p
    protected void c() {
        if (j.I) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f1568g = true;
    }

    boolean d(Fragment fragment) {
        return this.f1564c.add(fragment);
    }

    void e(Fragment fragment) {
        if (j.I) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        l lVar = this.f1565d.get(fragment.f1413f);
        if (lVar != null) {
            lVar.c();
            this.f1565d.remove(fragment.f1413f);
        }
        androidx.lifecycle.r rVar = this.f1566e.get(fragment.f1413f);
        if (rVar != null) {
            rVar.a();
            this.f1566e.remove(fragment.f1413f);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        l lVar = (l) obj;
        return this.f1564c.equals(lVar.f1564c) && this.f1565d.equals(lVar.f1565d) && this.f1566e.equals(lVar.f1566e);
    }

    l f(Fragment fragment) {
        l lVar = this.f1565d.get(fragment.f1413f);
        if (lVar != null) {
            return lVar;
        }
        l lVar2 = new l(this.f1567f);
        this.f1565d.put(fragment.f1413f, lVar2);
        return lVar2;
    }

    Collection<Fragment> h() {
        return this.f1564c;
    }

    public int hashCode() {
        return (((this.f1564c.hashCode() * 31) + this.f1565d.hashCode()) * 31) + this.f1566e.hashCode();
    }

    androidx.lifecycle.r i(Fragment fragment) {
        androidx.lifecycle.r rVar = this.f1566e.get(fragment.f1413f);
        if (rVar != null) {
            return rVar;
        }
        androidx.lifecycle.r rVar2 = new androidx.lifecycle.r();
        this.f1566e.put(fragment.f1413f, rVar2);
        return rVar2;
    }

    boolean j() {
        return this.f1568g;
    }

    boolean k(Fragment fragment) {
        return this.f1564c.remove(fragment);
    }

    boolean l(Fragment fragment) {
        if (this.f1564c.contains(fragment)) {
            return this.f1567f ? this.f1568g : !this.f1569h;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator<Fragment> it = this.f1564c.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator<String> it2 = this.f1565d.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator<String> it3 = this.f1566e.keySet().iterator();
        while (it3.hasNext()) {
            sb.append(it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
