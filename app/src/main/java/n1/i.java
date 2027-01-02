package n1;

import g1.m;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static i f5310a = new f();

    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    /* JADX WARN: Code duplicated, block: B:20:0x003f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0041  */
    /* JADX WARN: Code duplicated, block: B:40:0x0080  */
    /* JADX WARN: Code duplicated, block: B:42:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0088  */
    /* JADX WARN: Code duplicated, block: B:55:0x0049 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0090 A[SYNTHETIC] */
    protected static void a(b bVar, float[] fArr) {
        int iL = bVar.l();
        int iH = bVar.h();
        int length = fArr.length - 1;
        boolean z4 = true;
        for (int i4 = 0; i4 < length && z4; i4 += 2) {
            int i5 = (int) fArr[i4];
            int i6 = i4 + 1;
            int i7 = (int) fArr[i6];
            if (i5 < -1 || i5 > iL || i7 < -1 || i7 > iH) {
                throw m.a();
            }
            if (i5 == -1) {
                fArr[i4] = 0.0f;
            } else {
                if (i5 == iL) {
                    fArr[i4] = iL - 1;
                } else {
                    z4 = false;
                }
                if (i7 == -1) {
                    fArr[i6] = 0.0f;
                } else {
                    if (i7 == iH) {
                        fArr[i6] = iH - 1;
                    }
                }
                z4 = true;
            }
            z4 = true;
            if (i7 == -1) {
                fArr[i6] = 0.0f;
            } else {
                if (i7 == iH) {
                    fArr[i6] = iH - 1;
                }
            }
            z4 = true;
        }
        boolean z5 = true;
        for (int length2 = fArr.length - 2; length2 >= 0 && z5; length2 -= 2) {
            int i8 = (int) fArr[length2];
            int i9 = length2 + 1;
            int i10 = (int) fArr[i9];
            if (i8 < -1 || i8 > iL || i10 < -1 || i10 > iH) {
                throw m.a();
            }
            if (i8 == -1) {
                fArr[length2] = 0.0f;
            } else {
                if (i8 == iL) {
                    fArr[length2] = iL - 1;
                } else {
                    z5 = false;
                }
                if (i10 == -1) {
                    fArr[i9] = 0.0f;
                } else {
                    if (i10 == iH) {
                        fArr[i9] = iH - 1;
                    }
                }
                z5 = true;
            }
            z5 = true;
            if (i10 == -1) {
                fArr[i9] = 0.0f;
            } else {
                if (i10 == iH) {
                    fArr[i9] = iH - 1;
                }
            }
            z5 = true;
        }
    }

    public static i b() {
        return f5310a;
    }

    public abstract b c(b bVar, int i4, int i5, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19);

    public abstract b d(b bVar, int i4, int i5, k kVar);
}
