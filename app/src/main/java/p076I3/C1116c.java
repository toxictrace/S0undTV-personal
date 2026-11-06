package p076I3;

import p058G3.AbstractC0703c;
import p058G3.C0702b;
import p058G3.InterfaceC0707g;

/* JADX INFO: renamed from: I3.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C1116c extends AbstractC1128o {

    /* JADX INFO: renamed from: a */
    private final AbstractC1129p f4466a;

    /* JADX INFO: renamed from: b */
    private final String f4467b;

    /* JADX INFO: renamed from: c */
    private final AbstractC0703c f4468c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC0707g f4469d;

    /* JADX INFO: renamed from: e */
    private final C0702b f4470e;

    /* JADX INFO: renamed from: I3.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC1128o.a {

        /* JADX INFO: renamed from: a */
        private AbstractC1129p f4471a;

        /* JADX INFO: renamed from: b */
        private String f4472b;

        /* JADX INFO: renamed from: c */
        private AbstractC0703c f4473c;

        /* JADX INFO: renamed from: d */
        private InterfaceC0707g f4474d;

        /* JADX INFO: renamed from: e */
        private C0702b f4475e;

        b() {
        }

        @Override // p076I3.AbstractC1128o.a
        /* JADX INFO: renamed from: a */
        public AbstractC1128o mo5025a() {
            String str = "";
            if (this.f4471a == null) {
                str = " transportContext";
            }
            if (this.f4472b == null) {
                str = str + " transportName";
            }
            if (this.f4473c == null) {
                str = str + " event";
            }
            if (this.f4474d == null) {
                str = str + " transformer";
            }
            if (this.f4475e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new C1116c(this.f4471a, this.f4472b, this.f4473c, this.f4474d, this.f4475e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p076I3.AbstractC1128o.a
        /* JADX INFO: renamed from: b */
        AbstractC1128o.a mo5026b(C0702b c0702b) {
            if (c0702b == null) {
                throw new NullPointerException("Null encoding");
            }
            this.f4475e = c0702b;
            return this;
        }

        @Override // p076I3.AbstractC1128o.a
        /* JADX INFO: renamed from: c */
        AbstractC1128o.a mo5027c(AbstractC0703c abstractC0703c) {
            if (abstractC0703c == null) {
                throw new NullPointerException("Null event");
            }
            this.f4473c = abstractC0703c;
            return this;
        }

        @Override // p076I3.AbstractC1128o.a
        /* JADX INFO: renamed from: d */
        AbstractC1128o.a mo5028d(InterfaceC0707g interfaceC0707g) {
            if (interfaceC0707g == null) {
                throw new NullPointerException("Null transformer");
            }
            this.f4474d = interfaceC0707g;
            return this;
        }

        @Override // p076I3.AbstractC1128o.a
        /* JADX INFO: renamed from: e */
        public AbstractC1128o.a mo5029e(AbstractC1129p abstractC1129p) {
            if (abstractC1129p == null) {
                throw new NullPointerException("Null transportContext");
            }
            this.f4471a = abstractC1129p;
            return this;
        }

        @Override // p076I3.AbstractC1128o.a
        /* JADX INFO: renamed from: f */
        public AbstractC1128o.a mo5030f(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f4472b = str;
            return this;
        }
    }

    @Override // p076I3.AbstractC1128o
    /* JADX INFO: renamed from: b */
    public C0702b mo5020b() {
        return this.f4470e;
    }

    @Override // p076I3.AbstractC1128o
    /* JADX INFO: renamed from: c */
    AbstractC0703c mo5021c() {
        return this.f4468c;
    }

    @Override // p076I3.AbstractC1128o
    /* JADX INFO: renamed from: e */
    InterfaceC0707g mo5022e() {
        return this.f4469d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1128o) {
            AbstractC1128o abstractC1128o = (AbstractC1128o) obj;
            if (this.f4466a.equals(abstractC1128o.mo5023f()) && this.f4467b.equals(abstractC1128o.mo5024g()) && this.f4468c.equals(abstractC1128o.mo5021c()) && this.f4469d.equals(abstractC1128o.mo5022e()) && this.f4470e.equals(abstractC1128o.mo5020b())) {
                return true;
            }
        }
        return false;
    }

    @Override // p076I3.AbstractC1128o
    /* JADX INFO: renamed from: f */
    public AbstractC1129p mo5023f() {
        return this.f4466a;
    }

    @Override // p076I3.AbstractC1128o
    /* JADX INFO: renamed from: g */
    public String mo5024g() {
        return this.f4467b;
    }

    public int hashCode() {
        return ((((((((this.f4466a.hashCode() ^ 1000003) * 1000003) ^ this.f4467b.hashCode()) * 1000003) ^ this.f4468c.hashCode()) * 1000003) ^ this.f4469d.hashCode()) * 1000003) ^ this.f4470e.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f4466a + ", transportName=" + this.f4467b + ", event=" + this.f4468c + ", transformer=" + this.f4469d + ", encoding=" + this.f4470e + "}";
    }

    private C1116c(AbstractC1129p abstractC1129p, String str, AbstractC0703c abstractC0703c, InterfaceC0707g interfaceC0707g, C0702b c0702b) {
        this.f4466a = abstractC1129p;
        this.f4467b = str;
        this.f4468c = abstractC0703c;
        this.f4469d = interfaceC0707g;
        this.f4470e = c0702b;
    }
}
