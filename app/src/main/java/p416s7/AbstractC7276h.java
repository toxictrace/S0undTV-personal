package p416s7;

import java.util.concurrent.CancellationException;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6123l;
import p398q7.AbstractC7024a;
import p398q7.C6978C0;
import p398q7.C6988H0;

/* JADX INFO: renamed from: s7.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7276h extends AbstractC7024a implements InterfaceC7275g {

    /* JADX INFO: renamed from: q */
    private final InterfaceC7275g f31505q;

    public AbstractC7276h(InterfaceC2721i interfaceC2721i, InterfaceC7275g interfaceC7275g, boolean z8, boolean z9) {
        super(interfaceC2721i, z8, z9);
        this.f31505q = interfaceC7275g;
    }

    @Override // p398q7.C6988H0
    /* JADX INFO: renamed from: F */
    public void mo33122F(Throwable th) {
        CancellationException cancellationExceptionM33091E0 = C6988H0.m33091E0(this, th, null, 1, null);
        this.f31505q.mo34201m(cancellationExceptionM33091E0);
        m33119D(cancellationExceptionM33091E0);
    }

    /* JADX INFO: renamed from: X0 */
    protected final InterfaceC7275g m34252X0() {
        return this.f31505q;
    }

    @Override // p416s7.InterfaceC7292x
    /* JADX INFO: renamed from: b */
    public Object mo34191b(InterfaceC2717e interfaceC2717e) {
        Object objMo34191b = this.f31505q.mo34191b(interfaceC2717e);
        AbstractC2870b.m13422e();
        return objMo34191b;
    }

    @Override // p416s7.InterfaceC7292x
    /* JADX INFO: renamed from: d */
    public Object mo34193d() {
        return this.f31505q.mo34193d();
    }

    @Override // p416s7.InterfaceC7292x
    /* JADX INFO: renamed from: f */
    public Object mo34195f(InterfaceC2717e interfaceC2717e) {
        return this.f31505q.mo34195f(interfaceC2717e);
    }

    @Override // p416s7.InterfaceC7293y
    /* JADX INFO: renamed from: g */
    public boolean mo34196g(Throwable th) {
        return this.f31505q.mo34196g(th);
    }

    @Override // p416s7.InterfaceC7293y
    /* JADX INFO: renamed from: i */
    public Object mo34197i(Object obj, InterfaceC2717e interfaceC2717e) {
        return this.f31505q.mo34197i(obj, interfaceC2717e);
    }

    @Override // p416s7.InterfaceC7292x
    public InterfaceC7277i iterator() {
        return this.f31505q.iterator();
    }

    @Override // p416s7.InterfaceC7293y
    /* JADX INFO: renamed from: j */
    public void mo34199j(InterfaceC6123l interfaceC6123l) {
        this.f31505q.mo34199j(interfaceC6123l);
    }

    @Override // p398q7.C6988H0, p398q7.InterfaceC6976B0
    /* JADX INFO: renamed from: m */
    public final void mo33050m(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new C6978C0(mo33124I(), null, this);
        }
        mo33122F(cancellationException);
    }

    @Override // p416s7.InterfaceC7293y
    /* JADX INFO: renamed from: t */
    public Object mo34205t(Object obj) {
        return this.f31505q.mo34205t(obj);
    }

    @Override // p416s7.InterfaceC7293y
    /* JADX INFO: renamed from: u */
    public boolean mo34206u() {
        return this.f31505q.mo34206u();
    }

    /* JADX INFO: renamed from: V0 */
    public final InterfaceC7275g m34251V0() {
        return this;
    }
}
