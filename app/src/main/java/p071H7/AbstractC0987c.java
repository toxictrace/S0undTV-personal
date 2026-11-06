package p071H7;

import p160R6.AbstractC2284p;
import p160R6.C2283o;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: H7.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0987c {

    /* JADX INFO: renamed from: a */
    private static final int f3920a;

    static {
        Object objM10694b;
        try {
            C2283o.a aVar = C2283o.f9622o;
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            AbstractC6232n.m31002d(property, "getProperty(...)");
            objM10694b = C2283o.m10694b(AbstractC6817n.m32616s(property));
        } catch (Throwable th) {
            C2283o.a aVar2 = C2283o.f9622o;
            objM10694b = C2283o.m10694b(AbstractC2284p.m10702a(th));
        }
        if (C2283o.m10698f(objM10694b)) {
            objM10694b = null;
        }
        Integer num = (Integer) objM10694b;
        f3920a = num != null ? num.intValue() : 2097152;
    }
}
