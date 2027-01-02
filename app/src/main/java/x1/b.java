package x1;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6477b;

    public b(int i4, int i5) {
        this.f6476a = i4;
        this.f6477b = i5;
    }

    public final int a() {
        return this.f6477b;
    }

    public final int b() {
        return this.f6476a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f6476a == bVar.f6476a && this.f6477b == bVar.f6477b;
    }

    public final int hashCode() {
        return this.f6476a ^ this.f6477b;
    }

    public final String toString() {
        return this.f6476a + "(" + this.f6477b + ')';
    }
}
