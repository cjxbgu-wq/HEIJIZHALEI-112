package g1;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3948b;

    protected j(int i4, int i5) {
        this.f3947a = i4;
        this.f3948b = i5;
    }

    public final int a() {
        return this.f3948b;
    }

    public abstract byte[] b();

    public abstract byte[] c(int i4, byte[] bArr);

    public final int d() {
        return this.f3947a;
    }

    public j e() {
        return new i(this);
    }

    public boolean f() {
        return false;
    }

    public j g() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 90 degrees.");
    }

    public final String toString() {
        char c5;
        int i4 = this.f3947a;
        byte[] bArrC = new byte[i4];
        StringBuilder sb = new StringBuilder(this.f3948b * (i4 + 1));
        for (int i5 = 0; i5 < this.f3948b; i5++) {
            bArrC = c(i5, bArrC);
            for (int i6 = 0; i6 < this.f3947a; i6++) {
                int i7 = bArrC[i6] & 255;
                if (i7 < 64) {
                    c5 = '#';
                } else if (i7 < 128) {
                    c5 = '+';
                } else {
                    c5 = i7 < 192 ? '.' : ' ';
                }
                sb.append(c5);
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
