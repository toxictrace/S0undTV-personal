package p139P3;

import java.util.Set;

/* JADX INFO: renamed from: P3.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C1950c extends AbstractC1953f.b {

    /* JADX INFO: renamed from: a */
    private final long f8339a;

    /* JADX INFO: renamed from: b */
    private final long f8340b;

    /* JADX INFO: renamed from: c */
    private final Set f8341c;

    /* JADX INFO: renamed from: P3.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC1953f.b.a {

        /* JADX INFO: renamed from: a */
        private Long f8342a;

        /* JADX INFO: renamed from: b */
        private Long f8343b;

        /* JADX INFO: renamed from: c */
        private Set f8344c;

        b() {
        }

        @Override // p139P3.AbstractC1953f.b.a
        /* JADX INFO: renamed from: a */
        public AbstractC1953f.b mo9360a() {
            String str = "";
            if (this.f8342a == null) {
                str = " delta";
            }
            if (this.f8343b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.f8344c == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new C1950c(this.f8342a.longValue(), this.f8343b.longValue(), this.f8344c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p139P3.AbstractC1953f.b.a
        /* JADX INFO: renamed from: b */
        public AbstractC1953f.b.a mo9361b(long j8) {
            this.f8342a = Long.valueOf(j8);
            return this;
        }

        @Override // p139P3.AbstractC1953f.b.a
        /* JADX INFO: renamed from: c */
        public AbstractC1953f.b.a mo9362c(Set set) {
            if (set == null) {
                throw new NullPointerException("Null flags");
            }
            this.f8344c = set;
            return this;
        }

        @Override // p139P3.AbstractC1953f.b.a
        /* JADX INFO: renamed from: d */
        public AbstractC1953f.b.a mo9363d(long j8) {
            this.f8343b = Long.valueOf(j8);
            return this;
        }
    }

    @Override // p139P3.AbstractC1953f.b
    /* JADX INFO: renamed from: b */
    long mo9357b() {
        return this.f8339a;
    }

    @Override // p139P3.AbstractC1953f.b
    /* JADX INFO: renamed from: c */
    Set mo9358c() {
        return this.f8341c;
    }

    @Override // p139P3.AbstractC1953f.b
    /* JADX INFO: renamed from: d */
    long mo9359d() {
        return this.f8340b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1953f.b) {
            AbstractC1953f.b bVar = (AbstractC1953f.b) obj;
            if (this.f8339a == bVar.mo9357b() && this.f8340b == bVar.mo9359d() && this.f8341c.equals(bVar.mo9358c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j8 = this.f8339a;
        int i8 = (((int) (j8 ^ (j8 >>> 32))) ^ 1000003) * 1000003;
        long j9 = this.f8340b;
        return ((i8 ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003) ^ this.f8341c.hashCode();
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f8339a + ", maxAllowedDelay=" + this.f8340b + ", flags=" + this.f8341c + "}";
    }

    private C1950c(long j8, long j9, Set set) {
        this.f8339a = j8;
        this.f8340b = j9;
        this.f8341c = set;
    }
}
