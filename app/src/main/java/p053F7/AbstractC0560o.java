package p053F7;

import java.util.ArrayList;
import p017B7.C0208c;
import p035D7.InterfaceC0368d;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: F7.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0560o {
    /* JADX INFO: renamed from: a */
    public static final void m2657a(int i8, int i9, InterfaceC0368d interfaceC0368d) {
        AbstractC6232n.m31003e(interfaceC0368d, "descriptor");
        ArrayList arrayList = new ArrayList();
        int i10 = (~i8) & i9;
        for (int i11 = 0; i11 < 32; i11++) {
            if ((i10 & 1) != 0) {
                arrayList.add(interfaceC0368d.mo1629g(i11));
            }
            i10 >>>= 1;
        }
        throw new C0208c(arrayList, interfaceC0368d.mo1624a());
    }
}
