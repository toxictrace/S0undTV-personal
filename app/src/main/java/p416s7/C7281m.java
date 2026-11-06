package p416s7;

import java.util.concurrent.atomic.AtomicReferenceArray;
import p205W6.InterfaceC2721i;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6232n;
import p398q7.InterfaceC7041f1;
import p443v7.AbstractC7612B;
import p443v7.AbstractC7653x;

/* JADX INFO: renamed from: s7.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7281m extends AbstractC7612B {

    /* JADX INFO: renamed from: e */
    private final C7273e f31510e;

    /* JADX INFO: renamed from: f */
    private final /* synthetic */ AtomicReferenceArray f31511f;

    public C7281m(long j8, C7281m c7281m, C7273e c7273e, int i8) {
        super(j8, c7281m, i8);
        this.f31510e = c7273e;
        this.f31511f = new AtomicReferenceArray(AbstractC7274f.f31483b * 2);
    }

    /* JADX INFO: renamed from: E */
    private final void m34270E(int i8, Object obj) {
        m34271z().set(i8 * 2, obj);
    }

    /* JADX INFO: renamed from: z */
    private final /* synthetic */ AtomicReferenceArray m34271z() {
        return this.f31511f;
    }

    /* JADX INFO: renamed from: A */
    public final Object m34272A(int i8) {
        return m34271z().get(i8 * 2);
    }

    /* JADX INFO: renamed from: B */
    public final Object m34273B(int i8) {
        return m34271z().get((i8 * 2) + 1);
    }

    /* JADX INFO: renamed from: C */
    public final void m34274C(int i8, boolean z8) {
        if (z8) {
            m34283y().m34203n1((this.f32847c * ((long) AbstractC7274f.f31483b)) + ((long) i8));
        }
        m35177t();
    }

    /* JADX INFO: renamed from: D */
    public final Object m34275D(int i8) {
        Object objM34272A = m34272A(i8);
        m34281w(i8);
        return objM34272A;
    }

    /* JADX INFO: renamed from: F */
    public final void m34276F(int i8, Object obj) {
        m34271z().set((i8 * 2) + 1, obj);
    }

    /* JADX INFO: renamed from: G */
    public final void m34277G(int i8, Object obj) {
        m34270E(i8, obj);
    }

    @Override // p443v7.AbstractC7612B
    /* JADX INFO: renamed from: r */
    public int mo34278r() {
        return AbstractC7274f.f31483b;
    }

    @Override // p443v7.AbstractC7612B
    /* JADX INFO: renamed from: s */
    public void mo34279s(int i8, Throwable th, InterfaceC2721i interfaceC2721i) {
        InterfaceC6123l interfaceC6123l;
        InterfaceC6123l interfaceC6123l2;
        int i9 = AbstractC7274f.f31483b;
        boolean z8 = i8 >= i9;
        if (z8) {
            i8 -= i9;
        }
        Object objM34272A = m34272A(i8);
        while (true) {
            Object objM34273B = m34273B(i8);
            if ((objM34273B instanceof InterfaceC7041f1) || (objM34273B instanceof C7294z)) {
                if (m34280v(i8, objM34273B, z8 ? AbstractC7274f.f31491j : AbstractC7274f.f31492k)) {
                    m34281w(i8);
                    m34274C(i8, !z8);
                    if (!z8 || (interfaceC6123l = m34283y().f31467o) == null) {
                        return;
                    }
                    AbstractC7653x.m35319a(interfaceC6123l, objM34272A, interfaceC2721i);
                    return;
                }
            } else {
                if (objM34273B == AbstractC7274f.f31491j || objM34273B == AbstractC7274f.f31492k) {
                    break;
                }
                if (objM34273B != AbstractC7274f.f31488g && objM34273B != AbstractC7274f.f31487f) {
                    if (objM34273B == AbstractC7274f.f31490i || objM34273B == AbstractC7274f.f31485d || objM34273B == AbstractC7274f.m34248z()) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objM34273B).toString());
                }
            }
        }
        m34281w(i8);
        if (!z8 || (interfaceC6123l2 = m34283y().f31467o) == null) {
            return;
        }
        AbstractC7653x.m35319a(interfaceC6123l2, objM34272A, interfaceC2721i);
    }

    /* JADX INFO: renamed from: v */
    public final boolean m34280v(int i8, Object obj, Object obj2) {
        return AbstractC7280l.m34269a(m34271z(), (i8 * 2) + 1, obj, obj2);
    }

    /* JADX INFO: renamed from: w */
    public final void m34281w(int i8) {
        m34270E(i8, null);
    }

    /* JADX INFO: renamed from: x */
    public final Object m34282x(int i8, Object obj) {
        return m34271z().getAndSet((i8 * 2) + 1, obj);
    }

    /* JADX INFO: renamed from: y */
    public final C7273e m34283y() {
        C7273e c7273e = this.f31510e;
        AbstractC6232n.m31000b(c7273e);
        return c7273e;
    }
}
