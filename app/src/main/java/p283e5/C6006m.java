package p283e5;

import java.util.List;

/* JADX INFO: renamed from: e5.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6006m extends AbstractC5992F.e.d.a {

    /* JADX INFO: renamed from: a */
    private final AbstractC5992F.e.d.a.b f26964a;

    /* JADX INFO: renamed from: b */
    private final List f26965b;

    /* JADX INFO: renamed from: c */
    private final List f26966c;

    /* JADX INFO: renamed from: d */
    private final Boolean f26967d;

    /* JADX INFO: renamed from: e */
    private final AbstractC5992F.e.d.a.c f26968e;

    /* JADX INFO: renamed from: f */
    private final List f26969f;

    /* JADX INFO: renamed from: g */
    private final int f26970g;

    /* JADX INFO: renamed from: e5.m$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC5992F.e.d.a.AbstractC8117a {

        /* JADX INFO: renamed from: a */
        private AbstractC5992F.e.d.a.b f26971a;

        /* JADX INFO: renamed from: b */
        private List f26972b;

        /* JADX INFO: renamed from: c */
        private List f26973c;

        /* JADX INFO: renamed from: d */
        private Boolean f26974d;

        /* JADX INFO: renamed from: e */
        private AbstractC5992F.e.d.a.c f26975e;

        /* JADX INFO: renamed from: f */
        private List f26976f;

        /* JADX INFO: renamed from: g */
        private int f26977g;

        /* JADX INFO: renamed from: h */
        private byte f26978h;

        @Override // p283e5.AbstractC5992F.e.d.a.AbstractC8117a
        /* JADX INFO: renamed from: a */
        public AbstractC5992F.e.d.a mo30229a() {
            AbstractC5992F.e.d.a.b bVar;
            if (this.f26978h == 1 && (bVar = this.f26971a) != null) {
                return new C6006m(bVar, this.f26972b, this.f26973c, this.f26974d, this.f26975e, this.f26976f, this.f26977g);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f26971a == null) {
                sb.append(" execution");
            }
            if ((1 & this.f26978h) == 0) {
                sb.append(" uiOrientation");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p283e5.AbstractC5992F.e.d.a.AbstractC8117a
        /* JADX INFO: renamed from: b */
        public AbstractC5992F.e.d.a.AbstractC8117a mo30230b(List list) {
            this.f26976f = list;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.a.AbstractC8117a
        /* JADX INFO: renamed from: c */
        public AbstractC5992F.e.d.a.AbstractC8117a mo30231c(Boolean bool) {
            this.f26974d = bool;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.a.AbstractC8117a
        /* JADX INFO: renamed from: d */
        public AbstractC5992F.e.d.a.AbstractC8117a mo30232d(AbstractC5992F.e.d.a.c cVar) {
            this.f26975e = cVar;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.a.AbstractC8117a
        /* JADX INFO: renamed from: e */
        public AbstractC5992F.e.d.a.AbstractC8117a mo30233e(List list) {
            this.f26972b = list;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.a.AbstractC8117a
        /* JADX INFO: renamed from: f */
        public AbstractC5992F.e.d.a.AbstractC8117a mo30234f(AbstractC5992F.e.d.a.b bVar) {
            if (bVar == null) {
                throw new NullPointerException("Null execution");
            }
            this.f26971a = bVar;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.a.AbstractC8117a
        /* JADX INFO: renamed from: g */
        public AbstractC5992F.e.d.a.AbstractC8117a mo30235g(List list) {
            this.f26973c = list;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.a.AbstractC8117a
        /* JADX INFO: renamed from: h */
        public AbstractC5992F.e.d.a.AbstractC8117a mo30236h(int i8) {
            this.f26977g = i8;
            this.f26978h = (byte) (this.f26978h | 1);
            return this;
        }

        b() {
        }

        private b(AbstractC5992F.e.d.a aVar) {
            this.f26971a = aVar.mo30225f();
            this.f26972b = aVar.mo30224e();
            this.f26973c = aVar.mo30226g();
            this.f26974d = aVar.mo30222c();
            this.f26975e = aVar.mo30223d();
            this.f26976f = aVar.mo30221b();
            this.f26977g = aVar.mo30227h();
            this.f26978h = (byte) 1;
        }
    }

    @Override // p283e5.AbstractC5992F.e.d.a
    /* JADX INFO: renamed from: b */
    public List mo30221b() {
        return this.f26969f;
    }

    @Override // p283e5.AbstractC5992F.e.d.a
    /* JADX INFO: renamed from: c */
    public Boolean mo30222c() {
        return this.f26967d;
    }

    @Override // p283e5.AbstractC5992F.e.d.a
    /* JADX INFO: renamed from: d */
    public AbstractC5992F.e.d.a.c mo30223d() {
        return this.f26968e;
    }

    @Override // p283e5.AbstractC5992F.e.d.a
    /* JADX INFO: renamed from: e */
    public List mo30224e() {
        return this.f26965b;
    }

    public boolean equals(Object obj) {
        List list;
        List list2;
        Boolean bool;
        AbstractC5992F.e.d.a.c cVar;
        List list3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5992F.e.d.a) {
            AbstractC5992F.e.d.a aVar = (AbstractC5992F.e.d.a) obj;
            if (this.f26964a.equals(aVar.mo30225f()) && ((list = this.f26965b) != null ? list.equals(aVar.mo30224e()) : aVar.mo30224e() == null) && ((list2 = this.f26966c) != null ? list2.equals(aVar.mo30226g()) : aVar.mo30226g() == null) && ((bool = this.f26967d) != null ? bool.equals(aVar.mo30222c()) : aVar.mo30222c() == null) && ((cVar = this.f26968e) != null ? cVar.equals(aVar.mo30223d()) : aVar.mo30223d() == null) && ((list3 = this.f26969f) != null ? list3.equals(aVar.mo30221b()) : aVar.mo30221b() == null) && this.f26970g == aVar.mo30227h()) {
                return true;
            }
        }
        return false;
    }

    @Override // p283e5.AbstractC5992F.e.d.a
    /* JADX INFO: renamed from: f */
    public AbstractC5992F.e.d.a.b mo30225f() {
        return this.f26964a;
    }

    @Override // p283e5.AbstractC5992F.e.d.a
    /* JADX INFO: renamed from: g */
    public List mo30226g() {
        return this.f26966c;
    }

    @Override // p283e5.AbstractC5992F.e.d.a
    /* JADX INFO: renamed from: h */
    public int mo30227h() {
        return this.f26970g;
    }

    public int hashCode() {
        int iHashCode = (this.f26964a.hashCode() ^ 1000003) * 1000003;
        List list = this.f26965b;
        int iHashCode2 = (iHashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.f26966c;
        int iHashCode3 = (iHashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        Boolean bool = this.f26967d;
        int iHashCode4 = (iHashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        AbstractC5992F.e.d.a.c cVar = this.f26968e;
        int iHashCode5 = (iHashCode4 ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        List list3 = this.f26969f;
        return ((iHashCode5 ^ (list3 != null ? list3.hashCode() : 0)) * 1000003) ^ this.f26970g;
    }

    @Override // p283e5.AbstractC5992F.e.d.a
    /* JADX INFO: renamed from: i */
    public AbstractC5992F.e.d.a.AbstractC8117a mo30228i() {
        return new b(this);
    }

    public String toString() {
        return "Application{execution=" + this.f26964a + ", customAttributes=" + this.f26965b + ", internalKeys=" + this.f26966c + ", background=" + this.f26967d + ", currentProcessDetails=" + this.f26968e + ", appProcessDetails=" + this.f26969f + ", uiOrientation=" + this.f26970g + "}";
    }

    private C6006m(AbstractC5992F.e.d.a.b bVar, List list, List list2, Boolean bool, AbstractC5992F.e.d.a.c cVar, List list3, int i8) {
        this.f26964a = bVar;
        this.f26965b = list;
        this.f26966c = list2;
        this.f26967d = bool;
        this.f26968e = cVar;
        this.f26969f = list3;
        this.f26970g = i8;
    }
}
