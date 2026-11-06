package p283e5;

/* JADX INFO: renamed from: e5.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6013t extends AbstractC5992F.e.d.a.c {

    /* JADX INFO: renamed from: a */
    private final String f27034a;

    /* JADX INFO: renamed from: b */
    private final int f27035b;

    /* JADX INFO: renamed from: c */
    private final int f27036c;

    /* JADX INFO: renamed from: d */
    private final boolean f27037d;

    /* JADX INFO: renamed from: e5.t$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC5992F.e.d.a.c.AbstractC8128a {

        /* JADX INFO: renamed from: a */
        private String f27038a;

        /* JADX INFO: renamed from: b */
        private int f27039b;

        /* JADX INFO: renamed from: c */
        private int f27040c;

        /* JADX INFO: renamed from: d */
        private boolean f27041d;

        /* JADX INFO: renamed from: e */
        private byte f27042e;

        b() {
        }

        @Override // p283e5.AbstractC5992F.e.d.a.c.AbstractC8128a
        /* JADX INFO: renamed from: a */
        public AbstractC5992F.e.d.a.c mo30306a() {
            String str;
            if (this.f27042e == 7 && (str = this.f27038a) != null) {
                return new C6013t(str, this.f27039b, this.f27040c, this.f27041d);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f27038a == null) {
                sb.append(" processName");
            }
            if ((this.f27042e & 1) == 0) {
                sb.append(" pid");
            }
            if ((this.f27042e & 2) == 0) {
                sb.append(" importance");
            }
            if ((this.f27042e & 4) == 0) {
                sb.append(" defaultProcess");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p283e5.AbstractC5992F.e.d.a.c.AbstractC8128a
        /* JADX INFO: renamed from: b */
        public AbstractC5992F.e.d.a.c.AbstractC8128a mo30307b(boolean z8) {
            this.f27041d = z8;
            this.f27042e = (byte) (this.f27042e | 4);
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.a.c.AbstractC8128a
        /* JADX INFO: renamed from: c */
        public AbstractC5992F.e.d.a.c.AbstractC8128a mo30308c(int i8) {
            this.f27040c = i8;
            this.f27042e = (byte) (this.f27042e | 2);
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.a.c.AbstractC8128a
        /* JADX INFO: renamed from: d */
        public AbstractC5992F.e.d.a.c.AbstractC8128a mo30309d(int i8) {
            this.f27039b = i8;
            this.f27042e = (byte) (this.f27042e | 1);
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.a.c.AbstractC8128a
        /* JADX INFO: renamed from: e */
        public AbstractC5992F.e.d.a.c.AbstractC8128a mo30310e(String str) {
            if (str == null) {
                throw new NullPointerException("Null processName");
            }
            this.f27038a = str;
            return this;
        }
    }

    @Override // p283e5.AbstractC5992F.e.d.a.c
    /* JADX INFO: renamed from: b */
    public int mo30302b() {
        return this.f27036c;
    }

    @Override // p283e5.AbstractC5992F.e.d.a.c
    /* JADX INFO: renamed from: c */
    public int mo30303c() {
        return this.f27035b;
    }

    @Override // p283e5.AbstractC5992F.e.d.a.c
    /* JADX INFO: renamed from: d */
    public String mo30304d() {
        return this.f27034a;
    }

    @Override // p283e5.AbstractC5992F.e.d.a.c
    /* JADX INFO: renamed from: e */
    public boolean mo30305e() {
        return this.f27037d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5992F.e.d.a.c) {
            AbstractC5992F.e.d.a.c cVar = (AbstractC5992F.e.d.a.c) obj;
            if (this.f27034a.equals(cVar.mo30304d()) && this.f27035b == cVar.mo30303c() && this.f27036c == cVar.mo30302b() && this.f27037d == cVar.mo30305e()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f27034a.hashCode() ^ 1000003) * 1000003) ^ this.f27035b) * 1000003) ^ this.f27036c) * 1000003) ^ (this.f27037d ? 1231 : 1237);
    }

    public String toString() {
        return "ProcessDetails{processName=" + this.f27034a + ", pid=" + this.f27035b + ", importance=" + this.f27036c + ", defaultProcess=" + this.f27037d + "}";
    }

    private C6013t(String str, int i8, int i9, boolean z8) {
        this.f27034a = str;
        this.f27035b = i8;
        this.f27036c = i9;
        this.f27037d = z8;
    }
}
