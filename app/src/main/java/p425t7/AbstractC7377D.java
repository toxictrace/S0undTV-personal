package p425t7;

import p205W6.InterfaceC2721i;
import p416s7.EnumC7269a;
import p434u7.AbstractC7473r;
import p443v7.C7615E;

/* JADX INFO: renamed from: t7.D */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7377D {

    /* JADX INFO: renamed from: a */
    private static final C7615E f31918a = new C7615E("NONE");

    /* JADX INFO: renamed from: b */
    private static final C7615E f31919b = new C7615E("PENDING");

    /* JADX INFO: renamed from: a */
    public static final InterfaceC7401v m34718a(Object obj) {
        if (obj == null) {
            obj = AbstractC7473r.f32516a;
        }
        return new C7376C(obj);
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC7384e m34721d(InterfaceC7375B interfaceC7375B, InterfaceC2721i interfaceC2721i, int i8, EnumC7269a enumC7269a) {
        return (((i8 < 0 || i8 >= 2) && i8 != -2) || enumC7269a != EnumC7269a.DROP_OLDEST) ? AbstractC7405z.m34831d(interfaceC7375B, interfaceC2721i, i8, enumC7269a) : interfaceC7375B;
    }
}
