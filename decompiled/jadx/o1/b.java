package o1;

import g1.m;
import g1.s;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n1.b f5348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f5352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f5353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f5354g;

    public b(n1.b bVar) {
        this(bVar, 10, bVar.l() / 2, bVar.h() / 2);
    }

    public b(n1.b bVar, int i4, int i5, int i6) throws m {
        this.f5348a = bVar;
        int iH = bVar.h();
        this.f5349b = iH;
        int iL = bVar.l();
        this.f5350c = iL;
        int i7 = i4 / 2;
        int i8 = i5 - i7;
        this.f5351d = i8;
        int i9 = i5 + i7;
        this.f5352e = i9;
        int i10 = i6 - i7;
        this.f5354g = i10;
        int i11 = i6 + i7;
        this.f5353f = i11;
        if (i10 < 0 || i8 < 0 || i11 >= iH || i9 >= iL) {
            throw m.a();
        }
    }

    private s[] a(s sVar, s sVar2, s sVar3, s sVar4) {
        float fC = sVar.c();
        float fD = sVar.d();
        float fC2 = sVar2.c();
        float fD2 = sVar2.d();
        float fC3 = sVar3.c();
        float fD3 = sVar3.d();
        float fC4 = sVar4.c();
        float fD4 = sVar4.d();
        return fC < ((float) this.f5350c) / 2.0f ? new s[]{new s(fC4 - 1.0f, fD4 + 1.0f), new s(fC2 + 1.0f, fD2 + 1.0f), new s(fC3 - 1.0f, fD3 - 1.0f), new s(fC + 1.0f, fD - 1.0f)} : new s[]{new s(fC4 + 1.0f, fD4 + 1.0f), new s(fC2 + 1.0f, fD2 - 1.0f), new s(fC3 - 1.0f, fD3 + 1.0f), new s(fC - 1.0f, fD - 1.0f)};
    }

    private boolean b(int i4, int i5, int i6, boolean z4) {
        if (z4) {
            while (i4 <= i5) {
                if (this.f5348a.e(i4, i6)) {
                    return true;
                }
                i4++;
            }
            return false;
        }
        while (i4 <= i5) {
            if (this.f5348a.e(i6, i4)) {
                return true;
            }
            i4++;
        }
        return false;
    }

    private s d(float f4, float f5, float f6, float f7) {
        int iC = a.c(a.a(f4, f5, f6, f7));
        float f8 = iC;
        float f9 = (f6 - f4) / f8;
        float f10 = (f7 - f5) / f8;
        for (int i4 = 0; i4 < iC; i4++) {
            float f11 = i4;
            int iC2 = a.c((f11 * f9) + f4);
            int iC3 = a.c((f11 * f10) + f5);
            if (this.f5348a.e(iC2, iC3)) {
                return new s(iC2, iC3);
            }
        }
        return null;
    }

    public s[] c() throws m {
        int i4 = this.f5351d;
        int i5 = this.f5352e;
        int i6 = this.f5354g;
        int i7 = this.f5353f;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = true;
        while (z9) {
            boolean z10 = false;
            boolean zB = true;
            while (true) {
                if ((!zB && z5) || i5 >= this.f5350c) {
                    break;
                }
                zB = b(i6, i7, i5, false);
                if (zB) {
                    i5++;
                    z5 = true;
                    z10 = true;
                } else if (!z5) {
                    i5++;
                }
            }
            if (i5 < this.f5350c) {
                boolean zB2 = true;
                while (true) {
                    if ((!zB2 && z6) || i7 >= this.f5349b) {
                        break;
                    }
                    zB2 = b(i4, i5, i7, true);
                    if (zB2) {
                        i7++;
                        z6 = true;
                        z10 = true;
                    } else if (!z6) {
                        i7++;
                    }
                }
                if (i7 < this.f5349b) {
                    boolean zB3 = true;
                    while (true) {
                        if ((!zB3 && z7) || i4 < 0) {
                            break;
                        }
                        zB3 = b(i6, i7, i4, false);
                        if (zB3) {
                            i4--;
                            z7 = true;
                            z10 = true;
                        } else if (!z7) {
                            i4--;
                        }
                    }
                    if (i4 >= 0) {
                        z9 = z10;
                        boolean zB4 = true;
                        while (true) {
                            if ((!zB4 && z8) || i6 < 0) {
                                break;
                            }
                            zB4 = b(i4, i5, i6, true);
                            if (zB4) {
                                i6--;
                                z9 = true;
                                z8 = true;
                            } else if (!z8) {
                                i6--;
                            }
                        }
                        if (i6 < 0) {
                        }
                    }
                }
            }
            z4 = true;
            break;
        }
        if (z4) {
            throw m.a();
        }
        int i8 = i5 - i4;
        s sVarD = null;
        s sVarD2 = null;
        for (int i9 = 1; sVarD2 == null && i9 < i8; i9++) {
            sVarD2 = d(i4, i7 - i9, i4 + i9, i7);
        }
        if (sVarD2 == null) {
            throw m.a();
        }
        s sVarD3 = null;
        for (int i10 = 1; sVarD3 == null && i10 < i8; i10++) {
            sVarD3 = d(i4, i6 + i10, i4 + i10, i6);
        }
        if (sVarD3 == null) {
            throw m.a();
        }
        s sVarD4 = null;
        for (int i11 = 1; sVarD4 == null && i11 < i8; i11++) {
            sVarD4 = d(i5, i6 + i11, i5 - i11, i6);
        }
        if (sVarD4 == null) {
            throw m.a();
        }
        for (int i12 = 1; sVarD == null && i12 < i8; i12++) {
            sVarD = d(i5, i7 - i12, i5 - i12, i7);
        }
        if (sVarD != null) {
            return a(sVarD, sVarD2, sVarD4, sVarD3);
        }
        throw m.a();
    }
}
