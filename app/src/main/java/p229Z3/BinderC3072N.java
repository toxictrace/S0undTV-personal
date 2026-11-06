package p229Z3;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import java.util.Set;
import p211X3.C2835b;
import p220Y3.AbstractC2959f;
import p220Y3.C2954a;
import p239a4.AbstractC3261n;
import p239a4.C3218I;
import p239a4.C3241d;
import p367n4.AbstractC6730d;
import p367n4.InterfaceC6731e;
import p376o4.AbstractBinderC6780d;
import p376o4.C6788l;

/* JADX INFO: renamed from: Z3.N */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC3072N extends AbstractBinderC6780d implements AbstractC2959f.a, AbstractC2959f.b {

    /* JADX INFO: renamed from: k */
    private static final C2954a.a f12747k = AbstractC6730d.f29521c;

    /* JADX INFO: renamed from: d */
    private final Context f12748d;

    /* JADX INFO: renamed from: e */
    private final Handler f12749e;

    /* JADX INFO: renamed from: f */
    private final C2954a.a f12750f;

    /* JADX INFO: renamed from: g */
    private final Set f12751g;

    /* JADX INFO: renamed from: h */
    private final C3241d f12752h;

    /* JADX INFO: renamed from: i */
    private InterfaceC6731e f12753i;

    /* JADX INFO: renamed from: j */
    private InterfaceC3071M f12754j;

    public BinderC3072N(Context context, Handler handler, C3241d c3241d) {
        C2954a.a aVar = f12747k;
        this.f12748d = context;
        this.f12749e = handler;
        this.f12752h = (C3241d) AbstractC3261n.m14644k(c3241d, "ClientSettings must not be null");
        this.f12751g = c3241d.m14585e();
        this.f12750f = aVar;
    }

    /* JADX INFO: renamed from: e0 */
    static /* bridge */ /* synthetic */ void m14061e0(BinderC3072N binderC3072N, C6788l c6788l) {
        C2835b c2835bM32478d = c6788l.m32478d();
        if (c2835bM32478d.m13342n()) {
            C3218I c3218i = (C3218I) AbstractC3261n.m14643j(c6788l.m32479e());
            C2835b c2835bM14500d = c3218i.m14500d();
            if (!c2835bM14500d.m13342n()) {
                String strValueOf = String.valueOf(c2835bM14500d);
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(strValueOf), new Exception());
                binderC3072N.f12754j.mo14049a(c2835bM14500d);
                binderC3072N.f12753i.m13711h();
                return;
            }
            binderC3072N.f12754j.mo14051c(c3218i.m14501e(), binderC3072N.f12751g);
        } else {
            binderC3072N.f12754j.mo14049a(c2835bM32478d);
        }
        binderC3072N.f12753i.m13711h();
    }

    @Override // p229Z3.InterfaceC3090d
    /* JADX INFO: renamed from: a */
    public final void mo14062a(int i8) {
        this.f12754j.mo14052d(i8);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [Y3.a$f, n4.e] */
    /* JADX INFO: renamed from: f0 */
    public final void m14063f0(InterfaceC3071M interfaceC3071M) {
        InterfaceC6731e interfaceC6731e = this.f12753i;
        if (interfaceC6731e != null) {
            interfaceC6731e.m13711h();
        }
        this.f12752h.m14589i(Integer.valueOf(System.identityHashCode(this)));
        C2954a.a aVar = this.f12750f;
        Context context = this.f12748d;
        Handler handler = this.f12749e;
        C3241d c3241d = this.f12752h;
        this.f12753i = aVar.mo13702a(context, handler.getLooper(), c3241d, c3241d.m14586f(), this, this);
        this.f12754j = interfaceC3071M;
        Set set = this.f12751g;
        if (set == null || set.isEmpty()) {
            this.f12749e.post(new RunnableC3069K(this));
        } else {
            this.f12753i.mo32331p();
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final void m14064g0() {
        InterfaceC6731e interfaceC6731e = this.f12753i;
        if (interfaceC6731e != null) {
            interfaceC6731e.m13711h();
        }
    }

    @Override // p229Z3.InterfaceC3097k
    /* JADX INFO: renamed from: h */
    public final void mo14065h(C2835b c2835b) {
        this.f12754j.mo14049a(c2835b);
    }

    @Override // p229Z3.InterfaceC3090d
    /* JADX INFO: renamed from: i */
    public final void mo14066i(Bundle bundle) {
        this.f12753i.mo32330j(this);
    }

    @Override // p376o4.InterfaceC6782f
    /* JADX INFO: renamed from: m */
    public final void mo14067m(C6788l c6788l) {
        this.f12749e.post(new RunnableC3070L(this, c6788l));
    }
}
