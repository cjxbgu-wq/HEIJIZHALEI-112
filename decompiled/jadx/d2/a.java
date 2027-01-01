package d2;

import g1.c;
import g1.e;
import g1.s;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f3583a = {0, 4, 1, 5};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f3584b = {6, 2, 7, 3};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f3585c = {8, 1, 1, 1, 1, 1, 1, 3};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f3586d = {7, 1, 1, 3, 1, 1, 1, 2, 1};

    private static void a(s[] sVarArr, s[] sVarArr2, int[] iArr) {
        for (int i4 = 0; i4 < iArr.length; i4++) {
            sVarArr[iArr[i4]] = sVarArr2[i4];
        }
    }

    public static b b(c cVar, Map<e, ?> map, boolean z4) {
        n1.b bVarA = cVar.a();
        List<s[]> listC = c(z4, bVarA);
        if (listC.isEmpty()) {
            bVarA = bVarA.clone();
            bVarA.m();
            listC = c(z4, bVarA);
        }
        return new b(bVarA, listC);
    }

    private static List<s[]> c(boolean z4, n1.b bVar) {
        int iC;
        s sVar;
        ArrayList<s[]> arrayList = new ArrayList();
        int iD = 0;
        int i4 = 0;
        loop0: while (true) {
            int i5 = i4;
            while (iD < bVar.h()) {
                s[] sVarArrF = f(bVar, iD, i4);
                if (sVarArrF[0] == null && sVarArrF[3] == null) {
                    if (i5 == 0) {
                        break;
                    }
                    for (s[] sVarArr : arrayList) {
                        if (sVarArr[1] != null) {
                            iD = (int) Math.max(iD, sVarArr[1].d());
                        }
                        if (sVarArr[3] != null) {
                            iD = Math.max(iD, (int) sVarArr[3].d());
                        }
                    }
                    iD += 5;
                    i4 = 0;
                } else {
                    arrayList.add(sVarArrF);
                    if (!z4) {
                        break loop0;
                    }
                    if (sVarArrF[2] != null) {
                        iC = (int) sVarArrF[2].c();
                        sVar = sVarArrF[2];
                    } else {
                        iC = (int) sVarArrF[4].c();
                        sVar = sVarArrF[4];
                    }
                    iD = (int) sVar.d();
                    i4 = iC;
                    i5 = 1;
                }
            }
            break loop0;
        }
        return arrayList;
    }

    private static int[] d(n1.b bVar, int i4, int i5, int i6, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int i7 = 0;
        while (bVar.e(i4, i5) && i4 > 0) {
            int i8 = i7 + 1;
            if (i7 >= 3) {
                break;
            }
            i4--;
            i7 = i8;
        }
        int length = iArr.length;
        int i9 = i4;
        int i10 = 0;
        boolean z4 = false;
        while (i4 < i6) {
            if (bVar.e(i4, i5) != z4) {
                iArr2[i10] = iArr2[i10] + 1;
            } else {
                if (i10 != length - 1) {
                    i10++;
                } else {
                    if (g(iArr2, iArr) < 0.42f) {
                        return new int[]{i9, i4};
                    }
                    i9 += iArr2[0] + iArr2[1];
                    int i11 = i10 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i11);
                    iArr2[i11] = 0;
                    iArr2[i10] = 0;
                    i10--;
                }
                iArr2[i10] = 1;
                z4 = !z4;
            }
            i4++;
        }
        if (i10 != length - 1 || g(iArr2, iArr) >= 0.42f) {
            return null;
        }
        return new int[]{i9, i4 - 1};
    }

    private static s[] e(n1.b bVar, int i4, int i5, int i6, int i7, int[] iArr) {
        boolean z4;
        int i8;
        int i9;
        s[] sVarArr = new s[4];
        int[] iArr2 = new int[iArr.length];
        int i10 = i6;
        while (true) {
            if (i10 >= i4) {
                z4 = false;
                break;
            }
            int[] iArrD = d(bVar, i7, i10, i5, iArr, iArr2);
            if (iArrD != null) {
                int i11 = i10;
                int[] iArr3 = iArrD;
                int i12 = i11;
                while (true) {
                    if (i12 <= 0) {
                        i9 = i12;
                        break;
                    }
                    int i13 = i12 - 1;
                    int[] iArrD2 = d(bVar, i7, i13, i5, iArr, iArr2);
                    if (iArrD2 == null) {
                        i9 = i13 + 1;
                        break;
                    }
                    iArr3 = iArrD2;
                    i12 = i13;
                }
                float f4 = i9;
                sVarArr[0] = new s(iArr3[0], f4);
                sVarArr[1] = new s(iArr3[1], f4);
                z4 = true;
                i10 = i9;
                break;
            }
            i10 += 5;
        }
        int i14 = i10 + 1;
        if (z4) {
            int[] iArr4 = {(int) sVarArr[0].c(), (int) sVarArr[1].c()};
            int i15 = i14;
            int i16 = 0;
            while (true) {
                if (i15 >= i4) {
                    i8 = i16;
                    break;
                }
                i8 = i16;
                int[] iArrD3 = d(bVar, iArr4[0], i15, i5, iArr, iArr2);
                if (iArrD3 != null && Math.abs(iArr4[0] - iArrD3[0]) < 5 && Math.abs(iArr4[1] - iArrD3[1]) < 5) {
                    iArr4 = iArrD3;
                    i16 = 0;
                } else {
                    if (i8 > 25) {
                        break;
                    }
                    i16 = i8 + 1;
                }
                i15++;
            }
            i14 = i15 - (i8 + 1);
            float f5 = i14;
            sVarArr[2] = new s(iArr4[0], f5);
            sVarArr[3] = new s(iArr4[1], f5);
        }
        if (i14 - i10 < 10) {
            Arrays.fill(sVarArr, (Object) null);
        }
        return sVarArr;
    }

    private static s[] f(n1.b bVar, int i4, int i5) {
        int iH = bVar.h();
        int iL = bVar.l();
        s[] sVarArr = new s[8];
        a(sVarArr, e(bVar, iH, iL, i4, i5, f3585c), f3583a);
        if (sVarArr[4] != null) {
            i5 = (int) sVarArr[4].c();
            i4 = (int) sVarArr[4].d();
        }
        a(sVarArr, e(bVar, iH, iL, i4, i5, f3586d), f3584b);
        return sVarArr;
    }

    private static float g(int[] iArr, int[] iArr2) {
        int length = iArr.length;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < length; i6++) {
            i4 += iArr[i6];
            i5 += iArr2[i6];
        }
        if (i4 < i5) {
            return Float.POSITIVE_INFINITY;
        }
        float f4 = i4;
        float f5 = f4 / i5;
        float f6 = 0.8f * f5;
        float f7 = 0.0f;
        for (int i7 = 0; i7 < length; i7++) {
            int i8 = iArr[i7];
            float f8 = iArr2[i7] * f5;
            float f9 = i8;
            float f10 = f9 > f8 ? f9 - f8 : f8 - f9;
            if (f10 > f6) {
                return Float.POSITIVE_INFINITY;
            }
            f7 += f10;
        }
        return f7 / f4;
    }
}
