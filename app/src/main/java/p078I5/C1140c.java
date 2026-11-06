package p078I5;

import android.content.Context;
import p069H5.InterfaceC0955b;
import p133O6.InterfaceC1807a;

/* JADX INFO: renamed from: I5.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1140c implements InterfaceC0955b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1807a f4525a;

    public C1140c(InterfaceC1807a interfaceC1807a) {
        this.f4525a = interfaceC1807a;
    }

    /* JADX INFO: renamed from: a */
    public static C1140c m5090a(InterfaceC1807a interfaceC1807a) {
        return new C1140c(interfaceC1807a);
    }

    /* JADX INFO: renamed from: c */
    public static C1139b m5091c(Context context) {
        return new C1139b(context);
    }

    @Override // p133O6.InterfaceC1807a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1139b get() {
        return m5091c((Context) this.f4525a.get());
    }
}
