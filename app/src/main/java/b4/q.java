package b4;

import java.io.IOException;
import java.io.RandomAccessFile;

public final class q extends h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RandomAccessFile f2386f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(boolean z4, RandomAccessFile randomAccessFile) {
        super(z4);
        e3.f.e(randomAccessFile, "randomAccessFile");
        this.f2386f = randomAccessFile;
    }

    @Override // b4.h
    protected synchronized void M() throws IOException {
        this.f2386f.close();
    }

    @Override // b4.h
    protected synchronized int N(long j4, byte[] bArr, int i4, int i5) throws IOException {
        e3.f.e(bArr, "array");
        this.f2386f.seek(j4);
        int i6 = 0;
        while (i6 < i5) {
            int i7 = this.f2386f.read(bArr, i4, i5 - i6);
            if (i7 == -1) {
                if (i6 != 0) {
                    break;
                }
                return -1;
            }
            i6 += i7;
        }
        return i6;
    }

    @Override // b4.h
    protected synchronized long O() throws IOException {
        return this.f2386f.length();
    }
}
