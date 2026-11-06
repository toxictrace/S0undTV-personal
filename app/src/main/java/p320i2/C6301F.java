package p320i2;

import java.util.concurrent.TimeUnit;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: i2.F */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6301F extends AbstractC6311P {

    /* JADX INFO: renamed from: e */
    public static final b f28087e = new b(null);

    /* JADX INFO: renamed from: i2.F$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6301F(a aVar) {
        super(aVar.m31252d(), aVar.m31254g(), aVar.m31253e());
        AbstractC6232n.m31003e(aVar, "builder");
    }

    /* JADX INFO: renamed from: i2.F$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends AbstractC6311P.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class cls, long j8, TimeUnit timeUnit) {
            super(cls);
            AbstractC6232n.m31003e(cls, "workerClass");
            AbstractC6232n.m31003e(timeUnit, "repeatIntervalTimeUnit");
            m31254g().m33569q(timeUnit.toMillis(j8));
        }

        @Override // p320i2.AbstractC6311P.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public C6301F mo31224b() {
            if (m31251c() && m31254g().f31024j.m31287j()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            if (m31254g().f31031q) {
                throw new IllegalArgumentException("PeriodicWorkRequests cannot be expedited");
            }
            return new C6301F(this);
        }

        @Override // p320i2.AbstractC6311P.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public a mo31225f() {
            return this;
        }
    }
}
