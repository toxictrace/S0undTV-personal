package p260c3;

import android.graphics.drawable.Drawable;
import p174T2.InterfaceC2453x;

/* JADX INFO: renamed from: c3.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4339k extends AbstractC4338j {
    private C4339k(Drawable drawable) {
        super(drawable);
    }

    /* JADX INFO: renamed from: f */
    static InterfaceC2453x m22762f(Drawable drawable) {
        if (drawable != null) {
            return new C4339k(drawable);
        }
        return null;
    }

    @Override // p174T2.InterfaceC2453x
    /* JADX INFO: renamed from: c */
    public int mo10140c() {
        return Math.max(1, this.f20232n.getIntrinsicWidth() * this.f20232n.getIntrinsicHeight() * 4);
    }

    @Override // p174T2.InterfaceC2453x
    /* JADX INFO: renamed from: d */
    public Class mo10141d() {
        return this.f20232n.getClass();
    }

    @Override // p174T2.InterfaceC2453x
    /* JADX INFO: renamed from: b */
    public void mo10139b() {
    }
}
