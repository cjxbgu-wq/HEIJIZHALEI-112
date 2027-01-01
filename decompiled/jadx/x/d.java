package x;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class d<F, S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f6461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S f6462b;

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return c.a(dVar.f6461a, this.f6461a) && c.a(dVar.f6462b, this.f6462b);
    }

    public int hashCode() {
        F f4 = this.f6461a;
        int iHashCode = f4 == null ? 0 : f4.hashCode();
        S s4 = this.f6462b;
        return iHashCode ^ (s4 != null ? s4.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + String.valueOf(this.f6461a) + " " + String.valueOf(this.f6462b) + "}";
    }
}
