package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class i implements Comparable<i>, Parcelable {
    public static final Parcelable.Creator<i> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Calendar f2996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f2997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f2998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f2999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f3000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f3001g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final long f3002h;

    static class a implements Parcelable.Creator<i> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public i createFromParcel(Parcel parcel) {
            return i.g(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public i[] newArray(int i4) {
            return new i[i4];
        }
    }

    private i(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarD = o.d(calendar);
        this.f2996b = calendarD;
        this.f2998d = calendarD.get(2);
        this.f2999e = calendarD.get(1);
        this.f3000f = calendarD.getMaximum(7);
        this.f3001g = calendarD.getActualMaximum(5);
        this.f2997c = o.l().format(calendarD.getTime());
        this.f3002h = calendarD.getTimeInMillis();
    }

    static i g(int i4, int i5) {
        Calendar calendarI = o.i();
        calendarI.set(1, i4);
        calendarI.set(2, i5);
        return new i(calendarI);
    }

    static i n() {
        return new i(o.g());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f2998d == iVar.f2998d && this.f2999e == iVar.f2999e;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int compareTo(i iVar) {
        return this.f2996b.compareTo(iVar.f2996b);
    }

    int h() {
        int firstDayOfWeek = this.f2996b.get(7) - this.f2996b.getFirstDayOfWeek();
        return firstDayOfWeek < 0 ? firstDayOfWeek + this.f3000f : firstDayOfWeek;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f2998d), Integer.valueOf(this.f2999e)});
    }

    long i(int i4) {
        Calendar calendarD = o.d(this.f2996b);
        calendarD.set(5, i4);
        return calendarD.getTimeInMillis();
    }

    String j() {
        return this.f2997c;
    }

    long k() {
        return this.f2996b.getTimeInMillis();
    }

    i l(int i4) {
        Calendar calendarD = o.d(this.f2996b);
        calendarD.add(2, i4);
        return new i(calendarD);
    }

    int m(i iVar) {
        if (this.f2996b instanceof GregorianCalendar) {
            return ((iVar.f2999e - this.f2999e) * 12) + (iVar.f2998d - this.f2998d);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(this.f2999e);
        parcel.writeInt(this.f2998d);
    }
}
