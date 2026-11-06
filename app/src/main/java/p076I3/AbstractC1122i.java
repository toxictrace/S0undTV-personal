package p076I3;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: I3.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1122i {

    /* JADX INFO: renamed from: I3.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public final a m5053a(String str, int i8) {
            mo5009e().put(str, String.valueOf(i8));
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final a m5054b(String str, long j8) {
            mo5009e().put(str, String.valueOf(j8));
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final a m5055c(String str, String str2) {
            mo5009e().put(str, str2);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public abstract AbstractC1122i mo5008d();

        /* JADX INFO: renamed from: e */
        protected abstract Map mo5009e();

        /* JADX INFO: renamed from: f */
        protected abstract a mo5010f(Map map);

        /* JADX INFO: renamed from: g */
        public abstract a mo5011g(Integer num);

        /* JADX INFO: renamed from: h */
        public abstract a mo5012h(C1121h c1121h);

        /* JADX INFO: renamed from: i */
        public abstract a mo5013i(long j8);

        /* JADX INFO: renamed from: j */
        public abstract a mo5014j(byte[] bArr);

        /* JADX INFO: renamed from: k */
        public abstract a mo5015k(byte[] bArr);

        /* JADX INFO: renamed from: l */
        public abstract a mo5016l(Integer num);

        /* JADX INFO: renamed from: m */
        public abstract a mo5017m(String str);

        /* JADX INFO: renamed from: n */
        public abstract a mo5018n(String str);

        /* JADX INFO: renamed from: o */
        public abstract a mo5019o(long j8);
    }

    /* JADX INFO: renamed from: a */
    public static a m5047a() {
        return new C1115b.b().mo5010f(new HashMap());
    }

    /* JADX INFO: renamed from: b */
    public final String m5048b(String str) {
        String str2 = (String) mo4998c().get(str);
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: renamed from: c */
    protected abstract Map mo4998c();

    /* JADX INFO: renamed from: d */
    public abstract Integer mo4999d();

    /* JADX INFO: renamed from: e */
    public abstract C1121h mo5000e();

    /* JADX INFO: renamed from: f */
    public abstract long mo5001f();

    /* JADX INFO: renamed from: g */
    public abstract byte[] mo5002g();

    /* JADX INFO: renamed from: h */
    public abstract byte[] mo5003h();

    /* JADX INFO: renamed from: i */
    public final int m5049i(String str) {
        String str2 = (String) mo4998c().get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    /* JADX INFO: renamed from: j */
    public final long m5050j(String str) {
        String str2 = (String) mo4998c().get(str);
        if (str2 == null) {
            return 0L;
        }
        return Long.valueOf(str2).longValue();
    }

    /* JADX INFO: renamed from: k */
    public final Map m5051k() {
        return Collections.unmodifiableMap(mo4998c());
    }

    /* JADX INFO: renamed from: l */
    public abstract Integer mo5004l();

    /* JADX INFO: renamed from: m */
    public abstract String mo5005m();

    /* JADX INFO: renamed from: n */
    public abstract String mo5006n();

    /* JADX INFO: renamed from: o */
    public abstract long mo5007o();

    /* JADX INFO: renamed from: p */
    public a m5052p() {
        return new C1115b.b().mo5018n(mo5006n()).mo5011g(mo4999d()).mo5016l(mo5004l()).mo5017m(mo5005m()).mo5014j(mo5002g()).mo5015k(mo5003h()).mo5012h(mo5000e()).mo5013i(mo5001f()).mo5019o(mo5007o()).mo5010f(new HashMap(mo4998c()));
    }
}
