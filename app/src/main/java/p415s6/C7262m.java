package p415s6;

import p141P5.AbstractC1983j;
import p141P5.C1976c;
import p141P5.InterfaceC1988o;
import p204W5.C2709m;

/* JADX INFO: renamed from: s6.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C7262m extends C7256g {

    /* JADX INFO: renamed from: c */
    private boolean f31430c;

    public C7262m(InterfaceC1988o interfaceC1988o) {
        super(interfaceC1988o);
        this.f31430c = true;
    }

    @Override // p415s6.C7256g
    /* JADX INFO: renamed from: e */
    protected C1976c mo34049e(AbstractC1983j abstractC1983j) {
        if (this.f31430c) {
            this.f31430c = false;
            return new C1976c(new C2709m(abstractC1983j.mo9425e()));
        }
        this.f31430c = true;
        return new C1976c(new C2709m(abstractC1983j));
    }
}
