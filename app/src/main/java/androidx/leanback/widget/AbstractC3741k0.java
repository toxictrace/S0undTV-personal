package androidx.leanback.widget;

/* JADX INFO: renamed from: androidx.leanback.widget.k0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3741k0 {

    /* JADX INFO: renamed from: b */
    private C3663E f16953b;

    /* JADX INFO: renamed from: a */
    private int f16952a = 1;

    /* JADX INFO: renamed from: c */
    private long f16954c = -1;

    public AbstractC3741k0(long j8, C3663E c3663e) {
        m18628f(j8);
        m18627e(c3663e);
    }

    /* JADX INFO: renamed from: a */
    public final C3663E m18623a() {
        return this.f16953b;
    }

    /* JADX INFO: renamed from: b */
    public final long m18624b() {
        if ((this.f16952a & 1) != 1) {
            return this.f16954c;
        }
        C3663E c3663eM18623a = m18623a();
        if (c3663eM18623a != null) {
            return c3663eM18623a.m18047c();
        }
        return -1L;
    }

    /* JADX INFO: renamed from: c */
    public boolean m18625c() {
        return true;
    }

    /* JADX INFO: renamed from: d */
    final void m18626d(int i8, int i9) {
        this.f16952a = (i8 & i9) | (this.f16952a & (~i9));
    }

    /* JADX INFO: renamed from: e */
    public final void m18627e(C3663E c3663e) {
        this.f16953b = c3663e;
    }

    /* JADX INFO: renamed from: f */
    public final void m18628f(long j8) {
        this.f16954c = j8;
        m18626d(0, 1);
    }

    public AbstractC3741k0(C3663E c3663e) {
        m18627e(c3663e);
    }

    public AbstractC3741k0() {
    }
}
