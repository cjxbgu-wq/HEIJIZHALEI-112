package androidx.appcompat.app;

import pkg_a.j;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.i0;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;
import pkg_y.p;

class AlertController {
    NestedScrollView A;
    private Drawable C;
    private ImageView D;
    private TextView E;
    private TextView F;
    private View G;
    ListAdapter H;
    private int J;
    private int K;
    int L;
    int M;
    int N;
    int O;
    private boolean P;
    Handler R;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final pkg_b.b f337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Window f338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f340e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f341f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ListView f342g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View f343h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f344i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f345j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f346k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f347l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f348m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Button f350o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f351p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    Message f352q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Drawable f353r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    Button f354s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private CharSequence f355t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    Message f356u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Drawable f357v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    Button f358w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CharSequence f359x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    Message f360y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Drawable f361z;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f349n = false;
    private int B = 0;
    int I = -1;
    private int Q = 0;
    private final View.OnClickListener S = new a();

    public static class RecycleListView extends ListView {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f362b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f363c;

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f161f2);
            this.f363c = typedArrayObtainStyledAttributes.getDimensionPixelOffset(j.f166g2, -1);
            this.f362b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(j.f171h2, -1);
        }

        public void a(boolean z4, boolean z5) {
            if (z5 && z4) {
                return;
            }
            setPadding(getPaddingLeft(), z4 ? getPaddingTop() : this.f362b, getPaddingRight(), z5 ? getPaddingBottom() : this.f363c);
        }
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message messageObtain;
            Message message;
            Message message2;
            AlertController alertController = AlertController.this;
            if ((view != alertController.f350o || (message2 = alertController.f352q) == null) && (view != alertController.f354s || (message2 = alertController.f356u) == null)) {
                messageObtain = (view != alertController.f358w || (message = alertController.f360y) == null) ? null : Message.obtain(message);
            } else {
                messageObtain = Message.obtain(message2);
            }
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.R.obtainMessage(1, alertController2.f337b).sendToTarget();
        }
    }

    public static class b {
        public int A;
        public int B;
        public int C;
        public int D;
        public boolean[] F;
        public boolean G;
        public boolean H;
        public DialogInterface.OnMultiChoiceClickListener J;
        public Cursor K;
        public String L;
        public String M;
        public AdapterView.OnItemSelectedListener N;
        public e O;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f365a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final LayoutInflater f366b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Drawable f368d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public CharSequence f370f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public View f371g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public CharSequence f372h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public CharSequence f373i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Drawable f374j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public DialogInterface.OnClickListener f375k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public CharSequence f376l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Drawable f377m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public DialogInterface.OnClickListener f378n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public CharSequence f379o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public Drawable f380p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public DialogInterface.OnClickListener f381q;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public DialogInterface.OnCancelListener f383s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public DialogInterface.OnDismissListener f384t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public DialogInterface.OnKeyListener f385u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public CharSequence[] f386v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public ListAdapter f387w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public DialogInterface.OnClickListener f388x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f389y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public View f390z;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f367c = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f369e = 0;
        public boolean E = false;
        public int I = -1;
        public boolean P = true;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f382r = true;

        class a extends ArrayAdapter<CharSequence> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ RecycleListView f391b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Context context, int i4, int i5, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i4, i5, charSequenceArr);
                this.f391b = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i4, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i4, view, viewGroup);
                boolean[] zArr = b.this.F;
                if (zArr != null && zArr[i4]) {
                    this.f391b.setItemChecked(i4, true);
                }
                return view2;
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$b$b, reason: collision with other inner class name */
        class C0003b extends CursorAdapter {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final int f393b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final int f394c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ RecycleListView f395d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ AlertController f396e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0003b(Context context, Cursor cursor, boolean z4, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z4);
                this.f395d = recycleListView;
                this.f396e = alertController;
                Cursor cursor2 = getCursor();
                this.f393b = cursor2.getColumnIndexOrThrow(b.this.L);
                this.f394c = cursor2.getColumnIndexOrThrow(b.this.M);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(android.R.id.text1)).setText(cursor.getString(this.f393b));
                this.f395d.setItemChecked(cursor.getPosition(), cursor.getInt(this.f394c) == 1);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return b.this.f366b.inflate(this.f396e.M, viewGroup, false);
            }
        }

        class c implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ AlertController f398b;

            c(AlertController alertController) {
                this.f398b = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i4, long j4) {
                b.this.f388x.onClick(this.f398b.f337b, i4);
                if (b.this.H) {
                    return;
                }
                this.f398b.f337b.dismiss();
            }
        }

        class d implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ RecycleListView f400b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ AlertController f401c;

            d(RecycleListView recycleListView, AlertController alertController) {
                this.f400b = recycleListView;
                this.f401c = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i4, long j4) {
                boolean[] zArr = b.this.F;
                if (zArr != null) {
                    zArr[i4] = this.f400b.isItemChecked(i4);
                }
                b.this.J.onClick(this.f401c.f337b, i4, this.f400b.isItemChecked(i4));
            }
        }

        public interface e {
            void a(ListView listView);
        }

        public b(Context context) {
            this.f365a = context;
            this.f366b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00a1  */
        /* JADX WARN: Code duplicated, block: B:34:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:35:0x00ae  */
        /* JADX WARN: Code duplicated, block: B:37:0x00b2  */
        private void b(AlertController alertController) {
            ListAdapter dVar;
            AdapterView.OnItemClickListener dVar2;
            AdapterView.OnItemSelectedListener onItemSelectedListener;
            RecycleListView recycleListView = (RecycleListView) this.f366b.inflate(alertController.L, (ViewGroup) null);
            if (this.G) {
                dVar = this.K == null ? new a(this.f365a, alertController.M, android.R.id.text1, this.f386v, recycleListView) : new C0003b(this.f365a, this.K, false, recycleListView, alertController);
            } else {
                int i4 = this.H ? alertController.N : alertController.O;
                if (this.K != null) {
                    dVar = new SimpleCursorAdapter(this.f365a, i4, this.K, new String[]{this.L}, new int[]{android.R.id.text1});
                } else {
                    dVar = this.f387w;
                    if (dVar == null) {
                        dVar = new AlertController.d(this.f365a, i4, android.R.id.text1, this.f386v);
                    }
                }
            }
            e eVar = this.O;
            if (eVar != null) {
                eVar.a(recycleListView);
            }
            alertController.H = dVar;
            alertController.I = this.I;
            if (this.f388x == null) {
                if (this.J != null) {
                    dVar2 = new d(recycleListView, alertController);
                }
                onItemSelectedListener = this.N;
                if (onItemSelectedListener != null) {
                    recycleListView.setOnItemSelectedListener(onItemSelectedListener);
                }
                if (this.H) {
                    recycleListView.setChoiceMode(1);
                } else if (this.G) {
                    recycleListView.setChoiceMode(2);
                }
                alertController.f342g = recycleListView;
            }
            dVar2 = new c(alertController);
            recycleListView.setOnItemClickListener(dVar2);
            onItemSelectedListener = this.N;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (this.H) {
                recycleListView.setChoiceMode(1);
            } else if (this.G) {
                recycleListView.setChoiceMode(2);
            }
            alertController.f342g = recycleListView;
        }

        public void a(AlertController alertController) {
            View view = this.f371g;
            if (view != null) {
                alertController.l(view);
            } else {
                CharSequence charSequence = this.f370f;
                if (charSequence != null) {
                    alertController.q(charSequence);
                }
                Drawable drawable = this.f368d;
                if (drawable != null) {
                    alertController.n(drawable);
                }
                int i4 = this.f367c;
                if (i4 != 0) {
                    alertController.m(i4);
                }
                int i5 = this.f369e;
                if (i5 != 0) {
                    alertController.m(alertController.d(i5));
                }
            }
            CharSequence charSequence2 = this.f372h;
            if (charSequence2 != null) {
                alertController.o(charSequence2);
            }
            CharSequence charSequence3 = this.f373i;
            if (charSequence3 != null || this.f374j != null) {
                alertController.k(-1, charSequence3, this.f375k, null, this.f374j);
            }
            CharSequence charSequence4 = this.f376l;
            if (charSequence4 != null || this.f377m != null) {
                alertController.k(-2, charSequence4, this.f378n, null, this.f377m);
            }
            CharSequence charSequence5 = this.f379o;
            if (charSequence5 != null || this.f380p != null) {
                alertController.k(-3, charSequence5, this.f381q, null, this.f380p);
            }
            if (this.f386v != null || this.K != null || this.f387w != null) {
                b(alertController);
            }
            View view2 = this.f390z;
            if (view2 != null) {
                if (this.E) {
                    alertController.t(view2, this.A, this.B, this.C, this.D);
                    return;
                } else {
                    alertController.s(view2);
                    return;
                }
            }
            int i6 = this.f389y;
            if (i6 != 0) {
                alertController.r(i6);
            }
        }
    }

    private static final class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference<DialogInterface> f403a;

        public c(DialogInterface dialogInterface) {
            this.f403a = new WeakReference<>(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i4 = message.what;
            if (i4 == -3 || i4 == -2 || i4 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick(this.f403a.get(), message.what);
            } else {
                if (i4 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    private static class d extends ArrayAdapter<CharSequence> {
        public d(Context context, int i4, int i5, CharSequence[] charSequenceArr) {
            super(context, i4, i5, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i4) {
            return i4;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, pkg_b.b bVar, Window window) {
        this.f336a = context;
        this.f337b = bVar;
        this.f338c = window;
        this.R = new c(bVar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, j.F, pkg_a.a.f13n, 0);
        this.J = typedArrayObtainStyledAttributes.getResourceId(j.G, 0);
        this.K = typedArrayObtainStyledAttributes.getResourceId(j.I, 0);
        this.L = typedArrayObtainStyledAttributes.getResourceId(j.K, 0);
        this.M = typedArrayObtainStyledAttributes.getResourceId(j.L, 0);
        this.N = typedArrayObtainStyledAttributes.getResourceId(j.N, 0);
        this.O = typedArrayObtainStyledAttributes.getResourceId(j.J, 0);
        this.P = typedArrayObtainStyledAttributes.getBoolean(j.M, true);
        this.f339d = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.H, 0);
        typedArrayObtainStyledAttributes.recycle();
        bVar.d(1);
    }

    static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    private void b(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    private ViewGroup i(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    private int j() {
        int i4 = this.K;
        return (i4 != 0 && this.Q == 1) ? i4 : this.J;
    }

    private void p(ViewGroup viewGroup, View view, int i4, int i5) {
        View viewFindViewById = this.f338c.findViewById(pkg_a.f.f93v);
        View viewFindViewById2 = this.f338c.findViewById(pkg_a.f.f92u);
        p.n0(view, i4, i5);
        if (viewFindViewById != null) {
            viewGroup.removeView(viewFindViewById);
        }
        if (viewFindViewById2 != null) {
            viewGroup.removeView(viewFindViewById2);
        }
    }

    private void u(ViewGroup viewGroup) {
        int i4;
        Button button = null;
        Button button2 = (Button) viewGroup.findViewById(android.R.id.button1);
        this.f350o = button2;
        button2.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f351p) && this.f353r == null) {
            this.f350o.setVisibility(8);
            i4 = 0;
        } else {
            this.f350o.setText(this.f351p);
            Drawable drawable = this.f353r;
            if (drawable != null) {
                int i5 = this.f339d;
                drawable.setBounds(0, 0, i5, i5);
                this.f350o.setCompoundDrawables(this.f353r, null, null, null);
            }
            this.f350o.setVisibility(0);
            i4 = 1;
        }
        Button button3 = (Button) viewGroup.findViewById(android.R.id.button2);
        this.f354s = button3;
        button3.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f355t) && this.f357v == null) {
            this.f354s.setVisibility(8);
        } else {
            this.f354s.setText(this.f355t);
            Drawable drawable2 = this.f357v;
            if (drawable2 != null) {
                int i6 = this.f339d;
                drawable2.setBounds(0, 0, i6, i6);
                this.f354s.setCompoundDrawables(this.f357v, null, null, null);
            }
            this.f354s.setVisibility(0);
            i4 |= 2;
        }
        Button button4 = (Button) viewGroup.findViewById(android.R.id.button3);
        this.f358w = button4;
        button4.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f359x) && this.f361z == null) {
            this.f358w.setVisibility(8);
        } else {
            this.f358w.setText(this.f359x);
            Drawable drawable3 = this.f353r;
            if (drawable3 != null) {
                int i7 = this.f339d;
                drawable3.setBounds(0, 0, i7, i7);
                this.f350o.setCompoundDrawables(this.f353r, null, null, null);
            }
            this.f358w.setVisibility(0);
            i4 |= 4;
        }
        if (z(this.f336a)) {
            if (i4 == 1) {
                button = this.f350o;
            } else if (i4 == 2) {
                button = this.f354s;
            } else if (i4 == 4) {
                button = this.f358w;
            }
            b(button);
        }
        if (i4 != 0) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    private void v(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f338c.findViewById(pkg_a.f.f94w);
        this.A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(android.R.id.message);
        this.F = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.f341f;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.A.removeView(this.F);
        if (this.f342g == null) {
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.A.getParent();
        int iIndexOfChild = viewGroup2.indexOfChild(this.A);
        viewGroup2.removeViewAt(iIndexOfChild);
        viewGroup2.addView(this.f342g, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
    }

    private void w(ViewGroup viewGroup) {
        View viewInflate = this.f343h;
        if (viewInflate == null) {
            viewInflate = this.f344i != 0 ? LayoutInflater.from(this.f336a).inflate(this.f344i, viewGroup, false) : null;
        }
        boolean z4 = viewInflate != null;
        if (!z4 || !a(viewInflate)) {
            this.f338c.setFlags(131072, 131072);
        }
        if (!z4) {
            viewGroup.setVisibility(8);
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f338c.findViewById(pkg_a.f.f85n);
        frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        if (this.f349n) {
            frameLayout.setPadding(this.f345j, this.f346k, this.f347l, this.f348m);
        }
        if (this.f342g != null) {
            ((i0.a) viewGroup.getLayoutParams()).f1035a = 0.0f;
        }
    }

    private void x(ViewGroup viewGroup) {
        if (this.G != null) {
            viewGroup.addView(this.G, 0, new ViewGroup.LayoutParams(-1, -2));
            this.f338c.findViewById(pkg_a.f.O).setVisibility(8);
            return;
        }
        this.D = (ImageView) this.f338c.findViewById(android.R.id.icon);
        if (!(!TextUtils.isEmpty(this.f340e)) || !this.P) {
            this.f338c.findViewById(pkg_a.f.O).setVisibility(8);
            this.D.setVisibility(8);
            viewGroup.setVisibility(8);
            return;
        }
        TextView textView = (TextView) this.f338c.findViewById(pkg_a.f.f81j);
        this.E = textView;
        textView.setText(this.f340e);
        int i4 = this.B;
        if (i4 != 0) {
            this.D.setImageResource(i4);
            return;
        }
        Drawable drawable = this.C;
        if (drawable != null) {
            this.D.setImageDrawable(drawable);
        } else {
            this.E.setPadding(this.D.getPaddingLeft(), this.D.getPaddingTop(), this.D.getPaddingRight(), this.D.getPaddingBottom());
            this.D.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void y() {
        View viewFindViewById;
        ListAdapter listAdapter;
        View viewFindViewById2;
        View viewFindViewById3 = this.f338c.findViewById(pkg_a.f.f91t);
        int i4 = pkg_a.f.P;
        View viewFindViewById4 = viewFindViewById3.findViewById(i4);
        int i5 = pkg_a.f.f84m;
        View viewFindViewById5 = viewFindViewById3.findViewById(i5);
        int i6 = pkg_a.f.f82k;
        View viewFindViewById6 = viewFindViewById3.findViewById(i6);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById3.findViewById(pkg_a.f.f86o);
        w(viewGroup);
        View viewFindViewById7 = viewGroup.findViewById(i4);
        View viewFindViewById8 = viewGroup.findViewById(i5);
        View viewFindViewById9 = viewGroup.findViewById(i6);
        ViewGroup viewGroupI = i(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupI2 = i(viewFindViewById8, viewFindViewById5);
        ViewGroup viewGroupI3 = i(viewFindViewById9, viewFindViewById6);
        v(viewGroupI2);
        u(viewGroupI3);
        x(viewGroupI);
        boolean z4 = viewGroup.getVisibility() != 8;
        boolean z5 = viewGroupI != null && viewGroupI.getVisibility() != 8;
        boolean z6 = (viewGroupI3 == null || viewGroupI3.getVisibility() == 8) ? false : true;
        if (!z6 && viewGroupI2 != null && (viewFindViewById2 = viewGroupI2.findViewById(pkg_a.f.K)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (z5) {
            NestedScrollView nestedScrollView = this.A;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View viewFindViewById10 = (this.f341f == null && this.f342g == null) ? null : viewGroupI.findViewById(pkg_a.f.N);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        } else if (viewGroupI2 != null && (viewFindViewById = viewGroupI2.findViewById(pkg_a.f.L)) != null) {
            viewFindViewById.setVisibility(0);
        }
        ListView listView = this.f342g;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).a(z5, z6);
        }
        if (!z4) {
            View view = this.f342g;
            if (view == null) {
                view = this.A;
            }
            if (view != null) {
                p(viewGroupI2, view, (z5 ? 1 : 0) | (z6 ? 2 : 0), 3);
            }
        }
        ListView listView2 = this.f342g;
        if (listView2 == null || (listAdapter = this.H) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i7 = this.I;
        if (i7 > -1) {
            listView2.setItemChecked(i7, true);
            listView2.setSelection(i7);
        }
    }

    private static boolean z(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(pkg_a.a.f12m, typedValue, true);
        return typedValue.data != 0;
    }

    public Button c(int i4) {
        if (i4 == -3) {
            return this.f358w;
        }
        if (i4 == -2) {
            return this.f354s;
        }
        if (i4 != -1) {
            return null;
        }
        return this.f350o;
    }

    public int d(int i4) {
        TypedValue typedValue = new TypedValue();
        this.f336a.getTheme().resolveAttribute(i4, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView e() {
        return this.f342g;
    }

    public void f() {
        this.f337b.setContentView(j());
        y();
    }

    public boolean g(int i4, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.A;
        return nestedScrollView != null && nestedScrollView.q(keyEvent);
    }

    public boolean h(int i4, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.A;
        return nestedScrollView != null && nestedScrollView.q(keyEvent);
    }

    public void k(int i4, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.R.obtainMessage(i4, onClickListener);
        }
        if (i4 == -3) {
            this.f359x = charSequence;
            this.f360y = message;
            this.f361z = drawable;
        } else if (i4 == -2) {
            this.f355t = charSequence;
            this.f356u = message;
            this.f357v = drawable;
        } else {
            if (i4 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f351p = charSequence;
            this.f352q = message;
            this.f353r = drawable;
        }
    }

    public void l(View view) {
        this.G = view;
    }

    public void m(int i4) {
        this.C = null;
        this.B = i4;
        ImageView imageView = this.D;
        if (imageView != null) {
            if (i4 == 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.D.setImageResource(this.B);
            }
        }
    }

    public void n(Drawable drawable) {
        this.C = drawable;
        this.B = 0;
        ImageView imageView = this.D;
        if (imageView != null) {
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.D.setImageDrawable(drawable);
            }
        }
    }

    public void o(CharSequence charSequence) {
        this.f341f = charSequence;
        TextView textView = this.F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void q(CharSequence charSequence) {
        this.f340e = charSequence;
        TextView textView = this.E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void r(int i4) {
        this.f343h = null;
        this.f344i = i4;
        this.f349n = false;
    }

    public void s(View view) {
        this.f343h = view;
        this.f344i = 0;
        this.f349n = false;
    }

    public void t(View view, int i4, int i5, int i6, int i7) {
        this.f343h = view;
        this.f344i = 0;
        this.f349n = true;
        this.f345j = i4;
        this.f346k = i5;
        this.f347l = i6;
        this.f348m = i7;
    }
}
