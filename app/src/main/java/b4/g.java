package b4;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

public class g implements Serializable, Comparable<g> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f2337e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f2338f = new g(new byte[0]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f2339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient int f2340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient String f2341d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(e3.d dVar) {
            this();
        }

        public static /* synthetic */ g e(a aVar, byte[] bArr, int i4, int i5, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                i4 = 0;
            }
            if ((i6 & 2) != 0) {
                i5 = b.c();
            }
            return aVar.d(bArr, i4, i5);
        }

        public final g a(String str) {
            e3.f.e(str, "<this>");
            if (!(str.length() % 2 == 0)) {
                throw new IllegalArgumentException(("Unexpected hex string: " + str).toString());
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i4 = 0; i4 < length; i4++) {
                int i5 = i4 * 2;
                bArr[i4] = (byte) ((c4.b.e(str.charAt(i5)) << 4) + c4.b.e(str.charAt(i5 + 1)));
            }
            return new g(bArr);
        }

        public final g b(String str, Charset charset) {
            e3.f.e(str, "<this>");
            e3.f.e(charset, "charset");
            byte[] bytes = str.getBytes(charset);
            e3.f.d(bytes, "getBytes(...)");
            return new g(bytes);
        }

        public final g c(String str) {
            e3.f.e(str, "<this>");
            g gVar = new g(k0.a(str));
            gVar.v(str);
            return gVar;
        }

        public final g d(byte[] bArr, int i4, int i5) {
            e3.f.e(bArr, "<this>");
            int iE = b.e(bArr, i5);
            b.b(bArr.length, i4, iE);
            return new g(v2.i.h(bArr, i4, iE + i4));
        }
    }

    public g(byte[] bArr) {
        e3.f.e(bArr, "data");
        this.f2339b = bArr;
    }

    public static /* synthetic */ g B(g gVar, int i4, int i5, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: substring");
        }
        if ((i6 & 1) != 0) {
            i4 = 0;
        }
        if ((i6 & 2) != 0) {
            i5 = b.c();
        }
        return gVar.A(i4, i5);
    }

    public static /* synthetic */ int m(g gVar, g gVar2, int i4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
        }
        if ((i5 & 2) != 0) {
            i4 = 0;
        }
        return gVar.k(gVar2, i4);
    }

    public static /* synthetic */ int r(g gVar, g gVar2, int i4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
        }
        if ((i5 & 2) != 0) {
            i4 = b.c();
        }
        return gVar.p(gVar2, i4);
    }

    public g A(int i4, int i5) {
        int iD = b.d(this, i5);
        if (!(i4 >= 0)) {
            throw new IllegalArgumentException("beginIndex < 0".toString());
        }
        if (iD <= f().length) {
            if (iD - i4 >= 0) {
                return (i4 == 0 && iD == f().length) ? this : new g(v2.i.h(f(), i4, iD));
            }
            throw new IllegalArgumentException("endIndex < beginIndex".toString());
        }
        throw new IllegalArgumentException(("endIndex > length(" + f().length + ')').toString());
    }

    public g C() {
        for (int i4 = 0; i4 < f().length; i4++) {
            byte b5 = f()[i4];
            if (b5 >= 65 && b5 <= 90) {
                byte[] bArrF = f();
                byte[] bArrCopyOf = Arrays.copyOf(bArrF, bArrF.length);
                e3.f.d(bArrCopyOf, "copyOf(...)");
                bArrCopyOf[i4] = (byte) (b5 + 32);
                for (int i5 = i4 + 1; i5 < bArrCopyOf.length; i5++) {
                    byte b6 = bArrCopyOf[i5];
                    if (b6 >= 65 && b6 <= 90) {
                        bArrCopyOf[i5] = (byte) (b6 + 32);
                    }
                }
                return new g(bArrCopyOf);
            }
        }
        return this;
    }

    public String D() {
        String strI = i();
        if (strI != null) {
            return strI;
        }
        String strC = k0.c(n());
        v(strC);
        return strC;
    }

    public void E(d dVar, int i4, int i5) {
        e3.f.e(dVar, "buffer");
        c4.b.d(this, dVar, i4, i5);
    }

    public String a() {
        return b4.a.b(f(), null, 1, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r0 < r1) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003c, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002b, code lost:
    
        if (r7 < r8) goto L13;
     */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int compareTo(g gVar) {
        e3.f.e(gVar, "other");
        int iY = y();
        int iY2 = gVar.y();
        int iMin = Math.min(iY, iY2);
        for (int i4 = 0; i4 < iMin; i4++) {
            int iE = e(i4) & 255;
            int iE2 = gVar.e(i4) & 255;
            if (iE != iE2) {
                return iE < iE2 ? -1 : 1;
            }
        }
        if (iY == iY2) {
            return 0;
        }
        return iY < iY2 ? -1 : 1;
    }

    public g c(String str) throws NoSuchAlgorithmException {
        e3.f.e(str, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        messageDigest.update(this.f2339b, 0, y());
        byte[] bArrDigest = messageDigest.digest();
        e3.f.b(bArrDigest);
        return new g(bArrDigest);
    }

    public final boolean d(g gVar) {
        e3.f.e(gVar, "suffix");
        return s(y() - gVar.y(), gVar, 0, gVar.y());
    }

    public final byte e(int i4) {
        return o(i4);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (gVar.y() == f().length && gVar.t(0, f(), 0, f().length)) {
                return true;
            }
        }
        return false;
    }

    public final byte[] f() {
        return this.f2339b;
    }

    public final int g() {
        return this.f2340c;
    }

    public int h() {
        return f().length;
    }

    public int hashCode() {
        int iG = g();
        if (iG != 0) {
            return iG;
        }
        int iHashCode = Arrays.hashCode(f());
        u(iHashCode);
        return iHashCode;
    }

    public final String i() {
        return this.f2341d;
    }

    public String j() {
        char[] cArr = new char[f().length * 2];
        int i4 = 0;
        for (byte b5 : f()) {
            int i5 = i4 + 1;
            cArr[i4] = c4.b.f()[(b5 >> 4) & 15];
            i4 = i5 + 1;
            cArr[i5] = c4.b.f()[b5 & 15];
        }
        return j3.u.h(cArr);
    }

    public final int k(g gVar, int i4) {
        e3.f.e(gVar, "other");
        return l(gVar.n(), i4);
    }

    public int l(byte[] bArr, int i4) {
        e3.f.e(bArr, "other");
        int length = f().length - bArr.length;
        int iMax = Math.max(i4, 0);
        if (iMax <= length) {
            while (!b.a(f(), iMax, bArr, 0, bArr.length)) {
                if (iMax != length) {
                    iMax++;
                }
            }
            return iMax;
        }
        return -1;
    }

    public byte[] n() {
        return f();
    }

    public byte o(int i4) {
        return f()[i4];
    }

    public final int p(g gVar, int i4) {
        e3.f.e(gVar, "other");
        return q(gVar.n(), i4);
    }

    public int q(byte[] bArr, int i4) {
        e3.f.e(bArr, "other");
        for (int iMin = Math.min(b.d(this, i4), f().length - bArr.length); -1 < iMin; iMin--) {
            if (b.a(f(), iMin, bArr, 0, bArr.length)) {
                return iMin;
            }
        }
        return -1;
    }

    public boolean s(int i4, g gVar, int i5, int i6) {
        e3.f.e(gVar, "other");
        return gVar.t(i5, f(), i4, i6);
    }

    public boolean t(int i4, byte[] bArr, int i5, int i6) {
        e3.f.e(bArr, "other");
        return i4 >= 0 && i4 <= f().length - i6 && i5 >= 0 && i5 <= bArr.length - i6 && b.a(f(), i4, bArr, i5, i6);
    }

    public String toString() {
        StringBuilder sb;
        String str;
        if (!(f().length == 0)) {
            int iC = c4.b.c(f(), 64);
            if (iC != -1) {
                String strD = D();
                String strSubstring = strD.substring(0, iC);
                e3.f.d(strSubstring, "substring(...)");
                String strT = j3.u.t(j3.u.t(j3.u.t(strSubstring, "\\", "\\\\", false, 4, null), "\n", "\\n", false, 4, null), "\r", "\\r", false, 4, null);
                if (iC < strD.length()) {
                    sb = new StringBuilder();
                    sb.append("[size=");
                    sb.append(f().length);
                    sb.append(" text=");
                    sb.append(strT);
                } else {
                    sb = new StringBuilder();
                    sb.append("[text=");
                    sb.append(strT);
                    sb.append(']');
                }
                return sb.toString();
            }
            if (f().length <= 64) {
                str = "[hex=" + j() + ']';
                return str;
            } else {
                sb = new StringBuilder();
                sb.append("[size=");
                sb.append(f().length);
                sb.append(" hex=");
                int iD = b.d(this, 64);
                if (!(iD <= f().length)) {
                    throw new IllegalArgumentException(("endIndex > length(" + f().length + ')').toString());
                }
                if (!(iD + 0 >= 0)) {
                    throw new IllegalArgumentException("endIndex < beginIndex".toString());
                }
                sb.append((iD == f().length ? this : new g(v2.i.h(f(), 0, iD))).j());
            }
            sb.append("…]");
            return sb.toString();
        }
        str = "[size=0]";
        return str;
    }

    public final void u(int i4) {
        this.f2340c = i4;
    }

    public final void v(String str) {
        this.f2341d = str;
    }

    public final g w() {
        try {
            return c("SHA-1");
        } catch (NoSuchAlgorithmException e) {
            throw new AssertionError(e);
        }
    }

    public final g x() {
        try {
            return c("SHA-256");
        } catch (NoSuchAlgorithmException e) {
            throw new AssertionError(e);
        }
    }

    public final int y() {
        return h();
    }

    public final boolean z(g gVar) {
        e3.f.e(gVar, "prefix");
        return s(0, gVar, 0, gVar.y());
    }
}
