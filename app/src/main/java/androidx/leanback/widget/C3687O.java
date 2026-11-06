package androidx.leanback.widget;

/* JADX INFO: renamed from: androidx.leanback.widget.O */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3687O extends AbstractC3741k0 {

    /* JADX INFO: renamed from: d */
    private final AbstractC3712T f16629d;

    /* JADX INFO: renamed from: e */
    private CharSequence f16630e;

    public C3687O(C3663E c3663e, AbstractC3712T abstractC3712T) {
        super(c3663e);
        this.f16629d = abstractC3712T;
        m18377i();
    }

    /* JADX INFO: renamed from: i */
    private void m18377i() {
        if (this.f16629d == null) {
            throw new IllegalArgumentException("ObjectAdapter cannot be null");
        }
    }

    /* JADX INFO: renamed from: g */
    public final AbstractC3712T m18378g() {
        return this.f16629d;
    }

    /* JADX INFO: renamed from: h */
    public CharSequence m18379h() {
        CharSequence charSequence = this.f16630e;
        if (charSequence != null) {
            return charSequence;
        }
        C3663E c3663eM18623a = m18623a();
        if (c3663eM18623a == null) {
            return null;
        }
        CharSequence charSequenceM18045a = c3663eM18623a.m18045a();
        return charSequenceM18045a != null ? charSequenceM18045a : c3663eM18623a.m18048d();
    }

    public C3687O(long j8, C3663E c3663e, AbstractC3712T abstractC3712T) {
        super(j8, c3663e);
        this.f16629d = abstractC3712T;
        m18377i();
    }

    public C3687O(AbstractC3712T abstractC3712T) {
        this.f16629d = abstractC3712T;
        m18377i();
    }
}
