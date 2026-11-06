package p289f1;

import android.net.Uri;
import java.util.List;
import java.util.Map;
import p010B0.C0118I;
import p086J4.AbstractC1315o;
import p226Z0.AbstractC3031r;
import p226Z0.AbstractC3037x;
import p226Z0.C2997L;
import p226Z0.C3000O;
import p226Z0.InterfaceC3002Q;
import p226Z0.InterfaceC3032s;
import p226Z0.InterfaceC3033t;
import p226Z0.InterfaceC3034u;
import p226Z0.InterfaceC3038y;
import p446w1.InterfaceC7679t;

/* JADX INFO: renamed from: f1.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6057c implements InterfaceC3032s {

    /* JADX INFO: renamed from: q */
    public static final InterfaceC3038y f27168q = new InterfaceC3038y() { // from class: f1.b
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
            return C6057c.m30544h();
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

    /* JADX INFO: renamed from: f */
    private InterfaceC3034u f27174f;

    /* JADX INFO: renamed from: h */
    private boolean f27176h;

    /* JADX INFO: renamed from: i */
    private long f27177i;

    /* JADX INFO: renamed from: j */
    private int f27178j;

    /* JADX INFO: renamed from: k */
    private int f27179k;

    /* JADX INFO: renamed from: l */
    private int f27180l;

    /* JADX INFO: renamed from: m */
    private long f27181m;

    /* JADX INFO: renamed from: n */
    private boolean f27182n;

    /* JADX INFO: renamed from: o */
    private C6055a f27183o;

    /* JADX INFO: renamed from: p */
    private C6060f f27184p;

    /* JADX INFO: renamed from: a */
    private final C0118I f27169a = new C0118I(4);

    /* JADX INFO: renamed from: b */
    private final C0118I f27170b = new C0118I(9);

    /* JADX INFO: renamed from: c */
    private final C0118I f27171c = new C0118I(11);

    /* JADX INFO: renamed from: d */
    private final C0118I f27172d = new C0118I();

    /* JADX INFO: renamed from: e */
    private final C6058d f27173e = new C6058d();

    /* JADX INFO: renamed from: g */
    private int f27175g = 1;

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ InterfaceC3032s[] m30544h() {
        return new InterfaceC3032s[]{new C6057c()};
    }

    /* JADX INFO: renamed from: i */
    private void m30545i() {
        if (this.f27182n) {
            return;
        }
        this.f27174f.mo9797n(new InterfaceC3002Q.b(-9223372036854775807L));
        this.f27182n = true;
    }

    /* JADX INFO: renamed from: j */
    private long m30546j() {
        if (this.f27176h) {
            return this.f27177i + this.f27181m;
        }
        if (this.f27173e.m30561d() == -9223372036854775807L) {
            return 0L;
        }
        return this.f27181m;
    }

    /* JADX INFO: renamed from: k */
    private C0118I m30547k(InterfaceC3033t interfaceC3033t) {
        if (this.f27180l > this.f27172d.m169c()) {
            C0118I c0118i = this.f27172d;
            c0118i.m176g0(new byte[Math.max(c0118i.m169c() * 2, this.f27180l)], 0);
        } else {
            this.f27172d.m179i0(0);
        }
        this.f27172d.m178h0(this.f27180l);
        interfaceC3033t.readFully(this.f27172d.m175g(), 0, this.f27180l);
        return this.f27172d;
    }

    /* JADX INFO: renamed from: l */
    private boolean m30548l(InterfaceC3033t interfaceC3033t) {
        if (!interfaceC3033t.mo13827c(this.f27170b.m175g(), 0, 9, true)) {
            return false;
        }
        this.f27170b.m179i0(0);
        this.f27170b.m180j0(4);
        int iM159T = this.f27170b.m159T();
        boolean z8 = (iM159T & 4) != 0;
        boolean z9 = (iM159T & 1) != 0;
        if (z8 && this.f27183o == null) {
            this.f27183o = new C6055a(this.f27174f.mo9799v(8, 1));
        }
        if (z9 && this.f27184p == null) {
            this.f27184p = new C6060f(this.f27174f.mo9799v(9, 2));
        }
        this.f27174f.mo9798q();
        this.f27178j = this.f27170b.m142C() - 5;
        this.f27175g = 2;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    /* JADX INFO: renamed from: m */
    private boolean m30549m(InterfaceC3033t interfaceC3033t) {
        boolean zM30564a;
        boolean z8;
        long j8;
        long jM30546j = m30546j();
        int i8 = this.f27179k;
        if (i8 == 8 && this.f27183o != null) {
            m30545i();
            zM30564a = this.f27183o.m30564a(m30547k(interfaceC3033t), jM30546j);
        } else {
            if (i8 != 9 || this.f27184p == null) {
                if (i8 != 18 || this.f27182n) {
                    interfaceC3033t.mo13834k(this.f27180l);
                    zM30564a = false;
                    z8 = false;
                } else {
                    zM30564a = this.f27173e.m30564a(m30547k(interfaceC3033t), jM30546j);
                    long jM30561d = this.f27173e.m30561d();
                    if (jM30561d != -9223372036854775807L) {
                        this.f27174f.mo9797n(new C2997L(this.f27173e.m30562e(), this.f27173e.m30563f(), jM30561d));
                        this.f27182n = true;
                    }
                }
                if (!this.f27176h && zM30564a) {
                    this.f27176h = true;
                    if (this.f27173e.m30561d() == -9223372036854775807L) {
                        j8 = -this.f27181m;
                    } else {
                        j8 = 0;
                    }
                    this.f27177i = j8;
                }
                this.f27178j = 4;
                this.f27175g = 2;
                return z8;
            }
            m30545i();
            zM30564a = this.f27184p.m30564a(m30547k(interfaceC3033t), jM30546j);
        }
        z8 = true;
        if (!this.f27176h) {
            this.f27176h = true;
            if (this.f27173e.m30561d() == -9223372036854775807L) {
                j8 = -this.f27181m;
            } else {
                j8 = 0;
            }
            this.f27177i = j8;
        }
        this.f27178j = 4;
        this.f27175g = 2;
        return z8;
    }

    /* JADX INFO: renamed from: n */
    private boolean m30550n(InterfaceC3033t interfaceC3033t) {
        if (!interfaceC3033t.mo13827c(this.f27171c.m175g(), 0, 11, true)) {
            return false;
        }
        this.f27171c.m179i0(0);
        this.f27179k = this.f27171c.m159T();
        this.f27180l = this.f27171c.m162W();
        this.f27181m = this.f27171c.m162W();
        this.f27181m = (((long) (this.f27171c.m159T() << 24)) | this.f27181m) * 1000;
        this.f27171c.m180j0(3);
        this.f27175g = 4;
        return true;
    }

    /* JADX INFO: renamed from: o */
    private void m30551o(InterfaceC3033t interfaceC3033t) {
        interfaceC3033t.mo13834k(this.f27178j);
        this.f27178j = 0;
        this.f27175g = 3;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: a */
    public void mo2932a(long j8, long j9) {
        if (j8 == 0) {
            this.f27175g = 1;
            this.f27176h = false;
        } else {
            this.f27175g = 3;
        }
        this.f27178j = 0;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: c */
    public void mo2934c(InterfaceC3034u interfaceC3034u) {
        this.f27174f = interfaceC3034u;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: d */
    public /* synthetic */ InterfaceC3032s mo2935d() {
        return AbstractC3031r.m14004b(this);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: e */
    public int mo2936e(InterfaceC3033t interfaceC3033t, C3000O c3000o) {
        AbstractC1315o.m5662p(this.f27174f);
        while (true) {
            int i8 = this.f27175g;
            if (i8 != 1) {
                if (i8 == 2) {
                    m30551o(interfaceC3033t);
                } else if (i8 != 3) {
                    if (i8 != 4) {
                        throw new IllegalStateException();
                    }
                    if (m30549m(interfaceC3033t)) {
                        return 0;
                    }
                } else if (!m30550n(interfaceC3033t)) {
                    return -1;
                }
            } else if (!m30548l(interfaceC3033t)) {
                return -1;
            }
        }
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: f */
    public boolean mo2937f(InterfaceC3033t interfaceC3033t) {
        interfaceC3033t.mo13836p(this.f27169a.m175g(), 0, 3);
        this.f27169a.m179i0(0);
        if (this.f27169a.m162W() != 4607062) {
            return false;
        }
        interfaceC3033t.mo13836p(this.f27169a.m175g(), 0, 2);
        this.f27169a.m179i0(0);
        if ((this.f27169a.m168b0() & 250) != 0) {
            return false;
        }
        interfaceC3033t.mo13836p(this.f27169a.m175g(), 0, 4);
        this.f27169a.m179i0(0);
        int iM142C = this.f27169a.m142C();
        interfaceC3033t.mo13833j();
        interfaceC3033t.mo13831g(iM142C);
        interfaceC3033t.mo13836p(this.f27169a.m175g(), 0, 4);
        this.f27169a.m179i0(0);
        return this.f27169a.m142C() == 0;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: g */
    public /* synthetic */ List mo2938g() {
        return AbstractC3031r.m14003a(this);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: b */
    public void mo2933b() {
    }
}
