package p463y0;

import java.util.Objects;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: y0.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7883r {

    /* JADX INFO: renamed from: e */
    public static final C7883r f34787e = new b(0).m37006e();

    /* JADX INFO: renamed from: f */
    private static final String f34788f = AbstractC0144e0.m337I0(0);

    /* JADX INFO: renamed from: g */
    private static final String f34789g = AbstractC0144e0.m337I0(1);

    /* JADX INFO: renamed from: h */
    private static final String f34790h = AbstractC0144e0.m337I0(2);

    /* JADX INFO: renamed from: i */
    private static final String f34791i = AbstractC0144e0.m337I0(3);

    /* JADX INFO: renamed from: a */
    public final int f34792a;

    /* JADX INFO: renamed from: b */
    public final int f34793b;

    /* JADX INFO: renamed from: c */
    public final int f34794c;

    /* JADX INFO: renamed from: d */
    public final String f34795d;

    /* JADX INFO: renamed from: y0.r$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final int f34796a;

        /* JADX INFO: renamed from: b */
        private int f34797b;

        /* JADX INFO: renamed from: c */
        private int f34798c;

        /* JADX INFO: renamed from: d */
        private String f34799d;

        public b(int i8) {
            this.f34796a = i8;
        }

        /* JADX INFO: renamed from: e */
        public C7883r m37006e() {
            AbstractC1315o.m5650d(this.f34797b <= this.f34798c);
            return new C7883r(this);
        }

        /* JADX INFO: renamed from: f */
        public b m37007f(int i8) {
            this.f34798c = i8;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m37008g(int i8) {
            this.f34797b = i8;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7883r)) {
            return false;
        }
        C7883r c7883r = (C7883r) obj;
        return this.f34792a == c7883r.f34792a && this.f34793b == c7883r.f34793b && this.f34794c == c7883r.f34794c && Objects.equals(this.f34795d, c7883r.f34795d);
    }

    public int hashCode() {
        int i8 = (((((527 + this.f34792a) * 31) + this.f34793b) * 31) + this.f34794c) * 31;
        String str = this.f34795d;
        return i8 + (str == null ? 0 : str.hashCode());
    }

    private C7883r(b bVar) {
        this.f34792a = bVar.f34796a;
        this.f34793b = bVar.f34797b;
        this.f34794c = bVar.f34798c;
        this.f34795d = bVar.f34799d;
    }
}
