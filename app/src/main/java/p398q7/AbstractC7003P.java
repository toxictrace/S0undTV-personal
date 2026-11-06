package p398q7;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.jvm.internal.AbstractC6557h;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p443v7.C7611A;
import p443v7.C7634e;
import p452w7.AbstractC7736b;

/* JADX INFO: renamed from: q7.P */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7003P {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC7001O m33195a(InterfaceC2721i interfaceC2721i) {
        if (interfaceC2721i.mo10367c(InterfaceC6976B0.f30661l) == null) {
            interfaceC2721i = interfaceC2721i.mo10364W0(AbstractC6984F0.m33076b(null, 1, null));
        }
        return new C7634e(interfaceC2721i);
    }

    /* JADX INFO: renamed from: b */
    public static final void m33196b(InterfaceC7001O interfaceC7001O, CancellationException cancellationException) {
        InterfaceC6976B0 interfaceC6976B0 = (InterfaceC6976B0) interfaceC7001O.mo33193h().mo10367c(InterfaceC6976B0.f30661l);
        if (interfaceC6976B0 != null) {
            interfaceC6976B0.mo33050m(cancellationException);
            return;
        }
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + interfaceC7001O).toString());
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m33197c(InterfaceC7001O interfaceC7001O, CancellationException cancellationException, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            cancellationException = null;
        }
        m33196b(interfaceC7001O, cancellationException);
    }

    /* JADX INFO: renamed from: d */
    public static final Object m33198d(InterfaceC6127p interfaceC6127p, InterfaceC2717e interfaceC2717e) {
        C7611A c7611a = new C7611A(interfaceC2717e.getContext(), interfaceC2717e);
        Object objM35627d = AbstractC7736b.m35627d(c7611a, c7611a, interfaceC6127p);
        if (objM35627d == AbstractC2870b.m13422e()) {
            AbstractC6557h.m32030c(interfaceC2717e);
        }
        return objM35627d;
    }

    /* JADX INFO: renamed from: e */
    public static final void m33199e(InterfaceC7001O interfaceC7001O) {
        AbstractC6982E0.m33071e(interfaceC7001O.mo33193h());
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m33200f(InterfaceC7001O interfaceC7001O) {
        InterfaceC6976B0 interfaceC6976B0 = (InterfaceC6976B0) interfaceC7001O.mo33193h().mo10367c(InterfaceC6976B0.f30661l);
        if (interfaceC6976B0 != null) {
            return interfaceC6976B0.mo33048a();
        }
        return true;
    }
}
