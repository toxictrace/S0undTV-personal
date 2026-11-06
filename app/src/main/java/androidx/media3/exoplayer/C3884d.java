package androidx.media3.exoplayer;

import android.text.TextUtils;
import com.s0und.s0undtv.model.AppRelease;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.joda.time.DateTimeConstants;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p064H0.C0767G1;
import p086J4.AbstractC1315o;
import p095K4.AbstractC1451w;
import p095K4.AbstractC1453y;
import p145Q0.C2093r0;
import p145Q0.InterfaceC2039G;
import p172T0.InterfaceC2402s;
import p181U0.C2506a;
import p181U0.C2513h;
import p181U0.InterfaceC2507b;
import p463y0.AbstractC7856N;
import p463y0.C7843A;

/* JADX INFO: renamed from: androidx.media3.exoplayer.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3884d implements InterfaceC3914k0 {

    /* JADX INFO: renamed from: t */
    public static final AbstractC1451w f17689t = AbstractC1451w.m6720G("file", "content", "data", "android.resource", "rawresource", "asset");

    /* JADX INFO: renamed from: a */
    private final AbstractC7856N.c f17690a;

    /* JADX INFO: renamed from: b */
    private final AbstractC7856N.b f17691b;

    /* JADX INFO: renamed from: c */
    private final C2513h f17692c;

    /* JADX INFO: renamed from: d */
    private final long f17693d;

    /* JADX INFO: renamed from: e */
    private final long f17694e;

    /* JADX INFO: renamed from: f */
    private final long f17695f;

    /* JADX INFO: renamed from: g */
    private final long f17696g;

    /* JADX INFO: renamed from: h */
    private final long f17697h;

    /* JADX INFO: renamed from: i */
    private final long f17698i;

    /* JADX INFO: renamed from: j */
    private final long f17699j;

    /* JADX INFO: renamed from: k */
    private final long f17700k;

    /* JADX INFO: renamed from: l */
    private final int f17701l;

    /* JADX INFO: renamed from: m */
    private final boolean f17702m;

    /* JADX INFO: renamed from: n */
    private final boolean f17703n;

    /* JADX INFO: renamed from: o */
    private final long f17704o;

    /* JADX INFO: renamed from: p */
    private final boolean f17705p;

    /* JADX INFO: renamed from: q */
    private final AbstractC1453y f17706q;

    /* JADX INFO: renamed from: r */
    private final ConcurrentHashMap f17707r;

    /* JADX INFO: renamed from: s */
    private long f17708s;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class a implements InterfaceC2507b {

        /* JADX INFO: renamed from: a */
        private final HashMap f17709a = new HashMap();

        /* JADX INFO: renamed from: b */
        private C0767G1 f17710b;

        public a(C0767G1 c0767g1) {
            this.f17710b = c0767g1;
        }

        /* JADX INFO: renamed from: f */
        private void m19513f(C2506a c2506a) {
            b bVar = (b) C3884d.this.f17707r.get((C0767G1) AbstractC1315o.m5662p((C0767G1) this.f17709a.remove(c2506a)));
            if (bVar != null) {
                bVar.m19514a();
            }
        }

        @Override // p181U0.InterfaceC2507b
        /* JADX INFO: renamed from: a */
        public synchronized void mo11960a(C2506a c2506a) {
            C3884d.this.f17692c.mo11960a(c2506a);
            m19513f(c2506a);
        }

        @Override // p181U0.InterfaceC2507b
        /* JADX INFO: renamed from: b */
        public synchronized C2506a mo11961b() {
            C2506a c2506aMo11961b;
            c2506aMo11961b = C3884d.this.f17692c.mo11961b();
            this.f17709a.put(c2506aMo11961b, this.f17710b);
            b bVar = (b) C3884d.this.f17707r.get(this.f17710b);
            if (bVar != null) {
                bVar.m19516c();
            }
            return c2506aMo11961b;
        }

        @Override // p181U0.InterfaceC2507b
        /* JADX INFO: renamed from: c */
        public synchronized void mo11962c() {
            C3884d.this.f17692c.mo11962c();
        }

        @Override // p181U0.InterfaceC2507b
        /* JADX INFO: renamed from: d */
        public synchronized void mo11963d(InterfaceC2507b.a aVar) {
            C3884d.this.f17692c.mo11963d(aVar);
            while (aVar != null) {
                m19513f(aVar.mo9855a());
                aVar = aVar.next();
            }
        }

        @Override // p181U0.InterfaceC2507b
        /* JADX INFO: renamed from: e */
        public synchronized int mo11964e() {
            return C3884d.this.f17692c.mo11964e();
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b {

        /* JADX INFO: renamed from: a */
        public int f17712a = 1;

        /* JADX INFO: renamed from: b */
        public boolean f17713b;

        /* JADX INFO: renamed from: c */
        public int f17714c;

        /* JADX INFO: renamed from: d */
        private int f17715d;

        /* JADX INFO: renamed from: a */
        public synchronized void m19514a() {
            this.f17715d--;
        }

        /* JADX INFO: renamed from: b */
        public synchronized int m19515b() {
            return this.f17715d;
        }

        /* JADX INFO: renamed from: c */
        public synchronized void m19516c() {
            this.f17715d++;
        }
    }

    public C3884d() {
        this(new C2513h(true, 65536), 50000, DateTimeConstants.MILLIS_PER_SECOND, 50000, 50000, DateTimeConstants.MILLIS_PER_SECOND, DateTimeConstants.MILLIS_PER_SECOND, 2000, DateTimeConstants.MILLIS_PER_SECOND, -1, false, true, 0, false);
    }

    /* JADX INFO: renamed from: A */
    private boolean m19483A(boolean z8) {
        return z8 ? this.f17703n : this.f17702m;
    }

    /* JADX INFO: renamed from: B */
    private void m19484B(C0767G1 c0767g1) {
        b bVar = (b) this.f17707r.get(c0767g1);
        if (bVar != null) {
            int i8 = bVar.f17712a - 1;
            bVar.f17712a = i8;
            if (i8 == 0) {
                this.f17707r.remove(c0767g1);
                m19486D();
            }
        }
    }

    /* JADX INFO: renamed from: C */
    private void m19485C(C0767G1 c0767g1) {
        b bVar = (b) AbstractC1315o.m5662p((b) this.f17707r.get(c0767g1));
        int iM19496w = m19496w(c0767g1);
        if (iM19496w == -1) {
            iM19496w = 13107200;
        }
        bVar.f17714c = iM19496w;
        bVar.f17713b = false;
    }

    /* JADX INFO: renamed from: D */
    private void m19486D() {
        if (this.f17707r.isEmpty()) {
            this.f17692c.m11983g();
        } else {
            this.f17692c.m11984h(m19512p());
        }
    }

    /* JADX INFO: renamed from: m */
    private static void m19489m(int i8, int i9, String str, String str2) {
        AbstractC1315o.m5658l(i8 >= i9, "%s cannot be less than %s", str, str2);
    }

    /* JADX INFO: renamed from: q */
    private long m19490q(boolean z8) {
        return z8 ? this.f17700k : this.f17699j;
    }

    /* JADX INFO: renamed from: r */
    private long m19491r(boolean z8) {
        return z8 ? this.f17698i : this.f17697h;
    }

    /* JADX INFO: renamed from: s */
    private static int m19492s(int i8, boolean z8) {
        switch (i8) {
            case -2:
                return 0;
            case AppRelease.NO_UPDATE /* -1 */:
                return 13107200;
            case 0:
                return 144310272;
            case 1:
                return 13107200;
            case 2:
                return z8 ? 19660800 : 131072000;
            case 3:
                return 131072;
            case 4:
                return 26214400;
            case 5:
            case 6:
                return 131072;
            default:
                throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: t */
    private long m19493t(boolean z8) {
        return z8 ? this.f17696g : this.f17695f;
    }

    /* JADX INFO: renamed from: u */
    private long m19494u(boolean z8) {
        return z8 ? this.f17694e : this.f17693d;
    }

    /* JADX INFO: renamed from: v */
    private int m19495v(C0767G1 c0767g1) {
        return ((b) AbstractC1315o.m5662p((b) this.f17707r.get(c0767g1))).f17714c;
    }

    /* JADX INFO: renamed from: w */
    private int m19496w(C0767G1 c0767g1) {
        Integer num = (Integer) this.f17706q.get(c0767g1.f3292a);
        return (num == null || num.intValue() == -1) ? this.f17701l : num.intValue();
    }

    /* JADX INFO: renamed from: x */
    private int m19497x(C0767G1 c0767g1) {
        return ((b) AbstractC1315o.m5662p((b) this.f17707r.get(c0767g1))).m19515b() * this.f17692c.mo11964e();
    }

    /* JADX INFO: renamed from: y */
    private boolean m19498y() {
        Runtime runtime = Runtime.getRuntime();
        long jMaxMemory = runtime.maxMemory();
        return runtime.totalMemory() < jMaxMemory || runtime.freeMemory() + ((long) this.f17692c.m11982f()) >= jMaxMemory / 25;
    }

    /* JADX INFO: renamed from: z */
    private boolean m19499z(InterfaceC3914k0.a aVar) {
        C7843A.h hVar = aVar.f18045b.m36845n(aVar.f18045b.mo2860h(aVar.f18046c.f8606a, this.f17691b).f34501c, this.f17690a).f34524c.f34189b;
        if (hVar == null) {
            return false;
        }
        String scheme = hVar.f34284a.getScheme();
        return TextUtils.isEmpty(scheme) || f17689t.contains(scheme);
    }

    @Override // androidx.media3.exoplayer.InterfaceC3914k0
    /* JADX INFO: renamed from: a */
    public boolean mo19500a(InterfaceC3914k0.a aVar) {
        boolean zM19499z = m19499z(aVar);
        long jM424r0 = AbstractC0144e0.m424r0(aVar.f18048e, aVar.f18049f);
        long jM19490q = aVar.f18051h ? m19490q(zM19499z) : m19491r(zM19499z);
        long j8 = aVar.f18052i;
        if (j8 != -9223372036854775807L) {
            jM19490q = Math.min(j8 / 2, jM19490q);
        }
        if (jM19490q <= 0 || jM424r0 >= jM19490q) {
            return true;
        }
        return !m19483A(zM19499z) && m19497x(aVar.f18044a) >= m19495v(aVar.f18044a);
    }

    @Override // androidx.media3.exoplayer.InterfaceC3914k0
    /* JADX INFO: renamed from: b */
    public boolean mo19501b(C0767G1 c0767g1, AbstractC7856N abstractC7856N, InterfaceC2039G.b bVar, long j8) {
        Iterator it = this.f17707r.values().iterator();
        while (it.hasNext()) {
            if (((b) it.next()).f17713b) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.InterfaceC3914k0
    /* JADX INFO: renamed from: c */
    public void mo19502c(C0767G1 c0767g1) {
        long id = Thread.currentThread().getId();
        long j8 = this.f17708s;
        AbstractC1315o.m5668v(j8 == -1 || j8 == id, "Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).");
        this.f17708s = id;
        b bVar = (b) this.f17707r.get(c0767g1);
        if (bVar == null) {
            this.f17707r.put(c0767g1, new b());
        } else {
            bVar.f17712a++;
        }
        m19485C(c0767g1);
    }

    @Override // androidx.media3.exoplayer.InterfaceC3914k0
    /* JADX INFO: renamed from: d */
    public boolean mo19503d(C0767G1 c0767g1) {
        return this.f17705p;
    }

    @Override // androidx.media3.exoplayer.InterfaceC3914k0
    /* JADX INFO: renamed from: e */
    public boolean mo19504e(InterfaceC3914k0.a aVar) {
        C0767G1 c0767g1 = aVar.f18044a;
        b bVar = (b) AbstractC1315o.m5662p((b) this.f17707r.get(c0767g1));
        boolean z8 = m19497x(c0767g1) >= m19495v(c0767g1);
        if (c0767g1.equals(C0767G1.f3291d)) {
            return !z8;
        }
        boolean zM19499z = m19499z(aVar);
        long jM19494u = m19494u(zM19499z);
        long jM19493t = m19493t(zM19499z);
        float f9 = aVar.f18049f;
        if (f9 > 1.0f) {
            jM19494u = Math.min(AbstractC0144e0.m406l0(jM19494u, f9), jM19493t);
        }
        long jMax = Math.max(jM19494u, 500000L);
        long j8 = aVar.f18048e;
        if (j8 < jMax) {
            boolean zM19483A = m19483A(zM19499z);
            boolean zM19498y = m19498y();
            boolean z9 = (zM19483A && zM19498y) || !z8;
            bVar.f17713b = z9;
            if (!z9 && zM19483A && !zM19498y) {
                AbstractC0172u.m611f("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
            }
            if (!bVar.f17713b && aVar.f18048e < 500000) {
                AbstractC0172u.m613h("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j8 >= jM19493t || z8) {
            bVar.f17713b = false;
        }
        return bVar.f17713b;
    }

    @Override // androidx.media3.exoplayer.InterfaceC3914k0
    /* JADX INFO: renamed from: f */
    public InterfaceC2507b mo19505f(C0767G1 c0767g1) {
        return new a(c0767g1);
    }

    @Override // androidx.media3.exoplayer.InterfaceC3914k0
    /* JADX INFO: renamed from: g */
    public void mo19506g(C0767G1 c0767g1) {
        m19484B(c0767g1);
    }

    @Override // androidx.media3.exoplayer.InterfaceC3914k0
    /* JADX INFO: renamed from: h */
    public void mo19507h(InterfaceC3914k0.a aVar, C2093r0 c2093r0, InterfaceC2402s[] interfaceC2402sArr) {
        int iM19496w = m19496w(aVar.f18044a);
        b bVar = (b) AbstractC1315o.m5662p((b) this.f17707r.get(aVar.f18044a));
        if (iM19496w == -1) {
            iM19496w = m19510n(aVar, interfaceC2402sArr);
        }
        bVar.f17714c = iM19496w;
        m19486D();
    }

    @Override // androidx.media3.exoplayer.InterfaceC3914k0
    /* JADX INFO: renamed from: i */
    public void mo19508i(C0767G1 c0767g1) {
        m19484B(c0767g1);
        if (this.f17707r.isEmpty()) {
            this.f17708s = -1L;
        }
    }

    @Override // androidx.media3.exoplayer.InterfaceC3914k0
    /* JADX INFO: renamed from: j */
    public long mo19509j(C0767G1 c0767g1) {
        return this.f17704o;
    }

    /* JADX INFO: renamed from: n */
    protected int m19510n(InterfaceC3914k0.a aVar, InterfaceC2402s[] interfaceC2402sArr) {
        int iM19511o = m19511o(interfaceC2402sArr);
        if (iM19511o != -1) {
            return iM19511o;
        }
        boolean zM19499z = m19499z(aVar);
        int iM19492s = 0;
        for (InterfaceC2402s interfaceC2402s : interfaceC2402sArr) {
            if (interfaceC2402s != null) {
                iM19492s += m19492s(interfaceC2402s.mo9720a().f34542c, zM19499z);
            }
        }
        return AbstractC0144e0.m417p(iM19492s, 13107200, 210239488);
    }

    /* JADX INFO: renamed from: o */
    protected int m19511o(InterfaceC2402s[] interfaceC2402sArr) {
        return -1;
    }

    /* JADX INFO: renamed from: p */
    int m19512p() {
        Iterator it = this.f17707r.values().iterator();
        int i8 = 0;
        while (it.hasNext()) {
            i8 += ((b) it.next()).f17714c;
        }
        return i8;
    }

    protected C3884d(C2513h c2513h, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, boolean z8, boolean z9, int i17, boolean z10, Map map) {
        m19489m(i12, 0, "bufferForPlaybackMs", "0");
        m19489m(i13, 0, "bufferForPlaybackForLocalPlaybackMs", "0");
        m19489m(i14, 0, "bufferForPlaybackAfterRebufferMs", "0");
        m19489m(i15, 0, "bufferForPlaybackAfterRebufferForLocalPlaybackMs", "0");
        m19489m(i8, i12, "minBufferMs", "bufferForPlaybackMs");
        m19489m(i9, i13, "minBufferForLocalPlaybackMs", "bufferForPlaybackForLocalPlaybackMs");
        m19489m(i8, i14, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        m19489m(i9, i15, "minBufferForLocalPlaybackMs", "bufferForPlaybackAfterRebufferForLocalPlaybackMs");
        m19489m(i10, i8, "maxBufferMs", "minBufferMs");
        m19489m(i11, i9, "maxBufferForLocalPlaybackMs", "minBufferForLocalPlaybackMs");
        m19489m(i17, 0, "backBufferDurationMs", "0");
        this.f17690a = new AbstractC7856N.c();
        this.f17691b = new AbstractC7856N.b();
        this.f17692c = c2513h;
        this.f17693d = AbstractC0144e0.m365W0(i8);
        this.f17694e = AbstractC0144e0.m365W0(i9);
        this.f17695f = AbstractC0144e0.m365W0(i10);
        this.f17696g = AbstractC0144e0.m365W0(i11);
        this.f17697h = AbstractC0144e0.m365W0(i12);
        this.f17698i = AbstractC0144e0.m365W0(i13);
        this.f17699j = AbstractC0144e0.m365W0(i14);
        this.f17700k = AbstractC0144e0.m365W0(i15);
        this.f17701l = i16;
        this.f17702m = z8;
        this.f17703n = z9;
        this.f17704o = AbstractC0144e0.m365W0(i17);
        this.f17705p = z10;
        this.f17707r = new ConcurrentHashMap();
        this.f17706q = AbstractC1453y.m6749c(map);
        this.f17708s = -1L;
    }

    protected C3884d(C2513h c2513h, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, boolean z8, boolean z9, int i17, boolean z10) {
        this(c2513h, i8, i9, i10, i11, i12, i13, i14, i15, i16, z8, z9, i17, z10, AbstractC1453y.m6750j());
    }
}
