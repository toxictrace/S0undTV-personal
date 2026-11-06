package p398q7;

import p160R6.AbstractC2287s;
import p160R6.C2267A;
import p160R6.C2282n;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2718f;
import p205W6.InterfaceC2721i;
import p443v7.AbstractC7622L;
import p443v7.C7611A;

/* JADX INFO: renamed from: q7.d1 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7035d1 extends C7611A {

    /* JADX INFO: renamed from: r */
    private final ThreadLocal f30721r;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public C7035d1(InterfaceC2721i interfaceC2721i, InterfaceC2717e interfaceC2717e) {
        C7038e1 c7038e1 = C7038e1.f30731n;
        super(interfaceC2721i.mo10367c(c7038e1) == null ? interfaceC2721i.mo10364W0(c7038e1) : interfaceC2721i, interfaceC2717e);
        this.f30721r = new ThreadLocal();
        if (interfaceC2717e.getContext().mo10367c(InterfaceC2718f.f11419a) instanceof AbstractC6993K) {
            return;
        }
        Object objM35207i = AbstractC7622L.m35207i(interfaceC2721i, null);
        AbstractC7622L.m35204f(interfaceC2721i, objM35207i);
        m33264Z0(interfaceC2721i, objM35207i);
    }

    /* JADX INFO: renamed from: Y0 */
    private final void m33261Y0() {
        if (this.threadLocalIsSet) {
            C2282n c2282n = (C2282n) this.f30721r.get();
            if (c2282n != null) {
                AbstractC7622L.m35204f((InterfaceC2721i) c2282n.m10689a(), c2282n.m10690b());
            }
            this.f30721r.remove();
        }
    }

    @Override // p443v7.C7611A, p398q7.AbstractC7024a
    /* JADX INFO: renamed from: Q0 */
    protected void mo33237Q0(Object obj) {
        m33261Y0();
        Object objM33064a = AbstractC6981E.m33064a(obj, this.f32845q);
        InterfaceC2717e interfaceC2717e = this.f32845q;
        InterfaceC2721i context = interfaceC2717e.getContext();
        Object objM35207i = AbstractC7622L.m35207i(context, null);
        C7035d1 c7035d1M33173m = objM35207i != AbstractC7622L.f32853a ? AbstractC6989I.m33173m(interfaceC2717e, context, objM35207i) : null;
        try {
            this.f32845q.resumeWith(objM33064a);
            C2267A c2267a = C2267A.f9604a;
        } finally {
            if (c7035d1M33173m == null || c7035d1M33173m.m33263X0()) {
                AbstractC7622L.m35204f(context, objM35207i);
            }
        }
    }

    @Override // p443v7.C7611A
    /* JADX INFO: renamed from: V0 */
    public void mo33262V0() {
        m33261Y0();
    }

    /* JADX INFO: renamed from: X0 */
    public final boolean m33263X0() {
        boolean z8 = this.threadLocalIsSet && this.f30721r.get() == null;
        this.f30721r.remove();
        return !z8;
    }

    /* JADX INFO: renamed from: Z0 */
    public final void m33264Z0(InterfaceC2721i interfaceC2721i, Object obj) {
        this.threadLocalIsSet = true;
        this.f30721r.set(AbstractC2287s.m10704a(interfaceC2721i, obj));
    }
}
