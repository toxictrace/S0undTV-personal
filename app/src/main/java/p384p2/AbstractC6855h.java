package p384p2;

import android.content.Context;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import p160R6.C2267A;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6232n;
import p320i2.AbstractC6340v;
import p365n2.InterfaceC6704a;
import p420t2.InterfaceC7330c;

/* JADX INFO: renamed from: p2.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6855h {

    /* JADX INFO: renamed from: a */
    private final InterfaceC7330c f29810a;

    /* JADX INFO: renamed from: b */
    private final Context f29811b;

    /* JADX INFO: renamed from: c */
    private final Object f29812c;

    /* JADX INFO: renamed from: d */
    private final LinkedHashSet f29813d;

    /* JADX INFO: renamed from: e */
    private Object f29814e;

    protected AbstractC6855h(Context context, InterfaceC7330c interfaceC7330c) {
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(interfaceC7330c, "taskExecutor");
        this.f29810a = interfaceC7330c;
        Context applicationContext = context.getApplicationContext();
        AbstractC6232n.m31002d(applicationContext, "context.applicationContext");
        this.f29811b = applicationContext;
        this.f29812c = new Object();
        this.f29813d = new LinkedHashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m32709b(List list, AbstractC6855h abstractC6855h) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((InterfaceC6704a) it.next()).mo32230a(abstractC6855h.f29814e);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m32710c(InterfaceC6704a interfaceC6704a) {
        AbstractC6232n.m31003e(interfaceC6704a, "listener");
        synchronized (this.f29812c) {
            try {
                if (this.f29813d.add(interfaceC6704a)) {
                    if (this.f29813d.size() == 1) {
                        this.f29814e = mo32698e();
                        AbstractC6340v.m31329e().mo31332a(AbstractC6856i.f29815a, getClass().getSimpleName() + ": initial state = " + this.f29814e);
                        mo32705h();
                    }
                    interfaceC6704a.mo32230a(this.f29814e);
                }
                C2267A c2267a = C2267A.f9604a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    protected final Context m32711d() {
        return this.f29811b;
    }

    /* JADX INFO: renamed from: e */
    public abstract Object mo32698e();

    /* JADX INFO: renamed from: f */
    public final void m32712f(InterfaceC6704a interfaceC6704a) {
        AbstractC6232n.m31003e(interfaceC6704a, "listener");
        synchronized (this.f29812c) {
            try {
                if (this.f29813d.remove(interfaceC6704a) && this.f29813d.isEmpty()) {
                    mo32706i();
                }
                C2267A c2267a = C2267A.f9604a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m32713g(Object obj) {
        synchronized (this.f29812c) {
            Object obj2 = this.f29814e;
            if (obj2 == null || !AbstractC6232n.m30999a(obj2, obj)) {
                this.f29814e = obj;
                final List listK0 = AbstractC2370p.m11089k0(this.f29813d);
                this.f29810a.mo34562b().execute(new Runnable() { // from class: p2.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC6855h.m32709b(listK0, this);
                    }
                });
                C2267A c2267a = C2267A.f9604a;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo32705h();

    /* JADX INFO: renamed from: i */
    public abstract void mo32706i();
}
