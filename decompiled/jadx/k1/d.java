package k1;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String[] f4379b = {"UPPER", "LOWER", "DIGIT", "MIXED", "PUNCT"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int[][] f4380c = {new int[]{0, 327708, 327710, 327709, 656318}, new int[]{590318, 0, 327710, 327709, 656318}, new int[]{262158, 590300, 0, 590301, 932798}, new int[]{327709, 327708, 656318, 0, 327710}, new int[]{327711, 656380, 656382, 656381, 0}};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[][] f4381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int[][] f4382e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f4383a;

    class a implements Comparator<f> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(f fVar, f fVar2) {
            return fVar.e() - fVar2.e();
        }
    }

    static {
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, 5, 256);
        f4381d = iArr;
        iArr[0][32] = 1;
        for (int i4 = 65; i4 <= 90; i4++) {
            f4381d[0][i4] = (i4 - 65) + 2;
        }
        f4381d[1][32] = 1;
        for (int i5 = 97; i5 <= 122; i5++) {
            f4381d[1][i5] = (i5 - 97) + 2;
        }
        f4381d[2][32] = 1;
        for (int i6 = 48; i6 <= 57; i6++) {
            f4381d[2][i6] = (i6 - 48) + 2;
        }
        int[][] iArr2 = f4381d;
        iArr2[2][44] = 12;
        iArr2[2][46] = 13;
        int[] iArr3 = {0, 32, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 27, 28, 29, 30, 31, 64, 92, 94, 95, 96, 124, 126, 127};
        for (int i7 = 0; i7 < 28; i7++) {
            f4381d[3][iArr3[i7]] = i7;
        }
        int[] iArr4 = {0, 13, 0, 0, 0, 0, 33, 39, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 58, 59, 60, 61, 62, 63, 91, 93, 123, 125};
        for (int i8 = 0; i8 < 31; i8++) {
            if (iArr4[i8] > 0) {
                f4381d[4][iArr4[i8]] = i8;
            }
        }
        int[][] iArr5 = (int[][]) Array.newInstance((Class<?>) int.class, 6, 6);
        f4382e = iArr5;
        for (int[] iArr6 : iArr5) {
            Arrays.fill(iArr6, -1);
        }
        int[][] iArr7 = f4382e;
        iArr7[0][4] = 0;
        iArr7[1][4] = 0;
        iArr7[1][0] = 28;
        iArr7[3][4] = 0;
        iArr7[2][4] = 0;
        iArr7[2][0] = 15;
    }

    public d(byte[] bArr) {
        this.f4383a = bArr;
    }

    private static Collection<f> b(Iterable<f> iterable) {
        LinkedList linkedList = new LinkedList();
        for (f fVar : iterable) {
            boolean z4 = true;
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                f fVar2 = (f) it.next();
                if (fVar2.g(fVar)) {
                    z4 = false;
                    break;
                }
                if (fVar.g(fVar2)) {
                    it.remove();
                }
            }
            if (z4) {
                linkedList.add(fVar);
            }
        }
        return linkedList;
    }

    private void c(f fVar, int i4, Collection<f> collection) {
        char c5 = (char) (this.f4383a[i4] & 255);
        boolean z4 = f4381d[fVar.f()][c5] > 0;
        f fVarC = null;
        for (int i5 = 0; i5 <= 4; i5++) {
            int i6 = f4381d[i5][c5];
            if (i6 > 0) {
                if (fVarC == null) {
                    fVarC = fVar.c(i4);
                }
                if (!z4 || i5 == fVar.f() || i5 == 2) {
                    collection.add(fVarC.h(i5, i6));
                }
                if (!z4 && f4382e[fVar.f()][i5] >= 0) {
                    collection.add(fVarC.i(i5, i6));
                }
            }
        }
        if (fVar.d() > 0 || f4381d[fVar.f()][c5] == 0) {
            collection.add(fVar.a(i4));
        }
    }

    private static void d(f fVar, int i4, int i5, Collection<f> collection) {
        f fVarC = fVar.c(i4);
        collection.add(fVarC.h(4, i5));
        if (fVar.f() != 4) {
            collection.add(fVarC.i(4, i5));
        }
        if (i5 == 3 || i5 == 4) {
            collection.add(fVarC.h(2, 16 - i5).h(2, 1));
        }
        if (fVar.d() > 0) {
            collection.add(fVar.a(i4).a(i4 + 1));
        }
    }

    private Collection<f> e(Iterable<f> iterable, int i4) {
        LinkedList linkedList = new LinkedList();
        Iterator<f> it = iterable.iterator();
        while (it.hasNext()) {
            c(it.next(), i4, linkedList);
        }
        return b(linkedList);
    }

    private static Collection<f> f(Iterable<f> iterable, int i4, int i5) {
        LinkedList linkedList = new LinkedList();
        Iterator<f> it = iterable.iterator();
        while (it.hasNext()) {
            d(it.next(), i4, i5, linkedList);
        }
        return b(linkedList);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002c  */
    public n1.a a() {
        int i4;
        Collection<f> collectionSingletonList = Collections.singletonList(f.f4387e);
        int i5 = 0;
        while (true) {
            byte[] bArr = this.f4383a;
            if (i5 >= bArr.length) {
                return ((f) Collections.min(collectionSingletonList, new a())).j(this.f4383a);
            }
            int i6 = i5 + 1;
            byte b5 = i6 < bArr.length ? bArr[i6] : (byte) 0;
            byte b6 = bArr[i5];
            if (b6 != 13) {
                if (b6 != 44) {
                    if (b6 != 46) {
                        if (b6 == 58 && b5 == 32) {
                            i4 = 5;
                        } else {
                            i4 = 0;
                        }
                    } else if (b5 == 32) {
                        i4 = 3;
                    } else {
                        i4 = 0;
                    }
                } else if (b5 == 32) {
                    i4 = 4;
                } else {
                    i4 = 0;
                }
            } else if (b5 == 10) {
                i4 = 2;
            } else {
                i4 = 0;
            }
            if (i4 > 0) {
                collectionSingletonList = f(collectionSingletonList, i5, i4);
                i5 = i6;
            } else {
                collectionSingletonList = e(collectionSingletonList, i5);
            }
            i5++;
        }
    }
}
