package p139P3;

import java.util.concurrent.Executor;
import p094K3.InterfaceC1392b;
import p133O6.InterfaceC1807a;
import p148Q3.InterfaceC2150d;
import p157R3.InterfaceC2262b;

/* JADX INFO: renamed from: P3.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1970w implements InterfaceC1392b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1807a f8405a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1807a f8406b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1807a f8407c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC1807a f8408d;

    public C1970w(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2, InterfaceC1807a interfaceC1807a3, InterfaceC1807a interfaceC1807a4) {
        this.f8405a = interfaceC1807a;
        this.f8406b = interfaceC1807a2;
        this.f8407c = interfaceC1807a3;
        this.f8408d = interfaceC1807a4;
    }

    /* JADX INFO: renamed from: a */
    public static C1970w m9399a(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2, InterfaceC1807a interfaceC1807a3, InterfaceC1807a interfaceC1807a4) {
        return new C1970w(interfaceC1807a, interfaceC1807a2, interfaceC1807a3, interfaceC1807a4);
    }

    /* JADX INFO: renamed from: c */
    public static C1969v m9400c(Executor executor, InterfaceC2150d interfaceC2150d, InterfaceC1971x interfaceC1971x, InterfaceC2262b interfaceC2262b) {
        return new C1969v(executor, interfaceC2150d, interfaceC1971x, interfaceC2262b);
    }

    @Override // p133O6.InterfaceC1807a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1969v get() {
        return m9400c((Executor) this.f8405a.get(), (InterfaceC2150d) this.f8406b.get(), (InterfaceC1971x) this.f8407c.get(), (InterfaceC2262b) this.f8408d.get());
    }
}
