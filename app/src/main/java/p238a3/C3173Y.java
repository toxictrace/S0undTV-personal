package p238a3;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import p174T2.InterfaceC2449t;
import p174T2.InterfaceC2453x;
import p366n3.AbstractC6725k;

/* JADX INFO: renamed from: a3.Y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3173Y implements InterfaceC2453x, InterfaceC2449t {

    /* JADX INFO: renamed from: n */
    private final Resources f12987n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC2453x f12988o;

    private C3173Y(Resources resources, InterfaceC2453x interfaceC2453x) {
        this.f12987n = (Resources) AbstractC6725k.m32302e(resources);
        this.f12988o = (InterfaceC2453x) AbstractC6725k.m32302e(interfaceC2453x);
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC2453x m14350f(Resources resources, InterfaceC2453x interfaceC2453x) {
        if (interfaceC2453x == null) {
            return null;
        }
        return new C3173Y(resources, interfaceC2453x);
    }

    @Override // p174T2.InterfaceC2449t
    /* JADX INFO: renamed from: a */
    public void mo10138a() {
        InterfaceC2453x interfaceC2453x = this.f12988o;
        if (interfaceC2453x instanceof InterfaceC2449t) {
            ((InterfaceC2449t) interfaceC2453x).mo10138a();
        }
    }

    @Override // p174T2.InterfaceC2453x
    /* JADX INFO: renamed from: b */
    public void mo10139b() {
        this.f12988o.mo10139b();
    }

    @Override // p174T2.InterfaceC2453x
    /* JADX INFO: renamed from: c */
    public int mo10140c() {
        return this.f12988o.mo10140c();
    }

    @Override // p174T2.InterfaceC2453x
    /* JADX INFO: renamed from: d */
    public Class mo10141d() {
        return BitmapDrawable.class;
    }

    @Override // p174T2.InterfaceC2453x
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f12987n, (Bitmap) this.f12988o.get());
    }
}
