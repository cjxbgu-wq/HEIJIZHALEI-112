package x3;

import java.util.logging.Handler;
import java.util.logging.LogRecord;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class d extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f6501a = new d();

    private d() {
    }

    @Override // java.util.logging.Handler
    public void close() {
    }

    @Override // java.util.logging.Handler
    public void flush() {
    }

    @Override // java.util.logging.Handler
    public void publish(LogRecord logRecord) {
        e3.f.e(logRecord, "record");
        c cVar = c.f6498a;
        String loggerName = logRecord.getLoggerName();
        e3.f.d(loggerName, "getLoggerName(...)");
        int iB = e.b(logRecord);
        String message = logRecord.getMessage();
        e3.f.d(message, "getMessage(...)");
        cVar.a(loggerName, iB, message, logRecord.getThrown());
    }
}
