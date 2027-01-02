package pkg_n;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.h;
import androidx.lifecycle.o;

public class d extends Activity implements androidx.lifecycle.g, pkg_y.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private pkg_k.g<Class<Object>, Object> f5234b = new pkg_k.g<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h f5235c = new h(this);

    public androidx.lifecycle.d a() {
        return this.f5235c;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        View decorView = getWindow().getDecorView();
        if (decorView == null || !pkg_y.d.d(decorView, keyEvent)) {
            return pkg_y.d.e(this, decorView, this, keyEvent);
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        View decorView = getWindow().getDecorView();
        if (decorView == null || !pkg_y.d.d(decorView, keyEvent)) {
            return super.dispatchKeyShortcutEvent(keyEvent);
        }
        return true;
    }

    @Override // y.d.a
    public boolean f(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    @SuppressLint({"RestrictedApi"})
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        o.e(this);
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        this.f5235c.k(androidx.lifecycle.d.b.CREATED);
        super.onSaveInstanceState(bundle);
    }
}
