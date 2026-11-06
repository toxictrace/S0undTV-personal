package p443v7;

import androidx.concurrent.futures.AbstractC3437b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p305g7.AbstractC6232n;
import p305g7.AbstractC6236r;
import p398q7.AbstractC7010T;

/* JADX INFO: renamed from: v7.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C7645p {

    /* JADX INFO: renamed from: n */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f32891n = AtomicReferenceFieldUpdater.newUpdater(C7645p.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: o */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f32892o = AtomicReferenceFieldUpdater.newUpdater(C7645p.class, Object.class, "_prev$volatile");

    /* JADX INFO: renamed from: p */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f32893p = AtomicReferenceFieldUpdater.newUpdater(C7645p.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    /* JADX INFO: renamed from: h */
    private final C7645p m35274h() {
        C7645p c7645p;
        Object obj;
        while (true) {
            C7645p c7645p2 = (C7645p) f32892o.get(this);
            c7645p = c7645p2;
            while (true) {
                C7645p c7645p3 = null;
                while (true) {
                    obj = f32891n.get(c7645p);
                    if (obj == this) {
                        if (c7645p2 != c7645p && !AbstractC3437b.m15612a(f32892o, this, c7645p2, c7645p)) {
                            break;
                        }
                        break;
                    }
                    if (mo35273r()) {
                        return null;
                    }
                    if (!(obj instanceof C7654y)) {
                        AbstractC6232n.m31001c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                        c7645p3 = c7645p;
                        c7645p = (C7645p) obj;
                    } else {
                        if (c7645p3 != null) {
                            break;
                        }
                        c7645p = (C7645p) f32892o.get(c7645p);
                    }
                }
                if (!AbstractC3437b.m15612a(f32891n, c7645p3, c7645p, ((C7654y) obj).f32909a)) {
                    break;
                }
                c7645p = c7645p3;
            }
        }
        return c7645p;
    }

    /* JADX INFO: renamed from: i */
    private final C7645p m35275i(C7645p c7645p) {
        while (c7645p.mo35273r()) {
            c7645p = (C7645p) f32892o.get(c7645p);
        }
        return c7645p;
    }

    /* JADX INFO: renamed from: k */
    private final void m35276k(C7645p c7645p) {
        C7645p c7645p2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f32892o;
        do {
            c7645p2 = (C7645p) atomicReferenceFieldUpdater.get(c7645p);
            if (m35285l() != c7645p) {
                return;
            }
        } while (!AbstractC3437b.m15612a(f32892o, c7645p, c7645p2, this));
        if (mo35273r()) {
            c7645p.m35274h();
        }
    }

    /* JADX INFO: renamed from: u */
    private final C7654y m35280u() {
        C7654y c7654y = (C7654y) f32893p.get(this);
        if (c7654y != null) {
            return c7654y;
        }
        C7654y c7654y2 = new C7654y(this);
        f32893p.set(this, c7654y2);
        return c7654y2;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m35281c(C7645p c7645p, int i8) {
        C7645p c7645pM35287n;
        do {
            c7645pM35287n = m35287n();
            if (c7645pM35287n instanceof C7643n) {
                return (((C7643n) c7645pM35287n).f32890q & i8) == 0 && c7645pM35287n.m35281c(c7645p, i8);
            }
        } while (!c7645pM35287n.m35282d(c7645p, this));
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m35282d(C7645p c7645p, C7645p c7645p2) {
        f32892o.set(c7645p, this);
        f32891n.set(c7645p, c7645p2);
        if (!AbstractC3437b.m15612a(f32891n, this, c7645p2, c7645p)) {
            return false;
        }
        c7645p.m35276k(c7645p2);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m35283e(C7645p c7645p) {
        f32892o.set(c7645p, this);
        f32891n.set(c7645p, this);
        while (m35285l() == this) {
            if (AbstractC3437b.m15612a(f32891n, this, this, c7645p)) {
                c7645p.m35276k(this);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final void m35284g(int i8) {
        m35281c(new C7643n(i8), i8);
    }

    /* JADX INFO: renamed from: l */
    public final Object m35285l() {
        return f32891n.get(this);
    }

    /* JADX INFO: renamed from: m */
    public final C7645p m35286m() {
        C7645p c7645p;
        Object objM35285l = m35285l();
        C7654y c7654y = objM35285l instanceof C7654y ? (C7654y) objM35285l : null;
        if (c7654y != null && (c7645p = c7654y.f32909a) != null) {
            return c7645p;
        }
        AbstractC6232n.m31001c(objM35285l, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (C7645p) objM35285l;
    }

    /* JADX INFO: renamed from: n */
    public final C7645p m35287n() {
        C7645p c7645pM35274h = m35274h();
        return c7645pM35274h == null ? m35275i((C7645p) f32892o.get(this)) : c7645pM35274h;
    }

    /* JADX INFO: renamed from: r */
    public boolean mo35273r() {
        return m35285l() instanceof C7654y;
    }

    /* JADX INFO: renamed from: s */
    public boolean m35288s() {
        return m35289t() == null;
    }

    /* JADX INFO: renamed from: t */
    public final C7645p m35289t() {
        Object objM35285l;
        C7645p c7645p;
        do {
            objM35285l = m35285l();
            if (objM35285l instanceof C7654y) {
                return ((C7654y) objM35285l).f32909a;
            }
            if (objM35285l == this) {
                return (C7645p) objM35285l;
            }
            AbstractC6232n.m31001c(objM35285l, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            c7645p = (C7645p) objM35285l;
        } while (!AbstractC3437b.m15612a(f32891n, this, objM35285l, c7645p.m35280u()));
        c7645p.m35274h();
        return null;
    }

    public String toString() {
        return new AbstractC6236r(this) { // from class: v7.p.a
            @Override // p361m7.InterfaceC6680e
            public Object get() {
                return AbstractC7010T.m33204a(this.f27864o);
            }
        } + '@' + AbstractC7010T.m33205b(this);
    }
}
