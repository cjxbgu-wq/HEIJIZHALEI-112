package t1;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class c implements g {
    c() {
    }

    private int b(h hVar, StringBuilder sb, StringBuilder sb2, int i4) {
        int length = sb.length();
        sb.delete(length - i4, length);
        hVar.f5926f--;
        int iC = c(hVar.c(), sb2);
        hVar.k();
        return iC;
    }

    private static String d(CharSequence charSequence) {
        int iCharAt = (charSequence.charAt(0) * 1600) + (charSequence.charAt(1) * '(') + charSequence.charAt(2) + 1;
        return new String(new char[]{(char) (iCharAt / 256), (char) (iCharAt % 256)});
    }

    static void g(h hVar, StringBuilder sb) {
        hVar.s(d(sb));
        sb.delete(0, 3);
    }

    @Override // t1.g
    public void a(h hVar) {
        StringBuilder sb = new StringBuilder();
        while (hVar.i()) {
            char c5 = hVar.c();
            hVar.f5926f++;
            int iC = c(c5, sb);
            int iA = hVar.a() + ((sb.length() / 3) << 1);
            hVar.q(iA);
            int iA2 = hVar.g().a() - iA;
            if (!hVar.i()) {
                StringBuilder sb2 = new StringBuilder();
                if (sb.length() % 3 == 2 && iA2 != 2) {
                    iC = b(hVar, sb, sb2, iC);
                }
                while (sb.length() % 3 == 1 && (iC > 3 || iA2 != 1)) {
                    iC = b(hVar, sb, sb2, iC);
                }
                break;
            }
            if (sb.length() % 3 == 0 && j.n(hVar.d(), hVar.f5926f, e()) != e()) {
                hVar.o(0);
                break;
            }
        }
        f(hVar, sb);
    }

    int c(char c5, StringBuilder sb) {
        int i4;
        int i5;
        char c6;
        if (c5 == ' ') {
            c6 = 3;
        } else {
            if (c5 >= '0' && c5 <= '9') {
                i5 = (c5 - '0') + 4;
            } else {
                if (c5 < 'A' || c5 > 'Z') {
                    if (c5 < ' ') {
                        sb.append((char) 0);
                    } else {
                        if (c5 <= '/') {
                            sb.append((char) 1);
                            i4 = c5 - '!';
                        } else if (c5 <= '@') {
                            sb.append((char) 1);
                            i4 = (c5 - ':') + 15;
                        } else if (c5 <= '_') {
                            sb.append((char) 1);
                            i4 = (c5 - '[') + 22;
                        } else {
                            if (c5 > 127) {
                                sb.append("\u0001\u001e");
                                return c((char) (c5 - 128), sb) + 2;
                            }
                            sb.append((char) 2);
                            i4 = c5 - '`';
                        }
                        c5 = (char) i4;
                    }
                    sb.append(c5);
                    return 2;
                }
                i5 = (c5 - 'A') + 14;
            }
            c6 = (char) i5;
        }
        sb.append(c6);
        return 1;
    }

    public int e() {
        return 1;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0039  */
    void f(h hVar, StringBuilder sb) {
        int length = (sb.length() / 3) << 1;
        int length2 = sb.length() % 3;
        int iA = hVar.a() + length;
        hVar.q(iA);
        int iA2 = hVar.g().a() - iA;
        if (length2 == 2) {
            sb.append((char) 0);
            while (sb.length() >= 3) {
                g(hVar, sb);
            }
            if (hVar.i()) {
                hVar.r((char) 254);
            }
        } else if (iA2 == 1 && length2 == 1) {
            while (sb.length() >= 3) {
                g(hVar, sb);
            }
            if (hVar.i()) {
                hVar.r((char) 254);
            }
            hVar.f5926f--;
        } else {
            if (length2 != 0) {
                throw new IllegalStateException("Unexpected case. Please report!");
            }
            while (sb.length() >= 3) {
                g(hVar, sb);
            }
            if (iA2 > 0 || hVar.i()) {
                hVar.r((char) 254);
            }
        }
        hVar.o(0);
    }
}
