package p398q7;

import p169S6.C2363i;
import p443v7.AbstractC7642m;

/* JADX INFO: renamed from: q7.l0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7055l0 extends AbstractC6993K {

    /* JADX INFO: renamed from: p */
    private long f30745p;

    /* JADX INFO: renamed from: q */
    private boolean f30746q;

    /* JADX INFO: renamed from: r */
    private C2363i f30747r;

    /* JADX INFO: renamed from: k1 */
    public static /* synthetic */ void m33297k1(AbstractC7055l0 abstractC7055l0, boolean z8, int i8, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i8 & 1) != 0) {
            z8 = false;
        }
        abstractC7055l0.m33300j1(z8);
    }

    /* JADX INFO: renamed from: l1 */
    private final long m33298l1(boolean z8) {
        return z8 ? 4294967296L : 1L;
    }

    /* JADX INFO: renamed from: p1 */
    public static /* synthetic */ void m33299p1(AbstractC7055l0 abstractC7055l0, boolean z8, int i8, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i8 & 1) != 0) {
            z8 = false;
        }
        abstractC7055l0.m33303o1(z8);
    }

    @Override // p398q7.AbstractC6993K
    /* JADX INFO: renamed from: h1 */
    public final AbstractC6993K mo33185h1(int i8, String str) {
        AbstractC7642m.m35271a(i8);
        return AbstractC7642m.m35272b(this, str);
    }

    /* JADX INFO: renamed from: j1 */
    public final void m33300j1(boolean z8) {
        long jM33298l1 = this.f30745p - m33298l1(z8);
        this.f30745p = jM33298l1;
        if (jM33298l1 <= 0 && this.f30746q) {
            shutdown();
        }
    }

    /* JADX INFO: renamed from: m1 */
    public final void m33301m1(AbstractC7031c0 abstractC7031c0) {
        C2363i c2363i = this.f30747r;
        if (c2363i == null) {
            c2363i = new C2363i();
            this.f30747r = c2363i;
        }
        c2363i.addLast(abstractC7031c0);
    }

    /* JADX INFO: renamed from: n1 */
    protected long mo33302n1() {
        C2363i c2363i = this.f30747r;
        return (c2363i == null || c2363i.isEmpty()) ? Long.MAX_VALUE : 0L;
    }

    /* JADX INFO: renamed from: o1 */
    public final void m33303o1(boolean z8) {
        this.f30745p += m33298l1(z8);
        if (z8) {
            return;
        }
        this.f30746q = true;
    }

    /* JADX INFO: renamed from: q1 */
    public final boolean m33304q1() {
        return this.f30745p >= m33298l1(true);
    }

    /* JADX INFO: renamed from: r1 */
    public final boolean m33305r1() {
        C2363i c2363i = this.f30747r;
        if (c2363i != null) {
            return c2363i.isEmpty();
        }
        return true;
    }

    /* JADX INFO: renamed from: s1 */
    public abstract long mo33306s1();

    public abstract void shutdown();

    /* JADX INFO: renamed from: t1 */
    public final boolean m33307t1() {
        AbstractC7031c0 abstractC7031c0;
        C2363i c2363i = this.f30747r;
        if (c2363i == null || (abstractC7031c0 = (AbstractC7031c0) c2363i.m10976w()) == null) {
            return false;
        }
        abstractC7031c0.run();
        return true;
    }

    /* JADX INFO: renamed from: u1 */
    public boolean m33308u1() {
        return false;
    }
}
