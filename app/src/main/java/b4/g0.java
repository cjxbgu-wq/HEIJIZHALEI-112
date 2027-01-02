package b4;

import java.io.Closeable;

public interface g0 extends Closeable {
    h0 b();

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    void close();

    long u(d dVar, long j4);
}
