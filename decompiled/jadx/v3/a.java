package v3;

import b4.e;
import e3.f;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6301c;

    public a(String str, String str2, String str3) {
        f.e(str, "sections");
        f.e(str2, "ranges");
        f.e(str3, "mappings");
        this.f6299a = str;
        this.f6300b = str2;
        this.f6301c = str3;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029  */
    /* JADX WARN: Code duplicated, block: B:12:0x002e  */
    private final int a(int i4, int i5, int i6) {
        int i7;
        int i8 = i4 & 127;
        int i9 = i6 - 1;
        while (i5 <= i9) {
            i7 = (i5 + i9) / 2;
            int iF = f.f(i8, this.f6300b.charAt(i7 * 4));
            if (iF < 0) {
                i9 = i7 - 1;
            } else {
                if (iF <= 0) {
                    return i7 >= 0 ? i7 * 4 : ((-i7) - 2) * 4;
                }
                i5 = i7 + 1;
            }
        }
        i7 = (-i5) - 1;
        if (i7 >= 0) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0036  */
    /* JADX WARN: Code duplicated, block: B:12:0x003b  */
    private final int b(int i4) {
        int i5;
        int i6 = (i4 & 2097024) >> 7;
        int length = (this.f6299a.length() / 4) - 1;
        int i7 = 0;
        while (i7 <= length) {
            i5 = (i7 + length) / 2;
            int iF = f.f(i6, c.a(this.f6299a, i5 * 4));
            if (iF < 0) {
                length = i5 - 1;
            } else {
                if (iF <= 0) {
                    return i5 >= 0 ? i5 * 4 : ((-i5) - 2) * 4;
                }
                i7 = i5 + 1;
            }
        }
        i5 = (-i7) - 1;
        if (i5 >= 0) {
        }
    }

    public final boolean c(int i4, e eVar) {
        int iCharAt;
        String str;
        int i5;
        int iCharAt2;
        String str2;
        int i6;
        int iCharAt3;
        f.e(eVar, "sink");
        int iB = b(i4);
        int iA = a(i4, c.a(this.f6299a, iB + 2), iB + 4 < this.f6299a.length() ? c.a(this.f6299a, iB + 6) : this.f6300b.length() / 4);
        char cCharAt = this.f6300b.charAt(iA + 1);
        if (cCharAt >= 0 && cCharAt < '@') {
            int iA2 = c.a(this.f6300b, iA + 2);
            eVar.h(this.f6301c, iA2, cCharAt + iA2);
        } else {
            if ('@' <= cCharAt && cCharAt < 'P') {
                i4 -= this.f6300b.charAt(iA + 3) | (((cCharAt & 15) << 14) | (this.f6300b.charAt(iA + 2) << 7));
            } else {
                if ('P' <= cCharAt && cCharAt < '`') {
                    i4 += this.f6300b.charAt(iA + 3) | ((cCharAt & 15) << 14) | (this.f6300b.charAt(iA + 2) << 7);
                } else if (cCharAt != 'w') {
                    if (cCharAt != 'x') {
                        if (cCharAt == 'y') {
                            eVar.r(i4);
                            return false;
                        }
                        if (cCharAt == 'z') {
                            str2 = this.f6300b;
                            i6 = iA + 2;
                        } else {
                            if (cCharAt == '{') {
                                str = this.f6300b;
                                i5 = iA + 2;
                            } else {
                                if (cCharAt == '|') {
                                    iCharAt2 = this.f6300b.charAt(iA + 2);
                                } else if (cCharAt == '}') {
                                    iCharAt2 = this.f6300b.charAt(iA + 2) | 128;
                                } else {
                                    if (cCharAt == '~') {
                                        iCharAt = this.f6300b.charAt(iA + 2);
                                    } else {
                                        if (cCharAt != 127) {
                                            throw new IllegalStateException(("unexpected rangesIndex for " + i4).toString());
                                        }
                                        iCharAt = this.f6300b.charAt(iA + 2) | 128;
                                    }
                                    eVar.B(iCharAt);
                                    str = this.f6300b;
                                    i5 = iA + 3;
                                }
                                eVar.B(iCharAt2);
                                str2 = this.f6300b;
                                i6 = iA + 3;
                            }
                            iCharAt3 = str.charAt(i5) | 128;
                            eVar.B(iCharAt3);
                        }
                        iCharAt3 = str2.charAt(i6);
                        eVar.B(iCharAt3);
                    }
                }
            }
            eVar.r(i4);
        }
        return true;
    }
}
