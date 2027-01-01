package g3;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class l extends k {
    public static int b(int i4, int i5) {
        return i4 < i5 ? i5 : i4;
    }

    public static int c(int i4, int i5) {
        return i4 > i5 ? i5 : i4;
    }

    public static int d(int i4, int i5, int i6) {
        if (i5 <= i6) {
            if (i4 < i5) {
                return i5;
            }
            return i4 > i6 ? i6 : i4;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i6 + " is less than minimum " + i5 + '.');
    }

    public static long e(long j4, long j5, long j6) {
        if (j5 <= j6) {
            if (j4 < j5) {
                return j5;
            }
            return j4 > j6 ? j6 : j4;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j6 + " is less than minimum " + j5 + '.');
    }

    public static d f(int i4, int i5) {
        return d.f4044e.a(i4, i5, -1);
    }

    public static d g(d dVar, int i4) {
        e3.f.e(dVar, "<this>");
        k.a(i4 > 0, Integer.valueOf(i4));
        d.a aVar = d.f4044e;
        int iA = dVar.a();
        int iB = dVar.b();
        if (dVar.c() <= 0) {
            i4 = -i4;
        }
        return aVar.a(iA, iB, i4);
    }

    public static f h(int i4, int i5) {
        return i5 <= Integer.MIN_VALUE ? f.f4052f.a() : new f(i4, i5 - 1);
    }
}
