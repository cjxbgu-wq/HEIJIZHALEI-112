package w1;

import java.util.Collection;
import java.util.Collections;

public final class b extends s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char[] f6358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char[] f6359c = {'T', 'N', '*', 'E'};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final char[] f6360d = {'/', ':', '+', '.'};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final char f6361e;

    static {
        char[] cArr = {'A', 'B', 'C', 'D'};
        f6358b = cArr;
        f6361e = cArr[0];
    }

    @Override // w1.s
    public boolean[] d(String str) {
        if (str.length() < 2) {
            str = f6361e + str + f6361e;
        } else {
            char firstChar = Character.toUpperCase(str.charAt(0));
            char lastChar = Character.toUpperCase(str.charAt(str.length() - 1));
            boolean startsNormal = a.i(f6358b, firstChar);
            boolean endsNormal = a.i(f6358b, lastChar);
            boolean startsAlt = a.i(f6359c, firstChar);
            boolean endsAlt = a.i(f6359c, lastChar);
            if (startsNormal) {
                if (!endsNormal) {
                    throw new IllegalArgumentException("Invalid start/end guards: ".concat(str));
                }
            } else if (startsAlt) {
                if (!endsAlt) {
                    throw new IllegalArgumentException("Invalid start/end guards: ".concat(str));
                }
            } else {
                if (endsNormal || endsAlt) {
                    throw new IllegalArgumentException("Invalid start/end guards: ".concat(str));
                }
                str = f6361e + str + f6361e;
            }
        }

        int resultLength = 20;
        for (int i = 1; i < str.length() - 1; i++) {
            char c = str.charAt(i);
            if ((c >= '0' && c <= '9') || c == '-' || c == '$') {
                resultLength += 9;
            } else if (a.i(f6360d, c)) {
                resultLength += 10;
            } else {
                throw new IllegalArgumentException("Cannot encode : '" + c + '\'');
            }
        }
        resultLength += str.length() - 1;
        boolean[] result = new boolean[resultLength];
        int position = 0;
        for (int index = 0; index < str.length(); index++) {
            char c = Character.toUpperCase(str.charAt(index));
            if (index == 0 || index == str.length() - 1) {
                if (c == 'T') {
                    c = 'A';
                } else if (c == 'N') {
                    c = 'B';
                } else if (c == '*') {
                    c = 'C';
                } else if (c == 'E') {
                    c = 'D';
                }
            }

            int code = 0;
            for (int i = 0; i < a.f6349d.length; i++) {
                if (c == a.f6349d[i]) {
                    code = a.f6350e[i];
                    break;
                }
            }

            boolean color = true;
            int counter = 0;
            int bit = 0;
            while (bit < 7) {
                result[position] = color;
                position++;
                if (((code >> (6 - bit)) & 1) == 0 || counter == 1) {
                    color = !color;
                    bit++;
                    counter = 0;
                } else {
                    counter++;
                }
            }
            if (index < str.length() - 1) {
                result[position] = false;
                position++;
            }
        }
        return result;
    }

    @Override // w1.s
    protected Collection<g1.a> f() {
        return Collections.singleton(g1.a.CODABAR);
    }
}
