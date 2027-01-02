package j3;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class x extends w {
    public static String p0(String str, int i4) {
        e3.f.e(str, "<this>");
        if (i4 >= 0) {
            String strSubstring = str.substring(0, g3.l.c(i4, str.length()));
            e3.f.d(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i4 + " is less than zero.").toString());
    }
}
