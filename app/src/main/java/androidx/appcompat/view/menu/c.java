package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class c implements j, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Context f621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    LayoutInflater f622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    e f623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ExpandedMenuView f624e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f625f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f626g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f627h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private j.a f628i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    a f629j;

    private class a extends BaseAdapter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f630b = -1;

        public a() {
            a();
        }

        void a() {
            g gVarV = c.this.f623d.v();
            if (gVarV != null) {
                ArrayList<g> arrayListZ = c.this.f623d.z();
                int size = arrayListZ.size();
                for (int i4 = 0; i4 < size; i4++) {
                    if (arrayListZ.get(i4) == gVarV) {
                        this.f630b = i4;
                        return;
                    }
                }
            }
            this.f630b = -1;
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public g getItem(int i4) {
            ArrayList<g> arrayListZ = c.this.f623d.z();
            int i5 = i4 + c.this.f625f;
            int i6 = this.f630b;
            if (i6 >= 0 && i5 >= i6) {
                i5++;
            }
            return arrayListZ.get(i5);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = c.this.f623d.z().size() - c.this.f625f;
            return this.f630b < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i4) {
            return i4;
        }

        @Override // android.widget.Adapter
        public View getView(int i4, View view, ViewGroup viewGroup) {
            if (view == null) {
                c cVar = c.this;
                view = cVar.f622c.inflate(cVar.f627h, viewGroup, false);
            }
            ((k.a) view).e(getItem(i4), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public c(int i4, int i5) {
        this.f627h = i4;
        this.f626g = i5;
    }

    public c(Context context, int i4) {
        this(i4, 0);
        this.f621b = context;
        this.f622c = LayoutInflater.from(context);
    }

    @Override // androidx.appcompat.view.menu.j
    public void a(e eVar, boolean z4) {
        j.a aVar = this.f628i;
        if (aVar != null) {
            aVar.a(eVar, z4);
        }
    }

    public ListAdapter b() {
        if (this.f629j == null) {
            this.f629j = new a();
        }
        return this.f629j;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean c() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002d  */
    /* JADX WARN: Code duplicated, block: B:15:? A[RETURN, SYNTHETIC] */
    @Override // androidx.appcompat.view.menu.j
    public void d(Context context, e eVar) {
        LayoutInflater layoutInflaterFrom;
        a aVar;
        if (this.f626g == 0) {
            if (this.f621b != null) {
                this.f621b = context;
                if (this.f622c == null) {
                    layoutInflaterFrom = LayoutInflater.from(context);
                }
            }
            this.f623d = eVar;
            aVar = this.f629j;
            if (aVar != null) {
                aVar.notifyDataSetChanged();
            }
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f626g);
        this.f621b = contextThemeWrapper;
        layoutInflaterFrom = LayoutInflater.from(contextThemeWrapper);
        this.f622c = layoutInflaterFrom;
        this.f623d = eVar;
        aVar = this.f629j;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean e(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean f(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void g(j.a aVar) {
        this.f628i = aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean h(m mVar) {
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        new f(mVar).d(null);
        j.a aVar = this.f628i;
        if (aVar == null) {
            return true;
        }
        aVar.b(mVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public void i(boolean z4) {
        a aVar = this.f629j;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    public k j(ViewGroup viewGroup) {
        if (this.f624e == null) {
            this.f624e = (ExpandedMenuView) this.f622c.inflate(a.g.f104g, viewGroup, false);
            if (this.f629j == null) {
                this.f629j = new a();
            }
            this.f624e.setAdapter((ListAdapter) this.f629j);
            this.f624e.setOnItemClickListener(this);
        }
        return this.f624e;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i4, long j4) {
        this.f623d.M(this.f629j.getItem(i4), this, 0);
    }
}
