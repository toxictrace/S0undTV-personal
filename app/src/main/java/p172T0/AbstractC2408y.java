package p172T0;

import androidx.media3.exoplayer.InterfaceC3852I0;
import androidx.media3.exoplayer.InterfaceC3854J0;
import p086J4.AbstractC1315o;
import p145Q0.C2093r0;
import p145Q0.InterfaceC2039G;
import p181U0.InterfaceC2509d;
import p463y0.AbstractC7856N;
import p463y0.C7859Q;
import p463y0.C7869d;

/* JADX INFO: renamed from: T0.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2408y {

    /* JADX INFO: renamed from: a */
    private a f9990a;

    /* JADX INFO: renamed from: b */
    private InterfaceC2509d f9991b;

    /* JADX INFO: renamed from: T0.y$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo11310a(InterfaceC3852I0 interfaceC3852I0);

        /* JADX INFO: renamed from: b */
        void mo11311b(C7859Q c7859q);
    }

    /* JADX INFO: renamed from: b */
    protected final InterfaceC2509d m11307b() {
        return (InterfaceC2509d) AbstractC1315o.m5662p(this.f9991b);
    }

    /* JADX INFO: renamed from: c */
    public abstract C7859Q mo11197c();

    /* JADX INFO: renamed from: d */
    public abstract InterfaceC3854J0.a mo11198d();

    /* JADX INFO: renamed from: e */
    public void mo11200e(a aVar, InterfaceC2509d interfaceC2509d) {
        AbstractC1315o.m5667u(this.f9990a == null);
        this.f9990a = aVar;
        this.f9991b = interfaceC2509d;
    }

    /* JADX INFO: renamed from: f */
    protected final void m11308f(C7859Q c7859q) {
        a aVar = this.f9990a;
        if (aVar != null) {
            aVar.mo11311b(c7859q);
        }
    }

    /* JADX INFO: renamed from: g */
    protected final void m11309g(InterfaceC3852I0 interfaceC3852I0) {
        a aVar = this.f9990a;
        if (aVar != null) {
            aVar.mo11310a(interfaceC3852I0);
        }
    }

    /* JADX INFO: renamed from: h */
    public abstract boolean mo11204h();

    /* JADX INFO: renamed from: i */
    public abstract void mo11206i(C7859Q c7859q);

    /* JADX INFO: renamed from: j */
    public abstract void mo11294j(Object obj);

    /* JADX INFO: renamed from: k */
    public void mo11208k() {
        this.f9990a = null;
        this.f9991b = null;
    }

    /* JADX INFO: renamed from: l */
    public abstract C2409z mo11295l(InterfaceC3854J0[] interfaceC3854J0Arr, C2093r0 c2093r0, InterfaceC2039G.b bVar, AbstractC7856N abstractC7856N);

    /* JADX INFO: renamed from: m */
    public abstract void mo11210m(C7869d c7869d);

    /* JADX INFO: renamed from: n */
    public abstract void mo11211n(C7859Q c7859q);
}
