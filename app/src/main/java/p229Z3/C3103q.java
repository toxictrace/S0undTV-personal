package p229Z3;

import android.app.Activity;
import p211X3.C2835b;
import p211X3.C2843j;
import p239a4.AbstractC3261n;
import p408s.C7162b;

/* JADX INFO: renamed from: Z3.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3103q extends AbstractDialogInterfaceOnCancelListenerC3082Y {

    /* JADX INFO: renamed from: s */
    private final C7162b f12822s;

    /* JADX INFO: renamed from: t */
    private final C3091e f12823t;

    C3103q(InterfaceC3094h interfaceC3094h, C3091e c3091e, C2843j c2843j) {
        super(interfaceC3094h, c2843j);
        this.f12822s = new C7162b();
        this.f12823t = c3091e;
        this.f12810n.mo14093n("ConnectionlessLifecycleHelper", this);
    }

    /* JADX INFO: renamed from: u */
    public static void m14179u(Activity activity, C3091e c3091e, C3086b c3086b) {
        InterfaceC3094h interfaceC3094hM14159d = AbstractC3093g.m14159d(activity);
        C3103q c3103q = (C3103q) interfaceC3094hM14159d.mo14091g("ConnectionlessLifecycleHelper", C3103q.class);
        if (c3103q == null) {
            c3103q = new C3103q(interfaceC3094hM14159d, c3091e, C2843j.m13351m());
        }
        AbstractC3261n.m14644k(c3086b, "ApiKey cannot be null");
        c3103q.f12822s.add(c3086b);
        c3091e.m14147a(c3103q);
    }

    /* JADX INFO: renamed from: v */
    private final void m14180v() {
        if (this.f12822s.isEmpty()) {
            return;
        }
        this.f12823t.m14147a(this);
    }

    @Override // p229Z3.AbstractC3093g
    /* JADX INFO: renamed from: h */
    public final void mo14163h() {
        super.mo14163h();
        m14180v();
    }

    @Override // p229Z3.AbstractDialogInterfaceOnCancelListenerC3082Y, p229Z3.AbstractC3093g
    /* JADX INFO: renamed from: j */
    public final void mo14085j() {
        super.mo14085j();
        m14180v();
    }

    @Override // p229Z3.AbstractDialogInterfaceOnCancelListenerC3082Y, p229Z3.AbstractC3093g
    /* JADX INFO: renamed from: k */
    public final void mo14086k() {
        super.mo14086k();
        this.f12823t.m14148b(this);
    }

    @Override // p229Z3.AbstractDialogInterfaceOnCancelListenerC3082Y
    /* JADX INFO: renamed from: m */
    protected final void mo14087m(C2835b c2835b, int i8) {
        this.f12823t.m14144B(c2835b, i8);
    }

    @Override // p229Z3.AbstractDialogInterfaceOnCancelListenerC3082Y
    /* JADX INFO: renamed from: n */
    protected final void mo14088n() {
        this.f12823t.m14145C();
    }

    /* JADX INFO: renamed from: t */
    final C7162b m14181t() {
        return this.f12822s;
    }
}
