package p130O3;

import java.util.concurrent.Executor;
import p085J3.InterfaceC1292e;
import p094K3.InterfaceC1392b;
import p133O6.InterfaceC1807a;
import p139P3.InterfaceC1971x;
import p148Q3.InterfaceC2150d;
import p157R3.InterfaceC2262b;

/* JADX INFO: renamed from: O3.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1785d implements InterfaceC1392b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1807a f7904a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1807a f7905b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1807a f7906c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC1807a f7907d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC1807a f7908e;

    public C1785d(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2, InterfaceC1807a interfaceC1807a3, InterfaceC1807a interfaceC1807a4, InterfaceC1807a interfaceC1807a5) {
        this.f7904a = interfaceC1807a;
        this.f7905b = interfaceC1807a2;
        this.f7906c = interfaceC1807a3;
        this.f7907d = interfaceC1807a4;
        this.f7908e = interfaceC1807a5;
    }

    /* JADX INFO: renamed from: a */
    public static C1785d m8516a(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2, InterfaceC1807a interfaceC1807a3, InterfaceC1807a interfaceC1807a4, InterfaceC1807a interfaceC1807a5) {
        return new C1785d(interfaceC1807a, interfaceC1807a2, interfaceC1807a3, interfaceC1807a4, interfaceC1807a5);
    }

    /* JADX INFO: renamed from: c */
    public static C1784c m8517c(Executor executor, InterfaceC1292e interfaceC1292e, InterfaceC1971x interfaceC1971x, InterfaceC2150d interfaceC2150d, InterfaceC2262b interfaceC2262b) {
        return new C1784c(executor, interfaceC1292e, interfaceC1971x, interfaceC2150d, interfaceC2262b);
    }

    @Override // p133O6.InterfaceC1807a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1784c get() {
        return m8517c((Executor) this.f7904a.get(), (InterfaceC1292e) this.f7905b.get(), (InterfaceC1971x) this.f7906c.get(), (InterfaceC2150d) this.f7907d.get(), (InterfaceC2262b) this.f7908e.get());
    }
}
