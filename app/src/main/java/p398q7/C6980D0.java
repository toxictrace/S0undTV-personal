package p398q7;

/* JADX INFO: renamed from: q7.D0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C6980D0 extends C6988H0 implements InterfaceC6973A {

    /* JADX INFO: renamed from: p */
    private final boolean f30666p;

    public C6980D0(InterfaceC6976B0 interfaceC6976B0) {
        super(true);
        m33134h0(interfaceC6976B0);
        this.f30666p = m33061Q0();
    }

    /* JADX INFO: renamed from: Q0 */
    private final boolean m33061Q0() {
        C6988H0 c6988h0M33086v;
        InterfaceC7072u interfaceC7072uM33130Z = m33130Z();
        C7074v c7074v = interfaceC7072uM33130Z instanceof C7074v ? (C7074v) interfaceC7072uM33130Z : null;
        if (c7074v != null && (c6988h0M33086v = c7074v.m33086v()) != null) {
            while (!c6988h0M33086v.mo33062S()) {
                InterfaceC7072u interfaceC7072uM33130Z2 = c6988h0M33086v.m33130Z();
                C7074v c7074v2 = interfaceC7072uM33130Z2 instanceof C7074v ? (C7074v) interfaceC7072uM33130Z2 : null;
                if (c7074v2 == null || (c6988h0M33086v = c7074v2.m33086v()) == null) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // p398q7.C6988H0
    /* JADX INFO: renamed from: S */
    public boolean mo33062S() {
        return this.f30666p;
    }

    @Override // p398q7.C6988H0
    /* JADX INFO: renamed from: T */
    public boolean mo33063T() {
        return true;
    }
}
