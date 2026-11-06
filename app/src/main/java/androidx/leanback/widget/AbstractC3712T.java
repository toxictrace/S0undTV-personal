package androidx.leanback.widget;

import android.database.Observable;

/* JADX INFO: renamed from: androidx.leanback.widget.T */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3712T {

    /* JADX INFO: renamed from: a */
    private final a f16805a = new a();

    /* JADX INFO: renamed from: b */
    private boolean f16806b;

    /* JADX INFO: renamed from: c */
    private AbstractC3729e0 f16807c;

    /* JADX INFO: renamed from: androidx.leanback.widget.T$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a extends Observable {
        a() {
        }

        /* JADX INFO: renamed from: a */
        public void m18489a() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((b) ((Observable) this).mObservers.get(size)).mo17812a();
            }
        }

        /* JADX INFO: renamed from: b */
        public void m18490b(int i8, int i9) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((b) ((Observable) this).mObservers.get(size)).mo18363b(i8, i9);
            }
        }

        /* JADX INFO: renamed from: c */
        public void m18491c(int i8, int i9) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((b) ((Observable) this).mObservers.get(size)).mo17813c(i8, i9);
            }
        }

        /* JADX INFO: renamed from: d */
        public void m18492d(int i8, int i9, Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((b) ((Observable) this).mObservers.get(size)).mo18364d(i8, i9, obj);
            }
        }

        /* JADX INFO: renamed from: e */
        public void m18493e(int i8, int i9) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((b) ((Observable) this).mObservers.get(size)).mo17814e(i8, i9);
            }
        }

        /* JADX INFO: renamed from: f */
        public void m18494f(int i8, int i9) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((b) ((Observable) this).mObservers.get(size)).mo17815f(i8, i9);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.T$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class b {
        /* JADX INFO: renamed from: a */
        public abstract void mo17812a();

        /* JADX INFO: renamed from: b */
        public void mo18363b(int i8, int i9) {
            mo17812a();
        }

        /* JADX INFO: renamed from: c */
        public void mo17813c(int i8, int i9) {
            mo17812a();
        }

        /* JADX INFO: renamed from: d */
        public void mo18364d(int i8, int i9, Object obj) {
            mo17812a();
        }

        /* JADX INFO: renamed from: e */
        public void mo17814e(int i8, int i9) {
            mo17812a();
        }

        /* JADX INFO: renamed from: f */
        public void mo17815f(int i8, int i9) {
            mo17812a();
        }
    }

    public AbstractC3712T(AbstractC3729e0 abstractC3729e0) {
        m18487o(abstractC3729e0);
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo5191a(int i8);

    /* JADX INFO: renamed from: b */
    public long m18475b(int i8) {
        return -1L;
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC3727d0 m18476c(Object obj) {
        AbstractC3729e0 abstractC3729e0 = this.f16807c;
        if (abstractC3729e0 != null) {
            return abstractC3729e0.mo17673a(obj);
        }
        throw new IllegalStateException("Presenter selector must not be null");
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC3729e0 m18477d() {
        return this.f16807c;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m18478e() {
        return this.f16806b;
    }

    /* JADX INFO: renamed from: f */
    public boolean mo5193f() {
        return false;
    }

    /* JADX INFO: renamed from: g */
    protected final void m18479g() {
        this.f16805a.m18489a();
    }

    /* JADX INFO: renamed from: h */
    protected final void m18480h(int i8, int i9) {
        this.f16805a.m18490b(i8, i9);
    }

    /* JADX INFO: renamed from: i */
    public final void m18481i(int i8, int i9) {
        this.f16805a.m18491c(i8, i9);
    }

    /* JADX INFO: renamed from: j */
    public final void m18482j(int i8, int i9, Object obj) {
        this.f16805a.m18492d(i8, i9, obj);
    }

    /* JADX INFO: renamed from: k */
    protected final void m18483k(int i8, int i9) {
        this.f16805a.m18493e(i8, i9);
    }

    /* JADX INFO: renamed from: l */
    protected final void m18484l(int i8, int i9) {
        this.f16805a.m18494f(i8, i9);
    }

    /* JADX INFO: renamed from: n */
    public final void m18486n(b bVar) {
        this.f16805a.registerObserver(bVar);
    }

    /* JADX INFO: renamed from: o */
    public final void m18487o(AbstractC3729e0 abstractC3729e0) {
        if (abstractC3729e0 == null) {
            throw new IllegalArgumentException("Presenter selector must not be null");
        }
        AbstractC3729e0 abstractC3729e1 = this.f16807c;
        boolean z8 = false;
        boolean z9 = abstractC3729e1 != null;
        if (z9 && abstractC3729e1 != abstractC3729e0) {
            z8 = true;
        }
        this.f16807c = abstractC3729e0;
        if (z8) {
            m18485m();
        }
        if (z9) {
            m18479g();
        }
    }

    /* JADX INFO: renamed from: p */
    public abstract int mo5194p();

    /* JADX INFO: renamed from: q */
    public final void m18488q(b bVar) {
        this.f16805a.unregisterObserver(bVar);
    }

    public AbstractC3712T(AbstractC3727d0 abstractC3727d0) {
        m18487o(new C3767v0(abstractC3727d0));
    }

    public AbstractC3712T() {
    }

    /* JADX INFO: renamed from: m */
    protected void m18485m() {
    }
}
