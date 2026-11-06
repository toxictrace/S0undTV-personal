package p067H3;

import java.util.List;

/* JADX INFO: renamed from: H3.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C0938k extends AbstractC0948u {

    /* JADX INFO: renamed from: a */
    private final long f3708a;

    /* JADX INFO: renamed from: b */
    private final long f3709b;

    /* JADX INFO: renamed from: c */
    private final AbstractC0942o f3710c;

    /* JADX INFO: renamed from: d */
    private final Integer f3711d;

    /* JADX INFO: renamed from: e */
    private final String f3712e;

    /* JADX INFO: renamed from: f */
    private final List f3713f;

    /* JADX INFO: renamed from: g */
    private final EnumC0951x f3714g;

    /* JADX INFO: renamed from: H3.k$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC0948u.a {

        /* JADX INFO: renamed from: a */
        private Long f3715a;

        /* JADX INFO: renamed from: b */
        private Long f3716b;

        /* JADX INFO: renamed from: c */
        private AbstractC0942o f3717c;

        /* JADX INFO: renamed from: d */
        private Integer f3718d;

        /* JADX INFO: renamed from: e */
        private String f3719e;

        /* JADX INFO: renamed from: f */
        private List f3720f;

        /* JADX INFO: renamed from: g */
        private EnumC0951x f3721g;

        b() {
        }

        @Override // p067H3.AbstractC0948u.a
        /* JADX INFO: renamed from: a */
        public AbstractC0948u mo4132a() {
            String str = "";
            if (this.f3715a == null) {
                str = " requestTimeMs";
            }
            if (this.f3716b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new C0938k(this.f3715a.longValue(), this.f3716b.longValue(), this.f3717c, this.f3718d, this.f3719e, this.f3720f, this.f3721g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p067H3.AbstractC0948u.a
        /* JADX INFO: renamed from: b */
        public AbstractC0948u.a mo4133b(AbstractC0942o abstractC0942o) {
            this.f3717c = abstractC0942o;
            return this;
        }

        @Override // p067H3.AbstractC0948u.a
        /* JADX INFO: renamed from: c */
        public AbstractC0948u.a mo4134c(List list) {
            this.f3720f = list;
            return this;
        }

        @Override // p067H3.AbstractC0948u.a
        /* JADX INFO: renamed from: d */
        AbstractC0948u.a mo4135d(Integer num) {
            this.f3718d = num;
            return this;
        }

        @Override // p067H3.AbstractC0948u.a
        /* JADX INFO: renamed from: e */
        AbstractC0948u.a mo4136e(String str) {
            this.f3719e = str;
            return this;
        }

        @Override // p067H3.AbstractC0948u.a
        /* JADX INFO: renamed from: f */
        public AbstractC0948u.a mo4137f(EnumC0951x enumC0951x) {
            this.f3721g = enumC0951x;
            return this;
        }

        @Override // p067H3.AbstractC0948u.a
        /* JADX INFO: renamed from: g */
        public AbstractC0948u.a mo4138g(long j8) {
            this.f3715a = Long.valueOf(j8);
            return this;
        }

        @Override // p067H3.AbstractC0948u.a
        /* JADX INFO: renamed from: h */
        public AbstractC0948u.a mo4139h(long j8) {
            this.f3716b = Long.valueOf(j8);
            return this;
        }
    }

    @Override // p067H3.AbstractC0948u
    /* JADX INFO: renamed from: b */
    public AbstractC0942o mo4125b() {
        return this.f3710c;
    }

    @Override // p067H3.AbstractC0948u
    /* JADX INFO: renamed from: c */
    public List mo4126c() {
        return this.f3713f;
    }

    @Override // p067H3.AbstractC0948u
    /* JADX INFO: renamed from: d */
    public Integer mo4127d() {
        return this.f3711d;
    }

    @Override // p067H3.AbstractC0948u
    /* JADX INFO: renamed from: e */
    public String mo4128e() {
        return this.f3712e;
    }

    public boolean equals(Object obj) {
        AbstractC0942o abstractC0942o;
        Integer num;
        String str;
        List list;
        EnumC0951x enumC0951x;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0948u) {
            AbstractC0948u abstractC0948u = (AbstractC0948u) obj;
            if (this.f3708a == abstractC0948u.mo4130g() && this.f3709b == abstractC0948u.mo4131h() && ((abstractC0942o = this.f3710c) != null ? abstractC0942o.equals(abstractC0948u.mo4125b()) : abstractC0948u.mo4125b() == null) && ((num = this.f3711d) != null ? num.equals(abstractC0948u.mo4127d()) : abstractC0948u.mo4127d() == null) && ((str = this.f3712e) != null ? str.equals(abstractC0948u.mo4128e()) : abstractC0948u.mo4128e() == null) && ((list = this.f3713f) != null ? list.equals(abstractC0948u.mo4126c()) : abstractC0948u.mo4126c() == null) && ((enumC0951x = this.f3714g) != null ? enumC0951x.equals(abstractC0948u.mo4129f()) : abstractC0948u.mo4129f() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // p067H3.AbstractC0948u
    /* JADX INFO: renamed from: f */
    public EnumC0951x mo4129f() {
        return this.f3714g;
    }

    @Override // p067H3.AbstractC0948u
    /* JADX INFO: renamed from: g */
    public long mo4130g() {
        return this.f3708a;
    }

    @Override // p067H3.AbstractC0948u
    /* JADX INFO: renamed from: h */
    public long mo4131h() {
        return this.f3709b;
    }

    public int hashCode() {
        long j8 = this.f3708a;
        long j9 = this.f3709b;
        int i8 = (((((int) (j8 ^ (j8 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003;
        AbstractC0942o abstractC0942o = this.f3710c;
        int iHashCode = (i8 ^ (abstractC0942o == null ? 0 : abstractC0942o.hashCode())) * 1000003;
        Integer num = this.f3711d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f3712e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f3713f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        EnumC0951x enumC0951x = this.f3714g;
        return iHashCode4 ^ (enumC0951x != null ? enumC0951x.hashCode() : 0);
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.f3708a + ", requestUptimeMs=" + this.f3709b + ", clientInfo=" + this.f3710c + ", logSource=" + this.f3711d + ", logSourceName=" + this.f3712e + ", logEvents=" + this.f3713f + ", qosTier=" + this.f3714g + "}";
    }

    private C0938k(long j8, long j9, AbstractC0942o abstractC0942o, Integer num, String str, List list, EnumC0951x enumC0951x) {
        this.f3708a = j8;
        this.f3709b = j9;
        this.f3710c = abstractC0942o;
        this.f3711d = num;
        this.f3712e = str;
        this.f3713f = list;
        this.f3714g = enumC0951x;
    }
}
