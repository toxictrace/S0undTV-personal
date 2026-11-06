package p034D6;

import java.util.List;
import org.joda.time.DateTimeConstants;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: D6.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0354d {

    /* JADX INFO: renamed from: f */
    public static final a f1312f = new a(null);

    /* JADX INFO: renamed from: a */
    private EnumC0356f f1313a;

    /* JADX INFO: renamed from: b */
    private long f1314b;

    /* JADX INFO: renamed from: c */
    private String f1315c;

    /* JADX INFO: renamed from: d */
    private List f1316d;

    /* JADX INFO: renamed from: e */
    private String f1317e;

    /* JADX INFO: renamed from: D6.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final boolean m1463a(long j8) {
            return (j8 * ((long) DateTimeConstants.MILLIS_PER_SECOND)) - 60000 <= System.currentTimeMillis();
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0354d() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m1451g(long j8) {
        return f1312f.m1463a(j8);
    }

    /* JADX INFO: renamed from: a */
    public final long m1452a() {
        return this.f1314b;
    }

    /* JADX INFO: renamed from: b */
    public final String m1453b() {
        if (f1312f.m1463a(this.f1314b)) {
            return null;
        }
        return this.f1315c;
    }

    /* JADX INFO: renamed from: c */
    public final EnumC0356f m1454c() {
        return this.f1313a;
    }

    /* JADX INFO: renamed from: d */
    public final String m1455d() {
        return this.f1317e;
    }

    /* JADX INFO: renamed from: e */
    public final String m1456e() {
        return this.f1315c;
    }

    /* JADX INFO: renamed from: f */
    public final List m1457f() {
        return this.f1316d;
    }

    /* JADX INFO: renamed from: h */
    public final void m1458h(long j8) {
        this.f1314b = j8;
    }

    /* JADX INFO: renamed from: i */
    public final void m1459i(EnumC0356f enumC0356f) {
        AbstractC6232n.m31003e(enumC0356f, "<set-?>");
        this.f1313a = enumC0356f;
    }

    /* JADX INFO: renamed from: j */
    public final void m1460j(String str) {
        this.f1317e = str;
    }

    /* JADX INFO: renamed from: k */
    public final void m1461k(String str) {
        this.f1315c = str;
    }

    /* JADX INFO: renamed from: l */
    public final void m1462l(List list) {
        this.f1316d = list;
    }

    public C0354d(EnumC0356f enumC0356f) {
        AbstractC6232n.m31003e(enumC0356f, "state");
        this.f1313a = enumC0356f;
        this.f1314b = -1L;
    }

    public /* synthetic */ C0354d(EnumC0356f enumC0356f, int i8, AbstractC6226h abstractC6226h) {
        this((i8 & 1) != 0 ? EnumC0356f.LOADING : enumC0356f);
    }
}
