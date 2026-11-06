package p443v7;

import p205W6.InterfaceC2721i;
import p398q7.AbstractC6993K;
import p398q7.AbstractC7014V;
import p398q7.InterfaceC7020Y;
import p398q7.InterfaceC7046h0;
import p398q7.InterfaceC7058n;

/* JADX INFO: renamed from: v7.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7652w extends AbstractC6993K implements InterfaceC7020Y {

    /* JADX INFO: renamed from: p */
    private final /* synthetic */ InterfaceC7020Y f32906p;

    /* JADX INFO: renamed from: q */
    private final AbstractC6993K f32907q;

    /* JADX INFO: renamed from: r */
    private final String f32908r;

    /* JADX WARN: Multi-variable type inference failed */
    public C7652w(AbstractC6993K abstractC6993K, String str) {
        InterfaceC7020Y interfaceC7020Y = abstractC6993K instanceof InterfaceC7020Y ? (InterfaceC7020Y) abstractC6993K : null;
        this.f32906p = interfaceC7020Y == null ? AbstractC7014V.m33217a() : interfaceC7020Y;
        this.f32907q = abstractC6993K;
        this.f32908r = str;
    }

    @Override // p398q7.InterfaceC7020Y
    /* JADX INFO: renamed from: O */
    public void mo33228O(long j8, InterfaceC7058n interfaceC7058n) {
        this.f32906p.mo33228O(j8, interfaceC7058n);
    }

    @Override // p398q7.InterfaceC7020Y
    /* JADX INFO: renamed from: Z */
    public InterfaceC7046h0 mo33214Z(long j8, Runnable runnable, InterfaceC2721i interfaceC2721i) {
        return this.f32906p.mo33214Z(j8, runnable, interfaceC2721i);
    }

    @Override // p398q7.AbstractC6993K
    /* JADX INFO: renamed from: d1 */
    public void mo21992d1(InterfaceC2721i interfaceC2721i, Runnable runnable) {
        this.f32907q.mo21992d1(interfaceC2721i, runnable);
    }

    @Override // p398q7.AbstractC6993K
    /* JADX INFO: renamed from: e1 */
    public void mo33183e1(InterfaceC2721i interfaceC2721i, Runnable runnable) {
        this.f32907q.mo33183e1(interfaceC2721i, runnable);
    }

    @Override // p398q7.AbstractC6993K
    /* JADX INFO: renamed from: f1 */
    public boolean mo21993f1(InterfaceC2721i interfaceC2721i) {
        return this.f32907q.mo21993f1(interfaceC2721i);
    }

    @Override // p398q7.AbstractC6993K
    public String toString() {
        return this.f32908r;
    }
}
