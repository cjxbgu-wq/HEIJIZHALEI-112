package androidx.recyclerview.widget;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final k.g<RecyclerView.d0, a> f2096a = new k.g<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final k.d<RecyclerView.d0> f2097b = new k.d<>();

    static class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static x.e<a> f2098d = new x.f(20);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f2099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        RecyclerView.l.c f2100b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        RecyclerView.l.c f2101c;

        private a() {
        }

        static void a() {
            while (f2098d.b() != null) {
            }
        }

        static a b() {
            a aVarB = f2098d.b();
            return aVarB == null ? new a() : aVarB;
        }

        static void c(a aVar) {
            aVar.f2099a = 0;
            aVar.f2100b = null;
            aVar.f2101c = null;
            f2098d.a(aVar);
        }
    }

    interface b {
        void a(RecyclerView.d0 d0Var);

        void b(RecyclerView.d0 d0Var, RecyclerView.l.c cVar, RecyclerView.l.c cVar2);

        void c(RecyclerView.d0 d0Var, RecyclerView.l.c cVar, RecyclerView.l.c cVar2);

        void d(RecyclerView.d0 d0Var, RecyclerView.l.c cVar, RecyclerView.l.c cVar2);
    }

    p() {
    }

    private RecyclerView.l.c l(RecyclerView.d0 d0Var, int i4) {
        a aVarM;
        RecyclerView.l.c cVar;
        int iF = this.f2096a.f(d0Var);
        if (iF >= 0 && (aVarM = this.f2096a.m(iF)) != null) {
            int i5 = aVarM.f2099a;
            if ((i5 & i4) != 0) {
                int i6 = (~i4) & i5;
                aVarM.f2099a = i6;
                if (i4 == 4) {
                    cVar = aVarM.f2100b;
                } else {
                    if (i4 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    cVar = aVarM.f2101c;
                }
                if ((i6 & 12) == 0) {
                    this.f2096a.k(iF);
                    a.c(aVarM);
                }
                return cVar;
            }
        }
        return null;
    }

    void a(RecyclerView.d0 d0Var, RecyclerView.l.c cVar) {
        a aVarB = this.f2096a.get(d0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f2096a.put(d0Var, aVarB);
        }
        aVarB.f2099a |= 2;
        aVarB.f2100b = cVar;
    }

    void b(RecyclerView.d0 d0Var) {
        a aVarB = this.f2096a.get(d0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f2096a.put(d0Var, aVarB);
        }
        aVarB.f2099a |= 1;
    }

    void c(long j4, RecyclerView.d0 d0Var) {
        this.f2097b.j(j4, d0Var);
    }

    void d(RecyclerView.d0 d0Var, RecyclerView.l.c cVar) {
        a aVarB = this.f2096a.get(d0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f2096a.put(d0Var, aVarB);
        }
        aVarB.f2101c = cVar;
        aVarB.f2099a |= 8;
    }

    void e(RecyclerView.d0 d0Var, RecyclerView.l.c cVar) {
        a aVarB = this.f2096a.get(d0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f2096a.put(d0Var, aVarB);
        }
        aVarB.f2100b = cVar;
        aVarB.f2099a |= 4;
    }

    void f() {
        this.f2096a.clear();
        this.f2097b.a();
    }

    RecyclerView.d0 g(long j4) {
        return this.f2097b.e(j4);
    }

    boolean h(RecyclerView.d0 d0Var) {
        a aVar = this.f2096a.get(d0Var);
        return (aVar == null || (aVar.f2099a & 1) == 0) ? false : true;
    }

    boolean i(RecyclerView.d0 d0Var) {
        a aVar = this.f2096a.get(d0Var);
        return (aVar == null || (aVar.f2099a & 4) == 0) ? false : true;
    }

    void j() {
        a.a();
    }

    public void k(RecyclerView.d0 d0Var) {
        p(d0Var);
    }

    RecyclerView.l.c m(RecyclerView.d0 d0Var) {
        return l(d0Var, 8);
    }

    RecyclerView.l.c n(RecyclerView.d0 d0Var) {
        return l(d0Var, 4);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0040  */
    /* JADX WARN: Code duplicated, block: B:6:0x0021  */
    void o(b bVar) {
        RecyclerView.l.c cVar;
        RecyclerView.l.c cVar2;
        for (int size = this.f2096a.size() - 1; size >= 0; size--) {
            RecyclerView.d0 d0VarI = this.f2096a.i(size);
            a aVarK = this.f2096a.k(size);
            int i4 = aVarK.f2099a;
            if ((i4 & 3) != 3) {
                if ((i4 & 1) != 0) {
                    cVar = aVarK.f2100b;
                    if (cVar == null) {
                        bVar.a(d0VarI);
                    } else {
                        cVar2 = aVarK.f2101c;
                    }
                } else if ((i4 & 14) == 14) {
                    bVar.b(d0VarI, aVarK.f2100b, aVarK.f2101c);
                } else if ((i4 & 12) == 12) {
                    bVar.d(d0VarI, aVarK.f2100b, aVarK.f2101c);
                } else if ((i4 & 4) != 0) {
                    cVar = aVarK.f2100b;
                    cVar2 = null;
                } else if ((i4 & 8) != 0) {
                    bVar.b(d0VarI, aVarK.f2100b, aVarK.f2101c);
                }
                bVar.c(d0VarI, cVar, cVar2);
            } else {
                bVar.a(d0VarI);
            }
            a.c(aVarK);
        }
    }

    void p(RecyclerView.d0 d0Var) {
        a aVar = this.f2096a.get(d0Var);
        if (aVar == null) {
            return;
        }
        aVar.f2099a &= -2;
    }

    void q(RecyclerView.d0 d0Var) {
        for (int iM = this.f2097b.m() - 1; iM >= 0; iM--) {
            if (d0Var == this.f2097b.n(iM)) {
                this.f2097b.l(iM);
                break;
            }
        }
        a aVarRemove = this.f2096a.remove(d0Var);
        if (aVarRemove != null) {
            a.c(aVarRemove);
        }
    }
}
