package t2;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
abstract class s<T> implements Callable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final InputStream f5994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final List<String> f5995b;

    static class a extends s<Void> {
        a(InputStream inputStream, List<String> list) {
            super(inputStream, list);
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Void call() {
            b(false);
            return null;
        }
    }

    static class b extends s<Integer> {
        b(InputStream inputStream, List<String> list) {
            super(inputStream, list);
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Integer call() {
            int i4;
            String strB = b(true);
            if (strB == null) {
                i4 = 1;
            } else {
                try {
                    i4 = Integer.parseInt(strB);
                } catch (NumberFormatException unused) {
                    return 1;
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("(exit code: ");
            sb.append(i4);
            sb.append(")");
            return Integer.valueOf(i4);
        }
    }

    s(InputStream inputStream, List<String> list) {
        this.f5994a = inputStream;
        this.f5995b = list;
    }

    private boolean a(String str) {
        if (str == null) {
            return false;
        }
        int length = str.length();
        int i4 = length - 36;
        boolean zStartsWith = str.startsWith(t.f5996c, i4);
        if (zStartsWith) {
            if (length == 36) {
                return false;
            }
            str = str.substring(0, i4);
        }
        List<String> list = this.f5995b;
        if (list != null) {
            list.add(str);
        }
        return !zStartsWith;
    }

    protected String b(boolean z4) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.f5994a, StandardCharsets.UTF_8));
        while (a(bufferedReader.readLine())) {
        }
        if (z4) {
            return bufferedReader.readLine();
        }
        return null;
    }
}
