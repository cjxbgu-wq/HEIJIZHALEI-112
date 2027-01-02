package p2;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private n f5469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Rect f5472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5473e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f5474f;

    public r(byte[] bArr, int i4, int i5, int i6, int i7) {
        this.f5469a = new n(bArr, i4, i5);
        this.f5471c = i7;
        this.f5470b = i6;
        if (i4 * i5 <= bArr.length) {
            return;
        }
        throw new IllegalArgumentException("Image data does not match the resolution. " + i4 + "x" + i5 + " > " + bArr.length);
    }

    public g1.n a() {
        n nVarA = this.f5469a.h(this.f5471c).a(this.f5472d, this.f5473e);
        return new g1.n(nVarA.b(), nVarA.d(), nVarA.c(), 0, 0, nVarA.d(), nVarA.c(), false);
    }

    public Bitmap b(Rect rect, int i4) {
        if (rect == null) {
            rect = new Rect(0, 0, this.f5469a.d(), this.f5469a.c());
        } else if (c()) {
            rect = new Rect(rect.top, rect.left, rect.bottom, rect.right);
        }
        YuvImage yuvImage = new YuvImage(this.f5469a.b(), this.f5470b, this.f5469a.d(), this.f5469a.c(), null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        yuvImage.compressToJpeg(rect, 90, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = i4;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
        if (this.f5471c == 0) {
            return bitmapDecodeByteArray;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(this.f5471c);
        return Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, false);
    }

    public boolean c() {
        return this.f5471c % 180 != 0;
    }

    public void d(Rect rect) {
        this.f5472d = rect;
    }

    public void e(boolean z4) {
        this.f5474f = z4;
    }

    public g1.s f(g1.s sVar) {
        float fC = (sVar.c() * this.f5473e) + this.f5472d.left;
        float fD = (sVar.d() * this.f5473e) + this.f5472d.top;
        if (this.f5474f) {
            fC = this.f5469a.d() - fC;
        }
        return new g1.s(fC, fD);
    }
}
