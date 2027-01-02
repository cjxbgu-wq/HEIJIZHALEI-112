package h2;

import g1.m;
import g1.t;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n1.b f4078a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f4082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f4083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f4084g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final t f4086i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<a> f4079b = new ArrayList(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int[] f4085h = new int[3];

    b(n1.b bVar, int i4, int i5, int i6, int i7, float f4, t tVar) {
        this.f4078a = bVar;
        this.f4080c = i4;
        this.f4081d = i5;
        this.f4082e = i6;
        this.f4083f = i7;
        this.f4084g = f4;
        this.f4086i = tVar;
    }

    private static float a(int[] iArr, int i4) {
        return (i4 - iArr[2]) - (iArr[1] / 2.0f);
    }

    private float b(int i4, int i5, int i6, int i7) {
        n1.b bVar = this.f4078a;
        int iH = bVar.h();
        int[] iArr = this.f4085h;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        int i8 = i4;
        while (i8 >= 0 && bVar.e(i5, i8) && iArr[1] <= i6) {
            iArr[1] = iArr[1] + 1;
            i8--;
        }
        if (i8 >= 0 && iArr[1] <= i6) {
            while (i8 >= 0 && !bVar.e(i5, i8) && iArr[0] <= i6) {
                iArr[0] = iArr[0] + 1;
                i8--;
            }
            if (iArr[0] > i6) {
                return Float.NaN;
            }
            int i9 = i4 + 1;
            while (i9 < iH && bVar.e(i5, i9) && iArr[1] <= i6) {
                iArr[1] = iArr[1] + 1;
                i9++;
            }
            if (i9 != iH && iArr[1] <= i6) {
                while (i9 < iH && !bVar.e(i5, i9) && iArr[2] <= i6) {
                    iArr[2] = iArr[2] + 1;
                    i9++;
                }
                if (iArr[2] <= i6 && Math.abs(((iArr[0] + iArr[1]) + iArr[2]) - i7) * 5 < i7 * 2 && d(iArr)) {
                    return a(iArr, i9);
                }
            }
        }
        return Float.NaN;
    }

    private boolean d(int[] iArr) {
        float f4 = this.f4084g;
        float f5 = f4 / 2.0f;
        for (int i4 = 0; i4 < 3; i4++) {
            if (Math.abs(f4 - iArr[i4]) >= f5) {
                return false;
            }
        }
        return true;
    }

    private a e(int[] iArr, int i4, int i5) {
        int i6 = iArr[0] + iArr[1] + iArr[2];
        float fA = a(iArr, i5);
        float fB = b(i4, (int) fA, iArr[1] * 2, i6);
        if (Float.isNaN(fB)) {
            return null;
        }
        float f4 = ((iArr[0] + iArr[1]) + iArr[2]) / 3.0f;
        for (a aVar : this.f4079b) {
            if (aVar.f(f4, fB, fA)) {
                return aVar.g(fB, fA, f4);
            }
        }
        a aVar2 = new a(fA, fB, f4);
        this.f4079b.add(aVar2);
        t tVar = this.f4086i;
        if (tVar == null) {
            return null;
        }
        tVar.a(aVar2);
        return null;
    }

    a c() throws m {
        a aVarE;
        a aVarE2;
        int i4 = this.f4080c;
        int i5 = this.f4083f;
        int i6 = this.f4082e + i4;
        int i7 = this.f4081d + (i5 / 2);
        int[] iArr = new int[3];
        for (int i8 = 0; i8 < i5; i8++) {
            int i9 = ((i8 & 1) == 0 ? (i8 + 1) / 2 : -((i8 + 1) / 2)) + i7;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i10 = i4;
            while (i10 < i6 && !this.f4078a.e(i10, i9)) {
                i10++;
            }
            int i11 = 0;
            while (i10 < i6) {
                if (!this.f4078a.e(i10, i9)) {
                    if (i11 == 1) {
                        i11++;
                    }
                    iArr[i11] = iArr[i11] + 1;
                } else if (i11 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i11 != 2) {
                    i11++;
                    iArr[i11] = iArr[i11] + 1;
                } else {
                    if (d(iArr) && (aVarE2 = e(iArr, i9, i10)) != null) {
                        return aVarE2;
                    }
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i11 = 1;
                }
                i10++;
            }
            if (d(iArr) && (aVarE = e(iArr, i9, i6)) != null) {
                return aVarE;
            }
        }
        if (this.f4079b.isEmpty()) {
            throw m.a();
        }
        return this.f4079b.get(0);
    }
}
