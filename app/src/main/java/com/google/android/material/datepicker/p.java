package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class p extends RecyclerView.g<b> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g<?> f3017c;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f3018b;

        a(int i4) {
            this.f3018b = i4;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            p.this.f3017c.E1(p.this.f3017c.x1().f(i.g(this.f3018b, p.this.f3017c.z1().f2998d)));
            p.this.f3017c.F1(g.k.DAY);
        }
    }

    public static class b extends RecyclerView.d0 {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final TextView f3020t;

        b(TextView textView) {
            super(textView);
            this.f3020t = textView;
        }
    }

    p(g<?> gVar) {
        this.f3017c = gVar;
    }

    private View.OnClickListener v(int i4) {
        return new a(i4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int c() {
        return this.f3017c.x1().l();
    }

    int w(int i4) {
        return i4 - this.f3017c.x1().k().f2999e;
    }

    int x(int i4) {
        return this.f3017c.x1().k().f2999e + i4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void j(b bVar, int i4) {
        int iX = x(i4);
        String string = bVar.f3020t.getContext().getString(m0.i.f5031i);
        bVar.f3020t.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(iX)));
        bVar.f3020t.setContentDescription(String.format(string, Integer.valueOf(iX)));
        c cVarY1 = this.f3017c.y1();
        Calendar calendarG = o.g();
        com.google.android.material.datepicker.b bVar2 = calendarG.get(1) == iX ? cVarY1.f2953f : cVarY1.f2951d;
        Iterator<Long> it = this.f3017c.A1().e().iterator();
        while (it.hasNext()) {
            calendarG.setTimeInMillis(it.next().longValue());
            if (calendarG.get(1) == iX) {
                bVar2 = cVarY1.f2952e;
            }
        }
        bVar2.d(bVar.f3020t);
        bVar.f3020t.setOnClickListener(v(iX));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public b l(ViewGroup viewGroup, int i4) {
        return new b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(m0.h.f5022i, viewGroup, false));
    }
}
