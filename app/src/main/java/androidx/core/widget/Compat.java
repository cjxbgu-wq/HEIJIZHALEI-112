package androidx.core.widget;

import android.os.Build;

/** Compatibility flag kept out of the marker interface (interfaces cannot hold a static initializer). */
public final class Compat {
    public static final boolean f1401a = Build.VERSION.SDK_INT >= 27;

    private Compat() {
    }
}
