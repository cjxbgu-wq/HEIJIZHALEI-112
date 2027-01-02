package j3;

/* JADX INFO: Access modifiers changed from: package-private */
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
