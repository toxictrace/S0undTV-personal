package p294f6;

import java.util.Map;
import p141P5.C1976c;
import p141P5.C1981h;
import p141P5.C1990q;
import p141P5.EnumC1974a;
import p204W5.C2697a;

/* JADX INFO: renamed from: f6.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6105t extends AbstractC6110y {

    /* JADX INFO: renamed from: i */
    private final AbstractC6110y f27272i = new C6094i();

    /* JADX INFO: renamed from: s */
    private static C1990q m30696s(C1990q c1990q) throws C1981h {
        String strM9443f = c1990q.m9443f();
        if (strM9443f.charAt(0) != '0') {
            throw C1981h.m9421a();
        }
        C1990q c1990q2 = new C1990q(strM9443f.substring(1), null, c1990q.m9442e(), EnumC1974a.UPC_A);
        if (c1990q.m9441d() != null) {
            c1990q2.m9444g(c1990q.m9441d());
        }
        return c1990q2;
    }

    @Override // p294f6.AbstractC6103r, p141P5.InterfaceC1988o
    /* JADX INFO: renamed from: a */
    public C1990q mo9431a(C1976c c1976c) {
        return m30696s(this.f27272i.mo9431a(c1976c));
    }

    @Override // p294f6.AbstractC6103r, p141P5.InterfaceC1988o
    /* JADX INFO: renamed from: b */
    public C1990q mo9432b(C1976c c1976c, Map map) {
        return m30696s(this.f27272i.mo9432b(c1976c, map));
    }

    @Override // p294f6.AbstractC6110y, p294f6.AbstractC6103r
    /* JADX INFO: renamed from: c */
    public C1990q mo30644c(int i8, C2697a c2697a, Map map) {
        return m30696s(this.f27272i.mo30644c(i8, c2697a, map));
    }

    @Override // p294f6.AbstractC6110y
    /* JADX INFO: renamed from: l */
    protected int mo30634l(C2697a c2697a, int[] iArr, StringBuilder sb) {
        return this.f27272i.mo30634l(c2697a, iArr, sb);
    }

    @Override // p294f6.AbstractC6110y
    /* JADX INFO: renamed from: m */
    public C1990q mo30697m(int i8, C2697a c2697a, int[] iArr, Map map) {
        return m30696s(this.f27272i.mo30697m(i8, c2697a, iArr, map));
    }

    @Override // p294f6.AbstractC6110y
    /* JADX INFO: renamed from: q */
    EnumC1974a mo30635q() {
        return EnumC1974a.UPC_A;
    }
}
