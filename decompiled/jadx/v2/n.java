package v2;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class n {
    public static <E> List<E> a(List<E> list) {
        e3.f.e(list, "builder");
        return ((w2.a) list).i();
    }

    public static final <T> Object[] b(T[] tArr, boolean z4) {
        e3.f.e(tArr, "<this>");
        if (z4 && e3.f.a(tArr.getClass(), Object[].class)) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, tArr.length, Object[].class);
        e3.f.d(objArrCopyOf, "copyOf(...)");
        return objArrCopyOf;
    }

    public static <E> List<E> c() {
        return new w2.a();
    }

    public static <T> List<T> d(T t4) {
        List<T> listSingletonList = Collections.singletonList(t4);
        e3.f.d(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    public static <T> T[] e(int i4, T[] tArr) {
        e3.f.e(tArr, "array");
        if (i4 < tArr.length) {
            tArr[i4] = null;
        }
        return tArr;
    }
}
