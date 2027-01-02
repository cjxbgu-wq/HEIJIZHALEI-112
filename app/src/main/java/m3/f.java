package m3;

import j3.v;
import l3.u;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class f {
    public static final l3.d a(l3.d.a aVar) {
        e3.f.e(aVar, "<this>");
        return new l3.d(aVar.f(), aVar.g(), aVar.c(), -1, false, false, false, aVar.d(), aVar.e(), aVar.i(), aVar.h(), aVar.b(), null);
    }

    public static final int b(long j4) {
        if (j4 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) j4;
    }

    public static final l3.d c(l3.d.b bVar) {
        e3.f.e(bVar, "<this>");
        return new l3.d.a().l().j(Integer.MAX_VALUE, k3.d.SECONDS).a();
    }

    public static final l3.d d(l3.d.b bVar) {
        e3.f.e(bVar, "<this>");
        return new l3.d.a().k().a();
    }

    public static final l3.d.a e(l3.d.a aVar, int i4, k3.d dVar) {
        e3.f.e(aVar, "<this>");
        e3.f.e(dVar, "timeUnit");
        if (i4 >= 0) {
            aVar.m(b(k3.a.k(k3.c.h(i4, dVar))));
            return aVar;
        }
        throw new IllegalArgumentException(("maxStale < 0: " + i4).toString());
    }

    public static final l3.d.a f(l3.d.a aVar) {
        e3.f.e(aVar, "<this>");
        aVar.n(true);
        return aVar;
    }

    public static final l3.d.a g(l3.d.a aVar) {
        e3.f.e(aVar, "<this>");
        aVar.o(true);
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0056  */
    /* JADX WARN: Code duplicated, block: B:17:0x0075  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:39:0x0107  */
    /* JADX WARN: Code duplicated, block: B:41:0x0112  */
    /* JADX WARN: Code duplicated, block: B:43:0x011b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0123  */
    /* JADX WARN: Code duplicated, block: B:46:0x012c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0133  */
    /* JADX WARN: Code duplicated, block: B:49:0x013c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0143  */
    /* JADX WARN: Code duplicated, block: B:52:0x014c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0153  */
    /* JADX WARN: Code duplicated, block: B:55:0x015c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0166  */
    /* JADX WARN: Code duplicated, block: B:58:0x016f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0177  */
    /* JADX WARN: Code duplicated, block: B:61:0x0181  */
    /* JADX WARN: Code duplicated, block: B:62:0x0189  */
    /* JADX WARN: Code duplicated, block: B:64:0x0192  */
    /* JADX WARN: Code duplicated, block: B:65:0x019a  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a3  */
    public static final l3.d h(l3.d.b bVar, u uVar) {
        int iJ;
        int iJ2;
        String string;
        int i4;
        String string2;
        u uVar2 = uVar;
        e3.f.e(bVar, "<this>");
        e3.f.e(uVar2, "headers");
        int size = uVar.size();
        boolean z4 = true;
        boolean z5 = true;
        int i5 = 0;
        String str = null;
        boolean z6 = false;
        boolean z7 = false;
        int iE = -1;
        int iE2 = -1;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = false;
        int iE3 = -1;
        int iE4 = -1;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        while (i5 < size) {
            String strC = uVar2.c(i5);
            String strE = uVar2.e(i5);
            if (j3.u.l(strC, "Cache-Control", z4)) {
                if (str == null) {
                    str = strE;
                }
                iJ = 0;
                while (iJ < strE.length()) {
                    iJ2 = j(strE, "=,;", iJ);
                    String strSubstring = strE.substring(iJ, iJ2);
                    e3.f.d(strSubstring, "substring(...)");
                    string = v.o0(strSubstring).toString();
                    if (iJ2 != strE.length()) {
                        i4 = size;
                        if (strE.charAt(iJ2) == ',' && strE.charAt(iJ2) != ';') {
                            int iV = p.v(strE, iJ2 + 1);
                            if (iV >= strE.length() || strE.charAt(iV) != '\"') {
                                iJ = j(strE, ",;", iV);
                                String strSubstring2 = strE.substring(iV, iJ);
                                e3.f.d(strSubstring2, "substring(...)");
                                string2 = v.o0(strSubstring2).toString();
                            } else {
                                int i6 = iV + 1;
                                int iM = v.M(strE, '\"', i6, false, 4, null);
                                string2 = strE.substring(i6, iM);
                                e3.f.d(string2, "substring(...)");
                                iJ = iM + 1;
                            }
                        }
                        z4 = true;
                        if (j3.u.l("no-cache", string, true)) {
                            z6 = true;
                        } else if (j3.u.l("no-store", string, true)) {
                            z7 = true;
                        } else if (j3.u.l("max-age", string, true)) {
                            iE = p.E(string2, -1);
                        } else if (j3.u.l("s-maxage", string, true)) {
                            iE2 = p.E(string2, -1);
                        } else if (j3.u.l("private", string, true)) {
                            z8 = true;
                        } else if (j3.u.l("public", string, true)) {
                            z9 = true;
                        } else if (j3.u.l("must-revalidate", string, true)) {
                            z10 = true;
                        } else if (j3.u.l("max-stale", string, true)) {
                            iE3 = p.E(string2, Integer.MAX_VALUE);
                        } else if (j3.u.l("min-fresh", string, true)) {
                            iE4 = p.E(string2, -1);
                        } else if (j3.u.l("only-if-cached", string, true)) {
                            z11 = true;
                        } else if (j3.u.l("no-transform", string, true)) {
                            z12 = true;
                        } else if (j3.u.l("immutable", string, true)) {
                            z13 = true;
                        }
                        size = i4;
                    } else {
                        i4 = size;
                    }
                    iJ = iJ2 + 1;
                    string2 = null;
                    z4 = true;
                    if (j3.u.l("no-cache", string, true)) {
                        z6 = true;
                    } else if (j3.u.l("no-store", string, true)) {
                        z7 = true;
                    } else if (j3.u.l("max-age", string, true)) {
                        iE = p.E(string2, -1);
                    } else if (j3.u.l("s-maxage", string, true)) {
                        iE2 = p.E(string2, -1);
                    } else if (j3.u.l("private", string, true)) {
                        z8 = true;
                    } else if (j3.u.l("public", string, true)) {
                        z9 = true;
                    } else if (j3.u.l("must-revalidate", string, true)) {
                        z10 = true;
                    } else if (j3.u.l("max-stale", string, true)) {
                        iE3 = p.E(string2, Integer.MAX_VALUE);
                    } else if (j3.u.l("min-fresh", string, true)) {
                        iE4 = p.E(string2, -1);
                    } else if (j3.u.l("only-if-cached", string, true)) {
                        z11 = true;
                    } else if (j3.u.l("no-transform", string, true)) {
                        z12 = true;
                    } else if (j3.u.l("immutable", string, true)) {
                        z13 = true;
                    }
                    size = i4;
                }
                i5++;
                uVar2 = uVar;
                size = size;
            } else {
                if (j3.u.l(strC, "Pragma", z4)) {
                }
                i5++;
                uVar2 = uVar;
                size = size;
            }
            z5 = false;
            iJ = 0;
            while (iJ < strE.length()) {
                iJ2 = j(strE, "=,;", iJ);
                String strSubstring3 = strE.substring(iJ, iJ2);
                e3.f.d(strSubstring3, "substring(...)");
                string = v.o0(strSubstring3).toString();
                if (iJ2 != strE.length()) {
                    i4 = size;
                    if (strE.charAt(iJ2) == ',') {
                    }
                    z4 = true;
                    if (j3.u.l("no-cache", string, true)) {
                        z6 = true;
                    } else if (j3.u.l("no-store", string, true)) {
                        z7 = true;
                    } else if (j3.u.l("max-age", string, true)) {
                        iE = p.E(string2, -1);
                    } else if (j3.u.l("s-maxage", string, true)) {
                        iE2 = p.E(string2, -1);
                    } else if (j3.u.l("private", string, true)) {
                        z8 = true;
                    } else if (j3.u.l("public", string, true)) {
                        z9 = true;
                    } else if (j3.u.l("must-revalidate", string, true)) {
                        z10 = true;
                    } else if (j3.u.l("max-stale", string, true)) {
                        iE3 = p.E(string2, Integer.MAX_VALUE);
                    } else if (j3.u.l("min-fresh", string, true)) {
                        iE4 = p.E(string2, -1);
                    } else if (j3.u.l("only-if-cached", string, true)) {
                        z11 = true;
                    } else if (j3.u.l("no-transform", string, true)) {
                        z12 = true;
                    } else if (j3.u.l("immutable", string, true)) {
                        z13 = true;
                    }
                    size = i4;
                } else {
                    i4 = size;
                }
                iJ = iJ2 + 1;
                string2 = null;
                z4 = true;
                if (j3.u.l("no-cache", string, true)) {
                    z6 = true;
                } else if (j3.u.l("no-store", string, true)) {
                    z7 = true;
                } else if (j3.u.l("max-age", string, true)) {
                    iE = p.E(string2, -1);
                } else if (j3.u.l("s-maxage", string, true)) {
                    iE2 = p.E(string2, -1);
                } else if (j3.u.l("private", string, true)) {
                    z8 = true;
                } else if (j3.u.l("public", string, true)) {
                    z9 = true;
                } else if (j3.u.l("must-revalidate", string, true)) {
                    z10 = true;
                } else if (j3.u.l("max-stale", string, true)) {
                    iE3 = p.E(string2, Integer.MAX_VALUE);
                } else if (j3.u.l("min-fresh", string, true)) {
                    iE4 = p.E(string2, -1);
                } else if (j3.u.l("only-if-cached", string, true)) {
                    z11 = true;
                } else if (j3.u.l("no-transform", string, true)) {
                    z12 = true;
                } else if (j3.u.l("immutable", string, true)) {
                    z13 = true;
                }
                size = i4;
            }
            i5++;
            uVar2 = uVar;
            size = size;
        }
        return new l3.d(z6, z7, iE, iE2, z8, z9, z10, iE3, iE4, z11, z12, z13, !z5 ? null : str);
    }

    public static final String i(l3.d dVar) {
        e3.f.e(dVar, "<this>");
        String strA = dVar.a();
        if (strA != null) {
            return strA;
        }
        StringBuilder sb = new StringBuilder();
        if (dVar.i()) {
            sb.append("no-cache, ");
        }
        if (dVar.j()) {
            sb.append("no-store, ");
        }
        if (dVar.e() != -1) {
            sb.append("max-age=");
            sb.append(dVar.e());
            sb.append(", ");
        }
        if (dVar.m() != -1) {
            sb.append("s-maxage=");
            sb.append(dVar.m());
            sb.append(", ");
        }
        if (dVar.c()) {
            sb.append("private, ");
        }
        if (dVar.d()) {
            sb.append("public, ");
        }
        if (dVar.h()) {
            sb.append("must-revalidate, ");
        }
        if (dVar.f() != -1) {
            sb.append("max-stale=");
            sb.append(dVar.f());
            sb.append(", ");
        }
        if (dVar.g() != -1) {
            sb.append("min-fresh=");
            sb.append(dVar.g());
            sb.append(", ");
        }
        if (dVar.l()) {
            sb.append("only-if-cached, ");
        }
        if (dVar.k()) {
            sb.append("no-transform, ");
        }
        if (dVar.b()) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        e3.f.d(sb.delete(sb.length() - 2, sb.length()), "delete(...)");
        String string = sb.toString();
        e3.f.d(string, "toString(...)");
        dVar.n(string);
        return string;
    }

    private static final int j(String str, String str2, int i4) {
        int length = str.length();
        while (i4 < length) {
            if (v.B(str2, str.charAt(i4), false, 2, null)) {
                return i4;
            }
            i4++;
        }
        return str.length();
    }
}
