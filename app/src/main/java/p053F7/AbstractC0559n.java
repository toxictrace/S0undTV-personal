package p053F7;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import p035D7.InterfaceC0368d;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: F7.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0559n {

    /* JADX INFO: renamed from: a */
    private static final InterfaceC0368d[] f2386a = new InterfaceC0368d[0];

    /* JADX INFO: renamed from: a */
    public static final Set m2655a(InterfaceC0368d interfaceC0368d) {
        AbstractC6232n.m31003e(interfaceC0368d, "<this>");
        if (interfaceC0368d instanceof InterfaceC0548c) {
            return ((InterfaceC0548c) interfaceC0368d).mo2631b();
        }
        HashSet hashSet = new HashSet(interfaceC0368d.mo1628f());
        int iMo1628f = interfaceC0368d.mo1628f();
        for (int i8 = 0; i8 < iMo1628f; i8++) {
            hashSet.add(interfaceC0368d.mo1629g(i8));
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC0368d[] m2656b(List list) {
        InterfaceC0368d[] interfaceC0368dArr;
        if (list == null || list.isEmpty()) {
            list = null;
        }
        return (list == null || (interfaceC0368dArr = (InterfaceC0368d[]) list.toArray(new InterfaceC0368d[0])) == null) ? f2386a : interfaceC0368dArr;
    }
}
