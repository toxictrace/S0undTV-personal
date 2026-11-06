package p443v7;

import androidx.concurrent.futures.AbstractC3437b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: v7.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C7646q {

    /* JADX INFO: renamed from: a */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f32894a = AtomicReferenceFieldUpdater.newUpdater(C7646q.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile;

    public C7646q(boolean z8) {
        this._cur$volatile = new C7647r(8, z8);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m35291a(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f32894a;
        while (true) {
            C7647r c7647r = (C7647r) atomicReferenceFieldUpdater.get(this);
            int iM35303a = c7647r.m35303a(obj);
            if (iM35303a == 0) {
                return true;
            }
            if (iM35303a == 1) {
                AbstractC3437b.m15612a(f32894a, this, c7647r, c7647r.m35307l());
            } else if (iM35303a == 2) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m35292b() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f32894a;
        while (true) {
            C7647r c7647r = (C7647r) atomicReferenceFieldUpdater.get(this);
            if (c7647r.m35304d()) {
                return;
            } else {
                AbstractC3437b.m15612a(f32894a, this, c7647r, c7647r.m35307l());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m35293c() {
        return ((C7647r) f32894a.get(this)).m35305g();
    }

    /* JADX INFO: renamed from: e */
    public final Object m35294e() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f32894a;
        while (true) {
            C7647r c7647r = (C7647r) atomicReferenceFieldUpdater.get(this);
            Object objM35308m = c7647r.m35308m();
            if (objM35308m != C7647r.f32898h) {
                return objM35308m;
            }
            AbstractC3437b.m15612a(f32894a, this, c7647r, c7647r.m35307l());
        }
    }
}
