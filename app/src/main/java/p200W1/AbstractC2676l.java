package p200W1;

import android.os.Build;
import p227Z1.InterfaceC3044e;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: W1.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract /* synthetic */ class AbstractC2676l {
    /* JADX INFO: renamed from: a */
    public static final int m12618a(InterfaceC3044e interfaceC3044e, String str) {
        AbstractC6232n.m31003e(interfaceC3044e, "<this>");
        AbstractC6232n.m31003e(str, "name");
        int iM12614b = AbstractC2674j.m12614b(interfaceC3044e, str);
        if (iM12614b >= 0) {
            return iM12614b;
        }
        int iM12614b2 = AbstractC2674j.m12614b(interfaceC3044e, '`' + str + '`');
        return iM12614b2 >= 0 ? iM12614b2 : m12619b(interfaceC3044e, str);
    }

    /* JADX INFO: renamed from: b */
    private static final int m12619b(InterfaceC3044e interfaceC3044e, String str) {
        if (Build.VERSION.SDK_INT <= 25 && str.length() != 0) {
            int columnCount = interfaceC3044e.getColumnCount();
            String str2 = '.' + str;
            String str3 = '.' + str + '`';
            for (int i8 = 0; i8 < columnCount; i8++) {
                String columnName = interfaceC3044e.getColumnName(i8);
                if (columnName.length() >= str.length() + 2 && (AbstractC6817n.m32621B(columnName, str2, false, 2, null) || (columnName.charAt(0) == '`' && AbstractC6817n.m32621B(columnName, str3, false, 2, null)))) {
                    return i8;
                }
            }
        }
        return -1;
    }
}
