package r3;

import java.text.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import m3.s;
import u2.l;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f5859a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f5860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final DateFormat[] f5861c;

    public static final class a extends ThreadLocal<DateFormat> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DateFormat initialValue() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
            simpleDateFormat.setLenient(false);
            simpleDateFormat.setTimeZone(s.f5212d);
            return simpleDateFormat;
        }
    }

    static {
        String[] strArr = {"EEE, dd MMM yyyy HH:mm:ss zzz", "EEEE, dd-MMM-yy HH:mm:ss zzz", "EEE MMM d HH:mm:ss yyyy", "EEE, dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MMM-yyyy HH-mm-ss z", "EEE, dd MMM yy HH:mm:ss z", "EEE dd-MMM-yyyy HH:mm:ss z", "EEE dd MMM yyyy HH:mm:ss z", "EEE dd-MMM-yyyy HH-mm-ss z", "EEE dd-MMM-yy HH:mm:ss z", "EEE dd MMM yy HH:mm:ss z", "EEE,dd-MMM-yy HH:mm:ss z", "EEE,dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MM-yyyy HH:mm:ss z", "EEE MMM d yyyy HH:mm:ss z"};
        f5860b = strArr;
        f5861c = new DateFormat[strArr.length];
    }

    public static final Date a(String str) {
        DateFormat dateFormat;
        e3.f.e(str, "<this>");
        if (str.length() == 0) {
            return null;
        }
        ParsePosition parsePosition = new ParsePosition(0);
        Date date = f5859a.get().parse(str, parsePosition);
        if (parsePosition.getIndex() == str.length()) {
            return date;
        }
        String[] strArr = f5860b;
        synchronized (strArr) {
            int length = strArr.length;
            for (int i4 = 0; i4 < length; i4++) {
                DateFormat[] dateFormatArr = f5861c;
                DateFormat dateFormat2 = dateFormatArr[i4];
                if (dateFormat2 == null) {
                    dateFormat = dateFormat2;
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat(f5860b[i4], Locale.US);
                    simpleDateFormat.setTimeZone(s.f5212d);
                    dateFormatArr[i4] = simpleDateFormat;
                    dateFormat = simpleDateFormat;
                }
                dateFormat = dateFormat2;
                parsePosition.setIndex(0);
                Date date2 = dateFormat.parse(str, parsePosition);
                if (parsePosition.getIndex() != 0) {
                    return date2;
                }
            }
            l lVar = l.f6223a;
            return null;
        }
    }

    public static final String b(Date date) {
        e3.f.e(date, "<this>");
        String str = f5859a.get().format(date);
        e3.f.d(str, "format(...)");
        return str;
    }
}
