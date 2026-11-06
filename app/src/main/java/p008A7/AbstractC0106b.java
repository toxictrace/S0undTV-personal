package p008A7;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.jvm.internal.AbstractC6557h;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p160R6.C2283o;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6123l;
import p386p4.AbstractC6895l;
import p386p4.C6885b;
import p386p4.InterfaceC6889f;
import p398q7.C7062p;
import p398q7.InterfaceC7058n;

/* JADX INFO: renamed from: A7.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0106b {

    /* JADX INFO: renamed from: A7.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a implements InterfaceC6889f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC7058n f279a;

        a(InterfaceC7058n interfaceC7058n) {
            this.f279a = interfaceC7058n;
        }

        @Override // p386p4.InterfaceC6889f
        /* JADX INFO: renamed from: a */
        public final void mo98a(AbstractC6895l abstractC6895l) {
            Exception excMo32766i = abstractC6895l.mo32766i();
            if (excMo32766i != null) {
                InterfaceC7058n interfaceC7058n = this.f279a;
                C2283o.a aVar = C2283o.f9622o;
                interfaceC7058n.resumeWith(C2283o.m10694b(AbstractC2284p.m10702a(excMo32766i)));
            } else {
                if (abstractC6895l.mo32768k()) {
                    InterfaceC7058n.a.m33339a(this.f279a, null, 1, null);
                    return;
                }
                InterfaceC7058n interfaceC7058n2 = this.f279a;
                C2283o.a aVar2 = C2283o.f9622o;
                interfaceC7058n2.resumeWith(C2283o.m10694b(abstractC6895l.mo32767j()));
            }
        }
    }

    /* JADX INFO: renamed from: A7.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b implements InterfaceC6123l {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ C6885b f280n;

        b(C6885b c6885b) {
            this.f280n = c6885b;
        }

        @Override // p295f7.InterfaceC6123l
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ Object mo103a(Object obj) {
            m104b((Throwable) obj);
            return C2267A.f9604a;
        }

        /* JADX INFO: renamed from: b */
        public final void m104b(Throwable th) {
            this.f280n.m32779a();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Object m101a(AbstractC6895l abstractC6895l, InterfaceC2717e interfaceC2717e) {
        return m102b(abstractC6895l, null, interfaceC2717e);
    }

    /* JADX INFO: renamed from: b */
    private static final Object m102b(AbstractC6895l abstractC6895l, C6885b c6885b, InterfaceC2717e interfaceC2717e) throws Exception {
        if (!abstractC6895l.mo32769l()) {
            C7062p c7062p = new C7062p(AbstractC2870b.m13420c(interfaceC2717e), 1);
            c7062p.m33365G();
            abstractC6895l.mo32759b(ExecutorC0105a.f278n, new a(c7062p));
            if (c6885b != null) {
                c7062p.mo33333n(new b(c6885b));
            }
            Object objM33363A = c7062p.m33363A();
            if (objM33363A == AbstractC2870b.m13422e()) {
                AbstractC6557h.m32030c(interfaceC2717e);
            }
            return objM33363A;
        }
        Exception excMo32766i = abstractC6895l.mo32766i();
        if (excMo32766i != null) {
            throw excMo32766i;
        }
        if (!abstractC6895l.mo32768k()) {
            return abstractC6895l.mo32767j();
        }
        throw new CancellationException("Task " + abstractC6895l + " was cancelled normally.");
    }
}
