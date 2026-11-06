package p389p7;

import org.joda.time.DateTimeConstants;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p352l7.AbstractC6584d;
import p379o7.AbstractC6817n;
import p402r2.AbstractC7121u;

/* JADX INFO: renamed from: p7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6922a implements Comparable {

    /* JADX INFO: renamed from: o */
    public static final a f29952o = new a(null);

    /* JADX INFO: renamed from: p */
    private static final long f29953p = m32876m(0);

    /* JADX INFO: renamed from: q */
    private static final long f29954q = AbstractC6924c.m32901i(4611686018427387903L);

    /* JADX INFO: renamed from: r */
    private static final long f29955r = AbstractC6924c.m32901i(-4611686018427387903L);

    /* JADX INFO: renamed from: n */
    private final long f29956n;

    /* JADX INFO: renamed from: p7.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    private /* synthetic */ C6922a(long j8) {
        this.f29956n = j8;
    }

    /* JADX INFO: renamed from: A */
    public static int m32861A(long j8) {
        return AbstractC7121u.m33552a(j8);
    }

    /* JADX INFO: renamed from: B */
    public static final boolean m32862B(long j8) {
        return !m32865E(j8);
    }

    /* JADX INFO: renamed from: C */
    private static final boolean m32863C(long j8) {
        return (((int) j8) & 1) == 1;
    }

    /* JADX INFO: renamed from: D */
    private static final boolean m32864D(long j8) {
        return (((int) j8) & 1) == 0;
    }

    /* JADX INFO: renamed from: E */
    public static final boolean m32865E(long j8) {
        return j8 == f29954q || j8 == f29955r;
    }

    /* JADX INFO: renamed from: F */
    public static final boolean m32866F(long j8) {
        return j8 < 0;
    }

    /* JADX INFO: renamed from: G */
    public static final boolean m32867G(long j8) {
        return j8 > 0;
    }

    /* JADX INFO: renamed from: H */
    public static final long m32868H(long j8, long j9) {
        if (m32865E(j8)) {
            if (m32862B(j9) || (j9 ^ j8) >= 0) {
                return j8;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (m32865E(j9)) {
            return j9;
        }
        if ((((int) j8) & 1) != (((int) j9) & 1)) {
            return m32863C(j8) ? m32872b(j8, m32889z(j8), m32889z(j9)) : m32872b(j8, m32889z(j9), m32889z(j8));
        }
        long jM32889z = m32889z(j8) + m32889z(j9);
        return m32864D(j8) ? AbstractC6924c.m32904l(jM32889z) : AbstractC6924c.m32902j(jM32889z);
    }

    /* JADX INFO: renamed from: I */
    public static final long m32869I(long j8, EnumC6925d enumC6925d) {
        AbstractC6232n.m31003e(enumC6925d, "unit");
        if (j8 == f29954q) {
            return Long.MAX_VALUE;
        }
        if (j8 == f29955r) {
            return Long.MIN_VALUE;
        }
        return AbstractC6926e.m32911a(m32889z(j8), m32888y(j8), enumC6925d);
    }

    /* JADX INFO: renamed from: J */
    public static String m32870J(long j8) {
        if (j8 == 0) {
            return "0s";
        }
        if (j8 == f29954q) {
            return "Infinity";
        }
        if (j8 == f29955r) {
            return "-Infinity";
        }
        boolean zM32866F = m32866F(j8);
        StringBuilder sb = new StringBuilder();
        if (zM32866F) {
            sb.append('-');
        }
        long jM32878o = m32878o(j8);
        long jM32880q = m32880q(jM32878o);
        int iM32879p = m32879p(jM32878o);
        int iM32885v = m32885v(jM32878o);
        int iM32887x = m32887x(jM32878o);
        int iM32886w = m32886w(jM32878o);
        int i8 = 0;
        boolean z8 = jM32880q != 0;
        boolean z9 = iM32879p != 0;
        boolean z10 = iM32885v != 0;
        boolean z11 = (iM32887x == 0 && iM32886w == 0) ? false : true;
        if (z8) {
            sb.append(jM32880q);
            sb.append('d');
            i8 = 1;
        }
        if (z9 || (z8 && (z10 || z11))) {
            int i9 = i8 + 1;
            if (i8 > 0) {
                sb.append(' ');
            }
            sb.append(iM32879p);
            sb.append('h');
            i8 = i9;
        }
        if (z10 || (z11 && (z9 || z8))) {
            int i10 = i8 + 1;
            if (i8 > 0) {
                sb.append(' ');
            }
            sb.append(iM32885v);
            sb.append('m');
            i8 = i10;
        }
        if (z11) {
            int i11 = i8 + 1;
            if (i8 > 0) {
                sb.append(' ');
            }
            if (iM32887x != 0 || z8 || z9 || z10) {
                m32873f(j8, sb, iM32887x, iM32886w, 9, "s", false);
            } else if (iM32886w >= 1000000) {
                m32873f(j8, sb, iM32886w / 1000000, iM32886w % 1000000, 6, "ms", false);
            } else if (iM32886w >= 1000) {
                m32873f(j8, sb, iM32886w / DateTimeConstants.MILLIS_PER_SECOND, iM32886w % DateTimeConstants.MILLIS_PER_SECOND, 3, "us", false);
            } else {
                sb.append(iM32886w);
                sb.append("ns");
            }
            i8 = i11;
        }
        if (zM32866F && i8 > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: K */
    public static final long m32871K(long j8) {
        return AbstractC6924c.m32900h(-m32889z(j8), ((int) j8) & 1);
    }

    /* JADX INFO: renamed from: b */
    private static final long m32872b(long j8, long j9, long j10) {
        long jM32906n = AbstractC6924c.m32906n(j10);
        long j11 = j9 + jM32906n;
        if (-4611686018426L > j11 || j11 >= 4611686018427L) {
            return AbstractC6924c.m32901i(AbstractC6584d.m32094h(j11, -4611686018427387903L, 4611686018427387903L));
        }
        return AbstractC6924c.m32903k(AbstractC6924c.m32905m(j11) + (j10 - AbstractC6924c.m32905m(jM32906n)));
    }

    /* JADX INFO: renamed from: f */
    private static final void m32873f(long j8, StringBuilder sb, int i8, int i9, int i10, String str, boolean z8) {
        sb.append(i8);
        if (i9 != 0) {
            sb.append('.');
            String strQ0 = AbstractC6817n.m32551q0(String.valueOf(i9), i10, '0');
            int i11 = -1;
            int length = strQ0.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i12 = length - 1;
                    if (strQ0.charAt(length) != '0') {
                        i11 = length;
                        break;
                    } else if (i12 < 0) {
                        break;
                    } else {
                        length = i12;
                    }
                }
            }
            int i13 = i11 + 1;
            if (z8 || i13 >= 3) {
                sb.append((CharSequence) strQ0, 0, ((i11 + 3) / 3) * 3);
                AbstractC6232n.m31002d(sb, "append(...)");
            } else {
                sb.append((CharSequence) strQ0, 0, i13);
                AbstractC6232n.m31002d(sb, "append(...)");
            }
        }
        sb.append(str);
    }

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ C6922a m32874i(long j8) {
        return new C6922a(j8);
    }

    /* JADX INFO: renamed from: k */
    public static int m32875k(long j8, long j9) {
        long j10 = j8 ^ j9;
        if (j10 < 0 || (((int) j10) & 1) == 0) {
            return AbstractC6232n.m31005g(j8, j9);
        }
        int i8 = (((int) j8) & 1) - (((int) j9) & 1);
        return m32866F(j8) ? -i8 : i8;
    }

    /* JADX INFO: renamed from: m */
    public static long m32876m(long j8) {
        if (!AbstractC6923b.m32892a()) {
            return j8;
        }
        if (m32864D(j8)) {
            long jM32889z = m32889z(j8);
            if (-4611686018426999999L <= jM32889z && jM32889z < 4611686018427000000L) {
                return j8;
            }
            throw new AssertionError(m32889z(j8) + " ns is out of nanoseconds range");
        }
        long jM32889z2 = m32889z(j8);
        if (-4611686018427387903L > jM32889z2 || jM32889z2 >= 4611686018427387904L) {
            throw new AssertionError(m32889z(j8) + " ms is out of milliseconds range");
        }
        long jM32889z3 = m32889z(j8);
        if (-4611686018426L > jM32889z3 || jM32889z3 >= 4611686018427L) {
            return j8;
        }
        throw new AssertionError(m32889z(j8) + " ms is denormalized");
    }

    /* JADX INFO: renamed from: n */
    public static boolean m32877n(long j8, Object obj) {
        return (obj instanceof C6922a) && j8 == ((C6922a) obj).m32890L();
    }

    /* JADX INFO: renamed from: o */
    public static final long m32878o(long j8) {
        return m32866F(j8) ? m32871K(j8) : j8;
    }

    /* JADX INFO: renamed from: p */
    public static final int m32879p(long j8) {
        if (m32865E(j8)) {
            return 0;
        }
        return (int) (m32881r(j8) % ((long) 24));
    }

    /* JADX INFO: renamed from: q */
    public static final long m32880q(long j8) {
        return m32869I(j8, EnumC6925d.DAYS);
    }

    /* JADX INFO: renamed from: r */
    public static final long m32881r(long j8) {
        return m32869I(j8, EnumC6925d.HOURS);
    }

    /* JADX INFO: renamed from: s */
    public static final long m32882s(long j8) {
        return (m32863C(j8) && m32862B(j8)) ? m32889z(j8) : m32869I(j8, EnumC6925d.MILLISECONDS);
    }

    /* JADX INFO: renamed from: t */
    public static final long m32883t(long j8) {
        return m32869I(j8, EnumC6925d.MINUTES);
    }

    /* JADX INFO: renamed from: u */
    public static final long m32884u(long j8) {
        return m32869I(j8, EnumC6925d.SECONDS);
    }

    /* JADX INFO: renamed from: v */
    public static final int m32885v(long j8) {
        if (m32865E(j8)) {
            return 0;
        }
        return (int) (m32883t(j8) % ((long) 60));
    }

    /* JADX INFO: renamed from: w */
    public static final int m32886w(long j8) {
        if (m32865E(j8)) {
            return 0;
        }
        return (int) (m32863C(j8) ? AbstractC6924c.m32905m(m32889z(j8) % ((long) DateTimeConstants.MILLIS_PER_SECOND)) : m32889z(j8) % ((long) 1000000000));
    }

    /* JADX INFO: renamed from: x */
    public static final int m32887x(long j8) {
        if (m32865E(j8)) {
            return 0;
        }
        return (int) (m32884u(j8) % ((long) 60));
    }

    /* JADX INFO: renamed from: y */
    private static final EnumC6925d m32888y(long j8) {
        return m32864D(j8) ? EnumC6925d.NANOSECONDS : EnumC6925d.MILLISECONDS;
    }

    /* JADX INFO: renamed from: z */
    private static final long m32889z(long j8) {
        return j8 >> 1;
    }

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ long m32890L() {
        return this.f29956n;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return m32891j(((C6922a) obj).m32890L());
    }

    public boolean equals(Object obj) {
        return m32877n(this.f29956n, obj);
    }

    public int hashCode() {
        return m32861A(this.f29956n);
    }

    /* JADX INFO: renamed from: j */
    public int m32891j(long j8) {
        return m32875k(this.f29956n, j8);
    }

    public String toString() {
        return m32870J(this.f29956n);
    }
}
