package p443v7;

import p160R6.AbstractC2269a;
import p205W6.InterfaceC2721i;
import p295f7.InterfaceC6123l;
import p398q7.AbstractC6997M;

/* JADX INFO: renamed from: v7.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7653x {
    /* JADX INFO: renamed from: a */
    public static final void m35319a(InterfaceC6123l interfaceC6123l, Object obj, InterfaceC2721i interfaceC2721i) {
        C7629T c7629tM35320b = m35320b(interfaceC6123l, obj, null);
        if (c7629tM35320b != null) {
            AbstractC6997M.m33191a(interfaceC2721i, c7629tM35320b);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final C7629T m35320b(InterfaceC6123l interfaceC6123l, Object obj, C7629T c7629t) {
        try {
            interfaceC6123l.mo103a(obj);
            return c7629t;
        } catch (Throwable th) {
            if (c7629t != null && c7629t.getCause() != th) {
                AbstractC2269a.m10681a(c7629t, th);
                return c7629t;
            }
            return new C7629T("Exception in undelivered element handler for " + obj, th);
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ C7629T m35321c(InterfaceC6123l interfaceC6123l, Object obj, C7629T c7629t, int i8, Object obj2) {
        if ((i8 & 2) != 0) {
            c7629t = null;
        }
        return m35320b(interfaceC6123l, obj, c7629t);
    }
}
