package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final PorterDuff.Mode f1335j = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object f1337b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1336a = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f1338c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f1339d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1340e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1341f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f1342g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    PorterDuff.Mode f1343h = f1335j;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f1344i = null;

    private static int b(Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getResId();
        }
        try {
            return ((Integer) icon.getClass().getMethod("getResId", new Class[0]).invoke(icon, new Object[0])).intValue();
        } catch (IllegalAccessException e4) {
            Log.e("IconCompat", "Unable to get icon resource", e4);
            return 0;
        } catch (NoSuchMethodException e5) {
            Log.e("IconCompat", "Unable to get icon resource", e5);
            return 0;
        } catch (InvocationTargetException e6) {
            Log.e("IconCompat", "Unable to get icon resource", e6);
            return 0;
        }
    }

    private static String d(Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getResPackage();
        }
        try {
            return (String) icon.getClass().getMethod("getResPackage", new Class[0]).invoke(icon, new Object[0]);
        } catch (IllegalAccessException e4) {
            Log.e("IconCompat", "Unable to get icon package", e4);
            return null;
        } catch (NoSuchMethodException e5) {
            Log.e("IconCompat", "Unable to get icon package", e5);
            return null;
        } catch (InvocationTargetException e6) {
            Log.e("IconCompat", "Unable to get icon package", e6);
            return null;
        }
    }

    private static String g(int i4) {
        if (i4 == 1) {
            return "BITMAP";
        }
        if (i4 == 2) {
            return "RESOURCE";
        }
        if (i4 == 3) {
            return "DATA";
        }
        if (i4 != 4) {
            return i4 != 5 ? "UNKNOWN" : "BITMAP_MASKABLE";
        }
        return "URI";
    }

    public int a() {
        int i4 = this.f1336a;
        if (i4 == -1) {
            return b((Icon) this.f1337b);
        }
        if (i4 == 2) {
            return this.f1340e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public String c() {
        int i4 = this.f1336a;
        if (i4 == -1) {
            return d((Icon) this.f1337b);
        }
        if (i4 == 2) {
            return ((String) this.f1337b).split(":", -1)[0];
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    public void e() {
        Parcelable parcelable;
        this.f1343h = PorterDuff.Mode.valueOf(this.f1344i);
        int i4 = this.f1336a;
        if (i4 != -1) {
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 == 3) {
                        this.f1337b = this.f1338c;
                        return;
                    } else if (i4 != 4) {
                        if (i4 != 5) {
                            return;
                        }
                    }
                }
                this.f1337b = new String(this.f1338c, Charset.forName("UTF-16"));
                return;
            }
            parcelable = this.f1339d;
            if (parcelable == null) {
                byte[] bArr = this.f1338c;
                this.f1337b = bArr;
                this.f1336a = 3;
                this.f1340e = 0;
                this.f1341f = bArr.length;
                return;
            }
        } else {
            parcelable = this.f1339d;
            if (parcelable == null) {
                throw new IllegalArgumentException("Invalid icon");
            }
        }
        this.f1337b = parcelable;
    }

    public void f(boolean z4) {
        this.f1344i = this.f1343h.name();
        int i4 = this.f1336a;
        if (i4 != -1) {
            if (i4 != 1) {
                if (i4 == 2) {
                    this.f1338c = ((String) this.f1337b).getBytes(Charset.forName("UTF-16"));
                    return;
                }
                if (i4 == 3) {
                    this.f1338c = (byte[]) this.f1337b;
                    return;
                } else if (i4 == 4) {
                    this.f1338c = this.f1337b.toString().getBytes(Charset.forName("UTF-16"));
                    return;
                } else if (i4 != 5) {
                    return;
                }
            }
            if (z4) {
                Bitmap bitmap = (Bitmap) this.f1337b;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                this.f1338c = byteArrayOutputStream.toByteArray();
                return;
            }
        } else if (z4) {
            throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
        }
        this.f1339d = (Parcelable) this.f1337b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
    
        if (r1 != 5) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        int height;
        if (this.f1336a == -1) {
            return String.valueOf(this.f1337b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        sb.append(g(this.f1336a));
        int i4 = this.f1336a;
        if (i4 == 1) {
            sb.append(" size=");
            sb.append(((Bitmap) this.f1337b).getWidth());
            sb.append("x");
            height = ((Bitmap) this.f1337b).getHeight();
            sb.append(height);
        } else if (i4 == 2) {
            sb.append(" pkg=");
            sb.append(c());
            sb.append(" id=");
            sb.append(String.format("0x%08x", Integer.valueOf(a())));
        } else if (i4 == 3) {
            sb.append(" len=");
            sb.append(this.f1340e);
            if (this.f1341f != 0) {
                sb.append(" off=");
                height = this.f1341f;
                sb.append(height);
            }
        } else if (i4 == 4) {
            sb.append(" uri=");
            sb.append(this.f1337b);
        }
        if (this.f1342g != null) {
            sb.append(" tint=");
            sb.append(this.f1342g);
        }
        if (this.f1343h != f1335j) {
            sb.append(" mode=");
            sb.append(this.f1343h);
        }
        sb.append(")");
        return sb.toString();
    }
}
