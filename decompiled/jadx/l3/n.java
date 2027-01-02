package l3;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class n {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f4755k = new a(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Pattern f4756l = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Pattern f4757m = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Pattern f4758n = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Pattern f4759o = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f4762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f4763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f4764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f4765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f4766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f4767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f4768i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f4769j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(e3.d dVar) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:30:0x0043  */
        private final int a(String str, int i4, int i5, boolean z4) {
            boolean z5;
            while (i4 < i5) {
                char cCharAt = str.charAt(i4);
                if ((cCharAt >= ' ' || cCharAt == '\t') && cCharAt < 127) {
                    if (!('0' <= cCharAt && cCharAt < ':')) {
                        if (!('a' <= cCharAt && cCharAt < '{')) {
                            z5 = ('A' <= cCharAt && cCharAt < '[') || cCharAt == ':';
                        }
                    }
                }
                if (z5 == (!z4)) {
                    return i4;
                }
                i4++;
            }
            return i5;
        }

        private final boolean b(String str, String str2) {
            if (e3.f.a(str, str2)) {
                return true;
            }
            return j3.u.k(str, str2, false, 2, null) && str.charAt((str.length() - str2.length()) - 1) == '.' && !m3.i.a(str);
        }

        private final String f(String str) throws EOFException {
            if (!(!j3.u.k(str, ".", false, 2, null))) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            String strK = m3.i.k(j3.v.d0(str, "."));
            if (strK != null) {
                return strK;
            }
            throw new IllegalArgumentException();
        }

        private final long g(String str, int i4, int i5) {
            int iA = a(str, i4, i5, false);
            Matcher matcher = n.f4759o.matcher(str);
            int i6 = -1;
            int i7 = -1;
            int i8 = -1;
            int iN = -1;
            int i9 = -1;
            int i10 = -1;
            while (iA < i5) {
                int iA2 = a(str, iA + 1, i5, true);
                matcher.region(iA, iA2);
                if (i7 == -1 && matcher.usePattern(n.f4759o).matches()) {
                    String strGroup = matcher.group(1);
                    e3.f.d(strGroup, "group(...)");
                    i7 = Integer.parseInt(strGroup);
                    String strGroup2 = matcher.group(2);
                    e3.f.d(strGroup2, "group(...)");
                    i9 = Integer.parseInt(strGroup2);
                    String strGroup3 = matcher.group(3);
                    e3.f.d(strGroup3, "group(...)");
                    i10 = Integer.parseInt(strGroup3);
                } else if (i8 == -1 && matcher.usePattern(n.f4758n).matches()) {
                    String strGroup4 = matcher.group(1);
                    e3.f.d(strGroup4, "group(...)");
                    i8 = Integer.parseInt(strGroup4);
                } else if (iN == -1 && matcher.usePattern(n.f4757m).matches()) {
                    String strGroup5 = matcher.group(1);
                    e3.f.d(strGroup5, "group(...)");
                    Locale locale = Locale.US;
                    e3.f.d(locale, "US");
                    String lowerCase = strGroup5.toLowerCase(locale);
                    e3.f.d(lowerCase, "toLowerCase(...)");
                    String strPattern = n.f4757m.pattern();
                    e3.f.d(strPattern, "pattern(...)");
                    iN = j3.v.N(strPattern, lowerCase, 0, false, 6, null) / 4;
                } else if (i6 == -1 && matcher.usePattern(n.f4756l).matches()) {
                    String strGroup6 = matcher.group(1);
                    e3.f.d(strGroup6, "group(...)");
                    i6 = Integer.parseInt(strGroup6);
                }
                iA = a(str, iA2 + 1, i5, false);
            }
            if (70 <= i6 && i6 < 100) {
                i6 += 1900;
            }
            if (i6 >= 0 && i6 < 70) {
                i6 += 2000;
            }
            if (!(i6 >= 1601)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (!(iN != -1)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (!(1 <= i8 && i8 < 32)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (!(i7 >= 0 && i7 < 24)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (!(i9 >= 0 && i9 < 60)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (!(i10 >= 0 && i10 < 60)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar(m3.s.f5212d);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, i6);
            gregorianCalendar.set(2, iN - 1);
            gregorianCalendar.set(5, i8);
            gregorianCalendar.set(11, i7);
            gregorianCalendar.set(12, i9);
            gregorianCalendar.set(13, i10);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTimeInMillis();
        }

        private final long h(String str) {
            try {
                long j4 = Long.parseLong(str);
                if (j4 <= 0) {
                    return Long.MIN_VALUE;
                }
                return j4;
            } catch (NumberFormatException e4) {
                if (new j3.j("-?\\d+").b(str)) {
                    return j3.u.x(str, "-", false, 2, null) ? Long.MIN_VALUE : Long.MAX_VALUE;
                }
                throw e4;
            }
        }

        public final n c(v vVar, String str) {
            e3.f.e(vVar, "url");
            e3.f.e(str, "setCookie");
            return d(System.currentTimeMillis(), vVar, str);
        }

        /* JADX WARN: Code duplicated, block: B:49:0x0106 A[PHI: r1
  0x0106: PHI (r1v24 long) = (r1v8 long), (r1v12 long) binds: [B:48:0x0104, B:59:0x0130] A[DONT_GENERATE, DONT_INLINE]] */
        public final n d(long j4, v vVar, String str) {
            long j5;
            long j6;
            n nVar;
            String str2;
            String str3;
            e3.f.e(vVar, "url");
            e3.f.e(str, "setCookie");
            int iJ = m3.p.j(str, ';', 0, 0, 6, null);
            int iJ2 = m3.p.j(str, '=', 0, iJ, 2, null);
            if (iJ2 == iJ) {
                return null;
            }
            String strG = m3.p.G(str, 0, iJ2, 1, null);
            if ((strG.length() == 0) || m3.p.q(strG) != -1) {
                return null;
            }
            String strF = m3.p.F(str, iJ2 + 1, iJ);
            if (m3.p.q(strF) != -1) {
                return null;
            }
            int i4 = iJ + 1;
            int length = str.length();
            String strF2 = null;
            String str4 = null;
            String str5 = null;
            boolean z4 = false;
            boolean z5 = false;
            boolean z6 = false;
            boolean z7 = true;
            long jH = -1;
            long jG = 253402300799999L;
            while (i4 < length) {
                int iH = m3.p.h(str, ';', i4, length);
                int iH2 = m3.p.h(str, '=', i4, iH);
                String strF3 = m3.p.F(str, i4, iH2);
                String strF4 = iH2 < iH ? m3.p.F(str, iH2 + 1, iH) : "";
                if (j3.u.l(strF3, "expires", true)) {
                    try {
                        jG = g(strF4, 0, strF4.length());
                        z6 = true;
                    } catch (NumberFormatException | IllegalArgumentException unused) {
                    }
                } else if (j3.u.l(strF3, "max-age", true)) {
                    jH = h(strF4);
                    z6 = true;
                } else if (j3.u.l(strF3, "domain", true)) {
                    strF2 = f(strF4);
                    z7 = false;
                } else if (j3.u.l(strF3, "path", true)) {
                    str5 = strF4;
                } else if (j3.u.l(strF3, "secure", true)) {
                    z4 = true;
                } else if (j3.u.l(strF3, "httponly", true)) {
                    z5 = true;
                } else if (j3.u.l(strF3, "samesite", true)) {
                    str4 = strF4;
                }
                i4 = iH + 1;
            }
            long j7 = Long.MIN_VALUE;
            if (jH == Long.MIN_VALUE) {
                j5 = j7;
            } else if (jH != -1) {
                j7 = j4 + (jH <= 9223372036854775L ? jH * ((long) 1000) : Long.MAX_VALUE);
                if (j7 >= j4) {
                    j6 = 253402300799999L;
                    if (j7 <= 253402300799999L) {
                        j5 = j7;
                    }
                } else {
                    j6 = 253402300799999L;
                }
                j5 = j6;
            } else {
                j5 = jG;
            }
            String strJ = vVar.j();
            if (strF2 == null) {
                str2 = strJ;
                nVar = null;
            } else {
                if (!b(strJ, strF2)) {
                    return null;
                }
                nVar = null;
                str2 = strF2;
            }
            if (strJ.length() != str2.length() && z3.a.f6693g.c().c(str2) == null) {
                return nVar;
            }
            String strSubstring = "/";
            String str6 = str5;
            if (str6 == null || !j3.u.x(str6, "/", false, 2, nVar)) {
                String strC = vVar.c();
                int iR = j3.v.R(strC, '/', 0, false, 6, null);
                if (iR != 0) {
                    strSubstring = strC.substring(0, iR);
                    e3.f.d(strSubstring, "substring(...)");
                }
                str3 = strSubstring;
            } else {
                str3 = str6;
            }
            return new n(strG, strF, j5, str2, str3, z4, z5, z6, z7, str4, null);
        }

        public final List<n> e(v vVar, u uVar) {
            e3.f.e(vVar, "url");
            e3.f.e(uVar, "headers");
            List<String> listF = uVar.f("Set-Cookie");
            int size = listF.size();
            ArrayList arrayList = null;
            for (int i4 = 0; i4 < size; i4++) {
                n nVarC = c(vVar, listF.get(i4));
                if (nVarC != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(nVarC);
                }
            }
            if (arrayList == null) {
                return v2.o.i();
            }
            List<n> listUnmodifiableList = Collections.unmodifiableList(arrayList);
            e3.f.b(listUnmodifiableList);
            return listUnmodifiableList;
        }
    }

    private n(String str, String str2, long j4, String str3, String str4, boolean z4, boolean z5, boolean z6, boolean z7, String str5) {
        this.f4760a = str;
        this.f4761b = str2;
        this.f4762c = j4;
        this.f4763d = str3;
        this.f4764e = str4;
        this.f4765f = z4;
        this.f4766g = z5;
        this.f4767h = z6;
        this.f4768i = z7;
        this.f4769j = str5;
    }

    public /* synthetic */ n(String str, String str2, long j4, String str3, String str4, boolean z4, boolean z5, boolean z6, boolean z7, String str5, e3.d dVar) {
        this(str, str2, j4, str3, str4, z4, z5, z6, z7, str5);
    }

    public final String e() {
        return this.f4760a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (e3.f.a(nVar.f4760a, this.f4760a) && e3.f.a(nVar.f4761b, this.f4761b) && nVar.f4762c == this.f4762c && e3.f.a(nVar.f4763d, this.f4763d) && e3.f.a(nVar.f4764e, this.f4764e) && nVar.f4765f == this.f4765f && nVar.f4766g == this.f4766g && nVar.f4767h == this.f4767h && nVar.f4768i == this.f4768i && e3.f.a(nVar.f4769j, this.f4769j)) {
                return true;
            }
        }
        return false;
    }

    public final String f(boolean z4) {
        String strB;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f4760a);
        sb.append('=');
        sb.append(this.f4761b);
        if (this.f4767h) {
            if (this.f4762c == Long.MIN_VALUE) {
                strB = "; max-age=0";
            } else {
                sb.append("; expires=");
                strB = r3.c.b(new Date(this.f4762c));
            }
            sb.append(strB);
        }
        if (!this.f4768i) {
            sb.append("; domain=");
            if (z4) {
                sb.append(".");
            }
            sb.append(this.f4763d);
        }
        sb.append("; path=");
        sb.append(this.f4764e);
        if (this.f4765f) {
            sb.append("; secure");
        }
        if (this.f4766g) {
            sb.append("; httponly");
        }
        if (this.f4769j != null) {
            sb.append("; samesite=");
            sb.append(this.f4769j);
        }
        String string = sb.toString();
        e3.f.d(string, "toString(...)");
        return string;
    }

    public final String g() {
        return this.f4761b;
    }

    @IgnoreJRERequirement
    public int hashCode() {
        int iHashCode = (((((((((((((((((527 + this.f4760a.hashCode()) * 31) + this.f4761b.hashCode()) * 31) + Long.hashCode(this.f4762c)) * 31) + this.f4763d.hashCode()) * 31) + this.f4764e.hashCode()) * 31) + Boolean.hashCode(this.f4765f)) * 31) + Boolean.hashCode(this.f4766g)) * 31) + Boolean.hashCode(this.f4767h)) * 31) + Boolean.hashCode(this.f4768i)) * 31;
        String str = this.f4769j;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return f(false);
    }
}
