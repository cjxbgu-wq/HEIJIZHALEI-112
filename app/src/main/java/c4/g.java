package c4;

import b4.g0;
import b4.j;
import b4.t;
import b4.y;
import j3.u;
import j3.v;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import v2.w;

public final class g extends j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final a f2467h = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final y f2468i = y.a.d(y.f2393c, "/", false, 1, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ClassLoader f2469e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final j f2470f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final u2.c f2471g;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(e3.d dVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean b(y yVar) {
            return !u.j(yVar.f(), ".class", true);
        }
    }

    final class b extends e3.g implements d3.a<List<? extends u2.g<? extends j, ? extends y>>> {
        b() {
            super(0);
        }

        @Override // d3.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final List<u2.g<j, y>> d() {
            g gVar = g.this;
            try {
                return gVar.h(gVar.f2469e);
            } catch (IOException e) {
                throw e3.Throwables.sneaky(e);
            }
        }
    }

    static final class c extends e3.g implements d3.b<h, Boolean> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f2473c = new c();

        c() {
            super(1);
        }

        @Override // d3.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Boolean b(h hVar) {
            e3.f.e(hVar, "entry");
            return Boolean.valueOf(g.f2467h.b(hVar.a()));
        }
    }

    public g(ClassLoader classLoader, boolean z4, j jVar) {
        e3.f.e(classLoader, "classLoader");
        e3.f.e(jVar, "systemFileSystem");
        this.f2469e = classLoader;
        this.f2470f = jVar;
        this.f2471g = u2.e.a(new b());
        if (z4) {
            g().size();
        }
    }

    public /* synthetic */ g(ClassLoader classLoader, boolean z4, j jVar, int i4, e3.d dVar) {
        this(classLoader, z4, (i4 & 4) != 0 ? j.f2363b : jVar);
    }

    private final y f(y yVar) {
        return f2468i.j(yVar, true);
    }

    private final List<u2.g<j, y>> g() {
        return (List) this.f2471g.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<u2.g<j, y>> h(ClassLoader classLoader) throws IOException {
        Enumeration<URL> resources = classLoader.getResources("");
        e3.f.d(resources, "getResources(...)");
        ArrayList<URL> list = Collections.list(resources);
        e3.f.d(list, "list(...)");
        ArrayList arrayList = new ArrayList();
        for (URL url : list) {
            e3.f.b(url);
            u2.g<j, y> gVarI = i(url);
            if (gVarI != null) {
                arrayList.add(gVarI);
            }
        }
        Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
        e3.f.d(resources2, "getResources(...)");
        ArrayList<URL> list2 = Collections.list(resources2);
        e3.f.d(list2, "list(...)");
        ArrayList arrayList2 = new ArrayList();
        for (URL url2 : list2) {
            e3.f.b(url2);
            u2.g<j, y> gVarJ = j(url2);
            if (gVarJ != null) {
                arrayList2.add(gVarJ);
            }
        }
        return w.G(arrayList, arrayList2);
    }

    private final u2.g<j, y> i(URL url) {
        if (e3.f.a(url.getProtocol(), "file")) {
            try {
                return u2.i.a(this.f2470f, y.a.c(y.f2393c, new File(url.toURI()), false, 1, null));
            } catch (URISyntaxException e) {
                throw e3.Throwables.sneaky(e);
            }
        }
        return null;
    }

    private final u2.g<j, y> j(URL url) throws IOException {
        int iS;
        String string = url.toString();
        e3.f.d(string, "toString(...)");
        if (!u.x(string, "jar:file:", false, 2, null) || (iS = v.S(string, "!", 0, false, 6, null)) == -1) {
            return null;
        }
        y.a aVar = y.f2393c;
        String strSubstring = string.substring(4, iS);
        e3.f.d(strSubstring, "substring(...)");
        return u2.i.a(i.d(y.a.c(aVar, new File(URI.create(strSubstring)), false, 1, null), this.f2470f, c.f2473c), f2468i);
    }

    private final String k(y yVar) {
        return f(yVar).i(f2468i).toString();
    }

    @Override // b4.j
    public b4.h a(y yVar) throws FileNotFoundException {
        e3.f.e(yVar, "file");
        if (!f2467h.b(yVar)) {
            throw new FileNotFoundException("file not found: " + yVar);
        }
        String strK = k(yVar);
        for (u2.g<j, y> gVar : g()) {
            try {
                return gVar.a().a(gVar.b().k(strK));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException("file not found: " + yVar);
    }

    @Override // b4.j
    public g0 b(y yVar) throws FileNotFoundException {
        g0 g0VarF;
        e3.f.e(yVar, "file");
        if (!f2467h.b(yVar)) {
            throw new FileNotFoundException("file not found: " + yVar);
        }
        y yVar2 = f2468i;
        InputStream resourceAsStream = this.f2469e.getResourceAsStream(y.l(yVar2, yVar, false, 2, null).i(yVar2).toString());
        if (resourceAsStream != null && (g0VarF = t.f(resourceAsStream)) != null) {
            return g0VarF;
        }
        throw new FileNotFoundException("file not found: " + yVar);
    }
}
