package p289f1;

import p010B0.C0118I;
import p226Z0.InterfaceC3010Z;
import p463y0.C7849G;

/* JADX INFO: renamed from: f1.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC6059e {

    /* JADX INFO: renamed from: a */
    protected final InterfaceC3010Z f27188a;

    /* JADX INFO: renamed from: f1.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends C7849G {
        public a(String str) {
            super(str, null, false, 1);
        }
    }

    protected AbstractC6059e(InterfaceC3010Z interfaceC3010Z) {
        this.f27188a = interfaceC3010Z;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m30564a(C0118I c0118i, long j8) {
        return mo30542b(c0118i) && mo30543c(c0118i, j8);
    }

    /* JADX INFO: renamed from: b */
    protected abstract boolean mo30542b(C0118I c0118i);

    /* JADX INFO: renamed from: c */
    protected abstract boolean mo30543c(C0118I c0118i, long j8);
}
