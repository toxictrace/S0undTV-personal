package p434u7;

import p160R6.C2267A;
import p205W6.C2722j;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p305g7.AbstractC6226h;
import p416s7.EnumC7269a;
import p425t7.InterfaceC7384e;
import p425t7.InterfaceC7385f;

/* JADX INFO: renamed from: u7.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7463h extends AbstractC7462g {
    public /* synthetic */ C7463h(InterfaceC7384e interfaceC7384e, InterfaceC2721i interfaceC2721i, int i8, EnumC7269a enumC7269a, int i9, AbstractC6226h abstractC6226h) {
        this(interfaceC7384e, (i9 & 2) != 0 ? C2722j.f11421n : interfaceC2721i, (i9 & 4) != 0 ? -3 : i8, (i9 & 8) != 0 ? EnumC7269a.SUSPEND : enumC7269a);
    }

    @Override // p434u7.AbstractC7460e
    /* JADX INFO: renamed from: h */
    protected AbstractC7460e mo34730h(InterfaceC2721i interfaceC2721i, int i8, EnumC7269a enumC7269a) {
        return new C7463h(this.f32483q, interfaceC2721i, i8, enumC7269a);
    }

    @Override // p434u7.AbstractC7462g
    /* JADX INFO: renamed from: o */
    protected Object mo35132o(InterfaceC7385f interfaceC7385f, InterfaceC2717e interfaceC2717e) {
        Object objMo11351a = this.f32483q.mo11351a(interfaceC7385f, interfaceC2717e);
        return objMo11351a == AbstractC2870b.m13422e() ? objMo11351a : C2267A.f9604a;
    }

    public C7463h(InterfaceC7384e interfaceC7384e, InterfaceC2721i interfaceC2721i, int i8, EnumC7269a enumC7269a) {
        super(interfaceC7384e, interfaceC2721i, i8, enumC7269a);
    }
}
