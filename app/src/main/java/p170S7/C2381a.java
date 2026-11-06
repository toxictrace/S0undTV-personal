package p170S7;

import p089J7.C1368z;
import p276d8.InterfaceC5924g;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: S7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2381a {

    /* JADX INFO: renamed from: a */
    private final InterfaceC5924g f9773a;

    /* JADX INFO: renamed from: b */
    private long f9774b;

    public C2381a(InterfaceC5924g interfaceC5924g) {
        AbstractC6232n.m31003e(interfaceC5924g, "source");
        this.f9773a = interfaceC5924g;
        this.f9774b = 262144L;
    }

    /* JADX INFO: renamed from: a */
    public final C1368z m11095a() {
        C1368z.a aVar = new C1368z.a();
        while (true) {
            String strM11096b = m11096b();
            if (strM11096b.length() == 0) {
                return aVar.m6186d();
            }
            aVar.m6184b(strM11096b);
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m11096b() {
        String strMo29645a0 = this.f9773a.mo29645a0(this.f9774b);
        this.f9774b -= (long) strMo29645a0.length();
        return strMo29645a0;
    }
}
