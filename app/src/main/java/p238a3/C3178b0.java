package p238a3;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import p156R2.C2256i;
import p156R2.InterfaceC2258k;
import p174T2.InterfaceC2453x;
import p183U2.InterfaceC2531d;
import p260c3.C4340l;

/* JADX INFO: renamed from: a3.b0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3178b0 implements InterfaceC2258k {

    /* JADX INFO: renamed from: a */
    private final C4340l f13000a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2531d f13001b;

    public C3178b0(C4340l c4340l, InterfaceC2531d interfaceC2531d) {
        this.f13000a = c4340l;
        this.f13001b = interfaceC2531d;
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2453x mo10067b(Uri uri, int i8, int i9, C2256i c2256i) {
        InterfaceC2453x interfaceC2453xMo10067b = this.f13000a.mo10067b(uri, i8, i9, c2256i);
        if (interfaceC2453xMo10067b == null) {
            return null;
        }
        return AbstractC3206w.m14487a(this.f13001b, (Drawable) interfaceC2453xMo10067b.get(), i8, i9);
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo10066a(Uri uri, C2256i c2256i) {
        return "android.resource".equals(uri.getScheme());
    }
}
