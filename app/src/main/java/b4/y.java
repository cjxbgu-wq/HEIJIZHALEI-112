package b4;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class y implements Comparable<y> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f2393c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f2394d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f2395b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(e3.d dVar) {
            this();
        }

        public static /* synthetic */ y c(a aVar, File file, boolean z4, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                z4 = false;
            }
            return aVar.a(file, z4);
        }

        public static /* synthetic */ y d(a aVar, String str, boolean z4, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                z4 = false;
            }
            return aVar.b(str, z4);
        }

        public final y a(File file, boolean z4) {
            e3.f.e(file, "<this>");
            String string = file.toString();
            e3.f.d(string, "toString(...)");
            return b(string, z4);
        }

        public final y b(String str, boolean z4) {
            e3.f.e(str, "<this>");
            return c4.c.k(str, z4);
        }
    }

    static {
        String str = File.separator;
        e3.f.d(str, "separator");
        f2394d = str;
    }

    public y(g gVar) {
        e3.f.e(gVar, "bytes");
        this.f2395b = gVar;
    }

    public static /* synthetic */ y l(y yVar, y yVar2, boolean z4, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            z4 = false;
        }
        return yVar.j(yVar2, z4);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(y yVar) {
        e3.f.e(yVar, "other");
        return b().compareTo(yVar.b());
    }

    public final g b() {
        return this.f2395b;
    }

    public final y c() {
        int iO = c4.c.o(this);
        if (iO == -1) {
            return null;
        }
        return new y(b().A(0, iO));
    }

    public final List<g> d() {
        ArrayList arrayList = new ArrayList();
        int iO = c4.c.o(this);
        if (iO == -1) {
            iO = 0;
        } else if (iO < b().y() && b().e(iO) == 92) {
            iO++;
        }
        int iY = b().y();
        int i4 = iO;
        while (iO < iY) {
            if (b().e(iO) == 47 || b().e(iO) == 92) {
                arrayList.add(b().A(i4, iO));
                i4 = iO + 1;
            }
            iO++;
        }
        if (i4 < b().y()) {
            arrayList.add(b().A(i4, b().y()));
        }
        return arrayList;
    }

    public final boolean e() {
        return c4.c.o(this) != -1;
    }

    public boolean equals(Object obj) {
        return (obj instanceof y) && e3.f.a(((y) obj).b(), b());
    }

    public final String f() {
        return g().D();
    }

    public final g g() {
        int iL = c4.c.l(this);
        if (iL != -1) {
            return g.B(b(), iL + 1, 0, 2, null);
        }
        return (n() == null || b().y() != 2) ? b() : g.f2338f;
    }

    public final y h() {
        y yVar;
        if (e3.f.a(b(), c4.c.f2459d) || e3.f.a(b(), c4.c.f2456a) || e3.f.a(b(), c4.c.f2457b) || c4.c.n(this)) {
            return null;
        }
        int iL = c4.c.l(this);
        if (iL != 2 || n() == null) {
            if (iL == 1 && b().z(c4.c.f2457b)) {
                return null;
            }
            if (iL != -1 || n() == null) {
                if (iL == -1) {
                    return new y(c4.c.f2459d);
                }
                if (iL != 0) {
                    return new y(g.B(b(), 0, iL, 1, null));
                }
                yVar = new y(g.B(b(), 0, 1, 1, null));
            } else {
                if (b().y() == 2) {
                    return null;
                }
                yVar = new y(g.B(b(), 0, 2, 1, null));
            }
        } else {
            if (b().y() == 3) {
                return null;
            }
            yVar = new y(g.B(b(), 0, 3, 1, null));
        }
        return yVar;
    }

    public int hashCode() {
        return b().hashCode();
    }

    public final y i(y yVar) {
        e3.f.e(yVar, "other");
        if (!e3.f.a(c(), yVar.c())) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + yVar).toString());
        }
        List<g> listD = d();
        List<g> listD2 = yVar.d();
        int iMin = Math.min(listD.size(), listD2.size());
        int i4 = 0;
        while (i4 < iMin && e3.f.a(listD.get(i4), listD2.get(i4))) {
            i4++;
        }
        if (i4 == iMin && b().y() == yVar.b().y()) {
            return a.d(f2393c, ".", false, 1, null);
        }
        if (!(listD2.subList(i4, listD2.size()).indexOf(c4.c.f2460e) == -1)) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + yVar).toString());
        }
        d dVar = new d();
        g gVarM = c4.c.m(yVar);
        if (gVarM == null && (gVarM = c4.c.m(this)) == null) {
            gVarM = c4.c.s(f2394d);
        }
        int size = listD2.size();
        for (int i5 = i4; i5 < size; i5++) {
            dVar.A(c4.c.f2460e);
            dVar.A(gVarM);
        }
        int size2 = listD.size();
        while (i4 < size2) {
            dVar.A(listD.get(i4));
            dVar.A(gVarM);
            i4++;
        }
        return c4.c.q(dVar, false);
    }

    public final y j(y yVar, boolean z4) {
        e3.f.e(yVar, "child");
        return c4.c.j(this, yVar, z4);
    }

    public final y k(String str) {
        e3.f.e(str, "child");
        return c4.c.j(this, c4.c.q(new d().x(str), false), false);
    }

    public final File m() {
        return new File(toString());
    }

    public final Character n() {
        boolean z4 = false;
        if (g.m(b(), c4.c.f2456a, 0, 2, null) != -1 || b().y() < 2 || b().e(1) != 58) {
            return null;
        }
        char cE = (char) b().e(0);
        if (!('a' <= cE && cE < '{')) {
            if ('A' <= cE && cE < '[') {
                z4 = true;
            }
            if (!z4) {
                return null;
            }
        }
        return Character.valueOf(cE);
    }

    public String toString() {
        return b().D();
    }
}
