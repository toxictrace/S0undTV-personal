package p051F5;

import android.content.Context;
import p069H5.InterfaceC0955b;
import p133O6.InterfaceC1807a;

/* JADX INFO: renamed from: F5.C */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0492C implements InterfaceC0955b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1807a f2141a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1807a f2142b;

    public C0492C(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2) {
        this.f2141a = interfaceC1807a;
        this.f2142b = interfaceC1807a2;
    }

    /* JADX INFO: renamed from: a */
    public static C0492C m2464a(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2) {
        return new C0492C(interfaceC1807a, interfaceC1807a2);
    }

    /* JADX INFO: renamed from: c */
    public static C0491B m2465c(Context context, InterfaceC0516a0 interfaceC0516a0) {
        return new C0491B(context, interfaceC0516a0);
    }

    @Override // p133O6.InterfaceC1807a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0491B get() {
        return m2465c((Context) this.f2141a.get(), (InterfaceC0516a0) this.f2142b.get());
    }
}
