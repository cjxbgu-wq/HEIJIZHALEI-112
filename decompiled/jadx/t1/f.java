package t1;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class f implements g {
    f() {
    }

    private static void b(char c5, StringBuilder sb) {
        if (c5 >= ' ' && c5 <= '?') {
            sb.append(c5);
        } else if (c5 < '@' || c5 > '^') {
            j.e(c5);
        } else {
            sb.append((char) (c5 - '@'));
        }
    }

    private static String c(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            throw new IllegalStateException("StringBuilder must not be empty");
        }
        int iCharAt = (charSequence.charAt(0) << 18) + ((length >= 2 ? charSequence.charAt(1) : (char) 0) << '\f') + ((length >= 3 ? charSequence.charAt(2) : (char) 0) << 6) + (length >= 4 ? charSequence.charAt(3) : (char) 0);
        char c5 = (char) ((iCharAt >> 16) & 255);
        char c6 = (char) ((iCharAt >> 8) & 255);
        char c7 = (char) (iCharAt & 255);
        StringBuilder sb = new StringBuilder(3);
        sb.append(c5);
        if (length >= 2) {
            sb.append(c6);
        }
        if (length >= 3) {
            sb.append(c7);
        }
        return sb.toString();
    }

    private static void e(h hVar, CharSequence charSequence) {
        try {
            int length = charSequence.length();
            if (length == 0) {
                hVar.o(0);
                return;
            }
            boolean z4 = true;
            if (length == 1) {
                hVar.p();
                int iA = hVar.g().a() - hVar.a();
                int iF = hVar.f();
                if (iF > iA) {
                    hVar.q(hVar.a() + 1);
                    iA = hVar.g().a() - hVar.a();
                }
                if (iF <= iA && iA <= 2) {
                    hVar.o(0);
                    return;
                }
            }
            if (length > 4) {
                throw new IllegalStateException("Count must not exceed 4");
            }
            int i4 = length - 1;
            String strC = c(charSequence);
            if (!(!hVar.i()) || i4 > 2) {
                z4 = false;
            }
            if (i4 <= 2) {
                hVar.q(hVar.a() + i4);
                if (hVar.g().a() - hVar.a() >= 3) {
                    hVar.q(hVar.a() + strC.length());
                    z4 = false;
                }
            }
            if (z4) {
                hVar.k();
                hVar.f5926f -= i4;
            } else {
                hVar.s(strC);
            }
            hVar.o(0);
        } catch (Throwable th) {
            hVar.o(0);
            throw th;
        }
    }

    @Override // t1.g
    public void a(h hVar) {
        StringBuilder sb = new StringBuilder();
        while (hVar.i()) {
            b(hVar.c(), sb);
            hVar.f5926f++;
            if (sb.length() >= 4) {
                hVar.s(c(sb));
                sb.delete(0, 4);
                if (j.n(hVar.d(), hVar.f5926f, d()) != d()) {
                    hVar.o(0);
                    break;
                }
            }
        }
        sb.append((char) 31);
        e(hVar, sb);
    }

    public int d() {
        return 4;
    }
}
