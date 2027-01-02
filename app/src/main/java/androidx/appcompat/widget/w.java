package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;

public class w extends Spinner {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int[] f1189j = {R.attr.spinnerMode};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.appcompat.widget.e f1190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f1191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private h0 f1192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SpinnerAdapter f1193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f1194f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private g f1195g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f1196h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Rect f1197i;

    class a extends h0 {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ e f1198k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(View view, e eVar) {
            super(view);
            this.f1198k = eVar;
        }

        @Override // androidx.appcompat.widget.h0
        public pkg_g.e b() {
            return this.f1198k;
        }

        @Override // androidx.appcompat.widget.h0
        @SuppressLint({"SyntheticAccessor"})
        public boolean c() {
            if (w.this.getInternalPopup().b()) {
                return true;
            }
            w.this.b();
            return true;
        }
    }

    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!w.this.getInternalPopup().b()) {
                w.this.b();
            }
            ViewTreeObserver viewTreeObserver = w.this.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
        }
    }

    class c implements g, DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        androidx.appcompat.app.b f1201b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ListAdapter f1202c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f1203d;

        c() {
        }

        @Override // androidx.appcompat.widget.w.g
        public boolean b() {
            androidx.appcompat.app.b bVar = this.f1201b;
            if (bVar != null) {
                return bVar.isShowing();
            }
            return false;
        }

        @Override // androidx.appcompat.widget.w.g
        public void c(Drawable drawable) {
            Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.w.g
        public void d(int i4) {
            Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.w.g
        public void dismiss() {
            androidx.appcompat.app.b bVar = this.f1201b;
            if (bVar != null) {
                bVar.dismiss();
                this.f1201b = null;
            }
        }

        @Override // androidx.appcompat.widget.w.g
        public int e() {
            return 0;
        }

        @Override // androidx.appcompat.widget.w.g
        public void f(int i4, int i5) {
            if (this.f1202c == null) {
                return;
            }
            androidx.appcompat.app.b.a aVar = new androidx.appcompat.app.b.a(w.this.getPopupContext());
            CharSequence charSequence = this.f1203d;
            if (charSequence != null) {
                aVar.n(charSequence);
            }
            androidx.appcompat.app.b bVarA = aVar.l(this.f1202c, w.this.getSelectedItemPosition(), this).a();
            this.f1201b = bVarA;
            ListView listViewG = bVarA.g();
            listViewG.setTextDirection(i4);
            listViewG.setTextAlignment(i5);
            this.f1201b.show();
        }

        @Override // androidx.appcompat.widget.w.g
        public int g() {
            return 0;
        }

        @Override // androidx.appcompat.widget.w.g
        public Drawable i() {
            return null;
        }

        @Override // androidx.appcompat.widget.w.g
        public CharSequence j() {
            return this.f1203d;
        }

        @Override // androidx.appcompat.widget.w.g
        public void l(CharSequence charSequence) {
            this.f1203d = charSequence;
        }

        @Override // androidx.appcompat.widget.w.g
        public void m(int i4) {
            Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.w.g
        public void n(ListAdapter listAdapter) {
            this.f1202c = listAdapter;
        }

        @Override // androidx.appcompat.widget.w.g
        public void o(int i4) {
            Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i4) {
            w.this.setSelection(i4);
            if (w.this.getOnItemClickListener() != null) {
                w.this.performItemClick(null, i4, this.f1202c.getItemId(i4));
            }
            dismiss();
        }
    }

    private static class d implements ListAdapter, SpinnerAdapter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SpinnerAdapter f1205b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ListAdapter f1206c;

        public d(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.f1205b = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f1206c = (ListAdapter) spinnerAdapter;
            }
            if (theme != null) {
                if (spinnerAdapter instanceof ThemedSpinnerAdapter) {
                    ThemedSpinnerAdapter themedSpinnerAdapter = (ThemedSpinnerAdapter) spinnerAdapter;
                    if (themedSpinnerAdapter.getDropDownViewTheme() != theme) {
                        themedSpinnerAdapter.setDropDownViewTheme(theme);
                        return;
                    }
                    return;
                }
                if (spinnerAdapter instanceof s0) {
                    s0 s0Var = (s0) spinnerAdapter;
                    if (s0Var.getDropDownViewTheme() == null) {
                        s0Var.setDropDownViewTheme(theme);
                    }
                }
            }
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f1206c;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.f1205b;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public View getDropDownView(int i4, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f1205b;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i4, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i4) {
            SpinnerAdapter spinnerAdapter = this.f1205b;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i4);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i4) {
            SpinnerAdapter spinnerAdapter = this.f1205b;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i4);
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int i4) {
            return 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i4, View view, ViewGroup viewGroup) {
            return getDropDownView(i4, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f1205b;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i4) {
            ListAdapter listAdapter = this.f1206c;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i4);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f1205b;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f1205b;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    class e extends j0 implements g {
        private CharSequence K;
        ListAdapter L;
        private final Rect M;
        private int N;

        class a implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ w f1207b;

            a(w wVar) {
                this.f1207b = wVar;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i4, long j4) {
                w.this.setSelection(i4);
                if (w.this.getOnItemClickListener() != null) {
                    e eVar = e.this;
                    w.this.performItemClick(view, i4, eVar.L.getItemId(i4));
                }
                e.this.dismiss();
            }
        }

        class b implements ViewTreeObserver.OnGlobalLayoutListener {
            b() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                e eVar = e.this;
                if (!eVar.T(w.this)) {
                    e.this.dismiss();
                } else {
                    e.this.R();
                    e.super.show();
                }
            }
        }

        class c implements PopupWindow.OnDismissListener {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f1210b;

            c(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.f1210b = onGlobalLayoutListener;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                ViewTreeObserver viewTreeObserver = w.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.f1210b);
                }
            }
        }

        public e(Context context, AttributeSet attributeSet, int i4) {
            super(context, attributeSet, i4);
            this.M = new Rect();
            C(w.this);
            I(true);
            N(0);
            K(new a(w.this));
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0095  */
        /* JADX WARN: Code duplicated, block: B:24:0x00a4  */
        void R() {
            int iMax;
            int iS;
            Drawable drawableI = i();
            int i4 = 0;
            if (drawableI != null) {
                drawableI.getPadding(w.this.f1197i);
                i4 = c1.b(w.this) ? w.this.f1197i.right : -w.this.f1197i.left;
            } else {
                Rect rect = w.this.f1197i;
                rect.right = 0;
                rect.left = 0;
            }
            int paddingLeft = w.this.getPaddingLeft();
            int paddingRight = w.this.getPaddingRight();
            int width = w.this.getWidth();
            w wVar = w.this;
            int i5 = wVar.f1196h;
            if (i5 != -2) {
                if (i5 == -1) {
                    iMax = (width - paddingLeft) - paddingRight;
                } else {
                    E(i5);
                }
                if (c1.b(w.this)) {
                    iS = i4 + (((width - paddingRight) - y()) - S());
                } else {
                    iS = i4 + paddingLeft + S();
                }
                d(iS);
            }
            int iA = wVar.a((SpinnerAdapter) this.L, i());
            int i6 = w.this.getContext().getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = w.this.f1197i;
            int i7 = (i6 - rect2.left) - rect2.right;
            if (iA > i7) {
                iA = i7;
            }
            iMax = Math.max(iA, (width - paddingLeft) - paddingRight);
            E(iMax);
            if (c1.b(w.this)) {
                iS = i4 + (((width - paddingRight) - y()) - S());
            } else {
                iS = i4 + paddingLeft + S();
            }
            d(iS);
        }

        public int S() {
            return this.N;
        }

        boolean T(View view) {
            return pkg_y.p.G(view) && view.getGlobalVisibleRect(this.M);
        }

        @Override // androidx.appcompat.widget.w.g
        public void f(int i4, int i5) {
            ViewTreeObserver viewTreeObserver;
            boolean zB = b();
            R();
            H(2);
            super.show();
            ListView listViewK = k();
            listViewK.setChoiceMode(1);
            listViewK.setTextDirection(i4);
            listViewK.setTextAlignment(i5);
            O(w.this.getSelectedItemPosition());
            if (zB || (viewTreeObserver = w.this.getViewTreeObserver()) == null) {
                return;
            }
            b bVar = new b();
            viewTreeObserver.addOnGlobalLayoutListener(bVar);
            J(new c(bVar));
        }

        @Override // androidx.appcompat.widget.w.g
        public CharSequence j() {
            return this.K;
        }

        @Override // androidx.appcompat.widget.w.g
        public void l(CharSequence charSequence) {
            this.K = charSequence;
        }

        @Override // androidx.appcompat.widget.j0, androidx.appcompat.widget.w.g
        public void n(ListAdapter listAdapter) {
            super.n(listAdapter);
            this.L = listAdapter;
        }

        @Override // androidx.appcompat.widget.w.g
        public void o(int i4) {
            this.N = i4;
        }
    }

    static class f extends View.BaseSavedState {
        public static final Parcelable.Creator<f> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f1212b;

        static class a implements Parcelable.Creator<f> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public f createFromParcel(Parcel parcel) {
                return new f(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public f[] newArray(int i4) {
                return new f[i4];
            }
        }

        f(Parcel parcel) {
            super(parcel);
            this.f1212b = parcel.readByte() != 0;
        }

        f(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i4) {
            super.writeToParcel(parcel, i4);
            parcel.writeByte(this.f1212b ? (byte) 1 : (byte) 0);
        }
    }

    interface g {
        boolean b();

        void c(Drawable drawable);

        void d(int i4);

        void dismiss();

        int e();

        void f(int i4, int i5);

        int g();

        Drawable i();

        CharSequence j();

        void l(CharSequence charSequence);

        void m(int i4);

        void n(ListAdapter listAdapter);

        void o(int i4);
    }

    public w(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, pkg_a.a.J);
    }

    public w(Context context, AttributeSet attributeSet, int i4) {
        this(context, attributeSet, i4, -1);
    }

    public w(Context context, AttributeSet attributeSet, int i4, int i5) {
        this(context, attributeSet, i4, i5, null);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0046 A[Catch: Exception -> 0x0050, all -> 0x0068, TRY_LEAVE, TryCatch #0 {Exception -> 0x0050, blocks: (B:13:0x0040, B:15:0x0046), top: B:45:0x0040 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x006c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0078  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:48:0x003a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public w(Context context, AttributeSet attributeSet, int i4, int i5, Resources.Theme theme) throws Throwable {
        pkg_f.d dVar;
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] charSequenceArrQ;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, i4);
        this.f1197i = new Rect();
        w0 w0VarU = w0.u(context, attributeSet, pkg_a.j.A2, i4, 0);
        this.f1190b = new androidx.appcompat.widget.e(this);
        if (theme == null) {
            int iN = w0VarU.n(pkg_a.j.F2, 0);
            if (iN != 0) {
                dVar = new pkg_f.d(context, iN);
            } else {
                this.f1191c = context;
            }
            TypedArray typedArray = null;
            if (i5 == -1) {
                try {
                    typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f1189j, i4, 0);
                    try {
                        try {
                            if (typedArrayObtainStyledAttributes.hasValue(0)) {
                                i5 = typedArrayObtainStyledAttributes.getInt(0, 0);
                            }
                        } catch (Exception e4) {
                            e = e4;
                            Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);
                            if (typedArrayObtainStyledAttributes != null) {
                            }
                            if (i5 == 0) {
                                c cVar = new c();
                                this.f1195g = cVar;
                                cVar.l(w0VarU.o(pkg_a.j.D2));
                            } else if (i5 == 1) {
                                e eVar = new e(this.f1191c, attributeSet, i4);
                                w0 w0VarU2 = w0.u(this.f1191c, attributeSet, pkg_a.j.A2, i4, 0);
                                this.f1196h = w0VarU2.m(pkg_a.j.E2, -2);
                                eVar.c(w0VarU2.g(pkg_a.j.C2));
                                eVar.l(w0VarU.o(pkg_a.j.D2));
                                w0VarU2.v();
                                this.f1195g = eVar;
                                this.f1192d = new a(this, eVar);
                            }
                            charSequenceArrQ = w0VarU.q(pkg_a.j.B2);
                            if (charSequenceArrQ != null) {
                                ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, charSequenceArrQ);
                                arrayAdapter.setDropDownViewResource(pkg_a.g.f117t);
                                setAdapter((SpinnerAdapter) arrayAdapter);
                            }
                            w0VarU.v();
                            this.f1194f = true;
                            spinnerAdapter = this.f1193e;
                            if (spinnerAdapter != null) {
                                setAdapter(spinnerAdapter);
                                this.f1193e = null;
                            }
                            this.f1190b.e(attributeSet, i4);
                        }
                    } catch (Throwable th) {
                        th = th;
                        typedArray = typedArrayObtainStyledAttributes;
                        if (typedArray != null) {
                            typedArray.recycle();
                        }
                        throw th;
                    }
                } catch (Exception e5) {
                    e = e5;
                    typedArrayObtainStyledAttributes = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (typedArray != null) {
                        typedArray.recycle();
                    }
                    throw th;
                }
                typedArrayObtainStyledAttributes.recycle();
            }
            if (i5 == 0) {
                c cVar2 = new c();
                this.f1195g = cVar2;
                cVar2.l(w0VarU.o(pkg_a.j.D2));
            } else if (i5 == 1) {
                e eVar2 = new e(this.f1191c, attributeSet, i4);
                w0 w0VarU3 = w0.u(this.f1191c, attributeSet, pkg_a.j.A2, i4, 0);
                this.f1196h = w0VarU3.m(pkg_a.j.E2, -2);
                eVar2.c(w0VarU3.g(pkg_a.j.C2));
                eVar2.l(w0VarU.o(pkg_a.j.D2));
                w0VarU3.v();
                this.f1195g = eVar2;
                this.f1192d = new a(this, eVar2);
            }
            charSequenceArrQ = w0VarU.q(pkg_a.j.B2);
            if (charSequenceArrQ != null) {
                ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, charSequenceArrQ);
                arrayAdapter2.setDropDownViewResource(pkg_a.g.f117t);
                setAdapter((SpinnerAdapter) arrayAdapter2);
            }
            w0VarU.v();
            this.f1194f = true;
            spinnerAdapter = this.f1193e;
            if (spinnerAdapter != null) {
                setAdapter(spinnerAdapter);
                this.f1193e = null;
            }
            this.f1190b.e(attributeSet, i4);
        }
        dVar = new pkg_f.d(context, theme);
        this.f1191c = dVar;
        TypedArray typedArray2 = null;
        if (i5 == -1) {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f1189j, i4, 0);
            if (typedArrayObtainStyledAttributes.hasValue(0)) {
                i5 = typedArrayObtainStyledAttributes.getInt(0, 0);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (i5 == 0) {
            c cVar3 = new c();
            this.f1195g = cVar3;
            cVar3.l(w0VarU.o(pkg_a.j.D2));
        } else if (i5 == 1) {
            e eVar3 = new e(this.f1191c, attributeSet, i4);
            w0 w0VarU4 = w0.u(this.f1191c, attributeSet, pkg_a.j.A2, i4, 0);
            this.f1196h = w0VarU4.m(pkg_a.j.E2, -2);
            eVar3.c(w0VarU4.g(pkg_a.j.C2));
            eVar3.l(w0VarU.o(pkg_a.j.D2));
            w0VarU4.v();
            this.f1195g = eVar3;
            this.f1192d = new a(this, eVar3);
        }
        charSequenceArrQ = w0VarU.q(pkg_a.j.B2);
        if (charSequenceArrQ != null) {
            ArrayAdapter arrayAdapter3 = new ArrayAdapter(context, R.layout.simple_spinner_item, charSequenceArrQ);
            arrayAdapter3.setDropDownViewResource(pkg_a.g.f117t);
            setAdapter((SpinnerAdapter) arrayAdapter3);
        }
        w0VarU.v();
        this.f1194f = true;
        spinnerAdapter = this.f1193e;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.f1193e = null;
        }
        this.f1190b.e(attributeSet, i4);
    }

    int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i4 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i4) {
                view = null;
                i4 = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        drawable.getPadding(this.f1197i);
        Rect rect = this.f1197i;
        return iMax2 + rect.left + rect.right;
    }

    void b() {
        this.f1195g.f(getTextDirection(), getTextAlignment());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        androidx.appcompat.widget.e eVar = this.f1190b;
        if (eVar != null) {
            eVar.b();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        g gVar = this.f1195g;
        return gVar != null ? gVar.e() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        g gVar = this.f1195g;
        return gVar != null ? gVar.g() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f1195g != null ? this.f1196h : super.getDropDownWidth();
    }

    final g getInternalPopup() {
        return this.f1195g;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        g gVar = this.f1195g;
        return gVar != null ? gVar.i() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f1191c;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        g gVar = this.f1195g;
        return gVar != null ? gVar.j() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        androidx.appcompat.widget.e eVar = this.f1190b;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        androidx.appcompat.widget.e eVar = this.f1190b;
        if (eVar != null) {
            return eVar.d();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g gVar = this.f1195g;
        if (gVar == null || !gVar.b()) {
            return;
        }
        this.f1195g.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    protected void onMeasure(int i4, int i5) {
        super.onMeasure(i4, i5);
        if (this.f1195g == null || View.MeasureSpec.getMode(i4) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i4)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        f fVar = (f) parcelable;
        super.onRestoreInstanceState(fVar.getSuperState());
        if (!fVar.f1212b || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new b());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        f fVar = new f(super.onSaveInstanceState());
        g gVar = this.f1195g;
        fVar.f1212b = gVar != null && gVar.b();
        return fVar;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        h0 h0Var = this.f1192d;
        if (h0Var == null || !h0Var.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        g gVar = this.f1195g;
        if (gVar == null) {
            return super.performClick();
        }
        if (gVar.b()) {
            return true;
        }
        b();
        return true;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f1194f) {
            this.f1193e = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.f1195g != null) {
            Context context = this.f1191c;
            if (context == null) {
                context = getContext();
            }
            this.f1195g.n(new d(spinnerAdapter, context.getTheme()));
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        androidx.appcompat.widget.e eVar = this.f1190b;
        if (eVar != null) {
            eVar.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i4) {
        super.setBackgroundResource(i4);
        androidx.appcompat.widget.e eVar = this.f1190b;
        if (eVar != null) {
            eVar.g(i4);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i4) {
        g gVar = this.f1195g;
        if (gVar == null) {
            super.setDropDownHorizontalOffset(i4);
        } else {
            gVar.o(i4);
            this.f1195g.d(i4);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i4) {
        g gVar = this.f1195g;
        if (gVar != null) {
            gVar.m(i4);
        } else {
            super.setDropDownVerticalOffset(i4);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i4) {
        if (this.f1195g != null) {
            this.f1196h = i4;
        } else {
            super.setDropDownWidth(i4);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        g gVar = this.f1195g;
        if (gVar != null) {
            gVar.c(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i4) {
        setPopupBackgroundDrawable(c.a.b(getPopupContext(), i4));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        g gVar = this.f1195g;
        if (gVar != null) {
            gVar.l(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        androidx.appcompat.widget.e eVar = this.f1190b;
        if (eVar != null) {
            eVar.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        androidx.appcompat.widget.e eVar = this.f1190b;
        if (eVar != null) {
            eVar.j(mode);
        }
    }
}
