package p160R6;

import androidx.concurrent.futures.AbstractC3437b;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p295f7.InterfaceC6112a;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: R6.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C2285q implements InterfaceC2275g, Serializable {

    /* JADX INFO: renamed from: q */
    public static final a f9625q = new a(null);

    /* JADX INFO: renamed from: r */
    private static final AtomicReferenceFieldUpdater f9626r = AtomicReferenceFieldUpdater.newUpdater(C2285q.class, Object.class, "o");

    /* JADX INFO: renamed from: n */
    private volatile InterfaceC6112a f9627n;

    /* JADX INFO: renamed from: o */
    private volatile Object f9628o;

    /* JADX INFO: renamed from: p */
    private final Object f9629p;

    /* JADX INFO: renamed from: R6.q$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    public C2285q(InterfaceC6112a interfaceC6112a) {
        AbstractC6232n.m31003e(interfaceC6112a, "initializer");
        this.f9627n = interfaceC6112a;
        C2292x c2292x = C2292x.f9634a;
        this.f9628o = c2292x;
        this.f9629p = c2292x;
    }

    @Override // p160R6.InterfaceC2275g
    /* JADX INFO: renamed from: a */
    public boolean mo10680a() {
        return this.f9628o != C2292x.f9634a;
    }

    @Override // p160R6.InterfaceC2275g
    public Object getValue() {
        Object obj = this.f9628o;
        C2292x c2292x = C2292x.f9634a;
        if (obj != c2292x) {
            return obj;
        }
        InterfaceC6112a interfaceC6112a = this.f9627n;
        if (interfaceC6112a != null) {
            Object objMo1354c = interfaceC6112a.mo1354c();
            if (AbstractC3437b.m15612a(f9626r, this, c2292x, objMo1354c)) {
                this.f9627n = null;
                return objMo1354c;
            }
        }
        return this.f9628o;
    }

    public String toString() {
        return mo10680a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
