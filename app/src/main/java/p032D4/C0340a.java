package p032D4;

import android.graphics.Typeface;

/* JADX INFO: renamed from: D4.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0340a extends AbstractC0346g {

    /* JADX INFO: renamed from: a */
    private final Typeface f1272a;

    /* JADX INFO: renamed from: b */
    private final a f1273b;

    /* JADX INFO: renamed from: c */
    private boolean f1274c;

    /* JADX INFO: renamed from: D4.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo1385a(Typeface typeface);
    }

    public C0340a(a aVar, Typeface typeface) {
        this.f1272a = typeface;
        this.f1273b = aVar;
    }

    /* JADX INFO: renamed from: d */
    private void m1381d(Typeface typeface) {
        if (this.f1274c) {
            return;
        }
        this.f1273b.mo1385a(typeface);
    }

    @Override // p032D4.AbstractC0346g
    /* JADX INFO: renamed from: a */
    public void mo1382a(int i8) {
        m1381d(this.f1272a);
    }

    @Override // p032D4.AbstractC0346g
    /* JADX INFO: renamed from: b */
    public void mo1383b(Typeface typeface, boolean z8) {
        m1381d(typeface);
    }

    /* JADX INFO: renamed from: c */
    public void m1384c() {
        this.f1274c = true;
    }
}
