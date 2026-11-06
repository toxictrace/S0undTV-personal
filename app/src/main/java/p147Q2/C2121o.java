package p147Q2;

import p174T2.InterfaceC2449t;
import p260c3.AbstractC4338j;

/* JADX INFO: renamed from: Q2.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2121o extends AbstractC4338j implements InterfaceC2449t {
    public C2121o(C2119m c2119m) {
        super(c2119m);
    }

    @Override // p260c3.AbstractC4338j, p174T2.InterfaceC2449t
    /* JADX INFO: renamed from: a */
    public void mo10138a() {
        ((C2119m) this.f20232n).m10128e().prepareToDraw();
    }

    @Override // p174T2.InterfaceC2453x
    /* JADX INFO: renamed from: b */
    public void mo10139b() {
        ((C2119m) this.f20232n).stop();
        ((C2119m) this.f20232n).m10133l();
    }

    @Override // p174T2.InterfaceC2453x
    /* JADX INFO: renamed from: c */
    public int mo10140c() {
        return ((C2119m) this.f20232n).m10131i();
    }

    @Override // p174T2.InterfaceC2453x
    /* JADX INFO: renamed from: d */
    public Class mo10141d() {
        return C2119m.class;
    }
}
