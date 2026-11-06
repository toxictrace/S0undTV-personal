package p118N0;

import android.content.Context;
import android.os.Build;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p086J4.InterfaceC1321u;
import p463y0.AbstractC7848F;

/* JADX INFO: renamed from: N0.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1730o implements InterfaceC1739x.b {

    /* JADX INFO: renamed from: b */
    private final Context f7571b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1321u f7572c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC1321u f7573d;

    /* JADX INFO: renamed from: e */
    private int f7574e;

    /* JADX INFO: renamed from: f */
    private boolean f7575f;

    /* JADX INFO: renamed from: g */
    private boolean f7576g;

    public C1730o() {
        this.f7574e = 0;
        this.f7571b = null;
        this.f7572c = null;
        this.f7573d = null;
    }

    /* JADX INFO: renamed from: b */
    private boolean m8272b() {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 31) {
            return true;
        }
        Context context = this.f7571b;
        return context != null && i8 >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen");
    }

    @Override // p118N0.InterfaceC1739x.b
    /* JADX INFO: renamed from: a */
    public InterfaceC1739x mo8210a(InterfaceC1739x.a aVar) {
        InterfaceC1321u interfaceC1321u;
        int i8 = this.f7574e;
        if (i8 != 1 && (i8 != 0 || !m8272b())) {
            return new C1716b0.b().mo8210a(aVar);
        }
        int iM36759k = AbstractC7848F.m36759k(aVar.f7584c.f34893q);
        AbstractC0172u.m611f("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type " + AbstractC0144e0.m448z0(iM36759k));
        InterfaceC1321u interfaceC1321u2 = this.f7572c;
        C1721f.b bVar = (interfaceC1321u2 == null || (interfaceC1321u = this.f7573d) == null) ? new C1721f.b(iM36759k) : new C1721f.b(interfaceC1321u2, interfaceC1321u);
        bVar.m8230e(this.f7575f);
        bVar.m8231f(this.f7576g);
        return bVar.mo8210a(aVar);
    }

    public C1730o(Context context) {
        this(context, null, null);
    }

    public C1730o(Context context, InterfaceC1321u interfaceC1321u, InterfaceC1321u interfaceC1321u2) {
        this.f7571b = context;
        this.f7574e = 0;
        this.f7575f = true;
        this.f7572c = interfaceC1321u;
        this.f7573d = interfaceC1321u2;
    }
}
