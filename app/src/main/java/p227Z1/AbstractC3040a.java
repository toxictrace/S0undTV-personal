package p227Z1;

import android.database.SQLException;
import p275d7.AbstractC5886a;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: Z1.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3040a {
    /* JADX INFO: renamed from: a */
    public static final void m14027a(InterfaceC3041b interfaceC3041b, String str) throws Exception {
        AbstractC6232n.m31003e(interfaceC3041b, "<this>");
        AbstractC6232n.m31003e(str, "sql");
        InterfaceC3044e interfaceC3044eMo11331b1 = interfaceC3041b.mo11331b1(str);
        try {
            interfaceC3044eMo11331b1.mo11340U0();
            AbstractC5886a.m29544a(interfaceC3044eMo11331b1, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC5886a.m29544a(interfaceC3044eMo11331b1, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Void m14028b(int i8, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("Error code: " + i8);
        if (str != null) {
            sb.append(", message: " + str);
        }
        throw new SQLException(sb.toString());
    }
}
