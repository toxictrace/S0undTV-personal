package p174T2;

import p126O.InterfaceC1767e;
import p366n3.AbstractC6725k;
import p375o3.AbstractC6774a;
import p375o3.AbstractC6776c;

/* JADX INFO: renamed from: T2.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2452w implements InterfaceC2453x, AbstractC6774a.f {

    /* JADX INFO: renamed from: r */
    private static final InterfaceC1767e f10360r = AbstractC6774a.m32461d(20, new a());

    /* JADX INFO: renamed from: n */
    private final AbstractC6776c f10361n = AbstractC6776c.m32473a();

    /* JADX INFO: renamed from: o */
    private InterfaceC2453x f10362o;

    /* JADX INFO: renamed from: p */
    private boolean f10363p;

    /* JADX INFO: renamed from: q */
    private boolean f10364q;

    /* JADX INFO: renamed from: T2.w$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements AbstractC6774a.d {
        a() {
        }

        @Override // p375o3.AbstractC6774a.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C2452w mo11494a() {
            return new C2452w();
        }
    }

    C2452w() {
    }

    /* JADX INFO: renamed from: a */
    private void m11543a(InterfaceC2453x interfaceC2453x) {
        this.f10364q = false;
        this.f10363p = true;
        this.f10362o = interfaceC2453x;
    }

    /* JADX INFO: renamed from: e */
    static C2452w m11544e(InterfaceC2453x interfaceC2453x) {
        C2452w c2452w = (C2452w) AbstractC6725k.m32302e((C2452w) f10360r.mo8435b());
        c2452w.m11543a(interfaceC2453x);
        return c2452w;
    }

    /* JADX INFO: renamed from: f */
    private void m11545f() {
        this.f10362o = null;
        f10360r.mo8434a(this);
    }

    @Override // p174T2.InterfaceC2453x
    /* JADX INFO: renamed from: b */
    public synchronized void mo10139b() {
        this.f10361n.mo32475c();
        this.f10364q = true;
        if (!this.f10363p) {
            this.f10362o.mo10139b();
            m11545f();
        }
    }

    @Override // p174T2.InterfaceC2453x
    /* JADX INFO: renamed from: c */
    public int mo10140c() {
        return this.f10362o.mo10140c();
    }

    @Override // p174T2.InterfaceC2453x
    /* JADX INFO: renamed from: d */
    public Class mo10141d() {
        return this.f10362o.mo10141d();
    }

    /* JADX INFO: renamed from: g */
    synchronized void m11546g() {
        this.f10361n.mo32475c();
        if (!this.f10363p) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f10363p = false;
        if (this.f10364q) {
            mo10139b();
        }
    }

    @Override // p174T2.InterfaceC2453x
    public Object get() {
        return this.f10362o.get();
    }

    @Override // p375o3.AbstractC6774a.f
    /* JADX INFO: renamed from: j */
    public AbstractC6776c mo11453j() {
        return this.f10361n;
    }
}
