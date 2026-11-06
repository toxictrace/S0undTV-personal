package p398q7;

import p443v7.AbstractC7625O;
import p443v7.C7615E;

/* JADX INFO: renamed from: q7.Y0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7021Y0 {

    /* JADX INFO: renamed from: a */
    public static final C7021Y0 f30711a = new C7021Y0();

    /* JADX INFO: renamed from: b */
    private static final ThreadLocal f30712b = AbstractC7625O.m35208a(new C7615E("ThreadLocalEventLoop"));

    private C7021Y0() {
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC7055l0 m33230a() {
        return (AbstractC7055l0) f30712b.get();
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC7055l0 m33231b() {
        ThreadLocal threadLocal = f30712b;
        AbstractC7055l0 abstractC7055l0 = (AbstractC7055l0) threadLocal.get();
        if (abstractC7055l0 != null) {
            return abstractC7055l0;
        }
        AbstractC7055l0 abstractC7055l0M33341a = AbstractC7061o0.m33341a();
        threadLocal.set(abstractC7055l0M33341a);
        return abstractC7055l0M33341a;
    }

    /* JADX INFO: renamed from: c */
    public final void m33232c() {
        f30712b.set(null);
    }

    /* JADX INFO: renamed from: d */
    public final void m33233d(AbstractC7055l0 abstractC7055l0) {
        f30712b.set(abstractC7055l0);
    }
}
