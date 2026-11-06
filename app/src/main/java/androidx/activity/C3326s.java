package androidx.activity;

import android.os.Build;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.AbstractC3816m;
import androidx.lifecycle.InterfaceC3818o;
import androidx.lifecycle.InterfaceC3820q;
import java.util.Iterator;
import java.util.ListIterator;
import p126O.InterfaceC1763a;
import p160R6.C2267A;
import p169S6.C2363i;
import p295f7.InterfaceC6112a;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6230l;
import p305g7.AbstractC6232n;
import p305g7.AbstractC6233o;

/* JADX INFO: renamed from: androidx.activity.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3326s {

    /* JADX INFO: renamed from: a */
    private final Runnable f13410a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1763a f13411b;

    /* JADX INFO: renamed from: c */
    private final C2363i f13412c;

    /* JADX INFO: renamed from: d */
    private AbstractC3324q f13413d;

    /* JADX INFO: renamed from: e */
    private OnBackInvokedCallback f13414e;

    /* JADX INFO: renamed from: f */
    private OnBackInvokedDispatcher f13415f;

    /* JADX INFO: renamed from: g */
    private boolean f13416g;

    /* JADX INFO: renamed from: h */
    private boolean f13417h;

    /* JADX INFO: renamed from: androidx.activity.s$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6233o implements InterfaceC6123l {
        a() {
            super(1);
        }

        @Override // p295f7.InterfaceC6123l
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ Object mo103a(Object obj) {
            m14852b((C3309b) obj);
            return C2267A.f9604a;
        }

        /* JADX INFO: renamed from: b */
        public final void m14852b(C3309b c3309b) {
            AbstractC6232n.m31003e(c3309b, "backEvent");
            C3326s.this.m14845m(c3309b);
        }
    }

    /* JADX INFO: renamed from: androidx.activity.s$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC6233o implements InterfaceC6123l {
        b() {
            super(1);
        }

        @Override // p295f7.InterfaceC6123l
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ Object mo103a(Object obj) {
            m14853b((C3309b) obj);
            return C2267A.f9604a;
        }

        /* JADX INFO: renamed from: b */
        public final void m14853b(C3309b c3309b) {
            AbstractC6232n.m31003e(c3309b, "backEvent");
            C3326s.this.m14844l(c3309b);
        }
    }

    /* JADX INFO: renamed from: androidx.activity.s$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c extends AbstractC6233o implements InterfaceC6112a {
        c() {
            super(0);
        }

        /* JADX INFO: renamed from: b */
        public final void m14854b() {
            C3326s.this.m14850k();
        }

        @Override // p295f7.InterfaceC6112a
        /* JADX INFO: renamed from: c */
        public /* bridge */ /* synthetic */ Object mo1354c() {
            m14854b();
            return C2267A.f9604a;
        }
    }

    /* JADX INFO: renamed from: androidx.activity.s$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class d extends AbstractC6233o implements InterfaceC6112a {
        d() {
            super(0);
        }

        /* JADX INFO: renamed from: b */
        public final void m14855b() {
            C3326s.this.m14843j();
        }

        @Override // p295f7.InterfaceC6112a
        /* JADX INFO: renamed from: c */
        public /* bridge */ /* synthetic */ Object mo1354c() {
            m14855b();
            return C2267A.f9604a;
        }
    }

    /* JADX INFO: renamed from: androidx.activity.s$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class e extends AbstractC6233o implements InterfaceC6112a {
        e() {
            super(0);
        }

        /* JADX INFO: renamed from: b */
        public final void m14856b() {
            C3326s.this.m14850k();
        }

        @Override // p295f7.InterfaceC6112a
        /* JADX INFO: renamed from: c */
        public /* bridge */ /* synthetic */ Object mo1354c() {
            m14856b();
            return C2267A.f9604a;
        }
    }

    /* JADX INFO: renamed from: androidx.activity.s$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class f {

        /* JADX INFO: renamed from: a */
        public static final f f13423a = new f();

        private f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m14858c(InterfaceC6112a interfaceC6112a) {
            AbstractC6232n.m31003e(interfaceC6112a, "$onBackInvoked");
            interfaceC6112a.mo1354c();
        }

        /* JADX INFO: renamed from: b */
        public final OnBackInvokedCallback m14859b(final InterfaceC6112a interfaceC6112a) {
            AbstractC6232n.m31003e(interfaceC6112a, "onBackInvoked");
            return new OnBackInvokedCallback() { // from class: androidx.activity.t
                public final void onBackInvoked() {
                    C3326s.f.m14858c(interfaceC6112a);
                }
            };
        }

        /* JADX INFO: renamed from: d */
        public final void m14860d(Object obj, int i8, Object obj2) {
            AbstractC6232n.m31003e(obj, "dispatcher");
            AbstractC6232n.m31003e(obj2, "callback");
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i8, (OnBackInvokedCallback) obj2);
        }

        /* JADX INFO: renamed from: e */
        public final void m14861e(Object obj, Object obj2) {
            AbstractC6232n.m31003e(obj, "dispatcher");
            AbstractC6232n.m31003e(obj2, "callback");
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    /* JADX INFO: renamed from: androidx.activity.s$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class g {

        /* JADX INFO: renamed from: a */
        public static final g f13424a = new g();

        /* JADX INFO: renamed from: androidx.activity.s$g$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class a implements OnBackAnimationCallback {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ InterfaceC6123l f13425a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ InterfaceC6123l f13426b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ InterfaceC6112a f13427c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ InterfaceC6112a f13428d;

            a(InterfaceC6123l interfaceC6123l, InterfaceC6123l interfaceC6123l2, InterfaceC6112a interfaceC6112a, InterfaceC6112a interfaceC6112a2) {
                this.f13425a = interfaceC6123l;
                this.f13426b = interfaceC6123l2;
                this.f13427c = interfaceC6112a;
                this.f13428d = interfaceC6112a2;
            }

            public void onBackCancelled() {
                this.f13428d.mo1354c();
            }

            public void onBackInvoked() {
                this.f13427c.mo1354c();
            }

            public void onBackProgressed(BackEvent backEvent) {
                AbstractC6232n.m31003e(backEvent, "backEvent");
                this.f13426b.mo103a(new C3309b(backEvent));
            }

            public void onBackStarted(BackEvent backEvent) {
                AbstractC6232n.m31003e(backEvent, "backEvent");
                this.f13425a.mo103a(new C3309b(backEvent));
            }
        }

        private g() {
        }

        /* JADX INFO: renamed from: a */
        public final OnBackInvokedCallback m14862a(InterfaceC6123l interfaceC6123l, InterfaceC6123l interfaceC6123l2, InterfaceC6112a interfaceC6112a, InterfaceC6112a interfaceC6112a2) {
            AbstractC6232n.m31003e(interfaceC6123l, "onBackStarted");
            AbstractC6232n.m31003e(interfaceC6123l2, "onBackProgressed");
            AbstractC6232n.m31003e(interfaceC6112a, "onBackInvoked");
            AbstractC6232n.m31003e(interfaceC6112a2, "onBackCancelled");
            return new a(interfaceC6123l, interfaceC6123l2, interfaceC6112a, interfaceC6112a2);
        }
    }

    /* JADX INFO: renamed from: androidx.activity.s$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class h implements InterfaceC3818o, InterfaceC3310c {

        /* JADX INFO: renamed from: n */
        private final AbstractC3816m f13429n;

        /* JADX INFO: renamed from: o */
        private final AbstractC3324q f13430o;

        /* JADX INFO: renamed from: p */
        private InterfaceC3310c f13431p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ C3326s f13432q;

        public h(C3326s c3326s, AbstractC3816m abstractC3816m, AbstractC3324q abstractC3324q) {
            AbstractC6232n.m31003e(abstractC3816m, "lifecycle");
            AbstractC6232n.m31003e(abstractC3324q, "onBackPressedCallback");
            this.f13432q = c3326s;
            this.f13429n = abstractC3816m;
            this.f13430o = abstractC3324q;
            abstractC3816m.mo19017a(this);
        }

        @Override // androidx.lifecycle.InterfaceC3818o
        /* JADX INFO: renamed from: c */
        public void mo13172c(InterfaceC3820q interfaceC3820q, AbstractC3816m.a aVar) {
            AbstractC6232n.m31003e(interfaceC3820q, "source");
            AbstractC6232n.m31003e(aVar, "event");
            if (aVar == AbstractC3816m.a.ON_START) {
                this.f13431p = this.f13432q.m14849i(this.f13430o);
                return;
            }
            if (aVar != AbstractC3816m.a.ON_STOP) {
                if (aVar == AbstractC3816m.a.ON_DESTROY) {
                    cancel();
                }
            } else {
                InterfaceC3310c interfaceC3310c = this.f13431p;
                if (interfaceC3310c != null) {
                    interfaceC3310c.cancel();
                }
            }
        }

        @Override // androidx.activity.InterfaceC3310c
        public void cancel() {
            this.f13429n.mo19019c(this);
            this.f13430o.m14832i(this);
            InterfaceC3310c interfaceC3310c = this.f13431p;
            if (interfaceC3310c != null) {
                interfaceC3310c.cancel();
            }
            this.f13431p = null;
        }
    }

    /* JADX INFO: renamed from: androidx.activity.s$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class i implements InterfaceC3310c {

        /* JADX INFO: renamed from: n */
        private final AbstractC3324q f13433n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ C3326s f13434o;

        public i(C3326s c3326s, AbstractC3324q abstractC3324q) {
            AbstractC6232n.m31003e(abstractC3324q, "onBackPressedCallback");
            this.f13434o = c3326s;
            this.f13433n = abstractC3324q;
        }

        @Override // androidx.activity.InterfaceC3310c
        public void cancel() {
            this.f13434o.f13412c.remove(this.f13433n);
            if (AbstractC6232n.m30999a(this.f13434o.f13413d, this.f13433n)) {
                this.f13433n.m14826c();
                this.f13434o.f13413d = null;
            }
            this.f13433n.m14832i(this);
            InterfaceC6112a interfaceC6112aM14825b = this.f13433n.m14825b();
            if (interfaceC6112aM14825b != null) {
                interfaceC6112aM14825b.mo1354c();
            }
            this.f13433n.m14834k(null);
        }
    }

    /* JADX INFO: renamed from: androidx.activity.s$j */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    /* synthetic */ class j extends AbstractC6230l implements InterfaceC6112a {
        j(Object obj) {
            super(0, obj, C3326s.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        @Override // p295f7.InterfaceC6112a
        /* JADX INFO: renamed from: c */
        public /* bridge */ /* synthetic */ Object mo1354c() {
            m14863n();
            return C2267A.f9604a;
        }

        /* JADX INFO: renamed from: n */
        public final void m14863n() {
            ((C3326s) this.f27864o).m14847p();
        }
    }

    /* JADX INFO: renamed from: androidx.activity.s$k */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    /* synthetic */ class k extends AbstractC6230l implements InterfaceC6112a {
        k(Object obj) {
            super(0, obj, C3326s.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        @Override // p295f7.InterfaceC6112a
        /* JADX INFO: renamed from: c */
        public /* bridge */ /* synthetic */ Object mo1354c() {
            m14864n();
            return C2267A.f9604a;
        }

        /* JADX INFO: renamed from: n */
        public final void m14864n() {
            ((C3326s) this.f27864o).m14847p();
        }
    }

    public C3326s(Runnable runnable, InterfaceC1763a interfaceC1763a) {
        this.f13410a = runnable;
        this.f13411b = interfaceC1763a;
        this.f13412c = new C2363i();
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 33) {
            this.f13414e = i8 >= 34 ? g.f13424a.m14862a(new a(), new b(), new c(), new d()) : f.f13423a.m14859b(new e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final void m14843j() {
        Object objPrevious;
        C2363i c2363i = this.f13412c;
        ListIterator<E> listIterator = c2363i.listIterator(c2363i.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!((AbstractC3324q) objPrevious).m14830g());
        AbstractC3324q abstractC3324q = (AbstractC3324q) objPrevious;
        this.f13413d = null;
        if (abstractC3324q != null) {
            abstractC3324q.m14826c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final void m14844l(C3309b c3309b) {
        Object objPrevious;
        C2363i c2363i = this.f13412c;
        ListIterator<E> listIterator = c2363i.listIterator(c2363i.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!((AbstractC3324q) objPrevious).m14830g());
        AbstractC3324q abstractC3324q = (AbstractC3324q) objPrevious;
        if (abstractC3324q != null) {
            abstractC3324q.m14828e(c3309b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public final void m14845m(C3309b c3309b) {
        Object objPrevious;
        C2363i c2363i = this.f13412c;
        ListIterator<E> listIterator = c2363i.listIterator(c2363i.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!((AbstractC3324q) objPrevious).m14830g());
        AbstractC3324q abstractC3324q = (AbstractC3324q) objPrevious;
        this.f13413d = abstractC3324q;
        if (abstractC3324q != null) {
            abstractC3324q.m14829f(c3309b);
        }
    }

    /* JADX INFO: renamed from: o */
    private final void m14846o(boolean z8) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f13415f;
        OnBackInvokedCallback onBackInvokedCallback = this.f13414e;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        if (z8 && !this.f13416g) {
            f.f13423a.m14860d(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f13416g = true;
        } else {
            if (z8 || !this.f13416g) {
                return;
            }
            f.f13423a.m14861e(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f13416g = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public final void m14847p() {
        boolean z8 = this.f13417h;
        C2363i c2363i = this.f13412c;
        boolean z9 = false;
        if (!AbstractC3325r.m14835a(c2363i) || !c2363i.isEmpty()) {
            Iterator<E> it = c2363i.iterator();
            while (it.hasNext()) {
                if (((AbstractC3324q) it.next()).m14830g()) {
                    z9 = true;
                    break;
                }
            }
        }
        this.f13417h = z9;
        if (z9 != z8) {
            InterfaceC1763a interfaceC1763a = this.f13411b;
            if (interfaceC1763a != null) {
                interfaceC1763a.accept(Boolean.valueOf(z9));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                m14846o(z9);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m14848h(InterfaceC3820q interfaceC3820q, AbstractC3324q abstractC3324q) {
        AbstractC6232n.m31003e(interfaceC3820q, "owner");
        AbstractC6232n.m31003e(abstractC3324q, "onBackPressedCallback");
        AbstractC3816m abstractC3816mMo14807s = interfaceC3820q.mo14807s();
        if (abstractC3816mMo14807s.mo19018b() == AbstractC3816m.b.DESTROYED) {
            return;
        }
        abstractC3324q.m14824a(new h(this, abstractC3816mMo14807s, abstractC3324q));
        m14847p();
        abstractC3324q.m14834k(new j(this));
    }

    /* JADX INFO: renamed from: i */
    public final InterfaceC3310c m14849i(AbstractC3324q abstractC3324q) {
        AbstractC6232n.m31003e(abstractC3324q, "onBackPressedCallback");
        this.f13412c.add(abstractC3324q);
        i iVar = new i(this, abstractC3324q);
        abstractC3324q.m14824a(iVar);
        m14847p();
        abstractC3324q.m14834k(new k(this));
        return iVar;
    }

    /* JADX INFO: renamed from: k */
    public final void m14850k() {
        Object objPrevious;
        C2363i c2363i = this.f13412c;
        ListIterator<E> listIterator = c2363i.listIterator(c2363i.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!((AbstractC3324q) objPrevious).m14830g());
        AbstractC3324q abstractC3324q = (AbstractC3324q) objPrevious;
        this.f13413d = null;
        if (abstractC3324q != null) {
            abstractC3324q.mo14827d();
            return;
        }
        Runnable runnable = this.f13410a;
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m14851n(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        AbstractC6232n.m31003e(onBackInvokedDispatcher, "invoker");
        this.f13415f = onBackInvokedDispatcher;
        m14846o(this.f13417h);
    }

    public C3326s(Runnable runnable) {
        this(runnable, null);
    }
}
