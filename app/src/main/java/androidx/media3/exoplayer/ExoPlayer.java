package androidx.media3.exoplayer;

import android.content.Context;
import android.os.Looper;
import androidx.media3.exoplayer.C3884d;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.image.ImageOutput;
import org.joda.time.DateTimeConstants;
import p010B0.AbstractC0144e0;
import p010B0.InterfaceC0149h;
import p055G0.C0617Q;
import p055G0.C0622W;
import p055G0.C0623X;
import p055G0.C0629e;
import p055G0.InterfaceC0614N;
import p055G0.InterfaceC0621V;
import p064H0.C0863t0;
import p064H0.InterfaceC0811c;
import p073I0.InterfaceC1100w;
import p086J4.AbstractC1315o;
import p086J4.InterfaceC1306f;
import p086J4.InterfaceC1321u;
import p145Q0.InterfaceC2039G;
import p172T0.AbstractC2408y;
import p172T0.C2398o;
import p181U0.C2515j;
import p181U0.InterfaceC2509d;
import p463y0.C7869d;
import p463y0.C7889x;
import p463y0.InterfaceC7852J;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface ExoPlayer extends InterfaceC7852J {

    /* JADX INFO: renamed from: androidx.media3.exoplayer.ExoPlayer$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC3842a {
        /* JADX INFO: renamed from: G */
        void mo19131G(boolean z8);

        /* JADX INFO: renamed from: J */
        void mo19132J(boolean z8);
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.ExoPlayer$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class C3844c {

        /* JADX INFO: renamed from: b */
        public static final C3844c f17446b = new C3844c(-9223372036854775807L);

        /* JADX INFO: renamed from: a */
        public final long f17447a;

        public C3844c(long j8) {
            this.f17447a = j8;
        }
    }

    /* JADX INFO: renamed from: P */
    void mo19126P(InterfaceC0811c interfaceC0811c);

    /* JADX INFO: renamed from: R */
    C7889x mo19127R();

    /* JADX INFO: renamed from: b */
    void mo19128b();

    boolean isScrubbingModeEnabled();

    /* JADX INFO: renamed from: m */
    void mo19129m(InterfaceC2039G interfaceC2039G);

    void setImageOutput(ImageOutput imageOutput);

    void setScrubbingModeEnabled(boolean z8);

    /* JADX INFO: renamed from: y */
    void mo19130y(InterfaceC0811c interfaceC0811c);

    /* JADX INFO: renamed from: androidx.media3.exoplayer.ExoPlayer$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class C3843b {

        /* JADX INFO: renamed from: S */
        public static final int f17400S;

        /* JADX INFO: renamed from: T */
        public static boolean f17401T;

        /* JADX INFO: renamed from: A */
        long f17402A;

        /* JADX INFO: renamed from: B */
        InterfaceC0614N f17403B;

        /* JADX INFO: renamed from: C */
        long f17404C;

        /* JADX INFO: renamed from: D */
        long f17405D;

        /* JADX INFO: renamed from: E */
        int f17406E;

        /* JADX INFO: renamed from: F */
        int f17407F;

        /* JADX INFO: renamed from: G */
        int f17408G;

        /* JADX INFO: renamed from: H */
        int f17409H;

        /* JADX INFO: renamed from: I */
        boolean f17410I;

        /* JADX INFO: renamed from: J */
        boolean f17411J;

        /* JADX INFO: renamed from: K */
        C0617Q f17412K;

        /* JADX INFO: renamed from: L */
        boolean f17413L;

        /* JADX INFO: renamed from: M */
        boolean f17414M;

        /* JADX INFO: renamed from: N */
        String f17415N;

        /* JADX INFO: renamed from: O */
        boolean f17416O;

        /* JADX INFO: renamed from: P */
        InterfaceC3869R0 f17417P;

        /* JADX INFO: renamed from: Q */
        boolean f17418Q;

        /* JADX INFO: renamed from: R */
        boolean f17419R;

        /* JADX INFO: renamed from: a */
        final Context f17420a;

        /* JADX INFO: renamed from: b */
        InterfaceC0149h f17421b;

        /* JADX INFO: renamed from: c */
        long f17422c;

        /* JADX INFO: renamed from: d */
        InterfaceC1321u f17423d;

        /* JADX INFO: renamed from: e */
        InterfaceC1321u f17424e;

        /* JADX INFO: renamed from: f */
        InterfaceC1321u f17425f;

        /* JADX INFO: renamed from: g */
        InterfaceC1321u f17426g;

        /* JADX INFO: renamed from: h */
        InterfaceC1321u f17427h;

        /* JADX INFO: renamed from: i */
        InterfaceC1306f f17428i;

        /* JADX INFO: renamed from: j */
        InterfaceC1100w f17429j;

        /* JADX INFO: renamed from: k */
        Looper f17430k;

        /* JADX INFO: renamed from: l */
        int f17431l;

        /* JADX INFO: renamed from: m */
        C7869d f17432m;

        /* JADX INFO: renamed from: n */
        boolean f17433n;

        /* JADX INFO: renamed from: o */
        int f17434o;

        /* JADX INFO: renamed from: p */
        boolean f17435p;

        /* JADX INFO: renamed from: q */
        boolean f17436q;

        /* JADX INFO: renamed from: r */
        boolean f17437r;

        /* JADX INFO: renamed from: s */
        boolean f17438s;

        /* JADX INFO: renamed from: t */
        int f17439t;

        /* JADX INFO: renamed from: u */
        int f17440u;

        /* JADX INFO: renamed from: v */
        boolean f17441v;

        /* JADX INFO: renamed from: w */
        C0623X f17442w;

        /* JADX INFO: renamed from: x */
        C0622W f17443x;

        /* JADX INFO: renamed from: y */
        long f17444y;

        /* JADX INFO: renamed from: z */
        long f17445z;

        static {
            f17400S = AbstractC0144e0.m353Q0() ? 30000 : 10000;
            f17401T = true;
        }

        public C3843b(final Context context, final InterfaceC2039G.a aVar) {
            this(context, new InterfaceC1321u() { // from class: G0.z
                @Override // p086J4.InterfaceC1321u
                public final Object get() {
                    return ExoPlayer.C3843b.m19134b(context);
                }
            }, new InterfaceC1321u() { // from class: G0.A
                @Override // p086J4.InterfaceC1321u
                public final Object get() {
                    return ExoPlayer.C3843b.m19133a(aVar);
                }
            });
            AbstractC1315o.m5662p(aVar);
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ InterfaceC0621V m19134b(Context context) {
            return new C0629e(context);
        }

        /* JADX INFO: renamed from: f */
        public static /* synthetic */ AbstractC2408y m19138f(Context context) {
            return new C2398o(context);
        }

        /* JADX INFO: renamed from: g */
        public ExoPlayer m19139g() {
            AbstractC1315o.m5667u(!this.f17413L);
            this.f17413L = true;
            return new C3865P(this, null);
        }

        /* JADX INFO: renamed from: h */
        public C3843b m19140h(final InterfaceC2509d interfaceC2509d) {
            AbstractC1315o.m5667u(!this.f17413L);
            AbstractC1315o.m5662p(interfaceC2509d);
            AbstractC1315o.m5650d(interfaceC2509d != InterfaceC2509d.f10687a);
            this.f17427h = new InterfaceC1321u() { // from class: G0.G
                @Override // p086J4.InterfaceC1321u
                public final Object get() {
                    return ExoPlayer.C3843b.m19137e(interfaceC2509d);
                }
            };
            return this;
        }

        /* JADX INFO: renamed from: i */
        public C3843b m19141i(final AbstractC2408y abstractC2408y) {
            AbstractC1315o.m5667u(!this.f17413L);
            AbstractC1315o.m5662p(abstractC2408y);
            this.f17425f = new InterfaceC1321u() { // from class: G0.B
                @Override // p086J4.InterfaceC1321u
                public final Object get() {
                    return ExoPlayer.C3843b.m19136d(abstractC2408y);
                }
            };
            return this;
        }

        private C3843b(final Context context, InterfaceC1321u interfaceC1321u, InterfaceC1321u interfaceC1321u2) {
            this(context, interfaceC1321u, interfaceC1321u2, new InterfaceC1321u() { // from class: G0.C
                @Override // p086J4.InterfaceC1321u
                public final Object get() {
                    return ExoPlayer.C3843b.m19138f(context);
                }
            }, new InterfaceC1321u() { // from class: G0.D
                @Override // p086J4.InterfaceC1321u
                public final Object get() {
                    return new C3884d();
                }
            }, new InterfaceC1321u() { // from class: G0.E
                @Override // p086J4.InterfaceC1321u
                public final Object get() {
                    return C2515j.m11989n(context);
                }
            }, new InterfaceC1306f() { // from class: G0.F
                @Override // p086J4.InterfaceC1306f
                public final Object apply(Object obj) {
                    return new C0863t0((InterfaceC0149h) obj);
                }
            });
        }

        private C3843b(Context context, InterfaceC1321u interfaceC1321u, InterfaceC1321u interfaceC1321u2, InterfaceC1321u interfaceC1321u3, InterfaceC1321u interfaceC1321u4, InterfaceC1321u interfaceC1321u5, InterfaceC1306f interfaceC1306f) {
            this.f17420a = (Context) AbstractC1315o.m5662p(context);
            this.f17423d = interfaceC1321u;
            this.f17424e = interfaceC1321u2;
            this.f17425f = interfaceC1321u3;
            this.f17426g = interfaceC1321u4;
            this.f17427h = interfaceC1321u5;
            this.f17428i = interfaceC1306f;
            this.f17430k = AbstractC0144e0.m370Z();
            this.f17432m = C7869d.f34733i;
            this.f17434o = 0;
            this.f17439t = 1;
            this.f17440u = 0;
            this.f17441v = true;
            this.f17442w = C0623X.f2512g;
            this.f17444y = 5000L;
            this.f17445z = 15000L;
            this.f17402A = 3000L;
            this.f17443x = C0622W.f2490j;
            this.f17403B = new C3882c.b().m19482a();
            this.f17421b = InterfaceC0149h.f495a;
            this.f17404C = 500L;
            this.f17405D = 2000L;
            this.f17406E = 600000;
            boolean z8 = f17401T;
            this.f17407F = z8 ? f17400S : Integer.MAX_VALUE;
            this.f17408G = z8 ? DateTimeConstants.MILLIS_PER_MINUTE : Integer.MAX_VALUE;
            this.f17409H = 600000;
            this.f17411J = true;
            this.f17415N = "";
            this.f17431l = -1000;
            this.f17417P = new C3888f();
            this.f17416O = true;
            this.f17418Q = true;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ InterfaceC2039G.a m19133a(InterfaceC2039G.a aVar) {
            return aVar;
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ AbstractC2408y m19136d(AbstractC2408y abstractC2408y) {
            return abstractC2408y;
        }

        /* JADX INFO: renamed from: e */
        public static /* synthetic */ InterfaceC2509d m19137e(InterfaceC2509d interfaceC2509d) {
            return interfaceC2509d;
        }
    }
}
