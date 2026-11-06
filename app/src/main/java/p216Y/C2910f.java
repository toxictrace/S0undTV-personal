package p216Y;

/* JADX INFO: renamed from: Y.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2910f extends AbstractC2897I {

    /* JADX INFO: renamed from: b */
    private final Object f12023b;

    /* JADX INFO: renamed from: c */
    private final int f12024c;

    public C2910f(Object obj, int i8, int i9) {
        super(i9, null);
        this.f12023b = obj;
        this.f12024c = i8;
    }

    /* JADX INFO: renamed from: b */
    public final void m13513b() {
        Object obj = this.f12023b;
        if ((obj != null ? obj.hashCode() : 0) != this.f12024c) {
            throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
        }
    }

    /* JADX INFO: renamed from: c */
    public final Object m13514c() {
        return this.f12023b;
    }
}
