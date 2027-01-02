package c4;

import b4.y;
import java.io.IOException;
import java.util.ArrayList;
import v2.t;
import v2.w;

public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b4.g f2456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b4.g f2457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b4.g f2458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b4.g f2459d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b4.g f2460e;

    static {
        b4.g.a aVar = b4.g.f2337e;
        f2456a = aVar.c("/");
        f2457b = aVar.c("\\");
        f2458c = aVar.c("/\\");
        f2459d = aVar.c(".");
        f2460e = aVar.c("..");
    }

    public static final y j(y yVar, y yVar2, boolean z4) {
        e3.f.e(yVar, "<this>");
        e3.f.e(yVar2, "child");
        if (yVar2.e() || yVar2.n() != null) {
            return yVar2;
        }
        b4.g gVarM = m(yVar);
        if (gVarM == null && (gVarM = m(yVar2)) == null) {
            gVarM = s(y.f2394d);
        }
        b4.d dVar = new b4.d();
        dVar.A(yVar.b());
        if (dVar.c0() > 0) {
            dVar.A(gVarM);
        }
        dVar.A(yVar2.b());
        return q(dVar, z4);
    }

    public static final y k(String str, boolean z4) {
        e3.f.e(str, "<this>");
        return q(new b4.d().x(str), z4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int l(y yVar) {
        int iR = b4.g.r(yVar.b(), f2456a, 0, 2, null);
        return iR != -1 ? iR : b4.g.r(yVar.b(), f2457b, 0, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b4.g m(y yVar) {
        b4.g gVarB = yVar.b();
        b4.g gVar = f2456a;
        if (b4.g.m(gVarB, gVar, 0, 2, null) != -1) {
            return gVar;
        }
        b4.g gVarB2 = yVar.b();
        b4.g gVar2 = f2457b;
        if (b4.g.m(gVarB2, gVar2, 0, 2, null) != -1) {
            return gVar2;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(y yVar) {
        return yVar.b().d(f2460e) && (yVar.b().y() == 2 || yVar.b().s(yVar.b().y() + (-3), f2456a, 0, 1) || yVar.b().s(yVar.b().y() + (-3), f2457b, 0, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int o(y yVar) {
        if (yVar.b().y() == 0) {
            return -1;
        }
        boolean z4 = false;
        if (yVar.b().e(0) == 47) {
            return 1;
        }
        if (yVar.b().e(0) == 92) {
            if (yVar.b().y() <= 2 || yVar.b().e(1) != 92) {
                return 1;
            }
            int iK = yVar.b().k(f2457b, 2);
            return iK == -1 ? yVar.b().y() : iK;
        }
        if (yVar.b().y() <= 2 || yVar.b().e(1) != 58 || yVar.b().e(2) != 92) {
            return -1;
        }
        char cE = (char) yVar.b().e(0);
        if ('a' <= cE && cE < '{') {
            return 3;
        }
        if ('A' <= cE && cE < '[') {
            z4 = true;
        }
        return !z4 ? -1 : 3;
    }

    private static final boolean p(b4.d dVar, b4.g gVar) {
        if (!e3.f.a(gVar, f2457b) || dVar.c0() < 2 || dVar.N(1L) != 58) {
            return false;
        }
        char cN = (char) dVar.N(0L);
        if (!('a' <= cN && cN < '{')) {
            if (!('A' <= cN && cN < '[')) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0106 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0088  */
    /* JADX WARN: Code duplicated, block: B:35:0x008c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0098  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:66:0x0101 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x0103  */
    /* JADX WARN: Code duplicated, block: B:71:0x011c  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x00b8 A[SYNTHETIC] */
    public static final y q(b4.d dVar, boolean z4) {
        try {
            return q0(dVar, z4);
        } catch (IOException e) {
            throw e3.Throwables.sneaky(e);
        }
    }

    private static final y q0(b4.d dVar, boolean z4) throws IOException {
        b4.g gVar;
        boolean z5;
        ArrayList arrayList;
        int size;
        long jP;
        b4.g gVarL;
        b4.g gVar2;
        e3.f.e(dVar, "<this>");
        b4.d dVar2 = new b4.d();
        b4.g gVarR = null;
        int i4 = 0;
        while (true) {
            if (!dVar.R(0L, f2456a)) {
                gVar = f2457b;
                if (!dVar.R(0L, gVar)) {
                    break;
                }
            }
            byte bH = dVar.H();
            if (gVarR == null) {
                gVarR = r(bH);
            }
            i4++;
        }
        boolean z6 = i4 >= 2 && e3.f.a(gVarR, gVar);
        if (!z6) {
            if (i4 > 0) {
                e3.f.b(gVarR);
            } else {
                long jP2 = dVar.P(f2458c);
                if (gVarR == null) {
                    gVarR = jP2 == -1 ? s(y.f2394d) : r(dVar.N(jP2));
                }
                if (p(dVar, gVarR)) {
                    if (jP2 == 2) {
                        dVar2.F(dVar, 3L);
                    } else {
                        dVar2.F(dVar, 2L);
                    }
                }
            }
            if (dVar2.c0() > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            arrayList = new ArrayList();
            while (!dVar.z()) {
                jP = dVar.P(f2458c);
                if (jP == -1) {
                    gVarL = dVar.V();
                } else {
                    gVarL = dVar.l(jP);
                    dVar.H();
                }
                gVar2 = f2460e;
                if (e3.f.a(gVarL, gVar2)) {
                    if (z5 || !arrayList.isEmpty()) {
                        if (z4 || (!z5 && (arrayList.isEmpty() || e3.f.a(w.F(arrayList), gVar2)))) {
                            arrayList.add(gVarL);
                        } else if (!z6 || arrayList.size() != 1) {
                            t.w(arrayList);
                        }
                    }
                } else if (e3.f.a(gVarL, f2459d) && !e3.f.a(gVarL, b4.g.f2338f)) {
                    arrayList.add(gVarL);
                }
            }
            size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                if (i5 > 0) {
                    dVar2.A(gVarR);
                }
                dVar2.A((b4.g) arrayList.get(i5));
            }
            if (dVar2.c0() == 0) {
                dVar2.A(f2459d);
            }
            return new y(dVar2.V());
        }
        e3.f.b(gVarR);
        dVar2.A(gVarR);
        dVar2.A(gVarR);
        if (dVar2.c0() > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        arrayList = new ArrayList();
        while (!dVar.z()) {
            jP = dVar.P(f2458c);
            if (jP == -1) {
                gVarL = dVar.V();
            } else {
                gVarL = dVar.l(jP);
                dVar.H();
            }
            gVar2 = f2460e;
            if (e3.f.a(gVarL, gVar2)) {
                if (z5) {
                }
                if (z4) {
                }
                arrayList.add(gVarL);
            } else if (e3.f.a(gVarL, f2459d)) {
            }
        }
        size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (i5 > 0) {
                dVar2.A(gVarR);
            }
            dVar2.A((b4.g) arrayList.get(i5));
        }
        if (dVar2.c0() == 0) {
            dVar2.A(f2459d);
        }
        return new y(dVar2.V());
    }

    private static final b4.g r(byte b5) {
        if (b5 == 47) {
            return f2456a;
        }
        if (b5 == 92) {
            return f2457b;
        }
        throw new IllegalArgumentException("not a directory separator: " + ((int) b5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b4.g s(String str) {
        if (e3.f.a(str, "/")) {
            return f2456a;
        }
        if (e3.f.a(str, "\\")) {
            return f2457b;
        }
        throw new IllegalArgumentException("not a directory separator: " + str);
    }
}
