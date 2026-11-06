package p115M6;

import android.content.Context;
import com.bumptech.glide.ComponentCallbacks2C4420d;
import com.bumptech.glide.ComponentCallbacks2C4451o;
import p301g3.InterfaceC6189j;
import p301g3.InterfaceC6195p;
import p330j3.C6471h;

/* JADX INFO: renamed from: M6.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C1647j extends ComponentCallbacks2C4451o {
    public C1647j(ComponentCallbacks2C4420d componentCallbacks2C4420d, InterfaceC6189j interfaceC6189j, InterfaceC6195p interfaceC6195p, Context context) {
        super(componentCallbacks2C4420d, interfaceC6189j, interfaceC6195p, context);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C4451o
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public C1646i mo7840f(Class cls) {
        return new C1646i(this.f20726n, this, cls, this.f20727o);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C4451o
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public C1646i mo7841l() {
        return (C1646i) super.mo7841l();
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C4451o
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public C1646i mo7842m() {
        return (C1646i) super.mo7842m();
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C4451o
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public C1646i mo7843u(String str) {
        return (C1646i) super.mo7843u(str);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C4451o
    /* JADX INFO: renamed from: z */
    protected void mo7844z(C6471h c6471h) {
        if (c6471h instanceof C1645h) {
            super.mo7844z(c6471h);
        } else {
            super.mo7844z(new C1645h().mo7785a(c6471h));
        }
    }
}
