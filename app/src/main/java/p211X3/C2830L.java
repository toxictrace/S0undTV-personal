package p211X3;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: X3.L */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2830L extends C2832N {

    /* JADX INFO: renamed from: f */
    private final Callable f11863f;

    /* synthetic */ C2830L(Callable callable, AbstractC2831M abstractC2831M) {
        super();
        this.f11863f = callable;
    }

    @Override // p211X3.C2832N
    /* JADX INFO: renamed from: a */
    final String mo13328a() {
        try {
            return (String) this.f11863f.call();
        } catch (Exception e9) {
            throw new RuntimeException(e9);
        }
    }
}
