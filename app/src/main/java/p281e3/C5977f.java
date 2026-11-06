package p281e3;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.ComponentCallbacks2C4420d;
import java.security.MessageDigest;
import p156R2.InterfaceC2260m;
import p174T2.InterfaceC2453x;
import p238a3.C3187g;
import p366n3.AbstractC6725k;

/* JADX INFO: renamed from: e3.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C5977f implements InterfaceC2260m {

    /* JADX INFO: renamed from: b */
    private final InterfaceC2260m f26627b;

    public C5977f(InterfaceC2260m interfaceC2260m) {
        this.f26627b = (InterfaceC2260m) AbstractC6725k.m32302e(interfaceC2260m);
    }

    @Override // p156R2.InterfaceC2260m
    /* JADX INFO: renamed from: a */
    public InterfaceC2453x mo9453a(Context context, InterfaceC2453x interfaceC2453x, int i8, int i9) {
        C5974c c5974c = (C5974c) interfaceC2453x.get();
        InterfaceC2453x c3187g = new C3187g(c5974c.m29996e(), ComponentCallbacks2C4420d.m23165d(context).m23177g());
        InterfaceC2453x interfaceC2453xMo9453a = this.f26627b.mo9453a(context, c3187g, i8, i9);
        if (!c3187g.equals(interfaceC2453xMo9453a)) {
            c3187g.mo10139b();
        }
        c5974c.m30001m(this.f26627b, (Bitmap) interfaceC2453xMo9453a.get());
        return interfaceC2453x;
    }

    @Override // p156R2.InterfaceC2253f
    /* JADX INFO: renamed from: b */
    public void mo9456b(MessageDigest messageDigest) {
        this.f26627b.mo9456b(messageDigest);
    }

    @Override // p156R2.InterfaceC2253f
    public boolean equals(Object obj) {
        if (obj instanceof C5977f) {
            return this.f26627b.equals(((C5977f) obj).f26627b);
        }
        return false;
    }

    @Override // p156R2.InterfaceC2253f
    public int hashCode() {
        return this.f26627b.hashCode();
    }
}
