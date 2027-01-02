package p1;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f5427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f5428b;

    b(a aVar, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.f5427a = aVar;
        int length = iArr.length;
        if (length <= 1 || iArr[0] != 0) {
            this.f5428b = iArr;
            return;
        }
        int i4 = 1;
        while (i4 < length && iArr[i4] == 0) {
            i4++;
        }
        if (i4 == length) {
            this.f5428b = new int[]{0};
            return;
        }
        int[] iArr2 = new int[length - i4];
        this.f5428b = iArr2;
        System.arraycopy(iArr, i4, iArr2, 0, iArr2.length);
    }

    b a(b bVar) {
        if (!this.f5427a.equals(bVar.f5427a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (g()) {
            return bVar;
        }
        if (bVar.g()) {
            return this;
        }
        int[] iArr = this.f5428b;
        int[] iArr2 = bVar.f5428b;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i4 = length; i4 < iArr.length; i4++) {
            iArr3[i4] = a.a(iArr2[i4 - length], iArr[i4]);
        }
        return new b(this.f5427a, iArr3);
    }

    b[] b(b bVar) {
        if (!this.f5427a.equals(bVar.f5427a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (bVar.g()) {
            throw new IllegalArgumentException("Divide by 0");
        }
        b bVarG = this.f5427a.g();
        int iH = this.f5427a.h(bVar.d(bVar.f()));
        b bVarA = this;
        while (bVarA.f() >= bVar.f() && !bVarA.g()) {
            int iF = bVarA.f() - bVar.f();
            int iJ = this.f5427a.j(bVarA.d(bVarA.f()), iH);
            b bVarJ = bVar.j(iF, iJ);
            bVarG = bVarG.a(this.f5427a.b(iF, iJ));
            bVarA = bVarA.a(bVarJ);
        }
        return new b[]{bVarG, bVarA};
    }

    int c(int i4) {
        if (i4 == 0) {
            return d(0);
        }
        if (i4 == 1) {
            int iA = 0;
            for (int i5 : this.f5428b) {
                iA = a.a(iA, i5);
            }
            return iA;
        }
        int[] iArr = this.f5428b;
        int iA2 = iArr[0];
        int length = iArr.length;
        for (int i6 = 1; i6 < length; i6++) {
            iA2 = a.a(this.f5427a.j(i4, iA2), this.f5428b[i6]);
        }
        return iA2;
    }

    int d(int i4) {
        int[] iArr = this.f5428b;
        return iArr[(iArr.length - 1) - i4];
    }

    int[] e() {
        return this.f5428b;
    }

    int f() {
        return this.f5428b.length - 1;
    }

    boolean g() {
        return this.f5428b[0] == 0;
    }

    b h(int i4) {
        if (i4 == 0) {
            return this.f5427a.g();
        }
        if (i4 == 1) {
            return this;
        }
        int length = this.f5428b.length;
        int[] iArr = new int[length];
        for (int i5 = 0; i5 < length; i5++) {
            iArr[i5] = this.f5427a.j(this.f5428b[i5], i4);
        }
        return new b(this.f5427a, iArr);
    }

    b i(b bVar) {
        if (!this.f5427a.equals(bVar.f5427a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (g() || bVar.g()) {
            return this.f5427a.g();
        }
        int[] iArr = this.f5428b;
        int length = iArr.length;
        int[] iArr2 = bVar.f5428b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            for (int i6 = 0; i6 < length2; i6++) {
                int i7 = i4 + i6;
                iArr3[i7] = a.a(iArr3[i7], this.f5427a.j(i5, iArr2[i6]));
            }
        }
        return new b(this.f5427a, iArr3);
    }

    b j(int i4, int i5) {
        if (i4 < 0) {
            throw new IllegalArgumentException();
        }
        if (i5 == 0) {
            return this.f5427a.g();
        }
        int length = this.f5428b.length;
        int[] iArr = new int[i4 + length];
        for (int i6 = 0; i6 < length; i6++) {
            iArr[i6] = this.f5427a.j(this.f5428b[i6], i5);
        }
        return new b(this.f5427a, iArr);
    }

    public String toString() {
        char c5;
        if (g()) {
            return "0";
        }
        StringBuilder sb = new StringBuilder(f() * 8);
        int iF = f();
        while (iF >= 0) {
            int iD = d(iF);
            if (iD != 0) {
                if (iD < 0) {
                    sb.append(iF == f() ? "-" : " - ");
                    iD = -iD;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (iF == 0 || iD != 1) {
                    int i4 = this.f5427a.i(iD);
                    if (i4 == 0) {
                        c5 = '1';
                    } else if (i4 == 1) {
                        c5 = 'a';
                    } else {
                        sb.append("a^");
                        sb.append(i4);
                    }
                    sb.append(c5);
                }
                if (iF != 0) {
                    if (iF == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(iF);
                    }
                }
            }
            iF--;
        }
        return sb.toString();
    }
}
