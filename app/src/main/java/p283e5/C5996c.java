package p283e5;

import java.util.List;

/* JADX INFO: renamed from: e5.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5996c extends AbstractC5992F.a {

    /* JADX INFO: renamed from: a */
    private final int f26858a;

    /* JADX INFO: renamed from: b */
    private final String f26859b;

    /* JADX INFO: renamed from: c */
    private final int f26860c;

    /* JADX INFO: renamed from: d */
    private final int f26861d;

    /* JADX INFO: renamed from: e */
    private final long f26862e;

    /* JADX INFO: renamed from: f */
    private final long f26863f;

    /* JADX INFO: renamed from: g */
    private final long f26864g;

    /* JADX INFO: renamed from: h */
    private final String f26865h;

    /* JADX INFO: renamed from: i */
    private final List f26866i;

    /* JADX INFO: renamed from: e5.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC5992F.a.b {

        /* JADX INFO: renamed from: a */
        private int f26867a;

        /* JADX INFO: renamed from: b */
        private String f26868b;

        /* JADX INFO: renamed from: c */
        private int f26869c;

        /* JADX INFO: renamed from: d */
        private int f26870d;

        /* JADX INFO: renamed from: e */
        private long f26871e;

        /* JADX INFO: renamed from: f */
        private long f26872f;

        /* JADX INFO: renamed from: g */
        private long f26873g;

        /* JADX INFO: renamed from: h */
        private String f26874h;

        /* JADX INFO: renamed from: i */
        private List f26875i;

        /* JADX INFO: renamed from: j */
        private byte f26876j;

        b() {
        }

        @Override // p283e5.AbstractC5992F.a.b
        /* JADX INFO: renamed from: a */
        public AbstractC5992F.a mo30104a() {
            String str;
            if (this.f26876j == 63 && (str = this.f26868b) != null) {
                return new C5996c(this.f26867a, str, this.f26869c, this.f26870d, this.f26871e, this.f26872f, this.f26873g, this.f26874h, this.f26875i);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.f26876j & 1) == 0) {
                sb.append(" pid");
            }
            if (this.f26868b == null) {
                sb.append(" processName");
            }
            if ((this.f26876j & 2) == 0) {
                sb.append(" reasonCode");
            }
            if ((this.f26876j & 4) == 0) {
                sb.append(" importance");
            }
            if ((this.f26876j & 8) == 0) {
                sb.append(" pss");
            }
            if ((this.f26876j & 16) == 0) {
                sb.append(" rss");
            }
            if ((this.f26876j & 32) == 0) {
                sb.append(" timestamp");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p283e5.AbstractC5992F.a.b
        /* JADX INFO: renamed from: b */
        public AbstractC5992F.a.b mo30105b(List list) {
            this.f26875i = list;
            return this;
        }

        @Override // p283e5.AbstractC5992F.a.b
        /* JADX INFO: renamed from: c */
        public AbstractC5992F.a.b mo30106c(int i8) {
            this.f26870d = i8;
            this.f26876j = (byte) (this.f26876j | 4);
            return this;
        }

        @Override // p283e5.AbstractC5992F.a.b
        /* JADX INFO: renamed from: d */
        public AbstractC5992F.a.b mo30107d(int i8) {
            this.f26867a = i8;
            this.f26876j = (byte) (this.f26876j | 1);
            return this;
        }

        @Override // p283e5.AbstractC5992F.a.b
        /* JADX INFO: renamed from: e */
        public AbstractC5992F.a.b mo30108e(String str) {
            if (str == null) {
                throw new NullPointerException("Null processName");
            }
            this.f26868b = str;
            return this;
        }

        @Override // p283e5.AbstractC5992F.a.b
        /* JADX INFO: renamed from: f */
        public AbstractC5992F.a.b mo30109f(long j8) {
            this.f26871e = j8;
            this.f26876j = (byte) (this.f26876j | 8);
            return this;
        }

        @Override // p283e5.AbstractC5992F.a.b
        /* JADX INFO: renamed from: g */
        public AbstractC5992F.a.b mo30110g(int i8) {
            this.f26869c = i8;
            this.f26876j = (byte) (this.f26876j | 2);
            return this;
        }

        @Override // p283e5.AbstractC5992F.a.b
        /* JADX INFO: renamed from: h */
        public AbstractC5992F.a.b mo30111h(long j8) {
            this.f26872f = j8;
            this.f26876j = (byte) (this.f26876j | 16);
            return this;
        }

        @Override // p283e5.AbstractC5992F.a.b
        /* JADX INFO: renamed from: i */
        public AbstractC5992F.a.b mo30112i(long j8) {
            this.f26873g = j8;
            this.f26876j = (byte) (this.f26876j | 32);
            return this;
        }

        @Override // p283e5.AbstractC5992F.a.b
        /* JADX INFO: renamed from: j */
        public AbstractC5992F.a.b mo30113j(String str) {
            this.f26874h = str;
            return this;
        }
    }

    @Override // p283e5.AbstractC5992F.a
    /* JADX INFO: renamed from: b */
    public List mo30087b() {
        return this.f26866i;
    }

    @Override // p283e5.AbstractC5992F.a
    /* JADX INFO: renamed from: c */
    public int mo30088c() {
        return this.f26861d;
    }

    @Override // p283e5.AbstractC5992F.a
    /* JADX INFO: renamed from: d */
    public int mo30089d() {
        return this.f26858a;
    }

    @Override // p283e5.AbstractC5992F.a
    /* JADX INFO: renamed from: e */
    public String mo30090e() {
        return this.f26859b;
    }

    public boolean equals(Object obj) {
        String str;
        List list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5992F.a) {
            AbstractC5992F.a aVar = (AbstractC5992F.a) obj;
            if (this.f26858a == aVar.mo30089d() && this.f26859b.equals(aVar.mo30090e()) && this.f26860c == aVar.mo30092g() && this.f26861d == aVar.mo30088c() && this.f26862e == aVar.mo30091f() && this.f26863f == aVar.mo30093h() && this.f26864g == aVar.mo30094i() && ((str = this.f26865h) != null ? str.equals(aVar.mo30095j()) : aVar.mo30095j() == null) && ((list = this.f26866i) != null ? list.equals(aVar.mo30087b()) : aVar.mo30087b() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // p283e5.AbstractC5992F.a
    /* JADX INFO: renamed from: f */
    public long mo30091f() {
        return this.f26862e;
    }

    @Override // p283e5.AbstractC5992F.a
    /* JADX INFO: renamed from: g */
    public int mo30092g() {
        return this.f26860c;
    }

    @Override // p283e5.AbstractC5992F.a
    /* JADX INFO: renamed from: h */
    public long mo30093h() {
        return this.f26863f;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f26858a ^ 1000003) * 1000003) ^ this.f26859b.hashCode()) * 1000003) ^ this.f26860c) * 1000003) ^ this.f26861d) * 1000003;
        long j8 = this.f26862e;
        int i8 = (iHashCode ^ ((int) (j8 ^ (j8 >>> 32)))) * 1000003;
        long j9 = this.f26863f;
        int i9 = (i8 ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003;
        long j10 = this.f26864g;
        int i10 = (i9 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        String str = this.f26865h;
        int iHashCode2 = (i10 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f26866i;
        return iHashCode2 ^ (list != null ? list.hashCode() : 0);
    }

    @Override // p283e5.AbstractC5992F.a
    /* JADX INFO: renamed from: i */
    public long mo30094i() {
        return this.f26864g;
    }

    @Override // p283e5.AbstractC5992F.a
    /* JADX INFO: renamed from: j */
    public String mo30095j() {
        return this.f26865h;
    }

    public String toString() {
        return "ApplicationExitInfo{pid=" + this.f26858a + ", processName=" + this.f26859b + ", reasonCode=" + this.f26860c + ", importance=" + this.f26861d + ", pss=" + this.f26862e + ", rss=" + this.f26863f + ", timestamp=" + this.f26864g + ", traceFile=" + this.f26865h + ", buildIdMappingForArch=" + this.f26866i + "}";
    }

    private C5996c(int i8, String str, int i9, int i10, long j8, long j9, long j10, String str2, List list) {
        this.f26858a = i8;
        this.f26859b = str;
        this.f26860c = i9;
        this.f26861d = i10;
        this.f26862e = j8;
        this.f26863f = j9;
        this.f26864g = j10;
        this.f26865h = str2;
        this.f26866i = list;
    }
}
