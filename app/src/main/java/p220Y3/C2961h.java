package p220Y3;

import p211X3.C2837d;

/* JADX INFO: renamed from: Y3.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2961h extends UnsupportedOperationException {

    /* JADX INFO: renamed from: n */
    private final C2837d f12427n;

    public C2961h(C2837d c2837d) {
        this.f12427n = c2837d;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return "Missing ".concat(String.valueOf(this.f12427n));
    }
}
