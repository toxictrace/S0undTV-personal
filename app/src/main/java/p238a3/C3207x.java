package p238a3;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.ComponentCallbacks2C4420d;
import java.security.MessageDigest;
import p156R2.InterfaceC2260m;
import p174T2.InterfaceC2453x;
import p183U2.InterfaceC2531d;

/* JADX INFO: renamed from: a3.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3207x implements InterfaceC2260m {

    /* JADX INFO: renamed from: b */
    private final InterfaceC2260m f13069b;

    /* JADX INFO: renamed from: c */
    private final boolean f13070c;

    public C3207x(InterfaceC2260m interfaceC2260m, boolean z8) {
        this.f13069b = interfaceC2260m;
        this.f13070c = z8;
    }

    /* JADX INFO: renamed from: d */
    private InterfaceC2453x m14489d(Context context, InterfaceC2453x interfaceC2453x) {
        return C3173Y.m14350f(context.getResources(), interfaceC2453x);
    }

    @Override // p156R2.InterfaceC2260m
    /* JADX INFO: renamed from: a */
    public InterfaceC2453x mo9453a(Context context, InterfaceC2453x interfaceC2453x, int i8, int i9) {
        InterfaceC2531d interfaceC2531dM23177g = ComponentCallbacks2C4420d.m23165d(context).m23177g();
        Drawable drawable = (Drawable) interfaceC2453x.get();
        InterfaceC2453x interfaceC2453xM14487a = AbstractC3206w.m14487a(interfaceC2531dM23177g, drawable, i8, i9);
        if (interfaceC2453xM14487a != null) {
            InterfaceC2453x interfaceC2453xMo9453a = this.f13069b.mo9453a(context, interfaceC2453xM14487a, i8, i9);
            if (!interfaceC2453xMo9453a.equals(interfaceC2453xM14487a)) {
                return m14489d(context, interfaceC2453xMo9453a);
            }
            interfaceC2453xMo9453a.mo10139b();
            return interfaceC2453x;
        }
        if (!this.f13070c) {
            return interfaceC2453x;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    @Override // p156R2.InterfaceC2253f
    /* JADX INFO: renamed from: b */
    public void mo9456b(MessageDigest messageDigest) {
        this.f13069b.mo9456b(messageDigest);
    }

    @Override // p156R2.InterfaceC2253f
    public boolean equals(Object obj) {
        if (obj instanceof C3207x) {
            return this.f13069b.equals(((C3207x) obj).f13069b);
        }
        return false;
    }

    @Override // p156R2.InterfaceC2253f
    public int hashCode() {
        return this.f13069b.hashCode();
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC2260m m14490c() {
        return this;
    }
}
