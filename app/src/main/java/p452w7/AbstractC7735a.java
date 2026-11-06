package p452w7;

import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p160R6.C2283o;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p398q7.C7025a0;
import p443v7.AbstractC7639j;

/* JADX INFO: renamed from: w7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7735a {
    /* JADX INFO: renamed from: a */
    private static final void m35621a(InterfaceC2717e interfaceC2717e, Throwable th) throws Throwable {
        if (th instanceof C7025a0) {
            th = ((C7025a0) th).getCause();
        }
        C2283o.a aVar = C2283o.f9622o;
        interfaceC2717e.resumeWith(C2283o.m10694b(AbstractC2284p.m10702a(th)));
        throw th;
    }

    /* JADX INFO: renamed from: b */
    public static final void m35622b(InterfaceC2717e interfaceC2717e, InterfaceC2717e interfaceC2717e2) throws Throwable {
        try {
            InterfaceC2717e interfaceC2717eC = AbstractC2870b.m13420c(interfaceC2717e);
            C2283o.a aVar = C2283o.f9622o;
            AbstractC7639j.m35257b(interfaceC2717eC, C2283o.m10694b(C2267A.f9604a));
        } catch (Throwable th) {
            m35621a(interfaceC2717e2, th);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m35623c(InterfaceC6127p interfaceC6127p, Object obj, InterfaceC2717e interfaceC2717e) {
        try {
            InterfaceC2717e interfaceC2717eC = AbstractC2870b.m13420c(AbstractC2870b.m13418a(interfaceC6127p, obj, interfaceC2717e));
            C2283o.a aVar = C2283o.f9622o;
            AbstractC7639j.m35257b(interfaceC2717eC, C2283o.m10694b(C2267A.f9604a));
        } catch (Throwable th) {
            m35621a(interfaceC2717e, th);
        }
    }
}
