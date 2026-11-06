package p320i2;

import android.os.Build;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import p169S6.AbstractC2351M;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;
import p402r2.C7123w;

/* JADX INFO: renamed from: i2.P */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6311P {

    /* JADX INFO: renamed from: d */
    public static final b f28101d = new b(null);

    /* JADX INFO: renamed from: a */
    private final UUID f28102a;

    /* JADX INFO: renamed from: b */
    private final C7123w f28103b;

    /* JADX INFO: renamed from: c */
    private final Set f28104c;

    /* JADX INFO: renamed from: i2.P$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class a {

        /* JADX INFO: renamed from: a */
        private final Class f28105a;

        /* JADX INFO: renamed from: b */
        private boolean f28106b;

        /* JADX INFO: renamed from: c */
        private UUID f28107c;

        /* JADX INFO: renamed from: d */
        private C7123w f28108d;

        /* JADX INFO: renamed from: e */
        private final Set f28109e;

        public a(Class cls) {
            AbstractC6232n.m31003e(cls, "workerClass");
            this.f28105a = cls;
            UUID uuidRandomUUID = UUID.randomUUID();
            AbstractC6232n.m31002d(uuidRandomUUID, "randomUUID()");
            this.f28107c = uuidRandomUUID;
            String string = this.f28107c.toString();
            AbstractC6232n.m31002d(string, "id.toString()");
            String name = cls.getName();
            AbstractC6232n.m31002d(name, "workerClass.name");
            this.f28108d = new C7123w(string, name);
            String name2 = cls.getName();
            AbstractC6232n.m31002d(name2, "workerClass.name");
            this.f28109e = AbstractC2351M.m10941e(name2);
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC6311P m31250a() {
            AbstractC6311P abstractC6311PMo31224b = mo31224b();
            C6322d c6322d = this.f28108d.f31024j;
            boolean z8 = (Build.VERSION.SDK_INT >= 24 && c6322d.m31284g()) || c6322d.m31285h() || c6322d.m31286i() || c6322d.m31287j();
            C7123w c7123w = this.f28108d;
            if (c7123w.f31031q) {
                if (z8) {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
                }
                if (c7123w.f31021g > 0) {
                    throw new IllegalArgumentException("Expedited jobs cannot be delayed");
                }
            }
            if (c7123w.m33563k() == null) {
                C7123w c7123w2 = this.f28108d;
                c7123w2.m33571s(AbstractC6311P.f28101d.m31257b(c7123w2.f31017c));
            }
            UUID uuidRandomUUID = UUID.randomUUID();
            AbstractC6232n.m31002d(uuidRandomUUID, "randomUUID()");
            m31255h(uuidRandomUUID);
            return abstractC6311PMo31224b;
        }

        /* JADX INFO: renamed from: b */
        public abstract AbstractC6311P mo31224b();

        /* JADX INFO: renamed from: c */
        public final boolean m31251c() {
            return this.f28106b;
        }

        /* JADX INFO: renamed from: d */
        public final UUID m31252d() {
            return this.f28107c;
        }

        /* JADX INFO: renamed from: e */
        public final Set m31253e() {
            return this.f28109e;
        }

        /* JADX INFO: renamed from: f */
        public abstract a mo31225f();

        /* JADX INFO: renamed from: g */
        public final C7123w m31254g() {
            return this.f28108d;
        }

        /* JADX INFO: renamed from: h */
        public final a m31255h(UUID uuid) {
            AbstractC6232n.m31003e(uuid, "id");
            this.f28107c = uuid;
            String string = uuid.toString();
            AbstractC6232n.m31002d(string, "id.toString()");
            this.f28108d = new C7123w(string, this.f28108d);
            return mo31225f();
        }
    }

    /* JADX INFO: renamed from: i2.P$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final String m31257b(String str) {
            List listH0 = AbstractC6817n.m32506H0(str, new String[]{"."}, false, 0, 6, null);
            String str2 = listH0.size() == 1 ? (String) listH0.get(0) : (String) AbstractC2370p.m11075W(listH0);
            return str2.length() <= 127 ? str2 : AbstractC6817n.m32563a1(str2, 127);
        }

        private b() {
        }
    }

    public AbstractC6311P(UUID uuid, C7123w c7123w, Set set) {
        AbstractC6232n.m31003e(uuid, "id");
        AbstractC6232n.m31003e(c7123w, "workSpec");
        AbstractC6232n.m31003e(set, "tags");
        this.f28102a = uuid;
        this.f28103b = c7123w;
        this.f28104c = set;
    }

    /* JADX INFO: renamed from: a */
    public UUID m31246a() {
        return this.f28102a;
    }

    /* JADX INFO: renamed from: b */
    public final String m31247b() {
        String string = m31246a().toString();
        AbstractC6232n.m31002d(string, "id.toString()");
        return string;
    }

    /* JADX INFO: renamed from: c */
    public final Set m31248c() {
        return this.f28104c;
    }

    /* JADX INFO: renamed from: d */
    public final C7123w m31249d() {
        return this.f28103b;
    }
}
