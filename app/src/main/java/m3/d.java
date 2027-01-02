package m3;

import j3.v;
import java.nio.charset.Charset;

public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f5188a = new d();

    private d() {
    }

    public final String a(String str, int i4, int i5, String str2, boolean z4, boolean z5, boolean z6, boolean z7, Charset charset) {
        e3.f.e(str, "<this>");
        e3.f.e(str2, "encodeSet");
        int iCharCount = i4;
        while (iCharCount < i5) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z7) || v.B(str2, (char) iCodePointAt, false, 2, null) || ((iCodePointAt == 37 && (!z4 || (z5 && !a.f5185a.D(str, iCharCount, i5)))) || (iCodePointAt == 43 && z6)))) {
                b4.d dVar = new b4.d();
                dVar.h(str, i4, iCharCount);
                c(dVar, str, iCharCount, i5, str2, z4, z5, z6, z7, charset);
                try {
                    return dVar.Z();
                } catch (java.io.IOException e4) {
                    throw e3.Throwables.sneaky(e4);
                }
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        String strSubstring = str.substring(i4, i5);
        e3.f.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final void c(b4.d dVar, String str, int i4, int i5, String str2, boolean z4, boolean z5, boolean z6, boolean z7, Charset charset) {
        e3.f.e(dVar, "<this>");
        e3.f.e(str, "input");
        e3.f.e(str2, "encodeSet");
        int iCharCount = i4;
        b4.d dVar2 = null;
        while (iCharCount < i5) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (!z4 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                String str3 = "+";
                if (iCodePointAt == 32 && str2 == " !\"#$&'()+,/:;<=>?@[\\]^`{|}~") {
                    dVar.x(str3);
                } else if (iCodePointAt == 43 && z6) {
                    if (!z4) {
                        str3 = "%2B";
                    }
                    dVar.x(str3);
                } else if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z7) || v.B(str2, (char) iCodePointAt, false, 2, null) || (iCodePointAt == 37 && (!z4 || (z5 && !a.f5185a.D(str, iCharCount, i5)))))) {
                    if (dVar2 == null) {
                        dVar2 = new b4.d();
                    }
                    if (charset == null || e3.f.a(charset, j3.d.f4249b)) {
                        dVar2.r(iCodePointAt);
                    } else {
                        dVar2.p0(str, iCharCount, Character.charCount(iCodePointAt) + iCharCount, charset);
                    }
                    while (!dVar2.z()) {
                        int iH;
                        try {
                            iH = dVar2.H() & 255;
                        } catch (java.io.IOException e5) {
                            throw e3.Throwables.sneaky(e5);
                        }
                        dVar.B(37);
                        a aVar = a.f5185a;
                        dVar.B(aVar.A()[(iH >> 4) & 15]);
                        dVar.B(aVar.A()[iH & 15]);
                    }
                } else {
                    dVar.r(iCodePointAt);
                }
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
    }
}
