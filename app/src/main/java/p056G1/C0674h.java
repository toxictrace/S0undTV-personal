package p056G1;

import android.net.Uri;
import java.io.EOFException;
import java.util.List;
import java.util.Map;
import p010B0.C0115F;
import p010B0.C0118I;
import p086J4.AbstractC1315o;
import p226Z0.AbstractC3031r;
import p226Z0.AbstractC3037x;
import p226Z0.C3000O;
import p226Z0.C3024k;
import p226Z0.InterfaceC3002Q;
import p226Z0.InterfaceC3032s;
import p226Z0.InterfaceC3033t;
import p226Z0.InterfaceC3034u;
import p226Z0.InterfaceC3038y;
import p446w1.InterfaceC7679t;
import p463y0.C7849G;

/* JADX INFO: renamed from: G1.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0674h implements InterfaceC3032s {

    /* JADX INFO: renamed from: m */
    public static final InterfaceC3038y f2694m = new InterfaceC3038y() { // from class: G1.g
        @Override // p226Z0.InterfaceC3038y
        /* JADX INFO: renamed from: a */
        public /* synthetic */ InterfaceC3038y mo2924a(InterfaceC7679t.a aVar) {
            return AbstractC3037x.m14014d(this, aVar);
        }

        @Override // p226Z0.InterfaceC3038y
        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC3038y mo2925b(int i8) {
            return AbstractC3037x.m14012b(this, i8);
        }

        @Override // p226Z0.InterfaceC3038y
        /* JADX INFO: renamed from: c */
        public final InterfaceC3032s[] mo2926c() {
            return C0674h.m3016h();
        }

        @Override // p226Z0.InterfaceC3038y
        /* JADX INFO: renamed from: d */
        public /* synthetic */ InterfaceC3038y mo2927d(boolean z8) {
            return AbstractC3037x.m14013c(this, z8);
        }

        @Override // p226Z0.InterfaceC3038y
        /* JADX INFO: renamed from: e */
        public /* synthetic */ InterfaceC3032s[] mo2928e(Uri uri, Map map) {
            return AbstractC3037x.m14011a(this, uri, map);
        }
    };

    /* JADX INFO: renamed from: a */
    private final int f2695a;

    /* JADX INFO: renamed from: b */
    private final C0675i f2696b;

    /* JADX INFO: renamed from: c */
    private final C0118I f2697c;

    /* JADX INFO: renamed from: d */
    private final C0118I f2698d;

    /* JADX INFO: renamed from: e */
    private final C0115F f2699e;

    /* JADX INFO: renamed from: f */
    private InterfaceC3034u f2700f;

    /* JADX INFO: renamed from: g */
    private long f2701g;

    /* JADX INFO: renamed from: h */
    private long f2702h;

    /* JADX INFO: renamed from: i */
    private int f2703i;

    /* JADX INFO: renamed from: j */
    private boolean f2704j;

    /* JADX INFO: renamed from: k */
    private boolean f2705k;

    /* JADX INFO: renamed from: l */
    private boolean f2706l;

    public C0674h() {
        this(0);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ InterfaceC3032s[] m3016h() {
        return new InterfaceC3032s[]{new C0674h()};
    }

    /* JADX INFO: renamed from: i */
    private void m3017i(InterfaceC3033t interfaceC3033t) throws C7849G {
        if (this.f2704j) {
            return;
        }
        this.f2703i = -1;
        interfaceC3033t.mo13833j();
        long j8 = 0;
        if (interfaceC3033t.getPosition() == 0) {
            m3021m(interfaceC3033t);
        }
        int i8 = 0;
        int i9 = 0;
        while (true) {
            try {
                if (interfaceC3033t.mo13829e(this.f2698d.m175g(), 0, 2, true)) {
                    this.f2698d.m179i0(0);
                    if (!C0675i.m3028n(this.f2698d.m168b0())) {
                        break;
                    }
                    if (interfaceC3033t.mo13829e(this.f2698d.m175g(), 0, 4, true)) {
                        this.f2699e.m123p(14);
                        int iM115h = this.f2699e.m115h(13);
                        if (iM115h <= 6) {
                            this.f2704j = true;
                            throw C7849G.m36770a("Malformed ADTS stream", null);
                        }
                        j8 += (long) iM115h;
                        i9++;
                        if (i9 != 1000 && interfaceC3033t.mo13835l(iM115h - 6, true)) {
                        }
                    }
                }
            } catch (EOFException unused) {
            }
            i8 = i9;
            break;
        }
        interfaceC3033t.mo13833j();
        if (i8 > 0) {
            this.f2703i = (int) (j8 / ((long) i8));
        } else {
            this.f2703i = -1;
        }
        this.f2704j = true;
    }

    /* JADX INFO: renamed from: j */
    private static int m3018j(int i8, long j8) {
        return (int) ((((long) i8) * 8000000) / j8);
    }

    /* JADX INFO: renamed from: k */
    private InterfaceC3002Q m3019k(long j8, boolean z8) {
        return new C3024k(j8, this.f2702h, m3018j(this.f2703i, this.f2696b.m3039l()), this.f2703i, z8);
    }

    /* JADX INFO: renamed from: l */
    private void m3020l(long j8, boolean z8) {
        if (this.f2706l) {
            return;
        }
        boolean z9 = (this.f2695a & 1) != 0 && this.f2703i > 0;
        if (z9 && this.f2696b.m3039l() == -9223372036854775807L && !z8) {
            return;
        }
        if (!z9 || this.f2696b.m3039l() == -9223372036854775807L) {
            this.f2700f.mo9797n(new InterfaceC3002Q.b(-9223372036854775807L));
        } else {
            this.f2700f.mo9797n(m3019k(j8, (this.f2695a & 2) != 0));
        }
        this.f2706l = true;
    }

    /* JADX INFO: renamed from: m */
    private int m3021m(InterfaceC3033t interfaceC3033t) {
        int i8 = 0;
        while (true) {
            interfaceC3033t.mo13836p(this.f2698d.m175g(), 0, 10);
            this.f2698d.m179i0(0);
            if (this.f2698d.m162W() != 4801587) {
                break;
            }
            this.f2698d.m180j0(3);
            int iM158S = this.f2698d.m158S();
            i8 += iM158S + 10;
            interfaceC3033t.mo13831g(iM158S);
        }
        interfaceC3033t.mo13833j();
        interfaceC3033t.mo13831g(i8);
        if (this.f2702h == -1) {
            this.f2702h = i8;
        }
        return i8;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: a */
    public void mo2932a(long j8, long j9) {
        this.f2705k = false;
        this.f2696b.mo3007b();
        this.f2701g = j9;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: c */
    public void mo2934c(InterfaceC3034u interfaceC3034u) {
        this.f2700f = interfaceC3034u;
        this.f2696b.mo3011f(interfaceC3034u, new InterfaceC0663M.d(0, 1));
        interfaceC3034u.mo9798q();
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: d */
    public /* synthetic */ InterfaceC3032s mo2935d() {
        return AbstractC3031r.m14004b(this);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: e */
    public int mo2936e(InterfaceC3033t interfaceC3033t, C3000O c3000o) throws C7849G {
        AbstractC1315o.m5662p(this.f2700f);
        long jMo13826b = interfaceC3033t.mo13826b();
        int i8 = this.f2695a;
        if ((i8 & 2) != 0 || ((i8 & 1) != 0 && jMo13826b != -1)) {
            m3017i(interfaceC3033t);
        }
        int i9 = interfaceC3033t.read(this.f2697c.m175g(), 0, 2048);
        boolean z8 = i9 == -1;
        m3020l(jMo13826b, z8);
        if (z8) {
            return -1;
        }
        this.f2697c.m179i0(0);
        this.f2697c.m178h0(i9);
        if (!this.f2705k) {
            this.f2696b.mo3010e(this.f2701g, 4);
            this.f2705k = true;
        }
        this.f2696b.mo3006a(this.f2697c);
        return 0;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: f */
    public boolean mo2937f(InterfaceC3033t interfaceC3033t) {
        int iM3021m = m3021m(interfaceC3033t);
        int i8 = iM3021m;
        int i9 = 0;
        int i10 = 0;
        do {
            interfaceC3033t.mo13836p(this.f2698d.m175g(), 0, 2);
            this.f2698d.m179i0(0);
            if (C0675i.m3028n(this.f2698d.m168b0())) {
                i9++;
                if (i9 >= 4 && i10 > 188) {
                    return true;
                }
                interfaceC3033t.mo13836p(this.f2698d.m175g(), 0, 4);
                this.f2699e.m123p(14);
                int iM115h = this.f2699e.m115h(13);
                if (iM115h <= 6) {
                    i8++;
                    interfaceC3033t.mo13833j();
                    interfaceC3033t.mo13831g(i8);
                } else {
                    interfaceC3033t.mo13831g(iM115h - 6);
                    i10 += iM115h;
                }
            } else {
                i8++;
                interfaceC3033t.mo13833j();
                interfaceC3033t.mo13831g(i8);
            }
            i9 = 0;
            i10 = 0;
        } while (i8 - iM3021m < 8192);
        return false;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: g */
    public /* synthetic */ List mo2938g() {
        return AbstractC3031r.m14003a(this);
    }

    public C0674h(int i8) {
        this.f2695a = (i8 & 2) != 0 ? i8 | 1 : i8;
        this.f2696b = new C0675i(true, "audio/mp4a-latm");
        this.f2697c = new C0118I(2048);
        this.f2703i = -1;
        this.f2702h = -1L;
        C0118I c0118i = new C0118I(10);
        this.f2698d = c0118i;
        this.f2699e = new C0115F(c0118i.m175g());
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: b */
    public void mo2933b() {
    }
}
