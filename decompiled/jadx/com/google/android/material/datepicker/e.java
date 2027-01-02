package com.google.android.material.datepicker;

import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class e {
    static String a(long j4) {
        return b(j4, Locale.getDefault());
    }

    static String b(long j4, Locale locale) {
        return o.b(locale).format(new Date(j4));
    }

    static String c(long j4) {
        return d(j4, Locale.getDefault());
    }

    static String d(long j4, Locale locale) {
        return o.k(locale).format(new Date(j4));
    }
}
