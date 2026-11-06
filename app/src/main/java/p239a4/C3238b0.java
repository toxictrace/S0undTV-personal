package p239a4;

import android.os.Bundle;
import p211X3.C2835b;

/* JADX INFO: renamed from: a4.b0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3238b0 extends AbstractC3220K {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ AbstractC3239c f13106g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3238b0(AbstractC3239c abstractC3239c, int i8, Bundle bundle) {
        super(abstractC3239c, i8, bundle);
        this.f13106g = abstractC3239c;
    }

    @Override // p239a4.AbstractC3220K
    /* JADX INFO: renamed from: f */
    protected final void mo14504f(C2835b c2835b) {
        if (this.f13106g.m14574t() && AbstractC3239c.m14537h0(this.f13106g)) {
            AbstractC3239c.m14534d0(this.f13106g, 16);
        } else {
            this.f13106g.f13127p.mo14050b(c2835b);
            this.f13106g.m14550L(c2835b);
        }
    }

    @Override // p239a4.AbstractC3220K
    /* JADX INFO: renamed from: g */
    protected final boolean mo14505g() {
        this.f13106g.f13127p.mo14050b(C2835b.f11871r);
        return true;
    }
}
