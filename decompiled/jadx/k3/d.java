package k3;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public enum d {
    NANOSECONDS(TimeUnit.NANOSECONDS),
    MICROSECONDS(TimeUnit.MICROSECONDS),
    MILLISECONDS(TimeUnit.MILLISECONDS),
    SECONDS(TimeUnit.SECONDS),
    MINUTES(TimeUnit.MINUTES),
    HOURS(TimeUnit.HOURS),
    DAYS(TimeUnit.DAYS);


    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ y2.a f4463k = y2.b.a(a());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TimeUnit f4464b;

    d(TimeUnit timeUnit) {
        this.f4464b = timeUnit;
    }

    public final TimeUnit b() {
        return this.f4464b;
    }
}
