package p463y0;

import android.net.Uri;
import android.os.Bundle;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;
import p095K4.AbstractC1451w;
import p095K4.AbstractC1453y;

/* JADX INFO: renamed from: y0.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7843A {

    /* JADX INFO: renamed from: i */
    public static final C7843A f34181i = new c().m36599a();

    /* JADX INFO: renamed from: j */
    private static final String f34182j = AbstractC0144e0.m337I0(0);

    /* JADX INFO: renamed from: k */
    private static final String f34183k = AbstractC0144e0.m337I0(1);

    /* JADX INFO: renamed from: l */
    private static final String f34184l = AbstractC0144e0.m337I0(2);

    /* JADX INFO: renamed from: m */
    private static final String f34185m = AbstractC0144e0.m337I0(3);

    /* JADX INFO: renamed from: n */
    private static final String f34186n = AbstractC0144e0.m337I0(4);

    /* JADX INFO: renamed from: o */
    private static final String f34187o = AbstractC0144e0.m337I0(5);

    /* JADX INFO: renamed from: a */
    public final String f34188a;

    /* JADX INFO: renamed from: b */
    public final h f34189b;

    /* JADX INFO: renamed from: c */
    public final h f34190c;

    /* JADX INFO: renamed from: d */
    public final g f34191d;

    /* JADX INFO: renamed from: e */
    public final C7845C f34192e;

    /* JADX INFO: renamed from: f */
    public final d f34193f;

    /* JADX INFO: renamed from: g */
    public final e f34194g;

    /* JADX INFO: renamed from: h */
    public final i f34195h;

    /* JADX INFO: renamed from: y0.A$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
    }

    /* JADX INFO: renamed from: y0.A$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c {

        /* JADX INFO: renamed from: a */
        private String f34196a;

        /* JADX INFO: renamed from: b */
        private Uri f34197b;

        /* JADX INFO: renamed from: c */
        private String f34198c;

        /* JADX INFO: renamed from: d */
        private d.a f34199d;

        /* JADX INFO: renamed from: e */
        private f.a f34200e;

        /* JADX INFO: renamed from: f */
        private List f34201f;

        /* JADX INFO: renamed from: g */
        private String f34202g;

        /* JADX INFO: renamed from: h */
        private AbstractC1451w f34203h;

        /* JADX INFO: renamed from: i */
        private Object f34204i;

        /* JADX INFO: renamed from: j */
        private long f34205j;

        /* JADX INFO: renamed from: k */
        private C7845C f34206k;

        /* JADX INFO: renamed from: l */
        private g.a f34207l;

        /* JADX INFO: renamed from: m */
        private i f34208m;

        /* JADX INFO: renamed from: a */
        public C7843A m36599a() {
            h hVar;
            AbstractC1315o.m5667u(this.f34200e.f34253b == null || this.f34200e.f34252a != null);
            Uri uri = this.f34197b;
            if (uri != null) {
                hVar = new h(uri, this.f34198c, this.f34200e.f34252a != null ? this.f34200e.m36626i() : null, null, this.f34201f, this.f34202g, this.f34203h, this.f34204i, this.f34205j);
            } else {
                hVar = null;
            }
            String str = this.f34196a;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            e eVarM36614h = this.f34199d.m36614h();
            g gVarM36633f = this.f34207l.m36633f();
            C7845C c7845c = this.f34206k;
            if (c7845c == null) {
                c7845c = C7845C.f34327K;
            }
            return new C7843A(str2, eVarM36614h, hVar, gVarM36633f, c7845c, this.f34208m);
        }

        /* JADX INFO: renamed from: b */
        public c m36600b(g gVar) {
            this.f34207l = gVar.m36627a();
            return this;
        }

        /* JADX INFO: renamed from: c */
        public c m36601c(String str) {
            this.f34196a = (String) AbstractC1315o.m5662p(str);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public c m36602d(List list) {
            this.f34203h = AbstractC1451w.m6729x(list);
            return this;
        }

        /* JADX INFO: renamed from: e */
        public c m36603e(Object obj) {
            this.f34204i = obj;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public c m36604f(Uri uri) {
            this.f34197b = uri;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public c m36605g(String str) {
            return m36604f(str == null ? null : Uri.parse(str));
        }

        public c() {
            this.f34199d = new d.a();
            this.f34200e = new f.a();
            this.f34201f = Collections.EMPTY_LIST;
            this.f34203h = AbstractC1451w.m6715B();
            this.f34207l = new g.a();
            this.f34208m = i.f34293d;
            this.f34205j = -9223372036854775807L;
        }

        private c(C7843A c7843a) {
            f.a aVar;
            this();
            this.f34199d = c7843a.f34193f.m36606a();
            this.f34196a = c7843a.f34188a;
            this.f34206k = c7843a.f34192e;
            this.f34207l = c7843a.f34191d.m36627a();
            this.f34208m = c7843a.f34195h;
            h hVar = c7843a.f34189b;
            if (hVar != null) {
                this.f34202g = hVar.f34288e;
                this.f34198c = hVar.f34285b;
                this.f34197b = hVar.f34284a;
                this.f34201f = hVar.f34287d;
                this.f34203h = hVar.f34289f;
                this.f34204i = hVar.f34291h;
                f fVar = hVar.f34286c;
                if (fVar != null) {
                    aVar = fVar.m36616b();
                } else {
                    aVar = new f.a();
                }
                this.f34200e = aVar;
                this.f34205j = hVar.f34292i;
            }
        }
    }

    /* JADX INFO: renamed from: y0.A$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class d {

        /* JADX INFO: renamed from: i */
        public static final d f34209i = new a().m36613g();

        /* JADX INFO: renamed from: j */
        private static final String f34210j = AbstractC0144e0.m337I0(0);

        /* JADX INFO: renamed from: k */
        private static final String f34211k = AbstractC0144e0.m337I0(1);

        /* JADX INFO: renamed from: l */
        private static final String f34212l = AbstractC0144e0.m337I0(2);

        /* JADX INFO: renamed from: m */
        private static final String f34213m = AbstractC0144e0.m337I0(3);

        /* JADX INFO: renamed from: n */
        private static final String f34214n = AbstractC0144e0.m337I0(4);

        /* JADX INFO: renamed from: o */
        static final String f34215o = AbstractC0144e0.m337I0(5);

        /* JADX INFO: renamed from: p */
        static final String f34216p = AbstractC0144e0.m337I0(6);

        /* JADX INFO: renamed from: q */
        private static final String f34217q = AbstractC0144e0.m337I0(7);

        /* JADX INFO: renamed from: a */
        public final long f34218a;

        /* JADX INFO: renamed from: b */
        public final long f34219b;

        /* JADX INFO: renamed from: c */
        public final long f34220c;

        /* JADX INFO: renamed from: d */
        public final long f34221d;

        /* JADX INFO: renamed from: e */
        public final boolean f34222e;

        /* JADX INFO: renamed from: f */
        public final boolean f34223f;

        /* JADX INFO: renamed from: g */
        public final boolean f34224g;

        /* JADX INFO: renamed from: h */
        public final boolean f34225h;

        /* JADX INFO: renamed from: y0.A$d$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class a {

            /* JADX INFO: renamed from: a */
            private long f34226a;

            /* JADX INFO: renamed from: b */
            private long f34227b;

            /* JADX INFO: renamed from: c */
            private boolean f34228c;

            /* JADX INFO: renamed from: d */
            private boolean f34229d;

            /* JADX INFO: renamed from: e */
            private boolean f34230e;

            /* JADX INFO: renamed from: f */
            private boolean f34231f;

            /* JADX INFO: renamed from: g */
            public d m36613g() {
                return new d(this);
            }

            /* JADX INFO: renamed from: h */
            public e m36614h() {
                return new e(this);
            }

            public a() {
                this.f34227b = Long.MIN_VALUE;
            }

            private a(d dVar) {
                this.f34226a = dVar.f34219b;
                this.f34227b = dVar.f34221d;
                this.f34228c = dVar.f34222e;
                this.f34229d = dVar.f34223f;
                this.f34230e = dVar.f34224g;
                this.f34231f = dVar.f34225h;
            }
        }

        /* JADX INFO: renamed from: a */
        public a m36606a() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f34219b == dVar.f34219b && this.f34221d == dVar.f34221d && this.f34222e == dVar.f34222e && this.f34223f == dVar.f34223f && this.f34224g == dVar.f34224g && this.f34225h == dVar.f34225h;
        }

        public int hashCode() {
            long j8 = this.f34219b;
            int i8 = ((int) (j8 ^ (j8 >>> 32))) * 31;
            long j9 = this.f34221d;
            return ((((((((i8 + ((int) ((j9 >>> 32) ^ j9))) * 31) + (this.f34222e ? 1 : 0)) * 31) + (this.f34223f ? 1 : 0)) * 31) + (this.f34224g ? 1 : 0)) * 31) + (this.f34225h ? 1 : 0);
        }

        private d(a aVar) {
            this.f34218a = AbstractC0144e0.m323B1(aVar.f34226a);
            this.f34220c = AbstractC0144e0.m323B1(aVar.f34227b);
            this.f34219b = aVar.f34226a;
            this.f34221d = aVar.f34227b;
            this.f34222e = aVar.f34228c;
            this.f34223f = aVar.f34229d;
            this.f34224g = aVar.f34230e;
            this.f34225h = aVar.f34231f;
        }
    }

    /* JADX INFO: renamed from: y0.A$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class e extends d {

        /* JADX INFO: renamed from: r */
        public static final e f34232r = new d.a().m36614h();

        private e(d.a aVar) {
            super(aVar);
        }
    }

    /* JADX INFO: renamed from: y0.A$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class f {

        /* JADX INFO: renamed from: l */
        private static final String f34233l = AbstractC0144e0.m337I0(0);

        /* JADX INFO: renamed from: m */
        private static final String f34234m = AbstractC0144e0.m337I0(1);

        /* JADX INFO: renamed from: n */
        private static final String f34235n = AbstractC0144e0.m337I0(2);

        /* JADX INFO: renamed from: o */
        private static final String f34236o = AbstractC0144e0.m337I0(3);

        /* JADX INFO: renamed from: p */
        static final String f34237p = AbstractC0144e0.m337I0(4);

        /* JADX INFO: renamed from: q */
        private static final String f34238q = AbstractC0144e0.m337I0(5);

        /* JADX INFO: renamed from: r */
        private static final String f34239r = AbstractC0144e0.m337I0(6);

        /* JADX INFO: renamed from: s */
        private static final String f34240s = AbstractC0144e0.m337I0(7);

        /* JADX INFO: renamed from: a */
        public final UUID f34241a;

        /* JADX INFO: renamed from: b */
        public final UUID f34242b;

        /* JADX INFO: renamed from: c */
        public final Uri f34243c;

        /* JADX INFO: renamed from: d */
        public final AbstractC1453y f34244d;

        /* JADX INFO: renamed from: e */
        public final AbstractC1453y f34245e;

        /* JADX INFO: renamed from: f */
        public final boolean f34246f;

        /* JADX INFO: renamed from: g */
        public final boolean f34247g;

        /* JADX INFO: renamed from: h */
        public final boolean f34248h;

        /* JADX INFO: renamed from: i */
        public final AbstractC1451w f34249i;

        /* JADX INFO: renamed from: j */
        public final AbstractC1451w f34250j;

        /* JADX INFO: renamed from: k */
        private final byte[] f34251k;

        /* JADX INFO: renamed from: b */
        public a m36616b() {
            return new a();
        }

        /* JADX INFO: renamed from: c */
        public byte[] m36617c() {
            byte[] bArr = this.f34251k;
            if (bArr != null) {
                return Arrays.copyOf(bArr, bArr.length);
            }
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return this.f34241a.equals(fVar.f34241a) && Objects.equals(this.f34243c, fVar.f34243c) && Objects.equals(this.f34245e, fVar.f34245e) && this.f34246f == fVar.f34246f && this.f34248h == fVar.f34248h && this.f34247g == fVar.f34247g && this.f34250j.equals(fVar.f34250j) && Arrays.equals(this.f34251k, fVar.f34251k);
        }

        public int hashCode() {
            int iHashCode = this.f34241a.hashCode() * 31;
            Uri uri = this.f34243c;
            return ((((((((((((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31) + this.f34245e.hashCode()) * 31) + (this.f34246f ? 1 : 0)) * 31) + (this.f34248h ? 1 : 0)) * 31) + (this.f34247g ? 1 : 0)) * 31) + this.f34250j.hashCode()) * 31) + Arrays.hashCode(this.f34251k);
        }

        /* JADX INFO: renamed from: y0.A$f$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class a {

            /* JADX INFO: renamed from: a */
            private UUID f34252a;

            /* JADX INFO: renamed from: b */
            private Uri f34253b;

            /* JADX INFO: renamed from: c */
            private AbstractC1453y f34254c;

            /* JADX INFO: renamed from: d */
            private boolean f34255d;

            /* JADX INFO: renamed from: e */
            private boolean f34256e;

            /* JADX INFO: renamed from: f */
            private boolean f34257f;

            /* JADX INFO: renamed from: g */
            private AbstractC1451w f34258g;

            /* JADX INFO: renamed from: h */
            private byte[] f34259h;

            /* JADX INFO: renamed from: i */
            public f m36626i() {
                return new f(this);
            }

            private a() {
                this.f34254c = AbstractC1453y.m6750j();
                this.f34256e = true;
                this.f34258g = AbstractC1451w.m6715B();
            }

            private a(f fVar) {
                this.f34252a = fVar.f34241a;
                this.f34253b = fVar.f34243c;
                this.f34254c = fVar.f34245e;
                this.f34255d = fVar.f34246f;
                this.f34256e = fVar.f34247g;
                this.f34257f = fVar.f34248h;
                this.f34258g = fVar.f34250j;
                this.f34259h = fVar.f34251k;
            }
        }

        private f(a aVar) {
            AbstractC1315o.m5667u((aVar.f34257f && aVar.f34253b == null) ? false : true);
            UUID uuid = (UUID) AbstractC1315o.m5662p(aVar.f34252a);
            this.f34241a = uuid;
            this.f34242b = uuid;
            this.f34243c = aVar.f34253b;
            this.f34244d = aVar.f34254c;
            this.f34245e = aVar.f34254c;
            this.f34246f = aVar.f34255d;
            this.f34248h = aVar.f34257f;
            this.f34247g = aVar.f34256e;
            this.f34249i = aVar.f34258g;
            this.f34250j = aVar.f34258g;
            this.f34251k = aVar.f34259h != null ? Arrays.copyOf(aVar.f34259h, aVar.f34259h.length) : null;
        }
    }

    /* JADX INFO: renamed from: y0.A$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class g {

        /* JADX INFO: renamed from: f */
        public static final g f34260f = new a().m36633f();

        /* JADX INFO: renamed from: g */
        private static final String f34261g = AbstractC0144e0.m337I0(0);

        /* JADX INFO: renamed from: h */
        private static final String f34262h = AbstractC0144e0.m337I0(1);

        /* JADX INFO: renamed from: i */
        private static final String f34263i = AbstractC0144e0.m337I0(2);

        /* JADX INFO: renamed from: j */
        private static final String f34264j = AbstractC0144e0.m337I0(3);

        /* JADX INFO: renamed from: k */
        private static final String f34265k = AbstractC0144e0.m337I0(4);

        /* JADX INFO: renamed from: a */
        public final long f34266a;

        /* JADX INFO: renamed from: b */
        public final long f34267b;

        /* JADX INFO: renamed from: c */
        public final long f34268c;

        /* JADX INFO: renamed from: d */
        public final float f34269d;

        /* JADX INFO: renamed from: e */
        public final float f34270e;

        /* JADX INFO: renamed from: y0.A$g$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class a {

            /* JADX INFO: renamed from: a */
            private long f34271a;

            /* JADX INFO: renamed from: b */
            private long f34272b;

            /* JADX INFO: renamed from: c */
            private long f34273c;

            /* JADX INFO: renamed from: d */
            private float f34274d;

            /* JADX INFO: renamed from: e */
            private float f34275e;

            /* JADX INFO: renamed from: f */
            public g m36633f() {
                return new g(this);
            }

            /* JADX INFO: renamed from: g */
            public a m36634g(long j8) {
                this.f34273c = j8;
                return this;
            }

            /* JADX INFO: renamed from: h */
            public a m36635h(float f9) {
                this.f34275e = f9;
                return this;
            }

            /* JADX INFO: renamed from: i */
            public a m36636i(long j8) {
                this.f34272b = j8;
                return this;
            }

            /* JADX INFO: renamed from: j */
            public a m36637j(float f9) {
                this.f34274d = f9;
                return this;
            }

            /* JADX INFO: renamed from: k */
            public a m36638k(long j8) {
                this.f34271a = j8;
                return this;
            }

            public a() {
                this.f34271a = -9223372036854775807L;
                this.f34272b = -9223372036854775807L;
                this.f34273c = -9223372036854775807L;
                this.f34274d = -3.4028235E38f;
                this.f34275e = -3.4028235E38f;
            }

            private a(g gVar) {
                this.f34271a = gVar.f34266a;
                this.f34272b = gVar.f34267b;
                this.f34273c = gVar.f34268c;
                this.f34274d = gVar.f34269d;
                this.f34275e = gVar.f34270e;
            }
        }

        /* JADX INFO: renamed from: a */
        public a m36627a() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return this.f34266a == gVar.f34266a && this.f34267b == gVar.f34267b && this.f34268c == gVar.f34268c && this.f34269d == gVar.f34269d && this.f34270e == gVar.f34270e;
        }

        public int hashCode() {
            long j8 = this.f34266a;
            long j9 = this.f34267b;
            int i8 = ((((int) (j8 ^ (j8 >>> 32))) * 31) + ((int) (j9 ^ (j9 >>> 32)))) * 31;
            long j10 = this.f34268c;
            int i9 = (i8 + ((int) ((j10 >>> 32) ^ j10))) * 31;
            float f9 = this.f34269d;
            int iFloatToIntBits = (i9 + (f9 != 0.0f ? Float.floatToIntBits(f9) : 0)) * 31;
            float f10 = this.f34270e;
            return iFloatToIntBits + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0);
        }

        private g(a aVar) {
            this(aVar.f34271a, aVar.f34272b, aVar.f34273c, aVar.f34274d, aVar.f34275e);
        }

        public g(long j8, long j9, long j10, float f9, float f10) {
            this.f34266a = j8;
            this.f34267b = j9;
            this.f34268c = j10;
            this.f34269d = f9;
            this.f34270e = f10;
        }
    }

    /* JADX INFO: renamed from: y0.A$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class h {

        /* JADX INFO: renamed from: j */
        private static final String f34276j = AbstractC0144e0.m337I0(0);

        /* JADX INFO: renamed from: k */
        private static final String f34277k = AbstractC0144e0.m337I0(1);

        /* JADX INFO: renamed from: l */
        private static final String f34278l = AbstractC0144e0.m337I0(2);

        /* JADX INFO: renamed from: m */
        private static final String f34279m = AbstractC0144e0.m337I0(3);

        /* JADX INFO: renamed from: n */
        private static final String f34280n = AbstractC0144e0.m337I0(4);

        /* JADX INFO: renamed from: o */
        private static final String f34281o = AbstractC0144e0.m337I0(5);

        /* JADX INFO: renamed from: p */
        private static final String f34282p = AbstractC0144e0.m337I0(6);

        /* JADX INFO: renamed from: q */
        private static final String f34283q = AbstractC0144e0.m337I0(7);

        /* JADX INFO: renamed from: a */
        public final Uri f34284a;

        /* JADX INFO: renamed from: b */
        public final String f34285b;

        /* JADX INFO: renamed from: c */
        public final f f34286c;

        /* JADX INFO: renamed from: d */
        public final List f34287d;

        /* JADX INFO: renamed from: e */
        public final String f34288e;

        /* JADX INFO: renamed from: f */
        public final AbstractC1451w f34289f;

        /* JADX INFO: renamed from: g */
        public final List f34290g;

        /* JADX INFO: renamed from: h */
        public final Object f34291h;

        /* JADX INFO: renamed from: i */
        public final long f34292i;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return this.f34284a.equals(hVar.f34284a) && Objects.equals(this.f34285b, hVar.f34285b) && Objects.equals(this.f34286c, hVar.f34286c) && this.f34287d.equals(hVar.f34287d) && Objects.equals(this.f34288e, hVar.f34288e) && this.f34289f.equals(hVar.f34289f) && Objects.equals(this.f34291h, hVar.f34291h) && this.f34292i == hVar.f34292i;
        }

        public int hashCode() {
            int iHashCode = this.f34284a.hashCode() * 31;
            String str = this.f34285b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            f fVar = this.f34286c;
            int iHashCode3 = (((iHashCode2 + (fVar == null ? 0 : fVar.hashCode())) * 961) + this.f34287d.hashCode()) * 31;
            String str2 = this.f34288e;
            int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f34289f.hashCode()) * 31;
            Object obj = this.f34291h;
            return (int) ((((long) (iHashCode4 + (obj != null ? obj.hashCode() : 0))) * 31) + this.f34292i);
        }

        private h(Uri uri, String str, f fVar, b bVar, List list, String str2, AbstractC1451w abstractC1451w, Object obj, long j8) {
            this.f34284a = uri;
            this.f34285b = AbstractC7848F.m36768t(str);
            this.f34286c = fVar;
            this.f34287d = list;
            this.f34288e = str2;
            this.f34289f = abstractC1451w;
            AbstractC1451w.a aVarM6726u = AbstractC1451w.m6726u();
            for (int i8 = 0; i8 < abstractC1451w.size(); i8++) {
                aVarM6726u.mo6354a(((k) abstractC1451w.get(i8)).m36643a().m36652i());
            }
            this.f34290g = aVarM6726u.m6738k();
            this.f34291h = obj;
            this.f34292i = j8;
        }
    }

    /* JADX INFO: renamed from: y0.A$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class i {

        /* JADX INFO: renamed from: d */
        public static final i f34293d = new a().m36642d();

        /* JADX INFO: renamed from: e */
        private static final String f34294e = AbstractC0144e0.m337I0(0);

        /* JADX INFO: renamed from: f */
        private static final String f34295f = AbstractC0144e0.m337I0(1);

        /* JADX INFO: renamed from: g */
        private static final String f34296g = AbstractC0144e0.m337I0(2);

        /* JADX INFO: renamed from: a */
        public final Uri f34297a;

        /* JADX INFO: renamed from: b */
        public final String f34298b;

        /* JADX INFO: renamed from: c */
        public final Bundle f34299c;

        /* JADX INFO: renamed from: y0.A$i$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class a {

            /* JADX INFO: renamed from: a */
            private Uri f34300a;

            /* JADX INFO: renamed from: b */
            private String f34301b;

            /* JADX INFO: renamed from: c */
            private Bundle f34302c;

            /* JADX INFO: renamed from: d */
            public i m36642d() {
                return new i(this);
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            if (Objects.equals(this.f34297a, iVar.f34297a) && Objects.equals(this.f34298b, iVar.f34298b)) {
                if ((this.f34299c == null) == (iVar.f34299c == null)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            Uri uri = this.f34297a;
            int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
            String str = this.f34298b;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.f34299c != null ? 1 : 0);
        }

        private i(a aVar) {
            this.f34297a = aVar.f34300a;
            this.f34298b = aVar.f34301b;
            this.f34299c = aVar.f34302c;
        }
    }

    /* JADX INFO: renamed from: y0.A$j */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class j extends k {
        private j(k.a aVar) {
            super(aVar);
        }
    }

    /* JADX INFO: renamed from: y0.A$k */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class k {

        /* JADX INFO: renamed from: h */
        private static final String f34303h = AbstractC0144e0.m337I0(0);

        /* JADX INFO: renamed from: i */
        private static final String f34304i = AbstractC0144e0.m337I0(1);

        /* JADX INFO: renamed from: j */
        private static final String f34305j = AbstractC0144e0.m337I0(2);

        /* JADX INFO: renamed from: k */
        private static final String f34306k = AbstractC0144e0.m337I0(3);

        /* JADX INFO: renamed from: l */
        private static final String f34307l = AbstractC0144e0.m337I0(4);

        /* JADX INFO: renamed from: m */
        private static final String f34308m = AbstractC0144e0.m337I0(5);

        /* JADX INFO: renamed from: n */
        private static final String f34309n = AbstractC0144e0.m337I0(6);

        /* JADX INFO: renamed from: a */
        public final Uri f34310a;

        /* JADX INFO: renamed from: b */
        public final String f34311b;

        /* JADX INFO: renamed from: c */
        public final String f34312c;

        /* JADX INFO: renamed from: d */
        public final int f34313d;

        /* JADX INFO: renamed from: e */
        public final int f34314e;

        /* JADX INFO: renamed from: f */
        public final String f34315f;

        /* JADX INFO: renamed from: g */
        public final String f34316g;

        /* JADX INFO: renamed from: y0.A$k$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class a {

            /* JADX INFO: renamed from: a */
            private Uri f34317a;

            /* JADX INFO: renamed from: b */
            private String f34318b;

            /* JADX INFO: renamed from: c */
            private String f34319c;

            /* JADX INFO: renamed from: d */
            private int f34320d;

            /* JADX INFO: renamed from: e */
            private int f34321e;

            /* JADX INFO: renamed from: f */
            private String f34322f;

            /* JADX INFO: renamed from: g */
            private String f34323g;

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: i */
            public j m36652i() {
                return new j(this);
            }

            private a(k kVar) {
                this.f34317a = kVar.f34310a;
                this.f34318b = kVar.f34311b;
                this.f34319c = kVar.f34312c;
                this.f34320d = kVar.f34313d;
                this.f34321e = kVar.f34314e;
                this.f34322f = kVar.f34315f;
                this.f34323g = kVar.f34316g;
            }
        }

        /* JADX INFO: renamed from: a */
        public a m36643a() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return this.f34310a.equals(kVar.f34310a) && Objects.equals(this.f34311b, kVar.f34311b) && Objects.equals(this.f34312c, kVar.f34312c) && this.f34313d == kVar.f34313d && this.f34314e == kVar.f34314e && Objects.equals(this.f34315f, kVar.f34315f) && Objects.equals(this.f34316g, kVar.f34316g);
        }

        public int hashCode() {
            int iHashCode = this.f34310a.hashCode() * 31;
            String str = this.f34311b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f34312c;
            int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f34313d) * 31) + this.f34314e) * 31;
            String str3 = this.f34315f;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f34316g;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        private k(a aVar) {
            this.f34310a = aVar.f34317a;
            this.f34311b = aVar.f34318b;
            this.f34312c = aVar.f34319c;
            this.f34313d = aVar.f34320d;
            this.f34314e = aVar.f34321e;
            this.f34315f = aVar.f34322f;
            this.f34316g = aVar.f34323g;
        }
    }

    /* JADX INFO: renamed from: b */
    public static C7843A m36597b(String str) {
        return new c().m36605g(str).m36599a();
    }

    /* JADX INFO: renamed from: a */
    public c m36598a() {
        return new c();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7843A)) {
            return false;
        }
        C7843A c7843a = (C7843A) obj;
        return Objects.equals(this.f34188a, c7843a.f34188a) && this.f34193f.equals(c7843a.f34193f) && Objects.equals(this.f34189b, c7843a.f34189b) && Objects.equals(this.f34191d, c7843a.f34191d) && Objects.equals(this.f34192e, c7843a.f34192e) && Objects.equals(this.f34195h, c7843a.f34195h);
    }

    public int hashCode() {
        int iHashCode = this.f34188a.hashCode() * 31;
        h hVar = this.f34189b;
        return ((((((((iHashCode + (hVar != null ? hVar.hashCode() : 0)) * 31) + this.f34191d.hashCode()) * 31) + this.f34193f.hashCode()) * 31) + this.f34192e.hashCode()) * 31) + this.f34195h.hashCode();
    }

    private C7843A(String str, e eVar, h hVar, g gVar, C7845C c7845c, i iVar) {
        this.f34188a = str;
        this.f34189b = hVar;
        this.f34190c = hVar;
        this.f34191d = gVar;
        this.f34192e = c7845c;
        this.f34193f = eVar;
        this.f34194g = eVar;
        this.f34195h = iVar;
    }
}
