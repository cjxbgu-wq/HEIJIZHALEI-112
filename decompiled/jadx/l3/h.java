package l3;

import java.nio.charset.Charset;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, String> f4665b;

    public h(String str, Map<String, String> map) {
        String lowerCase;
        e3.f.e(str, "scheme");
        e3.f.e(map, "authParams");
        this.f4664a = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key != null) {
                Locale locale = Locale.US;
                e3.f.d(locale, "US");
                lowerCase = key.toLowerCase(locale);
                e3.f.d(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            linkedHashMap.put(lowerCase, value);
        }
        Map<String, String> mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        e3.f.d(mapUnmodifiableMap, "unmodifiableMap(...)");
        this.f4665b = mapUnmodifiableMap;
    }

    public final Map<String, String> a() {
        return this.f4665b;
    }

    public final Charset b() {
        String str = this.f4665b.get("charset");
        if (str != null) {
            try {
                Charset charsetForName = Charset.forName(str);
                e3.f.d(charsetForName, "forName(...)");
                return charsetForName;
            } catch (Exception unused) {
            }
        }
        return j3.d.f4254g;
    }

    public final String c() {
        return this.f4665b.get("realm");
    }

    public final String d() {
        return this.f4664a;
    }

    public boolean equals(Object obj) {
        return m3.g.a(this, obj);
    }

    public int hashCode() {
        return m3.g.b(this);
    }

    public String toString() {
        return m3.g.c(this);
    }
}
