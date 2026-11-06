package p179T7;

import p223Y6.AbstractC2981b;
import p223Y6.InterfaceC2980a;
import p305g7.AbstractC6226h;

/* JADX INFO: renamed from: T7.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC2478b {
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


    /* JADX INFO: renamed from: E */
    private static final /* synthetic */ InterfaceC2980a f10484E = AbstractC2981b.m13799a(m11711b());

    /* JADX INFO: renamed from: o */
    public static final a f10485o = new a(null);

    /* JADX INFO: renamed from: n */
    private final int f10497n;

    /* JADX INFO: renamed from: T7.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final EnumC2478b m11713a(int i8) {
            for (EnumC2478b enumC2478b : EnumC2478b.values()) {
                if (enumC2478b.m11712f() == i8) {
                    return enumC2478b;
                }
            }
            return null;
        }

        private a() {
        }
    }

    EnumC2478b(int i8) {
        this.f10497n = i8;
    }

    /* JADX INFO: renamed from: f */
    public final int m11712f() {
        return this.f10497n;
    }
}
