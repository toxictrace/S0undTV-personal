package p402r2;

import android.support.v4.media.session.AbstractC3307b;
import java.util.Collections;
import java.util.List;
import p155R1.AbstractC2211J;
import p155R1.AbstractC2231j;
import p155R1.AbstractC2246y;
import p237a2.InterfaceC3149h;

/* JADX INFO: renamed from: r2.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7120t implements InterfaceC7119s {

    /* JADX INFO: renamed from: a */
    private final AbstractC2246y f31005a;

    /* JADX INFO: renamed from: b */
    private final AbstractC2231j f31006b;

    /* JADX INFO: renamed from: c */
    private final AbstractC2211J f31007c;

    /* JADX INFO: renamed from: d */
    private final AbstractC2211J f31008d;

    /* JADX INFO: renamed from: r2.t$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC2231j {
        a(AbstractC2246y abstractC2246y) {
            super(abstractC2246y);
        }

        @Override // p155R1.AbstractC2211J
        /* JADX INFO: renamed from: e */
        protected String mo10417e() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }

        @Override // p155R1.AbstractC2231j
        /* JADX INFO: renamed from: j */
        protected /* bridge */ /* synthetic */ void mo10517j(InterfaceC3149h interfaceC3149h, Object obj) {
            AbstractC3307b.m14783a(obj);
            m33551l(interfaceC3149h, null);
        }

        /* JADX INFO: renamed from: l */
        protected void m33551l(InterfaceC3149h interfaceC3149h, AbstractC7118r abstractC7118r) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: r2.t$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends AbstractC2211J {
        b(AbstractC2246y abstractC2246y) {
            super(abstractC2246y);
        }

        @Override // p155R1.AbstractC2211J
        /* JADX INFO: renamed from: e */
        public String mo10417e() {
            return "DELETE from WorkProgress where work_spec_id=?";
        }
    }

    /* JADX INFO: renamed from: r2.t$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c extends AbstractC2211J {
        c(AbstractC2246y abstractC2246y) {
            super(abstractC2246y);
        }

        @Override // p155R1.AbstractC2211J
        /* JADX INFO: renamed from: e */
        public String mo10417e() {
            return "DELETE FROM WorkProgress";
        }
    }

    public C7120t(AbstractC2246y abstractC2246y) {
        this.f31005a = abstractC2246y;
        this.f31006b = new a(abstractC2246y);
        this.f31007c = new b(abstractC2246y);
        this.f31008d = new c(abstractC2246y);
    }

    /* JADX INFO: renamed from: c */
    public static List m33550c() {
        return Collections.EMPTY_LIST;
    }

    @Override // p402r2.InterfaceC7119s
    /* JADX INFO: renamed from: a */
    public void mo33548a(String str) {
        this.f31005a.m10580h();
        InterfaceC3149h interfaceC3149hM10415b = this.f31007c.m10415b();
        interfaceC3149hM10415b.mo10398C(1, str);
        try {
            this.f31005a.m10581i();
            try {
                interfaceC3149hM10415b.mo12255G();
                this.f31005a.m10576Y();
                this.f31005a.m10588q();
                this.f31007c.m10418h(interfaceC3149hM10415b);
            } catch (Throwable th) {
                this.f31005a.m10588q();
                throw th;
            }
        } catch (Throwable th2) {
            this.f31007c.m10418h(interfaceC3149hM10415b);
            throw th2;
        }
    }

    @Override // p402r2.InterfaceC7119s
    /* JADX INFO: renamed from: b */
    public void mo33549b() {
        this.f31005a.m10580h();
        InterfaceC3149h interfaceC3149hM10415b = this.f31008d.m10415b();
        try {
            this.f31005a.m10581i();
            try {
                interfaceC3149hM10415b.mo12255G();
                this.f31005a.m10576Y();
                this.f31005a.m10588q();
                this.f31008d.m10418h(interfaceC3149hM10415b);
            } catch (Throwable th) {
                this.f31005a.m10588q();
                throw th;
            }
        } catch (Throwable th2) {
            this.f31008d.m10418h(interfaceC3149hM10415b);
            throw th2;
        }
    }
}
