package p134O7;

import java.io.IOException;
import p089J7.C1338J;
import p089J7.InterfaceC1347e;
import p089J7.InterfaceC1353k;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: O7.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1814g {

    /* JADX INFO: renamed from: a */
    public static final b f8004a = new b(null);

    /* JADX INFO: renamed from: b */
    private static final AbstractC1814g f8005b = new a();

    /* JADX INFO: renamed from: O7.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends AbstractC1814g {
        a() {
        }
    }

    /* JADX INFO: renamed from: O7.g$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC1814g m8690a() {
            return AbstractC1814g.f8005b;
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: b */
    public void m8683b(InterfaceC1353k interfaceC1353k, C1338J c1338j, InterfaceC1347e interfaceC1347e) {
        AbstractC6232n.m31003e(interfaceC1353k, "connection");
        AbstractC6232n.m31003e(c1338j, "route");
        AbstractC6232n.m31003e(interfaceC1347e, "call");
    }

    /* JADX INFO: renamed from: c */
    public void m8684c(C1338J c1338j, InterfaceC1347e interfaceC1347e, IOException iOException) {
        AbstractC6232n.m31003e(c1338j, "route");
        AbstractC6232n.m31003e(interfaceC1347e, "call");
        AbstractC6232n.m31003e(iOException, "failure");
    }

    /* JADX INFO: renamed from: d */
    public void m8685d(C1338J c1338j, InterfaceC1347e interfaceC1347e) {
        AbstractC6232n.m31003e(c1338j, "route");
        AbstractC6232n.m31003e(interfaceC1347e, "call");
    }

    /* JADX INFO: renamed from: e */
    public void m8686e(InterfaceC1353k interfaceC1353k, InterfaceC1347e interfaceC1347e) {
        AbstractC6232n.m31003e(interfaceC1353k, "connection");
        AbstractC6232n.m31003e(interfaceC1347e, "call");
    }

    /* JADX INFO: renamed from: f */
    public void m8687f(InterfaceC1353k interfaceC1353k) {
        AbstractC6232n.m31003e(interfaceC1353k, "connection");
    }

    /* JADX INFO: renamed from: g */
    public void m8688g(InterfaceC1353k interfaceC1353k, InterfaceC1347e interfaceC1347e) {
        AbstractC6232n.m31003e(interfaceC1353k, "connection");
        AbstractC6232n.m31003e(interfaceC1347e, "call");
    }

    /* JADX INFO: renamed from: h */
    public void m8689h(InterfaceC1353k interfaceC1353k) {
        AbstractC6232n.m31003e(interfaceC1353k, "connection");
    }
}
