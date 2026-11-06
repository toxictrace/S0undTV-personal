package p155R1;

import p160R6.C2267A;
import p200W1.AbstractC2673i;
import p227Z1.InterfaceC3041b;
import p227Z1.InterfaceC3044e;
import p275d7.AbstractC5886a;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: R1.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2228g {
    /* JADX INFO: renamed from: a */
    protected abstract void mo10508a(InterfaceC3044e interfaceC3044e, Object obj);

    /* JADX INFO: renamed from: b */
    protected abstract String mo10509b();

    /* JADX INFO: renamed from: c */
    public final int m10510c(InterfaceC3041b interfaceC3041b, Object obj) throws Exception {
        AbstractC6232n.m31003e(interfaceC3041b, "connection");
        if (obj == null) {
            return 0;
        }
        InterfaceC3044e interfaceC3044eMo11331b1 = interfaceC3041b.mo11331b1(mo10509b());
        try {
            mo10508a(interfaceC3044eMo11331b1, obj);
            interfaceC3044eMo11331b1.mo11340U0();
            AbstractC5886a.m29544a(interfaceC3044eMo11331b1, null);
            return AbstractC2673i.m12612a(interfaceC3041b);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC5886a.m29544a(interfaceC3044eMo11331b1, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m10511d(InterfaceC3041b interfaceC3041b, Iterable iterable) throws Exception {
        AbstractC6232n.m31003e(interfaceC3041b, "connection");
        int iM12612a = 0;
        if (iterable == null) {
            return 0;
        }
        InterfaceC3044e interfaceC3044eMo11331b1 = interfaceC3041b.mo11331b1(mo10509b());
        try {
            for (Object obj : iterable) {
                if (obj != null) {
                    mo10508a(interfaceC3044eMo11331b1, obj);
                    interfaceC3044eMo11331b1.mo11340U0();
                    interfaceC3044eMo11331b1.reset();
                    iM12612a += AbstractC2673i.m12612a(interfaceC3041b);
                }
            }
            C2267A c2267a = C2267A.f9604a;
            AbstractC5886a.m29544a(interfaceC3044eMo11331b1, null);
            return iM12612a;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC5886a.m29544a(interfaceC3044eMo11331b1, th);
                throw th2;
            }
        }
    }
}
