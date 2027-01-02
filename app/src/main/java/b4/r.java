package b4;

import java.io.FileNotFoundException;
import java.io.RandomAccessFile;

public class r extends j {
    @Override // b4.j
    public h a(y yVar) throws FileNotFoundException {
        e3.f.e(yVar, "file");
        return new q(false, new RandomAccessFile(yVar.m(), "r"));
    }

    @Override // b4.j
    public g0 b(y yVar) throws FileNotFoundException {
        e3.f.e(yVar, "file");
        return t.e(yVar.m());
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }
}
