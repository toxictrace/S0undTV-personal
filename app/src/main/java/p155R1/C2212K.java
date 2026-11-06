package p155R1;

import p205W6.InterfaceC2718f;
import p205W6.InterfaceC2721i;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: R1.K */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2212K implements InterfaceC2721i.b {

    /* JADX INFO: renamed from: o */
    public static final a f9335o = new a(null);

    /* JADX INFO: renamed from: n */
    private final InterfaceC2718f f9336n;

    /* JADX INFO: renamed from: R1.K$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements InterfaceC2721i.c {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    public C2212K(InterfaceC2718f interfaceC2718f) {
        AbstractC6232n.m31003e(interfaceC2718f, "transactionDispatcher");
        this.f9336n = interfaceC2718f;
    }

    @Override // p205W6.InterfaceC2721i
    /* JADX INFO: renamed from: W0 */
    public InterfaceC2721i mo10364W0(InterfaceC2721i interfaceC2721i) {
        return InterfaceC2721i.b.a.m12806d(this, interfaceC2721i);
    }

    @Override // p205W6.InterfaceC2721i
    /* JADX INFO: renamed from: X */
    public Object mo10365X(Object obj, InterfaceC6127p interfaceC6127p) {
        return InterfaceC2721i.b.a.m12803a(this, obj, interfaceC6127p);
    }

    @Override // p205W6.InterfaceC2721i
    /* JADX INFO: renamed from: Y */
    public InterfaceC2721i mo10366Y(InterfaceC2721i.c cVar) {
        return InterfaceC2721i.b.a.m12805c(this, cVar);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC2718f m10419b() {
        return this.f9336n;
    }

    @Override // p205W6.InterfaceC2721i.b, p205W6.InterfaceC2721i
    /* JADX INFO: renamed from: c */
    public InterfaceC2721i.b mo10367c(InterfaceC2721i.c cVar) {
        return InterfaceC2721i.b.a.m12804b(this, cVar);
    }

    @Override // p205W6.InterfaceC2721i.b
    public InterfaceC2721i.c getKey() {
        return f9335o;
    }
}
