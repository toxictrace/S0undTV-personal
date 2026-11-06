package p148Q3;

import android.content.Context;
import p094K3.InterfaceC1392b;
import p133O6.InterfaceC1807a;

/* JADX INFO: renamed from: Q3.X */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2146X implements InterfaceC1392b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1807a f9197a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1807a f9198b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1807a f9199c;

    public C2146X(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2, InterfaceC1807a interfaceC1807a3) {
        this.f9197a = interfaceC1807a;
        this.f9198b = interfaceC1807a2;
        this.f9199c = interfaceC1807a3;
    }

    /* JADX INFO: renamed from: a */
    public static C2146X m10248a(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2, InterfaceC1807a interfaceC1807a3) {
        return new C2146X(interfaceC1807a, interfaceC1807a2, interfaceC1807a3);
    }

    /* JADX INFO: renamed from: c */
    public static C2145W m10249c(Context context, String str, int i8) {
        return new C2145W(context, str, i8);
    }

    @Override // p133O6.InterfaceC1807a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C2145W get() {
        return m10249c((Context) this.f9197a.get(), (String) this.f9198b.get(), ((Integer) this.f9199c.get()).intValue());
    }
}
