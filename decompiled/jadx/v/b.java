package v;

import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import q.i;
import x.h;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final k.e<String, Typeface> f6233a = new k.e<>(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final v.c f6234b = new v.c("fonts", 10, 10000);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Object f6235c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final k.g<String, ArrayList<v.c.d<g>>> f6236d = new k.g<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Comparator<byte[]> f6237e = new d();

    static class a implements Callable<g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f6238a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v.a f6239b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f6240c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f6241d;

        a(Context context, v.a aVar, int i4, String str) {
            this.f6238a = context;
            this.f6239b = aVar;
            this.f6240c = i4;
            this.f6241d = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public g call() {
            g gVarF = b.f(this.f6238a, this.f6239b, this.f6240c);
            Typeface typeface = gVarF.f6252a;
            if (typeface != null) {
                b.f6233a.d(this.f6241d, typeface);
            }
            return gVarF;
        }
    }

    /* JADX INFO: renamed from: v.b$b, reason: collision with other inner class name */
    static class C0082b implements v.c.d<g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p.b.a f6242a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Handler f6243b;

        C0082b(p.b.a aVar, Handler handler) {
            this.f6242a = aVar;
            this.f6243b = handler;
        }

        @Override // v.c.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(g gVar) {
            int i4;
            p.b.a aVar;
            if (gVar == null) {
                aVar = this.f6242a;
                i4 = 1;
            } else {
                i4 = gVar.f6253b;
                if (i4 == 0) {
                    this.f6242a.b(gVar.f6252a, this.f6243b);
                    return;
                }
                aVar = this.f6242a;
            }
            aVar.a(i4, this.f6243b);
        }
    }

    static class c implements v.c.d<g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f6244a;

        c(String str) {
            this.f6244a = str;
        }

        @Override // v.c.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(g gVar) {
            synchronized (b.f6235c) {
                k.g<String, ArrayList<v.c.d<g>>> gVar2 = b.f6236d;
                ArrayList<v.c.d<g>> arrayList = gVar2.get(this.f6244a);
                if (arrayList == null) {
                    return;
                }
                gVar2.remove(this.f6244a);
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    arrayList.get(i4).a(gVar);
                }
            }
        }
    }

    static class d implements Comparator<byte[]> {
        d() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(byte[] bArr, byte[] bArr2) {
            int length;
            int length2;
            if (bArr.length == bArr2.length) {
                for (int i4 = 0; i4 < bArr.length; i4++) {
                    if (bArr[i4] != bArr2[i4]) {
                        length = bArr[i4];
                        length2 = bArr2[i4];
                    }
                }
                return 0;
            }
            length = bArr.length;
            length2 = bArr2.length;
            return length - length2;
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f6245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f[] f6246b;

        public e(int i4, f[] fVarArr) {
            this.f6245a = i4;
            this.f6246b = fVarArr;
        }

        public f[] a() {
            return this.f6246b;
        }

        public int b() {
            return this.f6245a;
        }
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f6247a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f6248b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f6249c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f6250d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f6251e;

        public f(Uri uri, int i4, int i5, boolean z4, int i6) {
            this.f6247a = (Uri) h.c(uri);
            this.f6248b = i4;
            this.f6249c = i5;
            this.f6250d = z4;
            this.f6251e = i6;
        }

        public int a() {
            return this.f6251e;
        }

        public int b() {
            return this.f6248b;
        }

        public Uri c() {
            return this.f6247a;
        }

        public int d() {
            return this.f6249c;
        }

        public boolean e() {
            return this.f6250d;
        }
    }

    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Typeface f6252a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f6253b;

        g(Typeface typeface, int i4) {
            this.f6252a = typeface;
            this.f6253b = i4;
        }
    }

    private static List<byte[]> a(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        return arrayList;
    }

    private static boolean b(List<byte[]> list, List<byte[]> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i4 = 0; i4 < list.size(); i4++) {
            if (!Arrays.equals(list.get(i4), list2.get(i4))) {
                return false;
            }
        }
        return true;
    }

    public static e c(Context context, CancellationSignal cancellationSignal, v.a aVar) throws PackageManager.NameNotFoundException {
        ProviderInfo providerInfoH = h(context.getPackageManager(), aVar, context.getResources());
        return providerInfoH == null ? new e(1, null) : new e(0, e(context, aVar, providerInfoH.authority, cancellationSignal));
    }

    private static List<List<byte[]>> d(v.a aVar, Resources resources) {
        return aVar.a() != null ? aVar.a() : p.a.c(resources, aVar.b());
    }

    static f[] e(Context context, v.a aVar, String str, CancellationSignal cancellationSignal) {
        ArrayList arrayList = new ArrayList();
        Uri uriBuild = new Uri.Builder().scheme("content").authority(str).build();
        Uri uriBuild2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
        Cursor cursorQuery = null;
        try {
            cursorQuery = context.getContentResolver().query(uriBuild, new String[]{"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"}, "query = ?", new String[]{aVar.f()}, null, cancellationSignal);
            if (cursorQuery != null && cursorQuery.getCount() > 0) {
                int columnIndex = cursorQuery.getColumnIndex("result_code");
                ArrayList arrayList2 = new ArrayList();
                int columnIndex2 = cursorQuery.getColumnIndex("_id");
                int columnIndex3 = cursorQuery.getColumnIndex("file_id");
                int columnIndex4 = cursorQuery.getColumnIndex("font_ttc_index");
                int columnIndex5 = cursorQuery.getColumnIndex("font_weight");
                int columnIndex6 = cursorQuery.getColumnIndex("font_italic");
                while (cursorQuery.moveToNext()) {
                    int i4 = columnIndex != -1 ? cursorQuery.getInt(columnIndex) : 0;
                    arrayList2.add(new f(columnIndex3 == -1 ? ContentUris.withAppendedId(uriBuild, cursorQuery.getLong(columnIndex2)) : ContentUris.withAppendedId(uriBuild2, cursorQuery.getLong(columnIndex3)), columnIndex4 != -1 ? cursorQuery.getInt(columnIndex4) : 0, columnIndex5 != -1 ? cursorQuery.getInt(columnIndex5) : 400, columnIndex6 != -1 && cursorQuery.getInt(columnIndex6) == 1, i4));
                }
                arrayList = arrayList2;
            }
            return (f[]) arrayList.toArray(new f[0]);
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    static g f(Context context, v.a aVar, int i4) {
        try {
            e eVarC = c(context, null, aVar);
            if (eVarC.b() != 0) {
                return new g(null, eVarC.b() == 1 ? -2 : -3);
            }
            Typeface typefaceB = q.b.b(context, null, eVarC.a(), i4);
            return new g(typefaceB, typefaceB != null ? 0 : -3);
        } catch (PackageManager.NameNotFoundException unused) {
            return new g(null, -1);
        }
    }

    public static Typeface g(Context context, v.a aVar, p.b.a aVar2, Handler handler, boolean z4, int i4, int i5) {
        String str = aVar.c() + "-" + i5;
        Typeface typefaceC = f6233a.c(str);
        if (typefaceC != null) {
            if (aVar2 != null) {
                aVar2.d(typefaceC);
            }
            return typefaceC;
        }
        if (z4 && i4 == -1) {
            g gVarF = f(context, aVar, i5);
            if (aVar2 != null) {
                int i6 = gVarF.f6253b;
                if (i6 == 0) {
                    aVar2.b(gVarF.f6252a, handler);
                } else {
                    aVar2.a(i6, handler);
                }
            }
            return gVarF.f6252a;
        }
        a aVar3 = new a(context, aVar, i5, str);
        if (z4) {
            try {
                return ((g) f6234b.e(aVar3, i4)).f6252a;
            } catch (InterruptedException unused) {
                return null;
            }
        }
        C0082b c0082b = aVar2 == null ? null : new C0082b(aVar2, handler);
        synchronized (f6235c) {
            k.g<String, ArrayList<v.c.d<g>>> gVar = f6236d;
            ArrayList<v.c.d<g>> arrayList = gVar.get(str);
            if (arrayList != null) {
                if (c0082b != null) {
                    arrayList.add(c0082b);
                }
                return null;
            }
            if (c0082b != null) {
                ArrayList<v.c.d<g>> arrayList2 = new ArrayList<>();
                arrayList2.add(c0082b);
                gVar.put(str, arrayList2);
            }
            f6234b.d(aVar3, new c(str));
            return null;
        }
    }

    public static ProviderInfo h(PackageManager packageManager, v.a aVar, Resources resources) throws PackageManager.NameNotFoundException {
        String strD = aVar.d();
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(strD, 0);
        if (providerInfoResolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException("No package found for authority: " + strD);
        }
        if (!providerInfoResolveContentProvider.packageName.equals(aVar.e())) {
            throw new PackageManager.NameNotFoundException("Found content provider " + strD + ", but package was not " + aVar.e());
        }
        List<byte[]> listA = a(packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures);
        Collections.sort(listA, f6237e);
        List<List<byte[]>> listD = d(aVar, resources);
        for (int i4 = 0; i4 < listD.size(); i4++) {
            ArrayList arrayList = new ArrayList(listD.get(i4));
            Collections.sort(arrayList, f6237e);
            if (b(listA, arrayList)) {
                return providerInfoResolveContentProvider;
            }
        }
        return null;
    }

    public static Map<Uri, ByteBuffer> i(Context context, f[] fVarArr, CancellationSignal cancellationSignal) {
        HashMap map = new HashMap();
        for (f fVar : fVarArr) {
            if (fVar.a() == 0) {
                Uri uriC = fVar.c();
                if (!map.containsKey(uriC)) {
                    map.put(uriC, i.f(context, cancellationSignal, uriC));
                }
            }
        }
        return Collections.unmodifiableMap(map);
    }
}
