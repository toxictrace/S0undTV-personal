package p402r2;

import android.support.v4.media.session.AbstractC3307b;
import androidx.work.C4193b;
import androidx.work.OverwritingInputMerger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p320i2.AbstractC6323e;
import p320i2.AbstractC6340v;
import p320i2.C6322d;
import p320i2.EnumC6300E;
import p320i2.EnumC6309N;
import p320i2.EnumC6319a;
import p352l7.AbstractC6584d;
import p390q.InterfaceC6935a;

/* JADX INFO: renamed from: r2.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7123w {

    /* JADX INFO: renamed from: A */
    public static final InterfaceC6935a f31012A;

    /* JADX INFO: renamed from: y */
    public static final a f31013y = new a(null);

    /* JADX INFO: renamed from: z */
    private static final String f31014z;

    /* JADX INFO: renamed from: a */
    public final String f31015a;

    /* JADX INFO: renamed from: b */
    public EnumC6309N f31016b;

    /* JADX INFO: renamed from: c */
    public String f31017c;

    /* JADX INFO: renamed from: d */
    public String f31018d;

    /* JADX INFO: renamed from: e */
    public C4193b f31019e;

    /* JADX INFO: renamed from: f */
    public C4193b f31020f;

    /* JADX INFO: renamed from: g */
    public long f31021g;

    /* JADX INFO: renamed from: h */
    public long f31022h;

    /* JADX INFO: renamed from: i */
    public long f31023i;

    /* JADX INFO: renamed from: j */
    public C6322d f31024j;

    /* JADX INFO: renamed from: k */
    public int f31025k;

    /* JADX INFO: renamed from: l */
    public EnumC6319a f31026l;

    /* JADX INFO: renamed from: m */
    public long f31027m;

    /* JADX INFO: renamed from: n */
    public long f31028n;

    /* JADX INFO: renamed from: o */
    public long f31029o;

    /* JADX INFO: renamed from: p */
    public long f31030p;

    /* JADX INFO: renamed from: q */
    public boolean f31031q;

    /* JADX INFO: renamed from: r */
    public EnumC6300E f31032r;

    /* JADX INFO: renamed from: s */
    private int f31033s;

    /* JADX INFO: renamed from: t */
    private final int f31034t;

    /* JADX INFO: renamed from: u */
    private long f31035u;

    /* JADX INFO: renamed from: v */
    private int f31036v;

    /* JADX INFO: renamed from: w */
    private final int f31037w;

    /* JADX INFO: renamed from: x */
    private String f31038x;

    /* JADX INFO: renamed from: r2.w$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final long m33572a(boolean z8, int i8, EnumC6319a enumC6319a, long j8, long j9, int i9, boolean z9, long j10, long j11, long j12, long j13) {
            AbstractC6232n.m31003e(enumC6319a, "backoffPolicy");
            if (j13 != Long.MAX_VALUE && z9) {
                return i9 == 0 ? j13 : AbstractC6584d.m32089c(j13, 900000 + j9);
            }
            if (z8) {
                return AbstractC6584d.m32091e(enumC6319a == EnumC6319a.LINEAR ? j8 * ((long) i8) : (long) Math.scalb(j8, i8 - 1), 18000000L) + j9;
            }
            if (z9) {
                long j14 = i9 == 0 ? j9 + j10 : j9 + j12;
                return (j11 == j12 || i9 != 0) ? j14 : j14 + (j12 - j11);
            }
            if (j9 == -1) {
                return Long.MAX_VALUE;
            }
            return j9 + j10;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: r2.w$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public String f31039a;

        /* JADX INFO: renamed from: b */
        public EnumC6309N f31040b;

        public b(String str, EnumC6309N enumC6309N) {
            AbstractC6232n.m31003e(str, "id");
            AbstractC6232n.m31003e(enumC6309N, "state");
            this.f31039a = str;
            this.f31040b = enumC6309N;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return AbstractC6232n.m30999a(this.f31039a, bVar.f31039a) && this.f31040b == bVar.f31040b;
        }

        public int hashCode() {
            return (this.f31039a.hashCode() * 31) + this.f31040b.hashCode();
        }

        public String toString() {
            return "IdAndState(id=" + this.f31039a + ", state=" + this.f31040b + ')';
        }
    }

    static {
        String strM31331i = AbstractC6340v.m31331i("WorkSpec");
        AbstractC6232n.m31002d(strM31331i, "tagWithPrefix(\"WorkSpec\")");
        f31014z = strM31331i;
        f31012A = new InterfaceC6935a() { // from class: r2.v
            @Override // p390q.InterfaceC6935a
            public final Object apply(Object obj) {
                return C7123w.m33554b((List) obj);
            }
        };
    }

    public C7123w(String str, EnumC6309N enumC6309N, String str2, String str3, C4193b c4193b, C4193b c4193b2, long j8, long j9, long j10, C6322d c6322d, int i8, EnumC6319a enumC6319a, long j11, long j12, long j13, long j14, boolean z8, EnumC6300E enumC6300E, int i9, int i10, long j15, int i11, int i12, String str4) {
        AbstractC6232n.m31003e(str, "id");
        AbstractC6232n.m31003e(enumC6309N, "state");
        AbstractC6232n.m31003e(str2, "workerClassName");
        AbstractC6232n.m31003e(str3, "inputMergerClassName");
        AbstractC6232n.m31003e(c4193b, "input");
        AbstractC6232n.m31003e(c4193b2, "output");
        AbstractC6232n.m31003e(c6322d, "constraints");
        AbstractC6232n.m31003e(enumC6319a, "backoffPolicy");
        AbstractC6232n.m31003e(enumC6300E, "outOfQuotaPolicy");
        this.f31015a = str;
        this.f31016b = enumC6309N;
        this.f31017c = str2;
        this.f31018d = str3;
        this.f31019e = c4193b;
        this.f31020f = c4193b2;
        this.f31021g = j8;
        this.f31022h = j9;
        this.f31023i = j10;
        this.f31024j = c6322d;
        this.f31025k = i8;
        this.f31026l = enumC6319a;
        this.f31027m = j11;
        this.f31028n = j12;
        this.f31029o = j13;
        this.f31030p = j14;
        this.f31031q = z8;
        this.f31032r = enumC6300E;
        this.f31033s = i9;
        this.f31034t = i10;
        this.f31035u = j15;
        this.f31036v = i11;
        this.f31037w = i12;
        this.f31038x = str4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final List m33554b(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(AbstractC2370p.m11047u(list, 10));
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return arrayList;
        }
        AbstractC3307b.m14783a(it.next());
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ C7123w m33555e(C7123w c7123w, String str, EnumC6309N enumC6309N, String str2, String str3, C4193b c4193b, C4193b c4193b2, long j8, long j9, long j10, C6322d c6322d, int i8, EnumC6319a enumC6319a, long j11, long j12, long j13, long j14, boolean z8, EnumC6300E enumC6300E, int i9, int i10, long j15, int i11, int i12, String str4, int i13, Object obj) {
        String str5;
        int i14;
        String str6 = (i13 & 1) != 0 ? c7123w.f31015a : str;
        EnumC6309N enumC6309N2 = (i13 & 2) != 0 ? c7123w.f31016b : enumC6309N;
        String str7 = (i13 & 4) != 0 ? c7123w.f31017c : str2;
        String str8 = (i13 & 8) != 0 ? c7123w.f31018d : str3;
        C4193b c4193b3 = (i13 & 16) != 0 ? c7123w.f31019e : c4193b;
        C4193b c4193b4 = (i13 & 32) != 0 ? c7123w.f31020f : c4193b2;
        long j16 = (i13 & 64) != 0 ? c7123w.f31021g : j8;
        long j17 = (i13 & 128) != 0 ? c7123w.f31022h : j9;
        long j18 = (i13 & 256) != 0 ? c7123w.f31023i : j10;
        C6322d c6322d2 = (i13 & 512) != 0 ? c7123w.f31024j : c6322d;
        int i15 = (i13 & 1024) != 0 ? c7123w.f31025k : i8;
        String str9 = str6;
        EnumC6319a enumC6319a2 = (i13 & 2048) != 0 ? c7123w.f31026l : enumC6319a;
        EnumC6309N enumC6309N3 = enumC6309N2;
        long j19 = (i13 & 4096) != 0 ? c7123w.f31027m : j11;
        long j20 = (i13 & 8192) != 0 ? c7123w.f31028n : j12;
        long j21 = (i13 & 16384) != 0 ? c7123w.f31029o : j13;
        long j22 = (i13 & 32768) != 0 ? c7123w.f31030p : j14;
        boolean z9 = (i13 & 65536) != 0 ? c7123w.f31031q : z8;
        long j23 = j22;
        EnumC6300E enumC6300E2 = (i13 & 131072) != 0 ? c7123w.f31032r : enumC6300E;
        int i16 = (i13 & 262144) != 0 ? c7123w.f31033s : i9;
        EnumC6300E enumC6300E3 = enumC6300E2;
        int i17 = (i13 & 524288) != 0 ? c7123w.f31034t : i10;
        int i18 = i16;
        long j24 = (i13 & 1048576) != 0 ? c7123w.f31035u : j15;
        int i19 = (i13 & 2097152) != 0 ? c7123w.f31036v : i11;
        int i20 = (i13 & 4194304) != 0 ? c7123w.f31037w : i12;
        if ((i13 & 8388608) != 0) {
            i14 = i19;
            str5 = c7123w.f31038x;
        } else {
            str5 = str4;
            i14 = i19;
        }
        return c7123w.m33557d(str9, enumC6309N3, str7, str8, c4193b3, c4193b4, j16, j17, j18, c6322d2, i15, enumC6319a2, j19, j20, j21, j23, z9, enumC6300E3, i18, i17, j24, i14, i20, str5);
    }

    /* JADX INFO: renamed from: c */
    public final long m33556c() {
        return f31013y.m33572a(m33565m(), this.f31025k, this.f31026l, this.f31027m, this.f31028n, this.f31033s, m33566n(), this.f31021g, this.f31023i, this.f31022h, this.f31035u);
    }

    /* JADX INFO: renamed from: d */
    public final C7123w m33557d(String str, EnumC6309N enumC6309N, String str2, String str3, C4193b c4193b, C4193b c4193b2, long j8, long j9, long j10, C6322d c6322d, int i8, EnumC6319a enumC6319a, long j11, long j12, long j13, long j14, boolean z8, EnumC6300E enumC6300E, int i9, int i10, long j15, int i11, int i12, String str4) {
        AbstractC6232n.m31003e(str, "id");
        AbstractC6232n.m31003e(enumC6309N, "state");
        AbstractC6232n.m31003e(str2, "workerClassName");
        AbstractC6232n.m31003e(str3, "inputMergerClassName");
        AbstractC6232n.m31003e(c4193b, "input");
        AbstractC6232n.m31003e(c4193b2, "output");
        AbstractC6232n.m31003e(c6322d, "constraints");
        AbstractC6232n.m31003e(enumC6319a, "backoffPolicy");
        AbstractC6232n.m31003e(enumC6300E, "outOfQuotaPolicy");
        return new C7123w(str, enumC6309N, str2, str3, c4193b, c4193b2, j8, j9, j10, c6322d, i8, enumC6319a, j11, j12, j13, j14, z8, enumC6300E, i9, i10, j15, i11, i12, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7123w)) {
            return false;
        }
        C7123w c7123w = (C7123w) obj;
        return AbstractC6232n.m30999a(this.f31015a, c7123w.f31015a) && this.f31016b == c7123w.f31016b && AbstractC6232n.m30999a(this.f31017c, c7123w.f31017c) && AbstractC6232n.m30999a(this.f31018d, c7123w.f31018d) && AbstractC6232n.m30999a(this.f31019e, c7123w.f31019e) && AbstractC6232n.m30999a(this.f31020f, c7123w.f31020f) && this.f31021g == c7123w.f31021g && this.f31022h == c7123w.f31022h && this.f31023i == c7123w.f31023i && AbstractC6232n.m30999a(this.f31024j, c7123w.f31024j) && this.f31025k == c7123w.f31025k && this.f31026l == c7123w.f31026l && this.f31027m == c7123w.f31027m && this.f31028n == c7123w.f31028n && this.f31029o == c7123w.f31029o && this.f31030p == c7123w.f31030p && this.f31031q == c7123w.f31031q && this.f31032r == c7123w.f31032r && this.f31033s == c7123w.f31033s && this.f31034t == c7123w.f31034t && this.f31035u == c7123w.f31035u && this.f31036v == c7123w.f31036v && this.f31037w == c7123w.f31037w && AbstractC6232n.m30999a(this.f31038x, c7123w.f31038x);
    }

    /* JADX INFO: renamed from: f */
    public final int m33558f() {
        return this.f31034t;
    }

    /* JADX INFO: renamed from: g */
    public final long m33559g() {
        return this.f31035u;
    }

    /* JADX INFO: renamed from: h */
    public final int m33560h() {
        return this.f31036v;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((((((((((((((((this.f31015a.hashCode() * 31) + this.f31016b.hashCode()) * 31) + this.f31017c.hashCode()) * 31) + this.f31018d.hashCode()) * 31) + this.f31019e.hashCode()) * 31) + this.f31020f.hashCode()) * 31) + AbstractC7121u.m33552a(this.f31021g)) * 31) + AbstractC7121u.m33552a(this.f31022h)) * 31) + AbstractC7121u.m33552a(this.f31023i)) * 31) + this.f31024j.hashCode()) * 31) + this.f31025k) * 31) + this.f31026l.hashCode()) * 31) + AbstractC7121u.m33552a(this.f31027m)) * 31) + AbstractC7121u.m33552a(this.f31028n)) * 31) + AbstractC7121u.m33552a(this.f31029o)) * 31) + AbstractC7121u.m33552a(this.f31030p)) * 31) + AbstractC6323e.m31291a(this.f31031q)) * 31) + this.f31032r.hashCode()) * 31) + this.f31033s) * 31) + this.f31034t) * 31) + AbstractC7121u.m33552a(this.f31035u)) * 31) + this.f31036v) * 31) + this.f31037w) * 31;
        String str = this.f31038x;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    /* JADX INFO: renamed from: i */
    public final int m33561i() {
        return this.f31033s;
    }

    /* JADX INFO: renamed from: j */
    public final int m33562j() {
        return this.f31037w;
    }

    /* JADX INFO: renamed from: k */
    public final String m33563k() {
        return this.f31038x;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m33564l() {
        return !AbstractC6232n.m30999a(C6322d.f28126k, this.f31024j);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m33565m() {
        return this.f31016b == EnumC6309N.ENQUEUED && this.f31025k > 0;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m33566n() {
        return this.f31022h != 0;
    }

    /* JADX INFO: renamed from: o */
    public final void m33567o(long j8) {
        this.f31035u = j8;
    }

    /* JADX INFO: renamed from: p */
    public final void m33568p(int i8) {
        this.f31036v = i8;
    }

    /* JADX INFO: renamed from: q */
    public final void m33569q(long j8) {
        if (j8 < 900000) {
            AbstractC6340v.m31329e().mo31339k(f31014z, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        m33570r(AbstractC6584d.m32089c(j8, 900000L), AbstractC6584d.m32089c(j8, 900000L));
    }

    /* JADX INFO: renamed from: r */
    public final void m33570r(long j8, long j9) {
        if (j8 < 900000) {
            AbstractC6340v.m31329e().mo31339k(f31014z, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        this.f31022h = AbstractC6584d.m32089c(j8, 900000L);
        if (j9 < 300000) {
            AbstractC6340v.m31329e().mo31339k(f31014z, "Flex duration lesser than minimum allowed value; Changed to 300000");
        }
        if (j9 > this.f31022h) {
            AbstractC6340v.m31329e().mo31339k(f31014z, "Flex duration greater than interval duration; Changed to " + j8);
        }
        this.f31023i = AbstractC6584d.m32094h(j9, 300000L, this.f31022h);
    }

    /* JADX INFO: renamed from: s */
    public final void m33571s(String str) {
        this.f31038x = str;
    }

    public String toString() {
        return "{WorkSpec: " + this.f31015a + '}';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C7123w(String str, EnumC6309N enumC6309N, String str2, String str3, C4193b c4193b, C4193b c4193b2, long j8, long j9, long j10, C6322d c6322d, int i8, EnumC6319a enumC6319a, long j11, long j12, long j13, long j14, boolean z8, EnumC6300E enumC6300E, int i9, int i10, long j15, int i11, int i12, String str4, int i13, AbstractC6226h abstractC6226h) {
        String str5;
        EnumC6309N enumC6309N2 = (i13 & 2) != 0 ? EnumC6309N.ENQUEUED : enumC6309N;
        if ((i13 & 8) != 0) {
            String name = OverwritingInputMerger.class.getName();
            AbstractC6232n.m31002d(name, "OverwritingInputMerger::class.java.name");
            str5 = name;
        } else {
            str5 = str3;
        }
        this(str, enumC6309N2, str2, str5, (i13 & 16) != 0 ? C4193b.f19682c : c4193b, (i13 & 32) != 0 ? C4193b.f19682c : c4193b2, (i13 & 64) != 0 ? 0L : j8, (i13 & 128) != 0 ? 0L : j9, (i13 & 256) != 0 ? 0L : j10, (i13 & 512) != 0 ? C6322d.f28126k : c6322d, (i13 & 1024) != 0 ? 0 : i8, (i13 & 2048) != 0 ? EnumC6319a.EXPONENTIAL : enumC6319a, (i13 & 4096) != 0 ? 30000L : j11, (i13 & 8192) != 0 ? -1L : j12, (i13 & 16384) == 0 ? j13 : 0L, (32768 & i13) != 0 ? -1L : j14, (65536 & i13) != 0 ? false : z8, (131072 & i13) != 0 ? EnumC6300E.RUN_AS_NON_EXPEDITED_WORK_REQUEST : enumC6300E, (262144 & i13) != 0 ? 0 : i9, (524288 & i13) != 0 ? 0 : i10, (1048576 & i13) != 0 ? Long.MAX_VALUE : j15, (2097152 & i13) != 0 ? 0 : i11, (4194304 & i13) != 0 ? -256 : i12, (i13 & 8388608) != 0 ? null : str4);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7123w(String str, String str2) {
        this(str, null, str2, null, null, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, 16777210, null);
        AbstractC6232n.m31003e(str, "id");
        AbstractC6232n.m31003e(str2, "workerClassName_");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7123w(String str, C7123w c7123w) {
        this(str, c7123w.f31016b, c7123w.f31017c, c7123w.f31018d, new C4193b(c7123w.f31019e), new C4193b(c7123w.f31020f), c7123w.f31021g, c7123w.f31022h, c7123w.f31023i, new C6322d(c7123w.f31024j), c7123w.f31025k, c7123w.f31026l, c7123w.f31027m, c7123w.f31028n, c7123w.f31029o, c7123w.f31030p, c7123w.f31031q, c7123w.f31032r, c7123w.f31033s, 0, c7123w.f31035u, c7123w.f31036v, c7123w.f31037w, c7123w.f31038x, 524288, null);
        AbstractC6232n.m31003e(str, "newId");
        AbstractC6232n.m31003e(c7123w, "other");
    }
}
