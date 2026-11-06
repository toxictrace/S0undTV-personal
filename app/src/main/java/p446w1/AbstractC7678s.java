package p446w1;

import java.util.Objects;
import p010B0.InterfaceC0157l;
import p095K4.AbstractC1451w;

/* JADX INFO: renamed from: w1.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC7678s {
    /* JADX INFO: renamed from: a */
    public static InterfaceC7670k m35355a(InterfaceC7679t interfaceC7679t, byte[] bArr, int i8, int i9) {
        final AbstractC1451w.a aVarM6726u = AbstractC1451w.m6726u();
        InterfaceC7679t.b bVar = InterfaceC7679t.b.f32965c;
        Objects.requireNonNull(aVarM6726u);
        interfaceC7679t.mo52b(bArr, i8, i9, bVar, new InterfaceC0157l() { // from class: w1.r
            @Override // p010B0.InterfaceC0157l
            public final void accept(Object obj) {
                aVarM6726u.mo6354a((C7664e) obj);
            }
        });
        return new C7666g(aVarM6726u.m6738k());
    }

    /* JADX INFO: renamed from: b */
    public static void m35356b(InterfaceC7679t interfaceC7679t) {
    }
}
