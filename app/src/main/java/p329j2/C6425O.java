package p329j2;

import androidx.work.WorkerParameters;
import p305g7.AbstractC6232n;
import p411s2.RunnableC7196D;
import p420t2.InterfaceC7330c;

/* JADX INFO: renamed from: j2.O */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6425O implements InterfaceC6423M {

    /* JADX INFO: renamed from: a */
    private final C6457t f28392a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC7330c f28393b;

    public C6425O(C6457t c6457t, InterfaceC7330c interfaceC7330c) {
        AbstractC6232n.m31003e(c6457t, "processor");
        AbstractC6232n.m31003e(interfaceC7330c, "workTaskExecutor");
        this.f28392a = c6457t;
        this.f28393b = interfaceC7330c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m31561g(C6425O c6425o, C6462y c6462y, WorkerParameters.C4191a c4191a) throws Throwable {
        c6425o.f28392a.m31661p(c6462y, c4191a);
    }

    @Override // p329j2.InterfaceC6423M
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo31555a(C6462y c6462y, int i8) {
        AbstractC6422L.m31554c(this, c6462y, i8);
    }

    @Override // p329j2.InterfaceC6423M
    /* JADX INFO: renamed from: b */
    public void mo31556b(final C6462y c6462y, final WorkerParameters.C4191a c4191a) {
        AbstractC6232n.m31003e(c6462y, "workSpecId");
        this.f28393b.mo34564d(new Runnable() { // from class: j2.N
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                C6425O.m31561g(this.f28389n, c6462y, c4191a);
            }
        });
    }

    @Override // p329j2.InterfaceC6423M
    /* JADX INFO: renamed from: c */
    public void mo31557c(C6462y c6462y, int i8) {
        AbstractC6232n.m31003e(c6462y, "workSpecId");
        this.f28393b.mo34564d(new RunnableC7196D(this.f28392a, c6462y, false, i8));
    }

    @Override // p329j2.InterfaceC6423M
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void mo31558d(C6462y c6462y) {
        AbstractC6422L.m31552a(this, c6462y);
    }

    @Override // p329j2.InterfaceC6423M
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void mo31559e(C6462y c6462y) {
        AbstractC6422L.m31553b(this, c6462y);
    }
}
