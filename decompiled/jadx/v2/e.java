package v2;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class e<E> extends c<E> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f6290e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object[] f6291f = new Object[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f6293c = f6291f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6294d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(e3.d dVar) {
            this();
        }
    }

    private final void e(int i4, Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        int length = this.f6293c.length;
        while (i4 < length && it.hasNext()) {
            this.f6293c[i4] = it.next();
            i4++;
        }
        int i5 = this.f6292b;
        for (int i6 = 0; i6 < i5 && it.hasNext(); i6++) {
            this.f6293c[i6] = it.next();
        }
        this.f6294d = size() + collection.size();
    }

    private final void f(int i4) {
        Object[] objArr = new Object[i4];
        Object[] objArr2 = this.f6293c;
        i.e(objArr2, objArr, 0, this.f6292b, objArr2.length);
        Object[] objArr3 = this.f6293c;
        int length = objArr3.length;
        int i5 = this.f6292b;
        i.e(objArr3, objArr, length - i5, 0, i5);
        this.f6292b = 0;
        this.f6293c = objArr;
    }

    private final int g(int i4) {
        return i4 == 0 ? j.q(this.f6293c) : i4 - 1;
    }

    private final void h(int i4) {
        if (i4 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f6293c;
        if (i4 <= objArr.length) {
            return;
        }
        if (objArr == f6291f) {
            this.f6293c = new Object[g3.l.b(i4, 10)];
        } else {
            f(b.f6281b.e(objArr.length, i4));
        }
    }

    private final int i(int i4) {
        if (i4 == j.q(this.f6293c)) {
            return 0;
        }
        return i4 + 1;
    }

    private final int j(int i4) {
        return i4 < 0 ? i4 + this.f6293c.length : i4;
    }

    private final int k(int i4) {
        Object[] objArr = this.f6293c;
        return i4 >= objArr.length ? i4 - objArr.length : i4;
    }

    @Override // v2.c
    public int a() {
        return this.f6294d;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i4, E e4) {
        b.f6281b.c(i4, size());
        if (i4 == size()) {
            d(e4);
            return;
        }
        if (i4 == 0) {
            c(e4);
            return;
        }
        h(size() + 1);
        int iK = k(this.f6292b + i4);
        if (i4 < ((size() + 1) >> 1)) {
            int iG = g(iK);
            int iG2 = g(this.f6292b);
            int i5 = this.f6292b;
            if (iG >= i5) {
                Object[] objArr = this.f6293c;
                objArr[iG2] = objArr[i5];
                i.e(objArr, objArr, i5, i5 + 1, iG + 1);
            } else {
                Object[] objArr2 = this.f6293c;
                i.e(objArr2, objArr2, i5 - 1, i5, objArr2.length);
                Object[] objArr3 = this.f6293c;
                objArr3[objArr3.length - 1] = objArr3[0];
                i.e(objArr3, objArr3, 0, 1, iG + 1);
            }
            this.f6293c[iG] = e4;
            this.f6292b = iG2;
        } else {
            int iK2 = k(this.f6292b + size());
            Object[] objArr4 = this.f6293c;
            if (iK < iK2) {
                i.e(objArr4, objArr4, iK + 1, iK, iK2);
            } else {
                i.e(objArr4, objArr4, 1, 0, iK2);
                Object[] objArr5 = this.f6293c;
                objArr5[0] = objArr5[objArr5.length - 1];
                i.e(objArr5, objArr5, iK + 1, iK, objArr5.length - 1);
            }
            this.f6293c[iK] = e4;
        }
        this.f6294d = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e4) {
        d(e4);
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i4, Collection<? extends E> collection) {
        e3.f.e(collection, "elements");
        b.f6281b.c(i4, size());
        if (collection.isEmpty()) {
            return false;
        }
        if (i4 == size()) {
            return addAll(collection);
        }
        h(size() + collection.size());
        int iK = k(this.f6292b + size());
        int iK2 = k(this.f6292b + i4);
        int size = collection.size();
        if (i4 < ((size() + 1) >> 1)) {
            int i5 = this.f6292b;
            int length = i5 - size;
            if (iK2 < i5) {
                Object[] objArr = this.f6293c;
                i.e(objArr, objArr, length, i5, objArr.length);
                Object[] objArr2 = this.f6293c;
                if (size >= iK2) {
                    i.e(objArr2, objArr2, objArr2.length - size, 0, iK2);
                } else {
                    i.e(objArr2, objArr2, objArr2.length - size, 0, size);
                    Object[] objArr3 = this.f6293c;
                    i.e(objArr3, objArr3, 0, size, iK2);
                }
            } else if (length >= 0) {
                Object[] objArr4 = this.f6293c;
                i.e(objArr4, objArr4, length, i5, iK2);
            } else {
                Object[] objArr5 = this.f6293c;
                length += objArr5.length;
                int i6 = iK2 - i5;
                int length2 = objArr5.length - length;
                if (length2 >= i6) {
                    i.e(objArr5, objArr5, length, i5, iK2);
                } else {
                    i.e(objArr5, objArr5, length, i5, i5 + length2);
                    Object[] objArr6 = this.f6293c;
                    i.e(objArr6, objArr6, 0, this.f6292b + length2, iK2);
                }
            }
            this.f6292b = length;
            e(j(iK2 - size), collection);
        } else {
            int length3 = iK2 + size;
            if (iK2 < iK) {
                int i7 = size + iK;
                Object[] objArr7 = this.f6293c;
                if (i7 <= objArr7.length) {
                    i.e(objArr7, objArr7, length3, iK2, iK);
                } else if (length3 >= objArr7.length) {
                    length3 -= objArr7.length;
                    i.e(objArr7, objArr7, length3, iK2, iK);
                } else {
                    int length4 = iK - (i7 - objArr7.length);
                    i.e(objArr7, objArr7, 0, length4, iK);
                    Object[] objArr8 = this.f6293c;
                    i.e(objArr8, objArr8, length3, iK2, length4);
                }
            } else {
                Object[] objArr9 = this.f6293c;
                i.e(objArr9, objArr9, size, 0, iK);
                Object[] objArr10 = this.f6293c;
                if (length3 >= objArr10.length) {
                    i.e(objArr10, objArr10, length3 - objArr10.length, iK2, objArr10.length);
                } else {
                    i.e(objArr10, objArr10, 0, objArr10.length - size, objArr10.length);
                    Object[] objArr11 = this.f6293c;
                    i.e(objArr11, objArr11, length3, iK2, objArr11.length - size);
                }
            }
            e(iK2, collection);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends E> collection) {
        e3.f.e(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        h(size() + collection.size());
        e(k(this.f6292b + size()), collection);
        return true;
    }

    @Override // v2.c
    public E b(int i4) {
        b.f6281b.b(i4, size());
        if (i4 == o.k(this)) {
            return m();
        }
        if (i4 == 0) {
            return l();
        }
        int iK = k(this.f6292b + i4);
        E e4 = (E) this.f6293c[iK];
        if (i4 < (size() >> 1)) {
            int i5 = this.f6292b;
            if (iK >= i5) {
                Object[] objArr = this.f6293c;
                i.e(objArr, objArr, i5 + 1, i5, iK);
            } else {
                Object[] objArr2 = this.f6293c;
                i.e(objArr2, objArr2, 1, 0, iK);
                Object[] objArr3 = this.f6293c;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i6 = this.f6292b;
                i.e(objArr3, objArr3, i6 + 1, i6, objArr3.length - 1);
            }
            Object[] objArr4 = this.f6293c;
            int i7 = this.f6292b;
            objArr4[i7] = null;
            this.f6292b = i(i7);
        } else {
            int iK2 = k(this.f6292b + o.k(this));
            Object[] objArr5 = this.f6293c;
            if (iK <= iK2) {
                i.e(objArr5, objArr5, iK, iK + 1, iK2 + 1);
            } else {
                i.e(objArr5, objArr5, iK, iK + 1, objArr5.length);
                Object[] objArr6 = this.f6293c;
                objArr6[objArr6.length - 1] = objArr6[0];
                i.e(objArr6, objArr6, 0, 1, iK2 + 1);
            }
            this.f6293c[iK2] = null;
        }
        this.f6294d = size() - 1;
        return e4;
    }

    public final void c(E e4) {
        h(size() + 1);
        int iG = g(this.f6292b);
        this.f6292b = iG;
        this.f6293c[iG] = e4;
        this.f6294d = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        int iK = k(this.f6292b + size());
        int i4 = this.f6292b;
        if (i4 < iK) {
            i.k(this.f6293c, null, i4, iK);
        } else if (!isEmpty()) {
            Object[] objArr = this.f6293c;
            i.k(objArr, null, this.f6292b, objArr.length);
            i.k(this.f6293c, null, 0, iK);
        }
        this.f6292b = 0;
        this.f6294d = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(E e4) {
        h(size() + 1);
        this.f6293c[k(this.f6292b + size())] = e4;
        this.f6294d = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i4) {
        b.f6281b.b(i4, size());
        return (E) this.f6293c[k(this.f6292b + i4)];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int iK = k(this.f6292b + size());
        int length = this.f6292b;
        if (length < iK) {
            while (length < iK) {
                if (!e3.f.a(obj, this.f6293c[length])) {
                    length++;
                }
            }
            return -1;
        }
        if (length < iK) {
            return -1;
        }
        int length2 = this.f6293c.length;
        while (length < length2) {
            if (!e3.f.a(obj, this.f6293c[length])) {
                length++;
            }
        }
        for (int i4 = 0; i4 < iK; i4++) {
            if (e3.f.a(obj, this.f6293c[i4])) {
                length = i4 + this.f6293c.length;
            }
        }
        return -1;
        return length - this.f6292b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    public final E l() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        Object[] objArr = this.f6293c;
        int i4 = this.f6292b;
        E e4 = (E) objArr[i4];
        objArr[i4] = null;
        this.f6292b = i(i4);
        this.f6294d = size() - 1;
        return e4;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        int iQ;
        int iK = k(this.f6292b + size());
        int i4 = this.f6292b;
        if (i4 < iK) {
            iQ = iK - 1;
            if (i4 <= iQ) {
                while (!e3.f.a(obj, this.f6293c[iQ])) {
                    if (iQ != i4) {
                        iQ--;
                    }
                }
                return iQ - this.f6292b;
            }
            return -1;
        }
        if (i4 > iK) {
            for (int i5 = iK - 1; -1 < i5; i5--) {
                if (e3.f.a(obj, this.f6293c[i5])) {
                    iQ = i5 + this.f6293c.length;
                    return iQ - this.f6292b;
                }
            }
            iQ = j.q(this.f6293c);
            int i6 = this.f6292b;
            if (i6 <= iQ) {
                while (!e3.f.a(obj, this.f6293c[iQ])) {
                    if (iQ != i6) {
                        iQ--;
                    }
                }
                return iQ - this.f6292b;
            }
        }
        return -1;
    }

    public final E m() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        int iK = k(this.f6292b + o.k(this));
        Object[] objArr = this.f6293c;
        E e4 = (E) objArr[iK];
        objArr[iK] = null;
        this.f6294d = size() - 1;
        return e4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<? extends Object> collection) {
        int iK;
        e3.f.e(collection, "elements");
        boolean z4 = false;
        z4 = false;
        z4 = false;
        if (!isEmpty()) {
            if ((this.f6293c.length == 0) == false) {
                int iK2 = k(this.f6292b + size());
                int i4 = this.f6292b;
                if (i4 < iK2) {
                    iK = i4;
                    while (i4 < iK2) {
                        Object obj = this.f6293c[i4];
                        if (!collection.contains(obj)) {
                            this.f6293c[iK] = obj;
                            iK++;
                        } else {
                            z4 = true;
                        }
                        i4++;
                    }
                    i.k(this.f6293c, null, iK, iK2);
                } else {
                    int length = this.f6293c.length;
                    boolean z5 = false;
                    int i5 = i4;
                    while (i4 < length) {
                        Object[] objArr = this.f6293c;
                        Object obj2 = objArr[i4];
                        objArr[i4] = null;
                        if (!collection.contains(obj2)) {
                            this.f6293c[i5] = obj2;
                            i5++;
                        } else {
                            z5 = true;
                        }
                        i4++;
                    }
                    iK = k(i5);
                    for (int i6 = 0; i6 < iK2; i6++) {
                        Object[] objArr2 = this.f6293c;
                        Object obj3 = objArr2[i6];
                        objArr2[i6] = null;
                        if (!collection.contains(obj3)) {
                            this.f6293c[iK] = obj3;
                            iK = i(iK);
                        } else {
                            z5 = true;
                        }
                    }
                    z4 = z5;
                }
                if (z4) {
                    this.f6294d = j(iK - this.f6292b);
                }
            }
        }
        return z4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<? extends Object> collection) {
        int iK;
        e3.f.e(collection, "elements");
        boolean z4 = false;
        z4 = false;
        z4 = false;
        if (!isEmpty()) {
            if ((this.f6293c.length == 0) == false) {
                int iK2 = k(this.f6292b + size());
                int i4 = this.f6292b;
                if (i4 < iK2) {
                    iK = i4;
                    while (i4 < iK2) {
                        Object obj = this.f6293c[i4];
                        if (collection.contains(obj)) {
                            this.f6293c[iK] = obj;
                            iK++;
                        } else {
                            z4 = true;
                        }
                        i4++;
                    }
                    i.k(this.f6293c, null, iK, iK2);
                } else {
                    int length = this.f6293c.length;
                    boolean z5 = false;
                    int i5 = i4;
                    while (i4 < length) {
                        Object[] objArr = this.f6293c;
                        Object obj2 = objArr[i4];
                        objArr[i4] = null;
                        if (collection.contains(obj2)) {
                            this.f6293c[i5] = obj2;
                            i5++;
                        } else {
                            z5 = true;
                        }
                        i4++;
                    }
                    iK = k(i5);
                    for (int i6 = 0; i6 < iK2; i6++) {
                        Object[] objArr2 = this.f6293c;
                        Object obj3 = objArr2[i6];
                        objArr2[i6] = null;
                        if (collection.contains(obj3)) {
                            this.f6293c[iK] = obj3;
                            iK = i(iK);
                        } else {
                            z5 = true;
                        }
                    }
                    z4 = z5;
                }
                if (z4) {
                    this.f6294d = j(iK - this.f6292b);
                }
            }
        }
        return z4;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i4, E e4) {
        b.f6281b.b(i4, size());
        int iK = k(this.f6292b + i4);
        Object[] objArr = this.f6293c;
        E e5 = (E) objArr[iK];
        objArr[iK] = e4;
        return e5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] tArr) {
        e3.f.e(tArr, "array");
        if (tArr.length < size()) {
            tArr = (T[]) g.a(tArr, size());
        }
        int iK = k(this.f6292b + size());
        int i4 = this.f6292b;
        if (i4 < iK) {
            i.g(this.f6293c, tArr, 0, i4, iK, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr = this.f6293c;
            i.e(objArr, tArr, 0, this.f6292b, objArr.length);
            Object[] objArr2 = this.f6293c;
            i.e(objArr2, tArr, objArr2.length - this.f6292b, 0, iK);
        }
        return (T[]) n.e(size(), tArr);
    }
}
