package p139P3;

import java.util.Iterator;
import java.util.concurrent.Executor;
import p076I3.AbstractC1129p;
import p148Q3.InterfaceC2150d;
import p157R3.InterfaceC2262b;

/* JADX INFO: renamed from: P3.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1969v {

    /* JADX INFO: renamed from: a */
    private final Executor f8401a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2150d f8402b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1971x f8403c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC2262b f8404d;

    C1969v(Executor executor, InterfaceC2150d interfaceC2150d, InterfaceC1971x interfaceC1971x, InterfaceC2262b interfaceC2262b) {
        this.f8401a = executor;
        this.f8402b = interfaceC2150d;
        this.f8403c = interfaceC1971x;
        this.f8404d = interfaceC2262b;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m9396a(C1969v c1969v) {
        Iterator it = c1969v.f8402b.mo10220S().iterator();
        while (it.hasNext()) {
            c1969v.f8403c.mo9365a((AbstractC1129p) it.next(), 1);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public void m9398c() {
        this.f8401a.execute(new Runnable() { // from class: P3.t
            @Override // java.lang.Runnable
            public final void run() {
                C1969v c1969v = this.f8399n;
                c1969v.f8404d.mo10222a(new InterfaceC2262b.a() { // from class: P3.u
                    @Override // p157R3.InterfaceC2262b.a
                    /* JADX INFO: renamed from: f */
                    public final Object mo8512f() {
                        return C1969v.m9396a(c1969v);
                    }
                });
            }
        });
    }
}
