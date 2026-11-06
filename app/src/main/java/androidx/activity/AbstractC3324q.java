package androidx.activity;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p295f7.InterfaceC6112a;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: androidx.activity.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3324q {

    /* JADX INFO: renamed from: a */
    private boolean f13407a;

    /* JADX INFO: renamed from: b */
    private final CopyOnWriteArrayList f13408b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c */
    private InterfaceC6112a f13409c;

    public AbstractC3324q(boolean z8) {
        this.f13407a = z8;
    }

    /* JADX INFO: renamed from: a */
    public final void m14824a(InterfaceC3310c interfaceC3310c) {
        AbstractC6232n.m31003e(interfaceC3310c, "cancellable");
        this.f13408b.add(interfaceC3310c);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC6112a m14825b() {
        return this.f13409c;
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo14827d();

    /* JADX INFO: renamed from: e */
    public void m14828e(C3309b c3309b) {
        AbstractC6232n.m31003e(c3309b, "backEvent");
    }

    /* JADX INFO: renamed from: f */
    public void m14829f(C3309b c3309b) {
        AbstractC6232n.m31003e(c3309b, "backEvent");
    }

    /* JADX INFO: renamed from: g */
    public final boolean m14830g() {
        return this.f13407a;
    }

    /* JADX INFO: renamed from: h */
    public final void m14831h() {
        Iterator it = this.f13408b.iterator();
        while (it.hasNext()) {
            ((InterfaceC3310c) it.next()).cancel();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m14832i(InterfaceC3310c interfaceC3310c) {
        AbstractC6232n.m31003e(interfaceC3310c, "cancellable");
        this.f13408b.remove(interfaceC3310c);
    }

    /* JADX INFO: renamed from: j */
    public final void m14833j(boolean z8) {
        this.f13407a = z8;
        InterfaceC6112a interfaceC6112a = this.f13409c;
        if (interfaceC6112a != null) {
            interfaceC6112a.mo1354c();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m14834k(InterfaceC6112a interfaceC6112a) {
        this.f13409c = interfaceC6112a;
    }

    /* JADX INFO: renamed from: c */
    public void m14826c() {
    }
}
