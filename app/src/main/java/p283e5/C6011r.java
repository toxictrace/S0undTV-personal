package p283e5;

import java.util.List;

/* JADX INFO: renamed from: e5.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6011r extends AbstractC5992F.e.d.a.b.AbstractC8124e {

    /* JADX INFO: renamed from: a */
    private final String f27016a;

    /* JADX INFO: renamed from: b */
    private final int f27017b;

    /* JADX INFO: renamed from: c */
    private final List f27018c;

    /* JADX INFO: renamed from: e5.r$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8125a {

        /* JADX INFO: renamed from: a */
        private String f27019a;

        /* JADX INFO: renamed from: b */
        private int f27020b;

        /* JADX INFO: renamed from: c */
        private List f27021c;

        /* JADX INFO: renamed from: d */
        private byte f27022d;

        b() {
        }

        @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8125a
        /* JADX INFO: renamed from: a */
        public AbstractC5992F.e.d.a.b.AbstractC8124e mo30285a() {
            String str;
            List list;
            if (this.f27022d == 1 && (str = this.f27019a) != null && (list = this.f27021c) != null) {
                return new C6011r(str, this.f27020b, list);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f27019a == null) {
                sb.append(" name");
            }
            if ((1 & this.f27022d) == 0) {
                sb.append(" importance");
            }
            if (this.f27021c == null) {
                sb.append(" frames");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8125a
        /* JADX INFO: renamed from: b */
        public AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8125a mo30286b(List list) {
            if (list == null) {
                throw new NullPointerException("Null frames");
            }
            this.f27021c = list;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8125a
        /* JADX INFO: renamed from: c */
        public AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8125a mo30287c(int i8) {
            this.f27020b = i8;
            this.f27022d = (byte) (this.f27022d | 1);
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8125a
        /* JADX INFO: renamed from: d */
        public AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8125a mo30288d(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.f27019a = str;
            return this;
        }
    }

    @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8124e
    /* JADX INFO: renamed from: b */
    public List mo30282b() {
        return this.f27018c;
    }

    @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8124e
    /* JADX INFO: renamed from: c */
    public int mo30283c() {
        return this.f27017b;
    }

    @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8124e
    /* JADX INFO: renamed from: d */
    public String mo30284d() {
        return this.f27016a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5992F.e.d.a.b.AbstractC8124e) {
            AbstractC5992F.e.d.a.b.AbstractC8124e abstractC8124e = (AbstractC5992F.e.d.a.b.AbstractC8124e) obj;
            if (this.f27016a.equals(abstractC8124e.mo30284d()) && this.f27017b == abstractC8124e.mo30283c() && this.f27018c.equals(abstractC8124e.mo30282b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f27016a.hashCode() ^ 1000003) * 1000003) ^ this.f27017b) * 1000003) ^ this.f27018c.hashCode();
    }

    public String toString() {
        return "Thread{name=" + this.f27016a + ", importance=" + this.f27017b + ", frames=" + this.f27018c + "}";
    }

    private C6011r(String str, int i8, List list) {
        this.f27016a = str;
        this.f27017b = i8;
        this.f27018c = list;
    }
}
