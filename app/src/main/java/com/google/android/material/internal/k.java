package com.google.android.material.internal;

import android.annotation.SuppressLint;
import android.widget.ImageButton;

@SuppressLint({"AppCompatCustomView"})
public class k extends ImageButton {

    public k(android.content.Context context) {
        this(context, null);
    }

    public k(android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public k(android.content.Context context, android.util.AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
    }


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3181b;

    public final void b(int i4, boolean z4) {
        super.setVisibility(i4);
        if (z4) {
            this.f3181b = i4;
        }
    }

    public final int getUserSetVisibility() {
        return this.f3181b;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i4) {
        b(i4, true);
    }
}
