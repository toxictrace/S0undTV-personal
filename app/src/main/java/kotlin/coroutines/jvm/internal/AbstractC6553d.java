package kotlin.coroutines.jvm.internal;

import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2718f;
import p205W6.InterfaceC2721i;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: kotlin.coroutines.jvm.internal.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6553d extends AbstractC6550a {
    private final InterfaceC2721i _context;
    private transient InterfaceC2717e intercepted;

    public AbstractC6553d(InterfaceC2717e interfaceC2717e, InterfaceC2721i interfaceC2721i) {
        super(interfaceC2717e);
        this._context = interfaceC2721i;
    }

    @Override // p205W6.InterfaceC2717e
    public InterfaceC2721i getContext() {
        InterfaceC2721i interfaceC2721i = this._context;
        AbstractC6232n.m31000b(interfaceC2721i);
        return interfaceC2721i;
    }

    public final InterfaceC2717e intercepted() {
        InterfaceC2717e interfaceC2717eMo12795d0 = this.intercepted;
        if (interfaceC2717eMo12795d0 == null) {
            InterfaceC2718f interfaceC2718f = (InterfaceC2718f) getContext().mo10367c(InterfaceC2718f.f11419a);
            if (interfaceC2718f == null || (interfaceC2717eMo12795d0 = interfaceC2718f.mo12795d0(this)) == null) {
                interfaceC2717eMo12795d0 = this;
            }
            this.intercepted = interfaceC2717eMo12795d0;
        }
        return interfaceC2717eMo12795d0;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
    protected void releaseIntercepted() {
        InterfaceC2717e interfaceC2717e = this.intercepted;
        if (interfaceC2717e != null && interfaceC2717e != this) {
            InterfaceC2721i.b bVarMo10367c = getContext().mo10367c(InterfaceC2718f.f11419a);
            AbstractC6232n.m31000b(bVarMo10367c);
            ((InterfaceC2718f) bVarMo10367c).mo12796k0(interfaceC2717e);
        }
        this.intercepted = C6552c.f28846n;
    }

    public AbstractC6553d(InterfaceC2717e interfaceC2717e) {
        this(interfaceC2717e, interfaceC2717e != null ? interfaceC2717e.getContext() : null);
    }
}
