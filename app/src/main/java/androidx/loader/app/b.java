package androidx.loader.app;

import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.g;
import androidx.lifecycle.l;
import androidx.lifecycle.m;
import androidx.lifecycle.p;
import androidx.lifecycle.q;
import androidx.lifecycle.r;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import pkg_k.h;

class b extends androidx.loader.app.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static boolean f1733c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f1734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0013b f1735b;

    public static class a<D> extends l<D> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int f1736k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final Bundle f1737l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private g f1738m;

        a(int i4, Bundle bundle) {
            this.f1736k = i4;
            this.f1737l = bundle;
        }

        @Override // androidx.lifecycle.LiveData
        protected void d() {
            if (b.f1733c) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            throw null;
        }

        @Override // androidx.lifecycle.LiveData
        protected void e() {
            if (b.f1733c) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        public void f(m<? super D> mVar) {
            super.f(mVar);
            this.f1738m = null;
        }

        @Override // androidx.lifecycle.l, androidx.lifecycle.LiveData
        public void g(D d5) {
            super.g(d5);
        }

        e0.a<D> h(boolean z4) {
            if (b.f1733c) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            throw null;
        }

        public void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f1736k);
            printWriter.print(" mArgs=");
            printWriter.println(this.f1737l);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println((Object) null);
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("  ");
            throw null;
        }

        void j() {
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.f1736k);
            sb.append(" : ");
            pkg_x.a.a(null, sb);
            sb.append("}}");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: androidx.loader.app.b$b, reason: collision with other inner class name */
    static class C0013b extends p {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final q.a f1739e = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private h<b.a> f1740c = new h<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f1741d = false;

        /* JADX INFO: renamed from: androidx.loader.app.b$b$a */
        static class a implements q.a {
            a() {
            }

            @Override // androidx.lifecycle.q.a
            public <T extends p> T a(Class<T> cls) {
                return (T) new C0013b();
            }
        }

        C0013b() {
        }

        static C0013b e(r rVar) {
            return (C0013b) new q(rVar, f1739e).a(C0013b.class);
        }

        @Override // androidx.lifecycle.p
        protected void c() {
            super.c();
            int iM = this.f1740c.m();
            for (int i4 = 0; i4 < iM; i4++) {
                this.f1740c.n(i4).h(true);
            }
            this.f1740c.b();
        }

        public void d(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f1740c.m() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i4 = 0; i4 < this.f1740c.m(); i4++) {
                    b.a aVarN = this.f1740c.n(i4);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f1740c.j(i4));
                    printWriter.print(": ");
                    printWriter.println(aVarN.toString());
                    aVarN.i(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        void f() {
            int iM = this.f1740c.m();
            for (int i4 = 0; i4 < iM; i4++) {
                this.f1740c.n(i4).j();
            }
        }
    }

    b(g gVar, r rVar) {
        this.f1734a = gVar;
        this.f1735b = C0013b.e(rVar);
    }

    @Override // androidx.loader.app.a
    @Deprecated
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f1735b.d(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.app.a
    public void c() {
        this.f1735b.f();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        pkg_x.a.a(this.f1734a, sb);
        sb.append("}}");
        return sb.toString();
    }
}
