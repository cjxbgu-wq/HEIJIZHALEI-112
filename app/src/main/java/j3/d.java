package j3;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f4248a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f4249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f4250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Charset f4251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Charset f4252e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Charset f4253f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Charset f4254g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile Charset f4255h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile Charset f4256i;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        e3.f.d(charsetForName, "forName(...)");
        f4249b = charsetForName;
        Charset charsetForName2 = Charset.forName("UTF-16");
        e3.f.d(charsetForName2, "forName(...)");
        f4250c = charsetForName2;
        Charset charsetForName3 = Charset.forName("UTF-16BE");
        e3.f.d(charsetForName3, "forName(...)");
        f4251d = charsetForName3;
        Charset charsetForName4 = Charset.forName("UTF-16LE");
        e3.f.d(charsetForName4, "forName(...)");
        f4252e = charsetForName4;
        Charset charsetForName5 = Charset.forName("US-ASCII");
        e3.f.d(charsetForName5, "forName(...)");
        f4253f = charsetForName5;
        Charset charsetForName6 = Charset.forName("ISO-8859-1");
        e3.f.d(charsetForName6, "forName(...)");
        f4254g = charsetForName6;
    }

    private d() {
    }

    public final Charset a() {
        Charset charset = f4256i;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32BE");
        e3.f.d(charsetForName, "forName(...)");
        f4256i = charsetForName;
        return charsetForName;
    }

    public final Charset b() {
        Charset charset = f4255h;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32LE");
        e3.f.d(charsetForName, "forName(...)");
        f4255h = charsetForName;
        return charsetForName;
    }
}
