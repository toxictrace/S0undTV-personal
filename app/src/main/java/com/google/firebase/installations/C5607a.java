package com.google.firebase.installations;

/* JADX INFO: renamed from: com.google.firebase.installations.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5607a extends AbstractC5613g {

    /* JADX INFO: renamed from: a */
    private final String f24248a;

    /* JADX INFO: renamed from: b */
    private final long f24249b;

    /* JADX INFO: renamed from: c */
    private final long f24250c;

    /* JADX INFO: renamed from: com.google.firebase.installations.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC5613g.a {

        /* JADX INFO: renamed from: a */
        private String f24251a;

        /* JADX INFO: renamed from: b */
        private Long f24252b;

        /* JADX INFO: renamed from: c */
        private Long f24253c;

        b() {
        }

        @Override // com.google.firebase.installations.AbstractC5613g.a
        /* JADX INFO: renamed from: a */
        public AbstractC5613g mo27841a() {
            String str = "";
            if (this.f24251a == null) {
                str = " token";
            }
            if (this.f24252b == null) {
                str = str + " tokenExpirationTimestamp";
            }
            if (this.f24253c == null) {
                str = str + " tokenCreationTimestamp";
            }
            if (str.isEmpty()) {
                return new C5607a(this.f24251a, this.f24252b.longValue(), this.f24253c.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.installations.AbstractC5613g.a
        /* JADX INFO: renamed from: b */
        public AbstractC5613g.a mo27842b(String str) {
            if (str == null) {
                throw new NullPointerException("Null token");
            }
            this.f24251a = str;
            return this;
        }

        @Override // com.google.firebase.installations.AbstractC5613g.a
        /* JADX INFO: renamed from: c */
        public AbstractC5613g.a mo27843c(long j8) {
            this.f24253c = Long.valueOf(j8);
            return this;
        }

        @Override // com.google.firebase.installations.AbstractC5613g.a
        /* JADX INFO: renamed from: d */
        public AbstractC5613g.a mo27844d(long j8) {
            this.f24252b = Long.valueOf(j8);
            return this;
        }
    }

    @Override // com.google.firebase.installations.AbstractC5613g
    /* JADX INFO: renamed from: b */
    public String mo27838b() {
        return this.f24248a;
    }

    @Override // com.google.firebase.installations.AbstractC5613g
    /* JADX INFO: renamed from: c */
    public long mo27839c() {
        return this.f24250c;
    }

    @Override // com.google.firebase.installations.AbstractC5613g
    /* JADX INFO: renamed from: d */
    public long mo27840d() {
        return this.f24249b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5613g) {
            AbstractC5613g abstractC5613g = (AbstractC5613g) obj;
            if (this.f24248a.equals(abstractC5613g.mo27838b()) && this.f24249b == abstractC5613g.mo27840d() && this.f24250c == abstractC5613g.mo27839c()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f24248a.hashCode() ^ 1000003) * 1000003;
        long j8 = this.f24249b;
        long j9 = this.f24250c;
        return ((iHashCode ^ ((int) (j8 ^ (j8 >>> 32)))) * 1000003) ^ ((int) (j9 ^ (j9 >>> 32)));
    }

    public String toString() {
        return "InstallationTokenResult{token=" + this.f24248a + ", tokenExpirationTimestamp=" + this.f24249b + ", tokenCreationTimestamp=" + this.f24250c + "}";
    }

    private C5607a(String str, long j8, long j9) {
        this.f24248a = str;
        this.f24249b = j8;
        this.f24250c = j9;
    }
}
