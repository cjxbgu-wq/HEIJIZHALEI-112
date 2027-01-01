package k3;

import e3.f;
import g3.i;
import j3.v;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class a implements Comparable<a> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0054a f4448c = new C0054a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f4449d = d(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f4450e = c.e(4611686018427387903L);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f4451f = c.e(-4611686018427387903L);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4452b;

    /* JADX INFO: renamed from: k3.a$a, reason: collision with other inner class name */
    public static final class C0054a {
        private C0054a() {
        }

        public /* synthetic */ C0054a(e3.d dVar) {
            this();
        }
    }

    private static final void a(long j4, StringBuilder sb, int i4, int i5, int i6, String str, boolean z4) {
        sb.append(i4);
        if (i5 != 0) {
            sb.append('.');
            String strX = v.X(String.valueOf(i5), i6, '0');
            int i7 = -1;
            int length = strX.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i8 = length - 1;
                    if (strX.charAt(length) != '0') {
                        i7 = length;
                        break;
                    } else if (i8 < 0) {
                        break;
                    } else {
                        length = i8;
                    }
                }
            }
            int i9 = i7 + 1;
            if (z4 || i9 >= 3) {
                i9 = ((i9 + 2) / 3) * 3;
            }
            sb.append((CharSequence) strX, 0, i9);
            f.d(sb, "append(...)");
        }
        sb.append(str);
    }

    public static int c(long j4, long j5) {
        long j6 = j4 ^ j5;
        if (j6 < 0 || (((int) j6) & 1) == 0) {
            return f.g(j4, j5);
        }
        int i4 = (((int) j4) & 1) - (((int) j5) & 1);
        return u(j4) ? -i4 : i4;
    }

    public static long d(long j4) {
        if (b.a()) {
            if (s(j4)) {
                if (!new i(-4611686018426999999L, 4611686018426999999L).d(p(j4))) {
                    throw new AssertionError(p(j4) + " ns is out of nanoseconds range");
                }
            } else {
                if (!new i(-4611686018427387903L, 4611686018427387903L).d(p(j4))) {
                    throw new AssertionError(p(j4) + " ms is out of milliseconds range");
                }
                if (new i(-4611686018426L, 4611686018426L).d(p(j4))) {
                    throw new AssertionError(p(j4) + " ms is denormalized");
                }
            }
        }
        return j4;
    }

    public static boolean e(long j4, Object obj) {
        return (obj instanceof a) && j4 == ((a) obj).y();
    }

    public static final long f(long j4) {
        return u(j4) ? x(j4) : j4;
    }

    public static final int g(long j4) {
        if (t(j4)) {
            return 0;
        }
        return (int) (i(j4) % ((long) 24));
    }

    public static final long h(long j4) {
        return v(j4, d.DAYS);
    }

    public static final long i(long j4) {
        return v(j4, d.HOURS);
    }

    public static final long j(long j4) {
        return v(j4, d.MINUTES);
    }

    public static final long k(long j4) {
        return v(j4, d.SECONDS);
    }

    public static final int l(long j4) {
        if (t(j4)) {
            return 0;
        }
        return (int) (j(j4) % ((long) 60));
    }

    public static final int m(long j4) {
        if (t(j4)) {
            return 0;
        }
        boolean zR = r(j4);
        long jP = p(j4);
        return (int) (zR ? c.g(jP % ((long) 1000)) : jP % ((long) 1000000000));
    }

    public static final int n(long j4) {
        if (t(j4)) {
            return 0;
        }
        return (int) (k(j4) % ((long) 60));
    }

    private static final d o(long j4) {
        return s(j4) ? d.NANOSECONDS : d.MILLISECONDS;
    }

    private static final long p(long j4) {
        return j4 >> 1;
    }

    public static int q(long j4) {
        return Long.hashCode(j4);
    }

    private static final boolean r(long j4) {
        return (((int) j4) & 1) == 1;
    }

    private static final boolean s(long j4) {
        return (((int) j4) & 1) == 0;
    }

    public static final boolean t(long j4) {
        return j4 == f4450e || j4 == f4451f;
    }

    public static final boolean u(long j4) {
        return j4 < 0;
    }

    public static final long v(long j4, d dVar) {
        f.e(dVar, "unit");
        if (j4 == f4450e) {
            return Long.MAX_VALUE;
        }
        if (j4 == f4451f) {
            return Long.MIN_VALUE;
        }
        return e.a(p(j4), o(j4), dVar);
    }

    public static String w(long j4) {
        int i4;
        int i5;
        int i6;
        String str;
        boolean z4;
        if (j4 == 0) {
            return "0s";
        }
        if (j4 == f4450e) {
            return "Infinity";
        }
        if (j4 == f4451f) {
            return "-Infinity";
        }
        boolean zU = u(j4);
        StringBuilder sb = new StringBuilder();
        if (zU) {
            sb.append('-');
        }
        long jF = f(j4);
        long jH = h(jF);
        int iG = g(jF);
        int iL = l(jF);
        int iN = n(jF);
        int iM = m(jF);
        int i7 = 0;
        boolean z5 = jH != 0;
        boolean z6 = iG != 0;
        boolean z7 = iL != 0;
        boolean z8 = (iN == 0 && iM == 0) ? false : true;
        if (z5) {
            sb.append(jH);
            sb.append('d');
            i7 = 1;
        }
        if (z6 || (z5 && (z7 || z8))) {
            int i8 = i7 + 1;
            if (i7 > 0) {
                sb.append(' ');
            }
            sb.append(iG);
            sb.append('h');
            i7 = i8;
        }
        if (z7 || (z8 && (z6 || z5))) {
            int i9 = i7 + 1;
            if (i7 > 0) {
                sb.append(' ');
            }
            sb.append(iL);
            sb.append('m');
            i7 = i9;
        }
        if (z8) {
            int i10 = i7 + 1;
            if (i7 > 0) {
                sb.append(' ');
            }
            if (iN != 0 || z5 || z6 || z7) {
                i4 = 9;
                i5 = iN;
                i6 = iM;
                str = "s";
                z4 = false;
            } else if (iM >= 1000000) {
                i5 = iM / 1000000;
                i6 = iM % 1000000;
                i4 = 6;
                z4 = false;
                str = "ms";
            } else {
                if (iM >= 1000) {
                    i5 = iM / 1000;
                    i6 = iM % 1000;
                    i4 = 3;
                    z4 = false;
                    str = "us";
                } else {
                    sb.append(iM);
                    sb.append("ns");
                }
                i7 = i10;
            }
            a(j4, sb, i5, i6, i4, str, z4);
            i7 = i10;
        }
        if (zU && i7 > 1) {
            sb.insert(1, '(').append(')');
        }
        String string = sb.toString();
        f.d(string, "toString(...)");
        return string;
    }

    public static final long x(long j4) {
        return c.d(-p(j4), ((int) j4) & 1);
    }

    public int b(long j4) {
        return c(this.f4452b, j4);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(a aVar) {
        return b(aVar.y());
    }

    public boolean equals(Object obj) {
        return e(this.f4452b, obj);
    }

    public int hashCode() {
        return q(this.f4452b);
    }

    public String toString() {
        return w(this.f4452b);
    }

    public final /* synthetic */ long y() {
        return this.f4452b;
    }
}
