package g2;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import n1.l;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f3997a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3998a;

        static {
            int[] iArr = new int[h.values().length];
            f3998a = iArr;
            try {
                iArr[h.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3998a[h.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3998a[h.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3998a[h.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3998a[h.TERMINATOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3998a[h.FNC1_FIRST_POSITION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3998a[h.FNC1_SECOND_POSITION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3998a[h.STRUCTURED_APPEND.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3998a[h.ECI.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f3998a[h.HANZI.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:43:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00db  */
    /* JADX WARN: Code duplicated, block: B:46:0x00de  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f0 A[LOOP:0: B:53:0x001e->B:50:0x00f0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    static n1.e a(byte[] bArr, j jVar, f fVar, Map<g1.e, ?> map) throws g1.h {
        ?? r13;
        ArrayList arrayList;
        String string;
        n1.c cVar = new n1.c(bArr);
        StringBuilder sb = new StringBuilder(50);
        int i4 = 1;
        ArrayList arrayList2 = new ArrayList(1);
        ?? r14 = 0;
        int i5 = -1;
        int iD = -1;
        n1.d dVarB = null;
        while (true) {
            try {
                h hVarA = cVar.a() < 4 ? h.TERMINATOR : h.a(cVar.d(4));
                int[] iArr = a.f3998a;
                ?? r15 = r14;
                switch (iArr[hVarA.ordinal()]) {
                    case 5:
                        r13 = r15;
                        if (hVarA == h.TERMINATOR) {
                            String string2 = sb.toString();
                            if (arrayList2.isEmpty()) {
                                arrayList = null;
                            } else {
                                arrayList = arrayList2;
                            }
                            if (fVar == null) {
                                string = null;
                            } else {
                                string = fVar.toString();
                            }
                            return new n1.e(bArr, string2, arrayList, string, i5, iD);
                        }
                        i4 = 1;
                        r14 = r13;
                        break;
                    case 6:
                    case 7:
                        r15 = i4;
                        r13 = r15;
                        if (hVarA == h.TERMINATOR) {
                            String string3 = sb.toString();
                            if (arrayList2.isEmpty()) {
                                arrayList = null;
                            } else {
                                arrayList = arrayList2;
                            }
                            if (fVar == null) {
                                string = null;
                            } else {
                                string = fVar.toString();
                            }
                            return new n1.e(bArr, string3, arrayList, string, i5, iD);
                        }
                        i4 = 1;
                        r14 = r13;
                        break;
                    case 8:
                        if (cVar.a() < 16) {
                            throw g1.h.a();
                        }
                        int iD2 = cVar.d(8);
                        iD = cVar.d(8);
                        i5 = iD2;
                        r15 = r14;
                        r13 = r15;
                        if (hVarA == h.TERMINATOR) {
                            String string4 = sb.toString();
                            if (arrayList2.isEmpty()) {
                                arrayList = null;
                            } else {
                                arrayList = arrayList2;
                            }
                            if (fVar == null) {
                                string = null;
                            } else {
                                string = fVar.toString();
                            }
                            return new n1.e(bArr, string4, arrayList, string, i5, iD);
                        }
                        i4 = 1;
                        r14 = r13;
                        break;
                        break;
                    case 9:
                        dVarB = n1.d.b(g(cVar));
                        if (dVarB == null) {
                            throw g1.h.a();
                        }
                        r15 = r14;
                        r13 = r15;
                        if (hVarA == h.TERMINATOR) {
                            String string5 = sb.toString();
                            if (arrayList2.isEmpty()) {
                                arrayList = null;
                            } else {
                                arrayList = arrayList2;
                            }
                            if (fVar == null) {
                                string = null;
                            } else {
                                string = fVar.toString();
                            }
                            return new n1.e(bArr, string5, arrayList, string, i5, iD);
                        }
                        i4 = 1;
                        r14 = r13;
                        break;
                        break;
                    case 10:
                        int iD3 = cVar.d(4);
                        int iD4 = cVar.d(hVarA.c(jVar));
                        r15 = r14;
                        if (iD3 == i4) {
                            d(cVar, sb, iD4);
                            r15 = r14;
                        }
                        r13 = r15;
                        if (hVarA == h.TERMINATOR) {
                            String string6 = sb.toString();
                            if (arrayList2.isEmpty()) {
                                arrayList = null;
                            } else {
                                arrayList = arrayList2;
                            }
                            if (fVar == null) {
                                string = null;
                            } else {
                                string = fVar.toString();
                            }
                            return new n1.e(bArr, string6, arrayList, string, i5, iD);
                        }
                        i4 = 1;
                        r14 = r13;
                        break;
                    default:
                        int iD5 = cVar.d(hVarA.c(jVar));
                        int i6 = iArr[hVarA.ordinal()];
                        if (i6 == i4) {
                            f(cVar, sb, iD5);
                            r13 = r14;
                        } else if (i6 == 2) {
                            b(cVar, sb, iD5, r14);
                            r13 = r14;
                        } else if (i6 == 3) {
                            c(cVar, sb, iD5, dVarB, arrayList2, map);
                            r13 = r14;
                        } else {
                            if (i6 != 4) {
                                throw g1.h.a();
                            }
                            e(cVar, sb, iD5);
                            r15 = r14;
                            r13 = r15;
                        }
                        if (hVarA == h.TERMINATOR) {
                            String string7 = sb.toString();
                            if (arrayList2.isEmpty()) {
                                arrayList = null;
                            } else {
                                arrayList = arrayList2;
                            }
                            if (fVar == null) {
                                string = null;
                            } else {
                                string = fVar.toString();
                            }
                            return new n1.e(bArr, string7, arrayList, string, i5, iD);
                        }
                        i4 = 1;
                        r14 = r13;
                        break;
                }
            } catch (IllegalArgumentException unused) {
                throw g1.h.a();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0070  */
    private static void b(n1.c cVar, StringBuilder sb, int i4, boolean z4) throws g1.h {
        while (i4 > 1) {
            if (cVar.a() < 11) {
                throw g1.h.a();
            }
            int iD = cVar.d(11);
            sb.append(h(iD / 45));
            sb.append(h(iD % 45));
            i4 -= 2;
        }
        if (i4 == 1) {
            if (cVar.a() < 6) {
                throw g1.h.a();
            }
            sb.append(h(cVar.d(6)));
        }
        if (z4) {
            for (int length = sb.length(); length < sb.length(); length++) {
                if (sb.charAt(length) == '%') {
                    if (length < sb.length() - 1) {
                        int i5 = length + 1;
                        if (sb.charAt(i5) == '%') {
                            sb.deleteCharAt(i5);
                        } else {
                            sb.setCharAt(length, (char) 29);
                        }
                    } else {
                        sb.setCharAt(length, (char) 29);
                    }
                }
            }
        }
    }

    private static void c(n1.c cVar, StringBuilder sb, int i4, n1.d dVar, Collection<byte[]> collection, Map<g1.e, ?> map) throws g1.h {
        if ((i4 << 3) > cVar.a()) {
            throw g1.h.a();
        }
        byte[] bArr = new byte[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            bArr[i5] = (byte) cVar.d(8);
        }
        try {
            sb.append(new String(bArr, dVar == null ? l.a(bArr, map) : dVar.name()));
            collection.add(bArr);
        } catch (UnsupportedEncodingException unused) {
            throw g1.h.a();
        }
    }

    private static void d(n1.c cVar, StringBuilder sb, int i4) throws g1.h {
        if (i4 * 13 > cVar.a()) {
            throw g1.h.a();
        }
        byte[] bArr = new byte[i4 * 2];
        int i5 = 0;
        while (i4 > 0) {
            int iD = cVar.d(13);
            int i6 = (iD % 96) | ((iD / 96) << 8);
            int i7 = i6 + (i6 < 2560 ? 41377 : 42657);
            bArr[i5] = (byte) (i7 >> 8);
            bArr[i5 + 1] = (byte) i7;
            i5 += 2;
            i4--;
        }
        try {
            sb.append(new String(bArr, "GB2312"));
        } catch (UnsupportedEncodingException unused) {
            throw g1.h.a();
        }
    }

    private static void e(n1.c cVar, StringBuilder sb, int i4) throws g1.h {
        if (i4 * 13 > cVar.a()) {
            throw g1.h.a();
        }
        byte[] bArr = new byte[i4 * 2];
        int i5 = 0;
        while (i4 > 0) {
            int iD = cVar.d(13);
            int i6 = (iD % 192) | ((iD / 192) << 8);
            int i7 = i6 + (i6 < 7936 ? 33088 : 49472);
            bArr[i5] = (byte) (i7 >> 8);
            bArr[i5 + 1] = (byte) i7;
            i5 += 2;
            i4--;
        }
        try {
            sb.append(new String(bArr, "SJIS"));
        } catch (UnsupportedEncodingException unused) {
            throw g1.h.a();
        }
    }

    private static void f(n1.c cVar, StringBuilder sb, int i4) throws g1.h {
        while (i4 >= 3) {
            if (cVar.a() < 10) {
                throw g1.h.a();
            }
            int iD = cVar.d(10);
            if (iD >= 1000) {
                throw g1.h.a();
            }
            sb.append(h(iD / 100));
            sb.append(h((iD / 10) % 10));
            sb.append(h(iD % 10));
            i4 -= 3;
        }
        if (i4 == 2) {
            if (cVar.a() < 7) {
                throw g1.h.a();
            }
            int iD2 = cVar.d(7);
            if (iD2 >= 100) {
                throw g1.h.a();
            }
            sb.append(h(iD2 / 10));
            sb.append(h(iD2 % 10));
            return;
        }
        if (i4 == 1) {
            if (cVar.a() < 4) {
                throw g1.h.a();
            }
            int iD3 = cVar.d(4);
            if (iD3 >= 10) {
                throw g1.h.a();
            }
            sb.append(h(iD3));
        }
    }

    private static int g(n1.c cVar) throws g1.h {
        int iD = cVar.d(8);
        if ((iD & 128) == 0) {
            return iD & 127;
        }
        if ((iD & 192) == 128) {
            return cVar.d(8) | ((iD & 63) << 8);
        }
        if ((iD & 224) == 192) {
            return cVar.d(16) | ((iD & 31) << 16);
        }
        throw g1.h.a();
    }

    private static char h(int i4) throws g1.h {
        char[] cArr = f3997a;
        if (i4 < cArr.length) {
            return cArr[i4];
        }
        throw g1.h.a();
    }
}
