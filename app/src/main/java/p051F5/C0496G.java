package p051F5;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;
import p062G7.AbstractC0739b;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p216Y.C2908d;
import p216Y.InterfaceC2893E;
import p264c7.AbstractC4372b;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: F5.G */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0496G implements InterfaceC2893E {

    /* JADX INFO: renamed from: a */
    private final C0504O f2153a;

    public C0496G(C0504O c0504o) {
        AbstractC6232n.m31003e(c0504o, "sessionGenerator");
        this.f2153a = c0504o;
    }

    @Override // p216Y.InterfaceC2893E
    /* JADX INFO: renamed from: c */
    public Object mo2487c(InputStream inputStream, InterfaceC2717e interfaceC2717e) throws C2908d {
        try {
            AbstractC0739b.a aVar = AbstractC0739b.f3216d;
            String strY = AbstractC6817n.m32636y(AbstractC4372b.m22936c(inputStream));
            aVar.m3488d();
            return (C0495F) aVar.m3485a(C0495F.Companion.serializer(), strY);
        } catch (Exception e9) {
            throw new C2908d("Cannot parse session data", e9);
        }
    }

    @Override // p216Y.InterfaceC2893E
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C0495F mo2485a() {
        return new C0495F(this.f2153a.m2520a(null), (C0512X) null, (Map) null, 6, (AbstractC6226h) null);
    }

    @Override // p216Y.InterfaceC2893E
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Object mo2486b(C0495F c0495f, OutputStream outputStream, InterfaceC2717e interfaceC2717e) throws IOException {
        outputStream.write(AbstractC6817n.m32637z(AbstractC0739b.f3216d.m3486b(C0495F.Companion.serializer(), c0495f)));
        return C2267A.f9604a;
    }
}
