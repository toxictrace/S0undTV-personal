package p085J3;

import android.content.Context;
import p094K3.InterfaceC1392b;
import p133O6.InterfaceC1807a;
import p166S3.InterfaceC2331a;

/* JADX INFO: renamed from: J3.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1297j implements InterfaceC1392b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1807a f5144a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1807a f5145b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1807a f5146c;

    public C1297j(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2, InterfaceC1807a interfaceC1807a3) {
        this.f5144a = interfaceC1807a;
        this.f5145b = interfaceC1807a2;
        this.f5146c = interfaceC1807a3;
    }

    /* JADX INFO: renamed from: a */
    public static C1297j m5572a(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2, InterfaceC1807a interfaceC1807a3) {
        return new C1297j(interfaceC1807a, interfaceC1807a2, interfaceC1807a3);
    }

    /* JADX INFO: renamed from: c */
    public static C1296i m5573c(Context context, InterfaceC2331a interfaceC2331a, InterfaceC2331a interfaceC2331a2) {
        return new C1296i(context, interfaceC2331a, interfaceC2331a2);
    }

    @Override // p133O6.InterfaceC1807a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1296i get() {
        return m5573c((Context) this.f5144a.get(), (InterfaceC2331a) this.f5145b.get(), (InterfaceC2331a) this.f5146c.get());
    }
}
