package p221Y4;

import p033D5.InterfaceC0350a;
import p273d5.C5884p;
import p432u5.InterfaceC7432a;
import p432u5.InterfaceC7433b;

/* JADX INFO: renamed from: Y4.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2974l {

    /* JADX INFO: renamed from: a */
    private final InterfaceC7432a f12447a;

    public C2974l(InterfaceC7432a interfaceC7432a) {
        this.f12447a = interfaceC7432a;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m13771a(C2967e c2967e, InterfaceC7433b interfaceC7433b) {
        ((InterfaceC0350a) interfaceC7433b.get()).mo1434a("firebase", c2967e);
        C2969g.m13753f().m13754b("Registering RemoteConfig Rollouts subscriber");
    }

    /* JADX INFO: renamed from: b */
    public void m13772b(C5884p c5884p) {
        if (c5884p == null) {
            C2969g.m13753f().m13762k("Didn't successfully register with UserMetadata for rollouts listener");
        } else {
            final C2967e c2967e = new C2967e(c5884p);
            this.f12447a.mo12306a(new InterfaceC7432a.a() { // from class: Y4.k
                @Override // p432u5.InterfaceC7432a.a
                /* JADX INFO: renamed from: a */
                public final void mo12300a(InterfaceC7433b interfaceC7433b) {
                    C2974l.m13771a(c2967e, interfaceC7433b);
                }
            });
        }
    }
}
