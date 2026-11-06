package p324i6;

import p204W5.C2697a;

/* JADX INFO: renamed from: i6.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6374j {

    /* JADX INFO: renamed from: a */
    private final C2697a f28239a;

    /* JADX INFO: renamed from: b */
    private final C6383s f28240b;

    AbstractC6374j(C2697a c2697a) {
        this.f28239a = c2697a;
        this.f28240b = new C6383s(c2697a);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC6374j m31407a(C2697a c2697a) {
        if (c2697a.m12683h(1)) {
            return new C6371g(c2697a);
        }
        if (!c2697a.m12683h(2)) {
            return new C6375k(c2697a);
        }
        int iM31439g = C6383s.m31439g(c2697a, 1, 4);
        if (iM31439g == 4) {
            return new C6365a(c2697a);
        }
        if (iM31439g == 5) {
            return new C6366b(c2697a);
        }
        int iM31439g2 = C6383s.m31439g(c2697a, 1, 5);
        if (iM31439g2 == 12) {
            return new C6367c(c2697a);
        }
        if (iM31439g2 == 13) {
            return new C6368d(c2697a);
        }
        switch (C6383s.m31439g(c2697a, 1, 7)) {
            case 56:
                return new C6369e(c2697a, "310", "11");
            case 57:
                return new C6369e(c2697a, "320", "11");
            case 58:
                return new C6369e(c2697a, "310", "13");
            case 59:
                return new C6369e(c2697a, "320", "13");
            case 60:
                return new C6369e(c2697a, "310", "15");
            case 61:
                return new C6369e(c2697a, "320", "15");
            case 62:
                return new C6369e(c2697a, "310", "17");
            case 63:
                return new C6369e(c2697a, "320", "17");
            default:
                throw new IllegalStateException("unknown decoder: " + c2697a);
        }
    }

    /* JADX INFO: renamed from: b */
    protected final C6383s m31408b() {
        return this.f28240b;
    }

    /* JADX INFO: renamed from: c */
    protected final C2697a m31409c() {
        return this.f28239a;
    }

    /* JADX INFO: renamed from: d */
    public abstract String mo31401d();
}
