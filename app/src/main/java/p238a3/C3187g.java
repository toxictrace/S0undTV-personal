package p238a3;

import android.graphics.Bitmap;
import p174T2.InterfaceC2449t;
import p174T2.InterfaceC2453x;
import p183U2.InterfaceC2531d;
import p366n3.AbstractC6725k;
import p366n3.AbstractC6726l;

/* JADX INFO: renamed from: a3.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3187g implements InterfaceC2453x, InterfaceC2449t {

    /* JADX INFO: renamed from: n */
    private final Bitmap f13016n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC2531d f13017o;

    public C3187g(Bitmap bitmap, InterfaceC2531d interfaceC2531d) {
        this.f13016n = (Bitmap) AbstractC6725k.m32303f(bitmap, "Bitmap must not be null");
        this.f13017o = (InterfaceC2531d) AbstractC6725k.m32303f(interfaceC2531d, "BitmapPool must not be null");
    }

    /* JADX INFO: renamed from: f */
    public static C3187g m14389f(Bitmap bitmap, InterfaceC2531d interfaceC2531d) {
        if (bitmap == null) {
            return null;
        }
        return new C3187g(bitmap, interfaceC2531d);
    }

    @Override // p174T2.InterfaceC2449t
    /* JADX INFO: renamed from: a */
    public void mo10138a() {
        this.f13016n.prepareToDraw();
    }

    @Override // p174T2.InterfaceC2453x
    /* JADX INFO: renamed from: b */
    public void mo10139b() {
        this.f13017o.mo12062d(this.f13016n);
    }

    @Override // p174T2.InterfaceC2453x
    /* JADX INFO: renamed from: c */
    public int mo10140c() {
        return AbstractC6726l.m32312i(this.f13016n);
    }

    @Override // p174T2.InterfaceC2453x
    /* JADX INFO: renamed from: d */
    public Class mo10141d() {
        return Bitmap.class;
    }

    @Override // p174T2.InterfaceC2453x
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Bitmap get() {
        return this.f13016n;
    }
}
