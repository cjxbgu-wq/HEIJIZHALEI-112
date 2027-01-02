package s2;

import android.os.Looper;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class c {
    public static void a(InputStream inputStream) {
        while (inputStream.available() != 0) {
            try {
                inputStream.skip(inputStream.available());
            } catch (IOException unused) {
                return;
            }
        }
    }

    public static String b(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append('\'');
        int length = str.length();
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = str.charAt(i4);
            if (cCharAt == '\'') {
                sb.append('\\');
            }
            sb.append(cCharAt);
        }
        sb.append('\'');
        return sb.toString();
    }

    public static boolean c() {
        return Looper.myLooper() != null && Looper.myLooper() == Looper.getMainLooper();
    }
}
