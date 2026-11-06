package p425t7;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.jvm.internal.AbstractC6557h;
import p118N0.AbstractC1725j;
import p160R6.C2267A;
import p160R6.C2283o;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p305g7.AbstractC6232n;
import p398q7.C7062p;
import p434u7.AbstractC7458c;
import p434u7.AbstractC7459d;
import p443v7.AbstractC7633d;

/* JADX INFO: renamed from: t7.E */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C7378E extends AbstractC7459d {

    /* JADX INFO: renamed from: a */
    private final AtomicReference f31920a = new AtomicReference(null);

    @Override // p434u7.AbstractC7459d
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo34706a(C7376C c7376c) {
        if (AbstractC7633d.m35242a(this.f31920a) != null) {
            return false;
        }
        AbstractC7633d.m35243b(this.f31920a, AbstractC7377D.f31918a);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final Object m34724e(InterfaceC2717e interfaceC2717e) {
        C7062p c7062p = new C7062p(AbstractC2870b.m13420c(interfaceC2717e), 1);
        c7062p.m33365G();
        if (!AbstractC1725j.m8233a(this.f31920a, AbstractC7377D.f31918a, c7062p)) {
            C2283o.a aVar = C2283o.f9622o;
            c7062p.resumeWith(C2283o.m10694b(C2267A.f9604a));
        }
        Object objM33363A = c7062p.m33363A();
        if (objM33363A == AbstractC2870b.m13422e()) {
            AbstractC6557h.m32030c(interfaceC2717e);
        }
        return objM33363A == AbstractC2870b.m13422e() ? objM33363A : C2267A.f9604a;
    }

    @Override // p434u7.AbstractC7459d
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public InterfaceC2717e[] mo34707b(C7376C c7376c) {
        AbstractC7633d.m35243b(this.f31920a, null);
        return AbstractC7458c.f32472a;
    }

    /* JADX INFO: renamed from: g */
    public final void m34726g() {
        AtomicReference atomicReference = this.f31920a;
        while (true) {
            Object objM35242a = AbstractC7633d.m35242a(atomicReference);
            if (objM35242a == null || objM35242a == AbstractC7377D.f31919b) {
                return;
            }
            if (objM35242a == AbstractC7377D.f31918a) {
                if (AbstractC1725j.m8233a(this.f31920a, objM35242a, AbstractC7377D.f31919b)) {
                    return;
                }
            } else if (AbstractC1725j.m8233a(this.f31920a, objM35242a, AbstractC7377D.f31918a)) {
                C2283o.a aVar = C2283o.f9622o;
                ((C7062p) objM35242a).resumeWith(C2283o.m10694b(C2267A.f9604a));
                return;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m34727h() {
        Object andSet = this.f31920a.getAndSet(AbstractC7377D.f31918a);
        AbstractC6232n.m31000b(andSet);
        return andSet == AbstractC7377D.f31919b;
    }
}
