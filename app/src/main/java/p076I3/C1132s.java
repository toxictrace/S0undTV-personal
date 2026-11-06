package p076I3;

import p058G3.AbstractC0703c;
import p058G3.C0702b;
import p058G3.InterfaceC0707g;
import p058G3.InterfaceC0708h;
import p058G3.InterfaceC0710j;

/* JADX INFO: renamed from: I3.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C1132s implements InterfaceC0708h {

    /* JADX INFO: renamed from: a */
    private final AbstractC1129p f4506a;

    /* JADX INFO: renamed from: b */
    private final String f4507b;

    /* JADX INFO: renamed from: c */
    private final C0702b f4508c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC0707g f4509d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC1133t f4510e;

    C1132s(AbstractC1129p abstractC1129p, String str, C0702b c0702b, InterfaceC0707g interfaceC0707g, InterfaceC1133t interfaceC1133t) {
        this.f4506a = abstractC1129p;
        this.f4507b = str;
        this.f4508c = c0702b;
        this.f4509d = interfaceC0707g;
        this.f4510e = interfaceC1133t;
    }

    @Override // p058G3.InterfaceC0708h
    /* JADX INFO: renamed from: a */
    public void mo3174a(AbstractC0703c abstractC0703c) {
        mo3175b(abstractC0703c, new InterfaceC0710j() { // from class: I3.r
            @Override // p058G3.InterfaceC0710j
            /* JADX INFO: renamed from: a */
            public final void mo3177a(Exception exc) {
                C1132s.m5068c(exc);
            }
        });
    }

    @Override // p058G3.InterfaceC0708h
    /* JADX INFO: renamed from: b */
    public void mo3175b(AbstractC0703c abstractC0703c, InterfaceC0710j interfaceC0710j) {
        this.f4510e.mo5070a(AbstractC1128o.m5063a().mo5029e(this.f4506a).mo5027c(abstractC0703c).mo5030f(this.f4507b).mo5028d(this.f4509d).mo5026b(this.f4508c).mo5025a(), interfaceC0710j);
    }

    /* JADX INFO: renamed from: d */
    AbstractC1129p m5069d() {
        return this.f4506a;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m5068c(Exception exc) {
    }
}
