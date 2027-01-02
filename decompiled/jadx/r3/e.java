package r3;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import l3.c0;
import l3.n;
import l3.o;
import l3.u;
import l3.v;
import m3.p;
import m3.s;
import v2.g0;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b4.g f5862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b4.g f5863b;

    static {
        b4.g.a aVar = b4.g.f2337e;
        f5862a = aVar.c("\"\\");
        f5863b = aVar.c("\t ,=");
    }

    public static final List<l3.h> a(u uVar, String str) {
        e3.f.e(uVar, "<this>");
        e3.f.e(str, "headerName");
        ArrayList arrayList = new ArrayList();
        int size = uVar.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (j3.u.l(str, uVar.c(i4), true)) {
                try {
                    c(new b4.d().x(uVar.e(i4)), arrayList);
                } catch (EOFException e4) {
                    w3.h.f6456a.g().j("Unable to parse challenge", 5, e4);
                }
            }
        }
        return arrayList;
    }

    public static final boolean b(c0 c0Var) {
        e3.f.e(c0Var, "<this>");
        if (e3.f.a(c0Var.Z().g(), "HEAD")) {
            return false;
        }
        int iM = c0Var.M();
        return (((iM >= 100 && iM < 200) || iM == 204 || iM == 304) && s.i(c0Var) == -1 && !j3.u.l("chunked", c0.R(c0Var, "Transfer-Encoding", null, 2, null), true)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0087  */
    /* JADX WARN: Code duplicated, block: B:35:0x009a  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c2 A[EDGE_INSN: B:59:0x00c2->B:48:0x00c2 BREAK  A[LOOP:2: B:22:0x0075->B:47:0x00be], SYNTHETIC] */
    private static final void c(b4.d dVar, List<l3.h> list) {
        String strE;
        while (true) {
            String strE2 = null;
            while (true) {
                if (strE2 == null) {
                    g(dVar);
                    strE2 = e(dVar);
                    if (strE2 == null) {
                        return;
                    }
                }
                boolean zG = g(dVar);
                String strE3 = e(dVar);
                if (strE3 == null) {
                    if (dVar.z()) {
                        list.add(new l3.h(strE2, g0.c()));
                        return;
                    }
                    return;
                }
                int iC = p.C(dVar, (byte) 61);
                boolean zG2 = g(dVar);
                if (zG || !(zG2 || dVar.z())) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int iC2 = iC + p.C(dVar, (byte) 61);
                    while (true) {
                        if (strE3 != null) {
                            if (iC2 != 0) {
                                break;
                                break;
                            }
                            if (iC2 <= 1) {
                                return;
                            }
                            if (h(dVar, (byte) 34)) {
                                strE = d(dVar);
                            } else {
                                strE = e(dVar);
                            }
                            if (strE != null) {
                                return;
                            }
                            if (g(dVar)) {
                            }
                            strE3 = null;
                        } else {
                            strE3 = e(dVar);
                            if (!g(dVar)) {
                                iC2 = p.C(dVar, (byte) 61);
                                if (iC2 != 0) {
                                    break;
                                }
                                if (iC2 <= 1 || g(dVar)) {
                                    return;
                                }
                                if (h(dVar, (byte) 34)) {
                                    strE = d(dVar);
                                } else {
                                    strE = e(dVar);
                                }
                                if (strE != null || ((String) linkedHashMap.put(strE3, strE)) != null) {
                                    return;
                                }
                                if (g(dVar) && !dVar.z()) {
                                    return;
                                } else {
                                    strE3 = null;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                    list.add(new l3.h(strE2, linkedHashMap));
                    strE2 = strE3;
                } else {
                    Map mapSingletonMap = Collections.singletonMap(null, strE3 + j3.u.p("=", iC));
                    e3.f.d(mapSingletonMap, "singletonMap(...)");
                    list.add(new l3.h(strE2, mapSingletonMap));
                }
            }
        }
    }

    private static final String d(b4.d dVar) {
        if (!(dVar.H() == 34)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        b4.d dVar2 = new b4.d();
        while (true) {
            long jP = dVar.P(f5862a);
            if (jP == -1) {
                return null;
            }
            if (dVar.N(jP) == 34) {
                dVar2.F(dVar, jP);
                dVar.H();
                return dVar2.Z();
            }
            if (dVar.c0() == jP + 1) {
                return null;
            }
            dVar2.F(dVar, jP);
            dVar.H();
            dVar2.F(dVar, 1L);
        }
    }

    private static final String e(b4.d dVar) {
        long jP = dVar.P(f5863b);
        if (jP == -1) {
            jP = dVar.c0();
        }
        if (jP != 0) {
            return dVar.e(jP);
        }
        return null;
    }

    public static final void f(o oVar, v vVar, u uVar) {
        e3.f.e(oVar, "<this>");
        e3.f.e(vVar, "url");
        e3.f.e(uVar, "headers");
        if (oVar == o.f4771b) {
            return;
        }
        List<n> listE = n.f4755k.e(vVar, uVar);
        if (listE.isEmpty()) {
            return;
        }
        oVar.b(vVar, listE);
    }

    private static final boolean g(b4.d dVar) {
        boolean z4 = false;
        while (!dVar.z()) {
            byte bN = dVar.N(0L);
            if (bN != 44) {
                if (!(bN == 32 || bN == 9)) {
                    break;
                }
                dVar.H();
            } else {
                dVar.H();
                z4 = true;
            }
        }
        return z4;
    }

    private static final boolean h(b4.d dVar, byte b5) {
        return !dVar.z() && dVar.N(0L) == b5;
    }
}
