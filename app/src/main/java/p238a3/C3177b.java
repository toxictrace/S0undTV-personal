package p238a3;

import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import p156R2.C2256i;
import p156R2.EnumC2250c;
import p156R2.InterfaceC2259l;
import p174T2.InterfaceC2453x;
import p183U2.InterfaceC2531d;

/* JADX INFO: renamed from: a3.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3177b implements InterfaceC2259l {

    /* JADX INFO: renamed from: a */
    private final InterfaceC2531d f12998a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2259l f12999b;

    public C3177b(InterfaceC2531d interfaceC2531d, InterfaceC2259l interfaceC2259l) {
        this.f12998a = interfaceC2531d;
        this.f12999b = interfaceC2259l;
    }

    @Override // p156R2.InterfaceC2259l
    /* JADX INFO: renamed from: b */
    public EnumC2250c mo10136b(C2256i c2256i) {
        return this.f12999b.mo10136b(c2256i);
    }

    @Override // p156R2.InterfaceC2251d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo10135a(InterfaceC2453x interfaceC2453x, File file, C2256i c2256i) {
        return this.f12999b.mo10135a(new C3187g(((BitmapDrawable) interfaceC2453x.get()).getBitmap(), this.f12998a), file, c2256i);
    }
}
