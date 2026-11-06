package p320i2;

/* JADX INFO: renamed from: i2.N */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC6309N {
    ENQUEUED,
    RUNNING,
    SUCCEEDED,
    FAILED,
    BLOCKED,
    CANCELLED;

    /* JADX INFO: renamed from: f */
    public final boolean m31237f() {
        return this == SUCCEEDED || this == FAILED || this == CANCELLED;
    }
}
