package l3;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public interface r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f4781a = a.f4783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r f4782b = new a.C0058a();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f4783a = new a();

        /* JADX INFO: renamed from: l3.r$a$a, reason: collision with other inner class name */
        private static final class C0058a implements r {
            @Override // l3.r
            public List<InetAddress> a(String str) throws UnknownHostException {
                e3.f.e(str, "hostname");
                try {
                    InetAddress[] allByName = InetAddress.getAllByName(str);
                    e3.f.d(allByName, "getAllByName(...)");
                    return v2.j.w(allByName);
                } catch (NullPointerException e4) {
                    UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of " + str);
                    unknownHostException.initCause(e4);
                    throw unknownHostException;
                }
            }
        }

        private a() {
        }
    }

    List<InetAddress> a(String str);
}
