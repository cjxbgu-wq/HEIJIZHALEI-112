package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class a0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final RectF f917k = new RectF();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static ConcurrentHashMap<String, Method> f918l = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static ConcurrentHashMap<String, Field> f919m = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f920a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f921b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f922c = -1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f923d = -1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f924e = -1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f925f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f926g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TextPaint f927h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final TextView f928i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Context f929j;

    a0(TextView textView) {
        this.f928i = textView;
        this.f929j = textView.getContext();
    }

    private void A(float f4, float f5, float f6) {
        if (f4 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f4 + "px) is less or equal to (0px)");
        }
        if (f5 <= f4) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f5 + "px) is less or equal to minimum auto-size text size (" + f4 + "px)");
        }
        if (f6 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f6 + "px) is less or equal to (0px)");
        }
        this.f920a = 1;
        this.f923d = f4;
        this.f924e = f5;
        this.f922c = f6;
        this.f926g = false;
    }

    private int[] b(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        for (int i4 : iArr) {
            if (i4 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i4)) < 0) {
                arrayList.add(Integer.valueOf(i4));
            }
        }
        if (length == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i5 = 0; i5 < size; i5++) {
            iArr2[i5] = ((Integer) arrayList.get(i5)).intValue();
        }
        return iArr2;
    }

    private void c() {
        this.f920a = 0;
        this.f923d = -1.0f;
        this.f924e = -1.0f;
        this.f922c = -1.0f;
        this.f925f = new int[0];
        this.f921b = false;
    }

    private StaticLayout e(CharSequence charSequence, Layout.Alignment alignment, int i4, int i5) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), this.f927h, i4);
        StaticLayout.Builder hyphenationFrequency = builderObtain.setAlignment(alignment).setLineSpacing(this.f928i.getLineSpacingExtra(), this.f928i.getLineSpacingMultiplier()).setIncludePad(this.f928i.getIncludeFontPadding()).setBreakStrategy(this.f928i.getBreakStrategy()).setHyphenationFrequency(this.f928i.getHyphenationFrequency());
        if (i5 == -1) {
            i5 = Integer.MAX_VALUE;
        }
        hyphenationFrequency.setMaxLines(i5);
        try {
            builderObtain.setTextDirection(Build.VERSION.SDK_INT >= 29 ? this.f928i.getTextDirectionHeuristic() : (TextDirectionHeuristic) n(this.f928i, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        } catch (ClassCastException unused) {
            Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
        }
        return builderObtain.build();
    }

    private int f(RectF rectF) {
        int length = this.f925f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i4 = 0;
        int i5 = 1;
        int i6 = length - 1;
        while (true) {
            int i7 = i5;
            int i8 = i4;
            i4 = i7;
            while (i4 <= i6) {
                int i9 = (i4 + i6) / 2;
                if (y(this.f925f[i9], rectF)) {
                    i5 = i9 + 1;
                } else {
                    i8 = i9 - 1;
                    i6 = i8;
                }
            }
            return this.f925f[i8];
        }
    }

    private static Method l(String str) {
        try {
            Method declaredMethod = f918l.get(str);
            if (declaredMethod == null && (declaredMethod = TextView.class.getDeclaredMethod(str, new Class[0])) != null) {
                declaredMethod.setAccessible(true);
                f918l.put(str, declaredMethod);
            }
            return declaredMethod;
        } catch (Exception e4) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e4);
            return null;
        }
    }

    private static <T> T n(Object obj, String str, T t4) {
        try {
            return (T) l(str).invoke(obj, new Object[0]);
        } catch (Exception e4) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e4);
            return t4;
        }
    }

    private void t(float f4) {
        if (f4 != this.f928i.getPaint().getTextSize()) {
            this.f928i.getPaint().setTextSize(f4);
            boolean zIsInLayout = this.f928i.isInLayout();
            if (this.f928i.getLayout() != null) {
                this.f921b = false;
                try {
                    Method methodL = l("nullLayouts");
                    if (methodL != null) {
                        methodL.invoke(this.f928i, new Object[0]);
                    }
                } catch (Exception e4) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e4);
                }
                if (zIsInLayout) {
                    this.f928i.forceLayout();
                } else {
                    this.f928i.requestLayout();
                }
                this.f928i.invalidate();
            }
        }
    }

    private boolean v() {
        if (z() && this.f920a == 1) {
            if (!this.f926g || this.f925f.length == 0) {
                int iFloor = ((int) Math.floor((this.f924e - this.f923d) / this.f922c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i4 = 0; i4 < iFloor; i4++) {
                    iArr[i4] = Math.round(this.f923d + (i4 * this.f922c));
                }
                this.f925f = b(iArr);
            }
            this.f921b = true;
        } else {
            this.f921b = false;
        }
        return this.f921b;
    }

    private void w(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i4 = 0; i4 < length; i4++) {
                iArr[i4] = typedArray.getDimensionPixelSize(i4, -1);
            }
            this.f925f = b(iArr);
            x();
        }
    }

    private boolean x() {
        int[] iArr = this.f925f;
        int length = iArr.length;
        boolean z4 = length > 0;
        this.f926g = z4;
        if (z4) {
            this.f920a = 1;
            this.f923d = iArr[0];
            this.f924e = iArr[length - 1];
            this.f922c = -1.0f;
        }
        return z4;
    }

    private boolean y(int i4, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f928i.getText();
        TransformationMethod transformationMethod = this.f928i.getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.f928i)) != null) {
            text = transformation;
        }
        int maxLines = this.f928i.getMaxLines();
        m(i4);
        StaticLayout staticLayoutD = d(text, (Layout.Alignment) n(this.f928i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines);
        return (maxLines == -1 || (staticLayoutD.getLineCount() <= maxLines && staticLayoutD.getLineEnd(staticLayoutD.getLineCount() - 1) == text.length())) && ((float) staticLayoutD.getHeight()) <= rectF.bottom;
    }

    private boolean z() {
        return !(this.f928i instanceof k);
    }

    void a() {
        if (o()) {
            if (this.f921b) {
                if (this.f928i.getMeasuredHeight() <= 0 || this.f928i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = Build.VERSION.SDK_INT >= 29 ? this.f928i.isHorizontallyScrollable() : ((Boolean) n(this.f928i, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue() ? 1048576 : (this.f928i.getMeasuredWidth() - this.f928i.getTotalPaddingLeft()) - this.f928i.getTotalPaddingRight();
                int height = (this.f928i.getHeight() - this.f928i.getCompoundPaddingBottom()) - this.f928i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f917k;
                synchronized (rectF) {
                    rectF.setEmpty();
                    rectF.right = measuredWidth;
                    rectF.bottom = height;
                    float f4 = f(rectF);
                    if (f4 != this.f928i.getTextSize()) {
                        u(0, f4);
                    }
                }
            }
            this.f921b = true;
        }
    }

    StaticLayout d(CharSequence charSequence, Layout.Alignment alignment, int i4, int i5) {
        return e(charSequence, alignment, i4, i5);
    }

    int g() {
        return Math.round(this.f924e);
    }

    int h() {
        return Math.round(this.f923d);
    }

    int i() {
        return Math.round(this.f922c);
    }

    int[] j() {
        return this.f925f;
    }

    int k() {
        return this.f920a;
    }

    void m(int i4) {
        TextPaint textPaint = this.f927h;
        if (textPaint == null) {
            this.f927h = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f927h.set(this.f928i.getPaint());
        this.f927h.setTextSize(i4);
    }

    boolean o() {
        return z() && this.f920a != 0;
    }

    void p(AttributeSet attributeSet, int i4) {
        int resourceId;
        TypedArray typedArrayObtainStyledAttributes = this.f929j.obtainStyledAttributes(attributeSet, a.j.f174i0, i4, 0);
        int i5 = a.j.f199n0;
        if (typedArrayObtainStyledAttributes.hasValue(i5)) {
            this.f920a = typedArrayObtainStyledAttributes.getInt(i5, 0);
        }
        int i6 = a.j.f194m0;
        float dimension = typedArrayObtainStyledAttributes.hasValue(i6) ? typedArrayObtainStyledAttributes.getDimension(i6, -1.0f) : -1.0f;
        int i7 = a.j.f184k0;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(i7) ? typedArrayObtainStyledAttributes.getDimension(i7, -1.0f) : -1.0f;
        int i8 = a.j.f179j0;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(i8) ? typedArrayObtainStyledAttributes.getDimension(i8, -1.0f) : -1.0f;
        int i9 = a.j.f189l0;
        if (typedArrayObtainStyledAttributes.hasValue(i9) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(i9, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            w(typedArrayObtainTypedArray);
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!z()) {
            this.f920a = 0;
            return;
        }
        if (this.f920a == 1) {
            if (!this.f926g) {
                DisplayMetrics displayMetrics = this.f929j.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                A(dimension2, dimension3, dimension);
            }
            v();
        }
    }

    void q(int i4, int i5, int i6, int i7) {
        if (z()) {
            DisplayMetrics displayMetrics = this.f929j.getResources().getDisplayMetrics();
            A(TypedValue.applyDimension(i7, i4, displayMetrics), TypedValue.applyDimension(i7, i5, displayMetrics), TypedValue.applyDimension(i7, i6, displayMetrics));
            if (v()) {
                a();
            }
        }
    }

    void r(int[] iArr, int i4) {
        if (z()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i4 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f929j.getResources().getDisplayMetrics();
                    for (int i5 = 0; i5 < length; i5++) {
                        iArrCopyOf[i5] = Math.round(TypedValue.applyDimension(i4, iArr[i5], displayMetrics));
                    }
                }
                this.f925f = b(iArrCopyOf);
                if (!x()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f926g = false;
            }
            if (v()) {
                a();
            }
        }
    }

    void s(int i4) {
        if (z()) {
            if (i4 == 0) {
                c();
                return;
            }
            if (i4 != 1) {
                throw new IllegalArgumentException("Unknown auto-size text type: " + i4);
            }
            DisplayMetrics displayMetrics = this.f929j.getResources().getDisplayMetrics();
            A(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (v()) {
                a();
            }
        }
    }

    void u(int i4, float f4) {
        Context context = this.f929j;
        t(TypedValue.applyDimension(i4, f4, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }
}
