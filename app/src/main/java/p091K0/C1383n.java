package p091K0;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p010B0.C0118I;
import p010B0.C0128T;
import p047F1.AbstractC0470h;
import p086J4.AbstractC1315o;
import p226Z0.AbstractC3031r;
import p226Z0.C3000O;
import p226Z0.InterfaceC3002Q;
import p226Z0.InterfaceC3010Z;
import p226Z0.InterfaceC3032s;
import p226Z0.InterfaceC3033t;
import p226Z0.InterfaceC3034u;
import p446w1.C7680u;
import p446w1.InterfaceC7679t;
import p463y0.C7849G;
import p463y0.C7889x;

/* JADX INFO: renamed from: K0.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1383n implements InterfaceC3032s {

    /* JADX INFO: renamed from: i */
    private static final Pattern f5718i = Pattern.compile("LOCAL:([^,]+)");

    /* JADX INFO: renamed from: j */
    private static final Pattern f5719j = Pattern.compile("MPEGTS:(-?\\d+)");

    /* JADX INFO: renamed from: a */
    private final String f5720a;

    /* JADX INFO: renamed from: b */
    private final C0128T f5721b;

    /* JADX INFO: renamed from: d */
    private final InterfaceC7679t.a f5723d;

    /* JADX INFO: renamed from: e */
    private final boolean f5724e;

    /* JADX INFO: renamed from: f */
    private InterfaceC3034u f5725f;

    /* JADX INFO: renamed from: h */
    private int f5727h;

    /* JADX INFO: renamed from: c */
    private final C0118I f5722c = new C0118I();

    /* JADX INFO: renamed from: g */
    private byte[] f5726g = new byte[1024];

    public C1383n(String str, C0128T c0128t, InterfaceC7679t.a aVar, boolean z8) {
        this.f5720a = str;
        this.f5721b = c0128t;
        this.f5723d = aVar;
        this.f5724e = z8;
    }

    /* JADX INFO: renamed from: h */
    private InterfaceC3010Z m6243h(long j8) {
        InterfaceC3010Z interfaceC3010ZMo9799v = this.f5725f.mo9799v(0, 3);
        interfaceC3010ZMo9799v.mo9917c(new C7889x.b().m37095G0("text/vtt").m37129t0(this.f5720a).m37100L0(j8).m37104U());
        this.f5725f.mo9798q();
        return interfaceC3010ZMo9799v;
    }

    /* JADX INFO: renamed from: i */
    private void m6244i() throws C7849G {
        C0118I c0118i = new C0118I(this.f5726g);
        AbstractC0470h.m2246e(c0118i);
        long jM282h = 0;
        long jM2245d = 0;
        for (String strM144E = c0118i.m144E(); !TextUtils.isEmpty(strM144E); strM144E = c0118i.m144E()) {
            if (strM144E.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher = f5718i.matcher(strM144E);
                if (!matcher.find()) {
                    throw C7849G.m36770a("X-TIMESTAMP-MAP doesn't contain local timestamp: " + strM144E, null);
                }
                Matcher matcher2 = f5719j.matcher(strM144E);
                if (!matcher2.find()) {
                    throw C7849G.m36770a("X-TIMESTAMP-MAP doesn't contain media timestamp: " + strM144E, null);
                }
                jM2245d = AbstractC0470h.m2245d((String) AbstractC1315o.m5662p(matcher.group(1)));
                jM282h = C0128T.m282h(Long.parseLong((String) AbstractC1315o.m5662p(matcher2.group(1))));
            }
        }
        Matcher matcherM2242a = AbstractC0470h.m2242a(c0118i);
        if (matcherM2242a == null) {
            m6243h(0L);
            return;
        }
        long jM2245d2 = AbstractC0470h.m2245d((String) AbstractC1315o.m5662p(matcherM2242a.group(1)));
        long jM286b = this.f5721b.m286b(C0128T.m284l((jM282h + jM2245d2) - jM2245d));
        InterfaceC3010Z interfaceC3010ZM6243h = m6243h(jM286b - jM2245d2);
        this.f5722c.m176g0(this.f5726g, this.f5727h);
        interfaceC3010ZM6243h.mo9803e(this.f5722c, this.f5727h);
        interfaceC3010ZM6243h.mo9804f(jM286b, 1, this.f5727h, 0, null);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: a */
    public void mo2932a(long j8, long j9) {
        throw new IllegalStateException();
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: c */
    public void mo2934c(InterfaceC3034u interfaceC3034u) {
        if (this.f5724e) {
            interfaceC3034u = new C7680u(interfaceC3034u, this.f5723d);
        }
        this.f5725f = interfaceC3034u;
        interfaceC3034u.mo9797n(new InterfaceC3002Q.b(-9223372036854775807L));
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: d */
    public /* synthetic */ InterfaceC3032s mo2935d() {
        return AbstractC3031r.m14004b(this);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: e */
    public int mo2936e(InterfaceC3033t interfaceC3033t, C3000O c3000o) throws C7849G {
        AbstractC1315o.m5662p(this.f5725f);
        int iMo13826b = (int) interfaceC3033t.mo13826b();
        int i8 = this.f5727h;
        byte[] bArr = this.f5726g;
        if (i8 == bArr.length) {
            this.f5726g = Arrays.copyOf(bArr, ((iMo13826b != -1 ? iMo13826b : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.f5726g;
        int i9 = this.f5727h;
        int i10 = interfaceC3033t.read(bArr2, i9, bArr2.length - i9);
        if (i10 != -1) {
            int i11 = this.f5727h + i10;
            this.f5727h = i11;
            if (iMo13826b == -1 || i11 != iMo13826b) {
                return 0;
            }
        }
        m6244i();
        return -1;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: f */
    public boolean mo2937f(InterfaceC3033t interfaceC3033t) {
        interfaceC3033t.mo13829e(this.f5726g, 0, 6, false);
        this.f5722c.m176g0(this.f5726g, 6);
        if (AbstractC0470h.m2243b(this.f5722c)) {
            return true;
        }
        interfaceC3033t.mo13829e(this.f5726g, 6, 3, false);
        this.f5722c.m176g0(this.f5726g, 9);
        return AbstractC0470h.m2243b(this.f5722c);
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
