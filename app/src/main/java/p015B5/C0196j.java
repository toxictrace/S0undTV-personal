package p015B5;

import p149Q4.AbstractC2185m;

/* JADX INFO: renamed from: B5.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0196j extends AbstractC2185m {

    /* JADX INFO: renamed from: n */
    private final a f636n;

    /* JADX INFO: renamed from: B5.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum a {
        UNKNOWN(0),
        CONFIG_UPDATE_STREAM_ERROR(1),
        CONFIG_UPDATE_MESSAGE_INVALID(2),
        CONFIG_UPDATE_NOT_FETCHED(3),
        CONFIG_UPDATE_UNAVAILABLE(4);


        /* JADX INFO: renamed from: n */
        private final int f643n;

        a(int i8) {
            this.f643n = i8;
        }
    }

    public C0196j(String str) {
        super(str);
        this.f636n = a.UNKNOWN;
    }

    public C0196j(String str, Throwable th) {
        super(str, th);
        this.f636n = a.UNKNOWN;
    }

    public C0196j(String str, a aVar) {
        super(str);
        this.f636n = aVar;
    }

    public C0196j(String str, Throwable th, a aVar) {
        super(str, th);
        this.f636n = aVar;
    }
}
