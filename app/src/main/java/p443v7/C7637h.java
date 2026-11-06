package p443v7;

import p205W6.InterfaceC2721i;

/* JADX INFO: renamed from: v7.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7637h extends RuntimeException {

    /* JADX INFO: renamed from: n */
    private final transient InterfaceC2721i f32873n;

    public C7637h(InterfaceC2721i interfaceC2721i) {
        this.f32873n = interfaceC2721i;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return String.valueOf(this.f32873n);
    }
}
