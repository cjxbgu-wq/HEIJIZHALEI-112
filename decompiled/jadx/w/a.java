package w;

import android.text.SpannableStringBuilder;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final c f6306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f6307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f6308f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final a f6309g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final a f6310h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f6311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f6313c;

    /* JADX INFO: renamed from: w.a$a, reason: collision with other inner class name */
    public static final class C0086a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f6314a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f6315b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c f6316c;

        public C0086a() {
            c(a.e(Locale.getDefault()));
        }

        private static a b(boolean z4) {
            return z4 ? a.f6310h : a.f6309g;
        }

        private void c(boolean z4) {
            this.f6314a = z4;
            this.f6316c = a.f6306d;
            this.f6315b = 2;
        }

        public a a() {
            return (this.f6315b == 2 && this.f6316c == a.f6306d) ? b(this.f6314a) : new a(this.f6314a, this.f6315b, this.f6316c);
        }
    }

    private static class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final byte[] f6317f = new byte[1792];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CharSequence f6318a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f6319b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f6320c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f6321d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private char f6322e;

        static {
            for (int i4 = 0; i4 < 1792; i4++) {
                f6317f[i4] = Character.getDirectionality(i4);
            }
        }

        b(CharSequence charSequence, boolean z4) {
            this.f6318a = charSequence;
            this.f6319b = z4;
            this.f6320c = charSequence.length();
        }

        private static byte c(char c5) {
            return c5 < 1792 ? f6317f[c5] : Character.getDirectionality(c5);
        }

        private byte f() {
            char cCharAt;
            int i4 = this.f6321d;
            do {
                int i5 = this.f6321d;
                if (i5 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f6318a;
                int i6 = i5 - 1;
                this.f6321d = i6;
                cCharAt = charSequence.charAt(i6);
                this.f6322e = cCharAt;
                if (cCharAt == '&') {
                    return (byte) 12;
                }
            } while (cCharAt != ';');
            this.f6321d = i4;
            this.f6322e = ';';
            return (byte) 13;
        }

        private byte g() {
            char cCharAt;
            do {
                int i4 = this.f6321d;
                if (i4 >= this.f6320c) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f6318a;
                this.f6321d = i4 + 1;
                cCharAt = charSequence.charAt(i4);
                this.f6322e = cCharAt;
            } while (cCharAt != ';');
            return (byte) 12;
        }

        private byte h() {
            char cCharAt;
            int i4 = this.f6321d;
            while (true) {
                int i5 = this.f6321d;
                if (i5 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f6318a;
                int i6 = i5 - 1;
                this.f6321d = i6;
                char cCharAt2 = charSequence.charAt(i6);
                this.f6322e = cCharAt2;
                if (cCharAt2 == '<') {
                    return (byte) 12;
                }
                if (cCharAt2 == '>') {
                    break;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i7 = this.f6321d;
                        if (i7 <= 0) {
                            break;
                        }
                        CharSequence charSequence2 = this.f6318a;
                        int i8 = i7 - 1;
                        this.f6321d = i8;
                        cCharAt = charSequence2.charAt(i8);
                        this.f6322e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
            this.f6321d = i4;
            this.f6322e = '>';
            return (byte) 13;
        }

        private byte i() {
            char cCharAt;
            int i4 = this.f6321d;
            while (true) {
                int i5 = this.f6321d;
                if (i5 >= this.f6320c) {
                    this.f6321d = i4;
                    this.f6322e = '<';
                    return (byte) 13;
                }
                CharSequence charSequence = this.f6318a;
                this.f6321d = i5 + 1;
                char cCharAt2 = charSequence.charAt(i5);
                this.f6322e = cCharAt2;
                if (cCharAt2 == '>') {
                    return (byte) 12;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i6 = this.f6321d;
                        if (i6 >= this.f6320c) {
                            break;
                        }
                        CharSequence charSequence2 = this.f6318a;
                        this.f6321d = i6 + 1;
                        cCharAt = charSequence2.charAt(i6);
                        this.f6322e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
        }

        byte a() {
            char cCharAt = this.f6318a.charAt(this.f6321d - 1);
            this.f6322e = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.f6318a, this.f6321d);
                this.f6321d -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f6321d--;
            byte bC = c(this.f6322e);
            if (!this.f6319b) {
                return bC;
            }
            char c5 = this.f6322e;
            if (c5 == '>') {
                return h();
            }
            return c5 == ';' ? f() : bC;
        }

        byte b() {
            char cCharAt = this.f6318a.charAt(this.f6321d);
            this.f6322e = cCharAt;
            if (Character.isHighSurrogate(cCharAt)) {
                int iCodePointAt = Character.codePointAt(this.f6318a, this.f6321d);
                this.f6321d += Character.charCount(iCodePointAt);
                return Character.getDirectionality(iCodePointAt);
            }
            this.f6321d++;
            byte bC = c(this.f6322e);
            if (!this.f6319b) {
                return bC;
            }
            char c5 = this.f6322e;
            if (c5 == '<') {
                return i();
            }
            return c5 == '&' ? g() : bC;
        }

        int d() {
            this.f6321d = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (this.f6321d < this.f6320c && i4 == 0) {
                byte b5 = b();
                if (b5 != 0) {
                    if (b5 == 1 || b5 == 2) {
                        if (i6 == 0) {
                            return 1;
                        }
                    } else if (b5 != 9) {
                        switch (b5) {
                            case 14:
                            case 15:
                                i6++;
                                i5 = -1;
                                continue;
                            case 16:
                            case 17:
                                i6++;
                                i5 = 1;
                                continue;
                            case 18:
                                i6--;
                                i5 = 0;
                                continue;
                        }
                    }
                } else if (i6 == 0) {
                    return -1;
                }
                i4 = i6;
            }
            if (i4 == 0) {
                return 0;
            }
            if (i5 != 0) {
                return i5;
            }
            while (this.f6321d > 0) {
                switch (a()) {
                    case 14:
                    case 15:
                        if (i4 == i6) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i4 == i6) {
                            return 1;
                        }
                        break;
                    case 18:
                        i6++;
                        continue;
                    default:
                        continue;
                }
                i6--;
            }
            return 0;
        }

        int e() {
            this.f6321d = this.f6320c;
            int i4 = 0;
            while (true) {
                int i5 = i4;
                while (this.f6321d > 0) {
                    byte bA = a();
                    if (bA == 0) {
                        if (i4 == 0) {
                            return -1;
                        }
                        if (i5 == 0) {
                        }
                    } else if (bA == 1 || bA == 2) {
                        if (i4 == 0) {
                            return 1;
                        }
                        if (i5 == 0) {
                        }
                    } else if (bA != 9) {
                        switch (bA) {
                            case 14:
                            case 15:
                                if (i5 == i4) {
                                    return -1;
                                }
                                i4--;
                                break;
                            case 16:
                            case 17:
                                if (i5 == i4) {
                                    return 1;
                                }
                                i4--;
                                break;
                            case 18:
                                i4++;
                                break;
                            default:
                                if (i5 != 0) {
                                }
                                break;
                        }
                    } else {
                        continue;
                    }
                }
                return 0;
            }
        }
    }

    static {
        c cVar = d.f6338c;
        f6306d = cVar;
        f6307e = Character.toString((char) 8206);
        f6308f = Character.toString((char) 8207);
        f6309g = new a(false, 2, cVar);
        f6310h = new a(true, 2, cVar);
    }

    a(boolean z4, int i4, c cVar) {
        this.f6311a = z4;
        this.f6312b = i4;
        this.f6313c = cVar;
    }

    private static int a(CharSequence charSequence) {
        return new b(charSequence, false).d();
    }

    private static int b(CharSequence charSequence) {
        return new b(charSequence, false).e();
    }

    public static a c() {
        return new C0086a().a();
    }

    static boolean e(Locale locale) {
        return e.a(locale) == 1;
    }

    private String f(CharSequence charSequence, c cVar) {
        boolean zA = cVar.a(charSequence, 0, charSequence.length());
        if (!this.f6311a && (zA || b(charSequence) == 1)) {
            return f6307e;
        }
        if (this.f6311a) {
            return (!zA || b(charSequence) == -1) ? f6308f : "";
        }
        return "";
    }

    private String g(CharSequence charSequence, c cVar) {
        boolean zA = cVar.a(charSequence, 0, charSequence.length());
        if (!this.f6311a && (zA || a(charSequence) == 1)) {
            return f6307e;
        }
        if (this.f6311a) {
            return (!zA || a(charSequence) == -1) ? f6308f : "";
        }
        return "";
    }

    public boolean d() {
        return (this.f6312b & 2) != 0;
    }

    public CharSequence h(CharSequence charSequence) {
        return i(charSequence, this.f6313c, true);
    }

    public CharSequence i(CharSequence charSequence, c cVar, boolean z4) {
        if (charSequence == null) {
            return null;
        }
        boolean zA = cVar.a(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (d() && z4) {
            spannableStringBuilder.append((CharSequence) g(charSequence, zA ? d.f6337b : d.f6336a));
        }
        if (zA != this.f6311a) {
            spannableStringBuilder.append(zA ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z4) {
            spannableStringBuilder.append((CharSequence) f(charSequence, zA ? d.f6337b : d.f6336a));
        }
        return spannableStringBuilder;
    }
}
