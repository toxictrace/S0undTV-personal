package p053F7;

import java.util.Arrays;
import java.util.Iterator;
import p035D7.AbstractC0369e;
import p035D7.AbstractC0370f;
import p035D7.InterfaceC0368d;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: F7.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0566u {
    /* JADX INFO: renamed from: a */
    public static final int m2671a(InterfaceC0368d interfaceC0368d, InterfaceC0368d[] interfaceC0368dArr) {
        AbstractC6232n.m31003e(interfaceC0368d, "<this>");
        AbstractC6232n.m31003e(interfaceC0368dArr, "typeParams");
        int iHashCode = (interfaceC0368d.mo1624a().hashCode() * 31) + Arrays.hashCode(interfaceC0368dArr);
        Iterable iterableM1637a = AbstractC0369e.m1637a(interfaceC0368d);
        Iterator it = iterableM1637a.iterator();
        int iHashCode2 = 1;
        int i8 = 1;
        while (true) {
            int iHashCode3 = 0;
            if (!it.hasNext()) {
                break;
            }
            int i9 = i8 * 31;
            String strMo1624a = ((InterfaceC0368d) it.next()).mo1624a();
            if (strMo1624a != null) {
                iHashCode3 = strMo1624a.hashCode();
            }
            i8 = i9 + iHashCode3;
        }
        Iterator it2 = iterableM1637a.iterator();
        while (it2.hasNext()) {
            int i10 = iHashCode2 * 31;
            AbstractC0370f abstractC0370fMo1627e = ((InterfaceC0368d) it2.next()).mo1627e();
            iHashCode2 = i10 + (abstractC0370fMo1627e != null ? abstractC0370fMo1627e.hashCode() : 0);
        }
        return (((iHashCode * 31) + i8) * 31) + iHashCode2;
    }
}
