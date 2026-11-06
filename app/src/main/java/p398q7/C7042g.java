package p398q7;

import java.util.concurrent.locks.LockSupport;
import p205W6.InterfaceC2721i;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: q7.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C7042g extends AbstractC7024a {

    /* JADX INFO: renamed from: q */
    private final Thread f30735q;

    /* JADX INFO: renamed from: r */
    private final AbstractC7055l0 f30736r;

    public C7042g(InterfaceC2721i interfaceC2721i, Thread thread, AbstractC7055l0 abstractC7055l0) {
        super(interfaceC2721i, true, true);
        this.f30735q = thread;
        this.f30736r = abstractC7055l0;
    }

    @Override // p398q7.C6988H0
    /* JADX INFO: renamed from: A */
    protected void mo33117A(Object obj) {
        if (AbstractC6232n.m30999a(Thread.currentThread(), this.f30735q)) {
            return;
        }
        Thread thread = this.f30735q;
        AbstractC7030c.m33249a();
        LockSupport.unpark(thread);
    }

    /* JADX INFO: renamed from: V0 */
    public final Object m33281V0() throws Throwable {
        AbstractC7030c.m33249a();
        try {
            AbstractC7055l0 abstractC7055l0 = this.f30736r;
            if (abstractC7055l0 != null) {
                AbstractC7055l0.m33299p1(abstractC7055l0, false, 1, null);
            }
            while (true) {
                try {
                    AbstractC7055l0 abstractC7055l1 = this.f30736r;
                    long jMo33306s1 = abstractC7055l1 != null ? abstractC7055l1.mo33306s1() : Long.MAX_VALUE;
                    if (mo33049k()) {
                        break;
                    }
                    AbstractC7030c.m33249a();
                    LockSupport.parkNanos(this, jMo33306s1);
                    if (Thread.interrupted()) {
                        m33119D(new InterruptedException());
                    }
                } catch (Throwable th) {
                    AbstractC7055l0 abstractC7055l2 = this.f30736r;
                    if (abstractC7055l2 != null) {
                        AbstractC7055l0.m33297k1(abstractC7055l2, false, 1, null);
                    }
                    throw th;
                }
            }
            AbstractC7055l0 abstractC7055l3 = this.f30736r;
            if (abstractC7055l3 != null) {
                AbstractC7055l0.m33297k1(abstractC7055l3, false, 1, null);
            }
            AbstractC7030c.m33249a();
            Object objM33181h = AbstractC6990I0.m33181h(m33131a0());
            C6977C c6977c = objM33181h instanceof C6977C ? (C6977C) objM33181h : null;
            if (c6977c == null) {
                return objM33181h;
            }
            throw c6977c.f30664a;
        } catch (Throwable th2) {
            AbstractC7030c.m33249a();
            throw th2;
        }
    }

    @Override // p398q7.C6988H0
    /* JADX INFO: renamed from: j0 */
    protected boolean mo33136j0() {
        return true;
    }
}
