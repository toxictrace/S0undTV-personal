package p398q7;

import java.util.concurrent.CancellationException;
import p205W6.AbstractC2713a;
import p295f7.InterfaceC6123l;

/* JADX INFO: renamed from: q7.N0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7000N0 extends AbstractC2713a implements InterfaceC6976B0 {

    /* JADX INFO: renamed from: o */
    public static final C7000N0 f30695o = new C7000N0();

    private C7000N0() {
        super(InterfaceC6976B0.f30661l);
    }

    @Override // p398q7.InterfaceC6976B0
    /* JADX INFO: renamed from: A0 */
    public InterfaceC7072u mo33045A0(InterfaceC7076w interfaceC7076w) {
        return C7002O0.f30696n;
    }

    @Override // p398q7.InterfaceC6976B0
    /* JADX INFO: renamed from: J */
    public InterfaceC7046h0 mo33046J(boolean z8, boolean z9, InterfaceC6123l interfaceC6123l) {
        return C7002O0.f30696n;
    }

    @Override // p398q7.InterfaceC6976B0
    /* JADX INFO: renamed from: V */
    public CancellationException mo33047V() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // p398q7.InterfaceC6976B0
    /* JADX INFO: renamed from: a */
    public boolean mo33048a() {
        return true;
    }

    @Override // p398q7.InterfaceC6976B0
    public boolean isCancelled() {
        return false;
    }

    @Override // p398q7.InterfaceC6976B0
    public boolean start() {
        return false;
    }

    public String toString() {
        return "NonCancellable";
    }

    @Override // p398q7.InterfaceC6976B0
    /* JADX INFO: renamed from: y0 */
    public InterfaceC7046h0 mo33051y0(InterfaceC6123l interfaceC6123l) {
        return C7002O0.f30696n;
    }

    @Override // p398q7.InterfaceC6976B0
    /* JADX INFO: renamed from: m */
    public void mo33050m(CancellationException cancellationException) {
    }
}
