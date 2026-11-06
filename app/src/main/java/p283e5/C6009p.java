package p283e5;

import java.util.List;

/* JADX INFO: renamed from: e5.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6009p extends AbstractC5992F.e.d.a.b.c {

    /* JADX INFO: renamed from: a */
    private final String f26998a;

    /* JADX INFO: renamed from: b */
    private final String f26999b;

    /* JADX INFO: renamed from: c */
    private final List f27000c;

    /* JADX INFO: renamed from: d */
    private final AbstractC5992F.e.d.a.b.c f27001d;

    /* JADX INFO: renamed from: e */
    private final int f27002e;

    /* JADX INFO: renamed from: e5.p$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC5992F.e.d.a.b.c.AbstractC8121a {

        /* JADX INFO: renamed from: a */
        private String f27003a;

        /* JADX INFO: renamed from: b */
        private String f27004b;

        /* JADX INFO: renamed from: c */
        private List f27005c;

        /* JADX INFO: renamed from: d */
        private AbstractC5992F.e.d.a.b.c f27006d;

        /* JADX INFO: renamed from: e */
        private int f27007e;

        /* JADX INFO: renamed from: f */
        private byte f27008f;

        b() {
        }

        @Override // p283e5.AbstractC5992F.e.d.a.b.c.AbstractC8121a
        /* JADX INFO: renamed from: a */
        public AbstractC5992F.e.d.a.b.c mo30267a() {
            String str;
            List list;
            if (this.f27008f == 1 && (str = this.f27003a) != null && (list = this.f27005c) != null) {
                return new C6009p(str, this.f27004b, list, this.f27006d, this.f27007e);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f27003a == null) {
                sb.append(" type");
            }
            if (this.f27005c == null) {
                sb.append(" frames");
            }
            if ((1 & this.f27008f) == 0) {
                sb.append(" overflowCount");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p283e5.AbstractC5992F.e.d.a.b.c.AbstractC8121a
        /* JADX INFO: renamed from: b */
        public AbstractC5992F.e.d.a.b.c.AbstractC8121a mo30268b(AbstractC5992F.e.d.a.b.c cVar) {
            this.f27006d = cVar;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.a.b.c.AbstractC8121a
        /* JADX INFO: renamed from: c */
        public AbstractC5992F.e.d.a.b.c.AbstractC8121a mo30269c(List list) {
            if (list == null) {
                throw new NullPointerException("Null frames");
            }
            this.f27005c = list;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.a.b.c.AbstractC8121a
        /* JADX INFO: renamed from: d */
        public AbstractC5992F.e.d.a.b.c.AbstractC8121a mo30270d(int i8) {
            this.f27007e = i8;
            this.f27008f = (byte) (this.f27008f | 1);
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.a.b.c.AbstractC8121a
        /* JADX INFO: renamed from: e */
        public AbstractC5992F.e.d.a.b.c.AbstractC8121a mo30271e(String str) {
            this.f27004b = str;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.a.b.c.AbstractC8121a
        /* JADX INFO: renamed from: f */
        public AbstractC5992F.e.d.a.b.c.AbstractC8121a mo30272f(String str) {
            if (str == null) {
                throw new NullPointerException("Null type");
            }
            this.f27003a = str;
            return this;
        }
    }

    @Override // p283e5.AbstractC5992F.e.d.a.b.c
    /* JADX INFO: renamed from: b */
    public AbstractC5992F.e.d.a.b.c mo30262b() {
        return this.f27001d;
    }

    @Override // p283e5.AbstractC5992F.e.d.a.b.c
    /* JADX INFO: renamed from: c */
    public List mo30263c() {
        return this.f27000c;
    }

    @Override // p283e5.AbstractC5992F.e.d.a.b.c
    /* JADX INFO: renamed from: d */
    public int mo30264d() {
        return this.f27002e;
    }

    @Override // p283e5.AbstractC5992F.e.d.a.b.c
    /* JADX INFO: renamed from: e */
    public String mo30265e() {
        return this.f26999b;
    }

    public boolean equals(Object obj) {
        String str;
        AbstractC5992F.e.d.a.b.c cVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5992F.e.d.a.b.c) {
            AbstractC5992F.e.d.a.b.c cVar2 = (AbstractC5992F.e.d.a.b.c) obj;
            if (this.f26998a.equals(cVar2.mo30266f()) && ((str = this.f26999b) != null ? str.equals(cVar2.mo30265e()) : cVar2.mo30265e() == null) && this.f27000c.equals(cVar2.mo30263c()) && ((cVar = this.f27001d) != null ? cVar.equals(cVar2.mo30262b()) : cVar2.mo30262b() == null) && this.f27002e == cVar2.mo30264d()) {
                return true;
            }
        }
        return false;
    }

    @Override // p283e5.AbstractC5992F.e.d.a.b.c
    /* JADX INFO: renamed from: f */
    public String mo30266f() {
        return this.f26998a;
    }

    public int hashCode() {
        int iHashCode = (this.f26998a.hashCode() ^ 1000003) * 1000003;
        String str = this.f26999b;
        int iHashCode2 = (((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f27000c.hashCode()) * 1000003;
        AbstractC5992F.e.d.a.b.c cVar = this.f27001d;
        return ((iHashCode2 ^ (cVar != null ? cVar.hashCode() : 0)) * 1000003) ^ this.f27002e;
    }

    public String toString() {
        return "Exception{type=" + this.f26998a + ", reason=" + this.f26999b + ", frames=" + this.f27000c + ", causedBy=" + this.f27001d + ", overflowCount=" + this.f27002e + "}";
    }

    private C6009p(String str, String str2, List list, AbstractC5992F.e.d.a.b.c cVar, int i8) {
        this.f26998a = str;
        this.f26999b = str2;
        this.f27000c = list;
        this.f27001d = cVar;
        this.f27002e = i8;
    }
}
