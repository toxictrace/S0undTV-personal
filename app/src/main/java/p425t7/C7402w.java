package p425t7;

import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;

/* JADX INFO: renamed from: t7.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C7402w extends AbstractC7380a {

    /* JADX INFO: renamed from: n */
    private final InterfaceC6127p f32038n;

    public C7402w(InterfaceC6127p interfaceC6127p) {
        this.f32038n = interfaceC6127p;
    }

    @Override // p425t7.AbstractC7380a
    /* JADX INFO: renamed from: e */
    public Object mo34728e(InterfaceC7385f interfaceC7385f, InterfaceC2717e interfaceC2717e) {
        Object objInvoke = this.f32038n.invoke(interfaceC7385f, interfaceC2717e);
        return objInvoke == AbstractC2870b.m13422e() ? objInvoke : C2267A.f9604a;
    }
}
