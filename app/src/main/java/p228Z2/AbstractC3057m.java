package p228Z2;

import p174T2.InterfaceC2453x;
import p366n3.AbstractC6725k;

/* JADX INFO: renamed from: Z2.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3057m implements InterfaceC2453x {

    /* JADX INFO: renamed from: n */
    protected final Object f12717n;

    public AbstractC3057m(Object obj) {
        this.f12717n = AbstractC6725k.m32302e(obj);
    }

    @Override // p174T2.InterfaceC2453x
    /* JADX INFO: renamed from: c */
    public final int mo10140c() {
        return 1;
    }

    @Override // p174T2.InterfaceC2453x
    /* JADX INFO: renamed from: d */
    public Class mo10141d() {
        return this.f12717n.getClass();
    }

    @Override // p174T2.InterfaceC2453x
    public final Object get() {
        return this.f12717n;
    }

    @Override // p174T2.InterfaceC2453x
    /* JADX INFO: renamed from: b */
    public void mo10139b() {
    }
}
