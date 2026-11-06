package p283e5;

import java.util.List;

/* JADX INFO: renamed from: e5.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5999f extends AbstractC5992F.d {

    /* JADX INFO: renamed from: a */
    private final List f26887a;

    /* JADX INFO: renamed from: b */
    private final String f26888b;

    /* JADX INFO: renamed from: e5.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC5992F.d.a {

        /* JADX INFO: renamed from: a */
        private List f26889a;

        /* JADX INFO: renamed from: b */
        private String f26890b;

        b() {
        }

        @Override // p283e5.AbstractC5992F.d.a
        /* JADX INFO: renamed from: a */
        public AbstractC5992F.d mo30136a() {
            List list = this.f26889a;
            if (list != null) {
                return new C5999f(list, this.f26890b);
            }
            throw new IllegalStateException("Missing required properties: files");
        }

        @Override // p283e5.AbstractC5992F.d.a
        /* JADX INFO: renamed from: b */
        public AbstractC5992F.d.a mo30137b(List list) {
            if (list == null) {
                throw new NullPointerException("Null files");
            }
            this.f26889a = list;
            return this;
        }

        @Override // p283e5.AbstractC5992F.d.a
        /* JADX INFO: renamed from: c */
        public AbstractC5992F.d.a mo30138c(String str) {
            this.f26890b = str;
            return this;
        }
    }

    @Override // p283e5.AbstractC5992F.d
    /* JADX INFO: renamed from: b */
    public List mo30134b() {
        return this.f26887a;
    }

    @Override // p283e5.AbstractC5992F.d
    /* JADX INFO: renamed from: c */
    public String mo30135c() {
        return this.f26888b;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5992F.d) {
            AbstractC5992F.d dVar = (AbstractC5992F.d) obj;
            if (this.f26887a.equals(dVar.mo30134b()) && ((str = this.f26888b) != null ? str.equals(dVar.mo30135c()) : dVar.mo30135c() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f26887a.hashCode() ^ 1000003) * 1000003;
        String str = this.f26888b;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "FilesPayload{files=" + this.f26887a + ", orgId=" + this.f26888b + "}";
    }

    private C5999f(List list, String str) {
        this.f26887a = list;
        this.f26888b = str;
    }
}
