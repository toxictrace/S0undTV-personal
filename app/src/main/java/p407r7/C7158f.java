package p407r7;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import p160R6.C2267A;
import p205W6.InterfaceC2721i;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p352l7.AbstractC6584d;
import p398q7.AbstractC6982E0;
import p398q7.C7002O0;
import p398q7.C7040f0;
import p398q7.InterfaceC7020Y;
import p398q7.InterfaceC7046h0;
import p398q7.InterfaceC7058n;

/* JADX INFO: renamed from: r7.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7158f extends AbstractC7159g implements InterfaceC7020Y {

    /* JADX INFO: renamed from: p */
    private final Handler f31181p;

    /* JADX INFO: renamed from: q */
    private final String f31182q;

    /* JADX INFO: renamed from: r */
    private final boolean f31183r;

    /* JADX INFO: renamed from: s */
    private final C7158f f31184s;

    private C7158f(Handler handler, String str, boolean z8) {
        super(null);
        this.f31181p = handler;
        this.f31182q = str;
        this.f31183r = z8;
        this.f31184s = z8 ? this : new C7158f(handler, str, true);
    }

    /* JADX INFO: renamed from: o1 */
    private final void m33784o1(InterfaceC2721i interfaceC2721i, Runnable runnable) {
        AbstractC6982E0.m33069c(interfaceC2721i, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        C7040f0.m33278b().mo21992d1(interfaceC2721i, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q1 */
    public static final void m33785q1(C7158f c7158f, Runnable runnable) {
        c7158f.f31181p.removeCallbacks(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r1 */
    public static final void m33786r1(InterfaceC7058n interfaceC7058n, C7158f c7158f) {
        interfaceC7058n.mo33332l(c7158f, C2267A.f9604a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s1 */
    public static final C2267A m33787s1(C7158f c7158f, Runnable runnable, Throwable th) {
        c7158f.f31181p.removeCallbacks(runnable);
        return C2267A.f9604a;
    }

    @Override // p398q7.InterfaceC7020Y
    /* JADX INFO: renamed from: O */
    public void mo33228O(long j8, final InterfaceC7058n interfaceC7058n) {
        final Runnable runnable = new Runnable() { // from class: r7.c
            @Override // java.lang.Runnable
            public final void run() {
                C7158f.m33786r1(interfaceC7058n, this);
            }
        };
        if (this.f31181p.postDelayed(runnable, AbstractC6584d.m32091e(j8, 4611686018427387903L))) {
            interfaceC7058n.mo33333n(new InterfaceC6123l() { // from class: r7.d
                @Override // p295f7.InterfaceC6123l
                /* JADX INFO: renamed from: a */
                public final Object mo103a(Object obj) {
                    return C7158f.m33787s1(this.f31177n, runnable, (Throwable) obj);
                }
            });
        } else {
            m33784o1(interfaceC7058n.getContext(), runnable);
        }
    }

    @Override // p398q7.InterfaceC7020Y
    /* JADX INFO: renamed from: Z */
    public InterfaceC7046h0 mo33214Z(long j8, final Runnable runnable, InterfaceC2721i interfaceC2721i) {
        if (this.f31181p.postDelayed(runnable, AbstractC6584d.m32091e(j8, 4611686018427387903L))) {
            return new InterfaceC7046h0() { // from class: r7.e
                @Override // p398q7.InterfaceC7046h0
                /* JADX INFO: renamed from: j */
                public final void mo13619j() {
                    C7158f.m33785q1(this.f31179n, runnable);
                }
            };
        }
        m33784o1(interfaceC2721i, runnable);
        return C7002O0.f30696n;
    }

    @Override // p398q7.AbstractC6993K
    /* JADX INFO: renamed from: d1 */
    public void mo21992d1(InterfaceC2721i interfaceC2721i, Runnable runnable) {
        if (this.f31181p.post(runnable)) {
            return;
        }
        m33784o1(interfaceC2721i, runnable);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C7158f)) {
            return false;
        }
        C7158f c7158f = (C7158f) obj;
        return c7158f.f31181p == this.f31181p && c7158f.f31183r == this.f31183r;
    }

    @Override // p398q7.AbstractC6993K
    /* JADX INFO: renamed from: f1 */
    public boolean mo21993f1(InterfaceC2721i interfaceC2721i) {
        return (this.f31183r && AbstractC6232n.m30999a(Looper.myLooper(), this.f31181p.getLooper())) ? false : true;
    }

    public int hashCode() {
        return System.identityHashCode(this.f31181p) ^ (this.f31183r ? 1231 : 1237);
    }

    @Override // p398q7.AbstractC6996L0
    /* JADX INFO: renamed from: p1, reason: merged with bridge method [inline-methods] */
    public C7158f mo33189j1() {
        return this.f31184s;
    }

    @Override // p398q7.AbstractC6993K
    public String toString() {
        String strM33190k1 = m33190k1();
        if (strM33190k1 != null) {
            return strM33190k1;
        }
        String string = this.f31182q;
        if (string == null) {
            string = this.f31181p.toString();
        }
        if (!this.f31183r) {
            return string;
        }
        return string + ".immediate";
    }

    public /* synthetic */ C7158f(Handler handler, String str, int i8, AbstractC6226h abstractC6226h) {
        this(handler, (i8 & 2) != 0 ? null : str);
    }

    public C7158f(Handler handler, String str) {
        this(handler, str, false);
    }
}
