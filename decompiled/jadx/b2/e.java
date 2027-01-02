package b2;

import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f2271a = ";<>@[\\]_`~!\r\t,:\n-.$/\"|*()?{}'".toCharArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char[] f2272b = "0123456789&\r\t,:#-.$/+%*=^".toCharArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final BigInteger[] f2273c;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2274a;

        static {
            int[] iArr = new int[b.values().length];
            f2274a = iArr;
            try {
                iArr[b.ALPHA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2274a[b.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2274a[b.MIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2274a[b.PUNCT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2274a[b.ALPHA_SHIFT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2274a[b.PUNCT_SHIFT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private enum b {
        ALPHA,
        LOWER,
        MIXED,
        PUNCT,
        ALPHA_SHIFT,
        PUNCT_SHIFT
    }

    static {
        BigInteger[] bigIntegerArr = new BigInteger[16];
        f2273c = bigIntegerArr;
        bigIntegerArr[0] = BigInteger.ONE;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        bigIntegerArr[1] = bigIntegerValueOf;
        int i4 = 2;
        while (true) {
            BigInteger[] bigIntegerArr2 = f2273c;
            if (i4 >= bigIntegerArr2.length) {
                return;
            }
            bigIntegerArr2[i4] = bigIntegerArr2[i4 - 1].multiply(bigIntegerValueOf);
            i4++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x004a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0022 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:34:0x0080. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:35:0x0083. Please report as an issue. */
    /* JADX WARN: Switch 'out' block B:29:0x006d for B:34:0x0080 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:29:0x006d for B:35:0x0083 already processed. Defaulting to fallback option. */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Unknown Source)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    private static int a(int r16, int[] r17, java.nio.charset.Charset r18, int r19, java.lang.StringBuilder r20) {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.e.a(int, int[], java.nio.charset.Charset, int, java.lang.StringBuilder):int");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0056  */
    static n1.e b(int[] iArr, String str) throws g1.h {
        int iG;
        StringBuilder sb = new StringBuilder(iArr.length << 1);
        Charset charsetForName = StandardCharsets.ISO_8859_1;
        int i4 = iArr[1];
        a2.c cVar = new a2.c();
        int i5 = 2;
        while (i5 < iArr[0]) {
            if (i4 != 913) {
                switch (i4) {
                    case 900:
                        iG = g(iArr, i5, sb);
                        break;
                    case 901:
                        iG = a(i4, iArr, charsetForName, i5, sb);
                        break;
                    case 902:
                        iG = f(iArr, i5, sb);
                        break;
                    default:
                        switch (i4) {
                            case 922:
                            case 923:
                                throw g1.h.a();
                            case 924:
                                iG = a(i4, iArr, charsetForName, i5, sb);
                                break;
                            case 925:
                                iG = i5 + 1;
                                break;
                            case 926:
                                iG = i5 + 2;
                                break;
                            case 927:
                                iG = i5 + 1;
                                charsetForName = Charset.forName(n1.d.b(iArr[i5]).name());
                                break;
                            case 928:
                                iG = d(iArr, i5, cVar);
                                break;
                            default:
                                i5--;
                                iG = g(iArr, i5, sb);
                                break;
                        }
                        break;
                }
            } else {
                iG = i5 + 1;
                sb.append((char) iArr[i5]);
            }
            if (iG >= iArr.length) {
                throw g1.h.a();
            }
            i5 = iG + 1;
            i4 = iArr[iG];
        }
        if (sb.length() == 0) {
            throw g1.h.a();
        }
        n1.e eVar = new n1.e(null, sb.toString(), null, str);
        eVar.m(cVar);
        return eVar;
    }

    private static String c(int[] iArr, int i4) throws g1.h {
        BigInteger bigIntegerAdd = BigInteger.ZERO;
        for (int i5 = 0; i5 < i4; i5++) {
            bigIntegerAdd = bigIntegerAdd.add(f2273c[(i4 - i5) - 1].multiply(BigInteger.valueOf(iArr[i5])));
        }
        String string = bigIntegerAdd.toString();
        if (string.charAt(0) == '1') {
            return string.substring(1);
        }
        throw g1.h.a();
    }

    static int d(int[] iArr, int i4, a2.c cVar) throws g1.h {
        if (i4 + 2 > iArr[0]) {
            throw g1.h.a();
        }
        int[] iArr2 = new int[2];
        int i5 = 0;
        while (i5 < 2) {
            iArr2[i5] = iArr[i4];
            i5++;
            i4++;
        }
        cVar.j(Integer.parseInt(c(iArr2, 2)));
        StringBuilder sb = new StringBuilder();
        int iG = g(iArr, i4, sb);
        cVar.d(sb.toString());
        int i6 = iArr[iG] == 923 ? iG + 1 : -1;
        while (iG < iArr[0]) {
            int i7 = iArr[iG];
            if (i7 == 922) {
                iG++;
                cVar.g(true);
            } else {
                if (i7 != 923) {
                    throw g1.h.a();
                }
                int i8 = iG + 1;
                switch (iArr[i8]) {
                    case 0:
                        StringBuilder sb2 = new StringBuilder();
                        iG = g(iArr, i8 + 1, sb2);
                        cVar.e(sb2.toString());
                        break;
                    case 1:
                        StringBuilder sb3 = new StringBuilder();
                        iG = f(iArr, i8 + 1, sb3);
                        cVar.i(Integer.parseInt(sb3.toString()));
                        break;
                    case 2:
                        StringBuilder sb4 = new StringBuilder();
                        iG = f(iArr, i8 + 1, sb4);
                        cVar.l(Long.parseLong(sb4.toString()));
                        break;
                    case 3:
                        StringBuilder sb5 = new StringBuilder();
                        iG = g(iArr, i8 + 1, sb5);
                        cVar.k(sb5.toString());
                        break;
                    case 4:
                        StringBuilder sb6 = new StringBuilder();
                        iG = g(iArr, i8 + 1, sb6);
                        cVar.b(sb6.toString());
                        break;
                    case 5:
                        StringBuilder sb7 = new StringBuilder();
                        iG = f(iArr, i8 + 1, sb7);
                        cVar.f(Long.parseLong(sb7.toString()));
                        break;
                    case 6:
                        StringBuilder sb8 = new StringBuilder();
                        iG = f(iArr, i8 + 1, sb8);
                        cVar.c(Integer.parseInt(sb8.toString()));
                        break;
                    default:
                        throw g1.h.a();
                }
            }
        }
        if (i6 != -1) {
            int i9 = iG - i6;
            if (cVar.a()) {
                i9--;
            }
            cVar.h(Arrays.copyOfRange(iArr, i6, i9 + i6));
        }
        return iG;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:37:0x0084  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00cf A[PHI: r0
  0x00cf: PHI (r0v2 b2.e$b) = 
  (r0v1 b2.e$b)
  (r0v1 b2.e$b)
  (r0v3 b2.e$b)
  (r0v1 b2.e$b)
  (r0v4 b2.e$b)
  (r0v1 b2.e$b)
  (r0v6 b2.e$b)
  (r0v1 b2.e$b)
  (r0v1 b2.e$b)
  (r0v7 b2.e$b)
  (r0v8 b2.e$b)
 binds: [B:5:0x001b, B:51:0x00b0, B:55:0x00bf, B:42:0x0094, B:56:0x00c4, B:33:0x0074, B:35:0x007a, B:58:0x00cb, B:25:0x005b, B:20:0x004a, B:37:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    private static void e(int[] iArr, int[] iArr2, int i4, StringBuilder sb) {
        int i5;
        int i6;
        b bVar;
        b bVar2 = b.ALPHA;
        b bVar3 = bVar2;
        for (int i7 = 0; i7 < i4; i7++) {
            int i8 = iArr[i7];
            char c5 = ' ';
            switch (a.f2274a[bVar2.ordinal()]) {
                case 1:
                    if (i8 < 26) {
                        i6 = i8 + 65;
                        c5 = (char) i6;
                    } else {
                        if (i8 == 900) {
                            bVar2 = b.ALPHA;
                        } else if (i8 != 913) {
                            switch (i8) {
                                case 27:
                                    bVar2 = b.LOWER;
                                    break;
                                case 28:
                                    bVar2 = b.MIXED;
                                    break;
                                case 29:
                                    bVar = b.PUNCT_SHIFT;
                                    c5 = 0;
                                    b bVar4 = bVar;
                                    bVar3 = bVar2;
                                    bVar2 = bVar4;
                                    break;
                            }
                        } else {
                            i5 = iArr2[i7];
                            sb.append((char) i5);
                        }
                        c5 = 0;
                    }
                    break;
                case 2:
                    if (i8 < 26) {
                        i6 = i8 + 97;
                        c5 = (char) i6;
                    } else {
                        if (i8 == 900) {
                            bVar2 = b.ALPHA;
                        } else if (i8 != 913) {
                            switch (i8) {
                                case 27:
                                    bVar = b.ALPHA_SHIFT;
                                    c5 = 0;
                                    b bVar5 = bVar;
                                    bVar3 = bVar2;
                                    bVar2 = bVar5;
                                    break;
                                case 28:
                                    bVar2 = b.MIXED;
                                    break;
                                case 29:
                                    bVar = b.PUNCT_SHIFT;
                                    c5 = 0;
                                    b bVar6 = bVar;
                                    bVar3 = bVar2;
                                    bVar2 = bVar6;
                                    break;
                            }
                        } else {
                            i5 = iArr2[i7];
                            sb.append((char) i5);
                        }
                        c5 = 0;
                    }
                    break;
                case 3:
                    if (i8 >= 25) {
                        if (i8 != 900) {
                            if (i8 == 913) {
                                i5 = iArr2[i7];
                                sb.append((char) i5);
                                c5 = 0;
                                break;
                            } else {
                                switch (i8) {
                                    case 25:
                                        bVar2 = b.PUNCT;
                                        c5 = 0;
                                        break;
                                    case 26:
                                        break;
                                    case 27:
                                        bVar2 = b.LOWER;
                                        c5 = 0;
                                        break;
                                    case 28:
                                        bVar2 = b.ALPHA;
                                        c5 = 0;
                                        break;
                                    case 29:
                                        bVar = b.PUNCT_SHIFT;
                                        c5 = 0;
                                        b bVar7 = bVar;
                                        bVar3 = bVar2;
                                        bVar2 = bVar7;
                                        break;
                                    default:
                                        c5 = 0;
                                        break;
                                }
                            }
                        } else {
                            bVar2 = b.ALPHA;
                            c5 = 0;
                            break;
                        }
                    } else {
                        c5 = f2272b[i8];
                        break;
                    }
                    break;
                case 4:
                    if (i8 < 29) {
                        c5 = f2271a[i8];
                    } else {
                        if (i8 == 29 || i8 == 900) {
                            bVar2 = b.ALPHA;
                        } else if (i8 == 913) {
                            i5 = iArr2[i7];
                            sb.append((char) i5);
                        }
                        c5 = 0;
                    }
                    break;
                case 5:
                    if (i8 < 26) {
                        c5 = (char) (i8 + 65);
                    } else if (i8 != 26) {
                        if (i8 != 900) {
                            bVar2 = bVar3;
                        } else {
                            bVar2 = b.ALPHA;
                        }
                        c5 = 0;
                    }
                    bVar2 = bVar3;
                    break;
                case 6:
                    if (i8 >= 29) {
                        if (i8 != 29 && i8 != 900) {
                            if (i8 == 913) {
                                sb.append((char) iArr2[i7]);
                            }
                            c5 = 0;
                        }
                        bVar2 = b.ALPHA;
                        c5 = 0;
                    } else {
                        c5 = f2271a[i8];
                    }
                    bVar2 = bVar3;
                    break;
                default:
                    c5 = 0;
                    break;
            }
            if (c5 != 0) {
                sb.append(c5);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0032  */
    private static int f(int[] iArr, int i4, StringBuilder sb) {
        int[] iArr2 = new int[15];
        boolean z4 = false;
        int i5 = 0;
        while (i4 < iArr[0] && !z4) {
            int i6 = i4 + 1;
            int i7 = iArr[i4];
            if (i6 == iArr[0]) {
                z4 = true;
            }
            if (i7 >= 900) {
                if (i7 != 900 && i7 != 901 && i7 != 928) {
                    switch (i7) {
                        case 922:
                        case 923:
                        case 924:
                            i6--;
                            z4 = true;
                            break;
                    }
                } else {
                    i6--;
                    z4 = true;
                }
            } else {
                iArr2[i5] = i7;
                i5++;
            }
            if ((i5 % 15 == 0 || i7 == 902 || z4) && i5 > 0) {
                sb.append(c(iArr2, i5));
                i5 = 0;
            }
            i4 = i6;
        }
        return i4;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x0036. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x0039. Please report as an issue. */
    private static int g(int[] iArr, int i4, StringBuilder sb) {
        int[] iArr2 = new int[(iArr[0] - i4) << 1];
        int[] iArr3 = new int[(iArr[0] - i4) << 1];
        boolean z4 = false;
        int i5 = 0;
        while (i4 < iArr[0] && !z4) {
            int i6 = i4 + 1;
            int i7 = iArr[i4];
            if (i7 < 900) {
                iArr2[i5] = i7 / 30;
                iArr2[i5 + 1] = i7 % 30;
                i5 += 2;
            } else if (i7 != 913) {
                if (i7 != 928) {
                    switch (i7) {
                        case 900:
                            iArr2[i5] = 900;
                            i5++;
                            break;
                        case 901:
                        case 902:
                            break;
                        default:
                            switch (i7) {
                                case 922:
                                case 923:
                                case 924:
                                    break;
                                default:
                                    break;
                            }
                            break;
                    }
                }
                i4 = i6 - 1;
                z4 = true;
            } else {
                iArr2[i5] = 913;
                i4 = i6 + 1;
                iArr3[i5] = iArr[i6];
                i5++;
            }
            i4 = i6;
        }
        e(iArr2, iArr3, i5, sb);
        return i4;
    }
}
