package p071H7;

import p062G7.AbstractC0739b;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: H7.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0992h extends C0991g {

    /* JADX INFO: renamed from: c */
    private final AbstractC0739b f3929c;

    /* JADX INFO: renamed from: d */
    private int f3930d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0992h(InterfaceC0996l interfaceC0996l, AbstractC0739b abstractC0739b) {
        super(interfaceC0996l);
        AbstractC6232n.m31003e(interfaceC0996l, "writer");
        AbstractC6232n.m31003e(abstractC0739b, "json");
        this.f3929c = abstractC0739b;
    }

    @Override // p071H7.C0991g
    /* JADX INFO: renamed from: b */
    public void mo4321b() {
        m4331l(true);
        this.f3930d++;
    }

    @Override // p071H7.C0991g
    /* JADX INFO: renamed from: c */
    public void mo4322c() {
        m4331l(false);
        m4328i("\n");
        int i8 = this.f3930d;
        for (int i9 = 0; i9 < i8; i9++) {
            m4328i(this.f3929c.m3487c().m3503n());
        }
    }

    @Override // p071H7.C0991g
    /* JADX INFO: renamed from: d */
    public void mo4323d() {
        if (m4320a()) {
            m4331l(false);
        } else {
            mo4322c();
        }
    }

    @Override // p071H7.C0991g
    /* JADX INFO: renamed from: m */
    public void mo4332m() {
        m4324e(' ');
    }

    @Override // p071H7.C0991g
    /* JADX INFO: renamed from: n */
    public void mo4333n() {
        this.f3930d--;
    }
}
