package p294f6;

import java.util.Map;
import p141P5.EnumC1974a;
import p141P5.InterfaceC1994u;
import p204W5.C2698b;

/* JADX INFO: renamed from: f6.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6106u implements InterfaceC1994u {

    /* JADX INFO: renamed from: a */
    private final C6095j f27273a = new C6095j();

    @Override // p141P5.InterfaceC1994u
    /* JADX INFO: renamed from: a */
    public C2698b mo9435a(String str, EnumC1974a enumC1974a, int i8, int i9, Map map) {
        if (enumC1974a != EnumC1974a.UPC_A) {
            throw new IllegalArgumentException("Can only encode UPC-A, but got " + enumC1974a);
        }
        return this.f27273a.mo9435a('0' + str, EnumC1974a.EAN_13, i8, i9, map);
    }
}
