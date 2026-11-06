package p051F5;

import java.util.Locale;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: F5.O */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0504O {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0513Y f2190a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC0516a0 f2191b;

    public C0504O(InterfaceC0513Y interfaceC0513Y, InterfaceC0516a0 interfaceC0516a0) {
        AbstractC6232n.m31003e(interfaceC0513Y, "timeProvider");
        AbstractC6232n.m31003e(interfaceC0516a0, "uuidGenerator");
        this.f2190a = interfaceC0513Y;
        this.f2191b = interfaceC0516a0;
    }

    /* JADX INFO: renamed from: b */
    private final String m2519b() {
        String string = this.f2191b.next().toString();
        AbstractC6232n.m31002d(string, "toString(...)");
        String lowerCase = AbstractC6817n.m32629J(string, "-", "", false, 4, null).toLowerCase(Locale.ROOT);
        AbstractC6232n.m31002d(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    /* JADX INFO: renamed from: a */
    public final C0498I m2520a(C0498I c0498i) {
        String strM2494a;
        String strM2519b = m2519b();
        if (c0498i == null || (strM2494a = c0498i.m2494a()) == null) {
            strM2494a = strM2519b;
        }
        return new C0498I(strM2519b, strM2494a, c0498i != null ? c0498i.m2496c() + 1 : 0, this.f2190a.mo2569a().m2565b());
    }
}
