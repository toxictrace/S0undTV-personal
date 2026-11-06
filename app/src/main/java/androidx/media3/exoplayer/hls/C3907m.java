package androidx.media3.exoplayer.hls;

import android.net.Uri;
import android.os.Handler;
import android.util.SparseIntArray;
import androidx.media3.exoplayer.C3916l0;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p010B0.C0118I;
import p028D0.C0302v;
import p046F0.C0459i;
import p055G0.C0613M;
import p055G0.C0623X;
import p082J0.InterfaceC1226v;
import p082J0.InterfaceC1228x;
import p086J4.AbstractC1315o;
import p095K4.AbstractC1399E;
import p095K4.AbstractC1451w;
import p131O4.AbstractC1798h;
import p145Q0.C2034B;
import p145Q0.C2067e0;
import p145Q0.C2093r0;
import p145Q0.C2102y;
import p145Q0.InterfaceC2047O;
import p145Q0.InterfaceC2071g0;
import p145Q0.InterfaceC2073h0;
import p154R0.AbstractC2198b;
import p172T0.InterfaceC2402s;
import p181U0.C2520o;
import p181U0.InterfaceC2507b;
import p181U0.InterfaceC2518m;
import p199W0.InterfaceExecutorC2653b;
import p226Z0.AbstractC3009Y;
import p226Z0.C3029p;
import p226Z0.InterfaceC3002Q;
import p226Z0.InterfaceC3010Z;
import p226Z0.InterfaceC3034u;
import p337k1.C6515a;
import p337k1.C6516b;
import p364n1.C6701n;
import p463y0.AbstractC7848F;
import p463y0.C7847E;
import p463y0.C7849G;
import p463y0.C7857O;
import p463y0.C7884s;
import p463y0.C7889x;
import p463y0.InterfaceC7880o;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: androidx.media3.exoplayer.hls.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3907m implements C2520o.b, C2520o.f, InterfaceC2073h0, InterfaceC3034u, C2067e0.d {

    /* JADX INFO: renamed from: m0 */
    private static final Set f17886m0 = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));

    /* JADX INFO: renamed from: A */
    private final ArrayList f17887A;

    /* JADX INFO: renamed from: B */
    private final List f17888B;

    /* JADX INFO: renamed from: C */
    private final Runnable f17889C;

    /* JADX INFO: renamed from: D */
    private final Runnable f17890D;

    /* JADX INFO: renamed from: E */
    private final Handler f17891E;

    /* JADX INFO: renamed from: F */
    private final ArrayList f17892F;

    /* JADX INFO: renamed from: G */
    private final Map f17893G;

    /* JADX INFO: renamed from: H */
    private AbstractC2198b f17894H;

    /* JADX INFO: renamed from: I */
    private d[] f17895I;

    /* JADX INFO: renamed from: J */
    private int[] f17896J;

    /* JADX INFO: renamed from: K */
    private Set f17897K;

    /* JADX INFO: renamed from: L */
    private SparseIntArray f17898L;

    /* JADX INFO: renamed from: M */
    private InterfaceC3010Z f17899M;

    /* JADX INFO: renamed from: N */
    private int f17900N;

    /* JADX INFO: renamed from: O */
    private int f17901O;

    /* JADX INFO: renamed from: P */
    private boolean f17902P;

    /* JADX INFO: renamed from: Q */
    private boolean f17903Q;

    /* JADX INFO: renamed from: R */
    private int f17904R;

    /* JADX INFO: renamed from: S */
    private C7889x f17905S;

    /* JADX INFO: renamed from: T */
    private C7889x f17906T;

    /* JADX INFO: renamed from: U */
    private boolean f17907U;

    /* JADX INFO: renamed from: V */
    private C2093r0 f17908V;

    /* JADX INFO: renamed from: W */
    private Set f17909W;

    /* JADX INFO: renamed from: X */
    private int[] f17910X;

    /* JADX INFO: renamed from: Y */
    private int f17911Y;

    /* JADX INFO: renamed from: Z */
    private boolean f17912Z;

    /* JADX INFO: renamed from: a0 */
    private boolean[] f17913a0;

    /* JADX INFO: renamed from: b0 */
    private boolean[] f17914b0;

    /* JADX INFO: renamed from: c0 */
    private long f17915c0;

    /* JADX INFO: renamed from: d0 */
    private long f17916d0;

    /* JADX INFO: renamed from: e0 */
    private boolean f17917e0;

    /* JADX INFO: renamed from: f0 */
    private boolean f17918f0;

    /* JADX INFO: renamed from: g0 */
    private boolean f17919g0;

    /* JADX INFO: renamed from: h0 */
    private long f17920h0;

    /* JADX INFO: renamed from: i0 */
    private boolean f17921i0;

    /* JADX INFO: renamed from: j0 */
    private long f17922j0;

    /* JADX INFO: renamed from: k0 */
    private C7884s f17923k0;

    /* JADX INFO: renamed from: l0 */
    private C3900f f17924l0;

    /* JADX INFO: renamed from: n */
    private final String f17925n;

    /* JADX INFO: renamed from: o */
    private final int f17926o;

    /* JADX INFO: renamed from: p */
    private final b f17927p;

    /* JADX INFO: renamed from: q */
    private final C3897c f17928q;

    /* JADX INFO: renamed from: r */
    private final InterfaceC2507b f17929r;

    /* JADX INFO: renamed from: s */
    private final C7889x f17930s;

    /* JADX INFO: renamed from: t */
    private final InterfaceC1228x f17931t;

    /* JADX INFO: renamed from: u */
    private final InterfaceC1226v.a f17932u;

    /* JADX INFO: renamed from: v */
    private final InterfaceC2518m f17933v;

    /* JADX INFO: renamed from: w */
    private final C2520o f17934w;

    /* JADX INFO: renamed from: x */
    private final InterfaceC2047O.a f17935x;

    /* JADX INFO: renamed from: y */
    private final int f17936y;

    /* JADX INFO: renamed from: z */
    private final C3897c.b f17937z;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.hls.m$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b extends InterfaceC2073h0.a {
        /* JADX INFO: renamed from: g */
        void mo19629g();

        /* JADX INFO: renamed from: n */
        void mo19630n(Uri uri);
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.hls.m$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c implements InterfaceC3010Z {

        /* JADX INFO: renamed from: g */
        private static final C7889x f17938g = new C7889x.b().m37095G0("application/id3").m37104U();

        /* JADX INFO: renamed from: h */
        private static final C7889x f17939h = new C7889x.b().m37095G0("application/x-emsg").m37104U();

        /* JADX INFO: renamed from: a */
        private final C6516b f17940a = new C6516b();

        /* JADX INFO: renamed from: b */
        private final InterfaceC3010Z f17941b;

        /* JADX INFO: renamed from: c */
        private final C7889x f17942c;

        /* JADX INFO: renamed from: d */
        private C7889x f17943d;

        /* JADX INFO: renamed from: e */
        private byte[] f17944e;

        /* JADX INFO: renamed from: f */
        private int f17945f;

        public c(InterfaceC3010Z interfaceC3010Z, int i8) {
            this.f17941b = interfaceC3010Z;
            if (i8 == 1) {
                this.f17942c = f17938g;
            } else {
                if (i8 != 3) {
                    throw new IllegalArgumentException("Unknown metadataType: " + i8);
                }
                this.f17942c = f17939h;
            }
            this.f17944e = new byte[0];
            this.f17945f = 0;
        }

        /* JADX INFO: renamed from: h */
        private boolean m19690h(C6515a c6515a) {
            C7889x c7889xMo863a = c6515a.mo863a();
            return c7889xMo863a != null && Objects.equals(this.f17942c.f34893q, c7889xMo863a.f34893q);
        }

        /* JADX INFO: renamed from: i */
        private void m19691i(int i8) {
            byte[] bArr = this.f17944e;
            if (bArr.length < i8) {
                this.f17944e = Arrays.copyOf(bArr, i8 + (i8 / 2));
            }
        }

        /* JADX INFO: renamed from: j */
        private C0118I m19692j(int i8, int i9) {
            int i10 = this.f17945f - i9;
            C0118I c0118i = new C0118I(Arrays.copyOfRange(this.f17944e, i10 - i8, i10));
            byte[] bArr = this.f17944e;
            System.arraycopy(bArr, i10, bArr, 0, i9);
            this.f17945f = i9;
            return c0118i;
        }

        @Override // p226Z0.InterfaceC3010Z
        /* JADX INFO: renamed from: a */
        public int mo9801a(InterfaceC7880o interfaceC7880o, int i8, boolean z8, int i9) throws EOFException {
            m19691i(this.f17945f + i8);
            int i10 = interfaceC7880o.read(this.f17944e, this.f17945f, i8);
            if (i10 != -1) {
                this.f17945f += i10;
                return i10;
            }
            if (z8) {
                return -1;
            }
            throw new EOFException();
        }

        @Override // p226Z0.InterfaceC3010Z
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo9915b(long j8) {
            AbstractC3009Y.m13869a(this, j8);
        }

        @Override // p226Z0.InterfaceC3010Z
        /* JADX INFO: renamed from: c */
        public void mo9917c(C7889x c7889x) {
            this.f17943d = c7889x;
            this.f17941b.mo9917c(this.f17942c);
        }

        @Override // p226Z0.InterfaceC3010Z
        /* JADX INFO: renamed from: d */
        public void mo9802d(C0118I c0118i, int i8, int i9) {
            m19691i(this.f17945f + i8);
            c0118i.m189x(this.f17944e, this.f17945f, i8);
            this.f17945f += i8;
        }

        @Override // p226Z0.InterfaceC3010Z
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void mo9803e(C0118I c0118i, int i8) {
            AbstractC3009Y.m13871c(this, c0118i, i8);
        }

        @Override // p226Z0.InterfaceC3010Z
        /* JADX INFO: renamed from: f */
        public void mo9804f(long j8, int i8, int i9, int i10, InterfaceC3010Z.a aVar) {
            AbstractC1315o.m5662p(this.f17943d);
            C0118I c0118iM19692j = m19692j(i9, i10);
            if (!Objects.equals(this.f17943d.f34893q, this.f17942c.f34893q)) {
                if (!"application/x-emsg".equals(this.f17943d.f34893q)) {
                    AbstractC0172u.m613h("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.f17943d.f34893q);
                    return;
                }
                C6515a c6515aM31867c = this.f17940a.m31867c(c0118iM19692j);
                if (!m19690h(c6515aM31867c)) {
                    AbstractC0172u.m613h("HlsSampleStreamWrapper", String.format("Ignoring EMSG. Expected it to contain wrapped %s but actual wrapped format: %s", this.f17942c.f34893q, c6515aM31867c.mo863a()));
                    return;
                }
                c0118iM19692j = new C0118I((byte[]) AbstractC1315o.m5662p(c6515aM31867c.mo865c()));
            }
            int iM167b = c0118iM19692j.m167b();
            this.f17941b.mo9803e(c0118iM19692j, iM167b);
            this.f17941b.mo9804f(j8, i8, iM167b, 0, aVar);
        }

        @Override // p226Z0.InterfaceC3010Z
        /* JADX INFO: renamed from: g */
        public /* synthetic */ int mo9805g(InterfaceC7880o interfaceC7880o, int i8, boolean z8) {
            return AbstractC3009Y.m13870b(this, interfaceC7880o, i8, z8);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.hls.m$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class d extends C2067e0 {

        /* JADX INFO: renamed from: K */
        private final Map f17946K;

        /* JADX INFO: renamed from: L */
        private C7884s f17947L;

        /* JADX INFO: renamed from: m0 */
        private C7847E m19693m0(C7847E c7847e) {
            if (c7847e == null) {
                return null;
            }
            int iM36748j = c7847e.m36748j();
            int i8 = 0;
            int i9 = 0;
            while (true) {
                if (i9 >= iM36748j) {
                    i9 = -1;
                    break;
                }
                C7847E.a aVarM36743e = c7847e.m36743e(i9);
                if ((aVarM36743e instanceof C6701n) && "com.apple.streaming.transportStreamTimestamp".equals(((C6701n) aVarM36743e).f29425b)) {
                    break;
                }
                i9++;
            }
            if (i9 == -1) {
                return c7847e;
            }
            if (iM36748j == 1) {
                return null;
            }
            C7847E.a[] aVarArr = new C7847E.a[iM36748j - 1];
            while (i8 < iM36748j) {
                if (i8 != i9) {
                    aVarArr[i8 < i9 ? i8 : i8 - 1] = c7847e.m36743e(i8);
                }
                i8++;
            }
            return new C7847E(aVarArr);
        }

        @Override // p145Q0.C2067e0, p226Z0.InterfaceC3010Z
        /* JADX INFO: renamed from: f */
        public void mo9804f(long j8, int i8, int i9, int i10, InterfaceC3010Z.a aVar) {
            super.mo9804f(j8, i8, i9, i10, aVar);
        }

        /* JADX INFO: renamed from: n0 */
        public void m19694n0(C7884s c7884s) {
            this.f17947L = c7884s;
            m9905K();
        }

        /* JADX INFO: renamed from: o0 */
        public void m19695o0(C3900f c3900f) {
            m9924j0(c3900f.f17836l);
        }

        @Override // p145Q0.C2067e0
        /* JADX INFO: renamed from: w */
        public C7889x mo9929w(C7889x c7889x) {
            C7884s c7884s;
            C7884s c7884s2 = this.f17947L;
            if (c7884s2 == null) {
                c7884s2 = c7889x.f34897u;
            }
            if (c7884s2 != null && (c7884s = (C7884s) this.f17946K.get(c7884s2.f34802p)) != null) {
                c7884s2 = c7884s;
            }
            C7847E c7847eM19693m0 = m19693m0(c7889x.f34889m);
            if (c7884s2 != c7889x.f34897u || c7847eM19693m0 != c7889x.f34889m) {
                c7889x = c7889x.m37038b().m37118i0(c7884s2).m37133x0(c7847eM19693m0).m37104U();
            }
            return super.mo9929w(c7889x);
        }

        private d(InterfaceC2507b interfaceC2507b, InterfaceC1228x interfaceC1228x, InterfaceC1226v.a aVar, Map map) {
            super(interfaceC2507b, interfaceC1228x, aVar);
            this.f17946K = map;
        }
    }

    public C3907m(String str, int i8, b bVar, C3897c c3897c, Map map, InterfaceC2507b interfaceC2507b, long j8, C7889x c7889x, InterfaceC1228x interfaceC1228x, InterfaceC1226v.a aVar, InterfaceC2518m interfaceC2518m, InterfaceC2047O.a aVar2, int i9, InterfaceExecutorC2653b interfaceExecutorC2653b) {
        this.f17925n = str;
        this.f17926o = i8;
        this.f17927p = bVar;
        this.f17928q = c3897c;
        this.f17893G = map;
        this.f17929r = interfaceC2507b;
        this.f17930s = c7889x;
        this.f17931t = interfaceC1228x;
        this.f17932u = aVar;
        this.f17933v = interfaceC2518m;
        this.f17935x = aVar2;
        this.f17936y = i9;
        this.f17934w = interfaceExecutorC2653b != null ? new C2520o(interfaceExecutorC2653b) : new C2520o("Loader:HlsSampleStreamWrapper");
        this.f17937z = new C3897c.b();
        this.f17896J = new int[0];
        Set set = f17886m0;
        this.f17897K = new HashSet(set.size());
        this.f17898L = new SparseIntArray(set.size());
        this.f17895I = new d[0];
        this.f17914b0 = new boolean[0];
        this.f17913a0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.f17887A = arrayList;
        this.f17888B = Collections.unmodifiableList(arrayList);
        this.f17892F = new ArrayList();
        this.f17889C = new Runnable() { // from class: androidx.media3.exoplayer.hls.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f17882n.m19654Y();
            }
        };
        this.f17890D = new Runnable() { // from class: androidx.media3.exoplayer.hls.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f17883n.m19655i0();
            }
        };
        this.f17891E = AbstractC0144e0.m318A();
        this.f17915c0 = j8;
        this.f17916d0 = j8;
        this.f17920h0 = Long.MIN_VALUE;
    }

    /* JADX INFO: renamed from: B */
    private void m19635B() {
        AbstractC1315o.m5667u(this.f17903Q);
        AbstractC1315o.m5662p(this.f17908V);
        AbstractC1315o.m5662p(this.f17909W);
    }

    /* JADX INFO: renamed from: D */
    private void m19636D() {
        C7889x c7889x;
        int length = this.f17895I.length;
        int i8 = -2;
        int i9 = -1;
        int i10 = 0;
        while (true) {
            int i11 = 2;
            if (i10 >= length) {
                break;
            }
            String str = ((C7889x) AbstractC1315o.m5662p(this.f17895I[i10].m9902F())).f34893q;
            if (!AbstractC7848F.m36767s(str)) {
                i11 = AbstractC7848F.m36763o(str) ? 1 : AbstractC7848F.m36766r(str) ? 3 : -2;
            }
            if (m19648Q(i11) > m19648Q(i8)) {
                i9 = i10;
                i8 = i11;
            } else if (i11 == i8 && i9 != -1) {
                i9 = -1;
            }
            i10++;
        }
        C7857O c7857oM19583o = this.f17928q.m19583o();
        int i12 = c7857oM19583o.f34540a;
        this.f17911Y = -1;
        this.f17910X = new int[length];
        for (int i13 = 0; i13 < length; i13++) {
            this.f17910X[i13] = i13;
        }
        C7857O[] c7857oArr = new C7857O[length];
        int i14 = 0;
        while (i14 < length) {
            C7889x c7889x2 = (C7889x) AbstractC1315o.m5662p(this.f17895I[i14].m9902F());
            if (i14 == i9) {
                C7889x[] c7889xArr = new C7889x[i12];
                for (int i15 = 0; i15 < i12; i15++) {
                    C7889x c7889xM36879a = c7857oM19583o.m36879a(i15);
                    if (i8 == 1 && (c7889x = this.f17930s) != null) {
                        c7889xM36879a = c7889xM36879a.m37042i(c7889x);
                    }
                    c7889xArr[i15] = i12 == 1 ? c7889x2.m37042i(c7889xM36879a) : m19641J(c7889xM36879a, c7889x2, true);
                }
                c7857oArr[i14] = new C7857O(this.f17925n, c7889xArr);
                this.f17911Y = i14;
            } else {
                C7889x c7889x3 = (i8 == 2 && AbstractC7848F.m36763o(c7889x2.f34893q)) ? this.f17930s : null;
                StringBuilder sb = new StringBuilder();
                sb.append(this.f17925n);
                sb.append(":muxed:");
                sb.append(i14 < i9 ? i14 : i14 - 1);
                c7857oArr[i14] = new C7857O(sb.toString(), m19641J(c7889x3, c7889x2, false).m37038b().m37091C0(this.f17925n).m37104U());
            }
            i14++;
        }
        this.f17908V = m19640I(c7857oArr);
        AbstractC1315o.m5667u(this.f17909W == null);
        this.f17909W = Collections.EMPTY_SET;
    }

    /* JADX INFO: renamed from: E */
    private boolean m19637E(int i8) {
        for (int i9 = i8; i9 < this.f17887A.size(); i9++) {
            if (((C3900f) this.f17887A.get(i9)).m19612y()) {
                return false;
            }
        }
        C3900f c3900f = (C3900f) this.f17887A.get(i8);
        for (int i10 = 0; i10 < this.f17895I.length; i10++) {
            if (this.f17895I[i10].m9900C() > c3900f.m19605n(i10)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: G */
    private static C3029p m19638G(int i8, int i9) {
        AbstractC0172u.m613h("HlsSampleStreamWrapper", "Unmapped track with id " + i8 + " of type " + i9);
        return new C3029p();
    }

    /* JADX INFO: renamed from: H */
    private C2067e0 m19639H(int i8, int i9) {
        int length = this.f17895I.length;
        boolean z8 = true;
        if (i9 != 1 && i9 != 2) {
            z8 = false;
        }
        d dVar = new d(this.f17929r, this.f17931t, this.f17932u, this.f17893G);
        dVar.m9921f0(this.f17915c0);
        if (z8) {
            dVar.m19694n0(this.f17923k0);
        }
        dVar.m9920e0(this.f17922j0);
        C3900f c3900f = this.f17924l0;
        if (c3900f != null) {
            dVar.m19695o0(c3900f);
        }
        dVar.m9922h0(this);
        int i10 = length + 1;
        int[] iArrCopyOf = Arrays.copyOf(this.f17896J, i10);
        this.f17896J = iArrCopyOf;
        iArrCopyOf[length] = i8;
        this.f17895I = (d[]) AbstractC0144e0.m377b1(this.f17895I, dVar);
        boolean[] zArrCopyOf = Arrays.copyOf(this.f17914b0, i10);
        this.f17914b0 = zArrCopyOf;
        zArrCopyOf[length] = z8;
        this.f17912Z |= z8;
        this.f17897K.add(Integer.valueOf(i9));
        this.f17898L.append(i9, length);
        if (m19648Q(i9) > m19648Q(this.f17900N)) {
            this.f17901O = length;
            this.f17900N = i9;
        }
        this.f17913a0 = Arrays.copyOf(this.f17913a0, i10);
        return dVar;
    }

    /* JADX INFO: renamed from: I */
    private C2093r0 m19640I(C7857O[] c7857oArr) {
        for (int i8 = 0; i8 < c7857oArr.length; i8++) {
            C7857O c7857o = c7857oArr[i8];
            C7889x[] c7889xArr = new C7889x[c7857o.f34540a];
            for (int i9 = 0; i9 < c7857o.f34540a; i9++) {
                C7889x c7889xM36879a = c7857o.m36879a(i9);
                c7889xArr[i9] = c7889xM36879a.m37039c(this.f17931t.mo5375d(c7889xM36879a));
            }
            c7857oArr[i8] = new C7857O(c7857o.f34541b, c7889xArr);
        }
        return new C2093r0(c7857oArr);
    }

    /* JADX INFO: renamed from: J */
    private static C7889x m19641J(C7889x c7889x, C7889x c7889x2, boolean z8) {
        String strM36752d;
        String strM36755g;
        if (c7889x == null) {
            return c7889x2;
        }
        int iM36759k = AbstractC7848F.m36759k(c7889x2.f34893q);
        if (AbstractC0144e0.m356S(c7889x.f34888l, iM36759k) == 1) {
            strM36752d = AbstractC0144e0.m358T(c7889x.f34888l, iM36759k);
            strM36755g = AbstractC7848F.m36755g(strM36752d);
        } else {
            strM36752d = AbstractC7848F.m36752d(c7889x.f34888l, c7889x2.f34893q);
            strM36755g = c7889x2.f34893q;
        }
        C7889x.b bVarM37110a0 = c7889x2.m37038b().m37125p0(c7889x.f34877a).m37127r0(c7889x.f34878b).m37128s0(c7889x.f34879c).m37129t0(c7889x.f34880d).m37097I0(c7889x.f34881e).m37093E0(c7889x.f34882f).m37107X(z8 ? c7889x.f34885i : -1).m37089A0(z8 ? c7889x.f34886j : -1).m37110a0(strM36752d);
        if (iM36759k == 2) {
            bVarM37110a0.m37103O0(c7889x.f34900x).m37123n0(c7889x.f34901y).m37121l0(c7889x.f34857C);
        }
        if (strM36755g != null) {
            bVarM37110a0.m37095G0(strM36755g);
        }
        int i8 = c7889x.f34865K;
        if (i8 != -1 && iM36759k == 1) {
            bVarM37110a0.m37108Y(i8);
        }
        C7847E c7847eM36741b = c7889x.f34889m;
        if (c7847eM36741b != null) {
            C7847E c7847e = c7889x2.f34889m;
            if (c7847e != null) {
                c7847eM36741b = c7847e.m36741b(c7847eM36741b);
            }
            bVarM37110a0.m37133x0(c7847eM36741b);
        }
        return bVarM37110a0.m37104U();
    }

    /* JADX INFO: renamed from: K */
    private void m19642K(int i8) {
        AbstractC1315o.m5667u(!this.f17934w.m12011i());
        while (true) {
            if (i8 >= this.f17887A.size()) {
                i8 = -1;
                break;
            } else if (m19637E(i8)) {
                break;
            } else {
                i8++;
            }
        }
        if (i8 == -1) {
            return;
        }
        long j8 = m19646O().f9287h;
        C3900f c3900fM19643L = m19643L(i8);
        if (this.f17887A.isEmpty()) {
            this.f17916d0 = Math.max(this.f17915c0, c3900fM19643L.f9286g);
        } else {
            ((C3900f) AbstractC1399E.m6385d(this.f17887A)).m19608q();
        }
        this.f17919g0 = false;
        this.f17935x.m9714y(this.f17900N, c3900fM19643L.f9286g, j8);
    }

    /* JADX INFO: renamed from: L */
    private C3900f m19643L(int i8) {
        C3900f c3900f = (C3900f) this.f17887A.get(i8);
        ArrayList arrayList = this.f17887A;
        AbstractC0144e0.m401j1(arrayList, i8, arrayList.size());
        for (int i9 = 0; i9 < this.f17895I.length; i9++) {
            this.f17895I[i9].m9928t(c3900f.m19605n(i9));
        }
        return c3900f;
    }

    /* JADX INFO: renamed from: M */
    private boolean m19644M(C3900f c3900f) {
        int i8 = c3900f.f17836l;
        int length = this.f17895I.length;
        for (int i9 = 0; i9 < length; i9++) {
            if (this.f17913a0[i9] && this.f17895I[i9].m9909S() == i8) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: N */
    private static boolean m19645N(C7889x c7889x, C7889x c7889x2) {
        String str = c7889x.f34893q;
        String str2 = c7889x2.f34893q;
        int iM36759k = AbstractC7848F.m36759k(str);
        if (iM36759k != 3) {
            return iM36759k == AbstractC7848F.m36759k(str2);
        }
        if (Objects.equals(str, str2)) {
            return !("application/cea-608".equals(str) || "application/cea-708".equals(str)) || c7889x.f34871Q == c7889x2.f34871Q;
        }
        return false;
    }

    /* JADX INFO: renamed from: O */
    private C3900f m19646O() {
        ArrayList arrayList = this.f17887A;
        return (C3900f) arrayList.get(arrayList.size() - 1);
    }

    /* JADX INFO: renamed from: P */
    private InterfaceC3010Z m19647P(int i8, int i9) {
        AbstractC1315o.m5650d(f17886m0.contains(Integer.valueOf(i9)));
        int i10 = this.f17898L.get(i9, -1);
        if (i10 == -1) {
            return null;
        }
        if (this.f17897K.add(Integer.valueOf(i9))) {
            this.f17896J[i10] = i8;
        }
        return this.f17896J[i10] == i8 ? this.f17895I[i10] : m19638G(i8, i9);
    }

    /* JADX INFO: renamed from: Q */
    private static int m19648Q(int i8) {
        if (i8 == 1) {
            return 2;
        }
        if (i8 != 2) {
            return i8 != 3 ? 0 : 1;
        }
        return 3;
    }

    /* JADX INFO: renamed from: R */
    private void m19649R(C3900f c3900f) {
        this.f17924l0 = c3900f;
        this.f17905S = c3900f.f9283d;
        this.f17916d0 = -9223372036854775807L;
        this.f17887A.add(c3900f);
        AbstractC1451w.a aVarM6726u = AbstractC1451w.m6726u();
        for (d dVar : this.f17895I) {
            aVarM6726u.mo6354a(Integer.valueOf(dVar.m9903H()));
        }
        c3900f.m19607p(this, aVarM6726u.m6738k());
        for (d dVar2 : this.f17895I) {
            dVar2.m19695o0(c3900f);
            if (c3900f.m19612y()) {
                dVar2.m9925k0();
            }
        }
    }

    /* JADX INFO: renamed from: S */
    private static boolean m19650S(AbstractC2198b abstractC2198b) {
        return abstractC2198b instanceof C3900f;
    }

    /* JADX INFO: renamed from: T */
    private boolean m19651T() {
        return this.f17916d0 != -9223372036854775807L;
    }

    /* JADX INFO: renamed from: W */
    private void m19652W() {
        int i8 = this.f17908V.f9000a;
        int[] iArr = new int[i8];
        this.f17910X = iArr;
        Arrays.fill(iArr, -1);
        int i9 = 0;
        for (int i10 = 0; i10 < i8; i10++) {
            int i11 = 0;
            while (true) {
                d[] dVarArr = this.f17895I;
                if (i11 >= dVarArr.length) {
                    break;
                }
                if (m19645N((C7889x) AbstractC1315o.m5662p(dVarArr[i11].m9902F()), this.f17908V.m10017b(i10).m36879a(0))) {
                    this.f17910X[i10] = i11;
                    break;
                }
                i11++;
            }
        }
        ArrayList arrayList = this.f17892F;
        int size = arrayList.size();
        while (i9 < size) {
            Object obj = arrayList.get(i9);
            i9++;
            ((C3903i) obj).m19632e();
        }
    }

    /* JADX INFO: renamed from: X */
    private void m19653X(C3900f c3900f) {
        if (this.f17887A.isEmpty()) {
            return;
        }
        if (!m19646O().m19610s()) {
            m19642K(this.f17887A.size() - 1);
        }
        if (c3900f.f17839o && c3900f.m19612y()) {
            for (int size = this.f17887A.size() - 1; size >= 0; size--) {
                long j8 = ((C3900f) this.f17887A.get(size)).f9286g;
                long j9 = c3900f.f9286g;
                if (j8 < j9) {
                    return;
                }
                if (j8 == j9 && m19637E(size)) {
                    m19642K(size);
                    c3900f.m19604j();
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public void m19654Y() {
        if (!this.f17907U && this.f17910X == null && this.f17902P) {
            for (d dVar : this.f17895I) {
                if (dVar.m9902F() == null) {
                    return;
                }
            }
            if (this.f17908V != null) {
                m19652W();
                return;
            }
            m19636D();
            m19658s0();
            this.f17927p.mo19629g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public void m19655i0() {
        for (d dVar : this.f17895I) {
            dVar.m9919d0(this.f17920h0);
        }
        this.f17902P = true;
        m19654Y();
    }

    /* JADX INFO: renamed from: m0 */
    private void m19656m0() {
        for (d dVar : this.f17895I) {
            dVar.m9914Y(this.f17917e0);
        }
        this.f17917e0 = false;
    }

    /* JADX INFO: renamed from: n0 */
    private boolean m19657n0(long j8, C3900f c3900f) throws Throwable {
        boolean zM9918c0;
        int length = this.f17895I.length;
        int i8 = 0;
        while (true) {
            boolean z8 = true;
            if (i8 >= length) {
                return true;
            }
            d dVar = this.f17895I[i8];
            if (c3900f != null) {
                zM9918c0 = dVar.m9916b0(c3900f.m19605n(i8));
            } else {
                long jMo9644b = mo9644b();
                if (jMo9644b != Long.MIN_VALUE && j8 >= jMo9644b) {
                    z8 = false;
                }
                zM9918c0 = dVar.m9918c0(j8, z8);
            }
            if (!zM9918c0 && (this.f17914b0[i8] || !this.f17912Z)) {
                return false;
            }
            i8++;
        }
    }

    /* JADX INFO: renamed from: s0 */
    private void m19658s0() {
        this.f17903Q = true;
    }

    /* JADX INFO: renamed from: x0 */
    private void m19659x0(InterfaceC2071g0[] interfaceC2071g0Arr) {
        this.f17892F.clear();
        for (InterfaceC2071g0 interfaceC2071g0 : interfaceC2071g0Arr) {
            if (interfaceC2071g0 != null) {
                this.f17892F.add((C3903i) interfaceC2071g0);
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public int m19662C(int i8) {
        m19635B();
        AbstractC1315o.m5662p(this.f17910X);
        int i9 = this.f17910X[i8];
        if (i9 == -1) {
            return this.f17909W.contains(this.f17908V.m10017b(i8)) ? -3 : -2;
        }
        boolean[] zArr = this.f17913a0;
        if (zArr[i9]) {
            return -2;
        }
        zArr[i9] = true;
        return i9;
    }

    /* JADX INFO: renamed from: F */
    public void m19663F() {
        if (this.f17903Q) {
            return;
        }
        mo9643a(new C3916l0.b().m19891f(this.f17915c0).m19889d());
    }

    /* JADX INFO: renamed from: U */
    public boolean m19664U(int i8) {
        return !m19651T() && this.f17895I[i8].m9907N(this.f17919g0);
    }

    /* JADX INFO: renamed from: V */
    public boolean m19665V() {
        return this.f17900N == 2;
    }

    /* JADX INFO: renamed from: Z */
    public void m19666Z() {
        this.f17934w.m12012j();
        this.f17928q.m19586t();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b0  */
    @Override // p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: a */
    public boolean mo9643a(C3916l0 c3916l0) {
        List list;
        long j8;
        long j9;
        boolean z8;
        if (this.f17919g0 || this.f17934w.m12011i() || this.f17934w.m12010h()) {
            return false;
        }
        if (m19651T()) {
            List list2 = Collections.EMPTY_LIST;
            long j10 = this.f17916d0;
            for (d dVar : this.f17895I) {
                dVar.m9921f0(this.f17916d0);
            }
            list = list2;
            j8 = j10;
            j9 = j8;
        } else {
            List list3 = this.f17888B;
            C3900f c3900fM19646O = m19646O();
            long jM19606o = (c3900fM19646O.m19609r() && c3900fM19646O.m19610s()) ? c3900fM19646O.m19606o() : Math.max(this.f17915c0, c3900fM19646O.f9286g);
            long jMax = this.f17915c0;
            if (this.f17902P) {
                for (d dVar2 : this.f17895I) {
                    jMax = Math.max(jMax, dVar2.m9899A());
                }
            }
            list = list3;
            j8 = jM19606o;
            j9 = jMax;
        }
        this.f17937z.m19593a();
        this.f17928q.m19580i(c3916l0, j8, j9, list, this.f17903Q || !list.isEmpty(), this.f17937z);
        C3897c.b bVar = this.f17937z;
        boolean z9 = bVar.f17808b;
        AbstractC2198b abstractC2198b = bVar.f17807a;
        Uri uri = bVar.f17809c;
        if (abstractC2198b != null) {
            long j11 = this.f17920h0;
            if (j11 == Long.MIN_VALUE || abstractC2198b.f9286g < j11) {
                z8 = false;
            } else {
                z8 = true;
            }
        } else {
            z8 = false;
        }
        if (z9 || z8) {
            this.f17916d0 = -9223372036854775807L;
            this.f17919g0 = true;
            return true;
        }
        if (abstractC2198b == null) {
            if (uri != null) {
                this.f17927p.mo19630n(uri);
            }
            return false;
        }
        if (m19650S(abstractC2198b)) {
            C3900f c3900f = (C3900f) abstractC2198b;
            m19653X(c3900f);
            m19649R(c3900f);
        }
        this.f17894H = abstractC2198b;
        this.f17934w.m12016n(abstractC2198b, this, this.f17933v.mo11999d(abstractC2198b.f9282c));
        return true;
    }

    /* JADX INFO: renamed from: a0 */
    public void m19667a0(int i8) {
        m19666Z();
        this.f17895I[i8].m9908P();
    }

    @Override // p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: b */
    public long mo9644b() {
        if (m19651T()) {
            return this.f17916d0;
        }
        if (this.f17919g0) {
            return Long.MIN_VALUE;
        }
        return m19646O().f9287h;
    }

    @Override // p181U0.C2520o.b
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public void mo7067w(AbstractC2198b abstractC2198b, long j8, long j9, boolean z8) {
        this.f17894H = null;
        C2102y c2102yM10045i = new C2102y.b(abstractC2198b.f9280a, abstractC2198b.f9281b, j8).m10051o(abstractC2198b.m10348f()).m10050n(abstractC2198b.f9288i).m10049m(abstractC2198b.m10347e()).m10047k(j9).m10046j(abstractC2198b.m10345b()).m10045i();
        this.f17933v.mo11997b(abstractC2198b.f9280a);
        this.f17935x.m9702m(c2102yM10045i, abstractC2198b.f9282c, this.f17926o, abstractC2198b.f9283d, abstractC2198b.f9284e, abstractC2198b.f9285f, abstractC2198b.f9286g, abstractC2198b.f9287h);
        if (z8) {
            return;
        }
        if (m19651T() || this.f17904R == 0) {
            m19656m0();
        }
        if (this.f17904R > 0) {
            this.f17927p.mo9717f(this);
        }
    }

    @Override // p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: c */
    public boolean mo9645c() {
        return this.f17934w.m12011i();
    }

    @Override // p181U0.C2520o.b
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public void mo7064s(AbstractC2198b abstractC2198b, long j8, long j9) {
        this.f17894H = null;
        this.f17928q.m19589w(abstractC2198b);
        C2102y c2102yM10045i = new C2102y.b(abstractC2198b.f9280a, abstractC2198b.f9281b, j8).m10051o(abstractC2198b.m10348f()).m10050n(abstractC2198b.f9288i).m10049m(abstractC2198b.m10347e()).m10047k(j9).m10046j(abstractC2198b.m10345b()).m10045i();
        this.f17933v.mo11997b(abstractC2198b.f9280a);
        this.f17935x.m9705p(c2102yM10045i, abstractC2198b.f9282c, this.f17926o, abstractC2198b.f9283d, abstractC2198b.f9284e, abstractC2198b.f9285f, abstractC2198b.f9286g, abstractC2198b.f9287h);
        if (this.f17903Q) {
            this.f17927p.mo9717f(this);
        } else {
            mo9643a(new C3916l0.b().m19891f(this.f17915c0).m19889d());
        }
    }

    @Override // p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: d */
    public long mo9646d() {
        if (this.f17919g0) {
            return Long.MIN_VALUE;
        }
        if (m19651T()) {
            return this.f17916d0;
        }
        long jMax = this.f17915c0;
        C3900f c3900fM19646O = m19646O();
        if (!c3900fM19646O.m19609r()) {
            if (this.f17887A.size() > 1) {
                ArrayList arrayList = this.f17887A;
                c3900fM19646O = (C3900f) arrayList.get(arrayList.size() - 2);
            } else {
                c3900fM19646O = null;
            }
        }
        if (c3900fM19646O != null) {
            jMax = Math.max(jMax, c3900fM19646O.f9287h);
        }
        if (this.f17902P) {
            for (d dVar : this.f17895I) {
                jMax = Math.max(jMax, dVar.m9932z());
            }
        }
        return jMax;
    }

    @Override // p181U0.C2520o.b
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public C2520o.c mo7061p(AbstractC2198b abstractC2198b, long j8, long j9, IOException iOException, int i8) {
        C2520o.c cVarM12007g;
        int i9;
        boolean zM19650S = m19650S(abstractC2198b);
        if (zM19650S && !((C3900f) abstractC2198b).m19610s() && (iOException instanceof C0302v) && ((i9 = ((C0302v) iOException).f1159q) == 410 || i9 == 404)) {
            return C2520o.f10745d;
        }
        long jM10345b = abstractC2198b.m10345b();
        C2102y c2102yM10045i = new C2102y.b(abstractC2198b.f9280a, abstractC2198b.f9281b, j8).m10051o(abstractC2198b.m10348f()).m10050n(abstractC2198b.f9288i).m10049m(abstractC2198b.m10347e()).m10047k(j9).m10046j(jM10345b).m10045i();
        InterfaceC2518m.c cVar = new InterfaceC2518m.c(c2102yM10045i, new C2034B(abstractC2198b.f9282c, this.f17926o, abstractC2198b.f9283d, abstractC2198b.f9284e, abstractC2198b.f9285f, AbstractC0144e0.m323B1(abstractC2198b.f9286g), AbstractC0144e0.m323B1(abstractC2198b.f9287h)), iOException, i8);
        boolean zM19588v = this.f17928q.m19588v(abstractC2198b, this.f17933v.mo11998c(this.f17928q.m19575a(abstractC2198b), cVar));
        if (zM19588v) {
            if (zM19650S && jM10345b == 0) {
                ArrayList arrayList = this.f17887A;
                AbstractC1315o.m5667u(((C3900f) arrayList.remove(arrayList.size() - 1)) == abstractC2198b);
                if (this.f17887A.isEmpty()) {
                    this.f17916d0 = this.f17915c0;
                } else {
                    ((C3900f) AbstractC1399E.m6385d(this.f17887A)).m19608q();
                }
            }
            cVarM12007g = C2520o.f10747f;
        } else {
            long jMo11996a = this.f17933v.mo11996a(cVar);
            cVarM12007g = jMo11996a != -9223372036854775807L ? C2520o.m12007g(false, jMo11996a) : C2520o.f10748g;
        }
        C2520o.c cVar2 = cVarM12007g;
        boolean zM12019c = cVar2.m12019c();
        this.f17935x.m9707r(c2102yM10045i, abstractC2198b.f9282c, this.f17926o, abstractC2198b.f9283d, abstractC2198b.f9284e, abstractC2198b.f9285f, abstractC2198b.f9286g, abstractC2198b.f9287h, iOException, !zM12019c);
        if (!zM12019c) {
            this.f17894H = null;
            this.f17933v.mo11997b(abstractC2198b.f9280a);
        }
        if (zM19588v) {
            if (!this.f17903Q) {
                mo9643a(new C3916l0.b().m19891f(this.f17915c0).m19889d());
                return cVar2;
            }
            this.f17927p.mo9717f(this);
        }
        return cVar2;
    }

    @Override // p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: e */
    public void mo9647e(long j8) {
        if (this.f17934w.m12010h() || m19651T()) {
            return;
        }
        if (this.f17934w.m12011i()) {
            AbstractC2198b abstractC2198b = (AbstractC2198b) AbstractC1315o.m5662p(this.f17894H);
            if (!m19650S(abstractC2198b) || m19637E(this.f17887A.size() - 1)) {
                long j9 = this.f17920h0;
                if ((j9 == Long.MIN_VALUE || abstractC2198b.f9286g < j9) && !this.f17928q.m19574C(j8, abstractC2198b, this.f17888B)) {
                    return;
                }
                this.f17934w.m12008e();
                return;
            }
            return;
        }
        int size = this.f17888B.size();
        while (size > 0 && this.f17928q.m19579f((C3900f) this.f17888B.get(size - 1)) == 2) {
            size--;
        }
        if (size < this.f17888B.size()) {
            m19642K(size);
        }
        int iMin = Math.min(this.f17887A.size(), this.f17928q.m19581l(j8, this.f17888B));
        boolean z8 = false;
        if (this.f17920h0 != Long.MIN_VALUE) {
            while (iMin > 0 && ((C3900f) this.f17887A.get(iMin - 1)).f9286g >= this.f17920h0) {
                iMin--;
                z8 = true;
            }
        }
        if (iMin < this.f17887A.size()) {
            m19642K(iMin);
        }
        if (z8) {
            this.f17916d0 = -9223372036854775807L;
            this.f17919g0 = true;
        }
    }

    @Override // p181U0.C2520o.b
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public void mo7063r(AbstractC2198b abstractC2198b, long j8, long j9, int i8) {
        C2102y.b bVarM10050n = new C2102y.b(abstractC2198b.f9280a, abstractC2198b.f9281b, j8).m10050n(abstractC2198b.f9288i);
        if (i8 != 0) {
            bVarM10050n.m10051o(abstractC2198b.m10348f()).m10049m(abstractC2198b.m10347e()).m10047k(j9).m10046j(abstractC2198b.m10345b());
        }
        this.f17935x.m9711v(bVarM10050n.m10045i(), abstractC2198b.f9282c, this.f17926o, abstractC2198b.f9283d, abstractC2198b.f9284e, abstractC2198b.f9285f, abstractC2198b.f9286g, abstractC2198b.f9287h, i8);
    }

    @Override // p181U0.C2520o.f
    /* JADX INFO: renamed from: f */
    public void mo9790f() {
        for (d dVar : this.f17895I) {
            dVar.m9912V();
        }
    }

    /* JADX INFO: renamed from: f0 */
    public void m19672f0() {
        this.f17897K.clear();
    }

    @Override // p145Q0.C2067e0.d
    /* JADX INFO: renamed from: g */
    public void mo9792g(C7889x c7889x) {
        this.f17891E.post(this.f17889C);
    }

    /* JADX INFO: renamed from: g0 */
    public boolean m19673g0(Uri uri, InterfaceC2518m.c cVar, boolean z8) {
        InterfaceC2518m.b bVarMo11998c;
        if (!this.f17928q.m19587u(uri)) {
            return false;
        }
        if (z8) {
            bVarMo11998c = null;
        } else {
            bVarMo11998c = this.f17933v.mo11998c(this.f17928q.m19576b(uri), cVar);
        }
        return this.f17928q.m19590x(uri, bVarMo11998c);
    }

    /* JADX INFO: renamed from: h0 */
    public void m19674h0() {
        if (this.f17887A.isEmpty()) {
            return;
        }
        final C3900f c3900f = (C3900f) AbstractC1399E.m6385d(this.f17887A);
        int iM19579f = this.f17928q.m19579f(c3900f);
        if (iM19579f == 1) {
            if (c3900f.m19610s()) {
                return;
            }
            c3900f.m19611x(this.f17928q.m19582m(c3900f));
        } else if (iM19579f == 0) {
            this.f17891E.post(new Runnable() { // from class: androidx.media3.exoplayer.hls.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.f17884n.f17927p.mo19630n(c3900f.f17838n);
                }
            });
        } else if (iM19579f == 2 && !this.f17919g0 && this.f17934w.m12011i()) {
            this.f17934w.m12008e();
        }
    }

    /* JADX INFO: renamed from: i */
    public long m19675i(long j8, C0623X c0623x) {
        return this.f17928q.m19578e(j8, c0623x);
    }

    /* JADX INFO: renamed from: j0 */
    public void m19676j0(C7857O[] c7857oArr, int i8, int... iArr) {
        this.f17908V = m19640I(c7857oArr);
        this.f17909W = new HashSet();
        for (int i9 : iArr) {
            this.f17909W.add(this.f17908V.m10017b(i9));
        }
        this.f17911Y = i8;
        Handler handler = this.f17891E;
        final b bVar = this.f17927p;
        Objects.requireNonNull(bVar);
        handler.post(new Runnable() { // from class: K0.j
            @Override // java.lang.Runnable
            public final void run() {
                bVar.mo19629g();
            }
        });
        m19658s0();
    }

    /* JADX INFO: renamed from: k0 */
    public int m19677k0(int i8, C0613M c0613m, C0459i c0459i, int i9) {
        if (m19651T()) {
            return -3;
        }
        int i10 = 0;
        if (!this.f17887A.isEmpty()) {
            int i11 = 0;
            while (i11 < this.f17887A.size() - 1 && m19644M((C3900f) this.f17887A.get(i11))) {
                i11++;
            }
            AbstractC0144e0.m401j1(this.f17887A, 0, i11);
            C3900f c3900f = (C3900f) this.f17887A.get(0);
            C7889x c7889x = c3900f.f9283d;
            if (!c7889x.equals(this.f17906T)) {
                this.f17935x.m9699j(this.f17926o, c7889x, c3900f.f9284e, c3900f.f9285f, c3900f.f9286g);
            }
            this.f17906T = c7889x;
        }
        if (!this.f17887A.isEmpty() && !((C3900f) this.f17887A.get(0)).m19610s()) {
            return -3;
        }
        int iM9911U = this.f17895I[i8].m9911U(c0613m, c0459i, i9, this.f17919g0);
        if (iM9911U == -5) {
            C7889x c7889xM37042i = (C7889x) AbstractC1315o.m5662p(c0613m.f2482b);
            if (i8 == this.f17901O) {
                int iM8562e = AbstractC1798h.m8562e(this.f17895I[i8].m9909S());
                while (i10 < this.f17887A.size() && ((C3900f) this.f17887A.get(i10)).f17836l != iM8562e) {
                    i10++;
                }
                c7889xM37042i = c7889xM37042i.m37042i(i10 < this.f17887A.size() ? ((C3900f) this.f17887A.get(i10)).f9283d : (C7889x) AbstractC1315o.m5662p(this.f17905S));
            }
            c0613m.f2482b = c7889xM37042i;
        }
        return iM9911U;
    }

    /* JADX INFO: renamed from: l */
    public void m19678l() throws C7849G {
        m19666Z();
        if (this.f17919g0 && !this.f17903Q) {
            throw C7849G.m36770a("Loading finished before preparation is complete.", null);
        }
    }

    /* JADX INFO: renamed from: l0 */
    public void m19679l0() {
        if (this.f17903Q) {
            for (d dVar : this.f17895I) {
                dVar.m9910T();
            }
        }
        this.f17928q.m19591y();
        this.f17934w.m12015m(this);
        this.f17891E.removeCallbacksAndMessages(null);
        this.f17907U = true;
        this.f17892F.clear();
    }

    /* JADX INFO: renamed from: o0 */
    public boolean m19680o0(long j8, boolean z8) {
        C3900f c3900f;
        this.f17915c0 = j8;
        if (m19651T()) {
            this.f17916d0 = j8;
            return true;
        }
        if (!this.f17928q.m19585q()) {
            c3900f = null;
            break;
        }
        int i8 = 0;
        while (true) {
            if (i8 >= this.f17887A.size()) {
                c3900f = null;
                break;
            }
            c3900f = (C3900f) this.f17887A.get(i8);
            if (c3900f.f9286g == j8) {
                break;
            }
            i8++;
        }
        if (this.f17902P && !z8 && !this.f17887A.isEmpty() && m19657n0(j8, c3900f)) {
            return false;
        }
        this.f17916d0 = j8;
        this.f17919g0 = false;
        this.f17887A.clear();
        if (this.f17934w.m12011i()) {
            if (this.f17902P) {
                for (d dVar : this.f17895I) {
                    dVar.m9927r();
                }
            }
            this.f17934w.m12008e();
        } else {
            this.f17934w.m12009f();
            m19656m0();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0116  */
    /* JADX INFO: renamed from: p0 */
    public boolean m19681p0(InterfaceC2402s[] interfaceC2402sArr, boolean[] zArr, InterfaceC2071g0[] interfaceC2071g0Arr, boolean[] zArr2, long j8, boolean z8) {
        boolean z9;
        m19635B();
        int i8 = this.f17904R;
        int i9 = 0;
        for (int i10 = 0; i10 < interfaceC2402sArr.length; i10++) {
            C3903i c3903i = (C3903i) interfaceC2071g0Arr[i10];
            if (c3903i != null && (interfaceC2402sArr[i10] == null || !zArr[i10])) {
                this.f17904R--;
                c3903i.m19633h();
                interfaceC2071g0Arr[i10] = null;
            }
        }
        boolean z10 = z8 || (!this.f17918f0 ? j8 == this.f17915c0 : i8 != 0);
        InterfaceC2402s interfaceC2402sM19584p = this.f17928q.m19584p();
        boolean z11 = z10;
        InterfaceC2402s interfaceC2402s = interfaceC2402sM19584p;
        for (int i11 = 0; i11 < interfaceC2402sArr.length; i11++) {
            InterfaceC2402s interfaceC2402s2 = interfaceC2402sArr[i11];
            if (interfaceC2402s2 != null) {
                int iM10019d = this.f17908V.m10019d(interfaceC2402s2.mo9720a());
                if (iM10019d == this.f17911Y) {
                    this.f17928q.m19573B(interfaceC2402s2);
                    interfaceC2402s = interfaceC2402s2;
                }
                if (interfaceC2071g0Arr[i11] == null) {
                    this.f17904R++;
                    C3903i c3903i2 = new C3903i(this, iM10019d);
                    interfaceC2071g0Arr[i11] = c3903i2;
                    zArr2[i11] = true;
                    if (this.f17910X != null) {
                        c3903i2.m19632e();
                        int i12 = this.f17910X[iM10019d];
                        if (!z11 && i12 >= 0) {
                            d dVar = this.f17895I[i12];
                            z11 = (dVar.m9900C() == 0 || dVar.m9918c0(j8, true)) ? false : true;
                        }
                    }
                }
            }
        }
        if (this.f17904R == 0) {
            this.f17928q.m19591y();
            this.f17906T = null;
            this.f17917e0 = true;
            this.f17887A.clear();
            if (this.f17934w.m12011i()) {
                if (this.f17902P) {
                    d[] dVarArr = this.f17895I;
                    int length = dVarArr.length;
                    while (i9 < length) {
                        dVarArr[i9].m9927r();
                        i9++;
                    }
                }
                this.f17934w.m12008e();
            } else {
                m19656m0();
            }
        } else {
            if (this.f17887A.isEmpty() || Objects.equals(interfaceC2402s, interfaceC2402sM19584p)) {
                z9 = z8;
            } else {
                if (!this.f17918f0) {
                    long j9 = j8 < 0 ? -j8 : 0L;
                    C3900f c3900fM19646O = m19646O();
                    InterfaceC2402s interfaceC2402s3 = interfaceC2402s;
                    interfaceC2402s3.mo11135l(j8, j9, -9223372036854775807L, this.f17888B, this.f17928q.m19577c(c3900fM19646O, j8));
                    if (interfaceC2402s3.mo11152p() == this.f17928q.m19583o().m36880b(c3900fM19646O.f9283d)) {
                        z9 = z8;
                    }
                }
                this.f17917e0 = true;
                z9 = true;
                z11 = true;
            }
            if (z11) {
                m19680o0(j8, z9);
                while (i9 < interfaceC2071g0Arr.length) {
                    if (interfaceC2071g0Arr[i9] != null) {
                        zArr2[i9] = true;
                    }
                    i9++;
                }
            }
        }
        m19659x0(interfaceC2071g0Arr);
        this.f17918f0 = true;
        return z11;
    }

    @Override // p226Z0.InterfaceC3034u
    /* JADX INFO: renamed from: q */
    public void mo9798q() {
        this.f17921i0 = true;
        this.f17891E.post(this.f17890D);
    }

    /* JADX INFO: renamed from: q0 */
    public void m19682q0(C7884s c7884s) {
        if (Objects.equals(this.f17923k0, c7884s)) {
            return;
        }
        this.f17923k0 = c7884s;
        int i8 = 0;
        while (true) {
            d[] dVarArr = this.f17895I;
            if (i8 >= dVarArr.length) {
                return;
            }
            if (this.f17914b0[i8]) {
                dVarArr[i8].m19694n0(c7884s);
            }
            i8++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0017  */
    /* JADX INFO: renamed from: r0 */
    public void m19683r0(long j8) {
        boolean z8;
        if (this.f17919g0) {
            long j9 = this.f17920h0;
            if (j9 == Long.MIN_VALUE || (j8 != Long.MIN_VALUE && j8 <= j9)) {
                z8 = false;
            } else {
                z8 = true;
            }
        } else {
            z8 = false;
        }
        this.f17920h0 = j8;
        if (this.f17902P) {
            for (d dVar : this.f17895I) {
                dVar.m9919d0(j8);
            }
        }
        if (z8) {
            this.f17919g0 = false;
            this.f17927p.mo9717f(this);
        }
    }

    /* JADX INFO: renamed from: t0 */
    public void m19684t0(boolean z8) {
        this.f17928q.m19572A(z8);
    }

    /* JADX INFO: renamed from: u */
    public C2093r0 m19685u() {
        m19635B();
        return this.f17908V;
    }

    /* JADX INFO: renamed from: u0 */
    public void m19686u0(long j8) {
        if (this.f17922j0 != j8) {
            this.f17922j0 = j8;
            for (d dVar : this.f17895I) {
                dVar.m9920e0(j8);
            }
        }
    }

    @Override // p226Z0.InterfaceC3034u
    /* JADX INFO: renamed from: v */
    public InterfaceC3010Z mo9799v(int i8, int i9) {
        InterfaceC3010Z interfaceC3010ZM19639H;
        if (!f17886m0.contains(Integer.valueOf(i9))) {
            int i10 = 0;
            while (true) {
                InterfaceC3010Z[] interfaceC3010ZArr = this.f17895I;
                if (i10 >= interfaceC3010ZArr.length) {
                    interfaceC3010ZM19639H = null;
                    break;
                }
                if (this.f17896J[i10] == i8) {
                    interfaceC3010ZM19639H = interfaceC3010ZArr[i10];
                    break;
                }
                i10++;
            }
        } else {
            interfaceC3010ZM19639H = m19647P(i8, i9);
        }
        if (interfaceC3010ZM19639H == null) {
            if (this.f17921i0) {
                return m19638G(i8, i9);
            }
            interfaceC3010ZM19639H = m19639H(i8, i9);
        }
        if (i9 != 5) {
            return interfaceC3010ZM19639H;
        }
        if (this.f17899M == null) {
            this.f17899M = new c(interfaceC3010ZM19639H, this.f17936y);
        }
        return this.f17899M;
    }

    /* JADX INFO: renamed from: v0 */
    public int m19687v0(int i8, long j8) throws Throwable {
        if (m19651T()) {
            return 0;
        }
        d dVar = this.f17895I[i8];
        int iM9901E = dVar.m9901E(j8, this.f17919g0);
        C3900f c3900f = (C3900f) AbstractC1399E.m6386e(this.f17887A, null);
        if (c3900f != null && !c3900f.m19610s()) {
            iM9901E = Math.min(iM9901E, c3900f.m19605n(i8) - dVar.m9900C());
        }
        dVar.m9923i0(iM9901E);
        return iM9901E;
    }

    /* JADX INFO: renamed from: w0 */
    public void m19688w0(int i8) {
        m19635B();
        AbstractC1315o.m5662p(this.f17910X);
        int i9 = this.f17910X[i8];
        if (i9 >= 0) {
            AbstractC1315o.m5667u(this.f17913a0[i9]);
            this.f17913a0[i9] = false;
        }
    }

    /* JADX INFO: renamed from: x */
    public void m19689x(long j8, boolean z8) {
        if (!this.f17902P || m19651T()) {
            return;
        }
        int length = this.f17895I.length;
        for (int i8 = 0; i8 < length; i8++) {
            this.f17895I[i8].m9926q(j8, z8, this.f17913a0[i8]);
        }
    }

    @Override // p226Z0.InterfaceC3034u
    /* JADX INFO: renamed from: n */
    public void mo9797n(InterfaceC3002Q interfaceC3002Q) {
    }
}
