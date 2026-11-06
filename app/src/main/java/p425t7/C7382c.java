package p425t7;

import p160R6.C2267A;
import p205W6.C2722j;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6226h;
import p416s7.EnumC7269a;
import p416s7.InterfaceC7290v;
import p434u7.AbstractC7460e;

/* JADX INFO: renamed from: t7.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
class C7382c extends AbstractC7460e {

    /* JADX INFO: renamed from: q */
    private final InterfaceC6127p f31931q;

    public /* synthetic */ C7382c(InterfaceC6127p interfaceC6127p, InterfaceC2721i interfaceC2721i, int i8, EnumC7269a enumC7269a, int i9, AbstractC6226h abstractC6226h) {
        this(interfaceC6127p, (i9 & 2) != 0 ? C2722j.f11421n : interfaceC2721i, (i9 & 4) != 0 ? -2 : i8, (i9 & 8) != 0 ? EnumC7269a.SUSPEND : enumC7269a);
    }

    /* JADX INFO: renamed from: l */
    static /* synthetic */ Object m34731l(C7382c c7382c, InterfaceC7290v interfaceC7290v, InterfaceC2717e interfaceC2717e) {
        Object objInvoke = c7382c.f31931q.invoke(interfaceC7290v, interfaceC2717e);
        return objInvoke == AbstractC2870b.m13422e() ? objInvoke : C2267A.f9604a;
    }

    @Override // p434u7.AbstractC7460e
    /* JADX INFO: renamed from: g */
    protected Object mo34729g(InterfaceC7290v interfaceC7290v, InterfaceC2717e interfaceC2717e) {
        return m34731l(this, interfaceC7290v, interfaceC2717e);
    }

    @Override // p434u7.AbstractC7460e
    /* JADX INFO: renamed from: h */
    protected AbstractC7460e mo34730h(InterfaceC2721i interfaceC2721i, int i8, EnumC7269a enumC7269a) {
        return new C7382c(this.f31931q, interfaceC2721i, i8, enumC7269a);
    }

    @Override // p434u7.AbstractC7460e
    public String toString() {
        return "block[" + this.f31931q + "] -> " + super.toString();
    }

    public C7382c(InterfaceC6127p interfaceC6127p, InterfaceC2721i interfaceC2721i, int i8, EnumC7269a enumC7269a) {
        super(interfaceC2721i, i8, enumC7269a);
        this.f31931q = interfaceC6127p;
    }
}
