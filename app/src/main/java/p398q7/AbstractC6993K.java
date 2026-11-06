package p398q7;

import p205W6.AbstractC2713a;
import p205W6.AbstractC2714b;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2718f;
import p205W6.InterfaceC2721i;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p443v7.AbstractC7639j;
import p443v7.AbstractC7642m;
import p443v7.C7638i;
import p443v7.C7641l;

/* JADX INFO: renamed from: q7.K */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6993K extends AbstractC2713a implements InterfaceC2718f {

    /* JADX INFO: renamed from: o */
    public static final a f30689o = new a(null);

    /* JADX INFO: renamed from: q7.K$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends AbstractC2714b {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static final AbstractC6993K m33187d(InterfaceC2721i.b bVar) {
            if (bVar instanceof AbstractC6993K) {
                return (AbstractC6993K) bVar;
            }
            return null;
        }

        private a() {
            super(InterfaceC2718f.f11419a, new InterfaceC6123l() { // from class: q7.J
                @Override // p295f7.InterfaceC6123l
                /* JADX INFO: renamed from: a */
                public final Object mo103a(Object obj) {
                    return AbstractC6993K.a.m33187d((InterfaceC2721i.b) obj);
                }
            });
        }
    }

    public AbstractC6993K() {
        super(InterfaceC2718f.f11419a);
    }

    /* JADX INFO: renamed from: i1 */
    public static /* synthetic */ AbstractC6993K m33182i1(AbstractC6993K abstractC6993K, int i8, String str, int i9, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: limitedParallelism");
        }
        if ((i9 & 2) != 0) {
            str = null;
        }
        return abstractC6993K.mo33185h1(i8, str);
    }

    @Override // p205W6.AbstractC2713a, p205W6.InterfaceC2721i
    /* JADX INFO: renamed from: Y */
    public InterfaceC2721i mo10366Y(InterfaceC2721i.c cVar) {
        return InterfaceC2718f.a.m12798b(this, cVar);
    }

    @Override // p205W6.AbstractC2713a, p205W6.InterfaceC2721i.b, p205W6.InterfaceC2721i
    /* JADX INFO: renamed from: c */
    public InterfaceC2721i.b mo10367c(InterfaceC2721i.c cVar) {
        return InterfaceC2718f.a.m12797a(this, cVar);
    }

    @Override // p205W6.InterfaceC2718f
    /* JADX INFO: renamed from: d0 */
    public final InterfaceC2717e mo12795d0(InterfaceC2717e interfaceC2717e) {
        return new C7638i(this, interfaceC2717e);
    }

    /* JADX INFO: renamed from: d1 */
    public abstract void mo21992d1(InterfaceC2721i interfaceC2721i, Runnable runnable);

    /* JADX INFO: renamed from: e1 */
    public void mo33183e1(InterfaceC2721i interfaceC2721i, Runnable runnable) {
        AbstractC7639j.m35258c(this, interfaceC2721i, runnable);
    }

    /* JADX INFO: renamed from: f1 */
    public boolean mo21993f1(InterfaceC2721i interfaceC2721i) {
        return true;
    }

    /* JADX INFO: renamed from: g1 */
    public /* synthetic */ AbstractC6993K m33184g1(int i8) {
        return mo33185h1(i8, null);
    }

    /* JADX INFO: renamed from: h1 */
    public AbstractC6993K mo33185h1(int i8, String str) {
        AbstractC7642m.m35271a(i8);
        return new C7641l(this, i8, str);
    }

    @Override // p205W6.InterfaceC2718f
    /* JADX INFO: renamed from: k0 */
    public final void mo12796k0(InterfaceC2717e interfaceC2717e) {
        AbstractC6232n.m31001c(interfaceC2717e, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        ((C7638i) interfaceC2717e).m35254v();
    }

    public String toString() {
        return AbstractC7010T.m33204a(this) + '@' + AbstractC7010T.m33205b(this);
    }
}
