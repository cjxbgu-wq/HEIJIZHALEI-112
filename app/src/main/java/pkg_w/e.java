package pkg_w;

import android.text.TextUtils;
import java.util.Locale;

public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Locale f6348a = new Locale("", "");

    public static int a(Locale locale) {
        return TextUtils.getLayoutDirectionFromLocale(locale);
    }
}
