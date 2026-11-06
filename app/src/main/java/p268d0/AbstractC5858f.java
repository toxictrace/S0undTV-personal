package p268d0;

import java.util.Map;
import p169S6.AbstractC2345G;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d0.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5858f {

    /* JADX INFO: renamed from: d0.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final String f26280a;

        public a(String str) {
            AbstractC6232n.m31003e(str, "name");
            this.f26280a = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m29403a() {
            return this.f26280a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return AbstractC6232n.m30999a(this.f26280a, ((a) obj).f26280a);
            }
            return false;
        }

        public int hashCode() {
            return this.f26280a.hashCode();
        }

        public String toString() {
            return this.f26280a;
        }
    }

    /* JADX INFO: renamed from: d0.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
    }

    /* JADX INFO: renamed from: a */
    public abstract Map mo29388a();

    /* JADX INFO: renamed from: b */
    public abstract Object mo29389b(a aVar);

    /* JADX INFO: renamed from: c */
    public final C5855c m29401c() {
        return new C5855c(AbstractC2345G.m10936u(mo29388a()), false);
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC5858f m29402d() {
        return new C5855c(AbstractC2345G.m10936u(mo29388a()), true);
    }
}
