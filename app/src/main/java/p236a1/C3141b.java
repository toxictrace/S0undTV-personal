package p236a1;

import android.net.Uri;
import java.io.EOFException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;
import p226Z0.AbstractC3031r;
import p226Z0.AbstractC3037x;
import p226Z0.C2997L;
import p226Z0.C3000O;
import p226Z0.C3024k;
import p226Z0.C3029p;
import p226Z0.InterfaceC3002Q;
import p226Z0.InterfaceC3010Z;
import p226Z0.InterfaceC3032s;
import p226Z0.InterfaceC3033t;
import p226Z0.InterfaceC3034u;
import p226Z0.InterfaceC3038y;
import p446w1.InterfaceC7679t;
import p463y0.C7849G;
import p463y0.C7889x;

/* JADX INFO: renamed from: a1.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3141b implements InterfaceC3032s {

    /* JADX INFO: renamed from: s */
    public static final InterfaceC3038y f12922s = new InterfaceC3038y() { // from class: a1.a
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
            return C3141b.m14273h();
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

    /* JADX INFO: renamed from: t */
    private static final int[] f12923t = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* JADX INFO: renamed from: u */
    private static final int[] f12924u = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: v */
    private static final byte[] f12925v = AbstractC0144e0.m319A0("#!AMR\n");

    /* JADX INFO: renamed from: w */
    private static final byte[] f12926w = AbstractC0144e0.m319A0("#!AMR-WB\n");

    /* JADX INFO: renamed from: a */
    private final byte[] f12927a;

    /* JADX INFO: renamed from: b */
    private final int f12928b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC3010Z f12929c;

    /* JADX INFO: renamed from: d */
    private boolean f12930d;

    /* JADX INFO: renamed from: e */
    private long f12931e;

    /* JADX INFO: renamed from: f */
    private int f12932f;

    /* JADX INFO: renamed from: g */
    private int f12933g;

    /* JADX INFO: renamed from: h */
    private long f12934h;

    /* JADX INFO: renamed from: i */
    private int f12935i;

    /* JADX INFO: renamed from: j */
    private int f12936j;

    /* JADX INFO: renamed from: k */
    private long f12937k;

    /* JADX INFO: renamed from: l */
    private InterfaceC3034u f12938l;

    /* JADX INFO: renamed from: m */
    private InterfaceC3010Z f12939m;

    /* JADX INFO: renamed from: n */
    private InterfaceC3010Z f12940n;

    /* JADX INFO: renamed from: o */
    private InterfaceC3002Q f12941o;

    /* JADX INFO: renamed from: p */
    private boolean f12942p;

    /* JADX INFO: renamed from: q */
    private long f12943q;

    /* JADX INFO: renamed from: r */
    private boolean f12944r;

    public C3141b() {
        this(0);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ InterfaceC3032s[] m14273h() {
        return new InterfaceC3032s[]{new C3141b()};
    }

    /* JADX INFO: renamed from: i */
    private void m14274i() {
        AbstractC1315o.m5662p(this.f12939m);
        AbstractC0144e0.m396i(this.f12938l);
    }

    /* JADX INFO: renamed from: j */
    private static int m14275j(int i8, long j8) {
        return (int) ((((long) i8) * 8000000) / j8);
    }

    /* JADX INFO: renamed from: k */
    private InterfaceC3002Q m14276k(long j8, boolean z8) {
        return new C3024k(j8, this.f12934h, m14275j(this.f12935i, 20000L), this.f12935i, z8);
    }

    /* JADX INFO: renamed from: l */
    private int m14277l(int i8) throws C7849G {
        if (m14280o(i8)) {
            return this.f12930d ? f12924u[i8] : f12923t[i8];
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Illegal AMR ");
        sb.append(this.f12930d ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i8);
        throw C7849G.m36770a(sb.toString(), null);
    }

    /* JADX INFO: renamed from: m */
    private boolean m14278m(int i8) {
        if (this.f12930d) {
            return false;
        }
        return i8 < 12 || i8 > 14;
    }

    /* JADX INFO: renamed from: n */
    private boolean m14279n(long j8, long j9) {
        return Math.abs(j9 - j8) < 20000;
    }

    /* JADX INFO: renamed from: o */
    private boolean m14280o(int i8) {
        if (i8 < 0 || i8 > 15) {
            return false;
        }
        return m14281p(i8) || m14278m(i8);
    }

    /* JADX INFO: renamed from: p */
    private boolean m14281p(int i8) {
        if (this.f12930d) {
            return i8 < 10 || i8 > 13;
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    private void m14282q() {
        if (this.f12944r) {
            return;
        }
        this.f12944r = true;
        boolean z8 = this.f12930d;
        String str = z8 ? "audio/amr-wb" : "audio/amr";
        this.f12939m.mo9917c(new C7889x.b().m37112c0(str).m37095G0(z8 ? "audio/amr-wb" : "audio/3gpp").m37130u0(z8 ? f12924u[8] : f12923t[7]).m37108Y(1).m37096H0(z8 ? 16000 : 8000).m37104U());
    }

    /* JADX INFO: renamed from: r */
    private void m14283r(long j8, int i8) {
        int i9;
        if (this.f12941o != null) {
            return;
        }
        int i10 = this.f12928b;
        if ((i10 & 4) != 0) {
            this.f12941o = new C2997L(new long[]{this.f12934h}, new long[]{0}, -9223372036854775807L);
        } else if ((i10 & 1) == 0 || !((i9 = this.f12935i) == -1 || i9 == this.f12932f)) {
            this.f12941o = new InterfaceC3002Q.b(-9223372036854775807L);
        } else if (this.f12936j >= 20 || i8 == -1) {
            InterfaceC3002Q interfaceC3002QM14276k = m14276k(j8, (i10 & 2) != 0);
            this.f12941o = interfaceC3002QM14276k;
            this.f12939m.mo9915b(interfaceC3002QM14276k.mo3957h());
        }
        InterfaceC3002Q interfaceC3002Q = this.f12941o;
        if (interfaceC3002Q != null) {
            this.f12938l.mo9797n(interfaceC3002Q);
        }
    }

    /* JADX INFO: renamed from: s */
    private static boolean m14284s(InterfaceC3033t interfaceC3033t, byte[] bArr) {
        interfaceC3033t.mo13833j();
        byte[] bArr2 = new byte[bArr.length];
        interfaceC3033t.mo13836p(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    /* JADX INFO: renamed from: t */
    private int m14285t(InterfaceC3033t interfaceC3033t) throws C7849G {
        interfaceC3033t.mo13833j();
        interfaceC3033t.mo13836p(this.f12927a, 0, 1);
        byte b9 = this.f12927a[0];
        if ((b9 & 131) <= 0) {
            return m14277l((b9 >> 3) & 15);
        }
        throw C7849G.m36770a("Invalid padding bits for frame header " + ((int) b9), null);
    }

    /* JADX INFO: renamed from: u */
    private boolean m14286u(InterfaceC3033t interfaceC3033t) {
        byte[] bArr = f12925v;
        if (m14284s(interfaceC3033t, bArr)) {
            this.f12930d = false;
            interfaceC3033t.mo13834k(bArr.length);
            return true;
        }
        byte[] bArr2 = f12926w;
        if (!m14284s(interfaceC3033t, bArr2)) {
            return false;
        }
        this.f12930d = true;
        interfaceC3033t.mo13834k(bArr2.length);
        return true;
    }

    /* JADX INFO: renamed from: v */
    private int m14287v(InterfaceC3033t interfaceC3033t) throws C7849G {
        if (this.f12933g == 0) {
            try {
                int iM14285t = m14285t(interfaceC3033t);
                this.f12932f = iM14285t;
                this.f12933g = iM14285t;
                if (this.f12935i == -1) {
                    this.f12934h = interfaceC3033t.getPosition();
                    this.f12935i = this.f12932f;
                }
                if (this.f12935i == this.f12932f) {
                    this.f12936j++;
                }
                InterfaceC3002Q interfaceC3002Q = this.f12941o;
                if (interfaceC3002Q instanceof C2997L) {
                    C2997L c2997l = (C2997L) interfaceC3002Q;
                    long j8 = this.f12937k + this.f12931e + 20000;
                    long position = interfaceC3033t.getPosition() + ((long) this.f12932f);
                    if (!c2997l.m13849j(j8, 100000L)) {
                        c2997l.m13848i(j8, position);
                    }
                    if (this.f12942p && m14279n(j8, this.f12943q)) {
                        this.f12942p = false;
                        this.f12940n = this.f12939m;
                    }
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iMo9805g = this.f12940n.mo9805g(interfaceC3033t, this.f12933g, true);
        if (iMo9805g == -1) {
            return -1;
        }
        int i8 = this.f12933g - iMo9805g;
        this.f12933g = i8;
        if (i8 > 0) {
            return 0;
        }
        this.f12940n.mo9804f(this.f12937k + this.f12931e, 1, this.f12932f, 0, null);
        this.f12931e += 20000;
        return 0;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: a */
    public void mo2932a(long j8, long j9) {
        this.f12931e = 0L;
        this.f12932f = 0;
        this.f12933g = 0;
        this.f12943q = j9;
        InterfaceC3002Q interfaceC3002Q = this.f12941o;
        if (!(interfaceC3002Q instanceof C2997L)) {
            if (j8 == 0 || !(interfaceC3002Q instanceof C3024k)) {
                this.f12937k = 0L;
                return;
            } else {
                this.f12937k = ((C3024k) interfaceC3002Q).m13964m(j8);
                return;
            }
        }
        long jM13847d = ((C2997L) interfaceC3002Q).m13847d(j8);
        this.f12937k = jM13847d;
        if (m14279n(jM13847d, this.f12943q)) {
            return;
        }
        this.f12942p = true;
        this.f12940n = this.f12929c;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: c */
    public void mo2934c(InterfaceC3034u interfaceC3034u) {
        this.f12938l = interfaceC3034u;
        InterfaceC3010Z interfaceC3010ZMo9799v = interfaceC3034u.mo9799v(0, 1);
        this.f12939m = interfaceC3010ZMo9799v;
        this.f12940n = interfaceC3010ZMo9799v;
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
        m14274i();
        if (interfaceC3033t.getPosition() == 0 && !m14286u(interfaceC3033t)) {
            throw C7849G.m36770a("Could not find AMR header.", null);
        }
        m14282q();
        int iM14287v = m14287v(interfaceC3033t);
        m14283r(interfaceC3033t.mo13826b(), iM14287v);
        if (iM14287v == -1) {
            InterfaceC3002Q interfaceC3002Q = this.f12941o;
            if (interfaceC3002Q instanceof C2997L) {
                long j8 = this.f12937k + this.f12931e;
                ((C2997L) interfaceC3002Q).m13850k(j8);
                this.f12938l.mo9797n(this.f12941o);
                this.f12939m.mo9915b(j8);
            }
        }
        return iM14287v;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: f */
    public boolean mo2937f(InterfaceC3033t interfaceC3033t) {
        return m14286u(interfaceC3033t);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: g */
    public /* synthetic */ List mo2938g() {
        return AbstractC3031r.m14003a(this);
    }

    public C3141b(int i8) {
        this.f12928b = (i8 & 2) != 0 ? i8 | 1 : i8;
        this.f12927a = new byte[1];
        this.f12935i = -1;
        C3029p c3029p = new C3029p();
        this.f12929c = c3029p;
        this.f12940n = c3029p;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: b */
    public void mo2933b() {
    }
}
