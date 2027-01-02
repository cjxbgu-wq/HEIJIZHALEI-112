package k;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class e<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashMap<K, V> f4306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4310e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f4311f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f4312g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f4313h;

    public e(int i4) {
        if (i4 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f4308c = i4;
        this.f4306a = new LinkedHashMap<>(0, 0.75f, true);
    }

    private int e(K k4, V v4) {
        int iF = f(k4, v4);
        if (iF >= 0) {
            return iF;
        }
        throw new IllegalStateException("Negative size: " + k4 + "=" + v4);
    }

    protected V a(K k4) {
        return null;
    }

    protected void b(boolean z4, K k4, V v4, V v5) {
    }

    public final V c(K k4) {
        V vPut;
        Objects.requireNonNull(k4, "key == null");
        synchronized (this) {
            V v4 = this.f4306a.get(k4);
            if (v4 != null) {
                this.f4312g++;
                return v4;
            }
            this.f4313h++;
            V vA = a(k4);
            if (vA == null) {
                return null;
            }
            synchronized (this) {
                this.f4310e++;
                vPut = this.f4306a.put(k4, vA);
                if (vPut != null) {
                    this.f4306a.put(k4, vPut);
                } else {
                    this.f4307b += e(k4, vA);
                }
            }
            if (vPut != null) {
                b(false, k4, vA, vPut);
                return vPut;
            }
            g(this.f4308c);
            return vA;
        }
    }

    public final V d(K k4, V v4) {
        V vPut;
        if (k4 == null || v4 == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            this.f4309d++;
            this.f4307b += e(k4, v4);
            vPut = this.f4306a.put(k4, v4);
            if (vPut != null) {
                this.f4307b -= e(k4, vPut);
            }
        }
        if (vPut != null) {
            b(false, k4, vPut, v4);
        }
        g(this.f4308c);
        return vPut;
    }

    protected int f(K k4, V v4) {
        return 1;
    }

    public void g(int i4) {
        K key;
        V value;
        while (true) {
            synchronized (this) {
                if (this.f4307b < 0 || (this.f4306a.isEmpty() && this.f4307b != 0)) {
                    break;
                }
                if (this.f4307b > i4 && !this.f4306a.isEmpty()) {
                    Map.Entry<K, V> next = this.f4306a.entrySet().iterator().next();
                    key = next.getKey();
                    value = next.getValue();
                    this.f4306a.remove(key);
                    this.f4307b -= e(key, value);
                    this.f4311f++;
                }
                return;
            }
            b(true, key, value, null);
        }
        throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
    }

    public final synchronized String toString() {
        int i4;
        int i5;
        i4 = this.f4312g;
        i5 = this.f4313h + i4;
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f4308c), Integer.valueOf(this.f4312g), Integer.valueOf(this.f4313h), Integer.valueOf(i5 != 0 ? (i4 * 100) / i5 : 0));
    }
}
