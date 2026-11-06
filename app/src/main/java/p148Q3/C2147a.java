package p148Q3;

/* JADX INFO: renamed from: Q3.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2147a extends AbstractC2151e {

    /* JADX INFO: renamed from: b */
    private final long f9200b;

    /* JADX INFO: renamed from: c */
    private final int f9201c;

    /* JADX INFO: renamed from: d */
    private final int f9202d;

    /* JADX INFO: renamed from: e */
    private final long f9203e;

    /* JADX INFO: renamed from: f */
    private final int f9204f;

    /* JADX INFO: renamed from: Q3.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC2151e.a {

        /* JADX INFO: renamed from: a */
        private Long f9205a;

        /* JADX INFO: renamed from: b */
        private Integer f9206b;

        /* JADX INFO: renamed from: c */
        private Integer f9207c;

        /* JADX INFO: renamed from: d */
        private Long f9208d;

        /* JADX INFO: renamed from: e */
        private Integer f9209e;

        b() {
        }

        @Override // p148Q3.AbstractC2151e.a
        /* JADX INFO: renamed from: a */
        AbstractC2151e mo10256a() {
            String str = "";
            if (this.f9205a == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.f9206b == null) {
                str = str + " loadBatchSize";
            }
            if (this.f9207c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f9208d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f9209e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new C2147a(this.f9205a.longValue(), this.f9206b.intValue(), this.f9207c.intValue(), this.f9208d.longValue(), this.f9209e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p148Q3.AbstractC2151e.a
        /* JADX INFO: renamed from: b */
        AbstractC2151e.a mo10257b(int i8) {
            this.f9207c = Integer.valueOf(i8);
            return this;
        }

        @Override // p148Q3.AbstractC2151e.a
        /* JADX INFO: renamed from: c */
        AbstractC2151e.a mo10258c(long j8) {
            this.f9208d = Long.valueOf(j8);
            return this;
        }

        @Override // p148Q3.AbstractC2151e.a
        /* JADX INFO: renamed from: d */
        AbstractC2151e.a mo10259d(int i8) {
            this.f9206b = Integer.valueOf(i8);
            return this;
        }

        @Override // p148Q3.AbstractC2151e.a
        /* JADX INFO: renamed from: e */
        AbstractC2151e.a mo10260e(int i8) {
            this.f9209e = Integer.valueOf(i8);
            return this;
        }

        @Override // p148Q3.AbstractC2151e.a
        /* JADX INFO: renamed from: f */
        AbstractC2151e.a mo10261f(long j8) {
            this.f9205a = Long.valueOf(j8);
            return this;
        }
    }

    @Override // p148Q3.AbstractC2151e
    /* JADX INFO: renamed from: b */
    int mo10251b() {
        return this.f9202d;
    }

    @Override // p148Q3.AbstractC2151e
    /* JADX INFO: renamed from: c */
    long mo10252c() {
        return this.f9203e;
    }

    @Override // p148Q3.AbstractC2151e
    /* JADX INFO: renamed from: d */
    int mo10253d() {
        return this.f9201c;
    }

    @Override // p148Q3.AbstractC2151e
    /* JADX INFO: renamed from: e */
    int mo10254e() {
        return this.f9204f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC2151e) {
            AbstractC2151e abstractC2151e = (AbstractC2151e) obj;
            if (this.f9200b == abstractC2151e.mo10255f() && this.f9201c == abstractC2151e.mo10253d() && this.f9202d == abstractC2151e.mo10251b() && this.f9203e == abstractC2151e.mo10252c() && this.f9204f == abstractC2151e.mo10254e()) {
                return true;
            }
        }
        return false;
    }

    @Override // p148Q3.AbstractC2151e
    /* JADX INFO: renamed from: f */
    long mo10255f() {
        return this.f9200b;
    }

    public int hashCode() {
        long j8 = this.f9200b;
        int i8 = (((((((int) (j8 ^ (j8 >>> 32))) ^ 1000003) * 1000003) ^ this.f9201c) * 1000003) ^ this.f9202d) * 1000003;
        long j9 = this.f9203e;
        return ((i8 ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003) ^ this.f9204f;
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f9200b + ", loadBatchSize=" + this.f9201c + ", criticalSectionEnterTimeoutMs=" + this.f9202d + ", eventCleanUpAge=" + this.f9203e + ", maxBlobByteSizePerRow=" + this.f9204f + "}";
    }

    private C2147a(long j8, int i8, int i9, long j9, int i10) {
        this.f9200b = j8;
        this.f9201c = i8;
        this.f9202d = i9;
        this.f9203e = j9;
        this.f9204f = i10;
    }
}
