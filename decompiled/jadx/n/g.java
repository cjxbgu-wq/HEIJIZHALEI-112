package n;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class g implements Iterable<Intent> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<Intent> f5236b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f5237c;

    public interface a {
        Intent g();
    }

    private g(Context context) {
        this.f5237c = context;
    }

    public static g d(Context context) {
        return new g(context);
    }

    public g a(Intent intent) {
        this.f5236b.add(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g b(Activity activity) {
        Intent intentG = activity instanceof a ? ((a) activity).g() : null;
        if (intentG == null) {
            intentG = e.a(activity);
        }
        if (intentG != null) {
            ComponentName component = intentG.getComponent();
            if (component == null) {
                component = intentG.resolveActivity(this.f5237c.getPackageManager());
            }
            c(component);
            a(intentG);
        }
        return this;
    }

    public g c(ComponentName componentName) {
        int size = this.f5236b.size();
        try {
            Context context = this.f5237c;
            while (true) {
                Intent intentB = e.b(context, componentName);
                if (intentB == null) {
                    return this;
                }
                this.f5236b.add(size, intentB);
                context = this.f5237c;
                componentName = intentB.getComponent();
            }
        } catch (PackageManager.NameNotFoundException e4) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e4);
        }
    }

    public void e() {
        f(null);
    }

    public void f(Bundle bundle) {
        if (this.f5236b.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        ArrayList<Intent> arrayList = this.f5236b;
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[arrayList.size()]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (o.a.d(this.f5237c, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.f5237c.startActivity(intent);
    }

    @Override // java.lang.Iterable
    @Deprecated
    public Iterator<Intent> iterator() {
        return this.f5236b.iterator();
    }
}
