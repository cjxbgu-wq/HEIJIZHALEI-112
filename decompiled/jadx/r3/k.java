package r3;

import j3.t;
import j3.u;
import java.net.ProtocolException;
import l3.z;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f5880d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f5881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5883c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(e3.d dVar) {
            this();
        }

        public final k a(String str) throws ProtocolException {
            z zVar;
            String strSubstring;
            e3.f.e(str, "statusLine");
            int i4 = 9;
            if (u.x(str, "HTTP/1.", false, 2, null)) {
                if (str.length() < 9 || str.charAt(8) != ' ') {
                    throw new ProtocolException("Unexpected status line: " + str);
                }
                int iCharAt = str.charAt(7) - '0';
                if (iCharAt == 0) {
                    zVar = z.HTTP_1_0;
                } else {
                    if (iCharAt != 1) {
                        throw new ProtocolException("Unexpected status line: " + str);
                    }
                    zVar = z.HTTP_1_1;
                }
            } else if (u.x(str, "ICY ", false, 2, null)) {
                zVar = z.HTTP_1_0;
                i4 = 4;
            } else {
                if (!u.x(str, "SOURCETABLE ", false, 2, null)) {
                    throw new ProtocolException("Unexpected status line: " + str);
                }
                zVar = z.HTTP_1_1;
                i4 = 12;
            }
            int i5 = i4 + 3;
            if (str.length() < i5) {
                throw new ProtocolException("Unexpected status line: " + str);
            }
            String strSubstring2 = str.substring(i4, i5);
            e3.f.d(strSubstring2, "substring(...)");
            Integer numF = t.f(strSubstring2);
            if (numF == null) {
                throw new ProtocolException("Unexpected status line: " + str);
            }
            int iIntValue = numF.intValue();
            if (str.length() <= i5) {
                strSubstring = "";
            } else {
                if (str.charAt(i5) != ' ') {
                    throw new ProtocolException("Unexpected status line: " + str);
                }
                strSubstring = str.substring(i4 + 4);
                e3.f.d(strSubstring, "substring(...)");
            }
            return new k(zVar, iIntValue, strSubstring);
        }
    }

    public k(z zVar, int i4, String str) {
        e3.f.e(zVar, "protocol");
        e3.f.e(str, "message");
        this.f5881a = zVar;
        this.f5882b = i4;
        this.f5883c = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f5881a == z.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
        sb.append(' ');
        sb.append(this.f5882b);
        sb.append(' ');
        sb.append(this.f5883c);
        String string = sb.toString();
        e3.f.d(string, "toString(...)");
        return string;
    }
}
