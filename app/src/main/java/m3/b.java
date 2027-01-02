package m3;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f5187a = new b();

    private b() {
    }

    public final String a(String str, int i4, int i5, String str2, boolean z4, boolean z5, boolean z6, boolean z7) {
        e3.f.e(str, "<this>");
        e3.f.e(str2, "encodeSet");
        return d.f5188a.a(str, (128 & 1) != 0 ? 0 : i4, (128 & 2) != 0 ? str.length() : i5, str2, (128 & 8) != 0 ? false : z4, (128 & 16) != 0 ? false : z5, (128 & 32) != 0 ? false : z6, (128 & 64) != 0 ? false : z7, (128 & 128) != 0 ? null : null);
    }

    public final void c(b4.d dVar, String str, int i4, int i5, boolean z4) {
        int i6;
        e3.f.e(dVar, "<this>");
        e3.f.e(str, "encoded");
        while (i4 < i5) {
            int iCodePointAt = str.codePointAt(i4);
            if (iCodePointAt == 37 && (i6 = i4 + 2) < i5) {
                int iA = p.A(str.charAt(i4 + 1));
                int iA2 = p.A(str.charAt(i6));
                if (iA == -1 || iA2 == -1) {
                    dVar.r(iCodePointAt);
                    i4 += Character.charCount(iCodePointAt);
                } else {
                    dVar.B((iA << 4) + iA2);
                    i4 = Character.charCount(iCodePointAt) + i6;
                }
            } else if (iCodePointAt == 43 && z4) {
                dVar.B(32);
                i4++;
            } else {
                dVar.r(iCodePointAt);
                i4 += Character.charCount(iCodePointAt);
            }
        }
    }
}
