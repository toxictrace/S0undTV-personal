package p071H7;

import p035D7.InterfaceC0368d;
import p053F7.C0550e;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6230l;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: H7.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0998n {

    /* JADX INFO: renamed from: a */
    private final C0550e f3932a;

    /* JADX INFO: renamed from: b */
    private boolean f3933b;

    /* JADX INFO: renamed from: H7.n$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    /* synthetic */ class a extends AbstractC6230l implements InterfaceC6127p {
        a(Object obj) {
            super(2, obj, C0998n.class, "readIfAbsent", "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", 0);
        }

        @Override // p295f7.InterfaceC6127p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m4347n((InterfaceC0368d) obj, ((Number) obj2).intValue());
        }

        /* JADX INFO: renamed from: n */
        public final Boolean m4347n(InterfaceC0368d interfaceC0368d, int i8) {
            AbstractC6232n.m31003e(interfaceC0368d, "p0");
            return Boolean.valueOf(((C0998n) this.f27864o).m4343e(interfaceC0368d, i8));
        }
    }

    public C0998n(InterfaceC0368d interfaceC0368d) {
        AbstractC6232n.m31003e(interfaceC0368d, "descriptor");
        this.f3932a = new C0550e(interfaceC0368d, new a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public final boolean m4343e(InterfaceC0368d interfaceC0368d, int i8) {
        boolean z8 = !interfaceC0368d.mo1633k(i8) && interfaceC0368d.mo1632j(i8).mo1625c();
        this.f3933b = z8;
        return z8;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4344b() {
        return this.f3933b;
    }

    /* JADX INFO: renamed from: c */
    public final void m4345c(int i8) {
        this.f3932a.m2637a(i8);
    }

    /* JADX INFO: renamed from: d */
    public final int m4346d() {
        return this.f3932a.m2638d();
    }
}
