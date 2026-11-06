package p443v7;

import androidx.concurrent.futures.AbstractC3437b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: v7.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7632c {

    /* JADX INFO: renamed from: a */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f32869a = AtomicReferenceFieldUpdater.newUpdater(AbstractC7632c.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f32870b = AtomicReferenceFieldUpdater.newUpdater(AbstractC7632c.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public AbstractC7632c(AbstractC7632c abstractC7632c) {
        this._prev$volatile = abstractC7632c;
    }

    /* JADX INFO: renamed from: d */
    private final AbstractC7632c m35230d() {
        AbstractC7632c abstractC7632cM35237h = m35237h();
        while (abstractC7632cM35237h != null && abstractC7632cM35237h.mo35175k()) {
            abstractC7632cM35237h = (AbstractC7632c) f32870b.get(abstractC7632cM35237h);
        }
        return abstractC7632cM35237h;
    }

    /* JADX INFO: renamed from: e */
    private final AbstractC7632c m35231e() {
        AbstractC7632c abstractC7632cM35236f;
        AbstractC7632c abstractC7632cM35236f2 = m35236f();
        AbstractC6232n.m31000b(abstractC7632cM35236f2);
        while (abstractC7632cM35236f2.mo35175k() && (abstractC7632cM35236f = abstractC7632cM35236f2.m35236f()) != null) {
            abstractC7632cM35236f2 = abstractC7632cM35236f;
        }
        return abstractC7632cM35236f2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public final Object m35232g() {
        return f32869a.get(this);
    }

    /* JADX INFO: renamed from: c */
    public final void m35235c() {
        f32870b.set(this, null);
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC7632c m35236f() {
        Object objM35232g = m35232g();
        if (objM35232g == AbstractC7631b.f32868a) {
            return null;
        }
        return (AbstractC7632c) objM35232g;
    }

    /* JADX INFO: renamed from: h */
    public final AbstractC7632c m35237h() {
        return (AbstractC7632c) f32870b.get(this);
    }

    /* JADX INFO: renamed from: k */
    public abstract boolean mo35175k();

    /* JADX INFO: renamed from: l */
    public final boolean m35238l() {
        return m35236f() == null;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m35239m() {
        return AbstractC3437b.m15612a(f32869a, this, null, AbstractC7631b.f32868a);
    }

    /* JADX INFO: renamed from: n */
    public final void m35240n() {
        Object obj;
        if (m35238l()) {
            return;
        }
        while (true) {
            AbstractC7632c abstractC7632cM35230d = m35230d();
            AbstractC7632c abstractC7632cM35231e = m35231e();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f32870b;
            do {
                obj = atomicReferenceFieldUpdater.get(abstractC7632cM35231e);
            } while (!AbstractC3437b.m15612a(atomicReferenceFieldUpdater, abstractC7632cM35231e, obj, ((AbstractC7632c) obj) == null ? null : abstractC7632cM35230d));
            if (abstractC7632cM35230d != null) {
                f32869a.set(abstractC7632cM35230d, abstractC7632cM35231e);
            }
            if (!abstractC7632cM35231e.mo35175k() || abstractC7632cM35231e.m35238l()) {
                if (abstractC7632cM35230d == null || !abstractC7632cM35230d.mo35175k()) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final boolean m35241o(AbstractC7632c abstractC7632c) {
        return AbstractC3437b.m15612a(f32869a, this, null, abstractC7632c);
    }
}
