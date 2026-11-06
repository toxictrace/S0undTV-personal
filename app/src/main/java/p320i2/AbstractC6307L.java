package p320i2;

import p295f7.InterfaceC6112a;
import p305g7.AbstractC6231m;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: i2.L */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6307L {
    /* JADX INFO: renamed from: a */
    public static final Object m31235a(InterfaceC6306K interfaceC6306K, String str, InterfaceC6112a interfaceC6112a) {
        AbstractC6232n.m31003e(interfaceC6306K, "<this>");
        AbstractC6232n.m31003e(str, "label");
        AbstractC6232n.m31003e(interfaceC6112a, "block");
        boolean zIsEnabled = interfaceC6306K.isEnabled();
        if (zIsEnabled) {
            try {
                interfaceC6306K.mo31231a(str);
            } finally {
                AbstractC6231m.m30997b(1);
                if (zIsEnabled) {
                    interfaceC6306K.mo31232b();
                }
                AbstractC6231m.m30996a(1);
            }
        }
        return interfaceC6112a.mo1354c();
    }
}
