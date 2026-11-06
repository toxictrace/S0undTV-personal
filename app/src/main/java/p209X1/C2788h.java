package p209X1;

import android.os.Bundle;
import p160R6.C2267A;
import p218Y1.C2945b;
import p295f7.InterfaceC6112a;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: X1.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2788h {

    /* JADX INFO: renamed from: c */
    public static final a f11725c = new a(null);

    /* JADX INFO: renamed from: a */
    private final C2945b f11726a;

    /* JADX INFO: renamed from: b */
    private final C2786f f11727b;

    /* JADX INFO: renamed from: X1.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final C2267A m13195c(InterfaceC2789i interfaceC2789i) {
            interfaceC2789i.mo14807s().mo19017a(new C2782b(interfaceC2789i));
            return C2267A.f9604a;
        }

        /* JADX INFO: renamed from: b */
        public final C2788h m13196b(final InterfaceC2789i interfaceC2789i) {
            AbstractC6232n.m31003e(interfaceC2789i, "owner");
            return new C2788h(new C2945b(interfaceC2789i, new InterfaceC6112a() { // from class: X1.g
                @Override // p295f7.InterfaceC6112a
                /* JADX INFO: renamed from: c */
                public final Object mo1354c() {
                    return C2788h.a.m13195c(interfaceC2789i);
                }
            }), null);
        }

        private a() {
        }
    }

    public /* synthetic */ C2788h(C2945b c2945b, AbstractC6226h abstractC6226h) {
        this(c2945b);
    }

    /* JADX INFO: renamed from: a */
    public static final C2788h m13189a(InterfaceC2789i interfaceC2789i) {
        return f11725c.m13196b(interfaceC2789i);
    }

    /* JADX INFO: renamed from: b */
    public final C2786f m13190b() {
        return this.f11727b;
    }

    /* JADX INFO: renamed from: c */
    public final void m13191c() {
        this.f11726a.m13679f();
    }

    /* JADX INFO: renamed from: d */
    public final void m13192d(Bundle bundle) {
        this.f11726a.m13680h(bundle);
    }

    /* JADX INFO: renamed from: e */
    public final void m13193e(Bundle bundle) {
        AbstractC6232n.m31003e(bundle, "outBundle");
        this.f11726a.m13681i(bundle);
    }

    private C2788h(C2945b c2945b) {
        this.f11726a = c2945b;
        this.f11727b = new C2786f(c2945b);
    }
}
