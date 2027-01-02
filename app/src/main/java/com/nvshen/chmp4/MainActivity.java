package com.nvshen.chmp4;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import androidx.fragment.app.Fragment;
import com.ashokvarma.bottomnavigation.BottomNavigationBar;
import com.nmmedit.protect.NativeUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

public class MainActivity extends androidx.appcompat.app.c {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f3455u = "";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f3456v = 11;

    class a implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f3457b;

        static {
            NativeUtil.classesInit0(47);
        }

        a(int i4) {
            this.f3457b = i4;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i4) {
            dialogInterface.dismiss();
            MainActivity.this.O(this.f3457b);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.nvshen.chmp4.d f3459b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f3460c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f3461d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f3462e;

        static {
            NativeUtil.classesInit0(51);
        }

        b(com.nvshen.chmp4.d dVar, int i4, String str, int i5) {
            this.f3459b = dVar;
            this.f3460c = i4;
            this.f3461d = str;
            this.f3462e = i5;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3459b.a0();
            if (this.f3460c != 200) {
                com.nvshen.chmp4.d.B().M();
                MainActivity.this.X(this.f3461d, this.f3462e + 1);
            }
        }
    }

    class c implements BottomNavigationBar.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.i f3464a;

        static {
            NativeUtil.classesInit0(50);
        }

        c(androidx.fragment.app.i iVar) {
            this.f3464a = iVar;
        }

        @Override // com.ashokvarma.bottomnavigation.BottomNavigationBar.c
        public void a(int i4) {
            Fragment gVar;
            String str;
            androidx.fragment.app.n nVarA = this.f3464a.a();
            if (i4 == 0) {
                gVar = new r2.g();
                str = "index";
            } else if (i4 == 1) {
                gVar = new r2.a();
                str = "preview";
            } else {
                if (i4 != 2) {
                    return;
                }
                gVar = new m();
                str = "settings";
            }
            nVarA.h(2131296437, gVar, str).d();
        }

        @Override // com.ashokvarma.bottomnavigation.BottomNavigationBar.c
        public void b(int i4) {
        }

