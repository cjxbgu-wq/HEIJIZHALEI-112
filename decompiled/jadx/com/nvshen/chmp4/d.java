package com.nvshen.chmp4;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import com.nmmedit.protect.NativeUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.function.BiConsumer;
import k2.o;
import l3.a0;
import l3.b0;
import l3.c0;
import l3.e0;
import l3.p;
import l3.x;
import l3.y;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static d f3486q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f3487a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3488b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f3489c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3490d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f3491e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3492f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f3493g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ProgressDialog f3494h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f3495i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f3496j = 32;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f3497k = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private HashMap<String, String> f3498l = new HashMap<>();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private HashMap<String, String> f3499m = new HashMap<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String[] f3500n = {"https://kkpo.top", "https://kkpo.top"};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f3501o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private HashMap<String, g> f3502p = new HashMap<>();

    class a implements l3.b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f3503d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f3504e;

        static {
            NativeUtil.classesInit0(41);
        }

        a(String str, String str2) {
            this.f3503d = str;
            this.f3504e = str2;
        }

        @Override // l3.b
        public a0 a(e0 e0Var, c0 c0Var) {
            return c0Var.Z().h().h("Proxy-Authorization", p.a(this.f3503d, this.f3504e)).b();
        }
    }

    class b implements l3.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f3506a;

        static {
            NativeUtil.classesInit0(43);
        }

        b(e eVar) {
            this.f3506a = eVar;
        }

        @Override // l3.f
        public void a(l3.e eVar, c0 c0Var) {
            e eVar2;
            int i4 = 200;
            if (c0Var.M() != 200) {
                eVar2 = this.f3506a;
                i4 = 500;
            } else {
                eVar2 = this.f3506a;
            }
            eVar2.a(i4, c0Var.I().M());
        }

        @Override // l3.f
        public void b(l3.e eVar, IOException iOException) {
            Log.e("HOOK", "onFailure:" + iOException.getMessage());
            this.f3506a.a(500, iOException.getMessage());
        }
    }

    class c implements l3.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f3508a;

        static {
            NativeUtil.classesInit0(42);
        }

        c(e eVar) {
            this.f3508a = eVar;
        }

        @Override // l3.f
        public void a(l3.e eVar, c0 c0Var) {
            this.f3508a.a(200, c0Var.I().M());
        }

        @Override // l3.f
        public void b(l3.e eVar, IOException iOException) {
            this.f3508a.a(500, iOException.getMessage());
        }
    }

    /* JADX INFO: renamed from: com.nvshen.chmp4.d$d, reason: collision with other inner class name */
    class C0037d implements l3.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h f3510a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f3511b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f3512c;

        static {
            NativeUtil.classesInit0(44);
        }

        C0037d(h hVar, String str, String str2) {
            this.f3510a = hVar;
            this.f3511b = str;
            this.f3512c = str2;
        }

        @Override // l3.f
        public void a(l3.e eVar, c0 c0Var) throws Throwable {
            FileOutputStream fileOutputStream;
            byte[] bArr = new byte[4096];
            File file = new File(this.f3512c);
            if (!file.exists()) {
                file.delete();
            }
            InputStream inputStream = null;
            try {
                try {
                    InputStream inputStreamI = c0Var.I().i();
                    try {
                        fileOutputStream = new FileOutputStream(file);
                        try {
                            long J = c0Var.I().J();
                            int i4 = 0;
                            while (true) {
                                int i5 = inputStreamI.read(bArr);
                                if (i5 == -1) {
                                    break;
                                }
                                i4 += i5;
                                fileOutputStream.write(bArr, 0, i5);
                                this.f3510a.a(201, (int) Math.floor((((double) i4) / J) * 100.0d), this.f3512c);
                            }
                            fileOutputStream.flush();
                            this.f3510a.a(200, 100, this.f3512c);
                            try {
                                inputStreamI.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                            fileOutputStream.close();
                        } catch (Exception unused) {
                            inputStream = inputStreamI;
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException e5) {
                                    e5.printStackTrace();
                                }
                            }
                            if (fileOutputStream == null) {
                            } else {
                                fileOutputStream.close();
                            }
                        } catch (Throwable th) {
                            th = th;
                            inputStream = inputStreamI;
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException e6) {
                                    e6.printStackTrace();
                                }
                            }
                            if (fileOutputStream == null) {
                                throw th;
                            }
                            try {
                                fileOutputStream.close();
                                throw th;
                            } catch (IOException e7) {
                                e7.printStackTrace();
                                throw th;
                            }
                        }
                    } catch (Exception unused2) {
                        fileOutputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = null;
                    }
                } catch (IOException e8) {
                    e8.printStackTrace();
                }
            } catch (Exception unused3) {
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        }

        @Override // l3.f
        public void b(l3.e eVar, IOException iOException) {
            iOException.printStackTrace();
            this.f3510a.a(500, 0, iOException.getMessage());
            Log.e("download", "download " + this.f3511b + ",to " + this.f3512c + "fail," + iOException.getMessage());
        }
    }

    interface e {
        void a(int i4, String str);
    }

    interface f {
        void a(int i4);
    }

    interface g {
        void a();
    }

    interface h {
        void a(int i4, int i5, String str);
    }

    static {
        NativeUtil.classesInit0(22);
    }

    public static d B() {
        if (f3486q == null) {
            synchronized (d.class) {
                f3486q = new d();
            }
        }
        return f3486q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(f fVar, int i4, String str) {
        int i5;
        if (i4 == 200) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                i5 = jSONObject.getInt("code");
                if (i5 == 200) {
                    this.f3490d = jSONObject.optInt("remain");
                    this.f3492f = jSONObject.optInt("now");
                    this.f3493g = jSONObject.optString("token");
                    this.f3495i = jSONObject.optInt("ns", 0);
                    this.f3491e = jSONObject.optLong("expiredTime", 0L);
                    N();
                }
            } catch (JSONException e4) {
                i5 = 500;
                e4.printStackTrace();
            }
            i4 = i5;
        }
        fVar.a(i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void I(StringBuffer stringBuffer, String str, String str2) {
        stringBuffer.append(str + "=" + str2 + " ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(s2.b.e eVar) {
        a0();
        int iA = eVar.a();
        Iterator<String> it = eVar.c().iterator();
        while (it.hasNext()) {
            Log.e("HOOK", it.next());
        }
        Iterator<String> it2 = eVar.b().iterator();
        while (it2.hasNext()) {
            Log.e("HOOK", it2.next());
        }
        if (eVar.a() == 0) {
            Y(this.f3489c.getString(2131755145));
            k.c().b();
        } else {
            Y(this.f3489c.getString(2131755143) + iA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L(e eVar, int i4, String str) {
        Log.e("TAG", str);
        if (i4 == 200) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.getInt("code") == 200) {
                    this.f3492f = jSONObject.optInt("now");
                    this.f3493g = jSONObject.optString("token");
                    this.f3495i = jSONObject.optInt("ns", 0);
                    this.f3491e = jSONObject.optLong("expiredTime", 0L);
                    if (this.f3493g.length() > 5) {
                        this.f3490d = jSONObject.optInt("remain");
                    }
                    N();
                } else {
                    str = jSONObject.optString("error", "unknow");
                    i4 = 500;
                }
            } catch (JSONException e4) {
                e4.printStackTrace();
                str = e4.getMessage();
            }
        }
        eVar.a(i4, str);
    }

    private void N() {
        this.f3502p.forEach(com.nvshen.chmp4.c.f3485a);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b8  */
    public y A() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Proxy proxy;
        y.a aVar = new y.a();
        String strC = C();
        if (strC.length() > 4) {
            String[] strArrSplit = strC.split("://");
            int i4 = 0;
            String str7 = "";
            if (strArrSplit.length == 2) {
                str2 = strArrSplit[0];
                str = strArrSplit[1];
            } else {
                str = "";
                str2 = str;
            }
            String[] strArrSplit2 = str.split("@");
            if (strArrSplit2.length == 1) {
                str3 = strArrSplit2[0];
                str4 = "";
            } else if (strArrSplit2.length == 2) {
                str4 = strArrSplit2[0];
                str3 = strArrSplit2[1];
            } else {
                str3 = "";
                str4 = str3;
            }
            String[] strArrSplit3 = str4.split(":");
            if (strArrSplit3.length == 2) {
                str6 = strArrSplit3[0];
                str5 = strArrSplit3[1];
            } else {
                str5 = "";
                str6 = str5;
            }
            String[] strArrSplit4 = str3.split(":");
            if (strArrSplit4.length == 1) {
                str7 = strArrSplit4[0];
            } else if (strArrSplit4.length == 2) {
                str7 = strArrSplit4[0];
                i4 = Integer.parseInt(strArrSplit4[1]);
            }
            if (str2.toLowerCase().indexOf("http") == 0) {
                if (i4 == 0) {
                    i4 = 8080;
                }
                proxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(str7, i4));
            } else if (str2.toLowerCase().indexOf("sock") == 0) {
                if (i4 == 0) {
                    i4 = 1080;
                }
                proxy = new Proxy(Proxy.Type.SOCKS, new InetSocketAddress(str7, i4));
            } else if (!str6.isEmpty()) {
                aVar.I(new a(str6, str5));
            }
            aVar.H(proxy);
            if (!str6.isEmpty()) {
                aVar.I(new a(str6, str5));
            }
        }
        return aVar.a();
    }

    public String C() {
        return "";
    }

    public int D() {
        String str = this.f3499m.get("rotate");
        if (str == null) {
            return 0;
        }
        return Integer.valueOf(str).intValue();
    }

    public String E() {
        return "chmp4-" + s() + "-" + this.f3489c.getPackageName() + "." + F() + "-" + this.f3496j;
    }

    public String F() {
        Context context = this.f3489c;
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e4) {
            e4.printStackTrace();
            return "";
        }
    }

    public String G() {
        return this.f3499m.get("viewsize");
    }

    public void M() {
        this.f3501o++;
    }

    public void O(String str, String str2, e eVar) {
        if (str.indexOf("http") == -1) {
            str = o() + str;
        }
        try {
            A().v(new a0.a().p(str).l("User-Agent").a("User-Agent", E()).k(b0.c(x.f("application/x-www-form-urlencoded;charset=utf-8"), str2)).b()).i(new c(eVar));
        } catch (Exception e4) {
            e4.printStackTrace();
            Y(e4.getMessage());
        }
    }

    public void P(String str) {
        this.f3502p.remove(str);
    }

    public void Q() {
        String absolutePath = this.f3489c.getCacheDir().getAbsolutePath();
        s2.b.J();
        s2.b.I(String.format("%s %s/sh %s/chmp4.sh resetCamera", x(), absolutePath, absolutePath)).i();
        Y(this.f3489c.getString(2131755148));
    }

    public void R(int i4) {
        this.f3496j = i4;
    }

    public void S(Context context) {
        this.f3489c = context;
    }

    public void T(String str) {
        this.f3499m.put("flip", str);
    }

    public void U(String str) {
        this.f3499m.put("heightPadding", str);
    }

    public void V(String str) {
        this.f3499m.put("rotate", str);
    }

    public void W(String str) {
        this.f3487a = str;
    }

    public void X(String str) {
        this.f3499m.put("viewsize", str);
    }

    public void Y(String str) {
        o.h(str);
    }

    @SuppressLint({"DefaultLocale"})
    public void Z() {
        s2.b.J();
        try {
            if (this.f3491e < System.currentTimeMillis()) {
                Y(this.f3489c.getString(2131755048));
                return;
            }
            if (this.f3493g.length() < 10) {
                Y(this.f3489c.getString(2131755048));
                return;
            }
            String absolutePath = this.f3489c.getCacheDir().getAbsolutePath();
            String str = this.f3493g.length() > 0 ? this.f3493g : "unkown";
            i(this.f3489c.getString(2131755144));
            String strX = x();
            Log.d("HOOK", strX);
            s2.b.I("pgrep -f initchmp4 -L 9").i();
            String strW = w();
            String str2 = this.f3487a;
            if (str2.length() < 1) {
                str2 = "none";
            }
            s2.b.I(String.format("%s%s/sh %s/chmp4.sh initchmp4 %d %d %s %s %s", strX, absolutePath, absolutePath, Integer.valueOf(this.f3490d), Integer.valueOf(this.f3492f), str, str2, strW)).J(new s2.b.f() { // from class: r2.f
                @Override // s2.b.f
                public final void a(s2.b.e eVar) {
                    this.f5841a.K(eVar);
                }
            });
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    public void a0() {
        ProgressDialog progressDialog = this.f3494h;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f3494h = null;
        }
    }

    public void b0(final e eVar) {
        String strT = t();
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f3489c.getSystemService("connectivity");
        connectivityManager.getActiveNetwork();
        NetworkInfo networkInfo = connectivityManager.getNetworkInfo(17);
        if (networkInfo != null) {
            strT = strT + "&vpn=" + networkInfo.isConnected();
        }
        O("/camera/device", strT, new e() { // from class: com.nvshen.chmp4.a
            static {
                NativeUtil.classesInit0(18);
            }

            @Override // com.nvshen.chmp4.d.e
            public final void a(int i4, String str) {
                this.f3481a.L(eVar, i4, str);
            }
        });
    }

    public void f(String str, final f fVar) {
        O("/camera/useTimeCode", t() + "&code=" + str, new e() { // from class: com.nvshen.chmp4.b
            static {
                NativeUtil.classesInit0(26);
            }

            @Override // com.nvshen.chmp4.d.e
            public final void a(int i4, String str2) {
                this.f3483a.H(fVar, i4, str2);
            }
        });
    }

    public void g(String str, g gVar) {
        this.f3502p.put(str, gVar);
    }

    public void h(String str, String str2) {
        this.f3498l.put(str, str2);
    }

    public ProgressDialog i(String str) {
        if (this.f3494h == null) {
            ProgressDialog progressDialog = new ProgressDialog(this.f3489c);
            this.f3494h = progressDialog;
            progressDialog.setCanceledOnTouchOutside(false);
            this.f3494h.setCancelable(false);
        }
        this.f3494h.setMessage(str);
        if (!this.f3494h.isShowing()) {
            this.f3494h.show();
        }
        return this.f3494h;
    }

    public int j(String str) {
        String absolutePath = this.f3489c.getCacheDir().getAbsolutePath();
        return s2.b.I(String.format("%s %s/sh %s/chmp4.sh testmp4 %s", x(), absolutePath, absolutePath, str)).i().a();
    }

    public void k(String str, String str2, h hVar) {
        try {
            A().v(new a0.a().p(str).b()).i(new C0037d(hVar, str, str2));
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    public int l(String str) {
        String absolutePath = this.f3489c.getCacheDir().getAbsolutePath();
        return s2.b.I(String.format("%s %s/sh %s/chmp4.sh %s", x(), absolutePath, absolutePath, str)).i().a();
    }

    public List<String> m() {
        s2.b.J();
        ArrayList arrayList = new ArrayList();
        s2.b.I("find /sdcard/DCIM/ -iname \"*.mp4\"").K(arrayList).i();
        s2.b.I("find /sdcard/Movies/ -iname \"*.mp4\"").K(arrayList).i();
        return arrayList;
    }

    public void n(String str, String str2, e eVar) {
        if (str.indexOf("http") == -1) {
            str = o() + str;
        }
        try {
            A().v(new a0.a().p(str + "?" + str2).l("User-Agent").a("User-Agent", E()).b()).i(new b(eVar));
        } catch (Exception e4) {
            e4.printStackTrace();
            Log.e("HOOK", "Exception:" + e4.getMessage());
        }
    }

    public String o() {
        String[] strArr = this.f3500n;
        return strArr[this.f3501o % strArr.length];
    }

    public String p() {
        String str = this.f3498l.get("nservice");
        if (str != null && !str.isEmpty()) {
            return str;
        }
        SharedPreferences sharedPreferences = this.f3489c.getSharedPreferences("nservice", 0);
        String string = sharedPreferences.getString("s", "");
        if (!string.isEmpty()) {
            this.f3498l.put("nservice", string);
            return string;
        }
        Random random = new Random();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i4 = 0; i4 < 8; i4++) {
            stringBuffer.append("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".charAt(random.nextInt(62)));
        }
        String str2 = "A" + stringBuffer.toString();
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString("s", str2);
        editorEdit.commit();
        this.f3498l.put("nservice", str2);
        return str2;
    }

    public int q() {
        return this.f3496j;
    }

    public Context r() {
        return this.f3489c;
    }

    public String s() {
        if (!this.f3497k.isEmpty()) {
            return this.f3497k;
        }
        String absolutePath = this.f3489c.getCacheDir().getAbsolutePath();
        s2.b.e eVarI = s2.b.I(String.format("%s/sh %s/chmp4.sh getDeviceId", absolutePath, absolutePath)).i();
        if (eVarI.a() != 0) {
            s2.b.I(String.format("chmod 777 %s/sh", absolutePath, absolutePath)).i();
            return "";
        }
        String str = eVarI.c().get(0);
        this.f3497k = str;
        return str;
    }

    public String t() {
        String absolutePath = this.f3489c.getCacheDir().getAbsolutePath();
        return s2.b.I(String.format("%s/sh %s/chmp4.sh getDeviceInfo", absolutePath, absolutePath)).i().c().get(0);
    }

    public String u(String str) {
        return this.f3498l.get(str);
    }

    public long v() {
        return this.f3491e;
    }

    public String w() {
        int iD = D();
        int iY = y();
        String str = "";
        if (iD == 1) {
            str = ",transpose=2";
        }
        if (iD == 2) {
            str = str + ",transpose=1";
        }
        if (iY == 1) {
            str = str + ",hflip";
        }
        if (iY != 2) {
            return str;
        }
        return str + ",vflip";
    }

    public String x() {
        String strC = C();
        if (!strC.isEmpty()) {
            this.f3498l.put("http_proxy", strC);
            this.f3498l.put("https_proxy", strC);
        }
        this.f3498l.put("policybin", "supolicy");
        this.f3498l.put("MYUA", E());
        int length = this.f3501o % this.f3500n.length;
        this.f3498l.put("URLINDEX", length + "");
        final StringBuffer stringBuffer = new StringBuffer();
        this.f3498l.forEach(new BiConsumer() { // from class: r2.e
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                com.nvshen.chmp4.d.I(stringBuffer, (String) obj, (String) obj2);
            }
        });
        return stringBuffer.toString();
    }

    public int y() {
        String str = this.f3499m.get("flip");
        if (str == null) {
            return 0;
        }
        return Integer.valueOf(str).intValue();
    }

    public int z() {
        String str = this.f3499m.get("heightPadding");
        if (str == null) {
            return 0;
        }
        return Integer.valueOf(str).intValue();
    }
}
