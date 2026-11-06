package p402r2;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p155R1.AbstractC2211J;
import p155R1.AbstractC2231j;
import p155R1.AbstractC2246y;
import p155R1.C2209H;
import p200W1.AbstractC2665a;
import p200W1.AbstractC2666b;
import p237a2.InterfaceC3149h;

/* JADX INFO: renamed from: r2.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7112l implements InterfaceC7111k {

    /* JADX INFO: renamed from: a */
    private final AbstractC2246y f30991a;

    /* JADX INFO: renamed from: b */
    private final AbstractC2231j f30992b;

    /* JADX INFO: renamed from: c */
    private final AbstractC2211J f30993c;

    /* JADX INFO: renamed from: d */
    private final AbstractC2211J f30994d;

    /* JADX INFO: renamed from: r2.l$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC2231j {
        a(AbstractC2246y abstractC2246y) {
            super(abstractC2246y);
        }

        @Override // p155R1.AbstractC2211J
        /* JADX INFO: renamed from: e */
        protected String mo10417e() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p155R1.AbstractC2231j
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo10517j(InterfaceC3149h interfaceC3149h, C7109i c7109i) {
            interfaceC3149h.mo10398C(1, c7109i.f30988a);
            interfaceC3149h.mo10402g(2, c7109i.m33527a());
            interfaceC3149h.mo10402g(3, c7109i.f30990c);
        }
    }

    /* JADX INFO: renamed from: r2.l$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends AbstractC2211J {
        b(AbstractC2246y abstractC2246y) {
            super(abstractC2246y);
        }

        @Override // p155R1.AbstractC2211J
        /* JADX INFO: renamed from: e */
        public String mo10417e() {
            return "DELETE FROM SystemIdInfo where work_spec_id=? AND generation=?";
        }
    }

    /* JADX INFO: renamed from: r2.l$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c extends AbstractC2211J {
        c(AbstractC2246y abstractC2246y) {
            super(abstractC2246y);
        }

        @Override // p155R1.AbstractC2211J
        /* JADX INFO: renamed from: e */
        public String mo10417e() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public C7112l(AbstractC2246y abstractC2246y) {
        this.f30991a = abstractC2246y;
        this.f30992b = new a(abstractC2246y);
        this.f30993c = new b(abstractC2246y);
        this.f30994d = new c(abstractC2246y);
    }

    /* JADX INFO: renamed from: h */
    public static List m33537h() {
        return Collections.EMPTY_LIST;
    }

    @Override // p402r2.InterfaceC7111k
    /* JADX INFO: renamed from: a */
    public List mo33530a() {
        C2209H c2209hM10397c = C2209H.m10397c("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
        this.f30991a.m10580h();
        Cursor cursorM12588f = AbstractC2666b.m12588f(this.f30991a, c2209hM10397c, false, null);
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

    @Override // p402r2.InterfaceC7111k
    /* JADX INFO: renamed from: b */
    public void mo33531b(C7109i c7109i) {
        this.f30991a.m10580h();
        this.f30991a.m10581i();
        try {
            this.f30992b.m10518k(c7109i);
            this.f30991a.m10576Y();
        } finally {
            this.f30991a.m10588q();
        }
    }

    @Override // p402r2.InterfaceC7111k
    /* JADX INFO: renamed from: c */
    public /* synthetic */ C7109i mo33532c(C7114n c7114n) {
        return AbstractC7110j.m33528a(this, c7114n);
    }

    @Override // p402r2.InterfaceC7111k
    /* JADX INFO: renamed from: d */
    public void mo33533d(String str, int i8) {
        this.f30991a.m10580h();
        InterfaceC3149h interfaceC3149hM10415b = this.f30993c.m10415b();
        interfaceC3149hM10415b.mo10398C(1, str);
        interfaceC3149hM10415b.mo10402g(2, i8);
        try {
            this.f30991a.m10581i();
            try {
                interfaceC3149hM10415b.mo12255G();
                this.f30991a.m10576Y();
                this.f30991a.m10588q();
                this.f30993c.m10418h(interfaceC3149hM10415b);
            } catch (Throwable th) {
                this.f30991a.m10588q();
                throw th;
            }
        } catch (Throwable th2) {
            this.f30993c.m10418h(interfaceC3149hM10415b);
            throw th2;
        }
    }

    @Override // p402r2.InterfaceC7111k
    /* JADX INFO: renamed from: e */
    public void mo33534e(String str) {
        this.f30991a.m10580h();
        InterfaceC3149h interfaceC3149hM10415b = this.f30994d.m10415b();
        interfaceC3149hM10415b.mo10398C(1, str);
        try {
            this.f30991a.m10581i();
            try {
                interfaceC3149hM10415b.mo12255G();
                this.f30991a.m10576Y();
                this.f30991a.m10588q();
                this.f30994d.m10418h(interfaceC3149hM10415b);
            } catch (Throwable th) {
                this.f30991a.m10588q();
                throw th;
            }
        } catch (Throwable th2) {
            this.f30994d.m10418h(interfaceC3149hM10415b);
            throw th2;
        }
    }

    @Override // p402r2.InterfaceC7111k
    /* JADX INFO: renamed from: f */
    public C7109i mo33535f(String str, int i8) {
        C2209H c2209hM10397c = C2209H.m10397c("SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?", 2);
        c2209hM10397c.mo10398C(1, str);
        c2209hM10397c.mo10402g(2, i8);
        this.f30991a.m10580h();
        Cursor cursorM12588f = AbstractC2666b.m12588f(this.f30991a, c2209hM10397c, false, null);
        try {
            return cursorM12588f.moveToFirst() ? new C7109i(cursorM12588f.getString(AbstractC2665a.m12582e(cursorM12588f, "work_spec_id")), cursorM12588f.getInt(AbstractC2665a.m12582e(cursorM12588f, "generation")), cursorM12588f.getInt(AbstractC2665a.m12582e(cursorM12588f, "system_id"))) : null;
        } finally {
            cursorM12588f.close();
            c2209hM10397c.m10407n();
        }
    }

    @Override // p402r2.InterfaceC7111k
    /* JADX INFO: renamed from: g */
    public /* synthetic */ void mo33536g(C7114n c7114n) {
        AbstractC7110j.m33529b(this, c7114n);
    }
}
