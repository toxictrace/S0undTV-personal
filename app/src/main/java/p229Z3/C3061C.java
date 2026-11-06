package p229Z3;

import android.util.Log;
import java.util.Set;
import p211X3.C2835b;
import p220Y3.C2954a;
import p239a4.AbstractC3239c;
import p239a4.InterfaceC3251i;

/* JADX INFO: renamed from: Z3.C */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3061C implements AbstractC3239c.c, InterfaceC3071M {

    /* JADX INFO: renamed from: a */
    private final C2954a.f f12723a;

    /* JADX INFO: renamed from: b */
    private final C3086b f12724b;

    /* JADX INFO: renamed from: c */
    private InterfaceC3251i f12725c = null;

    /* JADX INFO: renamed from: d */
    private Set f12726d = null;

    /* JADX INFO: renamed from: e */
    private boolean f12727e = false;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ C3091e f12728f;

    public C3061C(C3091e c3091e, C2954a.f fVar, C3086b c3086b) {
        this.f12728f = c3091e;
        this.f12723a = fVar;
        this.f12724b = c3086b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public final void m14048i() {
        InterfaceC3251i interfaceC3251i;
        if (!this.f12727e || (interfaceC3251i = this.f12725c) == null) {
            return;
        }
        this.f12723a.m13707d(interfaceC3251i, this.f12726d);
    }

    @Override // p229Z3.InterfaceC3071M
    /* JADX INFO: renamed from: a */
    public final void mo14049a(C2835b c2835b) {
        C3111y c3111y = (C3111y) this.f12728f.f12805w.get(this.f12724b);
        if (c3111y != null) {
            c3111y.m14209I(c2835b);
        }
    }

    @Override // p239a4.AbstractC3239c.c
    /* JADX INFO: renamed from: b */
    public final void mo14050b(C2835b c2835b) {
        this.f12728f.f12794A.post(new RunnableC3060B(this, c2835b));
    }

    @Override // p229Z3.InterfaceC3071M
    /* JADX INFO: renamed from: c */
    public final void mo14051c(InterfaceC3251i interfaceC3251i, Set set) {
        if (interfaceC3251i == null || set == null) {
            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
            mo14049a(new C2835b(4));
        } else {
            this.f12725c = interfaceC3251i;
            this.f12726d = set;
            m14048i();
        }
    }

    @Override // p229Z3.InterfaceC3071M
    /* JADX INFO: renamed from: d */
    public final void mo14052d(int i8) {
        C3111y c3111y = (C3111y) this.f12728f.f12805w.get(this.f12724b);
        if (c3111y != null) {
            if (c3111y.f12840l) {
                c3111y.m14209I(new C2835b(17));
            } else {
                c3111y.mo14062a(i8);
            }
        }
    }
}
