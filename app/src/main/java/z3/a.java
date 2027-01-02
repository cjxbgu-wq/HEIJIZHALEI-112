package z3;

import b4.j;
import b4.t;
import b4.y;
import e3.d;
import e3.f;
import i3.i;
import j3.v;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import m3.p;
import u2.l;
import v2.n;
import v2.o;
import v2.w;
import w3.h;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0101a f6693g = new C0101a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final y f6694h = y.a.d(y.f2393c, "/okhttp3/internal/publicsuffix/" + a.class.getSimpleName() + ".gz", false, 1, null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte[] f6695i = {42};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final List<String> f6696j = n.d("*");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final a f6697k = new a(0 == true ? 1 : 0, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y f6698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f6699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f6700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CountDownLatch f6701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f6702e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f6703f;

    /* JADX INFO: renamed from: z3.a$a, reason: collision with other inner class name */
    public static final class C0101a {
        private C0101a() {
        }

        public /* synthetic */ C0101a(d dVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b(byte[] bArr, byte[][] bArr2, int i4) {
            int i5;
            boolean z4;
            int iB;
            int iB2;
            int length = bArr.length;
            int i6 = 0;
            while (i6 < length) {
                int i7 = (i6 + length) / 2;
                while (i7 > -1 && bArr[i7] != 10) {
                    i7--;
                }
                int i8 = i7 + 1;
                int i9 = 1;
                while (true) {
                    i5 = i8 + i9;
                    if (bArr[i5] == 10) {
                        break;
                    }
                    i9++;
                }
                int i10 = i5 - i8;
                int i11 = i4;
                boolean z5 = false;
                int i12 = 0;
                int i13 = 0;
                while (true) {
                    if (z5) {
                        iB = 46;
                        z4 = false;
                    } else {
                        z4 = z5;
                        iB = p.b(bArr2[i11][i12], 255);
                    }
                    iB2 = iB - p.b(bArr[i8 + i13], 255);
                    if (iB2 != 0) {
                        break;
                    }
                    i13++;
                    i12++;
                    if (i13 == i10) {
                        break;
                    }
                    if (bArr2[i11].length != i12) {
                        z5 = z4;
                    } else {
                        if (i11 == bArr2.length - 1) {
                            break;
                        }
                        i11++;
                        i12 = -1;
                        z5 = true;
                    }
                }
                if (iB2 >= 0) {
                    if (iB2 <= 0) {
                        int i14 = i10 - i13;
                        int length2 = bArr2[i11].length - i12;
                        int length3 = bArr2.length;
                        for (int i15 = i11 + 1; i15 < length3; i15++) {
                            length2 += bArr2[i15].length;
                        }
                        if (length2 >= i14) {
                            if (length2 <= i14) {
                                return new String(bArr, i8, i10, j3.d.f4249b);
                            }
                        }
                    }
                    i6 = i5 + 1;
                }
                length = i8 - 1;
            }
            return null;
        }

        public final a c() {
            return a.f6697k;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public a(y yVar, j jVar) {
        f.e(yVar, "path");
        f.e(jVar, "fileSystem");
        this.f6698a = yVar;
        this.f6699b = jVar;
        this.f6700c = new AtomicBoolean(false);
        this.f6701d = new CountDownLatch(1);
    }

    public /* synthetic */ a(y yVar, j jVar, int i4, d dVar) {
        this((i4 & 1) != 0 ? f6694h : yVar, (i4 & 2) != 0 ? j.f2365d : jVar);
    }

    private final List<String> b(List<String> list) {
        String str;
        String strB;
        String str2;
        List<String> listI;
        List<String> listI2;
        if (this.f6700c.get() || !this.f6700c.compareAndSet(false, true)) {
            try {
                this.f6701d.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            e();
        }
        if (!(this.f6702e != null)) {
            throw new IllegalStateException(("Unable to load " + f6694h + " resource from the classpath.").toString());
        }
        int size = list.size();
        byte[][] bArr = new byte[size][];
        for (int i4 = 0; i4 < size; i4++) {
            byte[] bytes = list.get(i4).getBytes(j3.d.f4249b);
            f.d(bytes, "getBytes(...)");
            bArr[i4] = bytes;
        }
        int i5 = 0;
        while (true) {
            str = null;
            if (i5 >= size) {
                strB = null;
                break;
            }
            C0101a c0101a = f6693g;
            byte[] bArr2 = this.f6702e;
            if (bArr2 == null) {
                f.o("publicSuffixListBytes");
                bArr2 = null;
            }
            strB = c0101a.b(bArr2, bArr, i5);
            if (strB != null) {
                break;
            }
            i5++;
        }
        if (size <= 1) {
            str2 = null;
            break;
        }
        byte[][] bArr3 = (byte[][]) bArr.clone();
        int length = bArr3.length - 1;
        int i6 = 0;
        while (true) {
            if (i6 >= length) {
                str2 = null;
                break;
            }
            bArr3[i6] = f6695i;
            C0101a c0101a2 = f6693g;
            byte[] bArr4 = this.f6702e;
            if (bArr4 == null) {
                f.o("publicSuffixListBytes");
                bArr4 = null;
            }
            String strB2 = c0101a2.b(bArr4, bArr3, i6);
            if (strB2 != null) {
                str2 = strB2;
                break;
            }
            i6++;
        }
        if (str2 != null) {
            int i7 = size - 1;
            for (int i8 = 0; i8 < i7; i8++) {
                C0101a c0101a3 = f6693g;
                byte[] bArr5 = this.f6703f;
                if (bArr5 == null) {
                    f.o("publicSuffixExceptionListBytes");
                    bArr5 = null;
                }
                String strB3 = c0101a3.b(bArr5, bArr, i8);
                if (strB3 != null) {
                    str = strB3;
                    break;
                }
            }
        }
        if (str != null) {
            return v.i0('!' + str, new char[]{'.'}, false, 0, 6, null);
        }
        if (strB == null && str2 == null) {
            return f6696j;
        }
        if (strB == null || (listI = v.i0(strB, new char[]{'.'}, false, 0, 6, null)) == null) {
            listI = o.i();
        }
        if (str2 == null || (listI2 = v.i0(str2, new char[]{'.'}, false, 0, 6, null)) == null) {
            listI2 = o.i();
        }
        return listI.size() > listI2.size() ? listI : listI2;
    }

    private final void d() {
        try {
            b4.f fVarB = t.b(new b4.n(this.f6699b.b(this.f6698a)));
            try {
                byte[] bArrC = fVarB.C(fVarB.s());
                byte[] bArrC2 = fVarB.C(fVarB.s());
                l lVar = l.f6223a;
                c3.a.a(fVarB, null);
                synchronized (this) {
                    f.b(bArrC);
                    this.f6702e = bArrC;
                    f.b(bArrC2);
                    this.f6703f = bArrC2;
                }
                this.f6701d.countDown();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    c3.a.a(fVarB, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            this.f6701d.countDown();
            throw th3;
        }
    }

    private final void e() {
        boolean z4 = false;
        while (true) {
            try {
                try {
                    d();
                    break;
                } catch (InterruptedIOException unused) {
                    Thread.interrupted();
                    z4 = true;
                } catch (IOException e4) {
                    h.f6456a.g().j("Failed to read public suffix list", 5, e4);
                    if (z4) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                if (z4) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z4) {
            Thread.currentThread().interrupt();
        }
    }

    private final List<String> f(String str) {
        List<String> listI0 = v.i0(str, new char[]{'.'}, false, 0, 6, null);
        return f.a(w.F(listI0), "") ? w.y(listI0, 1) : listI0;
    }

    public final String c(String str) {
        f.e(str, "domain");
        String unicode = IDN.toUnicode(str);
        f.b(unicode);
        List<String> listF = f(unicode);
        List<String> listB = b(listF);
        if (listF.size() == listB.size() && listB.get(0).charAt(0) != '!') {
            return null;
        }
        char cCharAt = listB.get(0).charAt(0);
        int size = listF.size();
        int size2 = listB.size();
        if (cCharAt != '!') {
            size2++;
        }
        return i.e(i.b(w.x(f(str)), size - size2), ".", null, null, 0, null, null, 62, null);
    }
}
