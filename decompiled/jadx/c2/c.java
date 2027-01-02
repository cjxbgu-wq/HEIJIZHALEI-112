package c2;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f2452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f2453b;

    c(b bVar, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.f2452a = bVar;
        int length = iArr.length;
        if (length <= 1 || iArr[0] != 0) {
            this.f2453b = iArr;
            return;
        }
        int i4 = 1;
        while (i4 < length && iArr[i4] == 0) {
            i4++;
        }
        if (i4 == length) {
            this.f2453b = new int[]{0};
            return;
        }
        int[] iArr2 = new int[length - i4];
        this.f2453b = iArr2;
        System.arraycopy(iArr, i4, iArr2, 0, iArr2.length);
    }

    c a(c cVar) {
        if (!this.f2452a.equals(cVar.f2452a)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        }
        if (e()) {
            return cVar;
        }
        if (cVar.e()) {
            return this;
        }
        int[] iArr = this.f2453b;
        int[] iArr2 = cVar.f2453b;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i4 = length; i4 < iArr.length; i4++) {
            iArr3[i4] = this.f2452a.a(iArr2[i4 - length], iArr[i4]);
        }
        return new c(this.f2452a, iArr3);
    }

    int b(int i4) {
        if (i4 == 0) {
            return c(0);
        }
        if (i4 == 1) {
            int iA = 0;
            for (int i5 : this.f2453b) {
                iA = this.f2452a.a(iA, i5);
            }
            return iA;
        }
        int[] iArr = this.f2453b;
        int iA2 = iArr[0];
        int length = iArr.length;
        for (int i6 = 1; i6 < length; i6++) {
            b bVar = this.f2452a;
            iA2 = bVar.a(bVar.i(i4, iA2), this.f2453b[i6]);
        }
        return iA2;
    }

    int c(int i4) {
        int[] iArr = this.f2453b;
        return iArr[(iArr.length - 1) - i4];
    }

    int d() {
        return this.f2453b.length - 1;
    }

    boolean e() {
        return this.f2453b[0] == 0;
    }

    c f(int i4) {
        if (i4 == 0) {
            return this.f2452a.f();
        }
        if (i4 == 1) {
            return this;
        }
        int length = this.f2453b.length;
        int[] iArr = new int[length];
        for (int i5 = 0; i5 < length; i5++) {
            iArr[i5] = this.f2452a.i(this.f2453b[i5], i4);
        }
        return new c(this.f2452a, iArr);
    }

    c g(c cVar) {
        if (!this.f2452a.equals(cVar.f2452a)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        }
        if (e() || cVar.e()) {
            return this.f2452a.f();
        }
        int[] iArr = this.f2453b;
        int length = iArr.length;
        int[] iArr2 = cVar.f2453b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            for (int i6 = 0; i6 < length2; i6++) {
                int i7 = i4 + i6;
                b bVar = this.f2452a;
                iArr3[i7] = bVar.a(iArr3[i7], bVar.i(i5, iArr2[i6]));
            }
        }
        return new c(this.f2452a, iArr3);
    }

    c h(int i4, int i5) {
        if (i4 < 0) {
            throw new IllegalArgumentException();
        }
        if (i5 == 0) {
            return this.f2452a.f();
        }
        int length = this.f2453b.length;
        int[] iArr = new int[i4 + length];
        for (int i6 = 0; i6 < length; i6++) {
            iArr[i6] = this.f2452a.i(this.f2453b[i6], i5);
        }
        return new c(this.f2452a, iArr);
    }

    c i() {
        int length = this.f2453b.length;
        int[] iArr = new int[length];
        for (int i4 = 0; i4 < length; i4++) {
            iArr[i4] = this.f2452a.j(0, this.f2453b[i4]);
        }
        return new c(this.f2452a, iArr);
    }

    c j(c cVar) {
        if (this.f2452a.equals(cVar.f2452a)) {
            return cVar.e() ? this : a(cVar.i());
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(d() * 8);
        for (int iD = d(); iD >= 0; iD--) {
            int iC = c(iD);
            if (iC != 0) {
                if (iC < 0) {
                    sb.append(" - ");
                    iC = -iC;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (iD == 0 || iC != 1) {
                    sb.append(iC);
                }
                if (iD != 0) {
                    if (iD == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(iD);
                    }
                }
            }
        }
        return sb.toString();
    }
}
