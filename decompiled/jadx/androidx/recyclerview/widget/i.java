package androidx.recyclerview.widget;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final a f2074a;

    interface a {
        void a(androidx.recyclerview.widget.a.b bVar);

        androidx.recyclerview.widget.a.b b(int i4, int i5, int i6, Object obj);
    }

    i(a aVar) {
        this.f2074a = aVar;
    }

    private int a(List<androidx.recyclerview.widget.a.b> list) {
        boolean z4 = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).f1949a != 8) {
                z4 = true;
            } else if (z4) {
                return size;
            }
        }
        return -1;
    }

    private void c(List<androidx.recyclerview.widget.a.b> list, int i4, androidx.recyclerview.widget.a.b bVar, int i5, androidx.recyclerview.widget.a.b bVar2) {
        int i6 = bVar.f1952d;
        int i7 = bVar2.f1950b;
        int i8 = i6 < i7 ? -1 : 0;
        int i9 = bVar.f1950b;
        if (i9 < i7) {
            i8++;
        }
        if (i7 <= i9) {
            bVar.f1950b = i9 + bVar2.f1952d;
        }
        int i10 = bVar2.f1950b;
        if (i10 <= i6) {
            bVar.f1952d = i6 + bVar2.f1952d;
        }
        bVar2.f1950b = i10 + i8;
        list.set(i4, bVar2);
        list.set(i5, bVar);
    }

    private void d(List<androidx.recyclerview.widget.a.b> list, int i4, int i5) {
        androidx.recyclerview.widget.a.b bVar = list.get(i4);
        androidx.recyclerview.widget.a.b bVar2 = list.get(i5);
        int i6 = bVar2.f1949a;
        if (i6 == 1) {
            c(list, i4, bVar, i5, bVar2);
        } else if (i6 == 2) {
            e(list, i4, bVar, i5, bVar2);
        } else {
            if (i6 != 4) {
                return;
            }
            f(list, i4, bVar, i5, bVar2);
        }
    }

    void b(List<androidx.recyclerview.widget.a.b> list) {
        while (true) {
            int iA = a(list);
            if (iA == -1) {
                return;
            } else {
                d(list, iA, iA + 1);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00d6 A[PHI: r0
  0x00d6: PHI (r0v12 int) = (r0v6 int), (r0v16 int) binds: [B:58:0x00d4, B:45:0x00a8] A[DONT_GENERATE, DONT_INLINE]] */
    void e(List<androidx.recyclerview.widget.a.b> list, int i4, androidx.recyclerview.widget.a.b bVar, int i5, androidx.recyclerview.widget.a.b bVar2) {
        boolean z4;
        int i6;
        int i7 = bVar.f1950b;
        int i8 = bVar.f1952d;
        boolean z5 = false;
        int i9 = bVar2.f1950b;
        if (i7 < i8) {
            if (i9 == i7 && bVar2.f1952d == i8 - i7) {
                z4 = false;
                z5 = true;
            } else {
                z4 = false;
            }
        } else if (i9 == i8 + 1 && bVar2.f1952d == i7 - i8) {
            z4 = true;
            z5 = true;
        } else {
            z4 = true;
        }
        int i10 = bVar2.f1950b;
        if (i8 < i10) {
            bVar2.f1950b = i10 - 1;
        } else {
            int i11 = bVar2.f1952d;
            if (i8 < i10 + i11) {
                bVar2.f1952d = i11 - 1;
                bVar.f1949a = 2;
                bVar.f1952d = 1;
                if (bVar2.f1952d == 0) {
                    list.remove(i5);
                    this.f2074a.a(bVar2);
                    return;
                }
                return;
            }
        }
        int i12 = bVar.f1950b;
        int i13 = bVar2.f1950b;
        androidx.recyclerview.widget.a.b bVarB = null;
        if (i12 <= i13) {
            bVar2.f1950b = i13 + 1;
        } else {
            int i14 = bVar2.f1952d;
            if (i12 < i13 + i14) {
                bVarB = this.f2074a.b(2, i12 + 1, (i13 + i14) - i12, null);
                bVar2.f1952d = bVar.f1950b - bVar2.f1950b;
            }
        }
        if (z5) {
            list.set(i4, bVar2);
            list.remove(i5);
            this.f2074a.a(bVar);
            return;
        }
        if (z4) {
            if (bVarB != null) {
                int i15 = bVar.f1950b;
                if (i15 > bVarB.f1950b) {
                    bVar.f1950b = i15 - bVarB.f1952d;
                }
                int i16 = bVar.f1952d;
                if (i16 > bVarB.f1950b) {
                    bVar.f1952d = i16 - bVarB.f1952d;
                }
            }
            int i17 = bVar.f1950b;
            if (i17 > bVar2.f1950b) {
                bVar.f1950b = i17 - bVar2.f1952d;
            }
            i6 = bVar.f1952d;
            if (i6 > bVar2.f1950b) {
                bVar.f1952d = i6 - bVar2.f1952d;
            }
        } else {
            if (bVarB != null) {
                int i18 = bVar.f1950b;
                if (i18 >= bVarB.f1950b) {
                    bVar.f1950b = i18 - bVarB.f1952d;
                }
                int i19 = bVar.f1952d;
                if (i19 >= bVarB.f1950b) {
                    bVar.f1952d = i19 - bVarB.f1952d;
                }
            }
            int i20 = bVar.f1950b;
            if (i20 >= bVar2.f1950b) {
                bVar.f1950b = i20 - bVar2.f1952d;
            }
            i6 = bVar.f1952d;
            if (i6 >= bVar2.f1950b) {
                bVar.f1952d = i6 - bVar2.f1952d;
            }
        }
        list.set(i4, bVar2);
        if (bVar.f1950b != bVar.f1952d) {
            list.set(i5, bVar);
        } else {
            list.remove(i5);
        }
        if (bVarB != null) {
            list.add(i4, bVarB);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    /* JADX WARN: Code duplicated, block: B:12:0x0031  */
    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Code duplicated, block: B:18:0x0054  */
    /* JADX WARN: Code duplicated, block: B:20:0x005e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    void f(List<androidx.recyclerview.widget.a.b> list, int i4, androidx.recyclerview.widget.a.b bVar, int i5, androidx.recyclerview.widget.a.b bVar2) {
        androidx.recyclerview.widget.a.b bVarB;
        int i6;
        int i7;
        int i8;
        int i9 = bVar.f1952d;
        int i10 = bVar2.f1950b;
        androidx.recyclerview.widget.a.b bVarB2 = null;
        if (i9 >= i10) {
            int i11 = bVar2.f1952d;
            if (i9 < i10 + i11) {
                bVar2.f1952d = i11 - 1;
                bVarB = this.f2074a.b(4, bVar.f1950b, 1, bVar2.f1951c);
            }
            i6 = bVar.f1950b;
            i7 = bVar2.f1950b;
            if (i6 <= i7) {
                bVar2.f1950b = i7 + 1;
            } else {
                i8 = bVar2.f1952d;
                if (i6 < i7 + i8) {
                    int i12 = (i7 + i8) - i6;
                    bVarB2 = this.f2074a.b(4, i6 + 1, i12, bVar2.f1951c);
                    bVar2.f1952d -= i12;
                }
            }
            list.set(i5, bVar);
            if (bVar2.f1952d > 0) {
                list.set(i4, bVar2);
            } else {
                list.remove(i4);
                this.f2074a.a(bVar2);
            }
            if (bVarB != null) {
                list.add(i4, bVarB);
            }
            if (bVarB2 != null) {
                list.add(i4, bVarB2);
            }
        }
        bVar2.f1950b = i10 - 1;
        bVarB = null;
        i6 = bVar.f1950b;
        i7 = bVar2.f1950b;
        if (i6 <= i7) {
            bVar2.f1950b = i7 + 1;
        } else {
            i8 = bVar2.f1952d;
            if (i6 < i7 + i8) {
                int i13 = (i7 + i8) - i6;
                bVarB2 = this.f2074a.b(4, i6 + 1, i13, bVar2.f1951c);
                bVar2.f1952d -= i13;
            }
        }
        list.set(i5, bVar);
        if (bVar2.f1952d > 0) {
            list.set(i4, bVar2);
        } else {
            list.remove(i4);
            this.f2074a.a(bVar2);
        }
        if (bVarB != null) {
            list.add(i4, bVarB);
        }
        if (bVarB2 != null) {
            list.add(i4, bVarB2);
        }
    }
}
