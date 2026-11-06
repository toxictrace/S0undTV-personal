package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4776f0 {

    /* JADX INFO: renamed from: a */
    final C4894s1 f21337a;

    /* JADX INFO: renamed from: b */
    C4676T1 f21338b;

    /* JADX INFO: renamed from: c */
    final C4748c f21339c;

    /* JADX INFO: renamed from: d */
    private final C4673S7 f21340d;

    public C4776f0() {
        C4894s1 c4894s1 = new C4894s1();
        this.f21337a = c4894s1;
        this.f21338b = c4894s1.f21561b.m23998c();
        this.f21339c = new C4748c();
        this.f21340d = new C4673S7();
        c4894s1.f21563d.m25047a("internal.registerCallback", new Callable() { // from class: com.google.android.gms.internal.measurement.D
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f20926a.m24562g();
            }
        });
        c4894s1.f21563d.m25047a("internal.eventLogger", new Callable() { // from class: com.google.android.gms.internal.measurement.a
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return new C4726Z3(this.f21286a.f21339c);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m24556a(String str, Callable callable) {
        this.f21337a.f21563d.m25047a(str, callable);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m24557b(C4739b c4739b) throws C4550F0 {
        try {
            C4748c c4748c = this.f21339c;
            c4748c.m24422b(c4739b);
            this.f21337a.f21562c.m24000e("runtime.counter", new C4811j(Double.valueOf(0.0d)));
            this.f21340d.m23994b(this.f21338b.m23998c(), c4748c);
            return m24558c() || m24559d();
        } catch (Throwable th) {
            throw new C4550F0(th);
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m24558c() {
        C4748c c4748c = this.f21339c;
        return !c4748c.m24423c().equals(c4748c.m24421a());
    }

    /* JADX INFO: renamed from: d */
    public final boolean m24559d() {
        return !this.f21339c.m24426f().isEmpty();
    }

    /* JADX INFO: renamed from: e */
    public final C4748c m24560e() {
        return this.f21339c;
    }

    /* JADX INFO: renamed from: f */
    public final void m24561f(C4941x3 c4941x3) throws C4550F0 {
        AbstractC4820k abstractC4820k;
        try {
            C4894s1 c4894s1 = this.f21337a;
            this.f21338b = c4894s1.f21561b.m23998c();
            if (c4894s1.m24764a(this.f21338b, (C4517B3[]) c4941x3.m25076F().toArray(new C4517B3[0])) instanceof C4793h) {
                throw new IllegalStateException("Program loading failed");
            }
            for (C4914u3 c4914u3 : c4941x3.m25077G().m24767F()) {
                List listM24976G = c4914u3.m24976G();
                String strM24975F = c4914u3.m24975F();
                Iterator it = listM24976G.iterator();
                while (it.hasNext()) {
                    InterfaceC4883r interfaceC4883rM24764a = c4894s1.m24764a(this.f21338b, (C4517B3) it.next());
                    if (!(interfaceC4883rM24764a instanceof C4856o)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    C4676T1 c4676t1 = this.f21338b;
                    if (c4676t1.m23999d(strM24975F)) {
                        InterfaceC4883r interfaceC4883rM24003h = c4676t1.m24003h(strM24975F);
                        if (!(interfaceC4883rM24003h instanceof AbstractC4820k)) {
                            throw new IllegalStateException("Invalid function name: ".concat(String.valueOf(strM24975F)));
                        }
                        abstractC4820k = (AbstractC4820k) interfaceC4883rM24003h;
                    } else {
                        abstractC4820k = null;
                    }
                    if (abstractC4820k == null) {
                        throw new IllegalStateException("Rule function is undefined: ".concat(String.valueOf(strM24975F)));
                    }
                    abstractC4820k.mo23789a(this.f21338b, Collections.singletonList(interfaceC4883rM24764a));
                }
            }
        } catch (Throwable th) {
            throw new C4550F0(th);
        }
    }

    /* JADX INFO: renamed from: g */
    final /* synthetic */ AbstractC4820k m24562g() {
        return new C4638O7(this.f21340d);
    }
}
