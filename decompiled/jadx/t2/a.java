package t2;

import android.text.TextUtils;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class a extends s2.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    long f5948a = 20;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5949b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private s2.b.c[] f5950c;

    @Override // s2.b.a
    public s2.b.a b(int i4) {
        this.f5949b = i4;
        return this;
    }

    @Override // s2.b.a
    public s2.b.a c(long j4) {
        this.f5948a = j4;
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    public p d() {
        p pVarF;
        String strF = w.f();
        if (g(1) || !g(2)) {
            pVarF = null;
        } else {
            try {
                pVarF = f(strF, "--mount-master");
                try {
                    if (!pVarF.M()) {
                        pVarF = null;
                    }
                } catch (s2.a unused) {
                }
            } catch (s2.a unused2) {
            }
        }
        if (pVarF == null && !g(1)) {
            try {
                pVarF = f(strF);
                pVarF = pVarF.M() ? pVarF : null;
            } catch (s2.a unused3) {
            }
        }
        if (pVarF != null) {
            return pVarF;
        }
        if (!g(1)) {
            w.h(false);
        }
        return f("sh");
    }

    public p e(Process process) {
        try {
            p pVar = new p(this, process);
            g.k(pVar);
            if (this.f5950c != null) {
                w.d();
                for (s2.b.c cVar : this.f5950c) {
                }
            }
            return pVar;
        } catch (IOException e4) {
            throw new s2.a("Unable to create a shell!", e4);
        }
    }

    public p f(String... strArr) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("exec ");
            sb.append(TextUtils.join(" ", strArr));
            return e(Runtime.getRuntime().exec(strArr));
        } catch (IOException e4) {
            throw new s2.a("Unable to create a shell!", e4);
        }
    }

    boolean g(int i4) {
        return (this.f5949b & i4) == i4;
    }
}
