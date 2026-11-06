package p073I0;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.media3.exoplayer.ExoPlayer;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Objects;
import org.joda.time.DateTimeConstants;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p010B0.InterfaceC0149h;
import p019C0.AbstractC0237j;
import p064H0.C0767G1;
import p086J4.AbstractC1315o;
import p095K4.AbstractC1435h0;
import p095K4.AbstractC1451w;
import p145Q0.InterfaceC2039G;
import p226Z0.AbstractC2998M;
import p226Z0.AbstractC3013b;
import p226Z0.AbstractC3015c;
import p226Z0.AbstractC3030q;
import p226Z0.AbstractC3035v;
import p463y0.AbstractC7856N;
import p463y0.C7851I;
import p463y0.C7869d;
import p463y0.C7874i;
import p463y0.C7889x;
import p472z0.C7948B;
import p472z0.C7949C;
import p472z0.C7971v;
import p472z0.InterfaceC7973x;
import p472z0.InterfaceC7974y;

/* JADX INFO: renamed from: I0.D0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1020D0 implements InterfaceC1037M {

    /* JADX INFO: renamed from: A */
    private C7851I f3980A;

    /* JADX INFO: renamed from: B */
    private boolean f3981B;

    /* JADX INFO: renamed from: C */
    private long f3982C;

    /* JADX INFO: renamed from: D */
    private long f3983D;

    /* JADX INFO: renamed from: E */
    private long f3984E;

    /* JADX INFO: renamed from: F */
    private long f3985F;

    /* JADX INFO: renamed from: G */
    private int f3986G;

    /* JADX INFO: renamed from: H */
    private int f3987H;

    /* JADX INFO: renamed from: I */
    private long f3988I;

    /* JADX INFO: renamed from: J */
    private boolean f3989J;

    /* JADX INFO: renamed from: K */
    private boolean f3990K;

    /* JADX INFO: renamed from: L */
    private long f3991L;

    /* JADX INFO: renamed from: M */
    private long f3992M;

    /* JADX INFO: renamed from: N */
    private float f3993N;

    /* JADX INFO: renamed from: O */
    private ByteBuffer f3994O;

    /* JADX INFO: renamed from: P */
    private int f3995P;

    /* JADX INFO: renamed from: Q */
    private ByteBuffer f3996Q;

    /* JADX INFO: renamed from: R */
    private boolean f3997R;

    /* JADX INFO: renamed from: S */
    private boolean f3998S;

    /* JADX INFO: renamed from: T */
    private boolean f3999T;

    /* JADX INFO: renamed from: U */
    private boolean f4000U;

    /* JADX INFO: renamed from: V */
    private boolean f4001V;

    /* JADX INFO: renamed from: W */
    private int f4002W;

    /* JADX INFO: renamed from: X */
    private boolean f4003X;

    /* JADX INFO: renamed from: Y */
    private C7874i f4004Y;

    /* JADX INFO: renamed from: Z */
    private AudioDeviceInfo f4005Z;

    /* JADX INFO: renamed from: a */
    private final Context f4006a;

    /* JADX INFO: renamed from: a0 */
    private int f4007a0;

    /* JADX INFO: renamed from: b */
    private final InterfaceC7974y f4008b;

    /* JADX INFO: renamed from: b0 */
    private boolean f4009b0;

    /* JADX INFO: renamed from: c */
    private final boolean f4010c;

    /* JADX INFO: renamed from: c0 */
    private long f4011c0;

    /* JADX INFO: renamed from: d */
    private final C1101w0 f4012d;

    /* JADX INFO: renamed from: d0 */
    private boolean f4013d0;

    /* JADX INFO: renamed from: e */
    private final C1047R0 f4014e;

    /* JADX INFO: renamed from: e0 */
    private boolean f4015e0;

    /* JADX INFO: renamed from: f */
    private final C7949C f4016f;

    /* JADX INFO: renamed from: f0 */
    private long f4017f0;

    /* JADX INFO: renamed from: g */
    private final C1046Q0 f4018g;

    /* JADX INFO: renamed from: g0 */
    private long f4019g0;

    /* JADX INFO: renamed from: h */
    private final AbstractC1451w f4020h;

    /* JADX INFO: renamed from: h0 */
    private Handler f4021h0;

    /* JADX INFO: renamed from: i */
    private final ArrayDeque f4022i;

    /* JADX INFO: renamed from: j */
    private final boolean f4023j;

    /* JADX INFO: renamed from: k */
    private int f4024k;

    /* JADX INFO: renamed from: l */
    private c f4025l;

    /* JADX INFO: renamed from: m */
    private final j f4026m;

    /* JADX INFO: renamed from: n */
    private final j f4027n;

    /* JADX INFO: renamed from: o */
    private final ExoPlayer.InterfaceC3842a f4028o;

    /* JADX INFO: renamed from: p */
    private C0767G1 f4029p;

    /* JADX INFO: renamed from: q */
    private InterfaceC1037M.f f4030q;

    /* JADX INFO: renamed from: r */
    private g f4031r;

    /* JADX INFO: renamed from: s */
    private g f4032s;

    /* JADX INFO: renamed from: t */
    private C7971v f4033t;

    /* JADX INFO: renamed from: u */
    private InterfaceC1100w f4034u;

    /* JADX INFO: renamed from: v */
    private InterfaceC1100w.f f4035v;

    /* JADX INFO: renamed from: w */
    private InterfaceC1098v f4036w;

    /* JADX INFO: renamed from: x */
    private C7869d f4037x;

    /* JADX INFO: renamed from: y */
    private i f4038y;

    /* JADX INFO: renamed from: z */
    private i f4039z;

    /* JADX INFO: renamed from: I0.D0$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: a */
        C1094t mo4395a(C7889x c7889x, C7869d c7869d);
    }

    /* JADX INFO: renamed from: I0.D0$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class c implements InterfaceC1098v.a {

        /* JADX INFO: renamed from: a */
        private final InterfaceC1100w.g f4040a;

        @Override // p073I0.InterfaceC1098v.a
        /* JADX INFO: renamed from: a */
        public void mo4476a(long j8) {
            if (equals(C1020D0.this.f4025l) && C1020D0.this.f4030q != null) {
                C1020D0.this.f4030q.mo4589a(j8);
            }
        }

        @Override // p073I0.InterfaceC1098v.a
        /* JADX INFO: renamed from: b */
        public void mo4477b() {
            if (equals(C1020D0.this.f4025l) && C1020D0.this.f4030q != null && C1020D0.this.f4000U) {
                C1020D0.this.f4030q.mo4600l();
            }
        }

        @Override // p073I0.InterfaceC1098v.a
        /* JADX INFO: renamed from: c */
        public void mo4478c() {
            if (equals(C1020D0.this.f4025l) && C1020D0.this.f3998S) {
                C1020D0.this.f3999T = true;
            }
        }

        @Override // p073I0.InterfaceC1098v.a
        /* JADX INFO: renamed from: d */
        public void mo4479d() {
            if (C1020D0.this.f4030q != null) {
                InterfaceC1037M.f fVar = C1020D0.this.f4030q;
                InterfaceC1100w.g gVar = this.f4040a;
                fVar.mo4591c(new InterfaceC1037M.c(gVar.f4359a, gVar.f4360b, gVar.f4361c, gVar.f4362d, gVar.f4363e, gVar.f4364f));
            }
        }

        @Override // p073I0.InterfaceC1098v.a
        /* JADX INFO: renamed from: e */
        public void mo4480e() {
            if (equals(C1020D0.this.f4025l) && C1020D0.this.f4030q != null) {
                C1020D0.this.f4030q.mo4597i(C1020D0.this.f4032s.f4057e.f4364f, AbstractC0144e0.m323B1(C1020D0.this.f4032s.f4056d != -1 ? AbstractC0144e0.m404k1(C1020D0.this.f4032s.f4057e.f4364f / C1020D0.this.f4032s.f4056d, ((InterfaceC1098v) AbstractC1315o.m5662p(C1020D0.this.f4036w)).mo4749o()) : -9223372036854775807L), SystemClock.elapsedRealtime() - C1020D0.this.f4011c0);
            }
        }

        private c(InterfaceC1100w.g gVar) {
            this.f4040a = gVar;
        }
    }

    /* JADX INFO: renamed from: I0.D0$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface d {

        /* JADX INFO: renamed from: a */
        public static final d f4042a = new C1022E0.a().m4531i();

        /* JADX INFO: renamed from: a */
        int mo4481a(int i8, int i9, int i10, int i11, int i12, int i13, double d9);
    }

    /* JADX INFO: renamed from: I0.D0$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface e {
    }

    /* JADX INFO: renamed from: I0.D0$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class f {

        /* JADX INFO: renamed from: a */
        private final Context f4043a;

        /* JADX INFO: renamed from: b */
        private C1064e f4044b = C1064e.f4238g;

        /* JADX INFO: renamed from: c */
        private InterfaceC7974y f4045c;

        /* JADX INFO: renamed from: d */
        private boolean f4046d;

        /* JADX INFO: renamed from: e */
        private boolean f4047e;

        /* JADX INFO: renamed from: f */
        private boolean f4048f;

        /* JADX INFO: renamed from: g */
        private d f4049g;

        /* JADX INFO: renamed from: h */
        private InterfaceC1100w f4050h;

        /* JADX INFO: renamed from: i */
        private b f4051i;

        /* JADX INFO: renamed from: j */
        private ExoPlayer.InterfaceC3842a f4052j;

        public f(Context context) {
            this.f4043a = context;
        }

        /* JADX INFO: renamed from: g */
        public C1020D0 m4488g() {
            AbstractC1315o.m5667u(!this.f4048f);
            this.f4048f = true;
            if (this.f4045c == null) {
                this.f4045c = new h(new InterfaceC7973x[0]);
            }
            if (this.f4050h == null) {
                if (this.f4051i == null) {
                    this.f4051i = new C1014A0(this.f4043a);
                }
                if (this.f4049g == null) {
                    this.f4049g = d.f4042a;
                }
                this.f4050h = new C1097u0.b(this.f4043a).m4876i(this.f4043a != null ? null : this.f4044b).m4877j(this.f4051i).m4878k(this.f4049g).m4879l(null).m4875h();
            } else {
                AbstractC1315o.m5667u(this.f4051i == null);
                AbstractC1315o.m5667u(this.f4049g == null);
                AbstractC1315o.m5667u(true);
            }
            return new C1020D0(this);
        }

        /* JADX INFO: renamed from: h */
        public f m4489h(boolean z8) {
            this.f4047e = z8;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public f m4490i(boolean z8) {
            this.f4046d = z8;
            return this;
        }
    }

    /* JADX INFO: renamed from: I0.D0$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class g {

        /* JADX INFO: renamed from: a */
        private final C7889x f4053a;

        /* JADX INFO: renamed from: b */
        private final C7889x f4054b;

        /* JADX INFO: renamed from: c */
        private final int f4055c;

        /* JADX INFO: renamed from: d */
        private final int f4056d;

        /* JADX INFO: renamed from: e */
        private final InterfaceC1100w.g f4057e;

        /* JADX INFO: renamed from: f */
        private final C7971v f4058f;

        /* JADX INFO: renamed from: g */
        private final AbstractC7856N f4059g;

        /* JADX INFO: renamed from: h */
        private final Object f4060h;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public InterfaceC1037M.c m4504n() {
            InterfaceC1100w.g gVar = this.f4057e;
            return new InterfaceC1037M.c(gVar.f4359a, gVar.f4360b, gVar.f4361c, gVar.f4362d, gVar.f4363e, gVar.f4364f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public g m4505o(InterfaceC1100w.g gVar) {
            return new g(this.f4053a, this.f4054b, this.f4055c, this.f4056d, gVar, this.f4058f, this.f4059g, this.f4060h);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public long m4506p(long j8) {
            return AbstractC0144e0.m404k1(j8, this.f4057e.f4360b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q */
        public long m4507q(long j8) {
            return AbstractC0144e0.m404k1(j8, this.f4053a.f34867M);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: r */
        public boolean m4508r() {
            return Objects.equals(this.f4053a.f34893q, "audio/raw");
        }

        private g(C7889x c7889x, C7889x c7889x2, int i8, int i9, InterfaceC1100w.g gVar, C7971v c7971v, AbstractC7856N abstractC7856N, Object obj) {
            this.f4053a = c7889x;
            this.f4054b = c7889x2;
            this.f4055c = i8;
            this.f4056d = i9;
            this.f4057e = gVar;
            this.f4058f = c7971v;
            this.f4059g = abstractC7856N;
            this.f4060h = obj;
        }
    }

    /* JADX INFO: renamed from: I0.D0$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class h implements InterfaceC7974y {

        /* JADX INFO: renamed from: a */
        private final InterfaceC7973x[] f4061a;

        /* JADX INFO: renamed from: b */
        private final C1036L0 f4062b;

        /* JADX INFO: renamed from: c */
        private final C7948B f4063c;

        public h(InterfaceC7973x... interfaceC7973xArr) {
            this(interfaceC7973xArr, new C1036L0(), new C7948B());
        }

        @Override // p472z0.InterfaceC7974y
        /* JADX INFO: renamed from: a */
        public long mo4509a(long j8) {
            return this.f4063c.mo4671a() ? this.f4063c.m37335j(j8) : j8;
        }

        @Override // p472z0.InterfaceC7974y
        /* JADX INFO: renamed from: b */
        public C7851I mo4510b(C7851I c7851i) {
            this.f4063c.m37338m(c7851i.f34455a);
            this.f4063c.m37337l(c7851i.f34456b);
            return c7851i;
        }

        @Override // p472z0.InterfaceC7974y
        /* JADX INFO: renamed from: c */
        public long mo4511c() {
            return this.f4062b.m4677x();
        }

        @Override // p472z0.InterfaceC7974y
        /* JADX INFO: renamed from: d */
        public boolean mo4512d(boolean z8) {
            this.f4062b.m4670G(z8);
            return z8;
        }

        @Override // p472z0.InterfaceC7974y
        /* JADX INFO: renamed from: e */
        public InterfaceC7973x[] mo4513e() {
            return this.f4061a;
        }

        public h(InterfaceC7973x[] interfaceC7973xArr, C1036L0 c1036l0, C7948B c7948b) {
            InterfaceC7973x[] interfaceC7973xArr2 = new InterfaceC7973x[interfaceC7973xArr.length + 2];
            this.f4061a = interfaceC7973xArr2;
            System.arraycopy(interfaceC7973xArr, 0, interfaceC7973xArr2, 0, interfaceC7973xArr.length);
            this.f4062b = c1036l0;
            this.f4063c = c7948b;
            interfaceC7973xArr2[interfaceC7973xArr.length] = c1036l0;
            interfaceC7973xArr2[interfaceC7973xArr.length + 1] = c7948b;
        }
    }

    /* JADX INFO: renamed from: I0.D0$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class i {

        /* JADX INFO: renamed from: a */
        public final C7851I f4064a;

        /* JADX INFO: renamed from: b */
        public final long f4065b;

        /* JADX INFO: renamed from: c */
        public final long f4066c;

        /* JADX INFO: renamed from: d */
        public long f4067d;

        private i(C7851I c7851i, long j8, long j9) {
            this.f4064a = c7851i;
            this.f4065b = j8;
            this.f4066c = j9;
        }
    }

    /* JADX INFO: renamed from: I0.D0$j */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class j {

        /* JADX INFO: renamed from: a */
        private Exception f4068a;

        /* JADX INFO: renamed from: b */
        private long f4069b = -9223372036854775807L;

        /* JADX INFO: renamed from: c */
        private long f4070c = -9223372036854775807L;

        public j() {
        }

        /* JADX INFO: renamed from: a */
        public void m4514a() {
            this.f4068a = null;
            this.f4069b = -9223372036854775807L;
            this.f4070c = -9223372036854775807L;
        }

        /* JADX INFO: renamed from: b */
        public boolean m4515b() {
            if (this.f4068a == null) {
                return false;
            }
            return C1020D0.this.m4426h0() || SystemClock.elapsedRealtime() < this.f4070c;
        }

        /* JADX INFO: renamed from: c */
        public void m4516c(Exception exc) throws Exception {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f4068a == null) {
                this.f4068a = exc;
            }
            if (this.f4069b == -9223372036854775807L && !C1020D0.this.m4426h0()) {
                this.f4069b = 200 + jElapsedRealtime;
            }
            long j8 = this.f4069b;
            if (j8 == -9223372036854775807L || jElapsedRealtime < j8) {
                this.f4070c = jElapsedRealtime + 50;
                return;
            }
            Exception exc2 = this.f4068a;
            if (exc2 != exc) {
                exc2.addSuppressed(exc);
            }
            Exception exc3 = this.f4068a;
            m4514a();
            throw exc3;
        }
    }

    /* JADX INFO: renamed from: A0 */
    private boolean m4397A0() {
        g gVar = this.f4032s;
        return gVar != null && gVar.f4057e.f4368j;
    }

    /* JADX INFO: renamed from: F */
    public static /* synthetic */ void m4398F(C1020D0 c1020d0) {
        InterfaceC1037M.f fVar = c1020d0.f4030q;
        if (fVar != null) {
            fVar.mo4598j();
        }
    }

    /* JADX INFO: renamed from: Q */
    private void m4409Q(long j8) {
        C7851I c7851iMo4510b;
        if (m4397A0()) {
            c7851iMo4510b = C7851I.f34452d;
        } else {
            c7851iMo4510b = m4443y0() ? this.f4008b.mo4510b(this.f3980A) : C7851I.f34452d;
            this.f3980A = c7851iMo4510b;
        }
        C7851I c7851i = c7851iMo4510b;
        this.f3981B = m4443y0() ? this.f4008b.mo4512d(this.f3981B) : false;
        this.f4022i.add(new i(c7851i, Math.max(0L, j8), this.f4032s.m4506p(m4423e0())));
        m4442x0(j8);
        InterfaceC1037M.f fVar = this.f4030q;
        if (fVar != null) {
            fVar.mo4594f(this.f3981B);
        }
    }

    /* JADX INFO: renamed from: R */
    private long m4410R(long j8) {
        while (!this.f4022i.isEmpty() && j8 >= ((i) this.f4022i.getFirst()).f4066c) {
            this.f4039z = (i) this.f4022i.remove();
        }
        i iVar = this.f4039z;
        long j9 = j8 - iVar.f4066c;
        long jM406l0 = AbstractC0144e0.m406l0(j9, iVar.f4064a.f34455a);
        if (!this.f4022i.isEmpty()) {
            i iVar2 = this.f4039z;
            return iVar2.f4065b + jM406l0 + iVar2.f4067d;
        }
        long jMo4509a = this.f4008b.mo4509a(j9);
        i iVar3 = this.f4039z;
        long j10 = iVar3.f4065b + jMo4509a;
        iVar3.f4067d = jMo4509a - jM406l0;
        return j10;
    }

    /* JADX INFO: renamed from: S */
    private long m4411S(long j8) {
        long jMo4511c = this.f4008b.mo4511c();
        long jM4506p = j8 + this.f4032s.m4506p(jMo4511c);
        long j9 = this.f4017f0;
        if (jMo4511c > j9) {
            long jM4506p2 = this.f4032s.m4506p(jMo4511c - j9);
            this.f4017f0 = jMo4511c;
            m4424f0(jM4506p2);
        }
        return jM4506p;
    }

    /* JADX INFO: renamed from: T */
    private InterfaceC1098v m4412T(InterfaceC1100w.g gVar) throws InterfaceC1037M.e {
        try {
            return this.f4034u.mo4866o(gVar);
        } catch (InterfaceC1100w.e e9) {
            InterfaceC1037M.e eVar = new InterfaceC1037M.e(0, gVar.f4360b, gVar.f4361c, gVar.f4359a, gVar.f4364f, this.f4032s.f4053a, gVar.f4363e, e9);
            InterfaceC1037M.f fVar = this.f4030q;
            if (fVar == null) {
                throw eVar;
            }
            fVar.mo4595g(eVar);
            throw eVar;
        }
    }

    /* JADX INFO: renamed from: U */
    private InterfaceC1098v m4413U() throws InterfaceC1037M.e {
        try {
            return m4412T(this.f4032s.f4057e);
        } catch (InterfaceC1037M.e e9) {
            int iMax = this.f4032s.f4057e.f4364f;
            int iM4420b0 = m4420b0();
            int i8 = this.f4032s.f4056d != -1 ? this.f4032s.f4056d : 1;
            while (iMax > iM4420b0) {
                iMax = Math.max(iM4420b0, iMax / 2);
                int i9 = iMax % i8;
                if (i9 != 0) {
                    iMax += i8 - i9;
                }
                InterfaceC1100w.g gVarM4938l = this.f4032s.f4057e.m4926a().m4941o(iMax).m4938l();
                try {
                    InterfaceC1098v interfaceC1098vM4412T = m4412T(gVarM4938l);
                    this.f4032s = this.f4032s.m4505o(gVarM4938l);
                    return interfaceC1098vM4412T;
                } catch (InterfaceC1037M.e e10) {
                    e9.addSuppressed(e10);
                }
            }
            m4430l0();
            throw e9;
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00e3  */
    /* JADX INFO: renamed from: V */
    private void m4414V(long j8) throws Exception {
        InterfaceC1037M.f fVar;
        if (this.f3996Q == null || this.f4027n.m4515b()) {
            return;
        }
        int iRemaining = this.f3996Q.remaining();
        boolean z8 = true;
        try {
            boolean zMo4754t = this.f4036w.mo4754t(this.f3996Q, this.f3995P, j8);
            this.f4011c0 = SystemClock.elapsedRealtime();
            this.f4027n.m4514a();
            if (this.f4036w.mo4747m()) {
                if (this.f3985F > 0) {
                    this.f4015e0 = false;
                }
                if (this.f4000U && (fVar = this.f4030q) != null && !zMo4754t && !this.f4015e0) {
                    fVar.mo4596h();
                }
            }
            int iRemaining2 = iRemaining - this.f3996Q.remaining();
            if (this.f4032s.m4508r()) {
                this.f3984E += (long) iRemaining2;
            }
            if (zMo4754t) {
                if (!this.f4032s.m4508r()) {
                    AbstractC1315o.m5667u(this.f3996Q == this.f3994O);
                    this.f3985F += (((long) this.f3986G) * ((long) this.f3995P)) - this.f3988I;
                    this.f3988I = 0L;
                }
                this.f3996Q = null;
                return;
            }
            if (this.f4032s.m4508r() || iRemaining2 <= 0) {
                return;
            }
            AbstractC1315o.m5667u(this.f3987H > 0);
            long jM413n1 = AbstractC0144e0.m413n1(this.f3987H - this.f3996Q.remaining(), ((long) this.f3995P) * ((long) this.f3986G), this.f3987H, RoundingMode.CEILING);
            this.f3985F += jM413n1 - this.f3988I;
            this.f3988I = jM413n1;
        } catch (InterfaceC1098v.b e9) {
            if (!e9.f4301o) {
                z8 = false;
            } else if (m4423e0() <= 0) {
                if (this.f4036w.mo4747m()) {
                    m4430l0();
                } else {
                    z8 = false;
                }
            }
            InterfaceC1037M.h hVar = new InterfaceC1037M.h(e9.f4300n, this.f4032s.f4053a, z8);
            InterfaceC1037M.f fVar2 = this.f4030q;
            if (fVar2 != null) {
                fVar2.mo4595g(hVar);
            }
            if (e9.f4301o) {
                throw hVar;
            }
            this.f4027n.m4516c(hVar);
        }
    }

    /* JADX INFO: renamed from: W */
    private boolean m4415W() throws Exception {
        ByteBuffer byteBuffer;
        if (!this.f4033t.m37397f()) {
            m4414V(Long.MIN_VALUE);
            return this.f3996Q == null;
        }
        this.f4033t.m37398h();
        m4434p0(Long.MIN_VALUE);
        return this.f4033t.m37396e() && ((byteBuffer = this.f3996Q) == null || !byteBuffer.hasRemaining());
    }

    /* JADX INFO: renamed from: X */
    private static int m4416X(Context context) {
        return m4437s0(context.getDeviceId());
    }

    /* JADX INFO: renamed from: Y */
    private InterfaceC1100w.c m4417Y(C7889x c7889x) {
        return m4418Z(c7889x, -1);
    }

    /* JADX INFO: renamed from: Z */
    private InterfaceC1100w.c m4418Z(C7889x c7889x, int i8) {
        return new InterfaceC1100w.c.a(c7889x).m4908l(this.f4037x).m4910n(this.f4010c).m4912p(this.f4023j).m4911o(this.f4024k != 0).m4915s(this.f4005Z).m4909m(this.f4002W).m4913q(this.f4009b0).m4914r(i8).m4916t(this.f4007a0).m4907k();
    }

    /* JADX INFO: renamed from: a0 */
    static int m4419a0(int i8, ByteBuffer byteBuffer) {
        if (i8 == 20) {
            return AbstractC0237j.m930h(byteBuffer);
        }
        if (i8 != 30) {
            switch (i8) {
                case 5:
                case 6:
                    break;
                case 7:
                case 8:
                    break;
                case DateTimeConstants.SEPTEMBER /* 9 */:
                    int iM13863m = AbstractC2998M.m13863m(AbstractC0144e0.m352Q(byteBuffer, byteBuffer.position()));
                    if (iM13863m != -1) {
                        return iM13863m;
                    }
                    throw new IllegalArgumentException();
                case DateTimeConstants.OCTOBER /* 10 */:
                    return 1024;
                case DateTimeConstants.NOVEMBER /* 11 */:
                case DateTimeConstants.DECEMBER /* 12 */:
                    return 2048;
                default:
                    switch (i8) {
                        case 14:
                            int iM13883b = AbstractC3013b.m13883b(byteBuffer);
                            if (iM13883b == -1) {
                                return 0;
                            }
                            return AbstractC3013b.m13890i(byteBuffer, iM13883b) * 16;
                        case 15:
                            return 512;
                        case 16:
                            return 1024;
                        case 17:
                            return AbstractC3015c.m13900f(byteBuffer);
                        case 18:
                            break;
                        default:
                            throw new IllegalStateException("Unexpected audio encoding: " + i8);
                    }
                    break;
            }
            return AbstractC3013b.m13886e(byteBuffer);
        }
        return AbstractC3030q.m13994j(byteBuffer);
    }

    /* JADX INFO: renamed from: b0 */
    private int m4420b0() {
        int iM14006b;
        if (AbstractC0144e0.m345M0(this.f4032s.f4057e.f4359a)) {
            iM14006b = this.f4032s.f4057e.f4360b * this.f4032s.f4056d;
        } else if (this.f4032s.f4053a.f34887k != -1) {
            iM14006b = this.f4032s.f4053a.f34887k / 8;
        } else {
            iM14006b = AbstractC3035v.m14006b(this.f4032s.f4057e.f4359a);
            if (iM14006b == -2147483647) {
                iM14006b = 1000000;
            }
        }
        return Math.max(iM14006b, AudioTrack.getMinBufferSize(this.f4032s.f4057e.f4360b, this.f4032s.f4057e.f4361c, this.f4032s.f4057e.f4359a));
    }

    /* JADX INFO: renamed from: c0 */
    private static int m4421c0(int i8) {
        int iM14006b = AbstractC3035v.m14006b(i8);
        AbstractC1315o.m5667u(iM14006b != -2147483647);
        return iM14006b;
    }

    /* JADX INFO: renamed from: d0 */
    private long m4422d0() {
        return this.f4032s.m4508r() ? this.f3982C / ((long) this.f4032s.f4055c) : this.f3983D;
    }

    /* JADX INFO: renamed from: e0 */
    private long m4423e0() {
        return this.f4032s.m4508r() ? AbstractC0144e0.m405l(this.f3984E, this.f4032s.f4056d) : this.f3985F;
    }

    /* JADX INFO: renamed from: f0 */
    private void m4424f0(long j8) {
        this.f4019g0 += j8;
        if (this.f4021h0 == null) {
            this.f4021h0 = new Handler(Looper.myLooper());
        }
        this.f4021h0.removeCallbacksAndMessages(null);
        this.f4021h0.postDelayed(new Runnable() { // from class: I0.C0
            @Override // java.lang.Runnable
            public final void run() {
                this.f3977n.m4432n0();
            }
        }, 100L);
    }

    /* JADX INFO: renamed from: g0 */
    private boolean m4425g0(long j8) {
        return j8 > AbstractC0144e0.m330F(this.f4036w.mo4744j(), ((InterfaceC1098v) AbstractC1315o.m5662p(this.f4036w)).mo4749o());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public boolean m4426h0() {
        return this.f4034u.mo4865n();
    }

    /* JADX INFO: renamed from: i0 */
    private boolean m4427i0() {
        if (this.f4026m.m4515b()) {
            return false;
        }
        this.f4036w = m4413U();
        c cVar = new c(this.f4032s.f4057e);
        this.f4025l = cVar;
        this.f4036w.mo4748n(cVar);
        ExoPlayer.InterfaceC3842a interfaceC3842a = this.f4028o;
        if (interfaceC3842a != null) {
            interfaceC3842a.mo19131G(this.f4036w.mo4747m());
        }
        if (this.f4036w.mo4747m() && this.f4032s.f4057e.f4369k) {
            this.f4036w.mo4742h(this.f4032s.f4053a.f34869O, this.f4032s.f4053a.f34870P);
        }
        C0767G1 c0767g1 = this.f4029p;
        if (c0767g1 != null) {
            this.f4036w.mo4743i(c0767g1);
        }
        m4441w0();
        int i8 = this.f4004Y.f34756a;
        if (i8 != 0) {
            this.f4036w.mo4752r(i8);
            this.f4036w.mo4745k(this.f4004Y.f34757b);
        }
        AudioDeviceInfo audioDeviceInfo = this.f4005Z;
        if (audioDeviceInfo != null) {
            this.f4036w.setPreferredDevice(audioDeviceInfo);
        }
        this.f3990K = true;
        int audioSessionId = this.f4036w.getAudioSessionId();
        boolean z8 = audioSessionId != this.f4002W;
        this.f4002W = audioSessionId;
        InterfaceC1037M.f fVar = this.f4030q;
        if (fVar != null) {
            fVar.mo4592d(this.f4032s.m4504n());
            if (z8) {
                this.f4003X = true;
                g gVar = this.f4032s;
                this.f4032s = gVar.m4505o(gVar.f4057e.m4926a().m4940n(this.f4002W).m4938l());
                g gVar2 = this.f4031r;
                if (gVar2 != null) {
                    this.f4031r = gVar2.m4505o(gVar2.f4057e.m4926a().m4940n(this.f4002W).m4938l());
                }
                this.f4030q.mo4593e(this.f4002W);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: j0 */
    private boolean m4428j0() {
        return this.f4036w != null;
    }

    /* JADX INFO: renamed from: k0 */
    private void m4429k0() {
        if (this.f4035v != null || this.f4006a == null) {
            return;
        }
        InterfaceC1100w.f fVar = new InterfaceC1100w.f() { // from class: I0.B0
            @Override // p073I0.InterfaceC1100w.f
            /* JADX INFO: renamed from: a */
            public final void mo4396a() {
                C1020D0.m4398F(this.f3972a);
            }
        };
        this.f4035v = fVar;
        this.f4034u.mo4862k(fVar);
    }

    /* JADX INFO: renamed from: l0 */
    private void m4430l0() {
        if (this.f4032s.f4057e.f4363e) {
            this.f4013d0 = true;
        }
    }

    /* JADX INFO: renamed from: m0 */
    private ByteBuffer m4431m0(ByteBuffer byteBuffer) {
        if (this.f4032s.m4508r()) {
            int iM330F = (int) AbstractC0144e0.m330F(AbstractC0144e0.m365W0(20L), this.f4032s.f4057e.f4360b);
            long jM4423e0 = m4423e0();
            if (jM4423e0 < iM330F) {
                return AbstractC1034K0.m4607a(byteBuffer, this.f4032s.f4057e.f4359a, this.f4032s.f4056d, (int) jM4423e0, iM330F);
            }
        }
        return byteBuffer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public void m4432n0() {
        if (this.f4019g0 >= 300000) {
            this.f4030q.mo4590b();
            this.f4019g0 = 0L;
        }
    }

    /* JADX INFO: renamed from: o0 */
    private void m4433o0() {
        if (this.f3998S) {
            return;
        }
        this.f3998S = true;
        if (this.f4036w.mo4747m()) {
            this.f3999T = false;
        }
        this.f4036w.stop();
    }

    /* JADX INFO: renamed from: p0 */
    private void m4434p0(long j8) throws Exception {
        m4414V(j8);
        if (this.f3996Q != null) {
            return;
        }
        if (!this.f4033t.m37397f()) {
            ByteBuffer byteBuffer = this.f3994O;
            if (byteBuffer != null) {
                m4440v0(byteBuffer);
                m4414V(j8);
                return;
            }
            return;
        }
        while (!this.f4033t.m37396e()) {
            do {
                ByteBuffer byteBufferM37395d = this.f4033t.m37395d();
                if (byteBufferM37395d.hasRemaining()) {
                    m4440v0(byteBufferM37395d);
                    m4414V(j8);
                } else {
                    ByteBuffer byteBuffer2 = this.f3994O;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    } else {
                        this.f4033t.m37399i(this.f3994O);
                    }
                }
            } while (this.f3996Q == null);
            return;
        }
    }

    /* JADX INFO: renamed from: q0 */
    private void m4435q0() {
        if (this.f4032s != null) {
            g gVar = this.f4031r;
            if (gVar != null) {
                this.f4032s = gVar;
                this.f4031r = null;
            }
            try {
                this.f4032s = this.f4032s.m4505o(this.f4034u.mo4863l(m4417Y(this.f4032s.f4054b)));
            } catch (InterfaceC1100w.b e9) {
                throw new IllegalStateException(new InterfaceC1037M.d(e9, this.f4032s.f4053a));
            }
        }
        flush();
    }

    /* JADX INFO: renamed from: r0 */
    private void m4436r0() {
        this.f3982C = 0L;
        this.f3983D = 0L;
        this.f3984E = 0L;
        this.f3985F = 0L;
        this.f4015e0 = false;
        this.f3986G = 0;
        this.f3987H = 0;
        this.f3988I = 0L;
        this.f4039z = new i(this.f3980A, 0L, 0L);
        this.f3991L = 0L;
        this.f4038y = null;
        this.f4022i.clear();
        this.f3994O = null;
        this.f3995P = 0;
        this.f3996Q = null;
        this.f3998S = false;
        this.f3997R = false;
        this.f3999T = false;
        this.f4014e.m4720q();
        m4442x0(-9223372036854775807L);
    }

    /* JADX INFO: renamed from: s0 */
    private static int m4437s0(int i8) {
        if (i8 == 0 || i8 == -1) {
            return -1;
        }
        return i8;
    }

    /* JADX INFO: renamed from: t0 */
    private void m4438t0() {
        if (m4428j0()) {
            this.f4036w.mo4738d(this.f3980A);
            this.f3980A = this.f4036w.mo4739e();
        }
    }

    /* JADX INFO: renamed from: u0 */
    private void m4439u0(C7851I c7851i) {
        i iVar = new i(c7851i, -9223372036854775807L, -9223372036854775807L);
        if (m4428j0()) {
            this.f4038y = iVar;
        } else {
            this.f4039z = iVar;
        }
    }

    /* JADX INFO: renamed from: v0 */
    private void m4440v0(ByteBuffer byteBuffer) {
        AbstractC1315o.m5667u(this.f3996Q == null);
        if (byteBuffer.hasRemaining()) {
            this.f3996Q = m4431m0(byteBuffer);
        }
    }

    /* JADX INFO: renamed from: w0 */
    private void m4441w0() {
        if (m4428j0()) {
            this.f4036w.mo4740f(this.f3993N);
        }
    }

    /* JADX INFO: renamed from: x0 */
    private void m4442x0(long j8) {
        long jM36862o;
        this.f4033t = this.f4032s.f4058f;
        if (j8 == -9223372036854775807L) {
            jM36862o = 0;
        } else {
            jM36862o = j8 - this.f3992M;
            if (this.f4032s.f4059g != AbstractC7856N.f34488a && this.f4032s.f4060h != null) {
                AbstractC7856N.b bVar = new AbstractC7856N.b();
                this.f4032s.f4059g.mo2860h(this.f4032s.f4060h, bVar);
                jM36862o += bVar.m36862o();
            }
        }
        this.f4033t.m37394b(new InterfaceC7973x.c.a().m37409g(this.f4032s.f4059g).m37407e(this.f4032s.f4060h).m37408f(jM36862o).m37406d());
    }

    /* JADX INFO: renamed from: y0 */
    private boolean m4443y0() {
        return (this.f4009b0 || !this.f4032s.m4508r() || m4444z0(this.f4032s.f4053a.f34868N)) ? false : true;
    }

    /* JADX INFO: renamed from: z0 */
    private boolean m4444z0(int i8) {
        return this.f4010c && AbstractC0144e0.m343L0(i8);
    }

    @Override // p073I0.InterfaceC1037M
    /* JADX INFO: renamed from: A */
    public void mo4445A(int i8) {
        int iM4437s0 = m4437s0(i8);
        if (this.f4007a0 == iM4437s0) {
            return;
        }
        this.f4007a0 = iM4437s0;
        m4435q0();
    }

    @Override // p073I0.InterfaceC1037M
    /* JADX INFO: renamed from: B */
    public boolean mo4446B(ByteBuffer byteBuffer, long j8, int i8) throws Exception {
        ByteBuffer byteBuffer2 = this.f3994O;
        boolean z8 = true;
        AbstractC1315o.m5650d(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.f4031r != null) {
            if (!m4415W()) {
                return false;
            }
            InterfaceC1098v interfaceC1098v = this.f4036w;
            if (interfaceC1098v == null || interfaceC1098v.mo4751q(this.f4032s.f4057e, m4417Y(this.f4031r.f4054b), this.f4031r.f4057e)) {
                this.f4032s = this.f4031r;
                this.f4031r = null;
                InterfaceC1098v interfaceC1098v2 = this.f4036w;
                if (interfaceC1098v2 != null && interfaceC1098v2.mo4747m() && this.f4032s.f4057e.f4369k) {
                    this.f4036w.mo4753s();
                    this.f4036w.mo4742h(this.f4032s.f4053a.f34869O, this.f4032s.f4053a.f34870P);
                    this.f4015e0 = true;
                }
            } else {
                m4433o0();
                if (mo4463n()) {
                    return false;
                }
                flush();
            }
            m4409Q(j8);
        }
        if (!m4428j0()) {
            try {
                if (!m4427i0()) {
                    return false;
                }
            } catch (InterfaceC1037M.e e9) {
                if (e9.f4168o) {
                    throw e9;
                }
                this.f4026m.m4516c(e9);
                return false;
            }
        }
        this.f4026m.m4514a();
        if (this.f3990K) {
            this.f3991L = Math.max(0L, j8);
            this.f3989J = false;
            this.f3990K = false;
            if (m4397A0()) {
                m4438t0();
            }
            m4409Q(j8);
            if (this.f4000U) {
                mo4456g();
            }
        }
        if (this.f3994O == null) {
            AbstractC1315o.m5650d(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            if (!this.f4032s.m4508r() && this.f3986G == 0) {
                int iM4419a0 = m4419a0(this.f4032s.f4057e.f4359a, byteBuffer);
                this.f3986G = iM4419a0;
                if (iM4419a0 == 0) {
                    return true;
                }
            }
            if (this.f4038y != null) {
                if (!m4415W()) {
                    return false;
                }
                m4409Q(j8);
                this.f4038y = null;
            }
            long jM4507q = this.f3991L + this.f4032s.m4507q(m4422d0() - this.f4014e.m4719p());
            if (!this.f3989J && Math.abs(jM4507q - j8) > 200000) {
                InterfaceC1037M.f fVar = this.f4030q;
                if (fVar != null) {
                    fVar.mo4595g(new InterfaceC1037M.g(j8, jM4507q));
                }
                this.f3989J = true;
            }
            if (this.f3989J) {
                if (!m4415W()) {
                    return false;
                }
                long j9 = j8 - jM4507q;
                this.f3991L += j9;
                this.f3989J = false;
                m4409Q(j8);
                InterfaceC1037M.f fVar2 = this.f4030q;
                if (fVar2 != null && j9 != 0) {
                    fVar2.mo4599k();
                }
            }
            if (this.f4032s.m4508r()) {
                this.f3982C += (long) byteBuffer.remaining();
            } else {
                this.f3983D += ((long) this.f3986G) * ((long) i8);
            }
            this.f3994O = byteBuffer;
            this.f3995P = i8;
            this.f3987H = byteBuffer.remaining();
            this.f3988I = 0L;
        } else {
            z8 = true;
        }
        m4434p0(j8);
        if (!this.f3994O.hasRemaining()) {
            this.f3994O = null;
            this.f3995P = 0;
            return z8;
        }
        if (!this.f4036w.mo4746l()) {
            return false;
        }
        AbstractC0172u.m613h("DefaultAudioSink", "Resetting stalled audio output");
        flush();
        return z8;
    }

    @Override // p073I0.InterfaceC1037M
    /* JADX INFO: renamed from: C */
    public void mo4447C(InterfaceC1037M.b bVar) throws InterfaceC1037M.d {
        C7889x c7889xM37104U;
        int i8;
        C7971v c7971v;
        int iM421q0;
        m4429k0();
        C7889x c7889x = bVar.f4150a;
        if ("audio/raw".equals(c7889x.f34893q)) {
            AbstractC1315o.m5650d(AbstractC0144e0.m345M0(c7889x.f34868N));
            int iM421q1 = AbstractC0144e0.m421q0(c7889x.f34868N, c7889x.f34865K);
            AbstractC1451w.a aVar = new AbstractC1451w.a();
            aVar.m6737j(this.f4020h);
            if (m4444z0(c7889x.f34868N)) {
                aVar.mo6354a(this.f4018g);
            } else {
                aVar.mo6354a(this.f4016f);
                aVar.m6736i(this.f4008b.mo4513e());
            }
            C7971v c7971v2 = new C7971v(aVar.m6738k());
            if (c7971v2.equals(this.f4033t)) {
                c7971v2 = this.f4033t;
            }
            this.f4014e.m4721r(c7889x.f34869O, c7889x.f34870P);
            this.f4012d.m4950p(bVar.f4152c);
            try {
                InterfaceC7973x.b bVarM37393a = c7971v2.m37393a(new InterfaceC7973x.b(c7889x));
                c7889xM37104U = c7889x.m37038b().m37135z0(bVarM37393a.f35320c).m37096H0(bVarM37393a.f35318a).m37108Y(bVarM37393a.f35319b).m37109Z(bVarM37393a.f35319b == c7889x.f34865K ? c7889x.f34866L : -1).m37104U();
                c7971v = c7971v2;
                iM421q0 = AbstractC0144e0.m421q0(bVarM37393a.f35320c, bVarM37393a.f35319b);
                i8 = iM421q1;
            } catch (InterfaceC7973x.d e9) {
                throw new InterfaceC1037M.d(e9, c7889x);
            }
        } else {
            c7889xM37104U = c7889x;
            i8 = -1;
            c7971v = new C7971v(AbstractC1451w.m6715B());
            iM421q0 = -1;
        }
        int i9 = bVar.f4151b;
        InterfaceC1100w.c cVarM4418Z = m4418Z(c7889xM37104U, i9 != 0 ? i9 : -1);
        try {
            InterfaceC1100w.g gVarMo4863l = this.f4034u.mo4863l(cVarM4418Z);
            if (gVarMo4863l.f4359a == 0) {
                throw new InterfaceC1037M.d("Invalid output encoding (isOffload=" + gVarMo4863l.f4363e + ")", cVarM4418Z.f4330a);
            }
            if (gVarMo4863l.f4361c == 0) {
                throw new InterfaceC1037M.d("Invalid output channel config (isOffload=" + gVarMo4863l.f4363e + ")", cVarM4418Z.f4330a);
            }
            this.f4013d0 = false;
            AbstractC7856N abstractC7856N = bVar.f4153d;
            InterfaceC2039G.b bVar2 = bVar.f4154e;
            g gVar = new g(c7889x, c7889xM37104U, i8, iM421q0, gVarMo4863l, c7971v, abstractC7856N, bVar2 != null ? bVar2.f8606a : null);
            if (m4428j0()) {
                this.f4031r = gVar;
            } else {
                this.f4032s = gVar;
            }
        } catch (InterfaceC1100w.b e10) {
            throw new InterfaceC1037M.d(e10, c7889x);
        }
    }

    @Override // p073I0.InterfaceC1037M
    /* JADX INFO: renamed from: D */
    public void mo4448D(InterfaceC1100w interfaceC1100w) {
        if (interfaceC1100w.equals(this.f4034u)) {
            return;
        }
        this.f4034u.mo4858b();
        this.f4034u = interfaceC1100w;
        InterfaceC1100w.f fVar = this.f4035v;
        if (fVar != null) {
            interfaceC1100w.mo4862k(fVar);
        }
        m4435q0();
    }

    @Override // p073I0.InterfaceC1037M
    /* JADX INFO: renamed from: E */
    public void mo4449E(boolean z8) {
        this.f3981B = z8;
        m4439u0(m4397A0() ? C7851I.f34452d : this.f3980A);
    }

    @Override // p073I0.InterfaceC1037M
    /* JADX INFO: renamed from: a */
    public boolean mo4450a(C7889x c7889x) {
        return mo4472w(c7889x) != 0;
    }

    @Override // p073I0.InterfaceC1037M
    /* JADX INFO: renamed from: b */
    public void mo4451b() {
        this.f4034u.mo4858b();
    }

    @Override // p073I0.InterfaceC1037M
    /* JADX INFO: renamed from: c */
    public boolean mo4452c() {
        if (m4428j0()) {
            return this.f3997R && !mo4463n();
        }
        return true;
    }

    @Override // p073I0.InterfaceC1037M
    /* JADX INFO: renamed from: d */
    public void mo4453d(C7851I c7851i) {
        if (m4397A0()) {
            this.f3980A = c7851i;
            m4438t0();
        } else {
            C7851I c7851i2 = new C7851I(AbstractC0144e0.m414o(c7851i.f34455a, 0.1f, 8.0f), AbstractC0144e0.m414o(c7851i.f34456b, 0.1f, 8.0f));
            this.f3980A = c7851i2;
            m4439u0(c7851i2);
        }
    }

    @Override // p073I0.InterfaceC1037M
    /* JADX INFO: renamed from: e */
    public C7851I mo4454e() {
        return this.f3980A;
    }

    @Override // p073I0.InterfaceC1037M
    /* JADX INFO: renamed from: f */
    public void mo4455f(float f9) {
        if (this.f3993N != f9) {
            this.f3993N = f9;
            m4441w0();
        }
    }

    @Override // p073I0.InterfaceC1037M
    public void flush() {
        if (m4428j0()) {
            m4436r0();
            this.f4025l = null;
            g gVar = this.f4031r;
            if (gVar != null) {
                this.f4032s = gVar;
                this.f4031r = null;
            }
            this.f4036w.mo4737b();
            this.f4036w = null;
        }
        this.f4027n.m4514a();
        this.f4026m.m4514a();
        this.f4017f0 = 0L;
        this.f4019g0 = 0L;
        Handler handler = this.f4021h0;
        if (handler != null) {
            ((Handler) AbstractC1315o.m5662p(handler)).removeCallbacksAndMessages(null);
        }
    }

    @Override // p073I0.InterfaceC1037M
    /* JADX INFO: renamed from: g */
    public void mo4456g() {
        this.f4000U = true;
        if (m4428j0()) {
            this.f4036w.mo4741g();
        }
    }

    @Override // p073I0.InterfaceC1037M
    /* JADX INFO: renamed from: h */
    public void mo4457h(int i8, int i9) {
        g gVar;
        InterfaceC1098v interfaceC1098v = this.f4036w;
        if (interfaceC1098v == null || !interfaceC1098v.mo4747m() || (gVar = this.f4032s) == null || !gVar.f4057e.f4369k) {
            return;
        }
        this.f4036w.mo4742h(i8, i9);
    }

    @Override // p073I0.InterfaceC1037M
    /* JADX INFO: renamed from: i */
    public void mo4458i(C0767G1 c0767g1) {
        this.f4029p = c0767g1;
    }

    @Override // p073I0.InterfaceC1037M
    /* JADX INFO: renamed from: j */
    public void mo4459j(InterfaceC0149h interfaceC0149h) {
        this.f4034u.mo4861j(interfaceC0149h);
    }

    @Override // p073I0.InterfaceC1037M
    /* JADX INFO: renamed from: k */
    public void mo4460k(C7869d c7869d) {
        if (this.f4037x.equals(c7869d)) {
            return;
        }
        this.f4037x = c7869d;
        if (this.f4009b0) {
            return;
        }
        m4435q0();
    }

    @Override // p073I0.InterfaceC1037M
    /* JADX INFO: renamed from: l */
    public void mo4461l(InterfaceC1037M.f fVar) {
        this.f4030q = fVar;
    }

    @Override // p073I0.InterfaceC1037M
    /* JADX INFO: renamed from: m */
    public void mo4462m() {
        if (!this.f3997R && m4428j0() && m4415W()) {
            m4433o0();
            this.f3997R = true;
        }
    }

    @Override // p073I0.InterfaceC1037M
    /* JADX INFO: renamed from: n */
    public boolean mo4463n() {
        if (m4428j0()) {
            return !(Build.VERSION.SDK_INT >= 29 && this.f4036w.mo4747m() && this.f3999T) && m4425g0(m4423e0());
        }
        return false;
    }

    @Override // p073I0.InterfaceC1037M
    /* JADX INFO: renamed from: o */
    public void mo4464o(int i8) {
        if (this.f4003X) {
            if (this.f4002W != i8) {
                return;
            } else {
                this.f4003X = false;
            }
        }
        if (this.f4002W != i8) {
            this.f4002W = i8;
            this.f4001V = i8 != 0;
            m4435q0();
        }
    }

    @Override // p073I0.InterfaceC1037M
    /* JADX INFO: renamed from: p */
    public long mo4465p() {
        if (m4428j0()) {
            return this.f4032s.m4508r() ? this.f4032s.m4506p(this.f4036w.mo4750p()) : AbstractC0144e0.m413n1(this.f4036w.mo4750p(), 1000000L, m4421c0(this.f4032s.f4057e.f4359a), RoundingMode.DOWN);
        }
        return -9223372036854775807L;
    }

    @Override // p073I0.InterfaceC1037M
    public void pause() {
        this.f4000U = false;
        if (m4428j0()) {
            this.f4036w.pause();
        }
    }

    @Override // p073I0.InterfaceC1037M
    /* JADX INFO: renamed from: q */
    public C1094t mo4466q(C7889x c7889x) {
        if (this.f4013d0) {
            return C1094t.f4273d;
        }
        InterfaceC1100w.d dVarMo4864m = this.f4034u.mo4864m(m4417Y(c7889x));
        return new C1094t.b().m4842e(dVarMo4864m.f4351a).m4843f(dVarMo4864m.f4352b).m4844g(dVarMo4864m.f4353c).m4841d();
    }

    @Override // p073I0.InterfaceC1037M
    /* JADX INFO: renamed from: r */
    public void mo4467r(int i8) {
        AbstractC1315o.m5667u(Build.VERSION.SDK_INT >= 29);
        this.f4024k = i8;
    }

    @Override // p073I0.InterfaceC1037M
    public void reset() {
        flush();
        AbstractC1435h0 it = this.f4020h.iterator();
        while (it.hasNext()) {
            ((InterfaceC7973x) it.next()).reset();
        }
        this.f4016f.reset();
        this.f4018g.reset();
        C7971v c7971v = this.f4033t;
        if (c7971v != null) {
            c7971v.m37400j();
        }
        this.f4000U = false;
        this.f4013d0 = false;
    }

    @Override // p073I0.InterfaceC1037M
    /* JADX INFO: renamed from: s */
    public long mo4468s(boolean z8) {
        if (!m4428j0() || this.f3990K) {
            return Long.MIN_VALUE;
        }
        return m4411S(m4410R(Math.min(this.f4036w.mo4744j(), this.f4032s.m4506p(m4423e0()))));
    }

    @Override // p073I0.InterfaceC1037M
    public void setPreferredDevice(AudioDeviceInfo audioDeviceInfo) {
        this.f4005Z = audioDeviceInfo;
        InterfaceC1098v interfaceC1098v = this.f4036w;
        if (interfaceC1098v != null) {
            interfaceC1098v.setPreferredDevice(audioDeviceInfo);
        }
    }

    @Override // p073I0.InterfaceC1037M
    /* JADX INFO: renamed from: t */
    public void mo4469t() {
        if (this.f4009b0) {
            this.f4009b0 = false;
            m4435q0();
        }
    }

    @Override // p073I0.InterfaceC1037M
    /* JADX INFO: renamed from: u */
    public void mo4470u(long j8) {
        this.f3992M = j8;
    }

    @Override // p073I0.InterfaceC1037M
    /* JADX INFO: renamed from: v */
    public void mo4471v() {
        this.f3989J = true;
    }

    @Override // p073I0.InterfaceC1037M
    /* JADX INFO: renamed from: w */
    public int mo4472w(C7889x c7889x) {
        boolean z8;
        if (AbstractC0144e0.m345M0(c7889x.f34868N)) {
            boolean zM4444z0 = m4444z0(c7889x.f34868N);
            if (!zM4444z0 || c7889x.f34868N == 4) {
                z8 = false;
            } else {
                c7889x = c7889x.m37038b().m37135z0(4).m37104U();
                z8 = true;
            }
            if (!zM4444z0 && c7889x.f34868N != 2) {
                c7889x = c7889x.m37038b().m37135z0(2).m37104U();
                z8 = true;
            }
        } else {
            z8 = false;
        }
        int i8 = this.f4034u.mo4864m(m4417Y(c7889x)).f4354d;
        if (i8 == 1) {
            return 1;
        }
        if (i8 != 2) {
            return 0;
        }
        return z8 ? 1 : 2;
    }

    @Override // p073I0.InterfaceC1037M
    /* JADX INFO: renamed from: x */
    public void mo4473x(C7874i c7874i) {
        if (this.f4004Y.equals(c7874i)) {
            return;
        }
        int i8 = c7874i.f34756a;
        float f9 = c7874i.f34757b;
        InterfaceC1098v interfaceC1098v = this.f4036w;
        if (interfaceC1098v != null) {
            if (this.f4004Y.f34756a != i8) {
                interfaceC1098v.mo4752r(i8);
            }
            if (i8 != 0) {
                this.f4036w.mo4745k(f9);
            }
        }
        this.f4004Y = c7874i;
    }

    @Override // p073I0.InterfaceC1037M
    /* JADX INFO: renamed from: y */
    public void mo4474y() {
        AbstractC1315o.m5667u(this.f4001V);
        if (this.f4009b0) {
            return;
        }
        this.f4009b0 = true;
        m4435q0();
    }

    @Override // p073I0.InterfaceC1037M
    /* JADX INFO: renamed from: z */
    public C1064e mo4475z() {
        InterfaceC1100w interfaceC1100w = this.f4034u;
        if (interfaceC1100w instanceof C1097u0) {
            return ((C1097u0) interfaceC1100w).m4859e();
        }
        return null;
    }

    private C1020D0(f fVar) {
        this.f4006a = fVar.f4043a == null ? null : fVar.f4043a.getApplicationContext();
        this.f4037x = C7869d.f34733i;
        this.f4008b = fVar.f4045c;
        this.f4010c = fVar.f4046d;
        this.f4023j = fVar.f4047e;
        this.f4024k = 0;
        this.f4034u = fVar.f4050h;
        C1101w0 c1101w0 = new C1101w0();
        this.f4012d = c1101w0;
        C1047R0 c1047r0 = new C1047R0();
        this.f4014e = c1047r0;
        this.f4016f = new C7949C();
        this.f4018g = new C1046Q0();
        this.f4020h = AbstractC1451w.m6717D(c1047r0, c1101w0);
        this.f3993N = 1.0f;
        this.f4002W = 0;
        this.f4004Y = new C7874i(0, 0.0f);
        C7851I c7851i = C7851I.f34452d;
        this.f4039z = new i(c7851i, 0L, 0L);
        this.f3980A = c7851i;
        this.f3981B = false;
        this.f4022i = new ArrayDeque();
        this.f4026m = new j();
        this.f4027n = new j();
        this.f4028o = fVar.f4052j;
        this.f4007a0 = (Build.VERSION.SDK_INT < 34 || fVar.f4043a == null) ? -1 : m4416X(fVar.f4043a);
    }
}
