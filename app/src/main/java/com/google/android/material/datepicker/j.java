package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class j extends BaseAdapter {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int f3003f = o.i().getMaximum(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final i f3004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final d<?> f3005c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    c f3006d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final a f3007e;

    j(i iVar, d<?> dVar, a aVar) {
        this.f3004b = iVar;
        this.f3005c = dVar;
        this.f3007e = aVar;
    }

    private void e(Context context) {
        if (this.f3006d == null) {
            this.f3006d = new c(context);
        }
    }

    int a(int i4) {
        return b() + (i4 - 1);
    }

    int b() {
        return this.f3004b.h();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i4) {
        if (i4 < this.f3004b.h() || i4 > h()) {
            return null;
        }
        return Long.valueOf(this.f3004b.i(i(i4)));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0064  */
    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public TextView getView(int i4, View view, ViewGroup viewGroup) {
        b bVar;
        e(viewGroup.getContext());
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(m0.h.f5017d, viewGroup, false);
        }
        int iB = i4 - b();
        if (iB >= 0) {
            i iVar = this.f3004b;
            if (iB >= iVar.f3001g) {
                textView.setVisibility(8);
                textView.setEnabled(false);
            } else {
                int i5 = iB + 1;
                textView.setTag(iVar);
                textView.setText(String.valueOf(i5));
                long jI = this.f3004b.i(i5);
                textView.setContentDescription(this.f3004b.f2999e == i.n().f2999e ? e.a(jI) : e.c(jI));
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
        }
        Long item = getItem(i4);
        if (item == null) {
            return textView;
        }
        if (this.f3007e.g().c(item.longValue())) {
            textView.setEnabled(true);
            Iterator<Long> it = this.f3005c.e().iterator();
            while (it.hasNext()) {
                if (o.a(item.longValue()) == o.a(it.next().longValue())) {
                    bVar = this.f3006d.f2949b;
                }
            }
            bVar = o.g().getTimeInMillis() == item.longValue() ? this.f3006d.f2950c : this.f3006d.f2948a;
        } else {
            textView.setEnabled(false);
            bVar = this.f3006d.f2954g;
        }
        bVar.d(textView);
        return textView;
    }

    boolean f(int i4) {
        return i4 % this.f3004b.f3000f == 0;
    }

    boolean g(int i4) {
        return (i4 + 1) % this.f3004b.f3000f == 0;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f3004b.f3001g + b();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i4) {
        return i4 / this.f3004b.f3000f;
    }

    int h() {
        return (this.f3004b.h() + this.f3004b.f3001g) - 1;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    int i(int i4) {
        return (i4 - this.f3004b.h()) + 1;
    }

    boolean j(int i4) {
        return i4 >= b() && i4 <= h();
    }
}
