package p461x7;

import java.util.concurrent.Executor;
import p205W6.InterfaceC2721i;
import p398q7.AbstractC7069s0;

/* JADX INFO: renamed from: x7.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7820f extends AbstractC7069s0 {

    /* JADX INFO: renamed from: q */
    private final int f34066q;

    /* JADX INFO: renamed from: r */
    private final int f34067r;

    /* JADX INFO: renamed from: s */
    private final long f34068s;

    /* JADX INFO: renamed from: t */
    private final String f34069t;

    /* JADX INFO: renamed from: u */
    private ExecutorC7815a f34070u = m36498k1();

    public AbstractC7820f(int i8, int i9, long j8, String str) {
        this.f34066q = i8;
        this.f34067r = i9;
        this.f34068s = j8;
        this.f34069t = str;
    }

    /* JADX INFO: renamed from: k1 */
    private final ExecutorC7815a m36498k1() {
        return new ExecutorC7815a(this.f34066q, this.f34067r, this.f34068s, this.f34069t);
    }

    @Override // p398q7.AbstractC6993K
    /* JADX INFO: renamed from: d1 */
    public void mo21992d1(InterfaceC2721i interfaceC2721i, Runnable runnable) {
        ExecutorC7815a.m36456J(this.f34070u, runnable, false, false, 6, null);
    }

    @Override // p398q7.AbstractC6993K
    /* JADX INFO: renamed from: e1 */
    public void mo33183e1(InterfaceC2721i interfaceC2721i, Runnable runnable) {
        ExecutorC7815a.m36456J(this.f34070u, runnable, false, true, 2, null);
    }

    @Override // p398q7.AbstractC7069s0
    /* JADX INFO: renamed from: j1 */
    public Executor mo33384j1() {
        return this.f34070u;
    }

    /* JADX INFO: renamed from: l1 */
    public final void m36499l1(Runnable runnable, boolean z8, boolean z9) {
        this.f34070u.m36474v(runnable, z8, z9);
    }
}
