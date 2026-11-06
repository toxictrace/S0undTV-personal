package p145Q0;

import p463y0.AbstractC7856N;
import p463y0.C7843A;

/* JADX INFO: renamed from: Q0.p0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2089p0 extends AbstractC2100w {

    /* JADX INFO: renamed from: f */
    private final C7843A f8970f;

    private C2089p0(AbstractC7856N abstractC7856N, C7843A c7843a) {
        super(abstractC7856N);
        this.f8970f = c7843a;
    }

    /* JADX INFO: renamed from: s */
    public static C2089p0 m9985s(AbstractC7856N abstractC7856N, C7843A c7843a) {
        return abstractC7856N instanceof C2089p0 ? new C2089p0(((C2089p0) abstractC7856N).f9020e, c7843a) : new C2089p0(abstractC7856N, c7843a);
    }

    @Override // p145Q0.AbstractC2100w, p463y0.AbstractC7856N
    /* JADX INFO: renamed from: o */
    public AbstractC7856N.c mo2863o(int i8, AbstractC7856N.c cVar, long j8) {
        super.mo2863o(i8, cVar, j8);
        C7843A c7843a = this.f8970f;
        cVar.f34524c = c7843a;
        C7843A.h hVar = c7843a.f34189b;
        cVar.f34523b = hVar != null ? hVar.f34291h : null;
        return cVar;
    }
}
