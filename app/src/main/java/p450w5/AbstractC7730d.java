package p450w5;

/* JADX INFO: renamed from: w5.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7730d {

    /* JADX INFO: renamed from: a */
    public static AbstractC7730d f33305a = m35607a().mo35585a();

    /* JADX INFO: renamed from: w5.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public abstract AbstractC7730d mo35585a();

        /* JADX INFO: renamed from: b */
        public abstract a mo35586b(String str);

        /* JADX INFO: renamed from: c */
        public abstract a mo35587c(long j8);

        /* JADX INFO: renamed from: d */
        public abstract a mo35588d(String str);

        /* JADX INFO: renamed from: e */
        public abstract a mo35589e(String str);

        /* JADX INFO: renamed from: f */
        public abstract a mo35590f(String str);

        /* JADX INFO: renamed from: g */
        public abstract a mo35591g(C7729c.a aVar);

        /* JADX INFO: renamed from: h */
        public abstract a mo35592h(long j8);
    }

    /* JADX INFO: renamed from: a */
    public static a m35607a() {
        return new C7727a.b().mo35592h(0L).mo35591g(C7729c.a.ATTEMPT_MIGRATION).mo35587c(0L);
    }

    /* JADX INFO: renamed from: b */
    public abstract String mo35577b();

    /* JADX INFO: renamed from: c */
    public abstract long mo35578c();

    /* JADX INFO: renamed from: d */
    public abstract String mo35579d();

    /* JADX INFO: renamed from: e */
    public abstract String mo35580e();

    /* JADX INFO: renamed from: f */
    public abstract String mo35581f();

    /* JADX INFO: renamed from: g */
    public abstract C7729c.a mo35582g();

    /* JADX INFO: renamed from: h */
    public abstract long mo35583h();

    /* JADX INFO: renamed from: i */
    public boolean m35608i() {
        return mo35582g() == C7729c.a.REGISTER_ERROR;
    }

    /* JADX INFO: renamed from: j */
    public boolean m35609j() {
        return mo35582g() == C7729c.a.NOT_GENERATED || mo35582g() == C7729c.a.ATTEMPT_MIGRATION;
    }

    /* JADX INFO: renamed from: k */
    public boolean m35610k() {
        return mo35582g() == C7729c.a.REGISTERED;
    }

    /* JADX INFO: renamed from: l */
    public boolean m35611l() {
        return mo35582g() == C7729c.a.UNREGISTERED;
    }

    /* JADX INFO: renamed from: m */
    public boolean m35612m() {
        return mo35582g() == C7729c.a.ATTEMPT_MIGRATION;
    }

    /* JADX INFO: renamed from: n */
    public abstract a mo35584n();

    /* JADX INFO: renamed from: o */
    public AbstractC7730d m35613o(String str, long j8, long j9) {
        return mo35584n().mo35586b(str).mo35587c(j8).mo35592h(j9).mo35585a();
    }

    /* JADX INFO: renamed from: p */
    public AbstractC7730d m35614p() {
        return mo35584n().mo35586b(null).mo35585a();
    }

    /* JADX INFO: renamed from: q */
    public AbstractC7730d m35615q(String str) {
        return mo35584n().mo35589e(str).mo35591g(C7729c.a.REGISTER_ERROR).mo35585a();
    }

    /* JADX INFO: renamed from: r */
    public AbstractC7730d m35616r() {
        return mo35584n().mo35591g(C7729c.a.NOT_GENERATED).mo35585a();
    }

    /* JADX INFO: renamed from: s */
    public AbstractC7730d m35617s(String str, String str2, long j8, String str3, long j9) {
        return mo35584n().mo35588d(str).mo35591g(C7729c.a.REGISTERED).mo35586b(str3).mo35590f(str2).mo35587c(j9).mo35592h(j8).mo35585a();
    }

    /* JADX INFO: renamed from: t */
    public AbstractC7730d m35618t(String str) {
        return mo35584n().mo35588d(str).mo35591g(C7729c.a.UNREGISTERED).mo35585a();
    }
}
