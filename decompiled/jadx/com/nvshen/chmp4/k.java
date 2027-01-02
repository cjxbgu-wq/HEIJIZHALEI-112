package com.nvshen.chmp4;

import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import com.nmmedit.protect.NativeUtil;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static k f3528d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IBinder f3529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3530b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    i f3531c = new i();

    static {
        NativeUtil.classesInit0(15);
    }

    private void a() {
        this.f3530b = s2.b.I("getenforce").i().c().contains("Enforcing") ? 1 : 0;
        Log.e("HOOK", "selinux " + this.f3530b);
        if (this.f3530b == 1) {
            s2.b.I("setenforce 0").i();
        }
    }

    static k c() {
        k kVar = f3528d;
        if (kVar != null) {
            return kVar;
        }
        k kVar2 = new k();
        f3528d = kVar2;
        return kVar2;
    }

    private void f() {
        if (this.f3530b == 1) {
            s2.b.I("setenforce 1").i();
            this.f3530b = 0;
        }
    }

    public IBinder b() {
        try {
            IBinder iBinder = this.f3529a;
            if (iBinder != null) {
                if (iBinder.isBinderAlive()) {
                    return this.f3529a;
                }
                this.f3529a = null;
            }
            a();
            Class<?> cls = Class.forName("android.os.ServiceManager");
            Object objInvoke = cls.getDeclaredMethod("getService", String.class).invoke(cls, d.B().p());
            f();
            Log.e("HOOK", "binder = " + objInvoke);
            IBinder iBinder2 = (IBinder) objInvoke;
            this.f3529a = iBinder2;
            e(iBinder2);
            return this.f3529a;
        } catch (Exception e4) {
            e4.printStackTrace();
            return null;
        }
    }

    public int d() {
        try {
            IBinder iBinderB = b();
            if (iBinderB == null) {
                return 0;
            }
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            parcelObtain.writeInt(1);
            parcelObtain.writeInt(2);
            iBinderB.transact(1, parcelObtain, parcelObtain2, 0);
            int i4 = parcelObtain2.readInt();
            Log.d("BINDER", "checkReplace = " + i4 + "/3");
            int i5 = i4 & 255;
            return (i4 & 65280) | (i5 != 3 ? i5 : 1);
        } catch (Exception e4) {
            e4.printStackTrace();
            return 0;
        }
    }

    public String e(IBinder iBinder) {
        if (iBinder == null) {
            return "binder send fail";
        }
        try {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            parcelObtain.writeStrongBinder(this.f3531c);
            iBinder.transact(0, parcelObtain, parcelObtain2, 0);
            int i4 = parcelObtain2.readInt();
            Log.e("CHMP4PlayerService", "regCb " + i4);
            return i4 == 0 ? "success" : "binder send fail";
        } catch (Exception e4) {
            e4.printStackTrace();
            Log.e("CHMP4PlayerService", "regCb error:" + e4.getMessage());
            return e4.getMessage();
        }
    }

    public String g(String str) {
        try {
            IBinder iBinderB = b();
            if (iBinderB == null) {
                return "";
            }
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            parcelObtain.writeInt(1);
            parcelObtain.writeString(str);
            iBinderB.transact(2, parcelObtain, parcelObtain2, 0);
            return parcelObtain2.readInt() == 0 ? "success" : "binder send fail";
        } catch (Exception e4) {
            e4.printStackTrace();
            return e4.getMessage();
        }
    }

    public String h(String str) {
        try {
            IBinder iBinderB = b();
            if (iBinderB == null) {
                return "";
            }
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            parcelObtain.writeInt(2);
            parcelObtain.writeString(str);
            iBinderB.transact(2, parcelObtain, parcelObtain2, 0);
            return parcelObtain2.readInt() == 0 ? "success" : "binder send fail";
        } catch (Exception e4) {
            e4.printStackTrace();
            return e4.getMessage();
        }
    }

    public int i(int i4) {
        try {
            IBinder iBinderB = b();
            if (iBinderB == null) {
                return -1;
            }
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            parcelObtain.writeInt(i4);
            iBinderB.transact(5, parcelObtain, parcelObtain2, 0);
            return parcelObtain2.readInt();
        } catch (Exception e4) {
            e4.printStackTrace();
            return -2;
        }
    }

    public String j(int i4) {
        try {
            IBinder iBinderB = b();
            if (iBinderB == null) {
                return "";
            }
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            parcelObtain.writeInt(i4);
            iBinderB.transact(3, parcelObtain, parcelObtain2, 0);
            return new Integer(parcelObtain2.readInt()).toString();
        } catch (Exception e4) {
            e4.printStackTrace();
            return e4.getMessage();
        }
    }

    public String k(int i4) {
        try {
            IBinder iBinderB = b();
            if (iBinderB == null) {
                return "";
            }
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            parcelObtain.writeInt(3);
            parcelObtain.writeInt(i4);
            iBinderB.transact(2, parcelObtain, parcelObtain2, 0);
            return parcelObtain2.readInt() == 0 ? "success" : "binder send fail";
        } catch (Exception e4) {
            e4.printStackTrace();
            return e4.getMessage();
        }
    }

    public int l() {
        try {
            IBinder iBinderB = b();
            if (iBinderB == null) {
                return -1;
            }
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            parcelObtain.writeInt(0);
            iBinderB.transact(4, parcelObtain, parcelObtain2, 0);
            return parcelObtain2.readInt();
        } catch (Exception e4) {
            e4.printStackTrace();
            return -2;
        }
    }
}
