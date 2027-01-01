package b4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class w extends v2.b<g> implements RandomAccess {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f2388e = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g[] f2389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f2390d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(e3.d dVar) {
            this();
        }

        private final void a(long j4, d dVar, int i4, List<? extends g> list, int i5, int i6, List<Integer> list2) {
            int i7;
            int i8;
            int i9;
            int i10 = i4;
            if (!(i5 < i6)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            for (int i11 = i5; i11 < i6; i11++) {
                if (!(list.get(i11).y() >= i10)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            }
            g gVar = list.get(i5);
            g gVar2 = list.get(i6 - 1);
            int i12 = -1;
            if (i10 == gVar.y()) {
                int iIntValue = list2.get(i5).intValue();
                int i13 = i5 + 1;
                g gVar3 = list.get(i13);
                i7 = i13;
                i8 = iIntValue;
                gVar = gVar3;
            } else {
                i7 = i5;
                i8 = -1;
            }
            if (gVar.e(i10) == gVar2.e(i10)) {
                int iMin = Math.min(gVar.y(), gVar2.y());
                int i14 = 0;
                for (int i15 = i10; i15 < iMin && gVar.e(i15) == gVar2.e(i15); i15++) {
                    i14++;
                }
                long jC = j4 + c(dVar) + ((long) 2) + ((long) i14) + 1;
                dVar.t(-i14);
                dVar.t(i8);
                int i16 = i10 + i14;
                while (i10 < i16) {
                    dVar.t(gVar.e(i10) & 255);
                    i10++;
                }
                if (i7 + 1 == i6) {
                    if (!(i16 == list.get(i7).y())) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    dVar.t(list2.get(i7).intValue());
                    return;
                } else {
                    d dVar2 = new d();
                    dVar.t(((int) (c(dVar2) + jC)) * (-1));
                    a(jC, dVar2, i16, list, i7, i6, list2);
                    dVar.j0(dVar2);
                    return;
                }
            }
            int i17 = 1;
            for (int i18 = i7 + 1; i18 < i6; i18++) {
                if (list.get(i18 - 1).e(i10) != list.get(i18).e(i10)) {
                    i17++;
                }
            }
            long jC2 = j4 + c(dVar) + ((long) 2) + ((long) (i17 * 2));
            dVar.t(i17);
            dVar.t(i8);
            for (int i19 = i7; i19 < i6; i19++) {
                byte bE = list.get(i19).e(i10);
                if (i19 == i7 || bE != list.get(i19 - 1).e(i10)) {
                    dVar.t(bE & 255);
                }
            }
            d dVar3 = new d();
            while (i7 < i6) {
                byte bE2 = list.get(i7).e(i10);
                int i20 = i7 + 1;
                int i21 = i20;
                while (true) {
                    if (i21 >= i6) {
                        i9 = i6;
                        break;
                    } else {
                        if (bE2 != list.get(i21).e(i10)) {
                            i9 = i21;
                            break;
                        }
                        i21++;
                    }
                }
                if (i20 == i9 && i10 + 1 == list.get(i7).y()) {
                    dVar.t(list2.get(i7).intValue());
                } else {
                    dVar.t(((int) (jC2 + c(dVar3))) * i12);
                    a(jC2, dVar3, i10 + 1, list, i7, i9, list2);
                }
                dVar3 = dVar3;
                i7 = i9;
                i12 = -1;
            }
            dVar.j0(dVar3);
        }

        static /* synthetic */ void b(a aVar, long j4, d dVar, int i4, List list, int i5, int i6, List list2, int i7, Object obj) {
            aVar.a((i7 & 1) != 0 ? 0L : j4, dVar, (i7 & 4) != 0 ? 0 : i4, list, (i7 & 16) != 0 ? 0 : i5, (i7 & 32) != 0 ? list.size() : i6, list2);
        }

        private final long c(d dVar) {
            return dVar.c0() / ((long) 4);
        }

        public final w d(g... gVarArr) {
            e3.f.e(gVarArr, "byteStrings");
            int i4 = 0;
            e3.d dVar = null;
            if (gVarArr.length == 0) {
                return new w(new g[0], new int[]{0, -1}, dVar);
            }
            List listX = v2.j.x(gVarArr);
            v2.s.s(listX);
            ArrayList arrayList = new ArrayList(gVarArr.length);
            for (g gVar : gVarArr) {
                arrayList.add(-1);
            }
            Integer[] numArr = (Integer[]) arrayList.toArray(new Integer[0]);
            List listN = v2.o.n(Arrays.copyOf(numArr, numArr.length));
            int length = gVarArr.length;
            int i5 = 0;
            int i6 = 0;
            while (i5 < length) {
                listN.set(v2.o.h(listX, gVarArr[i5], 0, 0, 6, null), Integer.valueOf(i6));
                i5++;
                i6++;
            }
            if (!(((g) listX.get(0)).y() > 0)) {
                throw new IllegalArgumentException("the empty byte string is not a supported option".toString());
            }
            int i7 = 0;
            while (i7 < listX.size()) {
                g gVar2 = (g) listX.get(i7);
                int i8 = i7 + 1;
                int i9 = i8;
                while (i9 < listX.size()) {
                    g gVar3 = (g) listX.get(i9);
                    if (!gVar3.z(gVar2)) {
                        break;
                    }
                    if (!(gVar3.y() != gVar2.y())) {
                        throw new IllegalArgumentException(("duplicate option: " + gVar3).toString());
                    }
                    if (((Number) listN.get(i9)).intValue() > ((Number) listN.get(i7)).intValue()) {
                        listX.remove(i9);
                        listN.remove(i9);
                    } else {
                        i9++;
                    }
                }
                i7 = i8;
            }
            d dVar2 = new d();
            b(this, 0L, dVar2, 0, listX, 0, 0, listN, 53, null);
            int[] iArr = new int[(int) c(dVar2)];
            while (!dVar2.z()) {
                iArr[i4] = dVar2.s();
                i4++;
            }
            Object[] objArrCopyOf = Arrays.copyOf(gVarArr, gVarArr.length);
            e3.f.d(objArrCopyOf, "copyOf(...)");
            return new w((g[]) objArrCopyOf, iArr, dVar);
        }
    }

    private w(g[] gVarArr, int[] iArr) {
        this.f2389c = gVarArr;
        this.f2390d = iArr;
    }

    public /* synthetic */ w(g[] gVarArr, int[] iArr, e3.d dVar) {
        this(gVarArr, iArr);
    }

    @Override // v2.a
    public int a() {
        return this.f2389c.length;
    }

    public /* bridge */ boolean b(g gVar) {
        return super.contains(gVar);
    }

    @Override // v2.b, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public g get(int i4) {
        return this.f2389c[i4];
    }

    @Override // v2.a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof g) {
            return b((g) obj);
        }
        return false;
    }

    public final g[] d() {
        return this.f2389c;
    }

    public final int[] e() {
        return this.f2390d;
    }

    public /* bridge */ int f(g gVar) {
        return super.indexOf(gVar);
    }

    public /* bridge */ int g(g gVar) {
        return super.lastIndexOf(gVar);
    }

    @Override // v2.b, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof g) {
            return f((g) obj);
        }
        return -1;
    }

    @Override // v2.b, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof g) {
            return g((g) obj);
        }
        return -1;
    }
}
