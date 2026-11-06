package p463y0;

import java.util.Arrays;
import p010B0.AbstractC0144e0;

/* JADX INFO: renamed from: y0.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7879n {

    /* JADX INFO: renamed from: h */
    public static final C7879n f34765h = new b().m36998d(1).m36997c(2).m36999e(3).m36995a();

    /* JADX INFO: renamed from: i */
    public static final C7879n f34766i = new b().m36998d(1).m36997c(1).m36999e(2).m36995a();

    /* JADX INFO: renamed from: j */
    private static final String f34767j = AbstractC0144e0.m337I0(0);

    /* JADX INFO: renamed from: k */
    private static final String f34768k = AbstractC0144e0.m337I0(1);

    /* JADX INFO: renamed from: l */
    private static final String f34769l = AbstractC0144e0.m337I0(2);

    /* JADX INFO: renamed from: m */
    private static final String f34770m = AbstractC0144e0.m337I0(3);

    /* JADX INFO: renamed from: n */
    private static final String f34771n = AbstractC0144e0.m337I0(4);

    /* JADX INFO: renamed from: o */
    private static final String f34772o = AbstractC0144e0.m337I0(5);

    /* JADX INFO: renamed from: a */
    public final int f34773a;

    /* JADX INFO: renamed from: b */
    public final int f34774b;

    /* JADX INFO: renamed from: c */
    public final int f34775c;

    /* JADX INFO: renamed from: d */
    public final byte[] f34776d;

    /* JADX INFO: renamed from: e */
    public final int f34777e;

    /* JADX INFO: renamed from: f */
    public final int f34778f;

    /* JADX INFO: renamed from: g */
    private int f34779g;

    /* JADX INFO: renamed from: y0.n$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private int f34780a;

        /* JADX INFO: renamed from: b */
        private int f34781b;

        /* JADX INFO: renamed from: c */
        private int f34782c;

        /* JADX INFO: renamed from: d */
        private byte[] f34783d;

        /* JADX INFO: renamed from: e */
        private int f34784e;

        /* JADX INFO: renamed from: f */
        private int f34785f;

        /* JADX INFO: renamed from: a */
        public C7879n m36995a() {
            return new C7879n(this.f34780a, this.f34781b, this.f34782c, this.f34783d, this.f34784e, this.f34785f);
        }

        /* JADX INFO: renamed from: b */
        public b m36996b(int i8) {
            this.f34785f = i8;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m36997c(int i8) {
            this.f34781b = i8;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m36998d(int i8) {
            this.f34780a = i8;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m36999e(int i8) {
            this.f34782c = i8;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m37000f(byte[] bArr) {
            this.f34783d = bArr;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m37001g(int i8) {
            this.f34784e = i8;
            return this;
        }

        public b() {
            this.f34780a = -1;
            this.f34781b = -1;
            this.f34782c = -1;
            this.f34784e = -1;
            this.f34785f = -1;
        }

        private b(C7879n c7879n) {
            this.f34780a = c7879n.f34773a;
            this.f34781b = c7879n.f34774b;
            this.f34782c = c7879n.f34775c;
            this.f34783d = c7879n.f34776d;
            this.f34784e = c7879n.f34777e;
            this.f34785f = c7879n.f34778f;
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m36981b(int i8) {
        if (i8 == -1) {
            return "NA";
        }
        return i8 + "bit Chroma";
    }

    /* JADX INFO: renamed from: c */
    private static String m36982c(int i8) {
        if (i8 == -1) {
            return "Unset color range";
        }
        if (i8 == 1) {
            return "Full range";
        }
        if (i8 == 2) {
            return "Limited range";
        }
        return "Undefined color range " + i8;
    }

    /* JADX INFO: renamed from: d */
    private static String m36983d(int i8) {
        if (i8 == -1) {
            return "Unset color space";
        }
        if (i8 == 6) {
            return "BT2020";
        }
        if (i8 == 1) {
            return "BT709";
        }
        if (i8 == 2) {
            return "BT601";
        }
        return "Undefined color space " + i8;
    }

    /* JADX INFO: renamed from: e */
    private static String m36984e(int i8) {
        if (i8 == -1) {
            return "Unset color transfer";
        }
        if (i8 == 10) {
            return "Gamma 2.2";
        }
        if (i8 == 1) {
            return "Linear";
        }
        if (i8 == 2) {
            return "sRGB";
        }
        if (i8 == 3) {
            return "SDR SMPTE 170M";
        }
        if (i8 == 6) {
            return "ST2084 PQ";
        }
        if (i8 == 7) {
            return "HLG";
        }
        return "Undefined color transfer " + i8;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m36985h(C7879n c7879n) {
        if (c7879n == null) {
            return true;
        }
        int i8 = c7879n.f34773a;
        if (i8 != -1 && i8 != 1 && i8 != 2) {
            return false;
        }
        int i9 = c7879n.f34774b;
        if (i9 != -1 && i9 != 2) {
            return false;
        }
        int i10 = c7879n.f34775c;
        if ((i10 != -1 && i10 != 3) || c7879n.f34776d != null) {
            return false;
        }
        int i11 = c7879n.f34778f;
        if (i11 != -1 && i11 != 8) {
            return false;
        }
        int i12 = c7879n.f34777e;
        return i12 == -1 || i12 == 8;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m36986i(C7879n c7879n) {
        if (c7879n == null) {
            return false;
        }
        int i8 = c7879n.f34775c;
        return i8 == 7 || i8 == 6;
    }

    /* JADX INFO: renamed from: k */
    public static int m36987k(int i8) {
        if (i8 == 1) {
            return 1;
        }
        if (i8 != 9) {
            return (i8 == 4 || i8 == 5 || i8 == 6 || i8 == 7) ? 2 : -1;
        }
        return 6;
    }

    /* JADX INFO: renamed from: l */
    public static int m36988l(int i8) {
        if (i8 == 1) {
            return 3;
        }
        if (i8 == 4) {
            return 10;
        }
        if (i8 == 13) {
            return 2;
        }
        if (i8 == 16) {
            return 6;
        }
        if (i8 != 18) {
            return (i8 == 6 || i8 == 7) ? 3 : -1;
        }
        return 7;
    }

    /* JADX INFO: renamed from: m */
    private static String m36989m(int i8) {
        if (i8 == -1) {
            return "NA";
        }
        return i8 + "bit Luma";
    }

    /* JADX INFO: renamed from: a */
    public b m36990a() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7879n.class == obj.getClass()) {
            C7879n c7879n = (C7879n) obj;
            if (this.f34773a == c7879n.f34773a && this.f34774b == c7879n.f34774b && this.f34775c == c7879n.f34775c && Arrays.equals(this.f34776d, c7879n.f34776d) && this.f34777e == c7879n.f34777e && this.f34778f == c7879n.f34778f) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m36991f() {
        return (this.f34777e == -1 || this.f34778f == -1) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    public boolean m36992g() {
        return (this.f34773a == -1 || this.f34774b == -1 || this.f34775c == -1) ? false : true;
    }

    public int hashCode() {
        if (this.f34779g == 0) {
            this.f34779g = ((((((((((527 + this.f34773a) * 31) + this.f34774b) * 31) + this.f34775c) * 31) + Arrays.hashCode(this.f34776d)) * 31) + this.f34777e) * 31) + this.f34778f;
        }
        return this.f34779g;
    }

    /* JADX INFO: renamed from: j */
    public boolean m36993j() {
        return m36991f() || m36992g();
    }

    /* JADX INFO: renamed from: n */
    public String m36994n() {
        String str;
        String strM332G = m36992g() ? AbstractC0144e0.m332G("%s/%s/%s", m36983d(this.f34773a), m36982c(this.f34774b), m36984e(this.f34775c)) : "NA/NA/NA";
        if (m36991f()) {
            str = this.f34777e + "/" + this.f34778f;
        } else {
            str = "NA/NA";
        }
        return strM332G + "/" + str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ColorInfo(");
        sb.append(m36983d(this.f34773a));
        sb.append(", ");
        sb.append(m36982c(this.f34774b));
        sb.append(", ");
        sb.append(m36984e(this.f34775c));
        sb.append(", ");
        sb.append(this.f34776d != null);
        sb.append(", ");
        sb.append(m36989m(this.f34777e));
        sb.append(", ");
        sb.append(m36981b(this.f34778f));
        sb.append(")");
        return sb.toString();
    }

    private C7879n(int i8, int i9, int i10, byte[] bArr, int i11, int i12) {
        this.f34773a = i8;
        this.f34774b = i9;
        this.f34775c = i10;
        this.f34776d = bArr;
        this.f34777e = i11;
        this.f34778f = i12;
    }
}
