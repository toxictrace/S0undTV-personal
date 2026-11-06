package p238a3;

import android.graphics.Bitmap;
import p156R2.C2256i;
import p156R2.InterfaceC2258k;
import p174T2.InterfaceC2453x;
import p366n3.AbstractC6726l;

/* JADX INFO: renamed from: a3.e0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3184e0 implements InterfaceC2258k {
    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2453x mo10067b(Bitmap bitmap, int i8, int i9, C2256i c2256i) {
        return new a(bitmap);
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo10066a(Bitmap bitmap, C2256i c2256i) {
        return true;
    }

    /* JADX INFO: renamed from: a3.e0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a implements InterfaceC2453x {

        /* JADX INFO: renamed from: n */
        private final Bitmap f13014n;

        a(Bitmap bitmap) {
            this.f13014n = bitmap;
        }

        @Override // p174T2.InterfaceC2453x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bitmap get() {
            return this.f13014n;
        }

        @Override // p174T2.InterfaceC2453x
        /* JADX INFO: renamed from: c */
        public int mo10140c() {
            return AbstractC6726l.m32312i(this.f13014n);
        }

        @Override // p174T2.InterfaceC2453x
        /* JADX INFO: renamed from: d */
        public Class mo10141d() {
            return Bitmap.class;
        }

        @Override // p174T2.InterfaceC2453x
        /* JADX INFO: renamed from: b */
        public void mo10139b() {
        }
    }
}
