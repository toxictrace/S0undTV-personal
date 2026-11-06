package p358m4;

/* JADX INFO: renamed from: m4.K */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC6637K {
    GOOGLE_ANALYTICS(0),
    GOOGLE_SIGNAL(1),
    SGTM(2),
    SGTM_CLIENT(3),
    GOOGLE_SIGNAL_PENDING(4),
    UNKNOWN(99);


    /* JADX INFO: renamed from: n */
    private final int f29322n;

    EnumC6637K(int i8) {
        this.f29322n = i8;
    }

    /* JADX INFO: renamed from: b */
    public static EnumC6637K m32159b(int i8) {
        for (EnumC6637K enumC6637K : values()) {
            if (enumC6637K.f29322n == i8) {
                return enumC6637K;
            }
        }
        return UNKNOWN;
    }

    /* JADX INFO: renamed from: a */
    public final int m32160a() {
        return this.f29322n;
    }
}
