package p174T2;

import java.util.HashMap;
import java.util.Map;
import p156R2.InterfaceC2253f;

/* JADX INFO: renamed from: T2.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2450u {

    /* JADX INFO: renamed from: a */
    private final Map f10354a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final Map f10355b = new HashMap();

    C2450u() {
    }

    /* JADX INFO: renamed from: b */
    private Map m11537b(boolean z8) {
        return z8 ? this.f10355b : this.f10354a;
    }

    /* JADX INFO: renamed from: a */
    C2443n m11538a(InterfaceC2253f interfaceC2253f, boolean z8) {
        return (C2443n) m11537b(z8).get(interfaceC2253f);
    }

    /* JADX INFO: renamed from: c */
    void m11539c(InterfaceC2253f interfaceC2253f, C2443n c2443n) {
        m11537b(c2443n.m11511p()).put(interfaceC2253f, c2443n);
    }

    /* JADX INFO: renamed from: d */
    void m11540d(InterfaceC2253f interfaceC2253f, C2443n c2443n) {
        Map mapM11537b = m11537b(c2443n.m11511p());
        if (c2443n.equals(mapM11537b.get(interfaceC2253f))) {
            mapM11537b.remove(interfaceC2253f);
        }
    }
}
