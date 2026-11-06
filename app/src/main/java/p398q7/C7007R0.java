package p398q7;

import p160R6.AbstractC2284p;
import p160R6.C2283o;

/* JADX INFO: renamed from: q7.R0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C7007R0 extends AbstractC6986G0 {

    /* JADX INFO: renamed from: r */
    private final C7062p f30704r;

    public C7007R0(C7062p c7062p) {
        this.f30704r = c7062p;
    }

    @Override // p398q7.AbstractC6986G0
    /* JADX INFO: renamed from: w */
    public boolean mo33039w() {
        return false;
    }

    @Override // p398q7.AbstractC6986G0
    /* JADX INFO: renamed from: x */
    public void mo33040x(Throwable th) {
        Object objM33131a0 = m33086v().m33131a0();
        if (objM33131a0 instanceof C6977C) {
            C7062p c7062p = this.f30704r;
            C2283o.a aVar = C2283o.f9622o;
            c7062p.resumeWith(C2283o.m10694b(AbstractC2284p.m10702a(((C6977C) objM33131a0).f30664a)));
        } else {
            C7062p c7062p2 = this.f30704r;
            C2283o.a aVar2 = C2283o.f9622o;
            c7062p2.resumeWith(C2283o.m10694b(AbstractC6990I0.m33181h(objM33131a0)));
        }
    }
}
