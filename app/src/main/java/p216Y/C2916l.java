package p216Y;

import p160R6.C2280l;
import p305g7.AbstractC6232n;
import p425t7.AbstractC7377D;
import p425t7.InterfaceC7384e;
import p425t7.InterfaceC7401v;

/* JADX INFO: renamed from: Y.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2916l {

    /* JADX INFO: renamed from: a */
    private final InterfaceC7401v f12194a;

    public C2916l() {
        C2901M c2901m = C2901M.f12014b;
        AbstractC6232n.m31001c(c2901m, "null cannot be cast to non-null type androidx.datastore.core.State<T of androidx.datastore.core.DataStoreInMemoryCache>");
        this.f12194a = AbstractC7377D.m34718a(c2901m);
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC2897I m13576a() {
        return (AbstractC2897I) this.f12194a.getValue();
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC7384e m13577b() {
        return this.f12194a;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    /* JADX INFO: renamed from: c */
    public final AbstractC2897I m13578c(AbstractC2897I abstractC2897I) {
        Object value;
        AbstractC2897I abstractC2897I2;
        AbstractC6232n.m31003e(abstractC2897I, "newState");
        InterfaceC7401v interfaceC7401v = this.f12194a;
        do {
            value = interfaceC7401v.getValue();
            abstractC2897I2 = (AbstractC2897I) value;
            if (abstractC2897I2 instanceof C2890B ? true : AbstractC6232n.m30999a(abstractC2897I2, C2901M.f12014b)) {
                abstractC2897I2 = abstractC2897I;
            } else if (abstractC2897I2 instanceof C2910f) {
                if (abstractC2897I.m13498a() > abstractC2897I2.m13498a()) {
                    abstractC2897I2 = abstractC2897I;
                }
            } else if (!(abstractC2897I2 instanceof C2922r)) {
                throw new C2280l();
            }
        } while (!interfaceC7401v.mo34713d(value, abstractC2897I2));
        return abstractC2897I2;
    }
}
