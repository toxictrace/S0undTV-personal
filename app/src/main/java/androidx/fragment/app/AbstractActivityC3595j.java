package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.AbstractActivityC3315h;
import androidx.activity.C3326s;
import androidx.activity.InterfaceC3328u;
import androidx.fragment.app.AbstractActivityC3595j;
import androidx.lifecycle.AbstractC3816m;
import androidx.lifecycle.C3798X;
import androidx.lifecycle.C3823t;
import androidx.lifecycle.InterfaceC3799Y;
import androidx.loader.app.AbstractC3830a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p018C.AbstractC0212a;
import p018C.InterfaceC0222k;
import p018C.InterfaceC0223l;
import p027D.InterfaceC0276d;
import p027D.InterfaceC0277e;
import p126O.InterfaceC1763a;
import p135P.InterfaceC1833B;
import p135P.InterfaceC1934y;
import p209X1.C2786f;
import p209X1.InterfaceC2789i;
import p267d.InterfaceC5852b;
import p277e.AbstractC5950d;
import p277e.InterfaceC5951e;
import p327j0.InterfaceC6407r;

/* JADX INFO: renamed from: androidx.fragment.app.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC3595j extends AbstractActivityC3315h implements AbstractC0212a.c {

    /* JADX INFO: renamed from: K */
    boolean f15749K;

    /* JADX INFO: renamed from: L */
    boolean f15750L;

    /* JADX INFO: renamed from: I */
    final C3597l f15747I = C3597l.m17279b(new a());

    /* JADX INFO: renamed from: J */
    final C3823t f15748J = new C3823t(this);

    /* JADX INFO: renamed from: M */
    boolean f15751M = true;

    /* JADX INFO: renamed from: androidx.fragment.app.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC3599n implements InterfaceC0276d, InterfaceC0277e, InterfaceC0222k, InterfaceC0223l, InterfaceC3799Y, InterfaceC3328u, InterfaceC5951e, InterfaceC2789i, InterfaceC6407r, InterfaceC1934y {
        public a() {
            super(AbstractActivityC3595j.this);
        }

        @Override // androidx.fragment.app.AbstractC3599n
        /* JADX INFO: renamed from: B */
        public void mo17268B() {
            m17269C();
        }

        /* JADX INFO: renamed from: C */
        public void m17269C() {
            AbstractActivityC3595j.this.m14800F();
        }

        @Override // androidx.fragment.app.AbstractC3599n
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public AbstractActivityC3595j mo17273x() {
            return AbstractActivityC3595j.this;
        }

        @Override // p327j0.InterfaceC6407r
        /* JADX INFO: renamed from: a */
        public void mo17271a(AbstractC3602q abstractC3602q, ComponentCallbacksC3594i componentCallbacksC3594i) {
            AbstractActivityC3595j.this.m17266Q(componentCallbacksC3594i);
        }

        @Override // androidx.activity.InterfaceC3328u
        /* JADX INFO: renamed from: b */
        public C3326s mo14802b() {
            return AbstractActivityC3595j.this.mo14802b();
        }

        @Override // p135P.InterfaceC1934y
        /* JADX INFO: renamed from: c */
        public void mo9253c(InterfaceC1833B interfaceC1833B) {
            AbstractActivityC3595j.this.mo9253c(interfaceC1833B);
        }

        @Override // p327j0.AbstractC6400k
        /* JADX INFO: renamed from: e */
        public View mo17129e(int i8) {
            return AbstractActivityC3595j.this.findViewById(i8);
        }

        @Override // p018C.InterfaceC0223l
        /* JADX INFO: renamed from: f */
        public void mo851f(InterfaceC1763a interfaceC1763a) {
            AbstractActivityC3595j.this.mo851f(interfaceC1763a);
        }

        @Override // p027D.InterfaceC0277e
        /* JADX INFO: renamed from: g */
        public void mo1212g(InterfaceC1763a interfaceC1763a) {
            AbstractActivityC3595j.this.mo1212g(interfaceC1763a);
        }

        @Override // p135P.InterfaceC1934y
        /* JADX INFO: renamed from: h */
        public void mo9254h(InterfaceC1833B interfaceC1833B) {
            AbstractActivityC3595j.this.mo9254h(interfaceC1833B);
        }

        @Override // p277e.InterfaceC5951e
        /* JADX INFO: renamed from: i */
        public AbstractC5950d mo14805i() {
            return AbstractActivityC3595j.this.mo14805i();
        }

        @Override // p027D.InterfaceC0277e
        /* JADX INFO: renamed from: j */
        public void mo1213j(InterfaceC1763a interfaceC1763a) {
            AbstractActivityC3595j.this.mo1213j(interfaceC1763a);
        }

        @Override // androidx.lifecycle.InterfaceC3799Y
        /* JADX INFO: renamed from: k */
        public C3798X mo14806k() {
            return AbstractActivityC3595j.this.mo14806k();
        }

        @Override // p027D.InterfaceC0276d
        /* JADX INFO: renamed from: l */
        public void mo1210l(InterfaceC1763a interfaceC1763a) {
            AbstractActivityC3595j.this.mo1210l(interfaceC1763a);
        }

        @Override // p209X1.InterfaceC2789i
        /* JADX INFO: renamed from: m */
        public C2786f mo13197m() {
            return AbstractActivityC3595j.this.mo13197m();
        }

        @Override // p327j0.AbstractC6400k
        /* JADX INFO: renamed from: n */
        public boolean mo17130n() {
            Window window = AbstractActivityC3595j.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // p018C.InterfaceC0222k
        /* JADX INFO: renamed from: o */
        public void mo849o(InterfaceC1763a interfaceC1763a) {
            AbstractActivityC3595j.this.mo849o(interfaceC1763a);
        }

        @Override // p018C.InterfaceC0222k
        /* JADX INFO: renamed from: p */
        public void mo850p(InterfaceC1763a interfaceC1763a) {
            AbstractActivityC3595j.this.mo850p(interfaceC1763a);
        }

        @Override // p018C.InterfaceC0223l
        /* JADX INFO: renamed from: q */
        public void mo852q(InterfaceC1763a interfaceC1763a) {
            AbstractActivityC3595j.this.mo852q(interfaceC1763a);
        }

        @Override // p027D.InterfaceC0276d
        /* JADX INFO: renamed from: r */
        public void mo1211r(InterfaceC1763a interfaceC1763a) {
            AbstractActivityC3595j.this.mo1211r(interfaceC1763a);
        }

        @Override // androidx.lifecycle.InterfaceC3820q
        /* JADX INFO: renamed from: s */
        public AbstractC3816m mo14807s() {
            return AbstractActivityC3595j.this.f15748J;
        }

        @Override // androidx.fragment.app.AbstractC3599n
        /* JADX INFO: renamed from: w */
        public void mo17272w(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            AbstractActivityC3595j.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // androidx.fragment.app.AbstractC3599n
        /* JADX INFO: renamed from: y */
        public LayoutInflater mo17274y() {
            return AbstractActivityC3595j.this.getLayoutInflater().cloneInContext(AbstractActivityC3595j.this);
        }
    }

    public AbstractActivityC3595j() {
        m17261N();
    }

    /* JADX INFO: renamed from: J */
    public static /* synthetic */ Bundle m17259J(AbstractActivityC3595j abstractActivityC3595j) {
        abstractActivityC3595j.m17265O();
        abstractActivityC3595j.f15748J.m19038l(AbstractC3816m.a.ON_STOP);
        return new Bundle();
    }

    /* JADX INFO: renamed from: N */
    private void m17261N() {
        mo13197m().m13186c("android:support:lifecycle", new C2786f.b() { // from class: j0.g
            @Override // p209X1.C2786f.b
            /* JADX INFO: renamed from: a */
            public final Bundle mo13173a() {
                return AbstractActivityC3595j.m17259J(this.f28346a);
            }
        });
        mo1210l(new InterfaceC1763a() { // from class: j0.h
            @Override // p126O.InterfaceC1763a
            public final void accept(Object obj) {
                this.f28347a.f15747I.m17291m();
            }
        });
        m14797B(new InterfaceC1763a() { // from class: j0.i
            @Override // p126O.InterfaceC1763a
            public final void accept(Object obj) {
                this.f28348a.f15747I.m17291m();
            }
        });
        m14796A(new InterfaceC5852b() { // from class: j0.j
            @Override // p267d.InterfaceC5852b
            /* JADX INFO: renamed from: a */
            public final void mo14789a(Context context) {
                this.f28349a.f15747I.m17280a(null);
            }
        });
    }

    /* JADX INFO: renamed from: P */
    private static boolean m17262P(AbstractC3602q abstractC3602q, AbstractC3816m.b bVar) {
        boolean zM17262P = false;
        for (ComponentCallbacksC3594i componentCallbacksC3594i : abstractC3602q.m17423t0()) {
            if (componentCallbacksC3594i != null) {
                if (componentCallbacksC3594i.m17167L() != null) {
                    zM17262P |= m17262P(componentCallbacksC3594i.m17142B(), bVar);
                }
                C3578B c3578b = componentCallbacksC3594i.f15690h0;
                if (c3578b != null && c3578b.mo14807s().mo19018b().m19025f(AbstractC3816m.b.STARTED)) {
                    componentCallbacksC3594i.f15690h0.m17001i(bVar);
                    zM17262P = true;
                }
                if (componentCallbacksC3594i.f15689g0.mo19018b().m19025f(AbstractC3816m.b.STARTED)) {
                    componentCallbacksC3594i.f15689g0.m19039o(bVar);
                    zM17262P = true;
                }
            }
        }
        return zM17262P;
    }

    /* JADX INFO: renamed from: L */
    final View m17263L(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f15747I.m17292n(view, str, context, attributeSet);
    }

    /* JADX INFO: renamed from: M */
    public AbstractC3602q m17264M() {
        return this.f15747I.m17290l();
    }

    /* JADX INFO: renamed from: O */
    void m17265O() {
        while (m17262P(m17264M(), AbstractC3816m.b.CREATED)) {
        }
    }

    /* JADX INFO: renamed from: R */
    protected void m17267R() {
        this.f15748J.m19038l(AbstractC3816m.a.ON_RESUME);
        this.f15747I.m17286h();
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (m779t(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.f15749K);
            printWriter.print(" mResumed=");
            printWriter.print(this.f15750L);
            printWriter.print(" mStopped=");
            printWriter.print(this.f15751M);
            if (getApplication() != null) {
                AbstractC3830a.m19066b(this).mo19067a(str2, fileDescriptor, printWriter, strArr);
            }
            this.f15747I.m17290l().m17389V(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // androidx.activity.AbstractActivityC3315h, android.app.Activity
    protected void onActivityResult(int i8, int i9, Intent intent) {
        this.f15747I.m17291m();
        super.onActivityResult(i8, i9, intent);
    }

    @Override // androidx.activity.AbstractActivityC3315h, p018C.AbstractActivityC0215d, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f15748J.m19038l(AbstractC3816m.a.ON_CREATE);
        this.f15747I.m17283e();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewM17263L = m17263L(view, str, context, attributeSet);
        return viewM17263L == null ? super.onCreateView(view, str, context, attributeSet) : viewM17263L;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f15747I.m17284f();
        this.f15748J.m19038l(AbstractC3816m.a.ON_DESTROY);
    }

    @Override // androidx.activity.AbstractActivityC3315h, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i8, MenuItem menuItem) {
        if (super.onMenuItemSelected(i8, menuItem)) {
            return true;
        }
        if (i8 == 6) {
            return this.f15747I.m17282d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f15750L = false;
        this.f15747I.m17285g();
        this.f15748J.m19038l(AbstractC3816m.a.ON_PAUSE);
    }

    @Override // android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        m17267R();
    }

    @Override // androidx.activity.AbstractActivityC3315h, android.app.Activity
    public void onRequestPermissionsResult(int i8, String[] strArr, int[] iArr) {
        this.f15747I.m17291m();
        super.onRequestPermissionsResult(i8, strArr, iArr);
    }

    @Override // android.app.Activity
    protected void onResume() {
        this.f15747I.m17291m();
        super.onResume();
        this.f15750L = true;
        this.f15747I.m17289k();
    }

    @Override // android.app.Activity
    protected void onStart() {
        this.f15747I.m17291m();
        super.onStart();
        this.f15751M = false;
        if (!this.f15749K) {
            this.f15749K = true;
            this.f15747I.m17281c();
        }
        this.f15747I.m17289k();
        this.f15748J.m19038l(AbstractC3816m.a.ON_START);
        this.f15747I.m17287i();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.f15747I.m17291m();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        this.f15751M = true;
        m17265O();
        this.f15747I.m17288j();
        this.f15748J.m19038l(AbstractC3816m.a.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewM17263L = m17263L(null, str, context, attributeSet);
        return viewM17263L == null ? super.onCreateView(str, context, attributeSet) : viewM17263L;
    }

    /* JADX INFO: renamed from: Q */
    public void m17266Q(ComponentCallbacksC3594i componentCallbacksC3594i) {
    }

    @Override // p018C.AbstractC0212a.c
    /* JADX INFO: renamed from: a */
    public final void mo770a(int i8) {
    }
}
