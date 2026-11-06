package p216Y;

import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: Y.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2890B extends AbstractC2897I {

    /* JADX INFO: renamed from: b */
    private final Throwable f11975b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2890B(Throwable th, int i8) {
        super(i8, null);
        AbstractC6232n.m31003e(th, "readException");
        this.f11975b = th;
    }

    /* JADX INFO: renamed from: b */
    public final Throwable m13474b() {
        return this.f11975b;
    }
}
