package p379o7;

import java.io.IOException;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6232n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: o7.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6818o {
    /* JADX INFO: renamed from: a */
    public static void m32598a(Appendable appendable, Object obj, InterfaceC6123l interfaceC6123l) throws IOException {
        AbstractC6232n.m31003e(appendable, "<this>");
        if (interfaceC6123l != null) {
            appendable.append((CharSequence) interfaceC6123l.mo103a(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            appendable.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            appendable.append(((Character) obj).charValue());
        } else {
            appendable.append(obj.toString());
        }
    }
}
