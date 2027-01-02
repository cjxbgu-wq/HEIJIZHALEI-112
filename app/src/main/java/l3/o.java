package l3;

import java.util.List;

public interface o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f4770a = a.f4772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o f4771b = new a.C0057a();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f4772a = new a();

        /* JADX INFO: renamed from: l3.o$a$a, reason: collision with other inner class name */
        private static final class C0057a implements o {
            @Override // l3.o
            public List<n> a(v vVar) {
                e3.f.e(vVar, "url");
                return v2.o.i();
            }

            @Override // l3.o
            public void b(v vVar, List<n> list) {
                e3.f.e(vVar, "url");
                e3.f.e(list, "cookies");
            }
        }

        private a() {
        }
    }

    List<n> a(v vVar);

    void b(v vVar, List<n> list);
}
