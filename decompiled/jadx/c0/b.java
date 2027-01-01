package c0;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class b {

    public interface a<T> {
        void a(T t4, Rect rect);
    }

    /* JADX INFO: renamed from: c0.b$b, reason: collision with other inner class name */
    public interface InterfaceC0022b<T, V> {
        int a(T t4);

        V b(T t4, int i4);
    }

    private static class c<T> implements Comparator<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Rect f2416b = new Rect();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Rect f2417c = new Rect();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f2418d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final a<T> f2419e;

        c(boolean z4, a<T> aVar) {
            this.f2418d = z4;
            this.f2419e = aVar;
        }

        @Override // java.util.Comparator
        public int compare(T t4, T t5) {
            Rect rect = this.f2416b;
            Rect rect2 = this.f2417c;
            this.f2419e.a(t4, rect);
            this.f2419e.a(t5, rect2);
            int i4 = rect.top;
            int i5 = rect2.top;
            if (i4 < i5) {
                return -1;
            }
            if (i4 > i5) {
                return 1;
            }
            int i6 = rect.left;
            int i7 = rect2.left;
            if (i6 < i7) {
                return this.f2418d ? 1 : -1;
            }
            if (i6 > i7) {
                return this.f2418d ? -1 : 1;
            }
            int i8 = rect.bottom;
            int i9 = rect2.bottom;
            if (i8 < i9) {
                return -1;
            }
            if (i8 > i9) {
                return 1;
            }
            int i10 = rect.right;
            int i11 = rect2.right;
            if (i10 < i11) {
                return this.f2418d ? 1 : -1;
            }
            if (i10 > i11) {
                return this.f2418d ? -1 : 1;
            }
            return 0;
        }
    }

    private static boolean a(int i4, Rect rect, Rect rect2, Rect rect3) {
        boolean zB = b(i4, rect, rect2);
        if (b(i4, rect, rect3) || !zB) {
            return false;
        }
        return !j(i4, rect, rect3) || i4 == 17 || i4 == 66 || k(i4, rect, rect2) < m(i4, rect, rect3);
    }

    private static boolean b(int i4, Rect rect, Rect rect2) {
        if (i4 != 17) {
            if (i4 != 33) {
                if (i4 != 66) {
                    if (i4 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0053  */
    /* JADX WARN: Code duplicated, block: B:23:0x005c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:30:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0069 A[SYNTHETIC] */
    public static <L, T> T c(L l4, InterfaceC0022b<L, T> interfaceC0022b, a<T> aVar, T t4, Rect rect, int i4) {
        int iWidth;
        T t5;
        int iA;
        Rect rect2;
        T tB;
        int iHeight;
        Rect rect3 = new Rect(rect);
        if (i4 != 17) {
            if (i4 == 33) {
                iHeight = rect.height() + 1;
            } else if (i4 == 66) {
                iWidth = -(rect.width() + 1);
            } else {
                if (i4 != 130) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                }
                iHeight = -(rect.height() + 1);
            }
            rect3.offset(0, iHeight);
            t5 = null;
            iA = interfaceC0022b.a(l4);
            rect2 = new Rect();
            for (int i5 = 0; i5 < iA; i5++) {
                tB = interfaceC0022b.b(l4, i5);
                if (tB == t4) {
                    aVar.a(tB, rect2);
                    if (h(i4, rect, rect2, rect3)) {
                        rect3.set(rect2);
                        t5 = tB;
                    }
                }
            }
            return t5;
        }
        iWidth = rect.width() + 1;
        rect3.offset(iWidth, 0);
        t5 = null;
        iA = interfaceC0022b.a(l4);
        rect2 = new Rect();
        while (i5 < iA) {
            tB = interfaceC0022b.b(l4, i5);
            if (tB == t4) {
                aVar.a(tB, rect2);
                if (h(i4, rect, rect2, rect3)) {
                    rect3.set(rect2);
                    t5 = tB;
                }
            }
        }
        return t5;
    }

    public static <L, T> T d(L l4, InterfaceC0022b<L, T> interfaceC0022b, a<T> aVar, T t4, int i4, boolean z4, boolean z5) {
        int iA = interfaceC0022b.a(l4);
        ArrayList arrayList = new ArrayList(iA);
        for (int i5 = 0; i5 < iA; i5++) {
            arrayList.add(interfaceC0022b.b(l4, i5));
        }
        Collections.sort(arrayList, new c(z4, aVar));
        if (i4 == 1) {
            return (T) f(t4, arrayList, z5);
        }
        if (i4 == 2) {
            return (T) e(t4, arrayList, z5);
        }
        throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
    }

    private static <T> T e(T t4, ArrayList<T> arrayList, boolean z4) {
        int size = arrayList.size();
        int iLastIndexOf = (t4 == null ? -1 : arrayList.lastIndexOf(t4)) + 1;
        if (iLastIndexOf < size) {
            return arrayList.get(iLastIndexOf);
        }
        if (!z4 || size <= 0) {
            return null;
        }
        return arrayList.get(0);
    }

    private static <T> T f(T t4, ArrayList<T> arrayList, boolean z4) {
        int size = arrayList.size();
        int iIndexOf = (t4 == null ? size : arrayList.indexOf(t4)) - 1;
        if (iIndexOf >= 0) {
            return arrayList.get(iIndexOf);
        }
        if (!z4 || size <= 0) {
            return null;
        }
        return arrayList.get(size - 1);
    }

    private static int g(int i4, int i5) {
        return (i4 * 13 * i4) + (i5 * i5);
    }

    private static boolean h(int i4, Rect rect, Rect rect2, Rect rect3) {
        if (!i(rect, rect2, i4)) {
            return false;
        }
        if (i(rect, rect3, i4) && !a(i4, rect, rect2, rect3)) {
            return !a(i4, rect, rect3, rect2) && g(k(i4, rect, rect2), o(i4, rect, rect2)) < g(k(i4, rect, rect3), o(i4, rect, rect3));
        }
        return true;
    }

    private static boolean i(Rect rect, Rect rect2, int i4) {
        if (i4 == 17) {
            int i5 = rect.right;
            int i6 = rect2.right;
            return (i5 > i6 || rect.left >= i6) && rect.left > rect2.left;
        }
        if (i4 == 33) {
            int i7 = rect.bottom;
            int i8 = rect2.bottom;
            return (i7 > i8 || rect.top >= i8) && rect.top > rect2.top;
        }
        if (i4 == 66) {
            int i9 = rect.left;
            int i10 = rect2.left;
            return (i9 < i10 || rect.right <= i10) && rect.right < rect2.right;
        }
        if (i4 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i11 = rect.top;
        int i12 = rect2.top;
        return (i11 < i12 || rect.bottom <= i12) && rect.bottom < rect2.bottom;
    }

    private static boolean j(int i4, Rect rect, Rect rect2) {
        if (i4 == 17) {
            return rect.left >= rect2.right;
        }
        if (i4 == 33) {
            return rect.top >= rect2.bottom;
        }
        if (i4 == 66) {
            return rect.right <= rect2.left;
        }
        if (i4 == 130) {
            return rect.bottom <= rect2.top;
        }
        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
    }

    private static int k(int i4, Rect rect, Rect rect2) {
        return Math.max(0, l(i4, rect, rect2));
    }

    private static int l(int i4, Rect rect, Rect rect2) {
        int i5;
        int i6;
        if (i4 == 17) {
            i5 = rect.left;
            i6 = rect2.right;
        } else if (i4 == 33) {
            i5 = rect.top;
            i6 = rect2.bottom;
        } else if (i4 == 66) {
            i5 = rect2.left;
            i6 = rect.right;
        } else {
            if (i4 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i5 = rect2.top;
            i6 = rect.bottom;
        }
        return i5 - i6;
    }

    private static int m(int i4, Rect rect, Rect rect2) {
        return Math.max(1, n(i4, rect, rect2));
    }

    private static int n(int i4, Rect rect, Rect rect2) {
        int i5;
        int i6;
        if (i4 == 17) {
            i5 = rect.left;
            i6 = rect2.left;
        } else if (i4 == 33) {
            i5 = rect.top;
            i6 = rect2.top;
        } else if (i4 == 66) {
            i5 = rect2.right;
            i6 = rect.right;
        } else {
            if (i4 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i5 = rect2.bottom;
            i6 = rect.bottom;
        }
        return i5 - i6;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    private static int o(int i4, Rect rect, Rect rect2) {
        int iHeight;
        int i5;
        int iHeight2;
        if (i4 == 17) {
            iHeight = rect.top + (rect.height() / 2);
            i5 = rect2.top;
            iHeight2 = rect2.height();
        } else {
            if (i4 != 33) {
                if (i4 == 66) {
                    iHeight = rect.top + (rect.height() / 2);
                    i5 = rect2.top;
                    iHeight2 = rect2.height();
                } else if (i4 != 130) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                }
            }
            iHeight = rect.left + (rect.width() / 2);
            i5 = rect2.left;
            iHeight2 = rect2.width();
        }
        return Math.abs(iHeight - (i5 + (iHeight2 / 2)));
    }
}
