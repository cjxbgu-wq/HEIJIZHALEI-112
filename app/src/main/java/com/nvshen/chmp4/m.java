package com.nvshen.chmp4;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.Switch;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.nmmedit.protect.NativeUtil;
import j2.e0;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

public class m extends Fragment {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static String f3534b0 = "SettingsFragment";

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static n2.e<?> f3535c0;
    Handler Z = new Handler();

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    Runnable f3536a0 = new k();

    class a implements View.OnClickListener {
        static {
            NativeUtil.classesInit0(34);
        }

        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String strK = com.nvshen.chmp4.k.c().k(0);
            Log.e(m.f3534b0, "button_stop_player " + strK);
            if (strK == null || strK.isEmpty()) {
                com.nvshen.chmp4.d.B().Y(m.this.I(2131755062));
            }
        }
    }

    class b implements j2.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f3538a;

        static {
            NativeUtil.classesInit0(33);
        }

        b(Activity activity) {
            this.f3538a = activity;
        }

        @Override // j2.h
        public void a(List<String> list, boolean z4) {
            m.y1(this.f3538a);
        }

        @Override // j2.h
        public void b(List<String> list, boolean z4) {
            new n2.e(this.f3538a).x(1000).u(2131492967).z(android.R.id.icon, 2131230831).H(android.R.id.message, m.this.I(2131755139)).K();
        }
    }

    static class c implements n2.e.a<Button> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n2.e.a f3540a;

        static {
            NativeUtil.classesInit0(36);
        }

        c(n2.e.a aVar) {
            this.f3540a = aVar;
        }

        @Override // n2.e.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(n2.e<?> eVar, Button button) {
            this.f3540a.a(eVar, button);
            eVar.e();
        }
    }

    static class d implements n2.e.a<Button> {
        static {
            NativeUtil.classesInit0(35);
        }

        d() {
        }

        @Override // n2.e.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(n2.e<?> eVar, Button button) {
            eVar.e();
        }
    }

    static class e implements n2.e.a<Button> {
        static {
            NativeUtil.classesInit0(3);
        }

        e() {
        }

        @Override // n2.e.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(n2.e<?> eVar, Button button) {
            String str = "/sdcard/Movies/" + button.getText().toString() + ".mp4";
            Context contextG = eVar.g();
            int iJ = com.nvshen.chmp4.d.B().j(str);
            if (iJ != 0) {
                if (iJ == 1) {
                    com.nvshen.chmp4.d.B().Y(String.format(contextG.getString(2131755061), str));
                    return;
                } else {
                    com.nvshen.chmp4.d.B().Y(contextG.getString(2131755059));
                    return;
                }
            }
            com.nvshen.chmp4.d.B().Y(str);
            Log.e("HOOK", "mp4filepath " + str);
            String strG = com.nvshen.chmp4.k.c().g(str);
            if (strG.isEmpty()) {
                com.nvshen.chmp4.d.B().Y(contextG.getString(2131755064));
            } else {
                Log.e("HOOK", strG);
                com.nvshen.chmp4.d.B().Y(strG);
            }
        }
    }

    static class f implements n2.e.a<Button> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f3541a;

        static {
            NativeUtil.classesInit0(1);
        }

        f(Activity activity) {
            this.f3541a = activity;
        }

        @Override // n2.e.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(n2.e<?> eVar, Button button) {
            Context contextG = eVar.g();
            int iD = (com.nvshen.chmp4.d.B().D() + 1) % 3;
            com.nvshen.chmp4.d.B().V(iD + "");
            Spinner spinner = (Spinner) ((Activity) com.nvshen.chmp4.d.B().r()).getWindow().findViewById(2131296521);
            if (spinner != null) {
                spinner.setSelection(iD);
            }
            String strW = com.nvshen.chmp4.d.B().w();
            String strH = com.nvshen.chmp4.k.c().h(strW);
            if (strH == null) {
                com.nvshen.chmp4.d.B().Y(this.f3541a.getString(2131755062));
                return;
            }
            if (strH.isEmpty()) {
                com.nvshen.chmp4.d.B().Y(contextG.getString(2131755064));
                return;
            }
            Log.e("HOOK", strH);
            com.nvshen.chmp4.d.B().Y(strH + "," + strW);
        }
    }

    static class g implements n2.e.a<Button> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f3542a;

        static {
            NativeUtil.classesInit0(8);
        }

        g(Activity activity) {
            this.f3542a = activity;
        }

        @Override // n2.e.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(n2.e<?> eVar, Button button) {
            int iY = com.nvshen.chmp4.d.B().y();
            Context contextG = eVar.g();
            int i4 = 0;
            if (button.getId() == 2131296424) {
                if (iY != 1) {
                    i4 = 1;
                }
            } else if (iY != 2) {
                i4 = 2;
            }
            com.nvshen.chmp4.d.B().T(i4 + "");
            Spinner spinner = (Spinner) ((Activity) com.nvshen.chmp4.d.B().r()).getWindow().findViewById(2131296406);
            if (spinner != null) {
                spinner.setSelection(i4);
            }
            String strW = com.nvshen.chmp4.d.B().w();
            String strH = com.nvshen.chmp4.k.c().h(strW);
            if (strH == null) {
                com.nvshen.chmp4.d.B().Y(this.f3542a.getString(2131755062));
                return;
            }
            if (strH.isEmpty()) {
                com.nvshen.chmp4.d.B().Y(contextG.getString(2131755064));
                return;
            }
            Log.e("HOOK", strH);
            com.nvshen.chmp4.d.B().Y(strH + "," + strW);
        }
    }

    static class h implements n2.e.a<Button> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Application f3543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f3544b;

        class a implements n2.e.a<Button> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Context f3545a;

            static {
                NativeUtil.classesInit0(31);
            }

            a(Context context) {
                this.f3545a = context;
            }

            @Override // n2.e.a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(n2.e<?> eVar, Button button) {
                com.nvshen.chmp4.d dVarB;
                Activity activity;
                int i4;
                String strReplace = ((EditText) eVar.f(2131296433)).getText().toString().replace(" ", "");
                if (strReplace.isEmpty()) {
                    return;
                }
                if (strReplace.indexOf("rtmp://") == -1 && strReplace.indexOf("https://") == -1 && strReplace.indexOf("rtsp://") == -1) {
                    dVarB = com.nvshen.chmp4.d.B();
                    activity = h.this.f3544b;
                    i4 = 2131755060;
                } else if ((com.nvshen.chmp4.k.c().d() & 255) == 0) {
                    dVarB = com.nvshen.chmp4.d.B();
                    activity = h.this.f3544b;
                    i4 = 2131755163;
                } else {
                    eVar.e();
                    com.nvshen.chmp4.d.B().Y(strReplace);
                    Log.e("HOOK", "mp4filepath " + strReplace);
                    com.nvshen.chmp4.k.c().g(strReplace);
                    String strK = com.nvshen.chmp4.k.c().k(1);
                    if (strK != null) {
                        if (strK.isEmpty()) {
                            com.nvshen.chmp4.d.B().Y(this.f3545a.getString(2131755064));
                            return;
                        } else {
                            Log.e("HOOK", strK);
                            com.nvshen.chmp4.d.B().Y(strK);
                            return;
                        }
                    }
                    dVarB = com.nvshen.chmp4.d.B();
                    activity = h.this.f3544b;
                    i4 = 2131755062;
                }
                dVarB.Y(activity.getString(i4));
            }
        }

        class b implements n2.e.a<Button> {
            static {
                NativeUtil.classesInit0(30);
            }

            b() {
            }

            @Override // n2.e.a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(n2.e<?> eVar, Button button) {
                eVar.e();
            }
        }

        static {
            NativeUtil.classesInit0(6);
        }

        h(Application application, Activity activity) {
            this.f3543a = application;
            this.f3544b = activity;
        }

        @Override // n2.e.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(n2.e<?> eVar, Button button) {
            new n2.e(this.f3543a).u(2131492968).F(5).y(17).E(false).t(0.2f).C(2131296431, new b()).C(2131296432, new a(eVar.g())).K();
        }
    }

    static class i implements n2.e.a<Button> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f3548a;

        static {
            NativeUtil.classesInit0(11);
        }

        i(Activity activity) {
            this.f3548a = activity;
        }

        @Override // n2.e.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(n2.e<?> eVar, Button button) {
            String strK = com.nvshen.chmp4.k.c().k(button.getId() == 2131296425 ? 1 : 0);
            if (strK == null || strK.isEmpty()) {
                com.nvshen.chmp4.d.B().Y(this.f3548a.getString(2131755062));
            }
        }
    }

    static class j implements n2.e.a<Button> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f3549a;

        static {
            NativeUtil.classesInit0(10);
        }

        j(Activity activity) {
            this.f3549a = activity;
        }

        @Override // n2.e.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(n2.e<?> eVar, Button button) {
            String strJ = com.nvshen.chmp4.k.c().j(0);
            if (strJ == null || strJ.isEmpty()) {
                com.nvshen.chmp4.d.B().Y(this.f3549a.getString(2131755062));
            } else {
                com.nvshen.chmp4.d.B().Y(strJ);
            }
        }
    }

    class k implements Runnable {
        static {
            NativeUtil.classesInit0(16);
        }

        k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m.this.r1();
            m.this.Z.postDelayed(this, 2000L);
        }
    }

    static class l implements n2.e.a<Button> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f3551a;

        static {
            NativeUtil.classesInit0(14);
        }

        l(Activity activity) {
            this.f3551a = activity;
        }

        @Override // n2.e.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(n2.e<?> eVar, Button button) {
            com.nvshen.chmp4.d dVarB;
            String string;
            if (com.nvshen.chmp4.k.c().l() < 0) {
                dVarB = com.nvshen.chmp4.d.B();
                string = this.f3551a.getString(2131755062);
            } else {
                dVarB = com.nvshen.chmp4.d.B();
                string = "success";
            }
            dVarB.Y(string);
        }
    }

    /* JADX INFO: renamed from: com.nvshen.chmp4.m$m, reason: collision with other inner class name */
    static class C0038m implements n2.e.a<Button> {
        static {
            NativeUtil.classesInit0(19);
        }

        C0038m() {
        }

        @Override // n2.e.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(n2.e<?> eVar, Button button) {
            eVar.e();
            Switch r4 = (Switch) ((Activity) com.nvshen.chmp4.d.B().r()).getWindow().findViewById(2131296571);
            if (r4 != null) {
                r4.setChecked(false);
            }
        }
    }

    static class n implements n2.e.a<ImageView> {
        static {
            NativeUtil.classesInit0(17);
        }

        n() {
        }

        @Override // n2.e.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(n2.e<?> eVar, ImageView imageView) {
            View viewF = eVar.f(2131296434);
            viewF.setVisibility(viewF.getVisibility() == 0 ? 8 : 0);
            Log.e(m.f3534b0, "click ----------------------");
        }
    }

    class o implements View.OnClickListener {
        static {
            NativeUtil.classesInit0(21);
        }

        o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            m.this.B1();
            com.nvshen.chmp4.d.B().Z();
        }
    }

    class p implements View.OnClickListener {
        static {
            NativeUtil.classesInit0(20);
        }

        p() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            m.this.B1();
            com.nvshen.chmp4.d.B().Q();
        }
    }

    class q implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ EditText f3554b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TextView f3555c;

        class a implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f3557b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ TextView f3558c;

            static {
                NativeUtil.classesInit0(46);
            }

            a(int i4, TextView textView) {
                this.f3557b = i4;
                this.f3558c = textView;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.nvshen.chmp4.d dVarB;
                m mVar;
                int i4;
                if (this.f3557b != 200) {
                    dVarB = com.nvshen.chmp4.d.B();
                    mVar = m.this;
                    i4 = 2131755155;
                } else {
                    this.f3558c.setTextColor(-16711936);
                    this.f3558c.setText(String.format(m.this.I(2131755156), new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(com.nvshen.chmp4.d.B().v()))));
                    dVarB = com.nvshen.chmp4.d.B();
                    mVar = m.this;
                    i4 = 2131755153;
                }
                dVarB.Y(mVar.I(i4));
            }
        }

        static {
            NativeUtil.classesInit0(25);
        }

        q(EditText editText, TextView textView) {
            this.f3554b = editText;
            this.f3555c = textView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(TextView textView, int i4) {
            m.this.i().runOnUiThread(new a(i4, textView));
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String string = this.f3554b.getText().toString();
            if (string.length() < 7) {
                com.nvshen.chmp4.d.B().Y(m.this.I(2131755160));
                return;
            }
            com.nvshen.chmp4.d dVarB = com.nvshen.chmp4.d.B();
            final TextView textView = this.f3555c;
            dVarB.f(string, new com.nvshen.chmp4.d.f() { // from class: com.nvshen.chmp4.n
                static {
                    NativeUtil.classesInit0(32);
                }

                @Override // com.nvshen.chmp4.d.f
                public final void a(int i4) {
                    q.this.b(textView, i4);
                }
            });
        }
    }

    class r implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f3560b;

        static {
            NativeUtil.classesInit0(23);
        }

        r(Context context) {
            this.f3560b = context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (m.q1(this.f3560b)) {
                m.this.A1();
            }
        }
    }

    class s implements View.OnClickListener {
        static {
            NativeUtil.classesInit0(29);
        }

        s() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            m.this.B1();
        }
    }

    class t implements CompoundButton.OnCheckedChangeListener {
        static {
            NativeUtil.classesInit0(27);
        }

        t() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
            n2.e<?> eVar = m.f3535c0;
            if (!z4) {
                if (eVar != null) {
                    eVar.e();
                }
            } else {
                if (eVar != null) {
                    eVar.e();
                    m.f3535c0 = null;
                }
                m.this.s1();
            }
        }
    }

    class u implements CompoundButton.OnCheckedChangeListener {
        static {
            NativeUtil.classesInit0(38);
        }

        u() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
            Log.e(m.f3534b0, "onCheeck " + z4);
            com.nvshen.chmp4.d.B().l("toggleSu");
        }
    }

    class v implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Spinner f3565b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f3566c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Spinner f3567d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Spinner f3568e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Spinner f3569f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Spinner f3570g;

        static {
            NativeUtil.classesInit0(37);
        }

        v(Spinner spinner, Context context, Spinner spinner2, Spinner spinner3, Spinner spinner4, Spinner spinner5) {
            this.f3565b = spinner;
            this.f3566c = context;
            this.f3567d = spinner2;
            this.f3568e = spinner3;
            this.f3569f = spinner4;
            this.f3570g = spinner5;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.nvshen.chmp4.d dVarB;
            String strI;
            if (this.f3565b.getSelectedItem() == null) {
                dVarB = com.nvshen.chmp4.d.B();
                strI = m.this.I(2131755154);
            } else {
                String string = this.f3565b.getSelectedItem().toString();
                com.nvshen.chmp4.d.B().W(string);
                Log.i(m.f3534b0, "mp4 file " + string);
                if (string.length() < 5) {
                    Log.e(m.f3534b0, "target path null;");
                    dVarB = com.nvshen.chmp4.d.B();
                    strI = m.this.I(2131755154);
                } else {
                    int iJ = com.nvshen.chmp4.d.B().j(string);
                    if (iJ != 0) {
                        if (iJ == 1) {
                            com.nvshen.chmp4.d.B().Y(String.format(this.f3566c.getString(2131755061), string));
                            return;
                        } else {
                            com.nvshen.chmp4.d.B().Y(this.f3566c.getString(2131755059));
                            return;
                        }
                    }
                    com.nvshen.chmp4.d.B().U(this.f3567d.getSelectedItemPosition() + "");
                    com.nvshen.chmp4.d.B().T(this.f3568e.getSelectedItemPosition() + "");
                    com.nvshen.chmp4.d.B().V(this.f3569f.getSelectedItemPosition() + "");
                    String str = (String) this.f3570g.getSelectedItem();
                    if (str == null) {
                        str = "640x480";
                    }
                    com.nvshen.chmp4.d.B().X(str);
                    String str2 = str.split(" ")[0];
                    String[] strArrSplit = (str2.isEmpty() ? "640x480" : str2).split("x");
                    com.nvshen.chmp4.d.B().h("CHMP4WIDTH", strArrSplit[0]);
                    com.nvshen.chmp4.d.B().h("CHMP4HEIGHT", strArrSplit[1]);
                    com.nvshen.chmp4.d.B().h("CHMP4PREVIEWFORMAT", "yuv420sp");
                    com.nvshen.chmp4.k.c().i(Integer.parseInt((String) this.f3567d.getSelectedItem()));
                    com.nvshen.chmp4.k.c().g(string);
                    com.nvshen.chmp4.k.c().h(com.nvshen.chmp4.d.B().w());
                    String strK = com.nvshen.chmp4.k.c().k(1);
                    Log.e(m.f3534b0, "button_start_player " + strK);
                    if (strK != null && !strK.isEmpty()) {
                        return;
                    }
                    dVarB = com.nvshen.chmp4.d.B();
                    strI = m.this.I(2131755063);
                }
            }
            dVarB.Y(strI);
        }
    }

    static {
        NativeUtil.classesInit0(12);
    }

    public static boolean q1(Context context) {
        if (pkg_o.a.a(context, "android.permission.CAMERA") == 0) {
            return true;
        }
        Log.d("checkCameraPermissions", "No Camera Permissions");
        pkg_n.a.h((Activity) context, new String[]{"android.permission.CAMERA"}, 100);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w1(TextView textView) {
        long jV = com.nvshen.chmp4.d.B().v();
        if (jV <= 0) {
            textView.setText(2131755159);
        } else {
            textView.setText(String.format(I(2131755156), new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(jV))));
            Log.e(f3534b0, "expiredTime:" + jV);
            Log.e(f3534b0, "current:" + System.currentTimeMillis());
            if (jV > System.currentTimeMillis()) {
                textView.setTextColor(-16711936);
                return;
            }
        }
        textView.setTextColor(-65536);
    }

    public static void y1(Activity activity) {
        Application application = activity.getApplication();
        e eVar = new e();
        f fVar = new f(activity);
        g gVar = new g(activity);
        h hVar = new h(application, activity);
        i iVar = new i(activity);
        j jVar = new j(activity);
        l lVar = new l(activity);
        C0038m c0038m = new C0038m();
        String string = activity.getString(2131755076);
        n2.e<?> eVarC = new n2.e(application).u(2131492969).y(8388693).J(400).w(new o2.g(0)).C(android.R.id.icon, new n()).C(2131296418, hVar).C(2131296411, eVar).C(2131296412, eVar).C(2131296413, eVar).C(2131296414, eVar).C(2131296415, eVar).C(2131296416, eVar).C(2131296426, new com.nvshen.chmp4.j(fVar, string, activity.getString(2131755071))).C(2131296424, new com.nvshen.chmp4.j(gVar, string, activity.getString(2131755069))).C(2131296430, new com.nvshen.chmp4.j(gVar, string, activity.getString(2131755077))).C(2131296425, new com.nvshen.chmp4.j(iVar, string, activity.getString(2131755070))).C(2131296428, new com.nvshen.chmp4.j(iVar, string, activity.getString(2131755073))).C(2131296427, new com.nvshen.chmp4.j(jVar, string, activity.getString(2131755074))).C(2131296429, new com.nvshen.chmp4.j(lVar, string, activity.getString(2131755075))).C(2131296417, new com.nvshen.chmp4.j(c0038m, string, activity.getString(2131755068)));
        f3535c0 = eVarC;
        eVarC.K();
    }

    static void z1(Application application, String str, String str2, n2.e.a<Button> aVar) {
        n2.e eVarC = new n2.e(application).u(2131492966).y(17).E(false).t(0.7f).C(2131296407, new d()).C(2131296408, new c(aVar));
        TextView textView = (TextView) eVarC.f(2131296409);
        TextView textView2 = (TextView) eVarC.f(2131296410);
        textView.setText(str2);
        textView2.setText(str);
        eVarC.K();
    }

    public void A1() {
        r2.d dVar = new r2.d(p());
        FrameLayout frameLayout = (FrameLayout) K().findViewById(2131296343);
        frameLayout.addView(dVar);
        Log.e("checkCameraPermissions", String.format("%dx%d", Integer.valueOf(frameLayout.getWidth()), Integer.valueOf(frameLayout.getHeight())));
    }

    public void B1() {
        FrameLayout frameLayout = (FrameLayout) K().findViewById(2131296343);
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
    }

    /* JADX INFO: renamed from: C1, reason: merged with bridge method [inline-methods] */
    public void v1(View view) {
        Log.e("TAG", "updateCDkeyTime");
        if (view == null) {
            view = K();
        }
        if (view == null) {
            return;
        }
        androidx.fragment.app.d dVarI = i();
        final TextView textView = (TextView) view.findViewById(2131296345);
        Log.e("TAG", "updateCDkeyTime2");
        dVarI.runOnUiThread(new Runnable() { // from class: r2.l
            @Override // java.lang.Runnable
            public final void run() {
                m.this.w1(textView);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View d0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(2131492914, viewGroup, false);
        u1(viewInflate);
        this.Z.postDelayed(this.f3536a0, 1000L);
        return viewInflate;
    }

    public void r1() {
        View viewK = K();
        int iD = com.nvshen.chmp4.k.c().d();
        TextView textView = (TextView) viewK.findViewById(2131296591);
        TextView textView2 = (TextView) viewK.findViewById(2131296592);
        Button button = (Button) viewK.findViewById(2131296338);
        Button button2 = (Button) viewK.findViewById(2131296339);
        boolean z4 = (iD & 255) != 0;
        boolean z5 = (iD & 65280) != 0;
        if (z4) {
            textView.setText(2131755164);
            textView.setTextColor(-16711936);
            button.setEnabled(false);
            button2.setEnabled(true);
        } else {
            textView.setText(2131755163);
            textView.setTextColor(-65536);
            button.setEnabled(true);
            button2.setEnabled(false);
        }
        if (!z5) {
            textView2.setText(2131755162);
            textView2.setTextColor(-65536);
        } else {
            textView2.setText(2131755161);
            textView2.setTextColor(-16711936);
            button2.setEnabled(false);
        }
    }

    public void s1() {
        e0.g(this).d("android.permission.SYSTEM_ALERT_WINDOW").e(new b(i()));
    }

    public String t1(Context context) {
        String str;
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e4) {
            e4.printStackTrace();
            str = "";
        }
        return str + "." + com.nvshen.chmp4.d.B().q();
    }

    public void u1(final View view) {
        int iIndexOf;
        Context contextP = p();
        s2.b bVarJ = s2.b.J();
        ((TextView) view.findViewById(2131296369)).setText(String.format(I(2131755055), t1(contextP)));
        Spinner spinner = (Spinner) view.findViewById(2131296562);
        boolean zM = bVarJ.M();
        ArrayAdapter<String> arrayAdapter = createSafeAdapter(
                zM ? com.nvshen.chmp4.d.B().m() : null,
                zM ? noLocalVideoText() : I(2131755171));
        spinner.setAdapter((SpinnerAdapter) arrayAdapter);
        Spinner spinner2 = (Spinner) view.findViewById(2131296442);
        Spinner spinner3 = (Spinner) view.findViewById(2131296521);
        Spinner spinner4 = (Spinner) view.findViewById(2131296406);
        spinner2.setAdapter((SpinnerAdapter) createResourceAdapter(2130903041, "0"));
        spinner3.setAdapter((SpinnerAdapter) createResourceAdapter(2130903045, "default"));
        spinner4.setAdapter((SpinnerAdapter) createResourceAdapter(2130903040, "default"));
        selectSpinnerSafely(spinner2, com.nvshen.chmp4.d.B().z());
        selectSpinnerSafely(spinner3, com.nvshen.chmp4.d.B().D());
        selectSpinnerSafely(spinner4, com.nvshen.chmp4.d.B().y());
        Spinner spinner5 = (Spinner) view.findViewById(2131296620);
        String strG = com.nvshen.chmp4.d.B().G();
        List<String> listB = cleanSpinnerItems(r2.d.b(p()));
        ArrayAdapter<String> arrayAdapter2 = createSafeAdapter(listB, "default");
        spinner5.setAdapter((SpinnerAdapter) arrayAdapter2);
        if (strG != null && (iIndexOf = listB.indexOf(strG)) > 0) {
            selectSpinnerSafely(spinner5, iIndexOf);
        }
        Button button = (Button) view.findViewById(2131296338);
        button.setEnabled(zM);
        button.setOnClickListener(new o());
        TextView textView = (TextView) view.findViewById(2131296345);
        com.nvshen.chmp4.d.B().g(f3534b0, new com.nvshen.chmp4.d.g() { // from class: com.nvshen.chmp4.l
            static {
                NativeUtil.classesInit0(9);
            }

            @Override // com.nvshen.chmp4.d.g
            public final void a() {
                m.this.v1(view);
            }
        });
        v1(view);
        ((Button) view.findViewById(2131296337)).setOnClickListener(new p());
        TextView textView2 = (TextView) view.findViewById(2131296381);
        ImageView imageView = (ImageView) view.findViewById(2131296516);
        String strS = com.nvshen.chmp4.d.B().s();
        if (!s2.b.J().M()) {
            I(2131755171);
            textView2.setTextColor(-65536);
        }
        imageView.setImageBitmap(x1(strS));
        textView2.setText(((Object) textView2.getText()) + strS);
        ((Button) view.findViewById(2131296336)).setOnClickListener(new q((EditText) view.findViewById(2131296346), textView));
        ((Button) view.findViewById(2131296340)).setOnClickListener(new r(contextP));
        ((Button) view.findViewById(2131296342)).setOnClickListener(new s());
        Switch r4 = (Switch) view.findViewById(2131296571);
        n2.e<?> eVar = f3535c0;
        if (eVar != null) {
            eVar.e();
            f3535c0 = null;
            s1();
            r4.setChecked(true);
        }
        r4.setOnCheckedChangeListener(new t());
        Switch r5 = (Switch) view.findViewById(2131296572);
        int iL = com.nvshen.chmp4.d.B().l("checkSu");
        if (iL == 252) {
            r5.setChecked(true);
        } else if (iL == 251) {
            r5.setChecked(false);
        } else {
            r5.setEnabled(false);
        }
        r5.setOnCheckedChangeListener(new u());
        ((Button) view.findViewById(2131296339)).setOnClickListener(new v(spinner, contextP, spinner2, spinner4, spinner3, spinner5));
        ((Button) view.findViewById(2131296341)).setOnClickListener(new a());
    }

    @Override // androidx.fragment.app.Fragment
    public void x0() {
        super.x0();
        this.Z.removeCallbacks(this.f3536a0);
        A1();
        com.nvshen.chmp4.d.B().P(f3534b0);
    }

    private static List<String> cleanSpinnerItems(List<String> list) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (list != null) {
            for (String str : list) {
                if (str != null && !str.trim().isEmpty()) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    private ArrayAdapter<String> createSafeAdapter(List<String> list, String str) {
        List<String> listCleanSpinnerItems = cleanSpinnerItems(list);
        if (listCleanSpinnerItems.isEmpty()) {
            listCleanSpinnerItems.add(str == null ? "" : str);
        }
        ArrayAdapter<String> arrayAdapter = new ArrayAdapter<>(p(), android.R.layout.select_dialog_singlechoice, listCleanSpinnerItems);
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        return arrayAdapter;
    }

    private ArrayAdapter<String> createResourceAdapter(int i4, String str) {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            String[] stringArray = p().getResources().getStringArray(i4);
            if (stringArray != null) {
                for (String str2 : stringArray) {
                    if (str2 != null && !str2.trim().isEmpty()) {
                        arrayList.add(str2);
                    }
                }
            }
        } catch (Exception e4) {
            Log.e(f3534b0, "read spinner array " + i4 + " failed", e4);
        }
        if (arrayList.isEmpty()) {
            arrayList.add(str == null ? "" : str);
        }
        ArrayAdapter<String> arrayAdapter = new ArrayAdapter<>(p(), android.R.layout.simple_spinner_item, arrayList);
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        return arrayAdapter;
    }

    private static void selectSpinnerSafely(Spinner spinner, int i4) {
        if (spinner == null || spinner.getAdapter() == null || spinner.getAdapter().getCount() == 0) {
            return;
        }
        spinner.setSelection(Math.max(0, Math.min(i4, spinner.getAdapter().getCount() - 1)));
    }

    private String noLocalVideoText() {
        if ("zh".equals(java.util.Locale.getDefault().getLanguage())) {
            return "未在 DCIM/Movies 中找到 MP4 视频";
        }
        return "No MP4 videos found in DCIM/Movies";
    }

    public Bitmap x1(String str) {
        HashMap map = new HashMap();
        map.put(g1.g.ERROR_CORRECTION, g2.f.M);
        map.put(g1.g.CHARACTER_SET, "utf-8");
        map.put(g1.g.MARGIN, 0);
        try {
            return new p2.b().c(str, g1.a.QR_CODE, 128, 128, map);
        } catch (g1.v e4) {
            e4.printStackTrace();
            return null;
        }
    }
}
