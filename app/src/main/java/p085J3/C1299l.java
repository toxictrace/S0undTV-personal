package p085J3;

import android.content.Context;
import p094K3.InterfaceC1392b;
import p133O6.InterfaceC1807a;

/* JADX INFO: renamed from: J3.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1299l implements InterfaceC1392b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1807a f5152a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1807a f5153b;

    public C1299l(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2) {
        this.f5152a = interfaceC1807a;
        this.f5153b = interfaceC1807a2;
    }

    /* JADX INFO: renamed from: a */
    public static C1299l m5579a(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2) {
        return new C1299l(interfaceC1807a, interfaceC1807a2);
    }

    /* JADX INFO: renamed from: c */
    public static C1298k m5580c(Context context, Object obj) {
        return new C1298k(context, (C1296i) obj);
    }

    @Override // p133O6.InterfaceC1807a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1298k get() {
        return m5580c((Context) this.f5152a.get(), this.f5153b.get());
    }
}
