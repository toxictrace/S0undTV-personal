package p283e5;

import java.util.List;

/* JADX INFO: renamed from: e5.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6007n extends AbstractC5992F.e.d.a.b {

    /* JADX INFO: renamed from: a */
    private final List f26979a;

    /* JADX INFO: renamed from: b */
    private final AbstractC5992F.e.d.a.b.c f26980b;

    /* JADX INFO: renamed from: c */
    private final AbstractC5992F.a f26981c;

    /* JADX INFO: renamed from: d */
    private final AbstractC5992F.e.d.a.b.AbstractC8122d f26982d;

    /* JADX INFO: renamed from: e */
    private final List f26983e;

    /* JADX INFO: renamed from: e5.n$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC5992F.e.d.a.b.AbstractC8120b {

        /* JADX INFO: renamed from: a */
        private List f26984a;

        /* JADX INFO: renamed from: b */
        private AbstractC5992F.e.d.a.b.c f26985b;

        /* JADX INFO: renamed from: c */
        private AbstractC5992F.a f26986c;

        /* JADX INFO: renamed from: d */
        private AbstractC5992F.e.d.a.b.AbstractC8122d f26987d;

        /* JADX INFO: renamed from: e */
        private List f26988e;

        b() {
        }

        @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8120b
        /* JADX INFO: renamed from: a */
        public AbstractC5992F.e.d.a.b mo30255a() {
            List list;
            AbstractC5992F.e.d.a.b.AbstractC8122d abstractC8122d = this.f26987d;
            if (abstractC8122d != null && (list = this.f26988e) != null) {
                return new C6007n(this.f26984a, this.f26985b, this.f26986c, abstractC8122d, list);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f26987d == null) {
                sb.append(" signal");
            }
            if (this.f26988e == null) {
                sb.append(" binaries");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8120b
        /* JADX INFO: renamed from: b */
        public AbstractC5992F.e.d.a.b.AbstractC8120b mo30256b(AbstractC5992F.a aVar) {
            this.f26986c = aVar;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8120b
        /* JADX INFO: renamed from: c */
        public AbstractC5992F.e.d.a.b.AbstractC8120b mo30257c(List list) {
            if (list == null) {
                throw new NullPointerException("Null binaries");
            }
            this.f26988e = list;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8120b
        /* JADX INFO: renamed from: d */
        public AbstractC5992F.e.d.a.b.AbstractC8120b mo30258d(AbstractC5992F.e.d.a.b.c cVar) {
            this.f26985b = cVar;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8120b
        /* JADX INFO: renamed from: e */
        public AbstractC5992F.e.d.a.b.AbstractC8120b mo30259e(AbstractC5992F.e.d.a.b.AbstractC8122d abstractC8122d) {
            if (abstractC8122d == null) {
                throw new NullPointerException("Null signal");
            }
            this.f26987d = abstractC8122d;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8120b
        /* JADX INFO: renamed from: f */
        public AbstractC5992F.e.d.a.b.AbstractC8120b mo30260f(List list) {
            this.f26984a = list;
            return this;
        }
    }

    @Override // p283e5.AbstractC5992F.e.d.a.b
    /* JADX INFO: renamed from: b */
    public AbstractC5992F.a mo30238b() {
        return this.f26981c;
    }

    @Override // p283e5.AbstractC5992F.e.d.a.b
    /* JADX INFO: renamed from: c */
    public List mo30239c() {
        return this.f26983e;
    }

    @Override // p283e5.AbstractC5992F.e.d.a.b
    /* JADX INFO: renamed from: d */
    public AbstractC5992F.e.d.a.b.c mo30240d() {
        return this.f26980b;
    }

    @Override // p283e5.AbstractC5992F.e.d.a.b
    /* JADX INFO: renamed from: e */
    public AbstractC5992F.e.d.a.b.AbstractC8122d mo30241e() {
        return this.f26982d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5992F.e.d.a.b) {
            AbstractC5992F.e.d.a.b bVar = (AbstractC5992F.e.d.a.b) obj;
            List list = this.f26979a;
            if (list != null ? list.equals(bVar.mo30242f()) : bVar.mo30242f() == null) {
                AbstractC5992F.e.d.a.b.c cVar = this.f26980b;
                if (cVar != null ? cVar.equals(bVar.mo30240d()) : bVar.mo30240d() == null) {
                    AbstractC5992F.a aVar = this.f26981c;
                    if (aVar != null ? aVar.equals(bVar.mo30238b()) : bVar.mo30238b() == null) {
                        if (this.f26982d.equals(bVar.mo30241e()) && this.f26983e.equals(bVar.mo30239c())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // p283e5.AbstractC5992F.e.d.a.b
    /* JADX INFO: renamed from: f */
    public List mo30242f() {
        return this.f26979a;
    }

    public int hashCode() {
        List list = this.f26979a;
        int iHashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        AbstractC5992F.e.d.a.b.c cVar = this.f26980b;
        int iHashCode2 = (iHashCode ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        AbstractC5992F.a aVar = this.f26981c;
        return ((((iHashCode2 ^ (aVar != null ? aVar.hashCode() : 0)) * 1000003) ^ this.f26982d.hashCode()) * 1000003) ^ this.f26983e.hashCode();
    }

    public String toString() {
        return "Execution{threads=" + this.f26979a + ", exception=" + this.f26980b + ", appExitInfo=" + this.f26981c + ", signal=" + this.f26982d + ", binaries=" + this.f26983e + "}";
    }

    private C6007n(List list, AbstractC5992F.e.d.a.b.c cVar, AbstractC5992F.a aVar, AbstractC5992F.e.d.a.b.AbstractC8122d abstractC8122d, List list2) {
        this.f26979a = list;
        this.f26980b = cVar;
        this.f26981c = aVar;
        this.f26982d = abstractC8122d;
        this.f26983e = list2;
    }
}
