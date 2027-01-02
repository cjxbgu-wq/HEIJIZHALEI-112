package c4;

import u2.l;

public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f2455a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x0100  */
    /* JADX WARN: Code duplicated, block: B:103:0x0104  */
    /* JADX WARN: Code duplicated, block: B:104:0x0109  */
    /* JADX WARN: Code duplicated, block: B:162:0x019b  */
    /* JADX WARN: Code duplicated, block: B:164:0x019f  */
    /* JADX WARN: Code duplicated, block: B:167:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:169:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:170:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX WARN: Code duplicated, block: B:241:0x025b  */
    /* JADX WARN: Code duplicated, block: B:243:0x025f  */
    /* JADX WARN: Code duplicated, block: B:246:0x0265  */
    /* JADX WARN: Code duplicated, block: B:248:0x0269  */
    /* JADX WARN: Code duplicated, block: B:249:0x026e  */
    /* JADX WARN: Code duplicated, block: B:262:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:277:0x01a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:288:0x0264 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x008f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x0098  */
    /* JADX WARN: Code duplicated, block: B:58:0x009d  */
    /* JADX WARN: Code duplicated, block: B:97:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:99:0x00fd A[DONT_INVERT] */
    public static final int c(byte[] bArr, int i4) {
        int length = bArr.length;
        int i = 0;
        int j = 0;
        int charCount = 0;
        while (i < length) {
            int b0 = bArr[i];
            int codePoint;
            if (b0 >= 0) {
                codePoint = b0;
                i += 1;
            } else if ((b0 >> 5) == -2 && i + 1 < length) {
                int b1 = bArr[i + 1];
                if ((b1 & 192) != 128) {
                    codePoint = 65533;
                    i += 1;
                } else {
                    codePoint = ((b0 & 31) << 6) | (b1 & 63);
                    if (codePoint < 128) {
                        codePoint = 65533;
                    }
                    i += 2;
                }
            } else if ((b0 >> 4) == -2 && i + 2 < length) {
                int b1 = bArr[i + 1];
                int b2 = bArr[i + 2];
                if ((b1 & 192) != 128 || (b2 & 192) != 128) {
                    codePoint = 65533;
                    i += 1;
                } else {
                    codePoint = ((b0 & 15) << 12) | ((b1 & 63) << 6) | (b2 & 63);
                    if (codePoint < 2048 || (codePoint >= 55296 && codePoint <= 57343)) {
                        codePoint = 65533;
                    }
                    i += 3;
                }
            } else if ((b0 >> 3) == -2 && i + 3 < length) {
                int b1 = bArr[i + 1];
                int b2 = bArr[i + 2];
                int b3 = bArr[i + 3];
                if ((b1 & 192) != 128 || (b2 & 192) != 128 || (b3 & 192) != 128) {
                    codePoint = 65533;
                    i += 1;
                } else {
                    codePoint = ((b0 & 7) << 18) | ((b1 & 63) << 12) | ((b2 & 63) << 6) | (b3 & 63);
                    if (codePoint < 65536 || codePoint > 1114111) {
                        codePoint = 65533;
                    }
                    i += 4;
                }
            } else {
                codePoint = 65533;
                i += 1;
            }
            if (j == i4) {
                return charCount;
            }
            if (codePoint == 65533) {
                return -1;
            }
            if (codePoint != 10 && codePoint != 13 && ((codePoint >= 0 && codePoint < 32) || (codePoint >= 127 && codePoint < 160))) {
                return -1;
            }
            charCount += codePoint < 65536 ? 1 : 2;
            j++;
        }
        return j == i4 ? charCount : -1;
    }

    public static final void d(b4.g gVar, b4.d dVar, int i4, int i5) {
        e3.f.e(gVar, "<this>");
        e3.f.e(dVar, "buffer");
        dVar.d(gVar.f(), i4, i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(char c5) {
        if ('0' <= c5 && c5 < ':') {
            return c5 - '0';
        }
        char c6 = 'a';
        if (!('a' <= c5 && c5 < 'g')) {
            c6 = 'A';
            if (!('A' <= c5 && c5 < 'G')) {
                throw new IllegalArgumentException("Unexpected hex digit: " + c5);
            }
        }
        return (c5 - c6) + 10;
    }

    public static final char[] f() {
        return f2455a;
    }
}
