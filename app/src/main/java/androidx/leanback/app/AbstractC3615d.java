package androidx.leanback.app;

import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.leanback.transition.AbstractC3650d;
import androidx.leanback.transition.AbstractC3651e;
import p409s0.C7179a;

/* JADX INFO: renamed from: androidx.leanback.app.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3615d extends C3616e {

    /* JADX INFO: renamed from: N0 */
    Object f15994N0;

    /* JADX INFO: renamed from: z0 */
    final C7179a.c f15996z0 = new C7179a.c("START", true, false);

    /* JADX INFO: renamed from: A0 */
    final C7179a.c f15981A0 = new C7179a.c("ENTRANCE_INIT");

    /* JADX INFO: renamed from: B0 */
    final C7179a.c f15982B0 = new a("ENTRANCE_ON_PREPARED", true, false);

    /* JADX INFO: renamed from: C0 */
    final C7179a.c f15983C0 = new b("ENTRANCE_ON_PREPARED_ON_CREATEVIEW");

    /* JADX INFO: renamed from: D0 */
    final C7179a.c f15984D0 = new c("STATE_ENTRANCE_PERFORM");

    /* JADX INFO: renamed from: E0 */
    final C7179a.c f15985E0 = new d("ENTRANCE_ON_ENDED");

    /* JADX INFO: renamed from: F0 */
    final C7179a.c f15986F0 = new C7179a.c("ENTRANCE_COMPLETE", true, false);

    /* JADX INFO: renamed from: G0 */
    final C7179a.b f15987G0 = new C7179a.b("onCreate");

    /* JADX INFO: renamed from: H0 */
    final C7179a.b f15988H0 = new C7179a.b("onCreateView");

    /* JADX INFO: renamed from: I0 */
    final C7179a.b f15989I0 = new C7179a.b("prepareEntranceTransition");

    /* JADX INFO: renamed from: J0 */
    final C7179a.b f15990J0 = new C7179a.b("startEntranceTransition");

    /* JADX INFO: renamed from: K0 */
    final C7179a.b f15991K0 = new C7179a.b("onEntranceTransitionEnd");

    /* JADX INFO: renamed from: L0 */
    final C7179a.a f15992L0 = new e("EntranceTransitionNotSupport");

    /* JADX INFO: renamed from: M0 */
    final C7179a f15993M0 = new C7179a();

    /* JADX INFO: renamed from: O0 */
    final C3626o f15995O0 = new C3626o();

    /* JADX INFO: renamed from: androidx.leanback.app.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends C7179a.c {
        a(String str, boolean z8, boolean z9) {
            super(str, z8, z9);
        }

        @Override // p409s0.C7179a.c
        /* JADX INFO: renamed from: d */
        public void mo17615d() {
            AbstractC3615d.this.f15995O0.m17875e();
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends C7179a.c {
        b(String str) {
            super(str);
        }

        @Override // p409s0.C7179a.c
        /* JADX INFO: renamed from: d */
        public void mo17615d() {
            AbstractC3615d.this.mo17609n2();
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.d$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c extends C7179a.c {
        c(String str) {
            super(str);
        }

        @Override // p409s0.C7179a.c
        /* JADX INFO: renamed from: d */
        public void mo17615d() {
            AbstractC3615d.this.f15995O0.m17871a();
            AbstractC3615d.this.m17611p2();
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.d$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class d extends C7179a.c {
        d(String str) {
            super(str);
        }

        @Override // p409s0.C7179a.c
        /* JADX INFO: renamed from: d */
        public void mo17615d() {
            AbstractC3615d.this.mo17608m2();
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.d$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class e extends C7179a.a {
        e(String str) {
            super(str);
        }

        @Override // p409s0.C7179a.a
        /* JADX INFO: renamed from: a */
        public boolean mo17616a() {
            return !AbstractC3650d.m17911C();
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.d$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class f implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ View f16002n;

        f(View view) {
            this.f16002n = view;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f16002n.getViewTreeObserver().removeOnPreDrawListener(this);
            if (AbstractC3615d.this.m17145C() == null || AbstractC3615d.this.m17209e0() == null) {
                return true;
            }
            AbstractC3615d.this.m17607l2();
            AbstractC3615d.this.mo17610o2();
            AbstractC3615d abstractC3615d = AbstractC3615d.this;
            Object obj = abstractC3615d.f15994N0;
            if (obj != null) {
                abstractC3615d.mo17613r2(obj);
                return false;
            }
            abstractC3615d.f15993M0.m33898e(abstractC3615d.f15991K0);
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.d$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class g extends AbstractC3651e {
        g() {
        }

        @Override // androidx.leanback.transition.AbstractC3651e
        /* JADX INFO: renamed from: b */
        public void mo17617b(Object obj) {
            AbstractC3615d abstractC3615d = AbstractC3615d.this;
            abstractC3615d.f15994N0 = null;
            abstractC3615d.f15993M0.m33898e(abstractC3615d.f15991K0);
        }
    }

    AbstractC3615d() {
    }

    @Override // androidx.leanback.app.C3616e, androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: G0 */
    public void mo17112G0() {
        this.f15995O0.m17874d(null);
        this.f15995O0.m17873c(null);
        super.mo17112G0();
    }

    @Override // androidx.leanback.app.C3616e, androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: Y0 */
    public void mo17200Y0(View view, Bundle bundle) {
        super.mo17200Y0(view, bundle);
        this.f15993M0.m33898e(this.f15988H0);
    }

    /* JADX INFO: renamed from: h2 */
    protected abstract Object mo17603h2();

    /* JADX INFO: renamed from: i2 */
    void mo17604i2() {
        this.f15993M0.m33894a(this.f15996z0);
        this.f15993M0.m33894a(this.f15981A0);
        this.f15993M0.m33894a(this.f15982B0);
        this.f15993M0.m33894a(this.f15983C0);
        this.f15993M0.m33894a(this.f15984D0);
        this.f15993M0.m33894a(this.f15985E0);
        this.f15993M0.m33894a(this.f15986F0);
    }

    /* JADX INFO: renamed from: j2 */
    void mo17605j2() {
        this.f15993M0.m33897d(this.f15996z0, this.f15981A0, this.f15987G0);
        this.f15993M0.m33896c(this.f15981A0, this.f15986F0, this.f15992L0);
        this.f15993M0.m33897d(this.f15981A0, this.f15986F0, this.f15988H0);
        this.f15993M0.m33897d(this.f15981A0, this.f15982B0, this.f15989I0);
        this.f15993M0.m33897d(this.f15982B0, this.f15983C0, this.f15988H0);
        this.f15993M0.m33897d(this.f15982B0, this.f15984D0, this.f15990J0);
        this.f15993M0.m33895b(this.f15983C0, this.f15984D0);
        this.f15993M0.m33897d(this.f15984D0, this.f15985E0, this.f15991K0);
        this.f15993M0.m33895b(this.f15985E0, this.f15986F0);
    }

    /* JADX INFO: renamed from: k2 */
    public final C3626o m17606k2() {
        return this.f15995O0;
    }

    /* JADX INFO: renamed from: l2 */
    void m17607l2() {
        Object objMo17603h2 = mo17603h2();
        this.f15994N0 = objMo17603h2;
        if (objMo17603h2 == null) {
            return;
        }
        AbstractC3650d.m17913b(objMo17603h2, new g());
    }

    /* JADX INFO: renamed from: m2 */
    protected abstract void mo17608m2();

    /* JADX INFO: renamed from: n2 */
    protected abstract void mo17609n2();

    /* JADX INFO: renamed from: o2 */
    protected abstract void mo17610o2();

    /* JADX INFO: renamed from: p2 */
    void m17611p2() {
        View viewM17209e0 = m17209e0();
        if (viewM17209e0 == null) {
            return;
        }
        viewM17209e0.getViewTreeObserver().addOnPreDrawListener(new f(viewM17209e0));
        viewM17209e0.invalidate();
    }

    /* JADX INFO: renamed from: q2 */
    public void m17612q2() {
        this.f15993M0.m33898e(this.f15989I0);
    }

    /* JADX INFO: renamed from: r2 */
    protected abstract void mo17613r2(Object obj);

    /* JADX INFO: renamed from: s2 */
    public void m17614s2() {
        this.f15993M0.m33898e(this.f15990J0);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: z0 */
    public void mo14123z0(Bundle bundle) {
        mo17604i2();
        mo17605j2();
        this.f15993M0.m33900g();
        super.mo14123z0(bundle);
        this.f15993M0.m33898e(this.f15987G0);
    }
}
