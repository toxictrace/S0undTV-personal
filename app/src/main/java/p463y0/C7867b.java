package p463y0;

import android.net.Uri;
import java.util.Arrays;
import java.util.Objects;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: y0.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7867b {

    /* JADX INFO: renamed from: g */
    public static final C7867b f34697g = new C7867b(null, new a[0], 0, -9223372036854775807L, 0);

    /* JADX INFO: renamed from: h */
    private static final a f34698h = new a(0).m36954i(0);

    /* JADX INFO: renamed from: i */
    private static final String f34699i = AbstractC0144e0.m337I0(1);

    /* JADX INFO: renamed from: j */
    private static final String f34700j = AbstractC0144e0.m337I0(2);

    /* JADX INFO: renamed from: k */
    private static final String f34701k = AbstractC0144e0.m337I0(3);

    /* JADX INFO: renamed from: l */
    private static final String f34702l = AbstractC0144e0.m337I0(4);

    /* JADX INFO: renamed from: a */
    public final Object f34703a;

    /* JADX INFO: renamed from: b */
    public final int f34704b;

    /* JADX INFO: renamed from: c */
    public final long f34705c;

    /* JADX INFO: renamed from: d */
    public final long f34706d;

    /* JADX INFO: renamed from: e */
    public final int f34707e;

    /* JADX INFO: renamed from: f */
    private final a[] f34708f;

    /* JADX INFO: renamed from: y0.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: m */
        private static final String f34709m = AbstractC0144e0.m337I0(0);

        /* JADX INFO: renamed from: n */
        private static final String f34710n = AbstractC0144e0.m337I0(1);

        /* JADX INFO: renamed from: o */
        private static final String f34711o = AbstractC0144e0.m337I0(2);

        /* JADX INFO: renamed from: p */
        private static final String f34712p = AbstractC0144e0.m337I0(3);

        /* JADX INFO: renamed from: q */
        private static final String f34713q = AbstractC0144e0.m337I0(4);

        /* JADX INFO: renamed from: r */
        private static final String f34714r = AbstractC0144e0.m337I0(5);

        /* JADX INFO: renamed from: s */
        private static final String f34715s = AbstractC0144e0.m337I0(6);

        /* JADX INFO: renamed from: t */
        private static final String f34716t = AbstractC0144e0.m337I0(7);

        /* JADX INFO: renamed from: u */
        static final String f34717u = AbstractC0144e0.m337I0(8);

        /* JADX INFO: renamed from: v */
        static final String f34718v = AbstractC0144e0.m337I0(9);

        /* JADX INFO: renamed from: w */
        static final String f34719w = AbstractC0144e0.m337I0(10);

        /* JADX INFO: renamed from: x */
        private static final String f34720x = AbstractC0144e0.m337I0(11);

        /* JADX INFO: renamed from: a */
        public final long f34721a;

        /* JADX INFO: renamed from: b */
        public final int f34722b;

        /* JADX INFO: renamed from: c */
        public final int f34723c;

        /* JADX INFO: renamed from: d */
        public final Uri[] f34724d;

        /* JADX INFO: renamed from: e */
        public final C7843A[] f34725e;

        /* JADX INFO: renamed from: f */
        public final int[] f34726f;

        /* JADX INFO: renamed from: g */
        public final long[] f34727g;

        /* JADX INFO: renamed from: h */
        public final String[] f34728h;

        /* JADX INFO: renamed from: i */
        public final b[] f34729i;

        /* JADX INFO: renamed from: j */
        public final long f34730j;

        /* JADX INFO: renamed from: k */
        public final boolean f34731k;

        /* JADX INFO: renamed from: l */
        public final boolean f34732l;

        public a(long j8) {
            this(j8, -1, -1, new int[0], new C7843A[0], new long[0], 0L, false, new String[0], new b[0], false);
        }

        /* JADX INFO: renamed from: a */
        private static long[] m36946a(long[] jArr, int i8) {
            int length = jArr.length;
            int iMax = Math.max(i8, length);
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
            Arrays.fill(jArrCopyOf, length, iMax, -9223372036854775807L);
            return jArrCopyOf;
        }

        /* JADX INFO: renamed from: b */
        private static b[] m36947b(b[] bVarArr, int i8) {
            return (b[]) Arrays.copyOf(bVarArr, Math.max(i8, bVarArr.length));
        }

        /* JADX INFO: renamed from: c */
        private static int[] m36948c(int[] iArr, int i8) {
            int length = iArr.length;
            int iMax = Math.max(i8, length);
            int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
            Arrays.fill(iArrCopyOf, length, iMax, 0);
            return iArrCopyOf;
        }

        /* JADX INFO: renamed from: d */
        public int m36949d() {
            return m36950e(-1);
        }

        /* JADX INFO: renamed from: e */
        public int m36950e(int i8) {
            int i9;
            int i10 = i8 + 1;
            while (true) {
                int[] iArr = this.f34726f;
                if (i10 >= iArr.length || this.f34731k || (i9 = iArr[i10]) == 0 || i9 == 1) {
                    break;
                }
                i10++;
            }
            return i10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f34721a == aVar.f34721a && this.f34722b == aVar.f34722b && this.f34723c == aVar.f34723c && Arrays.equals(this.f34725e, aVar.f34725e) && Arrays.equals(this.f34726f, aVar.f34726f) && Arrays.equals(this.f34727g, aVar.f34727g) && this.f34730j == aVar.f34730j && this.f34731k == aVar.f34731k && Arrays.equals(this.f34728h, aVar.f34728h) && Arrays.equals(this.f34729i, aVar.f34729i) && this.f34732l == aVar.f34732l) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: f */
        public boolean m36951f() {
            if (this.f34722b == -1) {
                return true;
            }
            for (int i8 = 0; i8 < this.f34722b; i8++) {
                int i9 = this.f34726f[i8];
                if (i9 == 0 || i9 == 1) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: g */
        public boolean m36952g() {
            return this.f34732l && this.f34721a == Long.MIN_VALUE && this.f34722b == -1;
        }

        /* JADX INFO: renamed from: h */
        public boolean m36953h() {
            return this.f34722b == -1 || m36949d() < this.f34722b;
        }

        public int hashCode() {
            int i8 = ((this.f34722b * 31) + this.f34723c) * 31;
            long j8 = this.f34721a;
            int iHashCode = (((((((i8 + ((int) (j8 ^ (j8 >>> 32)))) * 31) + Arrays.hashCode(this.f34725e)) * 31) + Arrays.hashCode(this.f34726f)) * 31) + Arrays.hashCode(this.f34727g)) * 31;
            long j9 = this.f34730j;
            return ((((((((iHashCode + ((int) (j9 ^ (j9 >>> 32)))) * 31) + (this.f34731k ? 1 : 0)) * 31) + Arrays.hashCode(this.f34728h)) * 31) + Arrays.hashCode(this.f34729i)) * 31) + (this.f34732l ? 1 : 0);
        }

        /* JADX INFO: renamed from: i */
        public a m36954i(int i8) {
            int[] iArrM36948c = m36948c(this.f34726f, i8);
            long[] jArrM36946a = m36946a(this.f34727g, i8);
            return new a(this.f34721a, i8, this.f34723c, iArrM36948c, (C7843A[]) Arrays.copyOf(this.f34725e, i8), jArrM36946a, this.f34730j, this.f34731k, (String[]) Arrays.copyOf(this.f34728h, i8), m36947b(this.f34729i, i8), this.f34732l);
        }

        private a(long j8, int i8, int i9, int[] iArr, C7843A[] c7843aArr, long[] jArr, long j9, boolean z8, String[] strArr, b[] bVarArr, boolean z9) {
            int i10 = 0;
            AbstractC1315o.m5650d(iArr.length == c7843aArr.length);
            AbstractC1315o.m5650d(iArr.length == bVarArr.length);
            this.f34721a = j8;
            this.f34722b = i8;
            this.f34723c = i9;
            this.f34726f = iArr;
            this.f34725e = c7843aArr;
            this.f34727g = jArr;
            this.f34730j = j9;
            this.f34731k = z8;
            this.f34724d = new Uri[c7843aArr.length];
            while (true) {
                Uri[] uriArr = this.f34724d;
                if (i10 >= uriArr.length) {
                    this.f34728h = strArr;
                    this.f34729i = bVarArr;
                    this.f34732l = z9;
                    return;
                } else {
                    C7843A c7843a = c7843aArr[i10];
                    uriArr[i10] = c7843a == null ? null : ((C7843A.h) AbstractC1315o.m5662p(c7843a.f34189b)).f34284a;
                    i10++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: y0.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
    }

    private C7867b(Object obj, a[] aVarArr, long j8, long j9, int i8) {
        this.f34703a = obj;
        this.f34705c = j8;
        this.f34706d = j9;
        this.f34704b = aVarArr.length + i8;
        this.f34708f = aVarArr;
        this.f34707e = i8;
    }

    /* JADX INFO: renamed from: e */
    private boolean m36941e(long j8, long j9, int i8) {
        if (j8 == Long.MIN_VALUE) {
            return false;
        }
        a aVarM36942a = m36942a(i8);
        long j10 = aVarM36942a.f34721a;
        if (j10 == Long.MIN_VALUE) {
            return j9 == -9223372036854775807L || aVarM36942a.m36952g() || j8 < j9;
        }
        return j8 < j10;
    }

    /* JADX INFO: renamed from: a */
    public a m36942a(int i8) {
        int i9 = this.f34707e;
        return i8 < i9 ? f34698h : this.f34708f[i8 - i9];
    }

    /* JADX INFO: renamed from: b */
    public int m36943b(long j8, long j9) {
        if (j8 != Long.MIN_VALUE && (j9 == -9223372036854775807L || j8 < j9)) {
            int i8 = this.f34707e;
            while (i8 < this.f34704b && ((m36942a(i8).f34721a != Long.MIN_VALUE && m36942a(i8).f34721a <= j8) || !m36942a(i8).m36953h())) {
                i8++;
            }
            if (i8 < this.f34704b && (j9 == -9223372036854775807L || m36942a(i8).f34721a <= j9)) {
                return i8;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public int m36944c(long j8, long j9) {
        int i8 = this.f34704b - 1;
        int i9 = i8 - (m36945d(i8) ? 1 : 0);
        while (i9 >= 0) {
            long j10 = j8;
            long j11 = j9;
            if (!m36941e(j10, j11, i9)) {
                break;
            }
            i9--;
            j8 = j10;
            j9 = j11;
        }
        if (i9 < 0 || !m36942a(i9).m36951f()) {
            return -1;
        }
        return i9;
    }

    /* JADX INFO: renamed from: d */
    public boolean m36945d(int i8) {
        return i8 == this.f34704b - 1 && m36942a(i8).m36952g();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7867b.class == obj.getClass()) {
            C7867b c7867b = (C7867b) obj;
            if (Objects.equals(this.f34703a, c7867b.f34703a) && this.f34704b == c7867b.f34704b && this.f34705c == c7867b.f34705c && this.f34706d == c7867b.f34706d && this.f34707e == c7867b.f34707e && Arrays.equals(this.f34708f, c7867b.f34708f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i8 = this.f34704b * 31;
        Object obj = this.f34703a;
        return ((((((((i8 + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.f34705c)) * 31) + ((int) this.f34706d)) * 31) + this.f34707e) * 31) + Arrays.hashCode(this.f34708f);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AdPlaybackState(adsId=");
        sb.append(this.f34703a);
        sb.append(", adResumePositionUs=");
        sb.append(this.f34705c);
        sb.append(", adGroups=[");
        for (int i8 = 0; i8 < this.f34708f.length; i8++) {
            sb.append("adGroup(timeUs=");
            sb.append(this.f34708f[i8].f34721a);
            sb.append(", contentResumeOffsetUs=");
            sb.append(this.f34708f[i8].f34730j);
            sb.append(", ads=[");
            for (int i9 = 0; i9 < this.f34708f[i8].f34726f.length; i9++) {
                sb.append("ad(state=");
                int i10 = this.f34708f[i8].f34726f[i9];
                if (i10 == 0) {
                    sb.append('_');
                } else if (i10 == 1) {
                    sb.append('R');
                } else if (i10 == 2) {
                    sb.append('S');
                } else if (i10 == 3) {
                    sb.append('P');
                } else if (i10 != 4) {
                    sb.append('?');
                } else {
                    sb.append('!');
                }
                sb.append(", durationUs=");
                sb.append(this.f34708f[i8].f34727g[i9]);
                sb.append(')');
                if (i9 < this.f34708f[i8].f34726f.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i8 < this.f34708f.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("])");
        return sb.toString();
    }
}
