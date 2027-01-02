package t2;

import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class t implements s2.b.g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f5996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final byte[] f5997d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<q> f5998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f5999b;

    static {
        String string = UUID.randomUUID().toString();
        f5996c = string;
        f5997d = String.format("__RET=$?;echo %1$s;echo %1$s >&2;echo $__RET;unset __RET\n", string).getBytes(StandardCharsets.UTF_8);
    }

    t(List<q> list, m mVar) {
        this.f5998a = list;
        this.f5999b = mVar;
    }

    @Override // s2.b.g
    public void a(OutputStream outputStream, InputStream inputStream, InputStream inputStream2) throws IOException {
        Future futureSubmit = s2.b.f5886b.submit(new s.b(inputStream, this.f5999b.f5980a));
        Future futureSubmit2 = s2.b.f5886b.submit(new s.a(inputStream2, this.f5999b.f5981b));
        Iterator<q> it = this.f5998a.iterator();
        while (it.hasNext()) {
            it.next().g(outputStream);
        }
        outputStream.write(f5997d);
        outputStream.flush();
        try {
            this.f5999b.f5982c = ((Integer) futureSubmit.get()).intValue();
            futureSubmit2.get();
        } catch (InterruptedException | ExecutionException e4) {
            throw ((InterruptedIOException) new InterruptedIOException().initCause(e4));
        }
    }
}
