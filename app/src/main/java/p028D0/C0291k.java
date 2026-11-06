package p028D0;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p086J4.AbstractC1315o;
import p463y0.AbstractC7844B;

/* JADX INFO: renamed from: D0.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0291k {

    /* JADX INFO: renamed from: a */
    public final Uri f1091a;

    /* JADX INFO: renamed from: b */
    public final long f1092b;

    /* JADX INFO: renamed from: c */
    public final int f1093c;

    /* JADX INFO: renamed from: d */
    public final byte[] f1094d;

    /* JADX INFO: renamed from: e */
    public final Map f1095e;

    /* JADX INFO: renamed from: f */
    public final long f1096f;

    /* JADX INFO: renamed from: g */
    public final long f1097g;

    /* JADX INFO: renamed from: h */
    public final long f1098h;

    /* JADX INFO: renamed from: i */
    public final String f1099i;

    /* JADX INFO: renamed from: j */
    public final int f1100j;

    /* JADX INFO: renamed from: k */
    public final Object f1101k;

    /* JADX INFO: renamed from: D0.k$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private Uri f1102a;

        /* JADX INFO: renamed from: b */
        private long f1103b;

        /* JADX INFO: renamed from: c */
        private int f1104c;

        /* JADX INFO: renamed from: d */
        private byte[] f1105d;

        /* JADX INFO: renamed from: e */
        private Map f1106e;

        /* JADX INFO: renamed from: f */
        private long f1107f;

        /* JADX INFO: renamed from: g */
        private long f1108g;

        /* JADX INFO: renamed from: h */
        private String f1109h;

        /* JADX INFO: renamed from: i */
        private int f1110i;

        /* JADX INFO: renamed from: j */
        private Object f1111j;

        /* JADX INFO: renamed from: a */
        public C0291k m1240a() {
            AbstractC1315o.m5663q(this.f1102a, "The uri must be set.");
            return new C0291k(this.f1102a, this.f1103b, this.f1104c, this.f1105d, this.f1106e, this.f1107f, this.f1108g, this.f1109h, this.f1110i, this.f1111j);
        }

        /* JADX INFO: renamed from: b */
        public b m1241b(int i8) {
            this.f1110i = i8;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m1242c(byte[] bArr) {
            this.f1105d = bArr;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m1243d(int i8) {
            this.f1104c = i8;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m1244e(Map map) {
            this.f1106e = map;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m1245f(String str) {
            this.f1109h = str;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m1246g(long j8) {
            this.f1108g = j8;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public b m1247h(long j8) {
            this.f1107f = j8;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public b m1248i(Uri uri) {
            this.f1102a = uri;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public b m1249j(String str) {
            this.f1102a = Uri.parse(str);
            return this;
        }

        public b() {
            this.f1104c = 1;
            this.f1106e = Collections.EMPTY_MAP;
            this.f1108g = -1L;
        }

        private b(C0291k c0291k) {
            this.f1102a = c0291k.f1091a;
            this.f1103b = c0291k.f1092b;
            this.f1104c = c0291k.f1093c;
            this.f1105d = c0291k.f1094d;
            this.f1106e = c0291k.f1095e;
            this.f1107f = c0291k.f1097g;
            this.f1108g = c0291k.f1098h;
            this.f1109h = c0291k.f1099i;
            this.f1110i = c0291k.f1100j;
            this.f1111j = c0291k.f1101k;
        }
    }

    static {
        AbstractC7844B.m36654b("media3.datasource");
    }

    /* JADX INFO: renamed from: c */
    public static String m1234c(int i8) {
        if (i8 == 1) {
            return "GET";
        }
        if (i8 == 2) {
            return "POST";
        }
        if (i8 == 3) {
            return "HEAD";
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: a */
    public b m1235a() {
        return new b();
    }

    /* JADX INFO: renamed from: b */
    public final String m1236b() {
        return m1234c(this.f1093c);
    }

    /* JADX INFO: renamed from: d */
    public boolean m1237d(int i8) {
        return (this.f1100j & i8) == i8;
    }

    /* JADX INFO: renamed from: e */
    public C0291k m1238e(long j8) {
        long j9 = this.f1098h;
        return m1239f(j8, j9 != -1 ? j9 - j8 : -1L);
    }

    /* JADX INFO: renamed from: f */
    public C0291k m1239f(long j8, long j9) {
        return (j8 == 0 && this.f1098h == j9) ? this : new C0291k(this.f1091a, this.f1092b, this.f1093c, this.f1094d, this.f1095e, this.f1097g + j8, j9, this.f1099i, this.f1100j, this.f1101k);
    }

    public String toString() {
        return "DataSpec[" + m1236b() + " " + this.f1091a + ", " + this.f1097g + ", " + this.f1098h + ", " + this.f1099i + ", " + this.f1100j + "]";
    }

    private C0291k(Uri uri, long j8, int i8, byte[] bArr, Map map, long j9, long j10, String str, int i9, Object obj) {
        byte[] bArr2 = bArr;
        long j11 = j8 + j9;
        AbstractC1315o.m5650d(j11 >= 0);
        AbstractC1315o.m5650d(j9 >= 0);
        AbstractC1315o.m5650d(j10 > 0 || j10 == -1);
        this.f1091a = (Uri) AbstractC1315o.m5662p(uri);
        this.f1092b = j8;
        this.f1093c = i8;
        this.f1094d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f1095e = Collections.unmodifiableMap(new HashMap(map));
        this.f1097g = j9;
        this.f1096f = j11;
        this.f1098h = j10;
        this.f1099i = str;
        this.f1100j = i9;
        this.f1101k = obj;
    }
}
