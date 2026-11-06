package p259c2;

import java.io.IOException;
import p160R6.C2272d;
import p227Z1.AbstractC3040a;
import p227Z1.InterfaceC3041b;
import p227Z1.InterfaceC3044e;
import p237a2.InterfaceC3145d;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: c2.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4326a implements InterfaceC3041b {

    /* JADX INFO: renamed from: n */
    private final InterfaceC3145d f20200n;

    public C4326a(InterfaceC3145d interfaceC3145d) {
        AbstractC6232n.m31003e(interfaceC3145d, "db");
        this.f20200n = interfaceC3145d;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC3145d m22716a() {
        return this.f20200n;
    }

    @Override // p227Z1.InterfaceC3041b
    /* JADX INFO: renamed from: b1 */
    public InterfaceC3044e mo11331b1(String str) {
        AbstractC6232n.m31003e(str, "sql");
        if (this.f20200n.isOpen()) {
            return AbstractC4328c.f20202q.m22726a(this.f20200n, str);
        }
        AbstractC3040a.m14028b(21, "connection is closed");
        throw new C2272d();
    }

    @Override // p227Z1.InterfaceC3041b, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f20200n.close();
    }

    @Override // p227Z1.InterfaceC3041b
    /* JADX INFO: renamed from: j */
    public boolean mo11333j() {
        return this.f20200n.mo12236j();
    }
}
