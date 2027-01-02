package v3;

import b4.e;
import e3.f;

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

    private final int a(int i4, int i5, int i6) {
        int target = i4 & 127;
        int low = i5;
        int high = i6 - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            int compare = f.f(target, this.f6300b.charAt(mid * 4));
            if (compare < 0) {
                high = mid - 1;
            } else if (compare > 0) {
                low = mid + 1;
            } else {
                return mid * 4;
            }
        }
        int offset = (-low) - 1;
        return offset >= 0 ? offset * 4 : ((-offset) - 2) * 4;
    }

    private final int b(int i4) {
        int target = (i4 & 2097024) >> 7;
        int low = 0;
        int high = (this.f6299a.length() / 4) - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            int compare = f.f(target, c.a(this.f6299a, mid * 4));
            if (compare < 0) {
                high = mid - 1;
            } else if (compare > 0) {
                low = mid + 1;
            } else {
                return mid * 4;
            }
        }
        int offset = (-low) - 1;
        return offset >= 0 ? offset * 4 : ((-offset) - 2) * 4;
    }

    public final boolean c(int i4, e eVar) {
        f.e(eVar, "sink");
        int sectionsIndex = b(i4);
        int rangesPosition = c.a(this.f6299a, sectionsIndex + 2);
        int rangesLimit = sectionsIndex + 4 < this.f6299a.length()
                ? c.a(this.f6299a, sectionsIndex + 6)
                : this.f6300b.length() / 4;
        int rangesIndex = a(i4, rangesPosition, rangesLimit);
        int b1 = this.f6300b.charAt(rangesIndex + 1);
        if (b1 >= 0 && b1 < 64) {
            int beginIndex = c.a(this.f6300b, rangesIndex + 2);
            eVar.h(this.f6301c, beginIndex, beginIndex + b1);
            return true;
        }
        if (b1 >= 64 && b1 < 80) {
            int delta = ((b1 & 15) << 14)
                    | (this.f6300b.charAt(rangesIndex + 2) << 7)
                    | this.f6300b.charAt(rangesIndex + 3);
            eVar.r(i4 - delta);
            return true;
        }
        if (b1 >= 80 && b1 < 96) {
            int delta = ((b1 & 15) << 14)
                    | (this.f6300b.charAt(rangesIndex + 2) << 7)
                    | this.f6300b.charAt(rangesIndex + 3);
            eVar.r(i4 + delta);
            return true;
        }
        switch (b1) {
            case 119:
                break;
            case 120:
                eVar.r(i4);
                break;
            case 121:
                eVar.r(i4);
                return false;
            case 122:
                eVar.B(this.f6300b.charAt(rangesIndex + 2));
                break;
            case 123:
                eVar.B(this.f6300b.charAt(rangesIndex + 2) | 128);
                break;
            case 124:
                eVar.B(this.f6300b.charAt(rangesIndex + 2));
                eVar.B(this.f6300b.charAt(rangesIndex + 3));
                break;
            case 125:
                eVar.B(this.f6300b.charAt(rangesIndex + 2) | 128);
                eVar.B(this.f6300b.charAt(rangesIndex + 3));
                break;
            case 126:
                eVar.B(this.f6300b.charAt(rangesIndex + 2));
                eVar.B(this.f6300b.charAt(rangesIndex + 3) | 128);
                break;
            case 127:
                eVar.B(this.f6300b.charAt(rangesIndex + 2) | 128);
                eVar.B(this.f6300b.charAt(rangesIndex + 3) | 128);
                break;
            default:
                throw new IllegalStateException(("unexpected rangesIndex for " + i4).toString());
        }
        return true;
    }
}
