package p085J3;

/* JADX INFO: renamed from: J3.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1294g {

    /* JADX INFO: renamed from: J3.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum a {
        OK,
        TRANSIENT_ERROR,
        FATAL_ERROR,
        INVALID_PAYLOAD
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC1294g m5566a() {
        return new C1289b(a.FATAL_ERROR, -1L);
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC1294g m5567d() {
        return new C1289b(a.INVALID_PAYLOAD, -1L);
    }

    /* JADX INFO: renamed from: e */
    public static AbstractC1294g m5568e(long j8) {
        return new C1289b(a.OK, j8);
    }

    /* JADX INFO: renamed from: f */
    public static AbstractC1294g m5569f() {
        return new C1289b(a.TRANSIENT_ERROR, -1L);
    }

    /* JADX INFO: renamed from: b */
    public abstract long mo5558b();

    /* JADX INFO: renamed from: c */
    public abstract a mo5559c();
}
