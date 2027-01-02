package v3;

import e3.f;

public final class c {
    public static final int a(String str, int i4) {
        f.e(str, "<this>");
        char cCharAt = str.charAt(i4);
        return (cCharAt << 7) + str.charAt(i4 + 1);
    }
}
