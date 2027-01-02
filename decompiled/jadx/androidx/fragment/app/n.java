package androidx.fragment.app;

import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public abstract class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f1585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f1586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f1587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f1588e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f1589f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f1590g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f1591h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    String f1593j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f1594k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    CharSequence f1595l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f1596m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    CharSequence f1597n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ArrayList<String> f1598o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ArrayList<String> f1599p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    ArrayList<Runnable> f1601r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<a> f1584a = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f1592i = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    boolean f1600q = false;

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1602a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Fragment f1603b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1604c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f1605d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f1606e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f1607f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        androidx.lifecycle.d.b f1608g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        androidx.lifecycle.d.b f1609h;

        a() {
        }

        a(int i4, Fragment fragment) {
            this.f1602a = i4;
            this.f1603b = fragment;
            androidx.lifecycle.d.b bVar = androidx.lifecycle.d.b.RESUMED;
            this.f1608g = bVar;
            this.f1609h = bVar;
        }
    }

    public n b(Fragment fragment, String str) {
        f(0, fragment, str, 1);
        return this;
    }

    void c(a aVar) {
        this.f1584a.add(aVar);
        aVar.f1604c = this.f1585b;
        aVar.f1605d = this.f1586c;
        aVar.f1606e = this.f1587d;
        aVar.f1607f = this.f1588e;
    }

    public abstract int d();

    public abstract int e();

    void f(int i4, Fragment fragment, String str, int i5) {
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str2 = fragment.f1432y;
            if (str2 != null && !str.equals(str2)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.f1432y + " now " + str);
            }
            fragment.f1432y = str;
        }
        if (i4 != 0) {
            if (i4 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i6 = fragment.f1430w;
            if (i6 != 0 && i6 != i4) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.f1430w + " now " + i4);
            }
            fragment.f1430w = i4;
            fragment.f1431x = i4;
        }
        c(new a(i5, fragment));
    }

    public n g(Fragment fragment) {
        c(new a(3, fragment));
        return this;
    }

    public n h(int i4, Fragment fragment, String str) {
        if (i4 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        f(i4, fragment, str, 2);
        return this;
    }
}
