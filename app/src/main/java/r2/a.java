package r2;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageReader;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.HandlerThread;
import android.provider.MediaStore;
import android.util.Log;
import android.util.Size;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.nvshen.chmp4.AutoFitTextureView;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class a extends Fragment implements View.OnClickListener {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static final SparseIntArray f5787r0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private String f5788a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private AutoFitTextureView f5789b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private CameraCaptureSession f5790c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private CameraDevice f5791d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private Size f5792e0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private HandlerThread f5794g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private Handler f5795h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private ImageReader f5796i0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private CaptureRequest.Builder f5798k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private CaptureRequest f5799l0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f5802o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f5803p0;
    private final TextureView.SurfaceTextureListener Z = new TextureViewSurfaceTextureListenerC0073a();

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final CameraDevice.StateCallback f5793f0 = new b();

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final ImageReader.OnImageAvailableListener f5797j0 = new c();

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f5800m0 = 0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private Semaphore f5801n0 = new Semaphore(1);

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private CameraCaptureSession.CaptureCallback f5804q0 = new d();

    /* JADX INFO: renamed from: r2.a$a, reason: collision with other inner class name */
    class TextureViewSurfaceTextureListenerC0073a implements TextureView.SurfaceTextureListener {
        TextureViewSurfaceTextureListenerC0073a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i4, int i5) {
            a.this.P1(i4, i5);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i4, int i5) {
            a.this.L1(i4, i5);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    class b extends CameraDevice.StateCallback {
        b() {
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            a.this.f5801n0.release();
            cameraDevice.close();
            a.this.f5791d0 = null;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i4) {
            a.this.f5801n0.release();
            cameraDevice.close();
            a.this.f5791d0 = null;
            androidx.fragment.app.d dVarI = a.this.i();
            if (dVarI != null) {
                dVarI.finish();
            }
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
            a.this.f5801n0.release();
            a.this.f5791d0 = cameraDevice;
            a.this.M1();
        }
    }

    class c implements ImageReader.OnImageAvailableListener {
        c() {
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        public void onImageAvailable(ImageReader imageReader) {
            a.this.f5795h0.post(new k(imageReader.acquireNextImage(), a.this.i()));
        }
    }

    class d extends CameraCaptureSession.CaptureCallback {
        d() {
        }

        private void a(CaptureResult captureResult) {
            int i4 = a.this.f5800m0;
            if (i4 == 1) {
                Integer num = (Integer) captureResult.get(CaptureResult.CONTROL_AF_STATE);
                if (num != null) {
                    if (4 != num.intValue() && 5 != num.intValue()) {
                        return;
                    }
                    Integer num2 = (Integer) captureResult.get(CaptureResult.CONTROL_AE_STATE);
                    if (num2 != null && num2.intValue() != 2) {
                        a.this.R1();
                        return;
                    }
                }
                a.this.I1();
            }
            if (i4 == 2) {
                Integer num3 = (Integer) captureResult.get(CaptureResult.CONTROL_AE_STATE);
                if (num3 == null || num3.intValue() == 5 || num3.intValue() == 4) {
                    a.this.f5800m0 = 3;
                    return;
                }
                return;
            }
            if (i4 != 3) {
                return;
            }
            Integer num4 = (Integer) captureResult.get(CaptureResult.CONTROL_AE_STATE);
            if (num4 != null && num4.intValue() == 5) {
                return;
            }
            a.this.f5800m0 = 4;
            a.this.I1();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            a(totalCaptureResult);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
            a(captureResult);
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f5809b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f5810c;

        e(Activity activity, String str) {
            this.f5809b = activity;
            this.f5810c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(this.f5809b, this.f5810c, 0).show();
        }
    }

    class f extends CameraCaptureSession.StateCallback {
        f() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
            a.this.U1("Failed");
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            if (a.this.f5791d0 == null) {
                return;
            }
            a.this.f5790c0 = cameraCaptureSession;
            try {
                a.this.f5798k0.set(CaptureRequest.CONTROL_AF_MODE, 4);
                a aVar = a.this;
                aVar.S1(aVar.f5798k0);
                a aVar2 = a.this;
                aVar2.f5799l0 = aVar2.f5798k0.build();
                a.this.f5790c0.setRepeatingRequest(a.this.f5799l0, a.this.f5804q0, a.this.f5795h0);
            } catch (CameraAccessException e4) {
                e4.printStackTrace();
            }
        }
    }

    class g extends CameraCaptureSession.CaptureCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f5813a;

        g(Activity activity) {
            this.f5813a = activity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void b(Activity activity) {
            com.nvshen.chmp4.d.B().a0();
            String strU = com.nvshen.chmp4.d.B().u("pic");
            Log.d("Camera2BasicFragment", "CaptureCallback url = " + strU);
            if (strU == null) {
                return;
            }
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.addFlags(268435459);
            intent.setDataAndType(Uri.parse(strU), "image/jpeg");
            activity.startActivity(intent);
            Log.d("Camera2BasicFragment", "url = " + strU);
            com.nvshen.chmp4.d.B().a0();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            a.this.Y1();
            Handler handler = new Handler();
            final Activity activity = this.f5813a;
            handler.postDelayed(new Runnable() { // from class: r2.b
                @Override // java.lang.Runnable
                public final void run() {
                    a.g.b(activity);
                }
            }, 1000L);
        }
    }

    static class h implements Comparator<Size> {
        h() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Size size, Size size2) {
            return Long.signum((((long) size.getWidth()) * ((long) size.getHeight())) - (((long) size2.getWidth()) * ((long) size2.getHeight())));
        }
    }

    public static class i extends androidx.fragment.app.c {

        /* JADX INFO: renamed from: r2.a$i$a, reason: collision with other inner class name */
        class DialogInterfaceOnClickListenerC0074a implements DialogInterface.OnClickListener {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Fragment f5815b;

            DialogInterfaceOnClickListenerC0074a(Fragment fragment) {
                this.f5815b = fragment;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i4) {
                androidx.fragment.app.d dVarI = this.f5815b.i();
                if (dVarI != null) {
                    dVarI.finish();
                }
            }
        }

        class b implements DialogInterface.OnClickListener {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Fragment f5817b;

            b(Fragment fragment) {
                this.f5817b = fragment;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i4) {
                this.f5817b.X0(new String[]{"android.permission.CAMERA"}, 1);
            }
        }

        @Override // androidx.fragment.app.c
        public Dialog p1(Bundle bundle) {
            Fragment fragmentA = A();
            return new AlertDialog.Builder(i()).setMessage("R.string.request_permission").setPositiveButton(R.string.ok, new b(fragmentA)).setNegativeButton(R.string.cancel, new DialogInterfaceOnClickListenerC0074a(fragmentA)).create();
        }
    }

    public static class j extends androidx.fragment.app.c {

        /* JADX INFO: renamed from: r2.a$j$a, reason: collision with other inner class name */
        class DialogInterfaceOnClickListenerC0075a implements DialogInterface.OnClickListener {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Activity f5819b;

            DialogInterfaceOnClickListenerC0075a(Activity activity) {
                this.f5819b = activity;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i4) {
                this.f5819b.finish();
            }
        }

        public static j s1(String str) {
            j jVar = new j();
            Bundle bundle = new Bundle();
            bundle.putString("message", str);
            jVar.g1(bundle);
            return jVar;
        }

        @Override // androidx.fragment.app.c
        public Dialog p1(Bundle bundle) {
            androidx.fragment.app.d dVarI = i();
            return new AlertDialog.Builder(dVarI).setMessage(n().getString("message")).setPositiveButton(R.string.ok, new DialogInterfaceOnClickListenerC0075a(dVarI)).create();
        }
    }

    private static class k implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Image f5821b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Activity f5822c;

        k(Image image, Activity activity) {
            this.f5821b = image;
            this.f5822c = activity;
        }

        /* JADX WARN: Code duplicated, block: B:79:0x00e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:85:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        public static String a(Context context, String str, ByteBuffer byteBuffer) throws Throwable {
            FileOutputStream fileOutputStream;
            String absolutePath;
            OutputStream outputStreamOpenOutputStream;
            String string;
            FileOutputStream fileOutputStream2 = null;
            OutputStream outputStream = null;
            OutputStream outputStream2 = null;
            FileOutputStream fileOutputStream3 = null;
            try {
                if (Build.VERSION.SDK_INT >= 29) {
                    String str2 = Environment.DIRECTORY_PICTURES;
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_display_name", str);
                    contentValues.put("mime_type", "image/png");
                    contentValues.put("relative_path", str2);
                    Uri uriInsert = context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                    if (uriInsert != null) {
                        try {
                            outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uriInsert);
                            try {
                                try {
                                    byte[] bArr = new byte[byteBuffer.remaining()];
                                    byteBuffer.get(bArr);
                                    outputStreamOpenOutputStream.write(bArr);
                                    outputStreamOpenOutputStream.flush();
                                    string = uriInsert.toString();
                                    outputStream = outputStreamOpenOutputStream;
                                } catch (IOException e4) {
                                    e = e4;
                                    e.printStackTrace();
                                    if (outputStreamOpenOutputStream == null) {
                                        return null;
                                    }
                                    outputStreamOpenOutputStream.close();
                                    return null;
                                }
                            } catch (Throwable th) {
                                th = th;
                                outputStream2 = outputStreamOpenOutputStream;
                                if (outputStream2 != null) {
                                    try {
                                        outputStream2.close();
                                    } catch (IOException e5) {
                                        e5.printStackTrace();
                                    }
                                }
                                throw th;
                            }
                        } catch (IOException e6) {
                            e = e6;
                            outputStreamOpenOutputStream = null;
                        } catch (Throwable th2) {
                            th = th2;
                            if (outputStream2 != null) {
                                outputStream2.close();
                            }
                            throw th;
                        }
                    } else {
                        string = null;
                    }
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (IOException e7) {
                            e7.printStackTrace();
                        }
                    }
                    return string;
                }
                try {
                    File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
                    if (externalStoragePublicDirectory.exists() || externalStoragePublicDirectory.mkdir()) {
                        File file = new File(externalStoragePublicDirectory, str);
                        FileOutputStream fileOutputStream4 = new FileOutputStream(file);
                        try {
                            byte[] bArr2 = new byte[byteBuffer.remaining()];
                            byteBuffer.get(bArr2);
                            fileOutputStream4.write(bArr2);
                            fileOutputStream4.flush();
                            fileOutputStream3 = fileOutputStream4;
                            absolutePath = file.getAbsolutePath();
                        } catch (IOException e8) {
                            fileOutputStream = fileOutputStream4;
                            e = e8;
                            try {
                                e.printStackTrace();
                                if (fileOutputStream == null) {
                                    return null;
                                }
                                fileOutputStream.close();
                                return null;
                            } catch (Throwable th3) {
                                th = th3;
                                fileOutputStream2 = fileOutputStream;
                                if (fileOutputStream2 != null) {
                                    try {
                                        fileOutputStream2.close();
                                    } catch (IOException e9) {
                                        e9.printStackTrace();
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th4) {
                            fileOutputStream2 = fileOutputStream4;
                            th = th4;
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                            throw th;
                        }
                    } else {
                        absolutePath = null;
                    }
                    if (fileOutputStream3 != null) {
                        try {
                            fileOutputStream3.close();
                        } catch (IOException e10) {
                            e10.printStackTrace();
                        }
                    }
                    return absolutePath;
                } catch (IOException e11) {
                    e = e11;
                    fileOutputStream = null;
                } catch (Throwable th5) {
                    th = th5;
                }
                return null;
            } catch (IOException e12) {
                e12.printStackTrace();
                return null;
            }
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            String strA = a(this.f5822c, String.format("pic_%d.jpg", Long.valueOf(System.currentTimeMillis())), this.f5821b.getPlanes()[0].getBuffer());
            com.nvshen.chmp4.d.B().h("pic", strA);
            Log.d("Camera2BasicFragment", "save pic : " + strA);
            this.f5821b.close();
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f5787r0 = sparseIntArray;
        sparseIntArray.append(0, 90);
        sparseIntArray.append(1, 0);
        sparseIntArray.append(2, 270);
        sparseIntArray.append(3, 180);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I1() {
        CameraDevice cameraDevice;
        try {
            androidx.fragment.app.d dVarI = i();
            if (dVarI != null && (cameraDevice = this.f5791d0) != null) {
                CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(2);
                builderCreateCaptureRequest.addTarget(this.f5796i0.getSurface());
                builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AF_MODE, 4);
                S1(builderCreateCaptureRequest);
                builderCreateCaptureRequest.set(CaptureRequest.JPEG_ORIENTATION, Integer.valueOf(N1(dVarI.getWindowManager().getDefaultDisplay().getRotation())));
                g gVar = new g(dVarI);
                this.f5790c0.stopRepeating();
                this.f5790c0.abortCaptures();
                this.f5790c0.capture(builderCreateCaptureRequest.build(), gVar, null);
            }
        } catch (CameraAccessException e4) {
            e4.printStackTrace();
        }
    }

    private static Size J1(Size[] sizeArr, int i4, int i5, int i6, int i7, Size size) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int width = size.getWidth();
        int height = size.getHeight();
        for (Size size2 : sizeArr) {
            if (size2.getWidth() <= i6 && size2.getHeight() <= i7 && size2.getHeight() == (size2.getWidth() * height) / width) {
                if (size2.getWidth() < i4 || size2.getHeight() < i5) {
                    arrayList2.add(size2);
                } else {
                    arrayList.add(size2);
                }
            }
        }
        if (arrayList.size() > 0) {
            return (Size) Collections.min(arrayList, new h());
        }
        if (arrayList2.size() > 0) {
            return (Size) Collections.max(arrayList2, new h());
        }
        Log.e("Camera2BasicFragment", "Couldn't find any suitable preview size");
        return sizeArr[0];
    }

    private void K1() {
        try {
            try {
                this.f5801n0.acquire();
                CameraCaptureSession cameraCaptureSession = this.f5790c0;
                if (cameraCaptureSession != null) {
                    cameraCaptureSession.close();
                    this.f5790c0 = null;
                }
                CameraDevice cameraDevice = this.f5791d0;
                if (cameraDevice != null) {
                    cameraDevice.close();
                    this.f5791d0 = null;
                }
                ImageReader imageReader = this.f5796i0;
                if (imageReader != null) {
                    imageReader.close();
                    this.f5796i0 = null;
                }
                this.f5801n0.release();
            } catch (InterruptedException e4) {
                throw new RuntimeException("Interrupted while trying to lock camera closing.", e4);
            }
        } catch (Throwable th) {
            this.f5801n0.release();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L1(int i4, int i5) {
        float f4;
        androidx.fragment.app.d dVarI = i();
        if (this.f5789b0 == null || this.f5792e0 == null || dVarI == null) {
            return;
        }
        int rotation = dVarI.getWindowManager().getDefaultDisplay().getRotation();
        Matrix matrix = new Matrix();
        float f5 = i4;
        float f6 = i5;
        RectF rectF = new RectF(0.0f, 0.0f, f5, f6);
        RectF rectF2 = new RectF(0.0f, 0.0f, this.f5792e0.getHeight(), this.f5792e0.getWidth());
        float fCenterX = rectF.centerX();
        float fCenterY = rectF.centerY();
        if (1 != rotation && 3 != rotation) {
            if (2 == rotation) {
                f4 = 180.0f;
            }
            this.f5789b0.setTransform(matrix);
        } else {
            rectF2.offset(fCenterX - rectF2.centerX(), fCenterY - rectF2.centerY());
            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
            float fMax = Math.max(f6 / this.f5792e0.getHeight(), f5 / this.f5792e0.getWidth());
            matrix.postScale(fMax, fMax, fCenterX, fCenterY);
            f4 = (rotation - 2) * 90;
        }
        matrix.postRotate(f4, fCenterX, fCenterY);
        this.f5789b0.setTransform(matrix);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M1() {
        try {
            SurfaceTexture surfaceTexture = this.f5789b0.getSurfaceTexture();
            surfaceTexture.setDefaultBufferSize(this.f5792e0.getWidth(), this.f5792e0.getHeight());
            Surface surface = new Surface(surfaceTexture);
            CaptureRequest.Builder builderCreateCaptureRequest = this.f5791d0.createCaptureRequest(1);
            this.f5798k0 = builderCreateCaptureRequest;
            builderCreateCaptureRequest.addTarget(surface);
            this.f5791d0.createCaptureSession(Arrays.asList(surface, this.f5796i0.getSurface()), new f(), null);
        } catch (CameraAccessException e4) {
            e4.printStackTrace();
        }
    }

    private int N1(int i4) {
        return ((f5787r0.get(i4) + this.f5803p0) + 270) % 360;
    }

    private void O1() {
        try {
            this.f5798k0.set(CaptureRequest.CONTROL_AF_TRIGGER, 1);
            this.f5800m0 = 1;
            this.f5790c0.capture(this.f5798k0.build(), this.f5804q0, this.f5795h0);
        } catch (CameraAccessException e4) {
            e4.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P1(int i4, int i5) {
        if (o.a.a(i(), "android.permission.CAMERA") != 0) {
            Q1();
            return;
        }
        T1(i4, i5);
        L1(i4, i5);
        CameraManager cameraManager = (CameraManager) i().getSystemService("camera");
        try {
            if (!this.f5801n0.tryAcquire(2500L, TimeUnit.MILLISECONDS)) {
                throw new RuntimeException("Time out waiting to lock camera opening.");
            }
            cameraManager.openCamera(this.f5788a0, this.f5793f0, this.f5795h0);
        } catch (CameraAccessException e4) {
            e4.printStackTrace();
        } catch (InterruptedException e5) {
            throw new RuntimeException("Interrupted while trying to lock camera opening.", e5);
        }
    }

    private void Q1() {
        if (m1("android.permission.CAMERA")) {
            new i().r1(o(), "dialog");
        } else {
            X0(new String[]{"android.permission.CAMERA"}, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R1() {
        try {
            this.f5798k0.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
            this.f5800m0 = 2;
            this.f5790c0.capture(this.f5798k0.build(), this.f5804q0, this.f5795h0);
        } catch (CameraAccessException e4) {
            e4.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S1(CaptureRequest.Builder builder) {
        if (this.f5802o0) {
            builder.set(CaptureRequest.CONTROL_AE_MODE, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:24:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c7  */
    private void T1(int i4, int i5) {
        StreamConfigurationMap streamConfigurationMap;
        int i6;
        int i7;
        AutoFitTextureView autoFitTextureView;
        int height;
        int width;
        androidx.fragment.app.d dVarI = i();
        CameraManager cameraManager = (CameraManager) dVarI.getSystemService("camera");
        try {
            boolean zBooleanValue = false;
            for (String str : cameraManager.getCameraIdList()) {
                CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
                Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
                if ((num == null || num.intValue() != 0) && (streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)) != null) {
                    Size size = (Size) Collections.max(Arrays.asList(streamConfigurationMap.getOutputSizes(256)), new h());
                    ImageReader imageReaderNewInstance = ImageReader.newInstance(size.getWidth(), size.getHeight(), 256, 2);
                    this.f5796i0 = imageReaderNewInstance;
                    imageReaderNewInstance.setOnImageAvailableListener(this.f5797j0, this.f5795h0);
                    int rotation = dVarI.getWindowManager().getDefaultDisplay().getRotation();
                    int iIntValue = ((Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
                    this.f5803p0 = iIntValue;
                    boolean z4 = true;
                    if (rotation == 0) {
                        if (iIntValue != 90 && iIntValue != 270) {
                            z4 = false;
                        }
                    } else if (rotation != 1) {
                        if (rotation != 2) {
                            if (rotation != 3) {
                                Log.e("Camera2BasicFragment", "Display rotation is invalid: " + rotation);
                            } else if (iIntValue != 0) {
                            }
                        } else if (iIntValue != 90) {
                        }
                        z4 = false;
                    } else if (iIntValue != 0 && iIntValue != 180) {
                        z4 = false;
                    }
                    Point point = new Point();
                    dVarI.getWindowManager().getDefaultDisplay().getSize(point);
                    int i8 = point.x;
                    int i9 = point.y;
                    if (z4) {
                        i7 = i4;
                        i6 = i5;
                        i9 = i8;
                        i8 = i9;
                    } else {
                        i6 = i4;
                        i7 = i5;
                    }
                    this.f5792e0 = J1(streamConfigurationMap.getOutputSizes(SurfaceTexture.class), i6, i7, i8 > 1920 ? 1920 : i8, i9 > 1080 ? 1080 : i9, size);
                    if (C().getConfiguration().orientation == 2) {
                        autoFitTextureView = this.f5789b0;
                        height = this.f5792e0.getWidth();
                        width = this.f5792e0.getHeight();
                    } else {
                        autoFitTextureView = this.f5789b0;
                        height = this.f5792e0.getHeight();
                        width = this.f5792e0.getWidth();
                    }
                    autoFitTextureView.a(height, width);
                    Boolean bool = (Boolean) cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    }
                    this.f5802o0 = zBooleanValue;
                    this.f5788a0 = str;
                    return;
                }
            }
        } catch (CameraAccessException e4) {
            e4.printStackTrace();
        } catch (NullPointerException unused) {
            j.s1("getString(R.string.camera_error)").r1(o(), "dialog");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U1(String str) {
        androidx.fragment.app.d dVarI = i();
        if (dVarI != null) {
            dVarI.runOnUiThread(new e(dVarI, str));
        }
    }

    private void V1() {
        HandlerThread handlerThread = new HandlerThread("CameraBackground");
        this.f5794g0 = handlerThread;
        handlerThread.start();
        this.f5795h0 = new Handler(this.f5794g0.getLooper());
    }

    private void W1() {
        this.f5794g0.quitSafely();
        try {
            this.f5794g0.join();
            this.f5794g0 = null;
            this.f5795h0 = null;
        } catch (InterruptedException e4) {
            e4.printStackTrace();
        }
    }

    private void X1() {
        com.nvshen.chmp4.d.B().i(I(2131755133));
        O1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y1() {
        try {
            this.f5798k0.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
            S1(this.f5798k0);
            this.f5790c0.capture(this.f5798k0.build(), this.f5804q0, this.f5795h0);
            this.f5800m0 = 0;
            this.f5790c0.setRepeatingRequest(this.f5799l0, this.f5804q0, this.f5795h0);
        } catch (CameraAccessException e4) {
            e4.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void T(Bundle bundle) {
        super.T(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View d0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(2131492911, viewGroup, false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id != 2131296450) {
            if (id != 2131296512) {
                return;
            }
            X1();
        } else {
            androidx.fragment.app.d dVarI = i();
            if (dVarI != null) {
                new AlertDialog.Builder(dVarI).setMessage("thank you").setPositiveButton(R.string.ok, (DialogInterface.OnClickListener) null).show();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void p0() {
        K1();
        W1();
        super.p0();
    }

    @Override // androidx.fragment.app.Fragment
    public void t0(int i4, String[] strArr, int[] iArr) {
        if (i4 != 1) {
            super.t0(i4, strArr, iArr);
        } else {
            if (iArr.length == 1 && iArr[0] == 0) {
                return;
            }
            j.s1("getString(R.string.request_permission)").r1(o(), "dialog");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void u0() {
        super.u0();
        V1();
        if (this.f5789b0.isAvailable()) {
            P1(this.f5789b0.getWidth(), this.f5789b0.getHeight());
        } else {
            this.f5789b0.setSurfaceTextureListener(this.Z);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void y0(View view, Bundle bundle) {
        view.findViewById(2131296512).setOnClickListener(this);
        view.findViewById(2131296450).setOnClickListener(this);
        this.f5789b0 = (AutoFitTextureView) view.findViewById(2131296601);
    }
}
