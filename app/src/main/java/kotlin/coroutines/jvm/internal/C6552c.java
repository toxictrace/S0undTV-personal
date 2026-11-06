package kotlin.coroutines.jvm.internal;

import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;

/* JADX INFO: renamed from: kotlin.coroutines.jvm.internal.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6552c implements InterfaceC2717e {

    /* JADX INFO: renamed from: n */
    public static final C6552c f28846n = new C6552c();

    private C6552c() {
    }

    @Override // p205W6.InterfaceC2717e
    public InterfaceC2721i getContext() {
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override // p205W6.InterfaceC2717e
    public void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete");
    }

    public String toString() {
        return "This continuation is already complete";
    }
}
