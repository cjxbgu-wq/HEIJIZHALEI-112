package j3;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class j implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f4276c = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Pattern f4277b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(e3.d dVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public j(String str) {
        e3.f.e(str, "pattern");
        Pattern patternCompile = Pattern.compile(str);
        e3.f.d(patternCompile, "compile(...)");
        this(patternCompile);
    }

    public j(Pattern pattern) {
        e3.f.e(pattern, "nativePattern");
        this.f4277b = pattern;
    }

    public final h a(CharSequence charSequence, int i4) {
        e3.f.e(charSequence, "input");
        Matcher matcher = this.f4277b.matcher(charSequence);
        e3.f.d(matcher, "matcher(...)");
        return k.d(matcher, i4, charSequence);
    }

    public final boolean b(CharSequence charSequence) {
        e3.f.e(charSequence, "input");
        return this.f4277b.matcher(charSequence).matches();
    }

    public final String c(CharSequence charSequence, String str) {
        e3.f.e(charSequence, "input");
        e3.f.e(str, "replacement");
        String strReplaceAll = this.f4277b.matcher(charSequence).replaceAll(str);
        e3.f.d(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    public String toString() {
        String string = this.f4277b.toString();
        e3.f.d(string, "toString(...)");
        return string;
    }
}
