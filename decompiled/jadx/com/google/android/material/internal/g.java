package com.google.android.material.internal;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CharSequence f3162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextPaint f3163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f3164c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3166e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f3170i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3165d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Layout.Alignment f3167f = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3168g = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3169h = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private TextUtils.TruncateAt f3171j = null;

    static class a extends Exception {
    }

    private g(CharSequence charSequence, TextPaint textPaint, int i4) {
        this.f3162a = charSequence;
        this.f3163b = textPaint;
        this.f3164c = i4;
        this.f3166e = charSequence.length();
    }

    public static g b(CharSequence charSequence, TextPaint textPaint, int i4) {
        return new g(charSequence, textPaint, i4);
    }

    public StaticLayout a() {
        if (this.f3162a == null) {
            this.f3162a = "";
        }
        int iMax = Math.max(0, this.f3164c);
        CharSequence charSequenceEllipsize = this.f3162a;
        if (this.f3168g == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f3163b, iMax, this.f3171j);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f3166e);
        this.f3166e = iMin;
        if (this.f3170i) {
            this.f3167f = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, this.f3165d, iMin, this.f3163b, iMax);
        builderObtain.setAlignment(this.f3167f);
        builderObtain.setIncludePad(this.f3169h);
        builderObtain.setTextDirection(this.f3170i ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f3171j;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f3168g);
        return builderObtain.build();
    }

    public g c(Layout.Alignment alignment) {
        this.f3167f = alignment;
        return this;
    }

    public g d(TextUtils.TruncateAt truncateAt) {
        this.f3171j = truncateAt;
        return this;
    }

    public g e(boolean z4) {
        this.f3169h = z4;
        return this;
    }

    public g f(boolean z4) {
        this.f3170i = z4;
        return this;
    }

    public g g(int i4) {
        this.f3168g = i4;
        return this;
    }
}
