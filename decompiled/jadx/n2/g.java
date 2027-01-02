package n2;

import android.view.View;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class g implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e<?> f5342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e.a f5343c;

    g(e<?> eVar, e.a aVar) {
        this.f5342b = eVar;
        this.f5343c = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e.a aVar = this.f5343c;
        if (aVar == null) {
            return;
        }
        aVar.a(this.f5342b, view);
    }
}
