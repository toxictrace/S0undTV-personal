package p239a4;

import android.app.PendingIntent;
import android.os.Bundle;
import p211X3.C2835b;

/* JADX INFO: renamed from: a4.K */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3220K extends AbstractC3232X {

    /* JADX INFO: renamed from: d */
    public final int f13087d;

    /* JADX INFO: renamed from: e */
    public final Bundle f13088e;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ AbstractC3239c f13089f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected AbstractC3220K(AbstractC3239c abstractC3239c, int i8, Bundle bundle) {
        super(abstractC3239c, Boolean.TRUE);
        this.f13089f = abstractC3239c;
        this.f13087d = i8;
        this.f13088e = bundle;
    }

    @Override // p239a4.AbstractC3232X
    /* JADX INFO: renamed from: a */
    protected final /* bridge */ /* synthetic */ void mo14502a(Object obj) {
        if (this.f13087d != 0) {
            this.f13089f.m14538i0(1, null);
            Bundle bundle = this.f13088e;
            mo14504f(new C2835b(this.f13087d, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null));
        } else {
            if (mo14505g()) {
                return;
            }
            this.f13089f.m14538i0(1, null);
            mo14504f(new C2835b(8, null));
        }
    }

    /* JADX INFO: renamed from: f */
    protected abstract void mo14504f(C2835b c2835b);

    /* JADX INFO: renamed from: g */
    protected abstract boolean mo14505g();

    @Override // p239a4.AbstractC3232X
    /* JADX INFO: renamed from: b */
    protected final void mo14503b() {
    }
}
