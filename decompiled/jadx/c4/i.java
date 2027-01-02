package c4;

import b4.j0;
import b4.t;
import b4.y;
import e3.j;
import e3.k;
import j3.u;
import j3.v;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Map;
import u2.l;
import v2.g0;
import v2.w;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class i {

    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t4, T t5) {
            return x2.b.a(((h) t4).a(), ((h) t5).a());
        }
    }

    static final class b extends e3.g implements d3.c<Integer, Long, l> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e3.h f2484c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f2485d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ j f2486e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ b4.f f2487f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ j f2488g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ j f2489h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(e3.h hVar, long j4, j jVar, b4.f fVar, j jVar2, j jVar3) {
            super(2);
            this.f2484c = hVar;
            this.f2485d = j4;
            this.f2486e = jVar;
            this.f2487f = fVar;
            this.f2488g = jVar2;
            this.f2489h = jVar3;
        }

        @Override // d3.c
        public /* bridge */ /* synthetic */ l a(Integer num, Long l4) throws IOException {
            c(num.intValue(), l4.longValue());
            return l.f6223a;
        }

        public final void c(int i4, long j4) throws IOException {
            if (i4 == 1) {
                e3.h hVar = this.f2484c;
                if (hVar.f3627b) {
                    throw new IOException("bad zip: zip64 extra repeated");
                }
                hVar.f3627b = true;
                if (j4 < this.f2485d) {
                    throw new IOException("bad zip: zip64 extra too short");
                }
                j jVar = this.f2486e;
                long jM = jVar.f3629b;
                if (jM == 4294967295L) {
                    jM = this.f2487f.m();
                }
                jVar.f3629b = jM;
                j jVar2 = this.f2488g;
                jVar2.f3629b = jVar2.f3629b == 4294967295L ? this.f2487f.m() : 0L;
                j jVar3 = this.f2489h;
                jVar3.f3629b = jVar3.f3629b == 4294967295L ? this.f2487f.m() : 0L;
            }
        }
    }

    static final class c extends e3.g implements d3.c<Integer, Long, l> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b4.f f2490c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ k<Long> f2491d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ k<Long> f2492e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ k<Long> f2493f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(b4.f fVar, k<Long> kVar, k<Long> kVar2, k<Long> kVar3) {
            super(2);
            this.f2490c = fVar;
            this.f2491d = kVar;
            this.f2492e = kVar2;
            this.f2493f = kVar3;
        }

        @Override // d3.c
        public /* bridge */ /* synthetic */ l a(Integer num, Long l4) throws IOException {
            c(num.intValue(), l4.longValue());
            return l.f6223a;
        }

        /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.Long] */
        /* JADX WARN: Type inference failed for: r10v12, types: [T, java.lang.Long] */
        /* JADX WARN: Type inference failed for: r11v3, types: [T, java.lang.Long] */
        public final void c(int i4, long j4) throws IOException {
            if (i4 == 21589) {
                if (j4 < 1) {
                    throw new IOException("bad zip: extended timestamp extra too short");
                }
                int iH = this.f2490c.H() & 255;
                boolean z4 = (iH & 1) == 1;
                boolean z5 = (iH & 2) == 2;
                boolean z6 = (iH & 4) == 4;
                b4.f fVar = this.f2490c;
                long j5 = z4 ? 5L : 1L;
                if (z5) {
                    j5 += 4;
                }
                if (z6) {
                    j5 += 4;
                }
                if (j4 < j5) {
                    throw new IOException("bad zip: extended timestamp extra too short");
                }
                if (z4) {
                    this.f2491d.f3630b = Long.valueOf(((long) fVar.y()) * 1000);
                }
                if (z5) {
                    this.f2492e.f3630b = Long.valueOf(((long) this.f2490c.y()) * 1000);
                }
                if (z6) {
                    this.f2493f.f3630b = Long.valueOf(((long) this.f2490c.y()) * 1000);
                }
            }
        }
    }

    private static final Map<y, h> a(List<h> list) {
        y yVarD = y.a.d(y.f2393c, "/", false, 1, null);
        Map<y, h> mapD = g0.d(u2.i.a(yVarD, new h(yVarD, true, null, 0L, 0L, 0L, 0, null, 0L, 508, null)));
        for (h hVar : w.K(list, new a())) {
            if (mapD.put(hVar.a(), hVar) == null) {
                while (true) {
                    y yVarH = hVar.a().h();
                    if (yVarH == null) {
                        break;
                    }
                    h hVar2 = mapD.get(yVarH);
                    if (hVar2 != null) {
                        hVar2.b().add(hVar.a());
                        break;
                    }
                    h hVar3 = new h(yVarH, true, null, 0L, 0L, 0L, 0, null, 0L, 508, null);
                    mapD.put(yVarH, hVar3);
                    hVar3.b().add(hVar.a());
                    hVar = hVar3;
                }
            }
        }
        return mapD;
    }

    private static final Long b(int i4, int i5) {
        if (i5 == -1) {
            return null;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(14, 0);
        gregorianCalendar.set(((i4 >> 9) & 127) + 1980, ((i4 >> 5) & 15) - 1, i4 & 31, (i5 >> 11) & 31, (i5 >> 5) & 63, (i5 & 31) << 1);
        return Long.valueOf(gregorianCalendar.getTime().getTime());
    }

    private static final String c(int i4) {
        StringBuilder sb = new StringBuilder();
        sb.append("0x");
        String string = Integer.toString(i4, j3.b.a(16));
        e3.f.d(string, "toString(...)");
        sb.append(string);
        return sb.toString();
    }

    public static final j0 d(y yVar, b4.j jVar, d3.b<? super h, Boolean> bVar) throws IOException {
        e3.f.e(yVar, "zipPath");
        e3.f.e(jVar, "fileSystem");
        e3.f.e(bVar, "predicate");
        b4.h hVarA = jVar.a(yVar);
        try {
            long jQ = hVarA.Q() - ((long) 22);
            if (jQ < 0) {
                throw new IOException("not a zip: size=" + hVarA.Q());
            }
            long jMax = Math.max(jQ - 65536, 0L);
            do {
                b4.f fVarB = t.b(hVarA.R(jQ));
                try {
                    if (fVarB.y() == 101010256) {
                        e eVarF = f(fVarB);
                        String strE = fVarB.e(eVarF.b());
                        fVarB.close();
                        long j4 = jQ - ((long) 20);
                        if (j4 > 0) {
                            b4.f fVarB2 = t.b(hVarA.R(j4));
                            try {
                                if (fVarB2.y() == 117853008) {
                                    int iY = fVarB2.y();
                                    long jM = fVarB2.m();
                                    if (fVarB2.y() != 1 || iY != 0) {
                                        throw new IOException("unsupported zip: spanned");
                                    }
                                    b4.f fVarB3 = t.b(hVarA.R(jM));
                                    try {
                                        int iY2 = fVarB3.y();
                                        if (iY2 != 101075792) {
                                            throw new IOException("bad zip: expected " + c(101075792) + " but was " + c(iY2));
                                        }
                                        eVarF = i(fVarB3, eVarF);
                                        l lVar = l.f6223a;
                                        c3.a.a(fVarB3, null);
                                    } catch (Throwable th) {
                                        try {
                                            throw th;
                                        } catch (Throwable th2) {
                                            c3.a.a(fVarB3, th);
                                            throw th2;
                                        }
                                    }
                                    try {
                                        throw th;
                                    } catch (Throwable th3) {
                                        c3.a.a(hVarA, th);
                                        throw th3;
                                    }
                                }
                                l lVar2 = l.f6223a;
                                c3.a.a(fVarB2, null);
                            } catch (Throwable th4) {
                                try {
                                    throw th4;
                                } catch (Throwable th5) {
                                    c3.a.a(fVarB2, th4);
                                    throw th5;
                                }
                            }
                        }
                        ArrayList arrayList = new ArrayList();
                        b4.f fVarB4 = t.b(hVarA.R(eVarF.a()));
                        try {
                            long jC = eVarF.c();
                            for (long j5 = 0; j5 < jC; j5++) {
                                h hVarE = e(fVarB4);
                                if (hVarE.e() >= eVarF.a()) {
                                    throw new IOException("bad zip: local file header offset >= central directory offset");
                                }
                                if (bVar.b(hVarE).booleanValue()) {
                                    arrayList.add(hVarE);
                                }
                            }
                            l lVar3 = l.f6223a;
                            c3.a.a(fVarB4, null);
                            j0 j0Var = new j0(yVar, jVar, a(arrayList), strE);
                            c3.a.a(hVarA, null);
                            return j0Var;
                        } catch (Throwable th6) {
                            try {
                                throw th6;
                            } catch (Throwable th7) {
                                c3.a.a(fVarB4, th6);
                                throw th7;
                            }
                        }
                    }
                    fVarB.close();
                    jQ--;
                } catch (Throwable th8) {
                    fVarB.close();
                    throw th8;
                }
            } while (jQ >= jMax);
            throw new IOException("not a zip: end of central directory signature not found");
        } catch (Throwable th9) {
            throw th9;
        }
    }

    public static final h e(b4.f fVar) throws IOException {
        e3.f.e(fVar, "<this>");
        int iY = fVar.y();
        if (iY != 33639248) {
            throw new IOException("bad zip: expected " + c(33639248) + " but was " + c(iY));
        }
        fVar.o(4L);
        int iF = fVar.f() & 65535;
        if ((iF & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + c(iF));
        }
        int iF2 = fVar.f() & 65535;
        Long lB = b(fVar.f() & 65535, fVar.f() & 65535);
        long jY = ((long) fVar.y()) & 4294967295L;
        j jVar = new j();
        jVar.f3629b = ((long) fVar.y()) & 4294967295L;
        j jVar2 = new j();
        jVar2.f3629b = ((long) fVar.y()) & 4294967295L;
        int iF3 = fVar.f() & 65535;
        int iF4 = fVar.f() & 65535;
        int iF5 = fVar.f() & 65535;
        fVar.o(8L);
        j jVar3 = new j();
        jVar3.f3629b = ((long) fVar.y()) & 4294967295L;
        String strE = fVar.e(iF3);
        if (v.B(strE, (char) 0, false, 2, null)) {
            throw new IOException("bad zip: filename contains 0x00");
        }
        long j4 = jVar2.f3629b == 4294967295L ? ((long) 8) + 0 : 0L;
        if (jVar.f3629b == 4294967295L) {
            j4 += (long) 8;
        }
        if (jVar3.f3629b == 4294967295L) {
            j4 += (long) 8;
        }
        long j5 = j4;
        e3.h hVar = new e3.h();
        g(fVar, iF4, new b(hVar, j5, jVar2, fVar, jVar, jVar3));
        if (j5 <= 0 || hVar.f3627b) {
            return new h(y.a.d(y.f2393c, "/", false, 1, null).k(strE), u.k(strE, "/", false, 2, null), fVar.e(iF5), jY, jVar.f3629b, jVar2.f3629b, iF2, lB, jVar3.f3629b);
        }
        throw new IOException("bad zip: zip64 extra required but absent");
    }

    private static final e f(b4.f fVar) throws IOException {
        int iF = fVar.f() & 65535;
        int iF2 = fVar.f() & 65535;
        long jF = fVar.f() & 65535;
        if (jF != (fVar.f() & 65535) || iF != 0 || iF2 != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        fVar.o(4L);
        return new e(jF, 4294967295L & ((long) fVar.y()), fVar.f() & 65535);
    }

    private static final void g(b4.f fVar, int i4, d3.c<? super Integer, ? super Long, l> cVar) throws IOException {
        long j4 = i4;
        while (j4 != 0) {
            if (j4 < 4) {
                throw new IOException("bad zip: truncated header in extra field");
            }
            int iF = fVar.f() & 65535;
            long jF = ((long) fVar.f()) & 65535;
            long j5 = j4 - ((long) 4);
            if (j5 < jF) {
                throw new IOException("bad zip: truncated value in extra field");
            }
            fVar.w(jF);
            long jC0 = fVar.a().c0();
            cVar.a(Integer.valueOf(iF), Long.valueOf(jF));
            long jC1 = (fVar.a().c0() + jF) - jC0;
            if (jC1 < 0) {
                throw new IOException("unsupported zip: too many bytes processed for " + iF);
            }
            if (jC1 > 0) {
                fVar.a().o(jC1);
            }
            j4 = j5 - jF;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final b4.i h(b4.f fVar, b4.i iVar) throws IOException {
        k kVar = new k();
        kVar.f3630b = iVar != null ? iVar.a() : 0;
        k kVar2 = new k();
        k kVar3 = new k();
        int iY = fVar.y();
        if (iY != 67324752) {
            throw new IOException("bad zip: expected " + c(67324752) + " but was " + c(iY));
        }
        fVar.o(2L);
        int iF = fVar.f() & 65535;
        if ((iF & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + c(iF));
        }
        fVar.o(18L);
        long jF = ((long) fVar.f()) & 65535;
        int iF2 = fVar.f() & 65535;
        fVar.o(jF);
        if (iVar == null) {
            fVar.o(iF2);
            return null;
        }
        g(fVar, iF2, new c(fVar, kVar, kVar2, kVar3));
        return new b4.i(iVar.d(), iVar.c(), null, iVar.b(), (Long) kVar3.f3630b, (Long) kVar.f3630b, (Long) kVar2.f3630b, null, 128, null);
    }

    private static final e i(b4.f fVar, e eVar) throws IOException {
        fVar.o(12L);
        int iY = fVar.y();
        int iY2 = fVar.y();
        long jM = fVar.m();
        if (jM != fVar.m() || iY != 0 || iY2 != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        fVar.o(8L);
        return new e(jM, fVar.m(), eVar.b());
    }

    public static final void j(b4.f fVar) {
        e3.f.e(fVar, "<this>");
        h(fVar, null);
    }
}
