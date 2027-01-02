package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class ContentFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TypedValue f804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TypedValue f805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TypedValue f806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TypedValue f807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TypedValue f808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TypedValue f809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Rect f810h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f811i;

    public interface a {
        void a();

        void onDetachedFromWindow();
    }

    public ContentFrameLayout(Context context) {
        this(context, null);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f810h = new Rect();
    }

    public void a(Rect rect) {
        fitSystemWindows(rect);
    }

    public void b(int i4, int i5, int i6, int i7) {
        this.f810h.set(i4, i5, i6, i7);
        if (y.p.H(this)) {
            requestLayout();
        }
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f808f == null) {
            this.f808f = new TypedValue();
        }
        return this.f808f;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f809g == null) {
            this.f809g = new TypedValue();
        }
        return this.f809g;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f806d == null) {
            this.f806d = new TypedValue();
        }
        return this.f806d;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f807e == null) {
            this.f807e = new TypedValue();
        }
        return this.f807e;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f804b == null) {
            this.f804b = new TypedValue();
        }
        return this.f804b;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f805c == null) {
            this.f805c = new TypedValue();
        }
        return this.f805c;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        a aVar = this.f811i;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a aVar = this.f811i;
        if (aVar != null) {
            aVar.onDetachedFromWindow();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0052  */
    /* JADX WARN: Code duplicated, block: B:22:0x006a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0096  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f3  */
    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i4, int i5) {
        boolean z4;
        int i6;
        int i7;
        float fraction;
        int i8;
        int i9;
        float fraction2;
        int i10;
        int i11;
        float fraction3;
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        boolean z5 = true;
        boolean z6 = displayMetrics.widthPixels < displayMetrics.heightPixels;
        int mode = View.MeasureSpec.getMode(i4);
        int mode2 = View.MeasureSpec.getMode(i5);
        if (mode != Integer.MIN_VALUE) {
            z4 = false;
        } else {
            TypedValue typedValue = z6 ? this.f807e : this.f806d;
            if (typedValue == null || (i10 = typedValue.type) == 0) {
                z4 = false;
            } else {
                if (i10 == 5) {
                    fraction3 = typedValue.getDimension(displayMetrics);
                } else {
                    if (i10 == 6) {
                        int i12 = displayMetrics.widthPixels;
                        fraction3 = typedValue.getFraction(i12, i12);
                    } else {
                        i11 = 0;
                    }
                    if (i11 > 0) {
                        Rect rect = this.f810h;
                        i4 = View.MeasureSpec.makeMeasureSpec(Math.min(i11 - (rect.left + rect.right), View.MeasureSpec.getSize(i4)), 1073741824);
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
                i11 = (int) fraction3;
                if (i11 > 0) {
                    Rect rect2 = this.f810h;
                    i4 = View.MeasureSpec.makeMeasureSpec(Math.min(i11 - (rect2.left + rect2.right), View.MeasureSpec.getSize(i4)), 1073741824);
                    z4 = true;
                } else {
                    z4 = false;
                }
            }
        }
        if (mode2 == Integer.MIN_VALUE) {
            TypedValue typedValue2 = z6 ? this.f808f : this.f809g;
            if (typedValue2 != null && (i8 = typedValue2.type) != 0) {
                if (i8 == 5) {
                    fraction2 = typedValue2.getDimension(displayMetrics);
                } else {
                    if (i8 == 6) {
                        int i13 = displayMetrics.heightPixels;
                        fraction2 = typedValue2.getFraction(i13, i13);
                    } else {
                        i9 = 0;
                    }
                    if (i9 > 0) {
                        Rect rect3 = this.f810h;
                        i5 = View.MeasureSpec.makeMeasureSpec(Math.min(i9 - (rect3.top + rect3.bottom), View.MeasureSpec.getSize(i5)), 1073741824);
                    }
                }
                i9 = (int) fraction2;
                if (i9 > 0) {
                    Rect rect4 = this.f810h;
                    i5 = View.MeasureSpec.makeMeasureSpec(Math.min(i9 - (rect4.top + rect4.bottom), View.MeasureSpec.getSize(i5)), 1073741824);
                }
            }
        }
        super.onMeasure(i4, i5);
        int measuredWidth = getMeasuredWidth();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        if (z4 || mode != Integer.MIN_VALUE) {
            z5 = false;
        } else {
            TypedValue typedValue3 = z6 ? this.f805c : this.f804b;
            if (typedValue3 == null || (i6 = typedValue3.type) == 0) {
                z5 = false;
            } else {
                if (i6 == 5) {
                    fraction = typedValue3.getDimension(displayMetrics);
                } else {
                    if (i6 == 6) {
                        int i14 = displayMetrics.widthPixels;
                        fraction = typedValue3.getFraction(i14, i14);
                    } else {
                        i7 = 0;
                    }
                    if (i7 > 0) {
                        Rect rect5 = this.f810h;
                        i7 -= rect5.left + rect5.right;
                    }
                    if (measuredWidth < i7) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
                    } else {
                        z5 = false;
                    }
                }
                i7 = (int) fraction;
                if (i7 > 0) {
                    Rect rect6 = this.f810h;
                    i7 -= rect6.left + rect6.right;
                }
                if (measuredWidth < i7) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
                } else {
                    z5 = false;
                }
            }
        }
        if (z5) {
            super.onMeasure(iMakeMeasureSpec, i5);
        }
    }

    public void setAttachListener(a aVar) {
        this.f811i = aVar;
    }
}
