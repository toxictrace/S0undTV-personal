package p283e5;

/* JADX INFO: renamed from: e5.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6016w extends AbstractC5992F.e.d.AbstractC8130e {

    /* JADX INFO: renamed from: a */
    private final AbstractC5992F.e.d.AbstractC8130e.b f27058a;

    /* JADX INFO: renamed from: b */
    private final String f27059b;

    /* JADX INFO: renamed from: c */
    private final String f27060c;

    /* JADX INFO: renamed from: d */
    private final long f27061d;

    /* JADX INFO: renamed from: e5.w$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC5992F.e.d.AbstractC8130e.a {

        /* JADX INFO: renamed from: a */
        private AbstractC5992F.e.d.AbstractC8130e.b f27062a;

        /* JADX INFO: renamed from: b */
        private String f27063b;

        /* JADX INFO: renamed from: c */
        private String f27064c;

        /* JADX INFO: renamed from: d */
        private long f27065d;

        /* JADX INFO: renamed from: e */
        private byte f27066e;

        b() {
        }

        @Override // p283e5.AbstractC5992F.e.d.AbstractC8130e.a
        /* JADX INFO: renamed from: a */
        public AbstractC5992F.e.d.AbstractC8130e mo30341a() {
            AbstractC5992F.e.d.AbstractC8130e.b bVar;
            String str;
            String str2;
            if (this.f27066e == 1 && (bVar = this.f27062a) != null && (str = this.f27063b) != null && (str2 = this.f27064c) != null) {
                return new C6016w(bVar, str, str2, this.f27065d);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f27062a == null) {
                sb.append(" rolloutVariant");
            }
            if (this.f27063b == null) {
                sb.append(" parameterKey");
            }
            if (this.f27064c == null) {
                sb.append(" parameterValue");
            }
            if ((1 & this.f27066e) == 0) {
                sb.append(" templateVersion");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p283e5.AbstractC5992F.e.d.AbstractC8130e.a
        /* JADX INFO: renamed from: b */
        public AbstractC5992F.e.d.AbstractC8130e.a mo30342b(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterKey");
            }
            this.f27063b = str;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.AbstractC8130e.a
        /* JADX INFO: renamed from: c */
        public AbstractC5992F.e.d.AbstractC8130e.a mo30343c(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterValue");
            }
            this.f27064c = str;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.AbstractC8130e.a
        /* JADX INFO: renamed from: d */
        public AbstractC5992F.e.d.AbstractC8130e.a mo30344d(AbstractC5992F.e.d.AbstractC8130e.b bVar) {
            if (bVar == null) {
                throw new NullPointerException("Null rolloutVariant");
            }
            this.f27062a = bVar;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.AbstractC8130e.a
        /* JADX INFO: renamed from: e */
        public AbstractC5992F.e.d.AbstractC8130e.a mo30345e(long j8) {
            this.f27065d = j8;
            this.f27066e = (byte) (this.f27066e | 1);
            return this;
        }
    }

    @Override // p283e5.AbstractC5992F.e.d.AbstractC8130e
    /* JADX INFO: renamed from: b */
    public String mo30337b() {
        return this.f27059b;
    }

    @Override // p283e5.AbstractC5992F.e.d.AbstractC8130e
    /* JADX INFO: renamed from: c */
    public String mo30338c() {
        return this.f27060c;
    }

    @Override // p283e5.AbstractC5992F.e.d.AbstractC8130e
    /* JADX INFO: renamed from: d */
    public AbstractC5992F.e.d.AbstractC8130e.b mo30339d() {
        return this.f27058a;
    }

    @Override // p283e5.AbstractC5992F.e.d.AbstractC8130e
    /* JADX INFO: renamed from: e */
    public long mo30340e() {
        return this.f27061d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5992F.e.d.AbstractC8130e) {
            AbstractC5992F.e.d.AbstractC8130e abstractC8130e = (AbstractC5992F.e.d.AbstractC8130e) obj;
            if (this.f27058a.equals(abstractC8130e.mo30339d()) && this.f27059b.equals(abstractC8130e.mo30337b()) && this.f27060c.equals(abstractC8130e.mo30338c()) && this.f27061d == abstractC8130e.mo30340e()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((((this.f27058a.hashCode() ^ 1000003) * 1000003) ^ this.f27059b.hashCode()) * 1000003) ^ this.f27060c.hashCode()) * 1000003;
        long j8 = this.f27061d;
        return iHashCode ^ ((int) (j8 ^ (j8 >>> 32)));
    }

    public String toString() {
        return "RolloutAssignment{rolloutVariant=" + this.f27058a + ", parameterKey=" + this.f27059b + ", parameterValue=" + this.f27060c + ", templateVersion=" + this.f27061d + "}";
    }

    private C6016w(AbstractC5992F.e.d.AbstractC8130e.b bVar, String str, String str2, long j8) {
        this.f27058a = bVar;
        this.f27059b = str;
        this.f27060c = str2;
        this.f27061d = j8;
    }
}
