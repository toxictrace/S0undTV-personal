package p073I0;

import android.media.AudioDeviceInfo;
import java.nio.ByteBuffer;
import java.util.Objects;
import p010B0.InterfaceC0149h;
import p064H0.C0767G1;
import p086J4.AbstractC1315o;
import p131O4.C1796f;
import p145Q0.InterfaceC2039G;
import p463y0.AbstractC7856N;
import p463y0.C7851I;
import p463y0.C7869d;
import p463y0.C7874i;
import p463y0.C7889x;

/* JADX INFO: renamed from: I0.M */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1037M {

    /* JADX INFO: renamed from: I0.M$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final C7889x f4150a;

        /* JADX INFO: renamed from: b */
        public final int f4151b;

        /* JADX INFO: renamed from: c */
        public final C1796f f4152c;

        /* JADX INFO: renamed from: d */
        public final AbstractC7856N f4153d;

        /* JADX INFO: renamed from: e */
        public final InterfaceC2039G.b f4154e;

        /* JADX INFO: renamed from: I0.M$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class a {

            /* JADX INFO: renamed from: a */
            private final C7889x f4155a;

            /* JADX INFO: renamed from: b */
            private int f4156b = 0;

            /* JADX INFO: renamed from: c */
            private C1796f f4157c = null;

            /* JADX INFO: renamed from: d */
            private AbstractC7856N f4158d = AbstractC7856N.f34488a;

            /* JADX INFO: renamed from: e */
            private InterfaceC2039G.b f4159e = null;

            public a(C7889x c7889x) {
                this.f4155a = c7889x;
            }

            /* JADX INFO: renamed from: f */
            public b m4683f() {
                InterfaceC2039G.b bVar;
                if (!this.f4158d.m36846q() && (bVar = this.f4159e) != null) {
                    AbstractC1315o.m5650d(this.f4158d.mo2856b(bVar.f8606a) != -1);
                }
                return new b(this);
            }

            /* JADX INFO: renamed from: g */
            public a m4684g(InterfaceC2039G.b bVar) {
                this.f4159e = bVar;
                return this;
            }

            /* JADX INFO: renamed from: h */
            public a m4685h(C1796f c1796f) {
                this.f4157c = c1796f;
                return this;
            }

            /* JADX INFO: renamed from: i */
            public a m4686i(AbstractC7856N abstractC7856N) {
                this.f4158d = abstractC7856N;
                return this;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f4151b == bVar.f4151b && this.f4150a.equals(bVar.f4150a) && Objects.equals(this.f4152c, bVar.f4152c) && this.f4153d.equals(bVar.f4153d) && Objects.equals(this.f4154e, bVar.f4154e);
        }

        public int hashCode() {
            int iHashCode = ((this.f4150a.hashCode() * 31) + this.f4151b) * 31;
            C1796f c1796f = this.f4152c;
            int iHashCode2 = (((iHashCode + (c1796f == null ? 0 : c1796f.hashCode())) * 31) + this.f4153d.hashCode()) * 31;
            InterfaceC2039G.b bVar = this.f4154e;
            return iHashCode2 + (bVar != null ? bVar.hashCode() : 0);
        }

        private b(a aVar) {
            this.f4150a = aVar.f4155a;
            this.f4151b = aVar.f4156b;
            this.f4152c = aVar.f4157c;
            this.f4153d = aVar.f4158d;
            this.f4154e = aVar.f4159e;
        }
    }

    /* JADX INFO: renamed from: I0.M$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final int f4160a;

        /* JADX INFO: renamed from: b */
        public final int f4161b;

        /* JADX INFO: renamed from: c */
        public final int f4162c;

        /* JADX INFO: renamed from: d */
        public final boolean f4163d;

        /* JADX INFO: renamed from: e */
        public final boolean f4164e;

        /* JADX INFO: renamed from: f */
        public final int f4165f;

        public c(int i8, int i9, int i10, boolean z8, boolean z9, int i11) {
            this.f4160a = i8;
            this.f4161b = i9;
            this.f4162c = i10;
            this.f4163d = z8;
            this.f4164e = z9;
            this.f4165f = i11;
        }
    }

    /* JADX INFO: renamed from: I0.M$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface f {
        /* JADX INFO: renamed from: a */
        void mo4589a(long j8);

        /* JADX INFO: renamed from: b */
        void mo4590b();

        /* JADX INFO: renamed from: c */
        void mo4591c(c cVar);

        /* JADX INFO: renamed from: d */
        void mo4592d(c cVar);

        /* JADX INFO: renamed from: e */
        void mo4593e(int i8);

        /* JADX INFO: renamed from: f */
        void mo4594f(boolean z8);

        /* JADX INFO: renamed from: g */
        void mo4595g(Exception exc);

        /* JADX INFO: renamed from: h */
        void mo4596h();

        /* JADX INFO: renamed from: i */
        void mo4597i(int i8, long j8, long j9);

        /* JADX INFO: renamed from: j */
        void mo4598j();

        /* JADX INFO: renamed from: k */
        void mo4599k();

        /* JADX INFO: renamed from: l */
        void mo4600l();
    }

    /* JADX INFO: renamed from: I0.M$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class g extends Exception {

        /* JADX INFO: renamed from: n */
        public final long f4170n;

        /* JADX INFO: renamed from: o */
        public final long f4171o;

        public g(long j8, long j9) {
            super("Unexpected audio track timestamp discontinuity: expected " + j9 + ", got " + j8);
            this.f4170n = j8;
            this.f4171o = j9;
        }
    }

    /* JADX INFO: renamed from: I0.M$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class h extends Exception {

        /* JADX INFO: renamed from: n */
        public final int f4172n;

        /* JADX INFO: renamed from: o */
        public final boolean f4173o;

        /* JADX INFO: renamed from: p */
        public final C7889x f4174p;

        public h(int i8, C7889x c7889x, boolean z8) {
            super("AudioTrack write failed: " + i8);
            this.f4173o = z8;
            this.f4172n = i8;
            this.f4174p = c7889x;
        }
    }

    /* JADX INFO: renamed from: A */
    void mo4445A(int i8);

    /* JADX INFO: renamed from: B */
    boolean mo4446B(ByteBuffer byteBuffer, long j8, int i8);

    /* JADX INFO: renamed from: C */
    void mo4447C(b bVar);

    /* JADX INFO: renamed from: D */
    void mo4448D(InterfaceC1100w interfaceC1100w);

    /* JADX INFO: renamed from: E */
    void mo4449E(boolean z8);

    /* JADX INFO: renamed from: a */
    boolean mo4450a(C7889x c7889x);

    /* JADX INFO: renamed from: b */
    void mo4451b();

    /* JADX INFO: renamed from: c */
    boolean mo4452c();

    /* JADX INFO: renamed from: d */
    void mo4453d(C7851I c7851i);

    /* JADX INFO: renamed from: e */
    C7851I mo4454e();

    /* JADX INFO: renamed from: f */
    void mo4455f(float f9);

    void flush();

    /* JADX INFO: renamed from: g */
    void mo4456g();

    /* JADX INFO: renamed from: h */
    void mo4457h(int i8, int i9);

    /* JADX INFO: renamed from: i */
    void mo4458i(C0767G1 c0767g1);

    /* JADX INFO: renamed from: j */
    void mo4459j(InterfaceC0149h interfaceC0149h);

    /* JADX INFO: renamed from: k */
    void mo4460k(C7869d c7869d);

    /* JADX INFO: renamed from: l */
    void mo4461l(f fVar);

    /* JADX INFO: renamed from: m */
    void mo4462m();

    /* JADX INFO: renamed from: n */
    boolean mo4463n();

    /* JADX INFO: renamed from: o */
    void mo4464o(int i8);

    /* JADX INFO: renamed from: p */
    long mo4465p();

    void pause();

    /* JADX INFO: renamed from: q */
    C1094t mo4466q(C7889x c7889x);

    /* JADX INFO: renamed from: r */
    void mo4467r(int i8);

    void reset();

    /* JADX INFO: renamed from: s */
    long mo4468s(boolean z8);

    void setPreferredDevice(AudioDeviceInfo audioDeviceInfo);

    /* JADX INFO: renamed from: t */
    void mo4469t();

    /* JADX INFO: renamed from: u */
    void mo4470u(long j8);

    /* JADX INFO: renamed from: v */
    void mo4471v();

    /* JADX INFO: renamed from: w */
    int mo4472w(C7889x c7889x);

    /* JADX INFO: renamed from: x */
    void mo4473x(C7874i c7874i);

    /* JADX INFO: renamed from: y */
    void mo4474y();

    /* JADX INFO: renamed from: z */
    C1064e mo4475z();

    /* JADX INFO: renamed from: I0.M$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class d extends Exception {

        /* JADX INFO: renamed from: n */
        public final C7889x f4166n;

        public d(Throwable th, C7889x c7889x) {
            super(th);
            this.f4166n = c7889x;
        }

        public d(String str, C7889x c7889x) {
            super(str);
            this.f4166n = c7889x;
        }
    }

    /* JADX INFO: renamed from: I0.M$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class e extends Exception {

        /* JADX INFO: renamed from: n */
        public final int f4167n;

        /* JADX INFO: renamed from: o */
        public final boolean f4168o;

        /* JADX INFO: renamed from: p */
        public final C7889x f4169p;

        public e(String str, int i8, C7889x c7889x, boolean z8, Throwable th) {
            super(str, th);
            this.f4167n = i8;
            this.f4168o = z8;
            this.f4169p = c7889x;
        }

        public e(int i8, int i9, int i10, int i11, int i12, C7889x c7889x, boolean z8, Exception exc) {
            StringBuilder sb = new StringBuilder();
            sb.append("AudioTrack init failed ");
            sb.append(i8);
            sb.append(" ");
            sb.append("Config(");
            sb.append(i9);
            sb.append(", ");
            sb.append(i10);
            sb.append(", ");
            sb.append(i11);
            sb.append(", ");
            sb.append(i12);
            sb.append(")");
            sb.append(" ");
            sb.append(c7889x);
            sb.append(z8 ? " (recoverable)" : "");
            this(sb.toString(), i8, c7889x, z8, exc);
        }
    }
}
