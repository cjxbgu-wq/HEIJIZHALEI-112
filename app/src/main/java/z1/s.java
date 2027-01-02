package z1;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n1.a f6686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f6687b = new m();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final StringBuilder f6688c = new StringBuilder();

    s(n1.a aVar) {
        this.f6686a = aVar;
    }

    private n b(int i4) {
        char c5;
        int iF = f(i4, 5);
        if (iF == 15) {
            return new n(i4 + 5, '$');
        }
        if (iF >= 5 && iF < 15) {
            return new n(i4 + 5, (char) ((iF + 48) - 5));
        }
        int iF2 = f(i4, 6);
        if (iF2 >= 32 && iF2 < 58) {
            return new n(i4 + 6, (char) (iF2 + 33));
        }
        switch (iF2) {
            case 58:
                c5 = '*';
                break;
            case 59:
                c5 = ',';
                break;
            case 60:
                c5 = '-';
                break;
            case 61:
                c5 = '.';
                break;
            case 62:
                c5 = '/';
                break;
            default:
                throw new IllegalStateException("Decoding invalid alphanumeric value: ".concat(String.valueOf(iF2)));
        }
        return new n(i4 + 6, c5);
    }

    private n d(int i4) throws g1.h {
        char c5;
        int iF = f(i4, 5);
        if (iF == 15) {
            return new n(i4 + 5, '$');
        }
        if (iF >= 5 && iF < 15) {
            return new n(i4 + 5, (char) ((iF + 48) - 5));
        }
        int iF2 = f(i4, 7);
        if (iF2 >= 64 && iF2 < 90) {
            return new n(i4 + 7, (char) (iF2 + 1));
        }
        if (iF2 >= 90 && iF2 < 116) {
            return new n(i4 + 7, (char) (iF2 + 7));
        }
        switch (f(i4, 8)) {
            case 232:
                c5 = '!';
                break;
            case 233:
                c5 = '\"';
                break;
            case 234:
                c5 = '%';
                break;
            case 235:
                c5 = '&';
                break;
            case 236:
                c5 = '\'';
                break;
            case 237:
                c5 = '(';
                break;
            case 238:
                c5 = ')';
                break;
            case 239:
                c5 = '*';
                break;
            case 240:
                c5 = '+';
                break;
            case 241:
                c5 = ',';
                break;
            case 242:
                c5 = '-';
                break;
            case 243:
                c5 = '.';
                break;
            case 244:
                c5 = '/';
                break;
            case 245:
                c5 = ':';
                break;
            case 246:
                c5 = ';';
                break;
            case 247:
                c5 = '<';
                break;
            case 248:
                c5 = '=';
                break;
            case 249:
                c5 = '>';
                break;
            case 250:
                c5 = '?';
                break;
            case 251:
                c5 = '_';
                break;
            case 252:
                c5 = ' ';
                break;
            default:
                throw g1.h.a();
        }
        return new n(i4 + 8, c5);
    }

    private p e(int i4) {
        int i5 = i4 + 7;
        if (i5 > this.f6686a.l()) {
            int iF = f(i4, 4);
            return iF == 0 ? new p(this.f6686a.l(), 10, 10) : new p(this.f6686a.l(), iF - 1, 10);
        }
        int iF2 = f(i4, 7) - 8;
        return new p(i5, iF2 / 11, iF2 % 11);
    }

    static int g(n1.a aVar, int i4, int i5) {
        int i6 = 0;
        for (int i7 = 0; i7 < i5; i7++) {
            if (aVar.g(i4 + i7)) {
                i6 |= 1 << ((i5 - i7) - 1);
            }
        }
        return i6;
    }

    private boolean h(int i4) {
        int i5 = i4 + 3;
        if (i5 > this.f6686a.l()) {
            return false;
        }
        while (i4 < i5) {
            if (this.f6686a.g(i4)) {
                return false;
            }
            i4++;
        }
        return true;
    }

    private boolean i(int i4) {
        int i5;
        if (i4 + 1 > this.f6686a.l()) {
            return false;
        }
        for (int i6 = 0; i6 < 5 && (i5 = i6 + i4) < this.f6686a.l(); i6++) {
            if (i6 == 2) {
                if (!this.f6686a.g(i4 + 2)) {
                    return false;
                }
            } else if (this.f6686a.g(i5)) {
                return false;
            }
        }
        return true;
    }

    private boolean j(int i4) {
        int i5;
        if (i4 + 1 > this.f6686a.l()) {
            return false;
        }
        for (int i6 = 0; i6 < 4 && (i5 = i6 + i4) < this.f6686a.l(); i6++) {
            if (this.f6686a.g(i5)) {
                return false;
            }
        }
        return true;
    }

    private boolean k(int i4) {
        int iF;
        if (i4 + 5 > this.f6686a.l()) {
            return false;
        }
        int iF2 = f(i4, 5);
        if (iF2 < 5 || iF2 >= 16) {
            return i4 + 6 <= this.f6686a.l() && (iF = f(i4, 6)) >= 16 && iF < 63;
        }
        return true;
    }

    private boolean l(int i4) {
        int iF;
        if (i4 + 5 > this.f6686a.l()) {
            return false;
        }
        int iF2 = f(i4, 5);
        if (iF2 >= 5 && iF2 < 16) {
            return true;
        }
        if (i4 + 7 > this.f6686a.l()) {
            return false;
        }
        int iF3 = f(i4, 7);
        if (iF3 < 64 || iF3 >= 116) {
            return i4 + 8 <= this.f6686a.l() && (iF = f(i4, 8)) >= 232 && iF < 253;
        }
        return true;
    }

    private boolean m(int i4) {
        if (i4 + 7 > this.f6686a.l()) {
            return i4 + 4 <= this.f6686a.l();
        }
        int i5 = i4;
        while (true) {
            int i6 = i4 + 3;
            if (i5 >= i6) {
                return this.f6686a.g(i6);
            }
            if (this.f6686a.g(i5)) {
                return true;
            }
            i5++;
        }
    }

    private l n() {
        while (k(this.f6687b.a())) {
            n nVarB = b(this.f6687b.a());
            this.f6687b.h(nVarB.a());
            if (nVarB.c()) {
                return new l(new o(this.f6687b.a(), this.f6688c.toString()), true);
            }
            this.f6688c.append(nVarB.b());
        }
        if (h(this.f6687b.a())) {
            this.f6687b.b(3);
            this.f6687b.g();
        } else if (i(this.f6687b.a())) {
            if (this.f6687b.a() + 5 < this.f6686a.l()) {
                this.f6687b.b(5);
            } else {
                this.f6687b.h(this.f6686a.l());
            }
            this.f6687b.f();
        }
        return new l(false);
    }

    private o o() {
        l lVarP;
        boolean zB;
        do {
            int iA = this.f6687b.a();
            if (this.f6687b.c()) {
                lVarP = n();
            } else {
                lVarP = this.f6687b.d() ? p() : q();
            }
            zB = lVarP.b();
            if (!(iA != this.f6687b.a()) && !zB) {
                break;
            }
        } while (!zB);
        return lVarP.a();
    }

    private l p() throws g1.h {
        while (l(this.f6687b.a())) {
            n nVarD = d(this.f6687b.a());
            this.f6687b.h(nVarD.a());
            if (nVarD.c()) {
                return new l(new o(this.f6687b.a(), this.f6688c.toString()), true);
            }
            this.f6688c.append(nVarD.b());
        }
        if (h(this.f6687b.a())) {
            this.f6687b.b(3);
            this.f6687b.g();
        } else if (i(this.f6687b.a())) {
            if (this.f6687b.a() + 5 < this.f6686a.l()) {
                this.f6687b.b(5);
            } else {
                this.f6687b.h(this.f6686a.l());
            }
            this.f6687b.e();
        }
        return new l(false);
    }

    private l q() {
        while (m(this.f6687b.a())) {
            p pVarE = e(this.f6687b.a());
            this.f6687b.h(pVarE.a());
            if (pVarE.d()) {
                return new l(pVarE.e() ? new o(this.f6687b.a(), this.f6688c.toString()) : new o(this.f6687b.a(), this.f6688c.toString(), pVarE.c()), true);
            }
            this.f6688c.append(pVarE.b());
            if (pVarE.e()) {
                return new l(new o(this.f6687b.a(), this.f6688c.toString()), true);
            }
            this.f6688c.append(pVarE.c());
        }
        if (j(this.f6687b.a())) {
            this.f6687b.e();
            this.f6687b.b(4);
        }
        return new l(false);
    }

    String a(StringBuilder sb, int i4) throws g1.m {
        String str = null;
        while (true) {
            o oVarC = c(i4, str);
            String strA = r.a(oVarC.b());
            if (strA != null) {
                sb.append(strA);
            }
            String strValueOf = oVarC.d() ? String.valueOf(oVarC.c()) : null;
            if (i4 == oVarC.a()) {
                return sb.toString();
            }
            i4 = oVarC.a();
            str = strValueOf;
        }
    }

    o c(int i4, String str) {
        this.f6688c.setLength(0);
        if (str != null) {
            this.f6688c.append(str);
        }
        this.f6687b.h(i4);
        o oVarO = o();
        return (oVarO == null || !oVarO.d()) ? new o(this.f6687b.a(), this.f6688c.toString()) : new o(this.f6687b.a(), this.f6688c.toString(), oVarO.c());
    }

    int f(int i4, int i5) {
        return g(this.f6686a, i4, i5);
    }
}
