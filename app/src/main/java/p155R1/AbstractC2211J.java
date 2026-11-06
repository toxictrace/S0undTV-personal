package p155R1;

import java.util.concurrent.atomic.AtomicBoolean;
import p160R6.AbstractC2276h;
import p160R6.InterfaceC2275g;
import p237a2.InterfaceC3149h;
import p295f7.InterfaceC6112a;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: R1.J */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2211J {

    /* JADX INFO: renamed from: a */
    private final AbstractC2246y f9332a;

    /* JADX INFO: renamed from: b */
    private final AtomicBoolean f9333b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC2275g f9334c;

    public AbstractC2211J(AbstractC2246y abstractC2246y) {
        AbstractC6232n.m31003e(abstractC2246y, "database");
        this.f9332a = abstractC2246y;
        this.f9333b = new AtomicBoolean(false);
        this.f9334c = AbstractC2276h.m10687b(new InterfaceC6112a() { // from class: R1.I
            @Override // p295f7.InterfaceC6112a
            /* JADX INFO: renamed from: c */
            public final Object mo1354c() {
                return AbstractC2211J.m10414i(this.f9331n);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    private final InterfaceC3149h m10411d() {
        return this.f9332a.m10582j(mo10417e());
    }

    /* JADX INFO: renamed from: f */
    private final InterfaceC3149h m10412f() {
        return (InterfaceC3149h) this.f9334c.getValue();
    }

    /* JADX INFO: renamed from: g */
    private final InterfaceC3149h m10413g(boolean z8) {
        return z8 ? m10412f() : m10411d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final InterfaceC3149h m10414i(AbstractC2211J abstractC2211J) {
        return abstractC2211J.m10411d();
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC3149h m10415b() {
        m10416c();
        return m10413g(this.f9333b.compareAndSet(false, true));
    }

    /* JADX INFO: renamed from: c */
    protected void m10416c() {
        this.f9332a.m10579g();
    }

    /* JADX INFO: renamed from: e */
    protected abstract String mo10417e();

    /* JADX INFO: renamed from: h */
    public void m10418h(InterfaceC3149h interfaceC3149h) {
        AbstractC6232n.m31003e(interfaceC3149h, "statement");
        if (interfaceC3149h == m10412f()) {
            this.f9333b.set(false);
        }
    }
}
