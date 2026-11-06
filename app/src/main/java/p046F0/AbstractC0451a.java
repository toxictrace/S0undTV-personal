package p046F0;

/* JADX INFO: renamed from: F0.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0451a {

    /* JADX INFO: renamed from: n */
    private int f1826n;

    /* JADX INFO: renamed from: k */
    public final void m2110k(int i8) {
        this.f1826n = i8 | this.f1826n;
    }

    /* JADX INFO: renamed from: m */
    public void mo2111m() {
        this.f1826n = 0;
    }

    /* JADX INFO: renamed from: n */
    protected final boolean m2112n(int i8) {
        return (this.f1826n & i8) == i8;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m2113o() {
        return m2112n(268435456);
    }

    /* JADX INFO: renamed from: p */
    public final boolean m2114p() {
        return m2112n(4);
    }

    /* JADX INFO: renamed from: q */
    public final boolean m2115q() {
        return m2112n(134217728);
    }

    /* JADX INFO: renamed from: r */
    public final boolean m2116r() {
        return m2112n(1);
    }

    /* JADX INFO: renamed from: s */
    public final boolean m2117s() {
        return m2112n(536870912);
    }

    /* JADX INFO: renamed from: t */
    public final boolean m2118t() {
        return m2112n(67108864);
    }

    /* JADX INFO: renamed from: u */
    public final void m2119u(int i8) {
        this.f1826n = i8;
    }
}
