package com.nvshen.chmp4;

import android.os.Binder;
import android.os.Parcel;
import android.util.Log;
import com.nmmedit.protect.NativeUtil;
import java.util.Locale;
import k2.o;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class i extends Binder {
    static {
        NativeUtil.classesInit0(2);
    }

    i() {
    }

    @Override // android.os.Binder
    protected boolean onTransact(int i4, Parcel parcel, Parcel parcel2, int i5) {
        Log.e("CHMP4PlayerService", "MyCbBinder11 onTransact " + i4);
        if (i4 != 0) {
            if (i4 != 1) {
                return super.onTransact(i4, parcel, parcel2, i5);
            }
            String str = String.format(Locale.ENGLISH, "size:%dx%d", Integer.valueOf(parcel.readInt()), Integer.valueOf(parcel.readInt()));
            Log.e("CHMP4PlayerService", str);
            o.h(str);
            return true;
        }
        int i6 = parcel.readInt();
        String string = parcel.readString();
        Log.e("CHMP4PlayerService", "MyCbBinder11 " + i6 + ",s:" + string);
        o.j(string);
        return true;
    }
}
