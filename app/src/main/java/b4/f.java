package b4;


import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

public interface f extends g0, ReadableByteChannel {
    byte[] C(long j4) throws IOException;

    long D() throws IOException;

    String E(Charset charset) throws IOException;

    InputStream G() throws IOException;

    byte H() throws IOException;

    d a() throws IOException;

    String e(long j4) throws IOException;

    short f() throws IOException;

    int k(w wVar) throws IOException;

    g l(long j4) throws IOException;

    long m() throws IOException;

    String n(long j4) throws IOException;

    void o(long j4) throws IOException;

    short p() throws IOException;

    int s() throws IOException;

    String v() throws IOException;

    void w(long j4) throws IOException;

    int y() throws IOException;

    boolean z() throws IOException;
}
