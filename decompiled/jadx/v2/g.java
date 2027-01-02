package v2;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class g {
    public static final <T> T[] a(T[] tArr, int i4) {
        e3.f.e(tArr, "reference");
        Object objNewInstance = Array.newInstance(tArr.getClass().getComponentType(), i4);
        e3.f.c(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
        return (T[]) ((Object[]) objNewInstance);
    }

    public static final void b(int i4, int i5) {
        if (i4 <= i5) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i4 + ") is greater than size (" + i5 + ").");
    }
}
