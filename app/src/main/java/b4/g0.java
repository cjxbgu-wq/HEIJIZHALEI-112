package b4;


import java.io.IOException;
import java.io.Closeable;

public interface g0 extends Closeable {
    h0 b();

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    void close() throws IOException;

    long u(d dVar, long j4) throws IOException;
}
