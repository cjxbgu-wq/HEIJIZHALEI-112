package t3;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public enum b {
    NO_ERROR(0),
    PROTOCOL_ERROR(1),
    INTERNAL_ERROR(2),
    FLOW_CONTROL_ERROR(3),
    SETTINGS_TIMEOUT(4),
    STREAM_CLOSED(5),
    FRAME_SIZE_ERROR(6),
    REFUSED_STREAM(7),
    CANCEL(8),
    COMPRESSION_ERROR(9),
    CONNECT_ERROR(10),
    ENHANCE_YOUR_CALM(11),
    INADEQUATE_SECURITY(12),
    HTTP_1_1_REQUIRED(13);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6024b;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final /* synthetic */ y2.a f6023s = y2.b.a(a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f6007c = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(e3.d dVar) {
            this();
        }

        public final b a(int i4) {
            for (b bVar : b.values()) {
                if (bVar.b() == i4) {
                    return bVar;
                }
            }
            return null;
        }
    }

    b(int i4) {
        this.f6024b = i4;
    }

    public final int b() {
        return this.f6024b;
    }
}
