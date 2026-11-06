package p076I3;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: I3.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C1115b extends AbstractC1122i {

    /* JADX INFO: renamed from: a */
    private final String f4446a;

    /* JADX INFO: renamed from: b */
    private final Integer f4447b;

    /* JADX INFO: renamed from: c */
    private final C1121h f4448c;

    /* JADX INFO: renamed from: d */
    private final long f4449d;

    /* JADX INFO: renamed from: e */
    private final long f4450e;

    /* JADX INFO: renamed from: f */
    private final Map f4451f;

    /* JADX INFO: renamed from: g */
    private final Integer f4452g;

    /* JADX INFO: renamed from: h */
    private final String f4453h;

    /* JADX INFO: renamed from: i */
    private final byte[] f4454i;

    /* JADX INFO: renamed from: j */
    private final byte[] f4455j;

    /* JADX INFO: renamed from: I3.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC1122i.a {

        /* JADX INFO: renamed from: a */
        private String f4456a;

        /* JADX INFO: renamed from: b */
        private Integer f4457b;

        /* JADX INFO: renamed from: c */
        private C1121h f4458c;

        /* JADX INFO: renamed from: d */
        private Long f4459d;

        /* JADX INFO: renamed from: e */
        private Long f4460e;

        /* JADX INFO: renamed from: f */
        private Map f4461f;

        /* JADX INFO: renamed from: g */
        private Integer f4462g;

        /* JADX INFO: renamed from: h */
        private String f4463h;

        /* JADX INFO: renamed from: i */
        private byte[] f4464i;

        /* JADX INFO: renamed from: j */
        private byte[] f4465j;

        b() {
        }

        @Override // p076I3.AbstractC1122i.a
        /* JADX INFO: renamed from: d */
        public AbstractC1122i mo5008d() {
            String str = "";
            if (this.f4456a == null) {
                str = " transportName";
            }
            if (this.f4458c == null) {
                str = str + " encodedPayload";
            }
            if (this.f4459d == null) {
                str = str + " eventMillis";
            }
            if (this.f4460e == null) {
                str = str + " uptimeMillis";
            }
            if (this.f4461f == null) {
                str = str + " autoMetadata";
            }
            if (str.isEmpty()) {
                return new C1115b(this.f4456a, this.f4457b, this.f4458c, this.f4459d.longValue(), this.f4460e.longValue(), this.f4461f, this.f4462g, this.f4463h, this.f4464i, this.f4465j);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p076I3.AbstractC1122i.a
        /* JADX INFO: renamed from: e */
        protected Map mo5009e() {
            Map map = this.f4461f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // p076I3.AbstractC1122i.a
        /* JADX INFO: renamed from: f */
        protected AbstractC1122i.a mo5010f(Map map) {
            if (map == null) {
                throw new NullPointerException("Null autoMetadata");
            }
            this.f4461f = map;
            return this;
        }

        @Override // p076I3.AbstractC1122i.a
        /* JADX INFO: renamed from: g */
        public AbstractC1122i.a mo5011g(Integer num) {
            this.f4457b = num;
            return this;
        }

        @Override // p076I3.AbstractC1122i.a
        /* JADX INFO: renamed from: h */
        public AbstractC1122i.a mo5012h(C1121h c1121h) {
            if (c1121h == null) {
                throw new NullPointerException("Null encodedPayload");
            }
            this.f4458c = c1121h;
            return this;
        }

        @Override // p076I3.AbstractC1122i.a
        /* JADX INFO: renamed from: i */
        public AbstractC1122i.a mo5013i(long j8) {
            this.f4459d = Long.valueOf(j8);
            return this;
        }

        @Override // p076I3.AbstractC1122i.a
        /* JADX INFO: renamed from: j */
        public AbstractC1122i.a mo5014j(byte[] bArr) {
            this.f4464i = bArr;
            return this;
        }

        @Override // p076I3.AbstractC1122i.a
        /* JADX INFO: renamed from: k */
        public AbstractC1122i.a mo5015k(byte[] bArr) {
            this.f4465j = bArr;
            return this;
        }

        @Override // p076I3.AbstractC1122i.a
        /* JADX INFO: renamed from: l */
        public AbstractC1122i.a mo5016l(Integer num) {
            this.f4462g = num;
            return this;
        }

        @Override // p076I3.AbstractC1122i.a
        /* JADX INFO: renamed from: m */
        public AbstractC1122i.a mo5017m(String str) {
            this.f4463h = str;
            return this;
        }

        @Override // p076I3.AbstractC1122i.a
        /* JADX INFO: renamed from: n */
        public AbstractC1122i.a mo5018n(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f4456a = str;
            return this;
        }

        @Override // p076I3.AbstractC1122i.a
        /* JADX INFO: renamed from: o */
        public AbstractC1122i.a mo5019o(long j8) {
            this.f4460e = Long.valueOf(j8);
            return this;
        }
    }

    @Override // p076I3.AbstractC1122i
    /* JADX INFO: renamed from: c */
    protected Map mo4998c() {
        return this.f4451f;
    }

    @Override // p076I3.AbstractC1122i
    /* JADX INFO: renamed from: d */
    public Integer mo4999d() {
        return this.f4447b;
    }

    @Override // p076I3.AbstractC1122i
    /* JADX INFO: renamed from: e */
    public C1121h mo5000e() {
        return this.f4448c;
    }

    public boolean equals(Object obj) {
        Integer num;
        Integer num2;
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1122i) {
            AbstractC1122i abstractC1122i = (AbstractC1122i) obj;
            if (this.f4446a.equals(abstractC1122i.mo5006n()) && ((num = this.f4447b) != null ? num.equals(abstractC1122i.mo4999d()) : abstractC1122i.mo4999d() == null) && this.f4448c.equals(abstractC1122i.mo5000e()) && this.f4449d == abstractC1122i.mo5001f() && this.f4450e == abstractC1122i.mo5007o() && this.f4451f.equals(abstractC1122i.mo4998c()) && ((num2 = this.f4452g) != null ? num2.equals(abstractC1122i.mo5004l()) : abstractC1122i.mo5004l() == null) && ((str = this.f4453h) != null ? str.equals(abstractC1122i.mo5005m()) : abstractC1122i.mo5005m() == null)) {
                boolean z8 = abstractC1122i instanceof C1115b;
                if (Arrays.equals(this.f4454i, z8 ? ((C1115b) abstractC1122i).f4454i : abstractC1122i.mo5002g())) {
                    if (Arrays.equals(this.f4455j, z8 ? ((C1115b) abstractC1122i).f4455j : abstractC1122i.mo5003h())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // p076I3.AbstractC1122i
    /* JADX INFO: renamed from: f */
    public long mo5001f() {
        return this.f4449d;
    }

    @Override // p076I3.AbstractC1122i
    /* JADX INFO: renamed from: g */
    public byte[] mo5002g() {
        return this.f4454i;
    }

    @Override // p076I3.AbstractC1122i
    /* JADX INFO: renamed from: h */
    public byte[] mo5003h() {
        return this.f4455j;
    }

    public int hashCode() {
        int iHashCode = (this.f4446a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f4447b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f4448c.hashCode()) * 1000003;
        long j8 = this.f4449d;
        int i8 = (iHashCode2 ^ ((int) (j8 ^ (j8 >>> 32)))) * 1000003;
        long j9 = this.f4450e;
        int iHashCode3 = (((i8 ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003) ^ this.f4451f.hashCode()) * 1000003;
        Integer num2 = this.f4452g;
        int iHashCode4 = (iHashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str = this.f4453h;
        return ((((iHashCode4 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ Arrays.hashCode(this.f4454i)) * 1000003) ^ Arrays.hashCode(this.f4455j);
    }

    @Override // p076I3.AbstractC1122i
    /* JADX INFO: renamed from: l */
    public Integer mo5004l() {
        return this.f4452g;
    }

    @Override // p076I3.AbstractC1122i
    /* JADX INFO: renamed from: m */
    public String mo5005m() {
        return this.f4453h;
    }

    @Override // p076I3.AbstractC1122i
    /* JADX INFO: renamed from: n */
    public String mo5006n() {
        return this.f4446a;
    }

    @Override // p076I3.AbstractC1122i
    /* JADX INFO: renamed from: o */
    public long mo5007o() {
        return this.f4450e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.f4446a + ", code=" + this.f4447b + ", encodedPayload=" + this.f4448c + ", eventMillis=" + this.f4449d + ", uptimeMillis=" + this.f4450e + ", autoMetadata=" + this.f4451f + ", productId=" + this.f4452g + ", pseudonymousId=" + this.f4453h + ", experimentIdsClear=" + Arrays.toString(this.f4454i) + ", experimentIdsEncrypted=" + Arrays.toString(this.f4455j) + "}";
    }

    private C1115b(String str, Integer num, C1121h c1121h, long j8, long j9, Map map, Integer num2, String str2, byte[] bArr, byte[] bArr2) {
        this.f4446a = str;
        this.f4447b = num;
        this.f4448c = c1121h;
        this.f4449d = j8;
        this.f4450e = j9;
        this.f4451f = map;
        this.f4452g = num2;
        this.f4453h = str2;
        this.f4454i = bArr;
        this.f4455j = bArr2;
    }
}
