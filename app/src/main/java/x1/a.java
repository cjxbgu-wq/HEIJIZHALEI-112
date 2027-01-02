package x1;

import androidx.recyclerview.widget.RecyclerView;
import g1.m;
import w1.r;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public abstract class a extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f6471b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int[] f6474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f6475f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f6470a = new int[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float[] f6472c = new float[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float[] f6473d = new float[4];

    protected a() {
        int[] iArr = new int[8];
        this.f6471b = iArr;
        this.f6474e = new int[iArr.length / 2];
        this.f6475f = new int[iArr.length / 2];
    }

    protected static void i(int[] iArr, float[] fArr) {
        int i4 = 0;
        float f4 = fArr[0];
        for (int i5 = 1; i5 < iArr.length; i5++) {
            if (fArr[i5] < f4) {
                f4 = fArr[i5];
                i4 = i5;
            }
        }
        iArr[i4] = iArr[i4] - 1;
    }

    protected static void p(int[] iArr, float[] fArr) {
        int i4 = 0;
        float f4 = fArr[0];
        for (int i5 = 1; i5 < iArr.length; i5++) {
            if (fArr[i5] > f4) {
                f4 = fArr[i5];
                i4 = i5;
            }
        }
        iArr[i4] = iArr[i4] + 1;
    }

    protected static boolean q(int[] iArr) {
        int i4 = iArr[0] + iArr[1];
        float f4 = i4 / ((iArr[2] + i4) + iArr[3]);
        if (f4 >= 0.7916667f && f4 <= 0.89285713f) {
            int i5 = Integer.MAX_VALUE;
            int i6 = RecyclerView.UNDEFINED_DURATION;
            for (int i7 : iArr) {
                if (i7 > i6) {
                    i6 = i7;
                }
                if (i7 < i5) {
                    i5 = i7;
                }
            }
            if (i6 < i5 * 10) {
                return true;
            }
        }
        return false;
    }

    protected static int r(int[] iArr, int[][] iArr2) throws m {
        for (int i4 = 0; i4 < iArr2.length; i4++) {
            if (r.f(iArr, iArr2[i4], 0.45f) < 0.2f) {
                return i4;
            }
        }
        throw m.a();
    }

    protected final int[] j() {
        return this.f6471b;
    }

    protected final int[] k() {
        return this.f6470a;
    }

    protected final int[] l() {
        return this.f6475f;
    }

    protected final float[] m() {
        return this.f6473d;
    }

    protected final int[] n() {
        return this.f6474e;
    }

    protected final float[] o() {
        return this.f6472c;
    }
}
