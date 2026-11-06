package p291f3;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import p156R2.C2256i;
import p174T2.InterfaceC2453x;
import p183U2.InterfaceC2531d;
import p238a3.C3187g;
import p281e3.C5974c;

/* JADX INFO: renamed from: f3.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6066c implements InterfaceC6068e {

    /* JADX INFO: renamed from: a */
    private final InterfaceC2531d f27202a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6068e f27203b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC6068e f27204c;

    public C6066c(InterfaceC2531d interfaceC2531d, InterfaceC6068e interfaceC6068e, InterfaceC6068e interfaceC6068e2) {
        this.f27202a = interfaceC2531d;
        this.f27203b = interfaceC6068e;
        this.f27204c = interfaceC6068e2;
    }

    @Override // p291f3.InterfaceC6068e
    /* JADX INFO: renamed from: a */
    public InterfaceC2453x mo30580a(InterfaceC2453x interfaceC2453x, C2256i c2256i) {
        Drawable drawable = (Drawable) interfaceC2453x.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f27203b.mo30580a(C3187g.m14389f(((BitmapDrawable) drawable).getBitmap(), this.f27202a), c2256i);
        }
        if (drawable instanceof C5974c) {
            return this.f27204c.mo30580a(m30581b(interfaceC2453x), c2256i);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private static InterfaceC2453x m30581b(InterfaceC2453x interfaceC2453x) {
        return interfaceC2453x;
    }
}
