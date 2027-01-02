package x3;

import android.util.Log;
import j3.v;
import j3.x;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Level;
import java.util.logging.Logger;
import l3.y;
import v2.g0;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f6498a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final CopyOnWriteArraySet<Logger> f6499b = new CopyOnWriteArraySet<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<String, String> f6500c;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Package r4 = y.class.getPackage();
        String name = r4 != null ? r4.getName() : null;
        if (name != null) {
            linkedHashMap.put(name, "OkHttp");
        }
        String name2 = y.class.getName();
        e3.f.d(name2, "getName(...)");
        linkedHashMap.put(name2, "okhttp.OkHttpClient");
        String name3 = t3.f.class.getName();
        e3.f.d(name3, "getName(...)");
        linkedHashMap.put(name3, "okhttp.Http2");
        String name4 = p3.d.class.getName();
        e3.f.d(name4, "getName(...)");
        linkedHashMap.put(name4, "okhttp.TaskRunner");
        linkedHashMap.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        f6500c = g0.f(linkedHashMap);
    }

    private c() {
    }

    private final void c(String str, String str2) {
        Level level;
        Logger logger = Logger.getLogger(str);
        if (f6499b.add(logger)) {
            logger.setUseParentHandlers(false);
            if (Log.isLoggable(str2, 3)) {
                level = Level.FINE;
            } else {
                level = Log.isLoggable(str2, 4) ? Level.INFO : Level.WARNING;
            }
            logger.setLevel(level);
            logger.addHandler(d.f6501a);
        }
    }

    private final String d(String str) {
        String str2 = f6500c.get(str);
        return str2 == null ? x.p0(str, 23) : str2;
    }

    public final void a(String str, int i4, String str2, Throwable th) {
        int iMin;
        e3.f.e(str, "loggerName");
        e3.f.e(str2, "message");
        String strD = d(str);
        if (Log.isLoggable(strD, i4)) {
            if (th != null) {
                str2 = str2 + '\n' + Log.getStackTraceString(th);
            }
            int i5 = 0;
            int length = str2.length();
            while (i5 < length) {
                int iM = v.M(str2, '\n', i5, false, 4, null);
                if (iM == -1) {
                    iM = length;
                }
                while (true) {
                    iMin = Math.min(iM, i5 + 4000);
                    String strSubstring = str2.substring(i5, iMin);
                    e3.f.d(strSubstring, "substring(...)");
                    Log.println(i4, strD, strSubstring);
                    if (iMin >= iM) {
                        break;
                    } else {
                        i5 = iMin;
                    }
                }
                i5 = iMin + 1;
            }
        }
    }

    public final void b() {
        for (Map.Entry<String, String> entry : f6500c.entrySet()) {
            c(entry.getKey(), entry.getValue());
        }
    }
}
