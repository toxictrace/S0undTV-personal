package p103L3;

import p405r5.InterfaceC7139c;

/* JADX INFO: renamed from: L3.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1544c {

    /* JADX INFO: renamed from: c */
    private static final C1544c f6663c = new a().m7255a();

    /* JADX INFO: renamed from: a */
    private final long f6664a;

    /* JADX INFO: renamed from: b */
    private final b f6665b;

    /* JADX INFO: renamed from: L3.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private long f6666a = 0;

        /* JADX INFO: renamed from: b */
        private b f6667b = b.REASON_UNKNOWN;

        a() {
        }

        /* JADX INFO: renamed from: a */
        public C1544c m7255a() {
            return new C1544c(this.f6666a, this.f6667b);
        }

        /* JADX INFO: renamed from: b */
        public a m7256b(long j8) {
            this.f6666a = j8;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m7257c(b bVar) {
            this.f6667b = bVar;
            return this;
        }
    }

    /* JADX INFO: renamed from: L3.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum b implements InterfaceC7139c {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);


        /* JADX INFO: renamed from: n */
        private final int f6676n;

        b(int i8) {
            this.f6676n = i8;
        }

        @Override // p405r5.InterfaceC7139c
        /* JADX INFO: renamed from: e */
        public int mo7258e() {
            return this.f6676n;
        }
    }

    C1544c(long j8, b bVar) {
        this.f6664a = j8;
        this.f6665b = bVar;
    }

    /* JADX INFO: renamed from: c */
    public static a m7252c() {
        return new a();
    }

    /* JADX INFO: renamed from: a */
    public long m7253a() {
        return this.f6664a;
    }

    /* JADX INFO: renamed from: b */
    public b m7254b() {
        return this.f6665b;
    }
}
