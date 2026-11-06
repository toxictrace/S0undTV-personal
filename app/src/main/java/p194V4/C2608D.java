package p194V4;

import p432u5.InterfaceC7432a;
import p432u5.InterfaceC7433b;

/* JADX INFO: renamed from: V4.D */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C2608D implements InterfaceC7433b, InterfaceC7432a {

    /* JADX INFO: renamed from: c */
    private static final InterfaceC7432a.a f11052c = new InterfaceC7432a.a() { // from class: V4.A
        @Override // p432u5.InterfaceC7432a.a
        /* JADX INFO: renamed from: a */
        public final void mo12300a(InterfaceC7433b interfaceC7433b) {
            C2608D.m12303d(interfaceC7433b);
        }
    };

    /* JADX INFO: renamed from: d */
    private static final InterfaceC7433b f11053d = new InterfaceC7433b() { // from class: V4.B
        @Override // p432u5.InterfaceC7433b
        public final Object get() {
            return C2608D.m12301b();
        }
    };

    /* JADX INFO: renamed from: a */
    private InterfaceC7432a.a f11054a;

    /* JADX INFO: renamed from: b */
    private volatile InterfaceC7433b f11055b;

    private C2608D(InterfaceC7432a.a aVar, InterfaceC7433b interfaceC7433b) {
        this.f11054a = aVar;
        this.f11055b = interfaceC7433b;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m12301b() {
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m12302c(InterfaceC7432a.a aVar, InterfaceC7432a.a aVar2, InterfaceC7433b interfaceC7433b) {
        aVar.mo12300a(interfaceC7433b);
        aVar2.mo12300a(interfaceC7433b);
    }

    /* JADX INFO: renamed from: e */
    static C2608D m12304e() {
        return new C2608D(f11052c, f11053d);
    }

    /* JADX INFO: renamed from: f */
    static C2608D m12305f(InterfaceC7433b interfaceC7433b) {
        return new C2608D(null, interfaceC7433b);
    }

    @Override // p432u5.InterfaceC7432a
    /* JADX INFO: renamed from: a */
    public void mo12306a(final InterfaceC7432a.a aVar) {
        InterfaceC7433b interfaceC7433b;
        InterfaceC7433b interfaceC7433b2;
        InterfaceC7433b interfaceC7433b3 = this.f11055b;
        InterfaceC7433b interfaceC7433b4 = f11053d;
        if (interfaceC7433b3 != interfaceC7433b4) {
            aVar.mo12300a(interfaceC7433b3);
            return;
        }
        synchronized (this) {
            interfaceC7433b = this.f11055b;
            if (interfaceC7433b != interfaceC7433b4) {
                interfaceC7433b2 = interfaceC7433b;
            } else {
                final InterfaceC7432a.a aVar2 = this.f11054a;
                this.f11054a = new InterfaceC7432a.a() { // from class: V4.C
                    @Override // p432u5.InterfaceC7432a.a
                    /* JADX INFO: renamed from: a */
                    public final void mo12300a(InterfaceC7433b interfaceC7433b5) {
                        C2608D.m12302c(aVar2, aVar, interfaceC7433b5);
                    }
                };
                interfaceC7433b2 = null;
            }
        }
        if (interfaceC7433b2 != null) {
            aVar.mo12300a(interfaceC7433b);
        }
    }

    /* JADX INFO: renamed from: g */
    void m12307g(InterfaceC7433b interfaceC7433b) {
        InterfaceC7432a.a aVar;
        if (this.f11055b != f11053d) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (this) {
            aVar = this.f11054a;
            this.f11054a = null;
            this.f11055b = interfaceC7433b;
        }
        aVar.mo12300a(interfaceC7433b);
    }

    @Override // p432u5.InterfaceC7433b
    public Object get() {
        return this.f11055b.get();
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m12303d(InterfaceC7433b interfaceC7433b) {
    }
}
