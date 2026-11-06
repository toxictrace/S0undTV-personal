package p294f6;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import p141P5.AbstractC1989p;
import p141P5.C1986m;
import p141P5.C1990q;
import p141P5.EnumC1974a;
import p141P5.EnumC1978e;
import p204W5.C2697a;

/* JADX INFO: renamed from: f6.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6102q extends AbstractC6103r {

    /* JADX INFO: renamed from: b */
    private static final AbstractC6110y[] f27269b = new AbstractC6110y[0];

    /* JADX INFO: renamed from: a */
    private final AbstractC6110y[] f27270a;

    public C6102q(Map map) {
        Collection collection = map == null ? null : (Collection) map.get(EnumC1978e.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(EnumC1974a.EAN_13)) {
                arrayList.add(new C6094i());
            } else if (collection.contains(EnumC1974a.UPC_A)) {
                arrayList.add(new C6105t());
            }
            if (collection.contains(EnumC1974a.EAN_8)) {
                arrayList.add(new C6096k());
            }
            if (collection.contains(EnumC1974a.UPC_E)) {
                arrayList.add(new C6084A());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new C6094i());
            arrayList.add(new C6096k());
            arrayList.add(new C6084A());
        }
        this.f27270a = (AbstractC6110y[]) arrayList.toArray(f27269b);
    }

    @Override // p294f6.AbstractC6103r
    /* JADX INFO: renamed from: c */
    public C1990q mo30644c(int i8, C2697a c2697a, Map map) throws C1986m {
        int[] iArrM30712p = AbstractC6110y.m30712p(c2697a);
        for (AbstractC6110y abstractC6110y : this.f27270a) {
            try {
                C1990q c1990qMo30697m = abstractC6110y.mo30697m(i8, c2697a, iArrM30712p, map);
                boolean z8 = c1990qMo30697m.m9439b() == EnumC1974a.EAN_13 && c1990qMo30697m.m9443f().charAt(0) == '0';
                Collection collection = map == null ? null : (Collection) map.get(EnumC1978e.POSSIBLE_FORMATS);
                boolean z9 = collection == null || collection.contains(EnumC1974a.UPC_A);
                if (!z8 || !z9) {
                    return c1990qMo30697m;
                }
                C1990q c1990q = new C1990q(c1990qMo30697m.m9443f().substring(1), c1990qMo30697m.m9440c(), c1990qMo30697m.m9442e(), EnumC1974a.UPC_A);
                c1990q.m9444g(c1990qMo30697m.m9441d());
                return c1990q;
            } catch (AbstractC1989p unused) {
            }
        }
        throw C1986m.m9436a();
    }

    @Override // p294f6.AbstractC6103r, p141P5.InterfaceC1988o
    public void reset() {
        for (AbstractC6110y abstractC6110y : this.f27270a) {
            abstractC6110y.reset();
        }
    }
}
