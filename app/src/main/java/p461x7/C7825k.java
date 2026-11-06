package p461x7;

import p205W6.InterfaceC2721i;
import p398q7.AbstractC6993K;
import p443v7.AbstractC7642m;

/* JADX INFO: renamed from: x7.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C7825k extends AbstractC6993K {

    /* JADX INFO: renamed from: p */
    public static final C7825k f34080p = new C7825k();

    private C7825k() {
    }

    @Override // p398q7.AbstractC6993K
    /* JADX INFO: renamed from: d1 */
    public void mo21992d1(InterfaceC2721i interfaceC2721i, Runnable runnable) {
        C7817c.f34064v.m36499l1(runnable, true, false);
    }

    @Override // p398q7.AbstractC6993K
    /* JADX INFO: renamed from: e1 */
    public void mo33183e1(InterfaceC2721i interfaceC2721i, Runnable runnable) {
        C7817c.f34064v.m36499l1(runnable, true, true);
    }

    @Override // p398q7.AbstractC6993K
    /* JADX INFO: renamed from: h1 */
    public AbstractC6993K mo33185h1(int i8, String str) {
        AbstractC7642m.m35271a(i8);
        return i8 >= AbstractC7824j.f34077d ? AbstractC7642m.m35272b(this, str) : super.mo33185h1(i8, str);
    }

    @Override // p398q7.AbstractC6993K
    public String toString() {
        return "Dispatchers.IO";
    }
}
