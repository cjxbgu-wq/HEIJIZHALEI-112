package y0;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class b {
    public static TypedValue a(Context context, int i4) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i4, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static boolean b(Context context, int i4, boolean z4) {
        TypedValue typedValueA = a(context, i4);
        if (typedValueA == null || typedValueA.type != 18) {
            return z4;
        }
        return typedValueA.data != 0;
    }

    public static int c(Context context, int i4, String str) {
        TypedValue typedValueA = a(context, i4);
        if (typedValueA != null) {
            return typedValueA.data;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i4)));
    }

    public static int d(View view, int i4) {
        return c(view.getContext(), i4, view.getClass().getCanonicalName());
    }
}
