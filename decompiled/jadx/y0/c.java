package y0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.appcompat.widget.w0;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class c {
    public static ColorStateList a(Context context, TypedArray typedArray, int i4) {
        int resourceId;
        ColorStateList colorStateListA;
        return (!typedArray.hasValue(i4) || (resourceId = typedArray.getResourceId(i4, 0)) == 0 || (colorStateListA = c.a.a(context, resourceId)) == null) ? typedArray.getColorStateList(i4) : colorStateListA;
    }

    public static ColorStateList b(Context context, w0 w0Var, int i4) {
        int iN;
        ColorStateList colorStateListA;
        return (!w0Var.r(i4) || (iN = w0Var.n(i4, 0)) == 0 || (colorStateListA = c.a.a(context, iN)) == null) ? w0Var.c(i4) : colorStateListA;
    }

    public static int c(Context context, TypedArray typedArray, int i4, int i5) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i4, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i4, i5);
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i5);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    public static Drawable d(Context context, TypedArray typedArray, int i4) {
        int resourceId;
        Drawable drawableB;
        return (!typedArray.hasValue(i4) || (resourceId = typedArray.getResourceId(i4, 0)) == 0 || (drawableB = c.a.b(context, resourceId)) == null) ? typedArray.getDrawable(i4) : drawableB;
    }

    static int e(TypedArray typedArray, int i4, int i5) {
        return typedArray.hasValue(i4) ? i4 : i5;
    }

    public static d f(Context context, TypedArray typedArray, int i4) {
        int resourceId;
        if (!typedArray.hasValue(i4) || (resourceId = typedArray.getResourceId(i4, 0)) == 0) {
            return null;
        }
        return new d(context, resourceId);
    }
}
