package p2;

import android.graphics.Rect;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f5459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5461c;

    public n(byte[] bArr, int i4, int i5) {
        this.f5459a = bArr;
        this.f5460b = i4;
        this.f5461c = i5;
    }

    public static byte[] e(byte[] bArr, int i4, int i5) {
        int i6 = i4 * i5;
        byte[] bArr2 = new byte[i6];
        int i7 = i6 - 1;
        for (int i8 = 0; i8 < i6; i8++) {
            bArr2[i7] = bArr[i8];
            i7--;
        }
        return bArr2;
    }

    public static byte[] f(byte[] bArr, int i4, int i5) {
        int i6 = i4 * i5;
        byte[] bArr2 = new byte[i6];
        int i7 = i6 - 1;
        for (int i8 = 0; i8 < i4; i8++) {
            for (int i9 = i5 - 1; i9 >= 0; i9--) {
                bArr2[i7] = bArr[(i9 * i4) + i8];
                i7--;
            }
        }
        return bArr2;
    }

    public static byte[] g(byte[] bArr, int i4, int i5) {
        byte[] bArr2 = new byte[i4 * i5];
        int i6 = 0;
        for (int i7 = 0; i7 < i4; i7++) {
            for (int i8 = i5 - 1; i8 >= 0; i8--) {
                bArr2[i6] = bArr[(i8 * i4) + i7];
                i6++;
            }
        }
        return bArr2;
    }

    public n a(Rect rect, int i4) {
        int iWidth = rect.width() / i4;
        int iHeight = rect.height() / i4;
        int i5 = rect.top;
        byte[] bArr = new byte[iWidth * iHeight];
        if (i4 == 1) {
            int i6 = (i5 * this.f5460b) + rect.left;
            for (int i7 = 0; i7 < iHeight; i7++) {
                System.arraycopy(this.f5459a, i6, bArr, i7 * iWidth, iWidth);
                i6 += this.f5460b;
            }
        } else {
            int i8 = (i5 * this.f5460b) + rect.left;
            for (int i9 = 0; i9 < iHeight; i9++) {
                int i10 = i9 * iWidth;
                int i11 = i8;
                for (int i12 = 0; i12 < iWidth; i12++) {
                    bArr[i10] = this.f5459a[i11];
                    i11 += i4;
                    i10++;
                }
                i8 += this.f5460b * i4;
            }
        }
        return new n(bArr, iWidth, iHeight);
    }

    public byte[] b() {
        return this.f5459a;
    }

    public int c() {
        return this.f5461c;
    }

    public int d() {
        return this.f5460b;
    }

    public n h(int i4) {
        if (i4 == 90) {
            return new n(g(this.f5459a, this.f5460b, this.f5461c), this.f5461c, this.f5460b);
        }
        if (i4 != 180) {
            return i4 != 270 ? this : new n(f(this.f5459a, this.f5460b, this.f5461c), this.f5461c, this.f5460b);
        }
        return new n(e(this.f5459a, this.f5460b, this.f5461c), this.f5460b, this.f5461c);
    }
}
