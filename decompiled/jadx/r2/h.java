package r2;

import android.os.AsyncTask;
import android.util.Log;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class h extends AsyncTask<byte[], Void, String> {
    private void b(byte[] bArr) {
        Log.i("AsyncTask", "test");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(byte[]... bArr) {
        b(bArr[0]);
        return "test";
    }
}
