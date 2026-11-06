package p283e5;

/* JADX INFO: renamed from: e5.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6004k extends AbstractC5992F.e.c {

    /* JADX INFO: renamed from: a */
    private final int f26932a;

    /* JADX INFO: renamed from: b */
    private final String f26933b;

    /* JADX INFO: renamed from: c */
    private final int f26934c;

    /* JADX INFO: renamed from: d */
    private final long f26935d;

    /* JADX INFO: renamed from: e */
    private final long f26936e;

    /* JADX INFO: renamed from: f */
    private final boolean f26937f;

    /* JADX INFO: renamed from: g */
    private final int f26938g;

    /* JADX INFO: renamed from: h */
    private final String f26939h;

    /* JADX INFO: renamed from: i */
    private final String f26940i;

    /* JADX INFO: renamed from: e5.k$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC5992F.e.c.a {

        /* JADX INFO: renamed from: a */
        private int f26941a;

        /* JADX INFO: renamed from: b */
        private String f26942b;

        /* JADX INFO: renamed from: c */
        private int f26943c;

        /* JADX INFO: renamed from: d */
        private long f26944d;

        /* JADX INFO: renamed from: e */
        private long f26945e;

        /* JADX INFO: renamed from: f */
        private boolean f26946f;

        /* JADX INFO: renamed from: g */
        private int f26947g;

        /* JADX INFO: renamed from: h */
        private String f26948h;

        /* JADX INFO: renamed from: i */
        private String f26949i;

        /* JADX INFO: renamed from: j */
        private byte f26950j;

        b() {
        }

        @Override // p283e5.AbstractC5992F.e.c.a
        /* JADX INFO: renamed from: a */
        public AbstractC5992F.e.c mo30202a() {
            String str;
            String str2;
            String str3;
            if (this.f26950j == 63 && (str = this.f26942b) != null && (str2 = this.f26948h) != null && (str3 = this.f26949i) != null) {
                return new C6004k(this.f26941a, str, this.f26943c, this.f26944d, this.f26945e, this.f26946f, this.f26947g, str2, str3);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.f26950j & 1) == 0) {
                sb.append(" arch");
            }
            if (this.f26942b == null) {
                sb.append(" model");
            }
            if ((this.f26950j & 2) == 0) {
                sb.append(" cores");
            }
            if ((this.f26950j & 4) == 0) {
                sb.append(" ram");
            }
            if ((this.f26950j & 8) == 0) {
                sb.append(" diskSpace");
            }
            if ((this.f26950j & 16) == 0) {
                sb.append(" simulator");
            }
            if ((this.f26950j & 32) == 0) {
                sb.append(" state");
            }
            if (this.f26948h == null) {
                sb.append(" manufacturer");
            }
            if (this.f26949i == null) {
                sb.append(" modelClass");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p283e5.AbstractC5992F.e.c.a
        /* JADX INFO: renamed from: b */
        public AbstractC5992F.e.c.a mo30203b(int i8) {
            this.f26941a = i8;
            this.f26950j = (byte) (this.f26950j | 1);
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.c.a
        /* JADX INFO: renamed from: c */
        public AbstractC5992F.e.c.a mo30204c(int i8) {
            this.f26943c = i8;
            this.f26950j = (byte) (this.f26950j | 2);
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.c.a
        /* JADX INFO: renamed from: d */
        public AbstractC5992F.e.c.a mo30205d(long j8) {
            this.f26945e = j8;
            this.f26950j = (byte) (this.f26950j | 8);
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.c.a
        /* JADX INFO: renamed from: e */
        public AbstractC5992F.e.c.a mo30206e(String str) {
            if (str == null) {
                throw new NullPointerException("Null manufacturer");
            }
            this.f26948h = str;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.c.a
        /* JADX INFO: renamed from: f */
        public AbstractC5992F.e.c.a mo30207f(String str) {
            if (str == null) {
                throw new NullPointerException("Null model");
            }
            this.f26942b = str;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.c.a
        /* JADX INFO: renamed from: g */
        public AbstractC5992F.e.c.a mo30208g(String str) {
            if (str == null) {
                throw new NullPointerException("Null modelClass");
            }
            this.f26949i = str;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.c.a
        /* JADX INFO: renamed from: h */
        public AbstractC5992F.e.c.a mo30209h(long j8) {
            this.f26944d = j8;
            this.f26950j = (byte) (this.f26950j | 4);
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.c.a
        /* JADX INFO: renamed from: i */
        public AbstractC5992F.e.c.a mo30210i(boolean z8) {
            this.f26946f = z8;
            this.f26950j = (byte) (this.f26950j | 16);
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.c.a
        /* JADX INFO: renamed from: j */
        public AbstractC5992F.e.c.a mo30211j(int i8) {
            this.f26947g = i8;
            this.f26950j = (byte) (this.f26950j | 32);
            return this;
        }
    }

    @Override // p283e5.AbstractC5992F.e.c
    /* JADX INFO: renamed from: b */
    public int mo30193b() {
        return this.f26932a;
    }

    @Override // p283e5.AbstractC5992F.e.c
    /* JADX INFO: renamed from: c */
    public int mo30194c() {
        return this.f26934c;
    }

    @Override // p283e5.AbstractC5992F.e.c
    /* JADX INFO: renamed from: d */
    public long mo30195d() {
        return this.f26936e;
    }

    @Override // p283e5.AbstractC5992F.e.c
    /* JADX INFO: renamed from: e */
    public String mo30196e() {
        return this.f26939h;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5992F.e.c) {
            AbstractC5992F.e.c cVar = (AbstractC5992F.e.c) obj;
            if (this.f26932a == cVar.mo30193b() && this.f26933b.equals(cVar.mo30197f()) && this.f26934c == cVar.mo30194c() && this.f26935d == cVar.mo30199h() && this.f26936e == cVar.mo30195d() && this.f26937f == cVar.mo30201j() && this.f26938g == cVar.mo30200i() && this.f26939h.equals(cVar.mo30196e()) && this.f26940i.equals(cVar.mo30198g())) {
                return true;
            }
        }
        return false;
    }

    @Override // p283e5.AbstractC5992F.e.c
    /* JADX INFO: renamed from: f */
    public String mo30197f() {
        return this.f26933b;
    }

    @Override // p283e5.AbstractC5992F.e.c
    /* JADX INFO: renamed from: g */
    public String mo30198g() {
        return this.f26940i;
    }

    @Override // p283e5.AbstractC5992F.e.c
    /* JADX INFO: renamed from: h */
    public long mo30199h() {
        return this.f26935d;
    }

    public int hashCode() {
        int iHashCode = (((((this.f26932a ^ 1000003) * 1000003) ^ this.f26933b.hashCode()) * 1000003) ^ this.f26934c) * 1000003;
        long j8 = this.f26935d;
        int i8 = (iHashCode ^ ((int) (j8 ^ (j8 >>> 32)))) * 1000003;
        long j9 = this.f26936e;
        return ((((((((i8 ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003) ^ (this.f26937f ? 1231 : 1237)) * 1000003) ^ this.f26938g) * 1000003) ^ this.f26939h.hashCode()) * 1000003) ^ this.f26940i.hashCode();
    }

    @Override // p283e5.AbstractC5992F.e.c
    /* JADX INFO: renamed from: i */
    public int mo30200i() {
        return this.f26938g;
    }

    @Override // p283e5.AbstractC5992F.e.c
    /* JADX INFO: renamed from: j */
    public boolean mo30201j() {
        return this.f26937f;
    }

    public String toString() {
        return "Device{arch=" + this.f26932a + ", model=" + this.f26933b + ", cores=" + this.f26934c + ", ram=" + this.f26935d + ", diskSpace=" + this.f26936e + ", simulator=" + this.f26937f + ", state=" + this.f26938g + ", manufacturer=" + this.f26939h + ", modelClass=" + this.f26940i + "}";
    }

    private C6004k(int i8, String str, int i9, long j8, long j9, boolean z8, int i10, String str2, String str3) {
        this.f26932a = i8;
        this.f26933b = str;
        this.f26934c = i9;
        this.f26935d = j8;
        this.f26936e = j9;
        this.f26937f = z8;
        this.f26938g = i10;
        this.f26939h = str2;
        this.f26940i = str3;
    }
}
