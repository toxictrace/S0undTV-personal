package p459x5;

/* JADX INFO: renamed from: x5.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C7780b extends AbstractC7784f {

    /* JADX INFO: renamed from: a */
    private final String f33739a;

    /* JADX INFO: renamed from: b */
    private final long f33740b;

    /* JADX INFO: renamed from: c */
    private final AbstractC7784f.b f33741c;

    /* JADX INFO: renamed from: x5.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC7784f.a {

        /* JADX INFO: renamed from: a */
        private String f33742a;

        /* JADX INFO: renamed from: b */
        private Long f33743b;

        /* JADX INFO: renamed from: c */
        private AbstractC7784f.b f33744c;

        b() {
        }

        @Override // p459x5.AbstractC7784f.a
        /* JADX INFO: renamed from: a */
        public AbstractC7784f mo36107a() {
            String str = "";
            if (this.f33743b == null) {
                str = " tokenExpirationTimestamp";
            }
            if (str.isEmpty()) {
                return new C7780b(this.f33742a, this.f33743b.longValue(), this.f33744c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p459x5.AbstractC7784f.a
        /* JADX INFO: renamed from: b */
        public AbstractC7784f.a mo36108b(AbstractC7784f.b bVar) {
            this.f33744c = bVar;
            return this;
        }

        @Override // p459x5.AbstractC7784f.a
        /* JADX INFO: renamed from: c */
        public AbstractC7784f.a mo36109c(String str) {
            this.f33742a = str;
            return this;
        }

        @Override // p459x5.AbstractC7784f.a
        /* JADX INFO: renamed from: d */
        public AbstractC7784f.a mo36110d(long j8) {
            this.f33743b = Long.valueOf(j8);
            return this;
        }
    }

    @Override // p459x5.AbstractC7784f
    /* JADX INFO: renamed from: b */
    public AbstractC7784f.b mo36104b() {
        return this.f33741c;
    }

    @Override // p459x5.AbstractC7784f
    /* JADX INFO: renamed from: c */
    public String mo36105c() {
        return this.f33739a;
    }

    @Override // p459x5.AbstractC7784f
    /* JADX INFO: renamed from: d */
    public long mo36106d() {
        return this.f33740b;
    }

    public boolean equals(Object obj) {
        AbstractC7784f.b bVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC7784f) {
            AbstractC7784f abstractC7784f = (AbstractC7784f) obj;
            String str = this.f33739a;
            if (str != null ? str.equals(abstractC7784f.mo36105c()) : abstractC7784f.mo36105c() == null) {
                if (this.f33740b == abstractC7784f.mo36106d() && ((bVar = this.f33741c) != null ? bVar.equals(abstractC7784f.mo36104b()) : abstractC7784f.mo36104b() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f33739a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j8 = this.f33740b;
        int i8 = (((iHashCode ^ 1000003) * 1000003) ^ ((int) (j8 ^ (j8 >>> 32)))) * 1000003;
        AbstractC7784f.b bVar = this.f33741c;
        return i8 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "TokenResult{token=" + this.f33739a + ", tokenExpirationTimestamp=" + this.f33740b + ", responseCode=" + this.f33741c + "}";
    }

    private C7780b(String str, long j8, AbstractC7784f.b bVar) {
        this.f33739a = str;
        this.f33740b = j8;
        this.f33741c = bVar;
    }
}
