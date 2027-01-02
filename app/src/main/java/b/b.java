package b;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.d;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class b extends Dialog implements b.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f2124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y.d.a f2125c;

    class a implements y.d.a {
        a() {
        }

        @Override // y.d.a
        public boolean f(KeyEvent keyEvent) {
            return b.this.c(keyEvent);
        }
    }

    public b(Context context, int i4) {
        super(context, b(context, i4));
        this.f2125c = new a();
        d dVarA = a();
        dVarA.C(b(context, i4));
        dVarA.q(null);
    }

    private static int b(Context context, int i4) {
        if (i4 != 0) {
            return i4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(a.a.f24y, typedValue, true);
        return typedValue.resourceId;
    }

    public d a() {
        if (this.f2124b == null) {
            this.f2124b = d.f(this, this);
        }
        return this.f2124b;
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        a().c(view, layoutParams);
    }

    boolean c(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean d(int i4) {
        return a().y(i4);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return y.d.e(this.f2125c, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // b.a
    public void e(f.b bVar) {
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i4) {
        return (T) a().g(i4);
    }

    @Override // b.a
    public f.b i(f.b.a aVar) {
        return null;
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        a().m();
    }

    @Override // b.a
    public void j(f.b bVar) {
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        a().l();
        super.onCreate(bundle);
        a().q(bundle);
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        a().w();
    }

    @Override // android.app.Dialog
    public void setContentView(int i4) {
        a().z(i4);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        a().A(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        a().B(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(int i4) {
        super.setTitle(i4);
        a().D(getContext().getString(i4));
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        a().D(charSequence);
    }
}
