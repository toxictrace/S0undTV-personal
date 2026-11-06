package p134O7;

import java.io.IOException;
import p160R6.AbstractC2269a;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: O7.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1830w implements InterfaceC1816i {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1828u f8128a;

    public C1830w(InterfaceC1828u interfaceC1828u) {
        AbstractC6232n.m31003e(interfaceC1828u, "routePlanner");
        this.f8128a = interfaceC1828u;
    }

    @Override // p134O7.InterfaceC1816i
    /* JADX INFO: renamed from: a */
    public C1821n mo8718a() throws Throwable {
        IOException iOException = null;
        while (!mo8719b().mo8806c()) {
            try {
                InterfaceC1828u.b bVarMo8808e = mo8719b().mo8808e();
                if (!bVarMo8808e.mo8672f()) {
                    InterfaceC1828u.a aVarMo8675i = bVarMo8808e.mo8675i();
                    if (aVarMo8675i.m8829f()) {
                        aVarMo8675i = bVarMo8808e.mo8676j();
                    }
                    InterfaceC1828u.b bVarM8824a = aVarMo8675i.m8824a();
                    Throwable thM8825b = aVarMo8675i.m8825b();
                    if (thM8825b != null) {
                        throw thM8825b;
                    }
                    if (bVarM8824a != null) {
                        mo8719b().mo8807d().addFirst(bVarM8824a);
                    }
                }
                return bVarMo8808e.mo8674h();
            } catch (IOException e9) {
                if (iOException == null) {
                    iOException = e9;
                } else {
                    AbstractC2269a.m10681a(iOException, e9);
                }
                if (!AbstractC1824q.m8813a(e9)) {
                    throw iOException;
                }
                if (!AbstractC1827t.m8823a(mo8719b(), null, 1, null)) {
                    throw iOException;
                }
            }
        }
        throw new IOException("Canceled");
    }

    @Override // p134O7.InterfaceC1816i
    /* JADX INFO: renamed from: b */
    public InterfaceC1828u mo8719b() {
        return this.f8128a;
    }
}
