package p145Q0;

import java.util.Objects;
import org.joda.time.DateTimeConstants;
import p010B0.AbstractC0172u;
import p010B0.C0118I;
import p010B0.InterfaceC0157l;
import p046F0.C0459i;
import p055G0.C0613M;
import p082J0.InterfaceC1218n;
import p082J0.InterfaceC1226v;
import p082J0.InterfaceC1228x;
import p086J4.AbstractC1315o;
import p181U0.InterfaceC2507b;
import p226Z0.AbstractC3009Y;
import p226Z0.InterfaceC3010Z;
import p463y0.AbstractC7848F;
import p463y0.C7884s;
import p463y0.C7889x;
import p463y0.InterfaceC7880o;

/* JADX INFO: renamed from: Q0.e0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2067e0 implements InterfaceC3010Z {

    /* JADX INFO: renamed from: C */
    private boolean f8827C;

    /* JADX INFO: renamed from: D */
    private C7889x f8828D;

    /* JADX INFO: renamed from: E */
    private C7889x f8829E;

    /* JADX INFO: renamed from: F */
    private long f8830F;

    /* JADX INFO: renamed from: H */
    private boolean f8832H;

    /* JADX INFO: renamed from: I */
    private long f8833I;

    /* JADX INFO: renamed from: J */
    private boolean f8834J;

    /* JADX INFO: renamed from: a */
    private final C2063c0 f8835a;

    /* JADX INFO: renamed from: d */
    private final InterfaceC1228x f8838d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC1226v.a f8839e;

    /* JADX INFO: renamed from: f */
    private d f8840f;

    /* JADX INFO: renamed from: g */
    private C7889x f8841g;

    /* JADX INFO: renamed from: h */
    private InterfaceC1218n f8842h;

    /* JADX INFO: renamed from: p */
    private int f8850p;

    /* JADX INFO: renamed from: q */
    private int f8851q;

    /* JADX INFO: renamed from: r */
    private int f8852r;

    /* JADX INFO: renamed from: s */
    private int f8853s;

    /* JADX INFO: renamed from: z */
    private boolean f8860z;

    /* JADX INFO: renamed from: b */
    private final b f8836b = new b();

    /* JADX INFO: renamed from: i */
    private int f8843i = DateTimeConstants.MILLIS_PER_SECOND;

    /* JADX INFO: renamed from: j */
    private long[] f8844j = new long[DateTimeConstants.MILLIS_PER_SECOND];

    /* JADX INFO: renamed from: k */
    private long[] f8845k = new long[DateTimeConstants.MILLIS_PER_SECOND];

    /* JADX INFO: renamed from: n */
    private long[] f8848n = new long[DateTimeConstants.MILLIS_PER_SECOND];

    /* JADX INFO: renamed from: m */
    private int[] f8847m = new int[DateTimeConstants.MILLIS_PER_SECOND];

    /* JADX INFO: renamed from: l */
    private int[] f8846l = new int[DateTimeConstants.MILLIS_PER_SECOND];

    /* JADX INFO: renamed from: o */
    private InterfaceC3010Z.a[] f8849o = new InterfaceC3010Z.a[DateTimeConstants.MILLIS_PER_SECOND];

    /* JADX INFO: renamed from: c */
    private final C2085n0 f8837c = new C2085n0(new InterfaceC0157l() { // from class: Q0.d0
        @Override // p010B0.InterfaceC0157l
        public final void accept(Object obj) {
            ((C2067e0.c) obj).f8865b.mo5386b();
        }
    });

    /* JADX INFO: renamed from: t */
    private long f8854t = Long.MIN_VALUE;

    /* JADX INFO: renamed from: v */
    private long f8856v = Long.MIN_VALUE;

    /* JADX INFO: renamed from: w */
    private long f8857w = Long.MIN_VALUE;

    /* JADX INFO: renamed from: B */
    private boolean f8826B = true;

    /* JADX INFO: renamed from: A */
    private boolean f8825A = true;

    /* JADX INFO: renamed from: G */
    private boolean f8831G = true;

    /* JADX INFO: renamed from: u */
    private long f8855u = Long.MIN_VALUE;

    /* JADX INFO: renamed from: x */
    private int f8858x = -1;

    /* JADX INFO: renamed from: y */
    private int f8859y = -1;

    /* JADX INFO: renamed from: Q0.e0$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b {

        /* JADX INFO: renamed from: a */
        public int f8861a;

        /* JADX INFO: renamed from: b */
        public long f8862b;

        /* JADX INFO: renamed from: c */
        public InterfaceC3010Z.a f8863c;

        b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q0.e0$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c {

        /* JADX INFO: renamed from: a */
        public final C7889x f8864a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC1228x.b f8865b;

        private c(C7889x c7889x, InterfaceC1228x.b bVar) {
            this.f8864a = c7889x;
            this.f8865b = bVar;
        }
    }

    /* JADX INFO: renamed from: Q0.e0$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface d {
        /* JADX INFO: renamed from: g */
        void mo9792g(C7889x c7889x);
    }

    protected C2067e0(InterfaceC2507b interfaceC2507b, InterfaceC1228x interfaceC1228x, InterfaceC1226v.a aVar) {
        this.f8838d = interfaceC1228x;
        this.f8839e = aVar;
        this.f8835a = new C2063c0(interfaceC2507b);
    }

    /* JADX INFO: renamed from: B */
    private long m9874B(int i8) {
        long jMax = Long.MIN_VALUE;
        if (i8 == 0) {
            return Long.MIN_VALUE;
        }
        int iM9875D = m9875D(i8 - 1);
        for (int i9 = 0; i9 < i8; i9++) {
            jMax = Math.max(jMax, this.f8848n[iM9875D]);
            if ((this.f8847m[iM9875D] & 1) != 0) {
                return jMax;
            }
            iM9875D--;
            if (iM9875D == -1) {
                iM9875D = this.f8843i - 1;
            }
        }
        return jMax;
    }

    /* JADX INFO: renamed from: D */
    private int m9875D(int i8) {
        int i9 = this.f8852r + i8;
        int i10 = this.f8843i;
        return i9 < i10 ? i9 : i9 - i10;
    }

    /* JADX INFO: renamed from: G */
    private int m9876G() {
        int i8;
        C7889x c7889x = this.f8829E;
        if (c7889x == null || (i8 = c7889x.f34895s) == -1) {
            return 16;
        }
        return i8;
    }

    /* JADX INFO: renamed from: I */
    private boolean m9877I() {
        return this.f8853s != this.f8850p;
    }

    /* JADX INFO: renamed from: M */
    private boolean m9878M() {
        return this.f8858x == -1 && this.f8859y != -1 && m9900C() >= this.f8859y;
    }

    /* JADX INFO: renamed from: O */
    private boolean m9879O(int i8) {
        InterfaceC1218n interfaceC1218n = this.f8842h;
        if (interfaceC1218n == null || interfaceC1218n.getState() == 4) {
            return true;
        }
        return (this.f8847m[i8] & 1073741824) == 0 && this.f8842h.mo5252c();
    }

    /* JADX INFO: renamed from: Q */
    private void m9880Q(C7889x c7889x, C0613M c0613m) {
        C7889x c7889x2 = this.f8841g;
        boolean z8 = c7889x2 == null;
        C7884s c7884s = c7889x2 == null ? null : c7889x2.f34897u;
        this.f8841g = c7889x;
        C7884s c7884s2 = c7889x.f34897u;
        InterfaceC1228x interfaceC1228x = this.f8838d;
        c0613m.f2482b = interfaceC1228x != null ? c7889x.m37039c(interfaceC1228x.mo5375d(c7889x)) : c7889x;
        c0613m.f2481a = this.f8842h;
        if (this.f8838d == null) {
            return;
        }
        if (z8 || !Objects.equals(c7884s, c7884s2)) {
            InterfaceC1218n interfaceC1218n = this.f8842h;
            InterfaceC1218n interfaceC1218nMo5374c = this.f8838d.mo5374c(this.f8839e, c7889x);
            this.f8842h = interfaceC1218nMo5374c;
            c0613m.f2481a = interfaceC1218nMo5374c;
            if (interfaceC1218n != null) {
                interfaceC1218n.mo5250a(this.f8839e);
            }
        }
    }

    /* JADX INFO: renamed from: R */
    private synchronized int m9881R(C0613M c0613m, C0459i c0459i, boolean z8, boolean z9, b bVar) {
        boolean z10 = false;
        c0459i.f1842r = false;
        int iM9900C = m9900C();
        int i8 = this.f8858x;
        if (i8 != -1 && iM9900C >= i8) {
            z10 = true;
        }
        if (m9877I() && !m9878M() && !z10) {
            C7889x c7889x = ((c) this.f8837c.m9979e(iM9900C)).f8864a;
            if (!z8 && c7889x == this.f8841g) {
                int iM9875D = m9875D(this.f8853s);
                if (!m9879O(iM9875D)) {
                    c0459i.f1842r = true;
                    return -3;
                }
                c0459i.m2119u(this.f8847m[iM9875D]);
                if (this.f8853s == this.f8850p - 1 && (z9 || this.f8860z)) {
                    c0459i.m2110k(536870912);
                }
                c0459i.f1843s = this.f8848n[iM9875D];
                bVar.f8861a = this.f8846l[iM9875D];
                bVar.f8862b = this.f8845k[iM9875D];
                bVar.f8863c = this.f8849o[iM9875D];
                return -4;
            }
            m9880Q(c7889x, c0613m);
            return -5;
        }
        if (!z9 && !this.f8860z && !z10) {
            C7889x c7889x2 = this.f8829E;
            if (c7889x2 == null || (!z8 && c7889x2 == this.f8841g)) {
                return -3;
            }
            m9880Q((C7889x) AbstractC1315o.m5662p(c7889x2), c0613m);
            return -5;
        }
        c0459i.m2119u(4);
        c0459i.f1843s = Long.MIN_VALUE;
        return -4;
    }

    /* JADX INFO: renamed from: W */
    private void m9882W() {
        InterfaceC1218n interfaceC1218n = this.f8842h;
        if (interfaceC1218n != null) {
            interfaceC1218n.mo5250a(this.f8839e);
            this.f8842h = null;
            this.f8841g = null;
        }
    }

    /* JADX INFO: renamed from: Z */
    private synchronized void m9883Z() {
        this.f8853s = 0;
        this.f8835a.m9852o();
    }

    /* JADX INFO: renamed from: a0 */
    private void m9884a0() {
        this.f8858x = -1;
        this.f8859y = -1;
        long j8 = this.f8855u;
        if (j8 == Long.MIN_VALUE || j8 > this.f8857w) {
            return;
        }
        for (int i8 = 0; i8 < this.f8850p; i8++) {
            int iM9875D = m9875D(i8);
            m9891l0(this.f8851q + i8, this.f8848n[iM9875D], this.f8847m[iM9875D]);
            if (this.f8858x != -1) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: g0 */
    private synchronized boolean m9885g0(C7889x c7889x) {
        try {
            this.f8826B = false;
            if (Objects.equals(c7889x, this.f8829E)) {
                return false;
            }
            if (this.f8837c.m9981g() || !((c) this.f8837c.m9980f()).f8864a.equals(c7889x)) {
                this.f8829E = c7889x;
            } else {
                this.f8829E = ((c) this.f8837c.m9980f()).f8864a;
            }
            boolean z8 = this.f8831G;
            C7889x c7889x2 = this.f8829E;
            this.f8831G = z8 & m9888j(c7889x2.f34893q, c7889x2.f34888l);
            this.f8832H = false;
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: i */
    private synchronized boolean m9887i(long j8) {
        if (this.f8850p == 0) {
            return j8 > this.f8856v;
        }
        if (m9899A() >= j8) {
            return false;
        }
        m9896s(this.f8851q + m9890l(j8));
        return true;
    }

    /* JADX INFO: renamed from: j */
    private static boolean m9888j(String str, String str2) {
        return AbstractC7848F.m36759k(str) == 1 && AbstractC7848F.m36749a(str, str2);
    }

    /* JADX INFO: renamed from: k */
    private synchronized void m9889k(long j8, int i8, long j9, int i9, InterfaceC3010Z.a aVar) {
        try {
            int i10 = this.f8850p;
            if (i10 > 0) {
                int iM9875D = m9875D(i10 - 1);
                AbstractC1315o.m5650d(this.f8845k[iM9875D] + ((long) this.f8846l[iM9875D]) <= j9);
            }
            this.f8860z = (536870912 & i8) != 0;
            this.f8857w = Math.max(this.f8857w, j8);
            m9891l0(m9903H(), j8, i8);
            int iM9875D2 = m9875D(this.f8850p);
            this.f8848n[iM9875D2] = j8;
            this.f8845k[iM9875D2] = j9;
            this.f8846l[iM9875D2] = i9;
            this.f8847m[iM9875D2] = i8;
            this.f8849o[iM9875D2] = aVar;
            this.f8844j[iM9875D2] = this.f8830F;
            if (this.f8837c.m9981g() || !((c) this.f8837c.m9980f()).f8864a.equals(this.f8829E)) {
                C7889x c7889x = (C7889x) AbstractC1315o.m5662p(this.f8829E);
                InterfaceC1228x interfaceC1228x = this.f8838d;
                this.f8837c.m9975a(m9903H(), new c(c7889x, interfaceC1228x != null ? interfaceC1228x.mo5377f(this.f8839e, c7889x) : InterfaceC1228x.b.f4852a));
            }
            int i11 = this.f8850p + 1;
            this.f8850p = i11;
            int i12 = this.f8843i;
            if (i11 == i12) {
                int i13 = i12 + DateTimeConstants.MILLIS_PER_SECOND;
                long[] jArr = new long[i13];
                long[] jArr2 = new long[i13];
                long[] jArr3 = new long[i13];
                int[] iArr = new int[i13];
                int[] iArr2 = new int[i13];
                InterfaceC3010Z.a[] aVarArr = new InterfaceC3010Z.a[i13];
                int i14 = this.f8852r;
                int i15 = i12 - i14;
                System.arraycopy(this.f8845k, i14, jArr2, 0, i15);
                System.arraycopy(this.f8848n, this.f8852r, jArr3, 0, i15);
                System.arraycopy(this.f8847m, this.f8852r, iArr, 0, i15);
                System.arraycopy(this.f8846l, this.f8852r, iArr2, 0, i15);
                System.arraycopy(this.f8849o, this.f8852r, aVarArr, 0, i15);
                System.arraycopy(this.f8844j, this.f8852r, jArr, 0, i15);
                int i16 = this.f8852r;
                System.arraycopy(this.f8845k, 0, jArr2, i15, i16);
                System.arraycopy(this.f8848n, 0, jArr3, i15, i16);
                System.arraycopy(this.f8847m, 0, iArr, i15, i16);
                System.arraycopy(this.f8846l, 0, iArr2, i15, i16);
                System.arraycopy(this.f8849o, 0, aVarArr, i15, i16);
                System.arraycopy(this.f8844j, 0, jArr, i15, i16);
                this.f8845k = jArr2;
                this.f8848n = jArr3;
                this.f8847m = iArr;
                this.f8846l = iArr2;
                this.f8849o = aVarArr;
                this.f8844j = jArr;
                this.f8852r = 0;
                this.f8843i = i13;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: l */
    private int m9890l(long j8) {
        int i8 = this.f8850p;
        int iM9875D = m9875D(i8 - 1);
        while (i8 > this.f8853s && this.f8848n[iM9875D] >= j8) {
            i8--;
            iM9875D--;
            if (iM9875D == -1) {
                iM9875D = this.f8843i - 1;
            }
        }
        return i8;
    }

    /* JADX INFO: renamed from: l0 */
    private void m9891l0(int i8, long j8, int i9) {
        long j9 = this.f8855u;
        if (j9 != Long.MIN_VALUE && this.f8858x == -1) {
            if (j8 < j9) {
                this.f8859y = -1;
                return;
            }
            if (this.f8859y == -1) {
                this.f8859y = i8;
            }
            int i10 = (i8 - this.f8859y) + 1;
            boolean z8 = (i9 & 1) != 0;
            boolean z9 = (i9 & 536870912) != 0;
            if (i10 >= m9876G() + 1 || z8 || z9) {
                this.f8858x = this.f8859y;
                this.f8859y = -1;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public static C2067e0 m9892m(InterfaceC2507b interfaceC2507b, InterfaceC1228x interfaceC1228x, InterfaceC1226v.a aVar) {
        return new C2067e0(interfaceC2507b, (InterfaceC1228x) AbstractC1315o.m5662p(interfaceC1228x), (InterfaceC1226v.a) AbstractC1315o.m5662p(aVar));
    }

    /* JADX INFO: renamed from: n */
    private synchronized long m9893n(long j8, boolean z8, boolean z9) throws Throwable {
        Throwable th;
        try {
            try {
                int i8 = this.f8850p;
                if (i8 != 0) {
                    long[] jArr = this.f8848n;
                    int i9 = this.f8852r;
                    if (j8 >= jArr[i9]) {
                        if (z9) {
                            try {
                                int i10 = this.f8853s;
                                if (i10 != i8) {
                                    i8 = i10 + 1;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        }
                        int iM9898v = m9898v(i9, i8, j8, z8);
                        if (iM9898v == -1) {
                            return -1L;
                        }
                        return m9895p(iM9898v);
                    }
                }
                return -1L;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    /* JADX INFO: renamed from: o */
    private synchronized long m9894o() {
        int i8 = this.f8850p;
        if (i8 == 0) {
            return -1L;
        }
        return m9895p(i8);
    }

    /* JADX INFO: renamed from: p */
    private long m9895p(int i8) {
        this.f8856v = Math.max(this.f8856v, m9874B(i8));
        this.f8850p -= i8;
        int i9 = this.f8851q + i8;
        this.f8851q = i9;
        int i10 = this.f8852r + i8;
        this.f8852r = i10;
        int i11 = this.f8843i;
        if (i10 >= i11) {
            this.f8852r = i10 - i11;
        }
        int i12 = this.f8853s - i8;
        this.f8853s = i12;
        if (i12 < 0) {
            this.f8853s = 0;
        }
        this.f8837c.m9978d(i9);
        if (this.f8850p != 0) {
            return this.f8845k[this.f8852r];
        }
        int i13 = this.f8852r;
        if (i13 == 0) {
            i13 = this.f8843i;
        }
        int i14 = i13 - 1;
        return this.f8845k[i14] + ((long) this.f8846l[i14]);
    }

    /* JADX INFO: renamed from: s */
    private long m9896s(int i8) {
        int iM9903H = m9903H() - i8;
        boolean z8 = false;
        AbstractC1315o.m5650d(iM9903H >= 0 && iM9903H <= this.f8850p - this.f8853s);
        int i9 = this.f8850p - iM9903H;
        this.f8850p = i9;
        this.f8857w = Math.max(this.f8856v, m9874B(i9));
        if (iM9903H == 0 && this.f8860z) {
            z8 = true;
        }
        this.f8860z = z8;
        int i10 = this.f8858x;
        if (i10 != -1 && i8 < i10) {
            this.f8858x = -1;
        }
        int i11 = this.f8859y;
        if (i11 != -1 && i8 < i11) {
            this.f8859y = -1;
        }
        this.f8837c.m9977c(i8);
        int i12 = this.f8850p;
        if (i12 == 0) {
            return 0L;
        }
        int iM9875D = m9875D(i12 - 1);
        return this.f8845k[iM9875D] + ((long) this.f8846l[iM9875D]);
    }

    /* JADX INFO: renamed from: u */
    private int m9897u(int i8, int i9, long j8, boolean z8) {
        for (int i10 = 0; i10 < i9; i10++) {
            if (this.f8848n[i8] >= j8) {
                return i10;
            }
            i8++;
            if (i8 == this.f8843i) {
                i8 = 0;
            }
        }
        if (z8) {
            return i9;
        }
        return -1;
    }

    /* JADX INFO: renamed from: v */
    private int m9898v(int i8, int i9, long j8, boolean z8) {
        int i10 = -1;
        for (int i11 = 0; i11 < i9; i11++) {
            long j9 = this.f8848n[i8];
            if (j9 > j8) {
                break;
            }
            if (!z8 || (this.f8847m[i8] & 1) != 0) {
                if (j9 == j8) {
                    return i11;
                }
                i10 = i11;
            }
            i8++;
            if (i8 == this.f8843i) {
                i8 = 0;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: A */
    public final synchronized long m9899A() {
        return Math.max(this.f8856v, m9874B(this.f8853s));
    }

    /* JADX INFO: renamed from: C */
    public final int m9900C() {
        return this.f8851q + this.f8853s;
    }

    /* JADX INFO: renamed from: E */
    public final synchronized int m9901E(long j8, boolean z8) throws Throwable {
        Throwable th;
        try {
            try {
                int iM9875D = m9875D(this.f8853s);
                if (!m9877I() || j8 < this.f8848n[iM9875D]) {
                    return 0;
                }
                if (j8 <= this.f8857w || !z8) {
                    int iM9898v = m9898v(iM9875D, this.f8850p - this.f8853s, j8, true);
                    if (iM9898v == -1) {
                        return 0;
                    }
                    return iM9898v;
                }
                try {
                    return this.f8850p - this.f8853s;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        throw th;
    }

    /* JADX INFO: renamed from: F */
    public final synchronized C7889x m9902F() {
        return this.f8826B ? null : this.f8829E;
    }

    /* JADX INFO: renamed from: H */
    public final int m9903H() {
        return this.f8851q + this.f8850p;
    }

    /* JADX INFO: renamed from: J */
    public final synchronized boolean m9904J() {
        return this.f8858x != -1;
    }

    /* JADX INFO: renamed from: K */
    protected final void m9905K() {
        this.f8827C = true;
    }

    /* JADX INFO: renamed from: L */
    public final synchronized boolean m9906L() {
        return this.f8860z;
    }

    /* JADX INFO: renamed from: N */
    public synchronized boolean m9907N(boolean z8) {
        C7889x c7889x;
        int iM9900C = m9900C();
        int i8 = this.f8858x;
        boolean z9 = true;
        if (i8 != -1 && iM9900C >= i8) {
            return true;
        }
        if (m9877I() && !m9878M()) {
            if (((c) this.f8837c.m9979e(iM9900C)).f8864a != this.f8841g) {
                return true;
            }
            return m9879O(m9875D(this.f8853s));
        }
        if (!z8 && !this.f8860z && ((c7889x = this.f8829E) == null || c7889x == this.f8841g)) {
            z9 = false;
        }
        return z9;
    }

    /* JADX INFO: renamed from: P */
    public void m9908P() throws InterfaceC1218n.a {
        InterfaceC1218n interfaceC1218n = this.f8842h;
        if (interfaceC1218n != null && interfaceC1218n.getState() == 1) {
            throw ((InterfaceC1218n.a) AbstractC1315o.m5662p(this.f8842h.mo5256g()));
        }
    }

    /* JADX INFO: renamed from: S */
    public final synchronized long m9909S() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return m9877I() ? this.f8844j[m9875D(this.f8853s)] : this.f8830F;
    }

    /* JADX INFO: renamed from: T */
    public void m9910T() {
        m9927r();
        m9882W();
    }

    /* JADX INFO: renamed from: U */
    public int m9911U(C0613M c0613m, C0459i c0459i, int i8, boolean z8) {
        int iM9881R = m9881R(c0613m, c0459i, (i8 & 2) != 0, z8, this.f8836b);
        if (iM9881R == -4 && !c0459i.m2114p()) {
            boolean z9 = (i8 & 1) != 0;
            if ((i8 & 4) == 0) {
                if (z9) {
                    this.f8835a.m9849f(c0459i, this.f8836b);
                } else {
                    this.f8835a.m9850m(c0459i, this.f8836b);
                }
            }
            if (!z9) {
                this.f8853s++;
            }
        }
        return iM9881R;
    }

    /* JADX INFO: renamed from: V */
    public void m9912V() {
        m9914Y(true);
        m9882W();
    }

    /* JADX INFO: renamed from: X */
    public final void m9913X() {
        m9914Y(false);
    }

    /* JADX INFO: renamed from: Y */
    public void m9914Y(boolean z8) {
        this.f8835a.m9851n();
        this.f8850p = 0;
        this.f8851q = 0;
        this.f8852r = 0;
        this.f8853s = 0;
        this.f8858x = -1;
        this.f8859y = -1;
        this.f8825A = true;
        this.f8854t = Long.MIN_VALUE;
        this.f8856v = Long.MIN_VALUE;
        this.f8857w = Long.MIN_VALUE;
        this.f8860z = false;
        this.f8837c.m9976b();
        if (z8) {
            this.f8828D = null;
            this.f8829E = null;
            this.f8826B = true;
            this.f8831G = true;
        }
    }

    @Override // p226Z0.InterfaceC3010Z
    /* JADX INFO: renamed from: a */
    public final int mo9801a(InterfaceC7880o interfaceC7880o, int i8, boolean z8, int i9) {
        return this.f8835a.m9853p(interfaceC7880o, i8, z8);
    }

    @Override // p226Z0.InterfaceC3010Z
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo9915b(long j8) {
        AbstractC3009Y.m13869a(this, j8);
    }

    /* JADX INFO: renamed from: b0 */
    public final synchronized boolean m9916b0(int i8) {
        m9883Z();
        int i9 = this.f8851q;
        if (i8 >= i9 && i8 <= this.f8850p + i9) {
            int i10 = this.f8858x;
            if (i10 != -1 && i8 >= i10) {
                return false;
            }
            int i11 = this.f8859y;
            if (i11 != -1 && i8 >= i11) {
                return false;
            }
            this.f8854t = Long.MIN_VALUE;
            this.f8853s = i8 - i9;
            return true;
        }
        return false;
    }

    @Override // p226Z0.InterfaceC3010Z
    /* JADX INFO: renamed from: c */
    public final void mo9917c(C7889x c7889x) {
        C7889x c7889xMo9929w = mo9929w(c7889x);
        this.f8827C = false;
        this.f8828D = c7889x;
        boolean zM9885g0 = m9885g0(c7889xMo9929w);
        d dVar = this.f8840f;
        if (dVar == null || !zM9885g0) {
            return;
        }
        dVar.mo9792g(c7889xMo9929w);
    }

    /* JADX INFO: renamed from: c0 */
    public final synchronized boolean m9918c0(long j8, boolean z8) throws Throwable {
        Throwable th;
        long jMin;
        C2067e0 c2067e0;
        long j9;
        int iM9898v;
        try {
            try {
                m9883Z();
                int iM9875D = m9875D(this.f8853s);
                long j10 = this.f8855u;
                if (j10 != Long.MIN_VALUE) {
                    try {
                        jMin = Math.min(this.f8857w, j10);
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    jMin = this.f8857w;
                }
                if (!m9877I() || j8 < this.f8848n[iM9875D] || (j8 > jMin && !z8)) {
                    return false;
                }
                if (this.f8831G) {
                    c2067e0 = this;
                    j9 = j8;
                    iM9898v = c2067e0.m9897u(iM9875D, this.f8850p - this.f8853s, j9, z8);
                } else {
                    c2067e0 = this;
                    j9 = j8;
                    iM9898v = c2067e0.m9898v(iM9875D, c2067e0.f8850p - c2067e0.f8853s, j9, true);
                }
                if (iM9898v == -1) {
                    return false;
                }
                c2067e0.f8854t = j9;
                c2067e0.f8853s += iM9898v;
                return true;
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
        }
        throw th;
    }

    @Override // p226Z0.InterfaceC3010Z
    /* JADX INFO: renamed from: d */
    public final void mo9802d(C0118I c0118i, int i8, int i9) {
        this.f8835a.m9854q(c0118i, i8);
    }

    /* JADX INFO: renamed from: d0 */
    public final synchronized void m9919d0(long j8) {
        if (j8 == this.f8855u) {
            return;
        }
        this.f8855u = j8;
        m9884a0();
    }

    @Override // p226Z0.InterfaceC3010Z
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void mo9803e(C0118I c0118i, int i8) {
        AbstractC3009Y.m13871c(this, c0118i, i8);
    }

    /* JADX INFO: renamed from: e0 */
    public final void m9920e0(long j8) {
        if (this.f8833I != j8) {
            this.f8833I = j8;
            m9905K();
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    @Override // p226Z0.InterfaceC3010Z
    /* JADX INFO: renamed from: f */
    public void mo9804f(long j8, int i8, int i9, int i10, InterfaceC3010Z.a aVar) {
        int i11;
        if (this.f8827C) {
            mo9917c((C7889x) AbstractC1315o.m5662p(this.f8828D));
        }
        int i12 = i8 & 1;
        boolean z8 = i12 != 0;
        if (this.f8825A) {
            if (!z8) {
                return;
            } else {
                this.f8825A = false;
            }
        }
        long j9 = this.f8833I + j8;
        if (!this.f8831G) {
            i11 = i8;
        } else {
            if (j9 < this.f8854t) {
                return;
            }
            if (i12 == 0) {
                if (!this.f8832H) {
                    AbstractC0172u.m613h("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.f8829E);
                    this.f8832H = true;
                }
                i11 = i8 | 1;
            } else {
                i11 = i8;
            }
        }
        if (this.f8834J) {
            if (!z8 || !m9887i(j9)) {
                return;
            } else {
                this.f8834J = false;
            }
        }
        m9889k(j9, i11, (this.f8835a.m9848e() - ((long) i9)) - ((long) i10), i9, aVar);
    }

    /* JADX INFO: renamed from: f0 */
    public final void m9921f0(long j8) {
        this.f8854t = j8;
    }

    @Override // p226Z0.InterfaceC3010Z
    /* JADX INFO: renamed from: g */
    public /* synthetic */ int mo9805g(InterfaceC7880o interfaceC7880o, int i8, boolean z8) {
        return AbstractC3009Y.m13870b(this, interfaceC7880o, i8, z8);
    }

    /* JADX INFO: renamed from: h0 */
    public final void m9922h0(d dVar) {
        this.f8840f = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000e  */
    /* JADX INFO: renamed from: i0 */
    public final synchronized void m9923i0(int i8) {
        boolean z8;
        if (i8 >= 0) {
            try {
                if (this.f8853s + i8 <= this.f8850p) {
                    z8 = true;
                } else {
                    z8 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        } else {
            z8 = false;
        }
        AbstractC1315o.m5650d(z8);
        this.f8853s += i8;
    }

    /* JADX INFO: renamed from: j0 */
    public final void m9924j0(long j8) {
        this.f8830F = j8;
    }

    /* JADX INFO: renamed from: k0 */
    public final void m9925k0() {
        this.f8834J = true;
    }

    /* JADX INFO: renamed from: q */
    public final void m9926q(long j8, boolean z8, boolean z9) {
        this.f8835a.m9846b(m9893n(j8, z8, z9));
    }

    /* JADX INFO: renamed from: r */
    public final void m9927r() {
        this.f8835a.m9846b(m9894o());
    }

    /* JADX INFO: renamed from: t */
    public final void m9928t(int i8) {
        this.f8835a.m9847c(m9896s(i8));
    }

    /* JADX INFO: renamed from: w */
    protected C7889x mo9929w(C7889x c7889x) {
        return (this.f8833I == 0 || c7889x.f34898v == Long.MAX_VALUE) ? c7889x : c7889x.m37038b().m37100L0(c7889x.f34898v + this.f8833I).m37104U();
    }

    /* JADX INFO: renamed from: x */
    public final int m9930x() {
        return this.f8851q;
    }

    /* JADX INFO: renamed from: y */
    public final synchronized long m9931y() {
        return this.f8850p == 0 ? Long.MIN_VALUE : this.f8848n[this.f8852r];
    }

    /* JADX INFO: renamed from: z */
    public final synchronized long m9932z() {
        return this.f8857w;
    }
}
