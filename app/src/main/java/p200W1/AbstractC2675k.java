package p200W1;

import java.util.ArrayList;
import p169S6.AbstractC2370p;
import p227Z1.InterfaceC3044e;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: W1.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract /* synthetic */ class AbstractC2675k {
    /* JADX INFO: renamed from: a */
    public static final int m12616a(InterfaceC3044e interfaceC3044e, String str) {
        AbstractC6232n.m31003e(interfaceC3044e, "<this>");
        AbstractC6232n.m31003e(str, "name");
        int columnCount = interfaceC3044e.getColumnCount();
        for (int i8 = 0; i8 < columnCount; i8++) {
            if (AbstractC6232n.m30999a(str, interfaceC3044e.getColumnName(i8))) {
                return i8;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public static final int m12617b(InterfaceC3044e interfaceC3044e, String str) {
        AbstractC6232n.m31003e(interfaceC3044e, "stmt");
        AbstractC6232n.m31003e(str, "name");
        int iM12613a = AbstractC2674j.m12613a(interfaceC3044e, str);
        if (iM12613a >= 0) {
            return iM12613a;
        }
        int columnCount = interfaceC3044e.getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i8 = 0; i8 < columnCount; i8++) {
            arrayList.add(interfaceC3044e.getColumnName(i8));
        }
        throw new IllegalArgumentException("Column '" + str + "' does not exist. Available columns: [" + AbstractC2370p.m11073U(arrayList, null, null, null, 0, null, null, 63, null) + ']');
    }
}
