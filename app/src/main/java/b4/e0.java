package b4;


import java.io.IOException;
import java.io.Closeable;
import java.io.Flushable;

public interface e0 extends Closeable, Flushable {
    void F(d dVar, long j4) throws IOException;

    h0 b();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;

    void flush() throws IOException;
}
