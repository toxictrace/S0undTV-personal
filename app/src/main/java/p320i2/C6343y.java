package p320i2;

import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: i2.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6343y extends AbstractC6311P {

    /* JADX INFO: renamed from: e */
    public static final b f28183e = new b(null);

    /* JADX INFO: renamed from: i2.y$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C6343y m31346a(Class cls) {
            AbstractC6232n.m31003e(cls, "workerClass");
            return (C6343y) new a(cls).m31250a();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6343y(a aVar) {
        super(aVar.m31252d(), aVar.m31254g(), aVar.m31253e());
        AbstractC6232n.m31003e(aVar, "builder");
    }

    /* JADX INFO: renamed from: e */
    public static final C6343y m31343e(Class cls) {
        return f28183e.m31346a(cls);
    }

    /* JADX INFO: renamed from: i2.y$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends AbstractC6311P.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class cls) {
            super(cls);
            AbstractC6232n.m31003e(cls, "workerClass");
        }

        @Override // p320i2.AbstractC6311P.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public C6343y mo31224b() {
            if (m31251c() && m31254g().f31024j.m31287j()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            return new C6343y(this);
        }

        @Override // p320i2.AbstractC6311P.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public a mo31225f() {
            return this;
        }
    }
}
