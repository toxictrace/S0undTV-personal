package p017B7;

import java.util.List;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: B7.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0208c extends AbstractC0209d {

    /* JADX INFO: renamed from: n */
    private final List f655n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0208c(List list, String str, Throwable th) {
        super(str, th);
        AbstractC6232n.m31003e(list, "missingFields");
        this.f655n = list;
    }

    /* JADX INFO: renamed from: a */
    public final List m760a() {
        return this.f655n;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0208c(List list, String str) {
        String str2;
        AbstractC6232n.m31003e(list, "missingFields");
        AbstractC6232n.m31003e(str, "serialName");
        if (list.size() == 1) {
            str2 = "Field '" + ((String) list.get(0)) + "' is required for type with serial name '" + str + "', but it was missing";
        } else {
            str2 = "Fields " + list + " are required for type with serial name '" + str + "', but they were missing";
        }
        this(list, str2, null);
    }
}
