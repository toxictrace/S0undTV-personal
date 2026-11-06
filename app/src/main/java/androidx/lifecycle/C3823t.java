package androidx.lifecycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p160R6.C2267A;
import p169S6.AbstractC2370p;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p425t7.AbstractC7377D;
import p425t7.InterfaceC7401v;

/* JADX INFO: renamed from: androidx.lifecycle.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3823t extends AbstractC3816m {

    /* JADX INFO: renamed from: k */
    public static final a f17308k = new a(null);

    /* JADX INFO: renamed from: b */
    private final boolean f17309b;

    /* JADX INFO: renamed from: c */
    private C3812i f17310c;

    /* JADX INFO: renamed from: d */
    private final C3806c0 f17311d;

    /* JADX INFO: renamed from: e */
    private int f17312e;

    /* JADX INFO: renamed from: f */
    private boolean f17313f;

    /* JADX INFO: renamed from: g */
    private boolean f17314g;

    /* JADX INFO: renamed from: h */
    private List f17315h;

    /* JADX INFO: renamed from: i */
    private AbstractC3816m.b f17316i;

    /* JADX INFO: renamed from: j */
    private final InterfaceC7401v f17317j;

    /* JADX INFO: renamed from: androidx.lifecycle.t$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.t$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private AbstractC3816m.b f17318a;

        /* JADX INFO: renamed from: b */
        private InterfaceC3818o f17319b;

        public b(InterfaceC3819p interfaceC3819p, AbstractC3816m.b bVar) {
            AbstractC6232n.m31003e(bVar, "initialState");
            this.f17318a = bVar;
            AbstractC6232n.m31000b(interfaceC3819p);
            this.f17319b = C3827x.m19052f(interfaceC3819p);
        }

        /* JADX INFO: renamed from: a */
        public final void m19040a(InterfaceC3820q interfaceC3820q, AbstractC3816m.a aVar) {
            AbstractC6232n.m31003e(aVar, "event");
            AbstractC3816m.b bVarM19021f = aVar.m19021f();
            this.f17318a = AbstractC3824u.m19045d(this.f17318a, bVarM19021f);
            InterfaceC3818o interfaceC3818o = this.f17319b;
            AbstractC6232n.m31000b(interfaceC3820q);
            interfaceC3818o.mo13172c(interfaceC3820q, aVar);
            this.f17318a = bVarM19021f;
        }

        /* JADX INFO: renamed from: b */
        public final AbstractC3816m.b m19041b() {
            return this.f17318a;
        }
    }

    private C3823t(InterfaceC3820q interfaceC3820q, boolean z8) {
        this.f17309b = z8;
        this.f17310c = new C3812i();
        this.f17311d = new C3806c0(interfaceC3820q);
        this.f17315h = new ArrayList();
        AbstractC3816m.b bVar = AbstractC3816m.b.INITIALIZED;
        this.f17316i = bVar;
        this.f17317j = AbstractC7377D.m34718a(bVar);
    }

    /* JADX INFO: renamed from: f */
    private final void m19029f(final InterfaceC3820q interfaceC3820q) {
        this.f17310c.m19000d(new InterfaceC6123l() { // from class: androidx.lifecycle.r
            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: a */
            public final Object mo103a(Object obj) {
                return C3823t.m19030g(this.f17304n, interfaceC3820q, (Map.Entry) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final C2267A m19030g(C3823t c3823t, InterfaceC3820q interfaceC3820q, Map.Entry entry) {
        AbstractC6232n.m31003e(entry, "<destruct>");
        InterfaceC3819p interfaceC3819p = (InterfaceC3819p) entry.getKey();
        b bVar = (b) entry.getValue();
        while (bVar.m19041b().compareTo(c3823t.f17316i) > 0 && !c3823t.f17314g && c3823t.f17310c.m18998b(interfaceC3819p)) {
            AbstractC3816m.a aVarM19022a = AbstractC3816m.a.Companion.m19022a(bVar.m19041b());
            if (aVarM19022a == null) {
                throw new IllegalStateException(("no event down from " + bVar.m19041b()).toString());
            }
            c3823t.f17315h.add(aVarM19022a.m19021f());
            bVar.m19040a(interfaceC3820q, aVarM19022a);
            AbstractC2370p.m11054D(c3823t.f17315h);
        }
        return C2267A.f9604a;
    }

    /* JADX INFO: renamed from: h */
    private final AbstractC3816m.b m19031h(InterfaceC3819p interfaceC3819p) {
        b bVar;
        Map.Entry entryM18997a = this.f17310c.m18997a(interfaceC3819p);
        AbstractC3816m.b bVar2 = null;
        AbstractC3816m.b bVarM19041b = (entryM18997a == null || (bVar = (b) entryM18997a.getValue()) == null) ? null : bVar.m19041b();
        if (!this.f17315h.isEmpty()) {
            List list = this.f17315h;
            bVar2 = (AbstractC3816m.b) list.get(list.size() - 1);
        }
        return AbstractC3824u.m19045d(AbstractC3824u.m19045d(this.f17316i, bVarM19041b), bVar2);
    }

    /* JADX INFO: renamed from: i */
    private final void m19032i(String str) {
        if (!this.f17309b || AbstractC3825v.m19046a()) {
            return;
        }
        throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
    }

    /* JADX INFO: renamed from: j */
    private final void m19033j(final InterfaceC3820q interfaceC3820q) {
        this.f17310c.m19001e(new InterfaceC6123l() { // from class: androidx.lifecycle.s
            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: a */
            public final Object mo103a(Object obj) {
                return C3823t.m19034k(this.f17306n, interfaceC3820q, (Map.Entry) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final C2267A m19034k(C3823t c3823t, InterfaceC3820q interfaceC3820q, Map.Entry entry) {
        AbstractC6232n.m31003e(entry, "<destruct>");
        InterfaceC3819p interfaceC3819p = (InterfaceC3819p) entry.getKey();
        b bVar = (b) entry.getValue();
        while (bVar.m19041b().compareTo(c3823t.f17316i) < 0 && !c3823t.f17314g && c3823t.f17310c.m18998b(interfaceC3819p)) {
            c3823t.f17315h.add(bVar.m19041b());
            AbstractC3816m.a aVarM19023b = AbstractC3816m.a.Companion.m19023b(bVar.m19041b());
            if (aVarM19023b == null) {
                throw new IllegalStateException(("no event up from " + bVar.m19041b()).toString());
            }
            bVar.m19040a(interfaceC3820q, aVarM19023b);
            AbstractC2370p.m11054D(c3823t.f17315h);
        }
        return C2267A.f9604a;
    }

    /* JADX INFO: renamed from: m */
    private final boolean m19035m() {
        if (this.f17310c.m19006j() == 0) {
            return true;
        }
        AbstractC3816m.b bVarM19041b = ((b) this.f17310c.m18999c().getValue()).m19041b();
        AbstractC3816m.b bVarM19041b2 = ((b) this.f17310c.m19002f().getValue()).m19041b();
        return bVarM19041b == bVarM19041b2 && this.f17316i == bVarM19041b2;
    }

    /* JADX INFO: renamed from: n */
    private final void m19036n(AbstractC3816m.b bVar) {
        if (this.f17316i == bVar) {
            return;
        }
        AbstractC3824u.m19044c((InterfaceC3820q) this.f17311d.m18991a(), this.f17316i, bVar);
        this.f17316i = bVar;
        if (this.f17313f || this.f17312e != 0) {
            this.f17314g = true;
            return;
        }
        this.f17313f = true;
        m19037p();
        this.f17313f = false;
        if (this.f17316i == AbstractC3816m.b.DESTROYED) {
            this.f17310c = new C3812i();
        }
    }

    /* JADX INFO: renamed from: p */
    private final void m19037p() {
        Object objM18991a = this.f17311d.m18991a();
        if (objM18991a == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        InterfaceC3820q interfaceC3820q = (InterfaceC3820q) objM18991a;
        while (!m19035m()) {
            this.f17314g = false;
            if (this.f17316i.compareTo(((b) this.f17310c.m18999c().getValue()).m19041b()) < 0) {
                m19029f(interfaceC3820q);
            }
            Map.Entry entryM19003g = this.f17310c.m19003g();
            if (!this.f17314g && entryM19003g != null && this.f17316i.compareTo(((b) entryM19003g.getValue()).m19041b()) > 0) {
                m19033j(interfaceC3820q);
            }
        }
        this.f17314g = false;
        this.f17317j.setValue(mo19018b());
    }

    @Override // androidx.lifecycle.AbstractC3816m
    /* JADX INFO: renamed from: a */
    public void mo19017a(InterfaceC3819p interfaceC3819p) {
        InterfaceC3820q interfaceC3820q;
        AbstractC6232n.m31003e(interfaceC3819p, "observer");
        m19032i("addObserver");
        AbstractC3816m.b bVar = this.f17316i;
        AbstractC3816m.b bVar2 = AbstractC3816m.b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = AbstractC3816m.b.INITIALIZED;
        }
        b bVar3 = new b(interfaceC3819p, bVar2);
        if (((b) this.f17310c.m19004h(interfaceC3819p, bVar3)) == null && (interfaceC3820q = (InterfaceC3820q) this.f17311d.m18991a()) != null) {
            boolean z8 = this.f17312e != 0 || this.f17313f;
            AbstractC3816m.b bVarM19031h = m19031h(interfaceC3819p);
            this.f17312e++;
            while (bVar3.m19041b().compareTo(bVarM19031h) < 0 && this.f17310c.m18998b(interfaceC3819p)) {
                this.f17315h.add(bVar3.m19041b());
                AbstractC3816m.a aVarM19023b = AbstractC3816m.a.Companion.m19023b(bVar3.m19041b());
                if (aVarM19023b == null) {
                    throw new IllegalStateException("no event up from " + bVar3.m19041b());
                }
                bVar3.m19040a(interfaceC3820q, aVarM19023b);
                AbstractC2370p.m11054D(this.f17315h);
                bVarM19031h = m19031h(interfaceC3819p);
            }
            if (!z8) {
                m19037p();
            }
            this.f17312e--;
        }
    }

    @Override // androidx.lifecycle.AbstractC3816m
    /* JADX INFO: renamed from: b */
    public AbstractC3816m.b mo19018b() {
        return this.f17316i;
    }

    @Override // androidx.lifecycle.AbstractC3816m
    /* JADX INFO: renamed from: c */
    public void mo19019c(InterfaceC3819p interfaceC3819p) {
        AbstractC6232n.m31003e(interfaceC3819p, "observer");
        m19032i("removeObserver");
        this.f17310c.m19005i(interfaceC3819p);
    }

    /* JADX INFO: renamed from: l */
    public void m19038l(AbstractC3816m.a aVar) {
        AbstractC6232n.m31003e(aVar, "event");
        m19032i("handleLifecycleEvent");
        m19036n(aVar.m19021f());
    }

    /* JADX INFO: renamed from: o */
    public void m19039o(AbstractC3816m.b bVar) {
        AbstractC6232n.m31003e(bVar, "state");
        m19032i("setCurrentState");
        m19036n(bVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3823t(InterfaceC3820q interfaceC3820q) {
        this(interfaceC3820q, true);
        AbstractC6232n.m31003e(interfaceC3820q, "provider");
    }
}
