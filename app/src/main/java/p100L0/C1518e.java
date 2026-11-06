package p100L0;

import java.util.List;
import p136P0.C1939b;
import p181U0.C2522q;

/* JADX INFO: renamed from: L0.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1518e implements InterfaceC1525l {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1525l f6222a;

    /* JADX INFO: renamed from: b */
    private final List f6223b;

    public C1518e(InterfaceC1525l interfaceC1525l, List list) {
        this.f6222a = interfaceC1525l;
        this.f6223b = list;
    }

    @Override // p100L0.InterfaceC1525l
    /* JADX INFO: renamed from: a */
    public C2522q.c mo7004a(C1522i c1522i, C1519f c1519f) {
        return new C1939b(this.f6222a.mo7004a(c1522i, c1519f), this.f6223b);
    }

    @Override // p100L0.InterfaceC1525l
    /* JADX INFO: renamed from: b */
    public C2522q.c mo7005b() {
        return new C1939b(this.f6222a.mo7005b(), this.f6223b);
    }
}
