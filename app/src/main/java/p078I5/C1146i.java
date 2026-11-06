package p078I5;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import p062G7.AbstractC0739b;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p216Y.C2908d;
import p216Y.InterfaceC2893E;
import p264c7.AbstractC4372b;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: I5.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1146i implements InterfaceC2893E {

    /* JADX INFO: renamed from: a */
    public static final C1146i f4566a = new C1146i();

    /* JADX INFO: renamed from: b */
    private static final C1145h f4567b = new C1145h(null, null, null, null, null);

    private C1146i() {
    }

    @Override // p216Y.InterfaceC2893E
    /* JADX INFO: renamed from: c */
    public Object mo2487c(InputStream inputStream, InterfaceC2717e interfaceC2717e) throws C2908d {
        try {
            AbstractC0739b.a aVar = AbstractC0739b.f3216d;
            String strY = AbstractC6817n.m32636y(AbstractC4372b.m22936c(inputStream));
            aVar.m3488d();
            return (C1145h) aVar.m3485a(C1145h.Companion.serializer(), strY);
        } catch (Exception e9) {
            throw new C2908d("Cannot parse session configs", e9);
        }
    }

    @Override // p216Y.InterfaceC2893E
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C1145h mo2485a() {
        return f4567b;
    }

    @Override // p216Y.InterfaceC2893E
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Object mo2486b(C1145h c1145h, OutputStream outputStream, InterfaceC2717e interfaceC2717e) throws IOException {
        outputStream.write(AbstractC6817n.m32637z(AbstractC0739b.f3216d.m3486b(C1145h.Companion.serializer(), c1145h)));
        return C2267A.f9604a;
    }
}
