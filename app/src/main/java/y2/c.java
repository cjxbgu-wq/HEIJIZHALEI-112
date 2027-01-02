package y2;

import e3.f;
import java.io.Serializable;
import java.lang.Enum;
import v2.j;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class c<T extends Enum<T>> extends v2.b<T> implements a<T>, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final T[] f6607c;

    public c(T[] tArr) {
        f.e(tArr, "entries");
        this.f6607c = tArr;
    }

    @Override // v2.a
    public int a() {
        return this.f6607c.length;
    }

    public boolean b(T t4) {
        f.e(t4, "element");
        return ((Enum) j.r(this.f6607c, t4.ordinal())) == t4;
    }

    @Override // v2.b, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public T get(int i4) {
        v2.b.f6281b.b(i4, this.f6607c.length);
        return this.f6607c[i4];
    }

    @Override // v2.a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Enum) {
            return b((Enum) obj);
        }
        return false;
    }

    public int d(T t4) {
        f.e(t4, "element");
        int iOrdinal = t4.ordinal();
        if (((Enum) j.r(this.f6607c, iOrdinal)) == t4) {
            return iOrdinal;
        }
        return -1;
    }

    public int e(T t4) {
        f.e(t4, "element");
        return indexOf(t4);
    }

    @Override // v2.b, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Enum) {
            return d((Enum) obj);
        }
        return -1;
    }

    @Override // v2.b, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return e((Enum) obj);
        }
        return -1;
    }
}
