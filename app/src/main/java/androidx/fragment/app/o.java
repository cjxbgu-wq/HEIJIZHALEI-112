package androidx.fragment.app;

import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f1610a = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8, 10};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final q f1611b = new p();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final q f1612c = w();

    static class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f1613b;

        a(ArrayList arrayList) {
            this.f1613b = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            o.A(this.f1613b, 4);
        }
    }

    static class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f1614b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ q f1615c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ View f1616d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Fragment f1617e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ArrayList f1618f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ ArrayList f1619g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ ArrayList f1620h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Object f1621i;

        b(Object obj, q qVar, View view, Fragment fragment, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Object obj2) {
            this.f1614b = obj;
            this.f1615c = qVar;
            this.f1616d = view;
            this.f1617e = fragment;
            this.f1618f = arrayList;
            this.f1619g = arrayList2;
            this.f1620h = arrayList3;
            this.f1621i = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj = this.f1614b;
            if (obj != null) {
                this.f1615c.p(obj, this.f1616d);
                this.f1619g.addAll(o.k(this.f1615c, this.f1614b, this.f1617e, this.f1618f, this.f1616d));
            }
            if (this.f1620h != null) {
                if (this.f1621i != null) {
                    ArrayList<View> arrayList = new ArrayList<>();
                    arrayList.add(this.f1616d);
                    this.f1615c.q(this.f1621i, this.f1620h, arrayList);
                }
                this.f1620h.clear();
                this.f1620h.add(this.f1616d);
            }
        }
    }

    static class c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Fragment f1622b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Fragment f1623c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f1624d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ pkg_k.a f1625e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ View f1626f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ q f1627g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Rect f1628h;

        c(Fragment fragment, Fragment fragment2, boolean z4, pkg_k.a aVar, View view, q qVar, Rect rect) {
            this.f1622b = fragment;
            this.f1623c = fragment2;
            this.f1624d = z4;
            this.f1625e = aVar;
            this.f1626f = view;
            this.f1627g = qVar;
            this.f1628h = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            o.f(this.f1622b, this.f1623c, this.f1624d, this.f1625e, false);
            View view = this.f1626f;
            if (view != null) {
                this.f1627g.k(view, this.f1628h);
            }
        }
    }

    static class d implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q f1629b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ pkg_k.a f1630c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Object f1631d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f1632e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ArrayList f1633f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ View f1634g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Fragment f1635h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Fragment f1636i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f1637j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ ArrayList f1638k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Object f1639l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ Rect f1640m;

        d(q qVar, pkg_k.a aVar, Object obj, e eVar, ArrayList arrayList, View view, Fragment fragment, Fragment fragment2, boolean z4, ArrayList arrayList2, Object obj2, Rect rect) {
            this.f1629b = qVar;
            this.f1630c = aVar;
            this.f1631d = obj;
            this.f1632e = eVar;
            this.f1633f = arrayList;
            this.f1634g = view;
            this.f1635h = fragment;
            this.f1636i = fragment2;
            this.f1637j = z4;
            this.f1638k = arrayList2;
            this.f1639l = obj2;
            this.f1640m = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            pkg_k.a<String, View> aVarH = o.h(this.f1629b, this.f1630c, this.f1631d, this.f1632e);
            if (aVarH != null) {
                this.f1633f.addAll(aVarH.values());
                this.f1633f.add(this.f1634g);
            }
            o.f(this.f1635h, this.f1636i, this.f1637j, aVarH, false);
            Object obj = this.f1631d;
            if (obj != null) {
                this.f1629b.z(obj, this.f1638k, this.f1633f);
                View viewS = o.s(aVarH, this.f1632e, this.f1639l, this.f1637j);
                if (viewS != null) {
                    this.f1629b.k(viewS, this.f1640m);
                }
            }
        }
    }

    static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Fragment f1641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1642b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public androidx.fragment.app.a f1643c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Fragment f1644d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f1645e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public androidx.fragment.app.a f1646f;

        e() {
        }
    }

    static void A(ArrayList<View> arrayList, int i4) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            arrayList.get(size).setVisibility(i4);
        }
    }

    static void B(j jVar, ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i4, int i5, boolean z4) {
        if (jVar.f1517q < 1) {
            return;
        }
        SparseArray sparseArray = new SparseArray();
        for (int i6 = i4; i6 < i5; i6++) {
            androidx.fragment.app.a aVar = arrayList.get(i6);
            if (arrayList2.get(i6).booleanValue()) {
                e(aVar, sparseArray, z4);
            } else {
                c(aVar, sparseArray, z4);
            }
        }
        if (sparseArray.size() != 0) {
            View view = new View(jVar.f1518r.i());
            int size = sparseArray.size();
            for (int i7 = 0; i7 < size; i7++) {
                int iKeyAt = sparseArray.keyAt(i7);
                pkg_k.a<String, String> aVarD = d(iKeyAt, arrayList, arrayList2, i4, i5);
                e eVar = (e) sparseArray.valueAt(i7);
                if (z4) {
                    o(jVar, iKeyAt, eVar, view, aVarD);
                } else {
                    n(jVar, iKeyAt, eVar, view, aVarD);
                }
            }
        }
    }

    private static void a(ArrayList<View> arrayList, pkg_k.a<String, View> aVar, Collection<String> collection) {
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View viewM = aVar.m(size);
            if (collection.contains(pkg_y.p.z(viewM))) {
                arrayList.add(viewM);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x006a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0081  */
    /* JADX WARN: Code duplicated, block: B:56:0x0085  */
    /* JADX WARN: Code duplicated, block: B:62:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x009a  */
    /* JADX WARN: Code duplicated, block: B:64:0x009f  */
    /* JADX WARN: Code duplicated, block: B:68:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ab  */
    private static void b(androidx.fragment.app.a aVar, pkg_n.a aVar2, SparseArray<e> sparseArray, boolean z4, boolean z5) {
        int i4;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        View view;
        boolean z10;
        Fragment fragment = aVar2.f1603b;
        if (fragment == null || (i4 = fragment.f1431x) == 0) {
            return;
        }
        int i5 = z4 ? f1610a[aVar2.f1602a] : aVar2.f1602a;
        boolean z11 = false;
        if (i5 == 1) {
            if (z5) {
                z6 = fragment.N;
            } else if (!fragment.f1419l || fragment.f1433z) {
                z6 = false;
            } else {
                z6 = true;
            }
            z7 = false;
            z8 = false;
            z11 = z6;
            z9 = true;
        } else if (i5 == 3) {
            boolean z12 = fragment.f1419l;
            if (z5 ? !z12 || fragment.f1433z : z12 || (view = fragment.H) == null || view.getVisibility() != 0 || fragment.P < 0.0f) {
                z10 = false;
            } else {
                z10 = true;
            }
            z8 = z10;
            z9 = false;
            z7 = true;
        } else if (i5 == 4) {
            if (!z5 ? !(!fragment.f1419l || fragment.f1433z) : fragment.O && fragment.f1419l && fragment.f1433z) {
                z10 = false;
            } else {
                z10 = true;
            }
            z8 = z10;
            z9 = false;
            z7 = true;
        } else if (i5 == 5) {
            if (!z5) {
                z6 = fragment.f1433z;
            } else if (fragment.O && !fragment.f1433z && fragment.f1419l) {
                z6 = true;
            } else {
                z6 = false;
            }
            z7 = false;
            z8 = false;
            z11 = z6;
            z9 = true;
        } else if (i5 == 6) {
            boolean z13 = fragment.f1419l;
            if (z5) {
                z10 = false;
            } else {
                z10 = false;
            }
            z8 = z10;
            z9 = false;
            z7 = true;
        } else if (i5 != 7) {
            z9 = false;
            z7 = false;
            z8 = false;
        } else {
            if (z5) {
                z6 = fragment.N;
            } else {
                if (fragment.f1419l) {
                }
                z6 = false;
            }
            z7 = false;
            z8 = false;
            z11 = z6;
            z9 = true;
        }
        e eVarP = sparseArray.get(i4);
        if (z11) {
            eVarP = p(eVarP, sparseArray, i4);
            eVarP.f1641a = fragment;
            eVarP.f1642b = z4;
            eVarP.f1643c = aVar;
        }
        e eVarP2 = eVarP;
        if (!z5 && z9) {
            if (eVarP2 != null && eVarP2.f1644d == fragment) {
                eVarP2.f1644d = null;
            }
            j jVar = aVar.f1455s;
            if (fragment.f1409b < 1 && jVar.f1517q >= 1 && !aVar.f1600q) {
                jVar.I0(fragment);
                jVar.Q0(fragment, 1, 0, 0, false);
            }
        }
        if (z8 && (eVarP2 == null || eVarP2.f1644d == null)) {
            eVarP2 = p(eVarP2, sparseArray, i4);
            eVarP2.f1644d = fragment;
            eVarP2.f1645e = z4;
            eVarP2.f1646f = aVar;
        }
        if (z5 || !z7 || eVarP2 == null || eVarP2.f1641a != fragment) {
            return;
        }
        eVarP2.f1641a = null;
    }

    public static void c(androidx.fragment.app.a aVar, SparseArray<e> sparseArray, boolean z4) {
        int size = aVar.f1584a.size();
        for (int i4 = 0; i4 < size; i4++) {
            b(aVar, aVar.f1584a.get(i4), sparseArray, false, z4);
        }
    }

    private static pkg_k.a<String, String> d(int i4, ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i5, int i6) {
        ArrayList<String> arrayList3;
        ArrayList<String> arrayList4;
        pkg_k.a<String, String> aVar = new pkg_k.a<>();
        for (int i7 = i6 - 1; i7 >= i5; i7--) {
            androidx.fragment.app.a aVar2 = arrayList.get(i7);
            if (aVar2.q(i4)) {
                boolean zBooleanValue = arrayList2.get(i7).booleanValue();
                ArrayList<String> arrayList5 = aVar2.f1598o;
                if (arrayList5 != null) {
                    int size = arrayList5.size();
                    if (zBooleanValue) {
                        arrayList3 = aVar2.f1598o;
                        arrayList4 = aVar2.f1599p;
                    } else {
                        ArrayList<String> arrayList6 = aVar2.f1598o;
                        arrayList3 = aVar2.f1599p;
                        arrayList4 = arrayList6;
                    }
                    for (int i8 = 0; i8 < size; i8++) {
                        String str = arrayList4.get(i8);
                        String str2 = arrayList3.get(i8);
                        String strRemove = aVar.remove(str2);
                        if (strRemove != null) {
                            aVar.put(str, strRemove);
                        } else {
                            aVar.put(str, str2);
                        }
                    }
                }
            }
        }
        return aVar;
    }

    public static void e(androidx.fragment.app.a aVar, SparseArray<e> sparseArray, boolean z4) {
        if (aVar.f1455s.f1519s.f()) {
            for (int size = aVar.f1584a.size() - 1; size >= 0; size--) {
                b(aVar, aVar.f1584a.get(size), sparseArray, true, z4);
            }
        }
    }

    static void f(Fragment fragment, Fragment fragment2, boolean z4, pkg_k.a<String, View> aVar, boolean z5) {
        if (z4) {
            fragment2.r();
        } else {
            fragment.r();
        }
    }

    private static boolean g(q qVar, List<Object> list) {
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (!qVar.e(list.get(i4))) {
                return false;
            }
        }
        return true;
    }

    static pkg_k.a<String, View> h(q qVar, pkg_k.a<String, String> aVar, Object obj, e eVar) {
        ArrayList<String> arrayList;
        Fragment fragment = eVar.f1641a;
        View viewK = fragment.K();
        if (aVar.isEmpty() || obj == null || viewK == null) {
            aVar.clear();
            return null;
        }
        pkg_k.a<String, View> aVar2 = new pkg_k.a<>();
        qVar.j(aVar2, viewK);
        androidx.fragment.app.a aVar3 = eVar.f1643c;
        if (eVar.f1642b) {
            fragment.t();
            arrayList = aVar3.f1598o;
        } else {
            fragment.r();
            arrayList = aVar3.f1599p;
        }
        if (arrayList != null) {
            aVar2.o(arrayList);
            aVar2.o(aVar.values());
        }
        x(aVar, aVar2);
        return aVar2;
    }

    private static pkg_k.a<String, View> i(q qVar, pkg_k.a<String, String> aVar, Object obj, e eVar) {
        ArrayList<String> arrayList;
        if (aVar.isEmpty() || obj == null) {
            aVar.clear();
            return null;
        }
        Fragment fragment = eVar.f1644d;
        pkg_k.a<String, View> aVar2 = new pkg_k.a<>();
        qVar.j(aVar2, fragment.b1());
        androidx.fragment.app.a aVar3 = eVar.f1646f;
        if (eVar.f1645e) {
            fragment.r();
            arrayList = aVar3.f1599p;
        } else {
            fragment.t();
            arrayList = aVar3.f1598o;
        }
        aVar2.o(arrayList);
        aVar.o(aVar2.keySet());
        return aVar2;
    }

    private static q j(Fragment fragment, Fragment fragment2) {
        ArrayList arrayList = new ArrayList();
        if (fragment != null) {
            Object objS = fragment.s();
            if (objS != null) {
                arrayList.add(objS);
            }
            Object objE = fragment.E();
            if (objE != null) {
                arrayList.add(objE);
            }
            Object objG = fragment.G();
            if (objG != null) {
                arrayList.add(objG);
            }
        }
        if (fragment2 != null) {
            Object objQ = fragment2.q();
            if (objQ != null) {
                arrayList.add(objQ);
            }
            Object objB = fragment2.B();
            if (objB != null) {
                arrayList.add(objB);
            }
            Object objF = fragment2.F();
            if (objF != null) {
                arrayList.add(objF);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        q qVar = f1611b;
        if (qVar != null && g(qVar, arrayList)) {
            return qVar;
        }
        q qVar2 = f1612c;
        if (qVar2 != null && g(qVar2, arrayList)) {
            return qVar2;
        }
        if (qVar == null && qVar2 == null) {
            return null;
        }
        throw new IllegalArgumentException("Invalid Transition types");
    }

    static ArrayList<View> k(q qVar, Object obj, Fragment fragment, ArrayList<View> arrayList, View view) {
        if (obj == null) {
            return null;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        View viewK = fragment.K();
        if (viewK != null) {
            qVar.f(arrayList2, viewK);
        }
        if (arrayList != null) {
            arrayList2.removeAll(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        arrayList2.add(view);
        qVar.b(obj, arrayList2);
        return arrayList2;
    }

    private static Object l(q qVar, ViewGroup viewGroup, View view, pkg_k.a<String, String> aVar, e eVar, ArrayList<View> arrayList, ArrayList<View> arrayList2, Object obj, Object obj2) {
        Object obj3;
        Rect rect;
        Fragment fragment = eVar.f1641a;
        Fragment fragment2 = eVar.f1644d;
        if (fragment == null || fragment2 == null) {
            return null;
        }
        boolean z4 = eVar.f1642b;
        Object objT = aVar.isEmpty() ? null : t(qVar, fragment, fragment2, z4);
        pkg_k.a<String, View> aVarI = i(qVar, aVar, objT, eVar);
        if (aVar.isEmpty()) {
            obj3 = null;
        } else {
            arrayList.addAll(aVarI.values());
            obj3 = objT;
        }
        if (obj == null && obj2 == null && obj3 == null) {
            return null;
        }
        f(fragment, fragment2, z4, aVarI, true);
        if (obj3 != null) {
            rect = new Rect();
            qVar.y(obj3, view, arrayList);
            z(qVar, obj3, obj2, aVarI, eVar.f1645e, eVar.f1646f);
            if (obj != null) {
                qVar.u(obj, rect);
            }
        } else {
            rect = null;
        }
        pkg_y.o.a(viewGroup, new d(qVar, aVar, obj3, eVar, arrayList2, view, fragment, fragment2, z4, arrayList, obj, rect));
        return obj3;
    }

    private static Object m(q qVar, ViewGroup viewGroup, View view, pkg_k.a<String, String> aVar, e eVar, ArrayList<View> arrayList, ArrayList<View> arrayList2, Object obj, Object obj2) {
        Object obj3;
        View view2;
        Rect rect;
        Fragment fragment = eVar.f1641a;
        Fragment fragment2 = eVar.f1644d;
        if (fragment != null) {
            fragment.b1().setVisibility(0);
        }
        if (fragment == null || fragment2 == null) {
            return null;
        }
        boolean z4 = eVar.f1642b;
        Object objT = aVar.isEmpty() ? null : t(qVar, fragment, fragment2, z4);
        pkg_k.a<String, View> aVarI = i(qVar, aVar, objT, eVar);
        pkg_k.a<String, View> aVarH = h(qVar, aVar, objT, eVar);
        if (aVar.isEmpty()) {
            if (aVarI != null) {
                aVarI.clear();
            }
            if (aVarH != null) {
                aVarH.clear();
            }
            obj3 = null;
        } else {
            a(arrayList, aVarI, aVar.keySet());
            a(arrayList2, aVarH, aVar.values());
            obj3 = objT;
        }
        if (obj == null && obj2 == null && obj3 == null) {
            return null;
        }
        f(fragment, fragment2, z4, aVarI, true);
        if (obj3 != null) {
            arrayList2.add(view);
            qVar.y(obj3, view, arrayList);
            z(qVar, obj3, obj2, aVarI, eVar.f1645e, eVar.f1646f);
            Rect rect2 = new Rect();
            View viewS = s(aVarH, eVar, obj, z4);
            if (viewS != null) {
                qVar.u(obj, rect2);
            }
            rect = rect2;
            view2 = viewS;
        } else {
            view2 = null;
            rect = null;
        }
        pkg_y.o.a(viewGroup, new c(fragment, fragment2, z4, aVarH, view2, qVar, rect));
        return obj3;
    }

    private static void n(j jVar, int i4, e eVar, View view, pkg_k.a<String, String> aVar) {
        Fragment fragment;
        Fragment fragment2;
        q qVarJ;
        Object obj;
        ViewGroup viewGroup = jVar.f1519s.f() ? (ViewGroup) jVar.f1519s.e(i4) : null;
        if (viewGroup == null || (qVarJ = j((fragment2 = eVar.f1644d), (fragment = eVar.f1641a))) == null) {
            return;
        }
        boolean z4 = eVar.f1642b;
        boolean z5 = eVar.f1645e;
        Object objQ = q(qVarJ, fragment, z4);
        Object objR = r(qVarJ, fragment2, z5);
        ArrayList arrayList = new ArrayList();
        ArrayList<View> arrayList2 = new ArrayList<>();
        Object objL = l(qVarJ, viewGroup, view, aVar, eVar, arrayList, arrayList2, objQ, objR);
        if (objQ == null && objL == null) {
            obj = objR;
            if (obj == null) {
                return;
            }
        } else {
            obj = objR;
        }
        ArrayList<View> arrayListK = k(qVarJ, obj, fragment2, arrayList, view);
        Object obj2 = (arrayListK == null || arrayListK.isEmpty()) ? null : obj;
        qVarJ.a(objQ, view);
        Object objU = u(qVarJ, objQ, obj2, objL, fragment, eVar.f1642b);
        if (objU != null) {
            ArrayList<View> arrayList3 = new ArrayList<>();
            qVarJ.t(objU, objQ, arrayList3, obj2, arrayListK, objL, arrayList2);
            y(qVarJ, viewGroup, fragment, view, arrayList2, objQ, arrayList3, obj2, arrayListK);
            qVarJ.w(viewGroup, arrayList2, aVar);
            qVarJ.c(viewGroup, objU);
            qVarJ.s(viewGroup, arrayList2, aVar);
        }
    }

    private static void o(j jVar, int i4, e eVar, View view, pkg_k.a<String, String> aVar) {
        Fragment fragment;
        Fragment fragment2;
        q qVarJ;
        Object obj;
        ViewGroup viewGroup = jVar.f1519s.f() ? (ViewGroup) jVar.f1519s.e(i4) : null;
        if (viewGroup == null || (qVarJ = j((fragment2 = eVar.f1644d), (fragment = eVar.f1641a))) == null) {
            return;
        }
        boolean z4 = eVar.f1642b;
        boolean z5 = eVar.f1645e;
        ArrayList<View> arrayList = new ArrayList<>();
        ArrayList<View> arrayList2 = new ArrayList<>();
        Object objQ = q(qVarJ, fragment, z4);
        Object objR = r(qVarJ, fragment2, z5);
        Object objM = m(qVarJ, viewGroup, view, aVar, eVar, arrayList2, arrayList, objQ, objR);
        if (objQ == null && objM == null) {
            obj = objR;
            if (obj == null) {
                return;
            }
        } else {
            obj = objR;
        }
        ArrayList<View> arrayListK = k(qVarJ, obj, fragment2, arrayList2, view);
        ArrayList<View> arrayListK2 = k(qVarJ, objQ, fragment, arrayList, view);
        A(arrayListK2, 4);
        Object objU = u(qVarJ, objQ, obj, objM, fragment, z4);
        if (objU != null) {
            v(qVarJ, obj, fragment2, arrayListK);
            ArrayList<String> arrayListO = qVarJ.o(arrayList);
            qVarJ.t(objU, objQ, arrayListK2, obj, arrayListK, objM, arrayList);
            qVarJ.c(viewGroup, objU);
            qVarJ.x(viewGroup, arrayList2, arrayList, arrayListO, aVar);
            A(arrayListK2, 0);
            qVarJ.z(objM, arrayList2, arrayList);
        }
    }

    private static e p(e eVar, SparseArray<e> sparseArray, int i4) {
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e();
        sparseArray.put(i4, eVar2);
        return eVar2;
    }

    private static Object q(q qVar, Fragment fragment, boolean z4) {
        if (fragment == null) {
            return null;
        }
        return qVar.g(z4 ? fragment.B() : fragment.q());
    }

    private static Object r(q qVar, Fragment fragment, boolean z4) {
        if (fragment == null) {
            return null;
        }
        return qVar.g(z4 ? fragment.E() : fragment.s());
    }

    static View s(pkg_k.a<String, View> aVar, e eVar, Object obj, boolean z4) {
        ArrayList<String> arrayList;
        androidx.fragment.app.a aVar2 = eVar.f1643c;
        if (obj == null || aVar == null || (arrayList = aVar2.f1598o) == null || arrayList.isEmpty()) {
            return null;
        }
        return aVar.get((z4 ? aVar2.f1598o : aVar2.f1599p).get(0));
    }

    private static Object t(q qVar, Fragment fragment, Fragment fragment2, boolean z4) {
        if (fragment == null || fragment2 == null) {
            return null;
        }
        return qVar.A(qVar.g(z4 ? fragment2.G() : fragment.F()));
    }

    private static Object u(q qVar, Object obj, Object obj2, Object obj3, Fragment fragment, boolean z4) {
        boolean zK;
        if (obj == null || obj2 == null || fragment == null) {
            zK = true;
        } else {
            zK = z4 ? fragment.k() : fragment.j();
        }
        return zK ? qVar.n(obj2, obj, obj3) : qVar.m(obj2, obj, obj3);
    }

    private static void v(q qVar, Object obj, Fragment fragment, ArrayList<View> arrayList) {
        if (fragment != null && obj != null && fragment.f1419l && fragment.f1433z && fragment.O) {
            fragment.h1(true);
            qVar.r(obj, fragment.K(), arrayList);
            pkg_y.o.a(fragment.G, new a(arrayList));
        }
    }

    private static q w() {
        try {
            return (q) pkg_g0.e.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    private static void x(pkg_k.a<String, String> aVar, pkg_k.a<String, View> aVar2) {
        for (int size = aVar.size() - 1; size >= 0; size--) {
            if (!aVar2.containsKey(aVar.m(size))) {
                aVar.k(size);
            }
        }
    }

    private static void y(q qVar, ViewGroup viewGroup, Fragment fragment, View view, ArrayList<View> arrayList, Object obj, ArrayList<View> arrayList2, Object obj2, ArrayList<View> arrayList3) {
        pkg_y.o.a(viewGroup, new b(obj, qVar, view, fragment, arrayList, arrayList2, arrayList3, obj2));
    }

    private static void z(q qVar, Object obj, Object obj2, pkg_k.a<String, View> aVar, boolean z4, androidx.fragment.app.a aVar2) {
        ArrayList<String> arrayList = aVar2.f1598o;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        View view = aVar.get((z4 ? aVar2.f1599p : aVar2.f1598o).get(0));
        qVar.v(obj, view);
        if (obj2 != null) {
            qVar.v(obj2, view);
        }
    }
}
