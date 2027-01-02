package m3;

import j3.v;
import l3.u;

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
        e3.f.e(bVar, "<this>");
        e3.f.e(uVar, "headers");
        boolean noCache = false;
        boolean noStore = false;
        int maxAge = -1;
        int sMaxAge = -1;
        boolean isPrivate = false;
        boolean isPublic = false;
        boolean mustRevalidate = false;
        int maxStale = -1;
        int minFresh = -1;
        boolean onlyIfCached = false;
        boolean noTransform = false;
        boolean immutable = false;
        boolean canUseHeaderValue = true;
        String headerValue = null;
        int size = uVar.size();
        for (int i4 = 0; i4 < size; i4++) {
            String name = uVar.c(i4);
            String value = uVar.e(i4);
            if (j3.u.l(name, "Cache-Control", true)) {
                if (headerValue != null) {
                    canUseHeaderValue = false;
                } else {
                    headerValue = value;
                }
            } else if (j3.u.l(name, "Pragma", true)) {
                canUseHeaderValue = false;
            } else {
                continue;
            }
            int pos = 0;
            while (pos < value.length()) {
                int tokenStart = pos;
                pos = j(value, "=,;", pos);
                String directive = value.substring(tokenStart, pos).trim();
                String parameter;
                if (pos == value.length() || value.charAt(pos) == ',' || value.charAt(pos) == ';') {
                    pos++;
                    parameter = null;
                } else {
                    pos++;
                    pos = p.v(value, pos);
                    if (pos < value.length() && value.charAt(pos) == '"') {
                        pos++;
                        int parameterStart = pos;
                        int quoteEnd = value.indexOf('"', pos);
                        if (quoteEnd == -1) {
                            quoteEnd = value.length();
                        }
                        parameter = value.substring(parameterStart, quoteEnd);
                        pos = quoteEnd + 1;
                    } else {
                        int parameterStart = pos;
                        pos = j(value, ",;", pos);
                        parameter = value.substring(parameterStart, pos).trim();
                    }
                }
                if (j3.u.l("no-cache", directive, true)) {
                    noCache = true;
                } else if (j3.u.l("no-store", directive, true)) {
                    noStore = true;
                } else if (j3.u.l("max-age", directive, true)) {
                    maxAge = p.E(parameter, -1);
                } else if (j3.u.l("s-maxage", directive, true)) {
                    sMaxAge = p.E(parameter, -1);
                } else if (j3.u.l("private", directive, true)) {
                    isPrivate = true;
                } else if (j3.u.l("public", directive, true)) {
                    isPublic = true;
                } else if (j3.u.l("must-revalidate", directive, true)) {
                    mustRevalidate = true;
                } else if (j3.u.l("max-stale", directive, true)) {
                    maxStale = p.E(parameter, Integer.MAX_VALUE);
                } else if (j3.u.l("min-fresh", directive, true)) {
                    minFresh = p.E(parameter, -1);
                } else if (j3.u.l("only-if-cached", directive, true)) {
                    onlyIfCached = true;
                } else if (j3.u.l("no-transform", directive, true)) {
                    noTransform = true;
                } else if (j3.u.l("immutable", directive, true)) {
                    immutable = true;
                }
            }
        }
        if (!canUseHeaderValue) {
            headerValue = null;
        }
        return new l3.d(noCache, noStore, maxAge, sMaxAge, isPrivate, isPublic, mustRevalidate, maxStale, minFresh, onlyIfCached, noTransform, immutable, headerValue);
    }

    public static final String i(l3.d dVar) {
        e3.f.e(dVar, "<this>");
        String str = dVar.a();
        if (str != null) {
            return str;
        }
        StringBuilder result = new StringBuilder();
        if (dVar.i()) {
            result.append("no-cache, ");
        }
        if (dVar.j()) {
            result.append("no-store, ");
        }
        if (dVar.e() != -1) {
            result.append("max-age=").append(dVar.e()).append(", ");
        }
        if (dVar.m() != -1) {
            result.append("s-maxage=").append(dVar.m()).append(", ");
        }
        if (dVar.c()) {
            result.append("private, ");
        }
        if (dVar.d()) {
            result.append("public, ");
        }
        if (dVar.h()) {
            result.append("must-revalidate, ");
        }
        if (dVar.f() != -1) {
            result.append("max-stale=").append(dVar.f()).append(", ");
        }
        if (dVar.g() != -1) {
            result.append("min-fresh=").append(dVar.g()).append(", ");
        }
        if (dVar.l()) {
            result.append("only-if-cached, ");
        }
        if (dVar.k()) {
            result.append("no-transform, ");
        }
        if (dVar.b()) {
            result.append("immutable, ");
        }
        if (result.length() == 0) {
            str = "";
        } else {
            result.delete(result.length() - 2, result.length());
            str = result.toString();
        }
        dVar.n(str);
        return str;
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
