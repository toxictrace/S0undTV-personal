package p283e5;

import java.util.List;

/* JADX INFO: renamed from: e5.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6001h extends AbstractC5992F.e {

    /* JADX INFO: renamed from: a */
    private final String f26895a;

    /* JADX INFO: renamed from: b */
    private final String f26896b;

    /* JADX INFO: renamed from: c */
    private final String f26897c;

    /* JADX INFO: renamed from: d */
    private final long f26898d;

    /* JADX INFO: renamed from: e */
    private final Long f26899e;

    /* JADX INFO: renamed from: f */
    private final boolean f26900f;

    /* JADX INFO: renamed from: g */
    private final AbstractC5992F.e.a f26901g;

    /* JADX INFO: renamed from: h */
    private final AbstractC5992F.e.f f26902h;

    /* JADX INFO: renamed from: i */
    private final AbstractC5992F.e.AbstractC8131e f26903i;

    /* JADX INFO: renamed from: j */
    private final AbstractC5992F.e.c f26904j;

    /* JADX INFO: renamed from: k */
    private final List f26905k;

    /* JADX INFO: renamed from: l */
    private final int f26906l;

    /* JADX INFO: renamed from: e5.h$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC5992F.e.b {

        /* JADX INFO: renamed from: a */
        private String f26907a;

        /* JADX INFO: renamed from: b */
        private String f26908b;

        /* JADX INFO: renamed from: c */
        private String f26909c;

        /* JADX INFO: renamed from: d */
        private long f26910d;

        /* JADX INFO: renamed from: e */
        private Long f26911e;

        /* JADX INFO: renamed from: f */
        private boolean f26912f;

        /* JADX INFO: renamed from: g */
        private AbstractC5992F.e.a f26913g;

        /* JADX INFO: renamed from: h */
        private AbstractC5992F.e.f f26914h;

        /* JADX INFO: renamed from: i */
        private AbstractC5992F.e.AbstractC8131e f26915i;

        /* JADX INFO: renamed from: j */
        private AbstractC5992F.e.c f26916j;

        /* JADX INFO: renamed from: k */
        private List f26917k;

        /* JADX INFO: renamed from: l */
        private int f26918l;

        /* JADX INFO: renamed from: m */
        private byte f26919m;

        @Override // p283e5.AbstractC5992F.e.b
        /* JADX INFO: renamed from: a */
        public AbstractC5992F.e mo30178a() {
            String str;
            String str2;
            AbstractC5992F.e.a aVar;
            if (this.f26919m == 7 && (str = this.f26907a) != null && (str2 = this.f26908b) != null && (aVar = this.f26913g) != null) {
                return new C6001h(str, str2, this.f26909c, this.f26910d, this.f26911e, this.f26912f, aVar, this.f26914h, this.f26915i, this.f26916j, this.f26917k, this.f26918l);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f26907a == null) {
                sb.append(" generator");
            }
            if (this.f26908b == null) {
                sb.append(" identifier");
            }
            if ((this.f26919m & 1) == 0) {
                sb.append(" startedAt");
            }
            if ((this.f26919m & 2) == 0) {
                sb.append(" crashed");
            }
            if (this.f26913g == null) {
                sb.append(" app");
            }
            if ((this.f26919m & 4) == 0) {
                sb.append(" generatorType");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p283e5.AbstractC5992F.e.b
        /* JADX INFO: renamed from: b */
        public AbstractC5992F.e.b mo30179b(AbstractC5992F.e.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null app");
            }
            this.f26913g = aVar;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.b
        /* JADX INFO: renamed from: c */
        public AbstractC5992F.e.b mo30180c(String str) {
            this.f26909c = str;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.b
        /* JADX INFO: renamed from: d */
        public AbstractC5992F.e.b mo30181d(boolean z8) {
            this.f26912f = z8;
            this.f26919m = (byte) (this.f26919m | 2);
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.b
        /* JADX INFO: renamed from: e */
        public AbstractC5992F.e.b mo30182e(AbstractC5992F.e.c cVar) {
            this.f26916j = cVar;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.b
        /* JADX INFO: renamed from: f */
        public AbstractC5992F.e.b mo30183f(Long l8) {
            this.f26911e = l8;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.b
        /* JADX INFO: renamed from: g */
        public AbstractC5992F.e.b mo30184g(List list) {
            this.f26917k = list;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.b
        /* JADX INFO: renamed from: h */
        public AbstractC5992F.e.b mo30185h(String str) {
            if (str == null) {
                throw new NullPointerException("Null generator");
            }
            this.f26907a = str;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.b
        /* JADX INFO: renamed from: i */
        public AbstractC5992F.e.b mo30186i(int i8) {
            this.f26918l = i8;
            this.f26919m = (byte) (this.f26919m | 4);
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.b
        /* JADX INFO: renamed from: j */
        public AbstractC5992F.e.b mo30187j(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.f26908b = str;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.b
        /* JADX INFO: renamed from: l */
        public AbstractC5992F.e.b mo30189l(AbstractC5992F.e.AbstractC8131e abstractC8131e) {
            this.f26915i = abstractC8131e;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.b
        /* JADX INFO: renamed from: m */
        public AbstractC5992F.e.b mo30190m(long j8) {
            this.f26910d = j8;
            this.f26919m = (byte) (this.f26919m | 1);
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.b
        /* JADX INFO: renamed from: n */
        public AbstractC5992F.e.b mo30191n(AbstractC5992F.e.f fVar) {
            this.f26914h = fVar;
            return this;
        }

        b() {
        }

        private b(AbstractC5992F.e eVar) {
            this.f26907a = eVar.mo30151g();
            this.f26908b = eVar.mo30153i();
            this.f26909c = eVar.mo30147c();
            this.f26910d = eVar.mo30156l();
            this.f26911e = eVar.mo30149e();
            this.f26912f = eVar.mo30158n();
            this.f26913g = eVar.mo30146b();
            this.f26914h = eVar.mo30157m();
            this.f26915i = eVar.mo30155k();
            this.f26916j = eVar.mo30148d();
            this.f26917k = eVar.mo30150f();
            this.f26918l = eVar.mo30152h();
            this.f26919m = (byte) 7;
        }
    }

    @Override // p283e5.AbstractC5992F.e
    /* JADX INFO: renamed from: b */
    public AbstractC5992F.e.a mo30146b() {
        return this.f26901g;
    }

    @Override // p283e5.AbstractC5992F.e
    /* JADX INFO: renamed from: c */
    public String mo30147c() {
        return this.f26897c;
    }

    @Override // p283e5.AbstractC5992F.e
    /* JADX INFO: renamed from: d */
    public AbstractC5992F.e.c mo30148d() {
        return this.f26904j;
    }

    @Override // p283e5.AbstractC5992F.e
    /* JADX INFO: renamed from: e */
    public Long mo30149e() {
        return this.f26899e;
    }

    public boolean equals(Object obj) {
        String str;
        Long l8;
        AbstractC5992F.e.f fVar;
        AbstractC5992F.e.AbstractC8131e abstractC8131e;
        AbstractC5992F.e.c cVar;
        List list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5992F.e) {
            AbstractC5992F.e eVar = (AbstractC5992F.e) obj;
            if (this.f26895a.equals(eVar.mo30151g()) && this.f26896b.equals(eVar.mo30153i()) && ((str = this.f26897c) != null ? str.equals(eVar.mo30147c()) : eVar.mo30147c() == null) && this.f26898d == eVar.mo30156l() && ((l8 = this.f26899e) != null ? l8.equals(eVar.mo30149e()) : eVar.mo30149e() == null) && this.f26900f == eVar.mo30158n() && this.f26901g.equals(eVar.mo30146b()) && ((fVar = this.f26902h) != null ? fVar.equals(eVar.mo30157m()) : eVar.mo30157m() == null) && ((abstractC8131e = this.f26903i) != null ? abstractC8131e.equals(eVar.mo30155k()) : eVar.mo30155k() == null) && ((cVar = this.f26904j) != null ? cVar.equals(eVar.mo30148d()) : eVar.mo30148d() == null) && ((list = this.f26905k) != null ? list.equals(eVar.mo30150f()) : eVar.mo30150f() == null) && this.f26906l == eVar.mo30152h()) {
                return true;
            }
        }
        return false;
    }

    @Override // p283e5.AbstractC5992F.e
    /* JADX INFO: renamed from: f */
    public List mo30150f() {
        return this.f26905k;
    }

    @Override // p283e5.AbstractC5992F.e
    /* JADX INFO: renamed from: g */
    public String mo30151g() {
        return this.f26895a;
    }

    @Override // p283e5.AbstractC5992F.e
    /* JADX INFO: renamed from: h */
    public int mo30152h() {
        return this.f26906l;
    }

    public int hashCode() {
        int iHashCode = (((this.f26895a.hashCode() ^ 1000003) * 1000003) ^ this.f26896b.hashCode()) * 1000003;
        String str = this.f26897c;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j8 = this.f26898d;
        int i8 = (((iHashCode ^ iHashCode2) * 1000003) ^ ((int) (j8 ^ (j8 >>> 32)))) * 1000003;
        Long l8 = this.f26899e;
        int iHashCode3 = (((((i8 ^ (l8 == null ? 0 : l8.hashCode())) * 1000003) ^ (this.f26900f ? 1231 : 1237)) * 1000003) ^ this.f26901g.hashCode()) * 1000003;
        AbstractC5992F.e.f fVar = this.f26902h;
        int iHashCode4 = (iHashCode3 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        AbstractC5992F.e.AbstractC8131e abstractC8131e = this.f26903i;
        int iHashCode5 = (iHashCode4 ^ (abstractC8131e == null ? 0 : abstractC8131e.hashCode())) * 1000003;
        AbstractC5992F.e.c cVar = this.f26904j;
        int iHashCode6 = (iHashCode5 ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        List list = this.f26905k;
        return ((iHashCode6 ^ (list != null ? list.hashCode() : 0)) * 1000003) ^ this.f26906l;
    }

    @Override // p283e5.AbstractC5992F.e
    /* JADX INFO: renamed from: i */
    public String mo30153i() {
        return this.f26896b;
    }

    @Override // p283e5.AbstractC5992F.e
    /* JADX INFO: renamed from: k */
    public AbstractC5992F.e.AbstractC8131e mo30155k() {
        return this.f26903i;
    }

    @Override // p283e5.AbstractC5992F.e
    /* JADX INFO: renamed from: l */
    public long mo30156l() {
        return this.f26898d;
    }

    @Override // p283e5.AbstractC5992F.e
    /* JADX INFO: renamed from: m */
    public AbstractC5992F.e.f mo30157m() {
        return this.f26902h;
    }

    @Override // p283e5.AbstractC5992F.e
    /* JADX INFO: renamed from: n */
    public boolean mo30158n() {
        return this.f26900f;
    }

    @Override // p283e5.AbstractC5992F.e
    /* JADX INFO: renamed from: o */
    public AbstractC5992F.e.b mo30159o() {
        return new b(this);
    }

    public String toString() {
        return "Session{generator=" + this.f26895a + ", identifier=" + this.f26896b + ", appQualitySessionId=" + this.f26897c + ", startedAt=" + this.f26898d + ", endedAt=" + this.f26899e + ", crashed=" + this.f26900f + ", app=" + this.f26901g + ", user=" + this.f26902h + ", os=" + this.f26903i + ", device=" + this.f26904j + ", events=" + this.f26905k + ", generatorType=" + this.f26906l + "}";
    }

    private C6001h(String str, String str2, String str3, long j8, Long l8, boolean z8, AbstractC5992F.e.a aVar, AbstractC5992F.e.f fVar, AbstractC5992F.e.AbstractC8131e abstractC8131e, AbstractC5992F.e.c cVar, List list, int i8) {
        this.f26895a = str;
        this.f26896b = str2;
        this.f26897c = str3;
        this.f26898d = j8;
        this.f26899e = l8;
        this.f26900f = z8;
        this.f26901g = aVar;
        this.f26902h = fVar;
        this.f26903i = abstractC8131e;
        this.f26904j = cVar;
        this.f26905k = list;
        this.f26906l = i8;
    }
}
