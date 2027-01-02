package p3;

import e3.f;
import e3.n;
import java.util.Arrays;
import java.util.logging.Logger;

public final class b {
    public static final String b(long j4) {
        String str;
        if (j4 > -999500 && j4 < 999500) {
            long j5 = j4 <= 0 ? j4 - 500 : j4 + 500;
            str = (j5 / 1000) + " µs";
        } else if (j4 > -999500000 && j4 < 999500000) {
            long j5 = j4 <= 0 ? j4 - 500000 : j4 + 500000;
            str = (j5 / 1000000) + " ms";
        } else {
            long j5 = j4 <= 0 ? j4 - 500000000 : j4 + 500000000;
            str = (j5 / 1000000000) + " s ";
        }
        String str2 = String.format("%6s", Arrays.copyOf(new Object[]{str}, 1));
        f.d(str2, "format(...)");
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(Logger logger, a aVar, c cVar, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(cVar.h());
        sb.append(' ');
        n nVar = n.f3633a;
        String str2 = String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1));
        f.d(str2, "format(...)");
        sb.append(str2);
        sb.append(": ");
        sb.append(aVar.b());
        logger.fine(sb.toString());
    }
}
