package p155R1;

import p237a2.InterfaceC3149h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: R1.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2229h extends AbstractC2211J {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2229h(AbstractC2246y abstractC2246y) {
        super(abstractC2246y);
        AbstractC6232n.m31003e(abstractC2246y, "database");
    }

    /* JADX INFO: renamed from: j */
    protected abstract void mo10512j(InterfaceC3149h interfaceC3149h, Object obj);

    /* JADX INFO: renamed from: k */
    public final int m10513k(Object obj) {
        InterfaceC3149h interfaceC3149hM10415b = m10415b();
        try {
            mo10512j(interfaceC3149hM10415b, obj);
            return interfaceC3149hM10415b.mo12255G();
        } finally {
            m10418h(interfaceC3149hM10415b);
        }
    }
}
