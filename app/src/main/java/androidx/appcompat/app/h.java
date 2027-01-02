package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import java.util.Calendar;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static h f500d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LocationManager f502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f503c = new a();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f504a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f505b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f506c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f507d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f508e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f509f;

        a() {
        }
    }

    h(Context context, LocationManager locationManager) {
        this.f501a = context;
        this.f502b = locationManager;
    }

    static h a(Context context) {
        if (f500d == null) {
            Context applicationContext = context.getApplicationContext();
            f500d = new h(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f500d;
    }

    @SuppressLint({"MissingPermission"})
    private Location b() {
        Location locationC = o.b.b(this.f501a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? c("network") : null;
        Location locationC2 = o.b.b(this.f501a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? c("gps") : null;
        if (locationC2 == null || locationC == null) {
            return locationC2 != null ? locationC2 : locationC;
        }
        return locationC2.getTime() > locationC.getTime() ? locationC2 : locationC;
    }

    private Location c(String str) {
        try {
            if (this.f502b.isProviderEnabled(str)) {
                return this.f502b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e4) {
            Log.d("TwilightManager", "Failed to get last known location", e4);
            return null;
        }
    }

    private boolean e() {
        return this.f503c.f509f > System.currentTimeMillis();
    }

    private void f(Location location) {
        long j4;
        long j5;
        a aVar = this.f503c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        g gVarB = g.b();
        gVarB.a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        long j6 = gVarB.f497a;
        gVarB.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z4 = gVarB.f499c == 1;
        long j7 = gVarB.f498b;
        long j8 = gVarB.f497a;
        gVarB.a(86400000 + jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        long j9 = gVarB.f498b;
        if (j7 == -1 || j8 == -1) {
            j4 = 43200000 + jCurrentTimeMillis;
        } else {
            if (jCurrentTimeMillis > j8) {
                j5 = 0 + j9;
            } else {
                j5 = jCurrentTimeMillis > j7 ? 0 + j8 : 0 + j7;
            }
            j4 = j5 + 60000;
        }
        aVar.f504a = z4;
        aVar.f505b = j6;
        aVar.f506c = j7;
        aVar.f507d = j8;
        aVar.f508e = j9;
        aVar.f509f = j4;
    }

    boolean d() {
        a aVar = this.f503c;
        if (e()) {
            return aVar.f504a;
        }
        Location locationB = b();
        if (locationB != null) {
            f(locationB);
            return aVar.f504a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i4 = Calendar.getInstance().get(11);
        return i4 < 6 || i4 >= 22;
    }
}
