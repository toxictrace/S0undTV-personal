package p472z0;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Objects;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;
import p463y0.AbstractC7856N;
import p463y0.C7889x;

/* JADX INFO: renamed from: z0.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC7973x {

    /* JADX INFO: renamed from: a */
    public static final ByteBuffer f35316a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    /* JADX INFO: renamed from: z0.x$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: e */
        public static final b f35317e = new b(-1, -1, -1);

        /* JADX INFO: renamed from: a */
        public final int f35318a;

        /* JADX INFO: renamed from: b */
        public final int f35319b;

        /* JADX INFO: renamed from: c */
        public final int f35320c;

        /* JADX INFO: renamed from: d */
        public final int f35321d;

        public b(C7889x c7889x) {
            this(c7889x.f34867M, c7889x.f34865K, c7889x.f34868N);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f35318a == bVar.f35318a && this.f35319b == bVar.f35319b && this.f35320c == bVar.f35320c;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f35318a), Integer.valueOf(this.f35319b), Integer.valueOf(this.f35320c));
        }

        public String toString() {
            return "AudioFormat[sampleRate=" + this.f35318a + ", channelCount=" + this.f35319b + ", encoding=" + this.f35320c + ']';
        }

        public b(int i8, int i9, int i10) {
            this.f35318a = i8;
            this.f35319b = i9;
            this.f35320c = i10;
            this.f35321d = AbstractC0144e0.m345M0(i10) ? AbstractC0144e0.m421q0(i10, i9) : -1;
        }
    }

    /* JADX INFO: renamed from: z0.x$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c {

        /* JADX INFO: renamed from: d */
        public static final c f35322d = new a().m37406d();

        /* JADX INFO: renamed from: a */
        public final long f35323a;

        /* JADX INFO: renamed from: b */
        public final AbstractC7856N f35324b;

        /* JADX INFO: renamed from: c */
        public final Object f35325c;

        /* JADX INFO: renamed from: z0.x$c$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class a {

            /* JADX INFO: renamed from: a */
            private long f35326a;

            /* JADX INFO: renamed from: b */
            private AbstractC7856N f35327b;

            /* JADX INFO: renamed from: c */
            private Object f35328c;

            /* JADX INFO: renamed from: d */
            public c m37406d() {
                Object obj;
                if (!this.f35327b.m36846q() && (obj = this.f35328c) != null) {
                    AbstractC1315o.m5650d(this.f35327b.mo2856b(obj) != -1);
                }
                return new c(this);
            }

            /* JADX INFO: renamed from: e */
            public a m37407e(Object obj) {
                this.f35328c = obj;
                return this;
            }

            /* JADX INFO: renamed from: f */
            public a m37408f(long j8) {
                this.f35326a = j8;
                return this;
            }

            /* JADX INFO: renamed from: g */
            public a m37409g(AbstractC7856N abstractC7856N) {
                this.f35327b = abstractC7856N;
                return this;
            }

            public a() {
                this.f35326a = 0L;
                this.f35327b = AbstractC7856N.f34488a;
                this.f35328c = null;
            }

            private a(c cVar) {
                this.f35326a = cVar.f35323a;
                this.f35327b = cVar.f35324b;
                this.f35328c = cVar.f35325c;
            }
        }

        /* JADX INFO: renamed from: a */
        public a m37402a() {
            return new a();
        }

        private c(a aVar) {
            this.f35323a = aVar.f35326a;
            this.f35324b = aVar.f35327b;
            this.f35325c = aVar.f35328c;
        }
    }

    /* JADX INFO: renamed from: z0.x$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class d extends Exception {

        /* JADX INFO: renamed from: n */
        public final b f35329n;

        public d(b bVar) {
            this("Unhandled input format:", bVar);
        }

        public d(String str, b bVar) {
            super(str + " " + bVar);
            this.f35329n = bVar;
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo4671a();

    /* JADX INFO: renamed from: b */
    ByteBuffer mo4716b();

    /* JADX INFO: renamed from: c */
    boolean mo4717c();

    /* JADX INFO: renamed from: d */
    b mo37332d(b bVar);

    /* JADX INFO: renamed from: e */
    void mo4672e(ByteBuffer byteBuffer);

    /* JADX INFO: renamed from: f */
    void mo37333f(c cVar);

    /* JADX INFO: renamed from: g */
    void mo37334g();

    /* JADX INFO: renamed from: h */
    long mo4718h(long j8);

    void reset();
}
