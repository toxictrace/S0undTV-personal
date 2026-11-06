package p398q7;

import p160R6.AbstractC2284p;
import p160R6.C2283o;
import p205W6.InterfaceC2717e;
import p443v7.C7638i;

/* JADX INFO: renamed from: q7.T */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7010T {
    /* JADX INFO: renamed from: a */
    public static final String m33204a(Object obj) {
        return obj.getClass().getSimpleName();
    }

    /* JADX INFO: renamed from: b */
    public static final String m33205b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    /* JADX INFO: renamed from: c */
    public static final String m33206c(InterfaceC2717e interfaceC2717e) {
        Object objM10694b;
        if (interfaceC2717e instanceof C7638i) {
            return ((C7638i) interfaceC2717e).toString();
        }
        try {
            C2283o.a aVar = C2283o.f9622o;
            objM10694b = C2283o.m10694b(interfaceC2717e + '@' + m33205b(interfaceC2717e));
        } catch (Throwable th) {
            C2283o.a aVar2 = C2283o.f9622o;
            objM10694b = C2283o.m10694b(AbstractC2284p.m10702a(th));
        }
        if (C2283o.m10696d(objM10694b) != null) {
            objM10694b = interfaceC2717e.getClass().getName() + '@' + m33205b(interfaceC2717e);
        }
        return (String) objM10694b;
    }
}
