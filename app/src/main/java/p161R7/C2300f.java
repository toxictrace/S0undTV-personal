package p161R7;

import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: R7.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2300f {

    /* JADX INFO: renamed from: a */
    public static final C2300f f9643a = new C2300f();

    private C2300f() {
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m10733a(String str) {
        AbstractC6232n.m31003e(str, "method");
        return AbstractC6232n.m30999a(str, "POST") || AbstractC6232n.m30999a(str, "PATCH") || AbstractC6232n.m30999a(str, "PUT") || AbstractC6232n.m30999a(str, "DELETE") || AbstractC6232n.m30999a(str, "MOVE");
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m10734c(String str) {
        AbstractC6232n.m31003e(str, "method");
        return (AbstractC6232n.m30999a(str, "GET") || AbstractC6232n.m30999a(str, "HEAD")) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m10735e(String str) {
        AbstractC6232n.m31003e(str, "method");
        return AbstractC6232n.m30999a(str, "POST") || AbstractC6232n.m30999a(str, "PUT") || AbstractC6232n.m30999a(str, "PATCH") || AbstractC6232n.m30999a(str, "PROPPATCH") || AbstractC6232n.m30999a(str, "QUERY") || AbstractC6232n.m30999a(str, "REPORT");
    }

    /* JADX INFO: renamed from: b */
    public final boolean m10736b(String str) {
        AbstractC6232n.m31003e(str, "requestMethod");
        return AbstractC6232n.m30999a(str, "GET") || AbstractC6232n.m30999a(str, "QUERY");
    }

    /* JADX INFO: renamed from: d */
    public final boolean m10737d(String str, int i8) {
        AbstractC6232n.m31003e(str, "method");
        if (i8 == 303) {
            return !AbstractC6232n.m30999a(str, "PROPFIND");
        }
        return (i8 == 307 || i8 == 308 || AbstractC6232n.m30999a(str, "PROPFIND") || AbstractC6232n.m30999a(str, "QUERY")) ? false : true;
    }
}
