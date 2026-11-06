package p076I3;

import p058G3.AbstractC0703c;
import p058G3.C0702b;
import p058G3.InterfaceC0707g;

/* JADX INFO: renamed from: I3.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1128o {

    /* JADX INFO: renamed from: I3.o$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public abstract AbstractC1128o mo5025a();

        /* JADX INFO: renamed from: b */
        abstract a mo5026b(C0702b c0702b);

        /* JADX INFO: renamed from: c */
        abstract a mo5027c(AbstractC0703c abstractC0703c);

        /* JADX INFO: renamed from: d */
        abstract a mo5028d(InterfaceC0707g interfaceC0707g);

        /* JADX INFO: renamed from: e */
        public abstract a mo5029e(AbstractC1129p abstractC1129p);

        /* JADX INFO: renamed from: f */
        public abstract a mo5030f(String str);
    }

    AbstractC1128o() {
    }

    /* JADX INFO: renamed from: a */
    public static a m5063a() {
        return new C1116c.b();
    }

    /* JADX INFO: renamed from: b */
    public abstract C0702b mo5020b();

    /* JADX INFO: renamed from: c */
    abstract AbstractC0703c mo5021c();

    /* JADX INFO: renamed from: d */
    public byte[] m5064d() {
        return (byte[]) mo5022e().apply(mo5021c().mo3167c());
    }

    /* JADX INFO: renamed from: e */
    abstract InterfaceC0707g mo5022e();

    /* JADX INFO: renamed from: f */
    public abstract AbstractC1129p mo5023f();

    /* JADX INFO: renamed from: g */
    public abstract String mo5024g();
}
