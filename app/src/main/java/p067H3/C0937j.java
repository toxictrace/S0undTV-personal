package p067H3;

import java.util.Arrays;

/* JADX INFO: renamed from: H3.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C0937j extends AbstractC0947t {

    /* JADX INFO: renamed from: a */
    private final long f3690a;

    /* JADX INFO: renamed from: b */
    private final Integer f3691b;

    /* JADX INFO: renamed from: c */
    private final AbstractC0943p f3692c;

    /* JADX INFO: renamed from: d */
    private final long f3693d;

    /* JADX INFO: renamed from: e */
    private final byte[] f3694e;

    /* JADX INFO: renamed from: f */
    private final String f3695f;

    /* JADX INFO: renamed from: g */
    private final long f3696g;

    /* JADX INFO: renamed from: h */
    private final AbstractC0950w f3697h;

    /* JADX INFO: renamed from: i */
    private final AbstractC0944q f3698i;

    /* JADX INFO: renamed from: H3.j$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC0947t.a {

        /* JADX INFO: renamed from: a */
        private Long f3699a;

        /* JADX INFO: renamed from: b */
        private Integer f3700b;

        /* JADX INFO: renamed from: c */
        private AbstractC0943p f3701c;

        /* JADX INFO: renamed from: d */
        private Long f3702d;

        /* JADX INFO: renamed from: e */
        private byte[] f3703e;

        /* JADX INFO: renamed from: f */
        private String f3704f;

        /* JADX INFO: renamed from: g */
        private Long f3705g;

        /* JADX INFO: renamed from: h */
        private AbstractC0950w f3706h;

        /* JADX INFO: renamed from: i */
        private AbstractC0944q f3707i;

        b() {
        }

        @Override // p067H3.AbstractC0947t.a
        /* JADX INFO: renamed from: a */
        public AbstractC0947t mo4115a() {
            String str = "";
            if (this.f3699a == null) {
                str = " eventTimeMs";
            }
            if (this.f3702d == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f3705g == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new C0937j(this.f3699a.longValue(), this.f3700b, this.f3701c, this.f3702d.longValue(), this.f3703e, this.f3704f, this.f3705g.longValue(), this.f3706h, this.f3707i);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p067H3.AbstractC0947t.a
        /* JADX INFO: renamed from: b */
        public AbstractC0947t.a mo4116b(AbstractC0943p abstractC0943p) {
            this.f3701c = abstractC0943p;
            return this;
        }

        @Override // p067H3.AbstractC0947t.a
        /* JADX INFO: renamed from: c */
        public AbstractC0947t.a mo4117c(Integer num) {
            this.f3700b = num;
            return this;
        }

        @Override // p067H3.AbstractC0947t.a
        /* JADX INFO: renamed from: d */
        public AbstractC0947t.a mo4118d(long j8) {
            this.f3699a = Long.valueOf(j8);
            return this;
        }

        @Override // p067H3.AbstractC0947t.a
        /* JADX INFO: renamed from: e */
        public AbstractC0947t.a mo4119e(long j8) {
            this.f3702d = Long.valueOf(j8);
            return this;
        }

        @Override // p067H3.AbstractC0947t.a
        /* JADX INFO: renamed from: f */
        public AbstractC0947t.a mo4120f(AbstractC0944q abstractC0944q) {
            this.f3707i = abstractC0944q;
            return this;
        }

        @Override // p067H3.AbstractC0947t.a
        /* JADX INFO: renamed from: g */
        public AbstractC0947t.a mo4121g(AbstractC0950w abstractC0950w) {
            this.f3706h = abstractC0950w;
            return this;
        }

        @Override // p067H3.AbstractC0947t.a
        /* JADX INFO: renamed from: h */
        AbstractC0947t.a mo4122h(byte[] bArr) {
            this.f3703e = bArr;
            return this;
        }

        @Override // p067H3.AbstractC0947t.a
        /* JADX INFO: renamed from: i */
        AbstractC0947t.a mo4123i(String str) {
            this.f3704f = str;
            return this;
        }

        @Override // p067H3.AbstractC0947t.a
        /* JADX INFO: renamed from: j */
        public AbstractC0947t.a mo4124j(long j8) {
            this.f3705g = Long.valueOf(j8);
            return this;
        }
    }

    @Override // p067H3.AbstractC0947t
    /* JADX INFO: renamed from: b */
    public AbstractC0943p mo4106b() {
        return this.f3692c;
    }

    @Override // p067H3.AbstractC0947t
    /* JADX INFO: renamed from: c */
    public Integer mo4107c() {
        return this.f3691b;
    }

    @Override // p067H3.AbstractC0947t
    /* JADX INFO: renamed from: d */
    public long mo4108d() {
        return this.f3690a;
    }

    @Override // p067H3.AbstractC0947t
    /* JADX INFO: renamed from: e */
    public long mo4109e() {
        return this.f3693d;
    }

    public boolean equals(Object obj) {
        Integer num;
        AbstractC0943p abstractC0943p;
        String str;
        AbstractC0950w abstractC0950w;
        AbstractC0944q abstractC0944q;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0947t) {
            AbstractC0947t abstractC0947t = (AbstractC0947t) obj;
            if (this.f3690a == abstractC0947t.mo4108d() && ((num = this.f3691b) != null ? num.equals(abstractC0947t.mo4107c()) : abstractC0947t.mo4107c() == null) && ((abstractC0943p = this.f3692c) != null ? abstractC0943p.equals(abstractC0947t.mo4106b()) : abstractC0947t.mo4106b() == null) && this.f3693d == abstractC0947t.mo4109e()) {
                if (Arrays.equals(this.f3694e, abstractC0947t instanceof C0937j ? ((C0937j) abstractC0947t).f3694e : abstractC0947t.mo4112h()) && ((str = this.f3695f) != null ? str.equals(abstractC0947t.mo4113i()) : abstractC0947t.mo4113i() == null) && this.f3696g == abstractC0947t.mo4114j() && ((abstractC0950w = this.f3697h) != null ? abstractC0950w.equals(abstractC0947t.mo4111g()) : abstractC0947t.mo4111g() == null) && ((abstractC0944q = this.f3698i) != null ? abstractC0944q.equals(abstractC0947t.mo4110f()) : abstractC0947t.mo4110f() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p067H3.AbstractC0947t
    /* JADX INFO: renamed from: f */
    public AbstractC0944q mo4110f() {
        return this.f3698i;
    }

    @Override // p067H3.AbstractC0947t
    /* JADX INFO: renamed from: g */
    public AbstractC0950w mo4111g() {
        return this.f3697h;
    }

    @Override // p067H3.AbstractC0947t
    /* JADX INFO: renamed from: h */
    public byte[] mo4112h() {
        return this.f3694e;
    }

    public int hashCode() {
        long j8 = this.f3690a;
        int i8 = (((int) (j8 ^ (j8 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f3691b;
        int iHashCode = (i8 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        AbstractC0943p abstractC0943p = this.f3692c;
        int iHashCode2 = abstractC0943p == null ? 0 : abstractC0943p.hashCode();
        long j9 = this.f3693d;
        int iHashCode3 = (((((iHashCode ^ iHashCode2) * 1000003) ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f3694e)) * 1000003;
        String str = this.f3695f;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        long j10 = this.f3696g;
        int i9 = (((iHashCode3 ^ iHashCode4) * 1000003) ^ ((int) ((j10 >>> 32) ^ j10))) * 1000003;
        AbstractC0950w abstractC0950w = this.f3697h;
        int iHashCode5 = (i9 ^ (abstractC0950w == null ? 0 : abstractC0950w.hashCode())) * 1000003;
        AbstractC0944q abstractC0944q = this.f3698i;
        return iHashCode5 ^ (abstractC0944q != null ? abstractC0944q.hashCode() : 0);
    }

    @Override // p067H3.AbstractC0947t
    /* JADX INFO: renamed from: i */
    public String mo4113i() {
        return this.f3695f;
    }

    @Override // p067H3.AbstractC0947t
    /* JADX INFO: renamed from: j */
    public long mo4114j() {
        return this.f3696g;
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.f3690a + ", eventCode=" + this.f3691b + ", complianceData=" + this.f3692c + ", eventUptimeMs=" + this.f3693d + ", sourceExtension=" + Arrays.toString(this.f3694e) + ", sourceExtensionJsonProto3=" + this.f3695f + ", timezoneOffsetSeconds=" + this.f3696g + ", networkConnectionInfo=" + this.f3697h + ", experimentIds=" + this.f3698i + "}";
    }

    private C0937j(long j8, Integer num, AbstractC0943p abstractC0943p, long j9, byte[] bArr, String str, long j10, AbstractC0950w abstractC0950w, AbstractC0944q abstractC0944q) {
        this.f3690a = j8;
        this.f3691b = num;
        this.f3692c = abstractC0943p;
        this.f3693d = j9;
        this.f3694e = bArr;
        this.f3695f = str;
        this.f3696g = j10;
        this.f3697h = abstractC0950w;
        this.f3698i = abstractC0944q;
    }
}
