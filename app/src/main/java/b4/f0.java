package b4;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class f0 extends c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Socket f2336o;

    public f0(Socket socket) {
        e3.f.e(socket, "socket");
        this.f2336o = socket;
    }

    @Override // b4.c
    protected void B() {
        Level level;
        StringBuilder sb;
        Logger logger;
        Throwable th;
        try {
            this.f2336o.close();
        } catch (AssertionError e4) {
            if (!t.c(e4)) {
                throw e4;
            }
            Logger logger2 = u.f2387a;
            level = Level.WARNING;
            sb = new StringBuilder();
            th = e4;
            logger = logger2;
            sb.append("Failed to close timed out socket ");
            sb.append(this.f2336o);
            logger.log(level, sb.toString(), th);
        } catch (Exception e5) {
            Logger logger3 = u.f2387a;
            level = Level.WARNING;
            sb = new StringBuilder();
            th = e5;
            logger = logger3;
            sb.append("Failed to close timed out socket ");
            sb.append(this.f2336o);
            logger.log(level, sb.toString(), th);
        }
    }

    @Override // b4.c
    protected IOException x(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}
