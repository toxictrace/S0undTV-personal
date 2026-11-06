package p283e5;

/* JADX INFO: renamed from: e5.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6014u extends AbstractC5992F.e.d.c {

    /* JADX INFO: renamed from: a */
    private final Double f27043a;

    /* JADX INFO: renamed from: b */
    private final int f27044b;

    /* JADX INFO: renamed from: c */
    private final boolean f27045c;

    /* JADX INFO: renamed from: d */
    private final int f27046d;

    /* JADX INFO: renamed from: e */
    private final long f27047e;

    /* JADX INFO: renamed from: f */
    private final long f27048f;

    /* JADX INFO: renamed from: e5.u$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC5992F.e.d.c.a {

        /* JADX INFO: renamed from: a */
        private Double f27049a;

        /* JADX INFO: renamed from: b */
        private int f27050b;

        /* JADX INFO: renamed from: c */
        private boolean f27051c;

        /* JADX INFO: renamed from: d */
        private int f27052d;

        /* JADX INFO: renamed from: e */
        private long f27053e;

        /* JADX INFO: renamed from: f */
        private long f27054f;

        /* JADX INFO: renamed from: g */
        private byte f27055g;

        b() {
        }

        @Override // p283e5.AbstractC5992F.e.d.c.a
        /* JADX INFO: renamed from: a */
        public AbstractC5992F.e.d.c mo30325a() {
            if (this.f27055g == 31) {
                return new C6014u(this.f27049a, this.f27050b, this.f27051c, this.f27052d, this.f27053e, this.f27054f);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.f27055g & 1) == 0) {
                sb.append(" batteryVelocity");
            }
            if ((this.f27055g & 2) == 0) {
                sb.append(" proximityOn");
            }
            if ((this.f27055g & 4) == 0) {
                sb.append(" orientation");
            }
            if ((this.f27055g & 8) == 0) {
                sb.append(" ramUsed");
            }
            if ((this.f27055g & 16) == 0) {
                sb.append(" diskUsed");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p283e5.AbstractC5992F.e.d.c.a
        /* JADX INFO: renamed from: b */
        public AbstractC5992F.e.d.c.a mo30326b(Double d9) {
            this.f27049a = d9;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.c.a
        /* JADX INFO: renamed from: c */
        public AbstractC5992F.e.d.c.a mo30327c(int i8) {
            this.f27050b = i8;
            this.f27055g = (byte) (this.f27055g | 1);
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.c.a
        /* JADX INFO: renamed from: d */
        public AbstractC5992F.e.d.c.a mo30328d(long j8) {
            this.f27054f = j8;
            this.f27055g = (byte) (this.f27055g | 16);
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.c.a
        /* JADX INFO: renamed from: e */
        public AbstractC5992F.e.d.c.a mo30329e(int i8) {
            this.f27052d = i8;
            this.f27055g = (byte) (this.f27055g | 4);
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.c.a
        /* JADX INFO: renamed from: f */
        public AbstractC5992F.e.d.c.a mo30330f(boolean z8) {
            this.f27051c = z8;
            this.f27055g = (byte) (this.f27055g | 2);
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.c.a
        /* JADX INFO: renamed from: g */
        public AbstractC5992F.e.d.c.a mo30331g(long j8) {
            this.f27053e = j8;
            this.f27055g = (byte) (this.f27055g | 8);
            return this;
        }
    }

    @Override // p283e5.AbstractC5992F.e.d.c
    /* JADX INFO: renamed from: b */
    public Double mo30319b() {
        return this.f27043a;
    }

    @Override // p283e5.AbstractC5992F.e.d.c
    /* JADX INFO: renamed from: c */
    public int mo30320c() {
        return this.f27044b;
    }

    @Override // p283e5.AbstractC5992F.e.d.c
    /* JADX INFO: renamed from: d */
    public long mo30321d() {
        return this.f27048f;
    }

    @Override // p283e5.AbstractC5992F.e.d.c
    /* JADX INFO: renamed from: e */
    public int mo30322e() {
        return this.f27046d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5992F.e.d.c) {
            AbstractC5992F.e.d.c cVar = (AbstractC5992F.e.d.c) obj;
            Double d9 = this.f27043a;
            if (d9 != null ? d9.equals(cVar.mo30319b()) : cVar.mo30319b() == null) {
                if (this.f27044b == cVar.mo30320c() && this.f27045c == cVar.mo30324g() && this.f27046d == cVar.mo30322e() && this.f27047e == cVar.mo30323f() && this.f27048f == cVar.mo30321d()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p283e5.AbstractC5992F.e.d.c
    /* JADX INFO: renamed from: f */
    public long mo30323f() {
        return this.f27047e;
    }

    @Override // p283e5.AbstractC5992F.e.d.c
    /* JADX INFO: renamed from: g */
    public boolean mo30324g() {
        return this.f27045c;
    }

    public int hashCode() {
        Double d9 = this.f27043a;
        int iHashCode = ((((((((d9 == null ? 0 : d9.hashCode()) ^ 1000003) * 1000003) ^ this.f27044b) * 1000003) ^ (this.f27045c ? 1231 : 1237)) * 1000003) ^ this.f27046d) * 1000003;
        long j8 = this.f27047e;
        long j9 = this.f27048f;
        return ((iHashCode ^ ((int) (j8 ^ (j8 >>> 32)))) * 1000003) ^ ((int) (j9 ^ (j9 >>> 32)));
    }

    public String toString() {
        return "Device{batteryLevel=" + this.f27043a + ", batteryVelocity=" + this.f27044b + ", proximityOn=" + this.f27045c + ", orientation=" + this.f27046d + ", ramUsed=" + this.f27047e + ", diskUsed=" + this.f27048f + "}";
    }

    private C6014u(Double d9, int i8, boolean z8, int i9, long j8, long j9) {
        this.f27043a = d9;
        this.f27044b = i8;
        this.f27045c = z8;
        this.f27046d = i9;
        this.f27047e = j8;
        this.f27048f = j9;
    }
}
