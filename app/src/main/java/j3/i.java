package j3;

import java.util.Iterator;
import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class i implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matcher f4269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f4270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f4271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<String> f4272d;

    public static final class a extends v2.b<String> {
        a() {
        }

        @Override // v2.a
        public int a() {
            return i.this.e().groupCount() + 1;
        }

        public /* bridge */ boolean b(String str) {
            return super.contains(str);
        }

        @Override // v2.b, java.util.List
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public String get(int i4) {
            String strGroup = i.this.e().group(i4);
            return strGroup == null ? "" : strGroup;
        }

        @Override // v2.a, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof String) {
                return b((String) obj);
            }
            return false;
        }

        public /* bridge */ int d(String str) {
            return super.indexOf(str);
        }

        public /* bridge */ int e(String str) {
            return super.lastIndexOf(str);
        }

        @Override // v2.b, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof String) {
                return d((String) obj);
            }
            return -1;
        }

        @Override // v2.b, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof String) {
                return e((String) obj);
            }
            return -1;
        }
    }

    public static final class b extends v2.a<f> implements g {

        static final class a extends e3.g implements d3.b<Integer, f> {
            a() {
                super(1);
            }

            @Override // d3.b
            public /* bridge */ /* synthetic */ f b(Integer num) {
                return c(num.intValue());
            }

            public final f c(int i4) {
                return b.this.get(i4);
            }
        }

        b() {
        }

        @Override // v2.a
        public int a() {
            return i.this.e().groupCount() + 1;
        }

        public /* bridge */ boolean b(f fVar) {
            return super.contains(fVar);
        }

        @Override // v2.a, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null ? true : obj instanceof f) {
                return b((f) obj);
            }
            return false;
        }

        @Override // j3.g
        public f get(int i4) {
            g3.f fVarF = k.f(i.this.e(), i4);
            if (fVarF.h().intValue() < 0) {
                return null;
            }
            String strGroup = i.this.e().group(i4);
            e3.f.d(strGroup, "group(...)");
            return new f(strGroup, fVarF);
        }

        @Override // v2.a, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator<f> iterator() {
            return i3.i.f(v2.w.x(v2.o.j(this)), new a()).iterator();
        }
    }

    public i(Matcher matcher, CharSequence charSequence) {
        e3.f.e(matcher, "matcher");
        e3.f.e(charSequence, "input");
        this.f4269a = matcher;
        this.f4270b = charSequence;
        this.f4271c = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MatchResult e() {
        return this.f4269a;
    }

    @Override // j3.h
    public List<String> a() {
        if (this.f4272d == null) {
            this.f4272d = new a();
        }
        List<String> list = this.f4272d;
        e3.f.b(list);
        return list;
    }

    @Override // j3.h
    public g b() {
        return this.f4271c;
    }

    @Override // j3.h
    public g3.f c() {
        return k.e(e());
    }
}
