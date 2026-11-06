package p155R1;

import p227Z1.InterfaceC3041b;
import p227Z1.InterfaceC3044e;
import p275d7.AbstractC5886a;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: R1.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2230i {
    /* JADX INFO: renamed from: a */
    protected abstract void mo10514a(InterfaceC3044e interfaceC3044e, Object obj);

    /* JADX INFO: renamed from: b */
    protected abstract String mo10515b();

    /* JADX INFO: renamed from: c */
    public final void m10516c(InterfaceC3041b interfaceC3041b, Object obj) throws Exception {
        AbstractC6232n.m31003e(interfaceC3041b, "connection");
        if (obj == null) {
            return;
        }
        InterfaceC3044e interfaceC3044eMo11331b1 = interfaceC3041b.mo11331b1(mo10515b());
        try {
            mo10514a(interfaceC3044eMo11331b1, obj);
            interfaceC3044eMo11331b1.mo11340U0();
            AbstractC5886a.m29544a(interfaceC3044eMo11331b1, null);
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
