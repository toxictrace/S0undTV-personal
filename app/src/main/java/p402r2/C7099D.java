package p402r2;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import p155R1.AbstractC2211J;
import p155R1.AbstractC2231j;
import p155R1.AbstractC2246y;
import p155R1.C2209H;
import p200W1.AbstractC2666b;
import p237a2.InterfaceC3149h;

/* JADX INFO: renamed from: r2.D */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7099D implements InterfaceC7098C {

    /* JADX INFO: renamed from: a */
    private final AbstractC2246y f30968a;

    /* JADX INFO: renamed from: b */
    private final AbstractC2231j f30969b;

    /* JADX INFO: renamed from: c */
    private final AbstractC2211J f30970c;

    /* JADX INFO: renamed from: r2.D$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC2231j {
        a(AbstractC2246y abstractC2246y) {
            super(abstractC2246y);
        }

        @Override // p155R1.AbstractC2211J
        /* JADX INFO: renamed from: e */
        protected String mo10417e() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p155R1.AbstractC2231j
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo10517j(InterfaceC3149h interfaceC3149h, C7096A c7096a) {
            interfaceC3149h.mo10398C(1, c7096a.m33491a());
            interfaceC3149h.mo10398C(2, c7096a.m33492b());
        }
    }

    /* JADX INFO: renamed from: r2.D$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends AbstractC2211J {
        b(AbstractC2246y abstractC2246y) {
            super(abstractC2246y);
        }

        @Override // p155R1.AbstractC2211J
        /* JADX INFO: renamed from: e */
        public String mo10417e() {
            return "DELETE FROM worktag WHERE work_spec_id=?";
        }
    }

    public C7099D(AbstractC2246y abstractC2246y) {
        this.f30968a = abstractC2246y;
        this.f30969b = new a(abstractC2246y);
        this.f30970c = new b(abstractC2246y);
    }

    /* JADX INFO: renamed from: e */
    public static List m33498e() {
        return Collections.EMPTY_LIST;
    }

    @Override // p402r2.InterfaceC7098C
    /* JADX INFO: renamed from: a */
    public List mo33494a(String str) {
        C2209H c2209hM10397c = C2209H.m10397c("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        c2209hM10397c.mo10398C(1, str);
        this.f30968a.m10580h();
        Cursor cursorM12588f = AbstractC2666b.m12588f(this.f30968a, c2209hM10397c, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorM12588f.getCount());
            while (cursorM12588f.moveToNext()) {
                arrayList.add(cursorM12588f.getString(0));
            }
            cursorM12588f.close();
            c2209hM10397c.m10407n();
            return arrayList;
        } catch (Throwable th) {
            cursorM12588f.close();
            c2209hM10397c.m10407n();
            throw th;
        }
    }

    @Override // p402r2.InterfaceC7098C
    /* JADX INFO: renamed from: b */
    public void mo33495b(C7096A c7096a) {
        this.f30968a.m10580h();
        this.f30968a.m10581i();
        try {
            this.f30969b.m10518k(c7096a);
            this.f30968a.m10576Y();
        } finally {
            this.f30968a.m10588q();
        }
    }

    @Override // p402r2.InterfaceC7098C
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void mo33496c(String str, Set set) {
        AbstractC7097B.m33493a(this, str, set);
    }

    @Override // p402r2.InterfaceC7098C
    /* JADX INFO: renamed from: d */
    public void mo33497d(String str) {
        this.f30968a.m10580h();
        InterfaceC3149h interfaceC3149hM10415b = this.f30970c.m10415b();
        interfaceC3149hM10415b.mo10398C(1, str);
        try {
            this.f30968a.m10581i();
            try {
                interfaceC3149hM10415b.mo12255G();
                this.f30968a.m10576Y();
                this.f30968a.m10588q();
                this.f30970c.m10418h(interfaceC3149hM10415b);
            } catch (Throwable th) {
                this.f30968a.m10588q();
                throw th;
            }
        } catch (Throwable th2) {
            this.f30970c.m10418h(interfaceC3149hM10415b);
            throw th2;
        }
    }
}
