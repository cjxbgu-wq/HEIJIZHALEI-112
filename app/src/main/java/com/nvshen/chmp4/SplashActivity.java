package com.nvshen.chmp4;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.system.Os;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import com.nmmedit.protect.NativeUtil;
import java.io.File;
import k2.o;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class SplashActivity extends androidx.appcompat.app.c {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static int f3475v;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f3476u = 0;

    class a implements DialogInterface.OnClickListener {
        static {
            NativeUtil.classesInit0(54);
        }

        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i4) {
            System.exit(0);
        }
    }

    class b implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ EditText f3478b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Activity f3479c;

        static {
            NativeUtil.classesInit0(53);
        }

        b(EditText editText, Activity activity) {
            this.f3478b = editText;
            this.f3479c = activity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String strTrim = this.f3478b.getText().toString().trim();
            if (strTrim.isEmpty()) {
                return;
            }
            if (!new File(strTrim).exists()) {
                o.j(String.format(SplashActivity.this.getString(2131755061), strTrim));
                return;
            }
            SharedPreferences.Editor editorEdit = this.f3479c.getPreferences(0).edit();
            editorEdit.putString("p", strTrim);
            editorEdit.commit();
            SplashActivity.K(this.f3479c);
        }
    }

    static {
        NativeUtil.classesInit0(39);
        s2.b.f5887c = false;
        s2.b.N(s2.b.a.a().b(8).c(10L));
        f3475v = 1;
    }

    private void I() {
        String string = getPreferences(0).getString("p", "");
        if (!string.isEmpty()) {
            File file = new File(string);
            if (file.exists()) {
                try {
                    Os.setenv("PATH", Os.getenv("PATH") + ":" + file.getPath(), true);
                    if (!file.getName().equals("su")) {
                        s2.b.i(file.getName());
                    }
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            }
        }
        if (y() != null) {
            y().l();
        }
        s2.b.K(new s2.b.InterfaceC0076b() { // from class: r2.m
            @Override // s2.b.InterfaceC0076b
            public final void a(s2.b bVar) {
                this.f5856a.J(bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(s2.b bVar) {
        if (!bVar.M()) {
            M();
            return;
        }
        if (s2.b.I("getenforce").i().c().contains("Enforcing")) {
            s2.b.I("setenforce 0").i();
            if (s2.b.I("getenforce").i().c().contains("Permissive")) {
                s2.b.I("setenforce 1").i();
            } else {
                Log.e("HOOK", "setenforce 0 fail!");
                o.j(getString(2131755052));
            }
        }
        startActivity(new Intent(this, (Class<?>) MainActivity.class));
        finish();
    }

    public static void K(Context context) {
        context.startActivity(Intent.makeRestartActivityTask(context.getPackageManager().getLaunchIntentForPackage(context.getPackageName()).getComponent()));
        Runtime.getRuntime().exit(0);
    }

    private void L() {
        if (!n.a.i(this, "android.permission.READ_EXTERNAL_STORAGE")) {
            n.a.h(this, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, f3475v);
        } else {
            o.h(getString(2131755140));
            n.a.h(this, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, f3475v);
        }
    }

    void M() {
        String string = getPreferences(0).getString("p", "");
        EditText editText = new EditText(this);
        if (!string.isEmpty()) {
            editText.setText(string);
        }
        androidx.appcompat.app.b.a aVar = new androidx.appcompat.app.b.a(this);
        aVar.m(2131755174).h(2131755173).f(R.drawable.ic_dialog_alert).o(editText).d(false).i("×", new a());
        aVar.k("✔", null);
        androidx.appcompat.app.b bVarA = aVar.a();
        bVarA.show();
        bVarA.f(-1).setOnClickListener(new b(editText, this));
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.d, androidx.activity.ComponentActivity, n.d, android.app.Activity
    protected void onCreate(Bundle bundle) {
        Log.e("HOOK", "----------begin:" + getIntent().getFlags());
        super.onCreate(bundle);
        if (d.B().r() == null) {
            if (o.a.a(this, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
                L();
                return;
            } else {
                I();
                return;
            }
        }
        startActivity(new Intent(this, (Class<?>) MainActivity.class));
        finish();
        Log.e("HOOK", "----------end:" + getIntent().getFlags());
    }

    @Override // androidx.fragment.app.d, android.app.Activity
    public void onRequestPermissionsResult(int i4, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i4, strArr, iArr);
        Log.e("DEBUG", "PERMISSION_GRANTED-----------------" + i4);
        if (i4 == f3475v) {
            if (iArr.length <= 0 || iArr[0] != 0) {
                Log.e("DEBUG", "PERMISSION_DENIED------------2-------------");
                finish();
            } else {
                Log.e("DEBUG", "PERMISSION_GRANTED--------1---------");
                I();
            }
        }
    }
}