        @Override // com.ashokvarma.bottomnavigation.BottomNavigationBar.c
        public void c(int i4) {
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String[] f3466b;

        static {
            NativeUtil.classesInit0(49);
        }

        d(String[] strArr) {
            this.f3466b = strArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            MainActivity mainActivity = MainActivity.this;
            String[] strArr = this.f3466b;
            mainActivity.S(strArr[0], strArr[1]);
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f3468b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ProgressDialog f3469c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.nvshen.chmp4.d f3470d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f3471e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f3472f;

        static {
            NativeUtil.classesInit0(48);
        }

        e(int i4, ProgressDialog progressDialog, com.nvshen.chmp4.d dVar, int i5, String str) {
            this.f3468b = i4;
            this.f3469c = progressDialog;
            this.f3470d = dVar;
            this.f3471e = i5;
            this.f3472f = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i4 = this.f3468b;
            if (i4 == 500) {
                this.f3469c.dismiss();
                this.f3470d.Y(MainActivity.this.getString(2131755036));
            } else {
                if (i4 == 201) {
                    this.f3469c.setProgress(this.f3471e);
                    return;
                }
                this.f3469c.setMessage(MainActivity.this.getString(2131755037));
                s2.b.d dVarI = s2.b.I("pm install -t " + this.f3472f);
                final ProgressDialog progressDialog = this.f3469c;
                dVarI.J(new s2.b.f() { // from class: com.nvshen.chmp4.h
                    static {
                        NativeUtil.classesInit0(0);
                    }

                    @Override // s2.b.f
                    public final void a(s2.b.e eVar) {
                        progressDialog.dismiss();
                    }
                });
            }
        }
    }

    static {
        NativeUtil.classesInit0(52);
    }

    private boolean N() {
        ArrayList arrayList = new ArrayList();
        s2.b.I("file /system/bin/cameraserver").K(arrayList).i();
        Integer.parseInt(Build.VERSION.RELEASE);
        if (!((String) arrayList.get(0)).contains("64-bit")) {
            return true;
        }
        com.nvshen.chmp4.d.B().R(64);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O(final int i4) {
        final com.nvshen.chmp4.d dVarB = com.nvshen.chmp4.d.B();
        dVarB.i(getString(2131755133));
        dVarB.b0(new com.nvshen.chmp4.d.e() { // from class: com.nvshen.chmp4.e
            static {
                NativeUtil.classesInit0(24);
            }

            @Override // com.nvshen.chmp4.d.e
            public final void a(int i5, String str) {
                MainActivity.this.V(dVarB, i4, i5, str);
            }
        });
    }

    private void Q(String str, int i4, int i5) {
        String str2;
        String str3;
        if (i4 < 10) {
            return;
        }
        String absolutePath = getCacheDir().getAbsolutePath();
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length == 2) {
            str3 = strArrSplit[0];
            str2 = "." + strArrSplit[1];
        } else {
            str2 = "";
            str3 = str;
        }
        try {
            P(String.format(Locale.ENGLISH, "%s/%s-%d%d%s", i5 == 32 ? "bin" : "bin64", str3, Integer.valueOf(i4), Integer.valueOf(i5), str2), String.format("%s/%s", absolutePath, str));
        } catch (IOException e4) {
            Log.e("mp4Camera", "copyDown err " + e4.getMessage());
            Q(str, i4 - 1, i5);
        }
    }

    private void R() {
        String absolutePath = getCacheDir().getAbsolutePath();
        try {
            int i4 = Integer.parseInt(Build.VERSION.RELEASE);
            com.nvshen.chmp4.d.B().q();
            String[] strArr = {"sh", "chmp4.sh"};
            for (int i5 = 0; i5 < 2; i5++) {
                String str = strArr[i5];
                P(str, absolutePath + "/" + str);
            }
            String[] strArr2 = {"CHMP4", "libCHMP4.so"};
            for (int i6 = 0; i6 < 2; i6++) {
                Q(strArr2[i6], i4, com.nvshen.chmp4.d.B().q());
            }
            copyNativeLibrary("libshadowhook.so");
            copyNativeLibrary("libhookProxy.so");
            String str2 = "";
            Iterator<String> it = s2.b.I(String.format("chmod +x %s/sh", absolutePath)).i().b().iterator();
            while (it.hasNext()) {
                str2 = str2 + "," + it.next();
            }
            Log.e("HOOK", "result :" + str2 + ",whomai:" + s2.b.I("whoami").i().c().get(0));
        } catch (IOException e4) {
            e4.printStackTrace();
        }
    }

    private void copyNativeLibrary(String str) throws IOException {
        File file = new File(getApplicationInfo().nativeLibraryDir, str);
        File file2 = new File(getCacheDir(), str);
        byte[] bArr = new byte[4096];
        try (InputStream inputStream = new FileInputStream(file); FileOutputStream fileOutputStream = new FileOutputStream(file2)) {
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    return;
                }
                fileOutputStream.write(bArr, 0, read);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(String str, int i4, String str2) {
        Log.d("mp4Camera", "checkAndUpdateAPK body:" + str2);
        if (i4 != 200) {
            Log.e("mp4Camera", "checkAndUpdateAPK fail :" + str2);
            return;
        }
        String[] strArrSplit = str2.split("\n");
        if (strArrSplit.length != 2) {
            Log.e("mp4Camera", "ignore update");
            return;
        }
        if (str.equals(strArrSplit[0])) {
            Log.e("mp4Camera", str + " is latest version");
            return;
        }
        if (strArrSplit[1].indexOf("http") != 0) {
            Log.e("mp4Camera", "invalid update url");
        } else {
            runOnUiThread(new d(strArrSplit));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(com.nvshen.chmp4.d dVar, int i4, int i5, String str) {
        runOnUiThread(new b(dVar, i5, str, i4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(ProgressDialog progressDialog, com.nvshen.chmp4.d dVar, int i4, int i5, String str) {
        Log.e("mp4Camera", "downloadAPK " + i4 + ", progress:" + i5 + "," + str);
        runOnUiThread(new e(i4, progressDialog, dVar, i5, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X(String str, int i4) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getString(2131755132) + ":" + i4);
        builder.setMessage(str);
        builder.setCancelable(false);
        builder.setPositiveButton(getString(2131755131), new a(i4));
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.show();
        Button button = alertDialogCreate.getButton(-2);
        if (button != null) {
            button.setVisibility(8);
        }
    }

    public void M() {
        final String strT = T();
        com.nvshen.chmp4.d dVarB = com.nvshen.chmp4.d.B();
        Log.e("mp4Camera", "checkAndUpdateAPK " + strT);
        dVarB.n("/camera/" + getApplication().getPackageName() + ".txt", String.format("cur=%s", strT), new com.nvshen.chmp4.d.e() { // from class: com.nvshen.chmp4.f
            static {
                NativeUtil.classesInit0(5);
            }

            @Override // com.nvshen.chmp4.d.e
            public final void a(int i4, String str) {
                MainActivity.this.U(strT, i4, str);
            }
        });
    }

    protected void P(String str, String str2) throws IOException {
        InputStream inputStreamOpen = getResources().getAssets().open(new File(str).getPath());
        File file = new File(str2);
        if (file.exists()) {
            file.delete();
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        byte[] bArr = new byte[1024];
        while (true) {
            int i4 = inputStreamOpen.read(bArr);
            if (i4 == -1) {
                break;
            }
            if (i4 == 0) {
                int i5 = inputStreamOpen.read();
                if (i5 < 0) {
                    break;
                } else {
                    fileOutputStream.write(i5);
                }
            } else {
                fileOutputStream.write(bArr, 0, i4);
            }
        }
        fileOutputStream.close();
    }

    public void S(String str, String str2) {
        Log.e("mp4Camera", "begin downloadAPK " + str);
        String absolutePath = getCacheDir().getAbsolutePath();
        final com.nvshen.chmp4.d dVarB = com.nvshen.chmp4.d.B();
        final ProgressDialog progressDialog = new ProgressDialog(this);
        progressDialog.setMax(100);
        progressDialog.setTitle(getString(2131755038) + str);
        progressDialog.setMessage(getString(2131755035));
        progressDialog.setCancelable(false);
        progressDialog.setProgressStyle(1);
        progressDialog.setCanceledOnTouchOutside(false);
        progressDialog.setIndeterminate(false);
        progressDialog.show();
        dVarB.k(str2, absolutePath + "/" + str + ".apk", new com.nvshen.chmp4.d.h() { // from class: com.nvshen.chmp4.g
            static {
                NativeUtil.classesInit0(7);
            }

            @Override // com.nvshen.chmp4.d.h
            public final void a(int i4, int i5, String str3) {
                MainActivity.this.W(progressDialog, dVarB, i4, i5, str3);
            }
        });
    }

    public String T() {
        try {
            return getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e4) {
            e4.printStackTrace();
            return "";
        }
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.d, androidx.activity.ComponentActivity, n.d, android.app.Activity
    protected void onCreate(Bundle bundle) {
        boolean z4 = com.nvshen.chmp4.d.B().r() != null;
        com.nvshen.chmp4.d.B().S(this);
        Log.d("mp4Camera", "service " + com.nvshen.chmp4.d.B().p());
        setTheme(2131820552);
        super.onCreate(bundle);
        if (N()) {
            setContentView(2131492892);
            k.c().b();
            if (!z4) {
                R();
                O(0);
            }
            BottomNavigationBar bottomNavigationBar = (BottomNavigationBar) findViewById(2131296331);
            bottomNavigationBar.s(new c(p()));
            bottomNavigationBar.e(new com.ashokvarma.bottomnavigation.c(2131558402, getString(2131755185))).e(new com.ashokvarma.bottomnavigation.c(2131558402, getString(2131755183))).e(new com.ashokvarma.bottomnavigation.c(2131558402, getString(2131755186))).j();
            bottomNavigationBar.n(0);
            if (y() != null) {
                y().l();
            }
            if (z4) {
                return;
            }
            M();
        }
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.d, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.nvshen.chmp4.d.B().a0();
    }

    @Override // androidx.fragment.app.d, android.app.Activity
    public void onPause() {
        finish();
        super.onPause();
        com.nvshen.chmp4.d.B().a0();
    }

    @Override // androidx.fragment.app.d, android.app.Activity
    protected void onResume() {
        super.onResume();
        k.c().b();
        com.nvshen.chmp4.d.B().l("crashReport");
    }
}
