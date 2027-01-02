package o3;

import e3.d;
import e3.f;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import l3.a0;
import l3.c0;
import l3.u;
import m3.p;
import r3.c;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f5379c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a0 f5380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c0 f5381b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(d dVar) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:24:0x003d  */
        public final boolean a(c0 c0Var, a0 a0Var) {
            f.e(c0Var, "response");
            f.e(a0Var, "request");
            int iM = c0Var.M();
            if (iM != 200 && iM != 410 && iM != 414 && iM != 501 && iM != 203 && iM != 204) {
                if (iM == 307) {
                    if (c0.R(c0Var, "Expires", null, 2, null) == null && c0Var.J().e() == -1 && !c0Var.J().d() && !c0Var.J().c()) {
                        return false;
                    }
                } else if (iM != 308 && iM != 404 && iM != 405) {
                    switch (iM) {
                        case 300:
                        case 301:
                            break;
                        case 302:
                            if (c0.R(c0Var, "Expires", null, 2, null) == null) {
                                return false;
                            }
                            break;
                        default:
                            return false;
                    }
                }
            }
            return (c0Var.J().j() || a0Var.b().j()) ? false : true;
        }
    }

    /* JADX INFO: renamed from: o3.b$b, reason: collision with other inner class name */
    public static final class C0064b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f5382a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a0 f5383b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final c0 f5384c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Date f5385d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f5386e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Date f5387f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f5388g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Date f5389h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f5390i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f5391j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f5392k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f5393l;

        public C0064b(long j4, a0 a0Var, c0 c0Var) {
            f.e(a0Var, "request");
            this.f5382a = j4;
            this.f5383b = a0Var;
            this.f5384c = c0Var;
            this.f5393l = -1;
            if (c0Var != null) {
                this.f5390i = c0Var.a0();
                this.f5391j = c0Var.Y();
                u uVarS = c0Var.S();
                int size = uVarS.size();
                for (int i4 = 0; i4 < size; i4++) {
                    String strC = uVarS.c(i4);
                    String strE = uVarS.e(i4);
                    if (j3.u.l(strC, "Date", true)) {
                        this.f5385d = c.a(strE);
                        this.f5386e = strE;
                    } else if (j3.u.l(strC, "Expires", true)) {
                        this.f5389h = c.a(strE);
                    } else if (j3.u.l(strC, "Last-Modified", true)) {
                        this.f5387f = c.a(strE);
                        this.f5388g = strE;
                    } else if (j3.u.l(strC, "ETag", true)) {
                        this.f5392k = strE;
                    } else if (j3.u.l(strC, "Age", true)) {
                        this.f5393l = p.E(strE, -1);
                    }
                }
            }
        }

        private final long a() {
            Date date = this.f5385d;
            long jMax = date != null ? Math.max(0L, this.f5391j - date.getTime()) : 0L;
            int i4 = this.f5393l;
            if (i4 != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i4));
            }
            return jMax + Math.max(0L, this.f5391j - this.f5390i) + Math.max(0L, this.f5382a - this.f5391j);
        }

        private final b c() {
            if (this.f5384c == null) {
                return new b(this.f5383b, null);
            }
            if ((!this.f5383b.f() || this.f5384c.P() != null) && b.f5379c.a(this.f5384c, this.f5383b)) {
                l3.d dVarB = this.f5383b.b();
                if (dVarB.i() || e(this.f5383b)) {
                    return new b(this.f5383b, null);
                }
                l3.d dVarJ = this.f5384c.J();
                long jA = a();
                long jD = d();
                if (dVarB.e() != -1) {
                    jD = Math.min(jD, TimeUnit.SECONDS.toMillis(dVarB.e()));
                }
                long millis = 0;
                long millis2 = dVarB.g() != -1 ? TimeUnit.SECONDS.toMillis(dVarB.g()) : 0L;
                if (!dVarJ.h() && dVarB.f() != -1) {
                    millis = TimeUnit.SECONDS.toMillis(dVarB.f());
                }
                if (!dVarJ.i()) {
                    long j4 = millis2 + jA;
                    if (j4 < millis + jD) {
                        c0.a aVarV = this.f5384c.V();
                        if (j4 >= jD) {
                            aVarV.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                        }
                        if (jA > 86400000 && f()) {
                            aVarV.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                        }
                        return new b(null, aVarV.c());
                    }
                }
                String str = this.f5392k;
                String str2 = "If-Modified-Since";
                if (str != null) {
                    str2 = "If-None-Match";
                } else if (this.f5387f != null) {
                    str = this.f5388g;
                } else {
                    if (this.f5385d == null) {
                        return new b(this.f5383b, null);
                    }
                    str = this.f5386e;
                }
                u.a aVarD = this.f5383b.e().d();
                f.b(str);
                aVarD.c(str2, str);
                return new b(this.f5383b.h().i(aVarD.d()).b(), this.f5384c);
            }
            return new b(this.f5383b, null);
        }

        private final long d() {
            c0 c0Var = this.f5384c;
            f.b(c0Var);
            l3.d dVarJ = c0Var.J();
            if (dVarJ.e() != -1) {
                return TimeUnit.SECONDS.toMillis(dVarJ.e());
            }
            Date date = this.f5389h;
            if (date != null) {
                Date date2 = this.f5385d;
                long time = date.getTime() - (date2 != null ? date2.getTime() : this.f5391j);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.f5387f == null || this.f5384c.Z().i().p() != null) {
                return 0L;
            }
            Date date3 = this.f5385d;
            long time2 = date3 != null ? date3.getTime() : this.f5390i;
            Date date4 = this.f5387f;
            f.b(date4);
            long time3 = time2 - date4.getTime();
            if (time3 > 0) {
                return time3 / ((long) 10);
            }
            return 0L;
        }

        private final boolean e(a0 a0Var) {
            return (a0Var.d("If-Modified-Since") == null && a0Var.d("If-None-Match") == null) ? false : true;
        }

        private final boolean f() {
            c0 c0Var = this.f5384c;
            f.b(c0Var);
            return c0Var.J().e() == -1 && this.f5389h == null;
        }

        public final b b() {
            b bVarC = c();
            return (bVarC.b() == null || !this.f5383b.b().l()) ? bVarC : new b(null, null);
        }
    }

    public b(a0 a0Var, c0 c0Var) {
        this.f5380a = a0Var;
        this.f5381b = c0Var;
    }

    public final c0 a() {
        return this.f5381b;
    }

    public final a0 b() {
        return this.f5380a;
    }
}
