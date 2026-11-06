package androidx.fragment.app;

import android.animation.Animator;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.ComponentCallbacksC3594i;
import androidx.lifecycle.AbstractC3787L;
import androidx.lifecycle.AbstractC3802a0;
import androidx.lifecycle.AbstractC3804b0;
import androidx.lifecycle.AbstractC3816m;
import androidx.lifecycle.AbstractC3828y;
import androidx.lifecycle.C3776A;
import androidx.lifecycle.C3791P;
import androidx.lifecycle.C3796V;
import androidx.lifecycle.C3798X;
import androidx.lifecycle.C3823t;
import androidx.lifecycle.InterfaceC3799Y;
import androidx.lifecycle.InterfaceC3814k;
import androidx.lifecycle.InterfaceC3818o;
import androidx.lifecycle.InterfaceC3820q;
import androidx.loader.app.AbstractC3830a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p018C.AbstractC0213b;
import p018C.AbstractC0227p;
import p135P.AbstractC1932x;
import p209X1.AbstractC2793m;
import p209X1.C2786f;
import p209X1.C2788h;
import p209X1.InterfaceC2789i;
import p277e.AbstractC5949c;
import p277e.AbstractC5950d;
import p277e.InterfaceC5948b;
import p277e.InterfaceC5951e;
import p287f.AbstractC6047a;
import p327j0.AbstractC6400k;
import p336k0.C6508c;
import p390q.InterfaceC6935a;
import p445w0.AbstractC7657a;
import p445w0.C7658b;

/* JADX INFO: renamed from: androidx.fragment.app.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class ComponentCallbacksC3594i implements ComponentCallbacks, View.OnCreateContextMenuListener, InterfaceC3820q, InterfaceC3799Y, InterfaceC3814k, InterfaceC2789i {

    /* JADX INFO: renamed from: p0 */
    static final Object f15656p0 = new Object();

    /* JADX INFO: renamed from: A */
    boolean f15657A;

    /* JADX INFO: renamed from: B */
    boolean f15658B;

    /* JADX INFO: renamed from: C */
    boolean f15659C;

    /* JADX INFO: renamed from: D */
    boolean f15660D;

    /* JADX INFO: renamed from: E */
    boolean f15661E;

    /* JADX INFO: renamed from: F */
    int f15662F;

    /* JADX INFO: renamed from: G */
    AbstractC3602q f15663G;

    /* JADX INFO: renamed from: H */
    AbstractC3599n f15664H;

    /* JADX INFO: renamed from: J */
    ComponentCallbacksC3594i f15666J;

    /* JADX INFO: renamed from: K */
    int f15667K;

    /* JADX INFO: renamed from: L */
    int f15668L;

    /* JADX INFO: renamed from: M */
    String f15669M;

    /* JADX INFO: renamed from: N */
    boolean f15670N;

    /* JADX INFO: renamed from: O */
    boolean f15671O;

    /* JADX INFO: renamed from: P */
    boolean f15672P;

    /* JADX INFO: renamed from: Q */
    boolean f15673Q;

    /* JADX INFO: renamed from: R */
    boolean f15674R;

    /* JADX INFO: renamed from: T */
    private boolean f15676T;

    /* JADX INFO: renamed from: U */
    ViewGroup f15677U;

    /* JADX INFO: renamed from: V */
    View f15678V;

    /* JADX INFO: renamed from: W */
    boolean f15679W;

    /* JADX INFO: renamed from: Y */
    j f15681Y;

    /* JADX INFO: renamed from: Z */
    Handler f15682Z;

    /* JADX INFO: renamed from: b0 */
    boolean f15684b0;

    /* JADX INFO: renamed from: c0 */
    LayoutInflater f15685c0;

    /* JADX INFO: renamed from: d0 */
    boolean f15686d0;

    /* JADX INFO: renamed from: e0 */
    public String f15687e0;

    /* JADX INFO: renamed from: g0 */
    C3823t f15689g0;

    /* JADX INFO: renamed from: h0 */
    C3578B f15690h0;

    /* JADX INFO: renamed from: j0 */
    C3796V.c f15692j0;

    /* JADX INFO: renamed from: k0 */
    C2788h f15693k0;

    /* JADX INFO: renamed from: l0 */
    private int f15694l0;

    /* JADX INFO: renamed from: o */
    Bundle f15698o;

    /* JADX INFO: renamed from: p */
    SparseArray f15700p;

    /* JADX INFO: renamed from: q */
    Bundle f15701q;

    /* JADX INFO: renamed from: r */
    Boolean f15702r;

    /* JADX INFO: renamed from: t */
    Bundle f15704t;

    /* JADX INFO: renamed from: u */
    ComponentCallbacksC3594i f15705u;

    /* JADX INFO: renamed from: w */
    int f15707w;

    /* JADX INFO: renamed from: y */
    boolean f15709y;

    /* JADX INFO: renamed from: z */
    boolean f15710z;

    /* JADX INFO: renamed from: n */
    int f15696n = -1;

    /* JADX INFO: renamed from: s */
    String f15703s = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: v */
    String f15706v = null;

    /* JADX INFO: renamed from: x */
    private Boolean f15708x = null;

    /* JADX INFO: renamed from: I */
    AbstractC3602q f15665I = new C3603r();

    /* JADX INFO: renamed from: S */
    boolean f15675S = true;

    /* JADX INFO: renamed from: X */
    boolean f15680X = true;

    /* JADX INFO: renamed from: a0 */
    Runnable f15683a0 = new b();

    /* JADX INFO: renamed from: f0 */
    AbstractC3816m.b f15688f0 = AbstractC3816m.b.RESUMED;

    /* JADX INFO: renamed from: i0 */
    C3776A f15691i0 = new C3776A();

    /* JADX INFO: renamed from: m0 */
    private final AtomicInteger f15695m0 = new AtomicInteger();

    /* JADX INFO: renamed from: n0 */
    private final ArrayList f15697n0 = new ArrayList();

    /* JADX INFO: renamed from: o0 */
    private final m f15699o0 = new c();

    /* JADX INFO: renamed from: androidx.fragment.app.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC5949c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AtomicReference f15711a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractC6047a f15712b;

        a(AtomicReference atomicReference, AbstractC6047a abstractC6047a) {
            this.f15711a = atomicReference;
            this.f15712b = abstractC6047a;
        }

        @Override // p277e.AbstractC5949c
        /* JADX INFO: renamed from: b */
        public void mo17252b(Object obj, AbstractC0213b abstractC0213b) {
            AbstractC5949c abstractC5949c = (AbstractC5949c) this.f15711a.get();
            if (abstractC5949c == null) {
                throw new IllegalStateException("Operation cannot be started before fragment is in created state");
            }
            abstractC5949c.mo17252b(obj, abstractC0213b);
        }

        @Override // p277e.AbstractC5949c
        /* JADX INFO: renamed from: c */
        public void mo17253c() {
            AbstractC5949c abstractC5949c = (AbstractC5949c) this.f15711a.getAndSet(null);
            if (abstractC5949c != null) {
                abstractC5949c.mo17253c();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.i$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentCallbacksC3594i.this.m17196V1();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.i$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c extends m {
        c() {
            super(null);
        }

        @Override // androidx.fragment.app.ComponentCallbacksC3594i.m
        /* JADX INFO: renamed from: a */
        void mo17254a() {
            ComponentCallbacksC3594i.this.f15693k0.m13191c();
            AbstractC3787L.m18935c(ComponentCallbacksC3594i.this);
            Bundle bundle = ComponentCallbacksC3594i.this.f15698o;
            ComponentCallbacksC3594i.this.f15693k0.m13192d(bundle != null ? bundle.getBundle("registryState") : null);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.i$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentCallbacksC3594i.this.m17228p(false);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.i$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class e implements Runnable {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ AbstractC3582F f15717n;

        e(AbstractC3582F abstractC3582F) {
            this.f15717n = abstractC3582F;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f15717n.m17018k();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.i$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class f extends AbstractC6400k {
        f() {
        }

        @Override // p327j0.AbstractC6400k
        /* JADX INFO: renamed from: e */
        public View mo17129e(int i8) {
            View view = ComponentCallbacksC3594i.this.f15678V;
            if (view != null) {
                return view.findViewById(i8);
            }
            throw new IllegalStateException("Fragment " + ComponentCallbacksC3594i.this + " does not have a view");
        }

        @Override // p327j0.AbstractC6400k
        /* JADX INFO: renamed from: n */
        public boolean mo17130n() {
            return ComponentCallbacksC3594i.this.f15678V != null;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.i$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class g implements InterfaceC3818o {
        g() {
        }

        @Override // androidx.lifecycle.InterfaceC3818o
        /* JADX INFO: renamed from: c */
        public void mo13172c(InterfaceC3820q interfaceC3820q, AbstractC3816m.a aVar) {
            View view;
            if (aVar != AbstractC3816m.a.ON_STOP || (view = ComponentCallbacksC3594i.this.f15678V) == null) {
                return;
            }
            k.m17256a(view);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.i$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class h implements InterfaceC6935a {
        h() {
        }

        @Override // p390q.InterfaceC6935a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC5950d apply(Void r8) {
            ComponentCallbacksC3594i componentCallbacksC3594i = ComponentCallbacksC3594i.this;
            Object obj = componentCallbacksC3594i.f15664H;
            return obj instanceof InterfaceC5951e ? ((InterfaceC5951e) obj).mo14805i() : componentCallbacksC3594i.m17147C1().mo14805i();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.i$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class i extends m {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC6935a f15722a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AtomicReference f15723b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AbstractC6047a f15724c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ InterfaceC5948b f15725d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(InterfaceC6935a interfaceC6935a, AtomicReference atomicReference, AbstractC6047a abstractC6047a, InterfaceC5948b interfaceC5948b) {
            super(null);
            this.f15722a = interfaceC6935a;
            this.f15723b = atomicReference;
            this.f15724c = abstractC6047a;
            this.f15725d = interfaceC5948b;
        }

        @Override // androidx.fragment.app.ComponentCallbacksC3594i.m
        /* JADX INFO: renamed from: a */
        void mo17254a() {
            String strM17240v = ComponentCallbacksC3594i.this.m17240v();
            this.f15723b.set(((AbstractC5950d) this.f15722a.apply(null)).m29879i(strM17240v, ComponentCallbacksC3594i.this, this.f15724c, this.f15725d));
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.i$j */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class j {

        /* JADX INFO: renamed from: a */
        View f15727a;

        /* JADX INFO: renamed from: b */
        boolean f15728b;

        /* JADX INFO: renamed from: c */
        int f15729c;

        /* JADX INFO: renamed from: d */
        int f15730d;

        /* JADX INFO: renamed from: e */
        int f15731e;

        /* JADX INFO: renamed from: f */
        int f15732f;

        /* JADX INFO: renamed from: g */
        int f15733g;

        /* JADX INFO: renamed from: h */
        ArrayList f15734h;

        /* JADX INFO: renamed from: i */
        ArrayList f15735i;

        /* JADX INFO: renamed from: j */
        Object f15736j = null;

        /* JADX INFO: renamed from: k */
        Object f15737k;

        /* JADX INFO: renamed from: l */
        Object f15738l;

        /* JADX INFO: renamed from: m */
        Object f15739m;

        /* JADX INFO: renamed from: n */
        Object f15740n;

        /* JADX INFO: renamed from: o */
        Object f15741o;

        /* JADX INFO: renamed from: p */
        Boolean f15742p;

        /* JADX INFO: renamed from: q */
        Boolean f15743q;

        /* JADX INFO: renamed from: r */
        float f15744r;

        /* JADX INFO: renamed from: s */
        View f15745s;

        /* JADX INFO: renamed from: t */
        boolean f15746t;

        j() {
            Object obj = ComponentCallbacksC3594i.f15656p0;
            this.f15737k = obj;
            this.f15738l = null;
            this.f15739m = obj;
            this.f15740n = null;
            this.f15741o = obj;
            this.f15744r = 1.0f;
            this.f15745s = null;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.i$k */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class k {
        /* JADX INFO: renamed from: a */
        static void m17256a(View view) {
            view.cancelPendingInputEvents();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.i$l */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class l extends RuntimeException {
        public l(String str, Exception exc) {
            super(str, exc);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.i$m */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static abstract class m {
        private m() {
        }

        /* JADX INFO: renamed from: a */
        abstract void mo17254a();

        /* synthetic */ m(b bVar) {
            this();
        }
    }

    public ComponentCallbacksC3594i() {
        m17135g0();
    }

    /* JADX INFO: renamed from: A1 */
    private void m17131A1(m mVar) {
        if (this.f15696n >= 0) {
            mVar.mo17254a();
        } else {
            this.f15697n0.add(mVar);
        }
    }

    /* JADX INFO: renamed from: G1 */
    private void m17132G1() {
        if (AbstractC3602q.m17317H0(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.f15678V != null) {
            Bundle bundle = this.f15698o;
            m17158H1(bundle != null ? bundle.getBundle("savedInstanceState") : null);
        }
        this.f15698o = null;
    }

    /* JADX INFO: renamed from: N */
    private int m17133N() {
        AbstractC3816m.b bVar = this.f15688f0;
        return (bVar == AbstractC3816m.b.INITIALIZED || this.f15666J == null) ? bVar.ordinal() : Math.min(bVar.ordinal(), this.f15666J.m17133N());
    }

    /* JADX INFO: renamed from: d0 */
    private ComponentCallbacksC3594i m17134d0(boolean z8) {
        String str;
        if (z8) {
            C6508c.m31857h(this);
        }
        ComponentCallbacksC3594i componentCallbacksC3594i = this.f15705u;
        if (componentCallbacksC3594i != null) {
            return componentCallbacksC3594i;
        }
        AbstractC3602q abstractC3602q = this.f15663G;
        if (abstractC3602q == null || (str = this.f15706v) == null) {
            return null;
        }
        return abstractC3602q.m17399d0(str);
    }

    /* JADX INFO: renamed from: g0 */
    private void m17135g0() {
        this.f15689g0 = new C3823t(this);
        this.f15693k0 = C2788h.m13189a(this);
        this.f15692j0 = null;
        if (this.f15697n0.contains(this.f15699o0)) {
            return;
        }
        m17131A1(this.f15699o0);
    }

    /* JADX INFO: renamed from: i0 */
    public static ComponentCallbacksC3594i m17136i0(Context context, String str, Bundle bundle) {
        try {
            ComponentCallbacksC3594i componentCallbacksC3594i = (ComponentCallbacksC3594i) AbstractC3598m.m17295d(context.getClassLoader(), str).getConstructor(null).newInstance(null);
            if (bundle == null) {
                return componentCallbacksC3594i;
            }
            bundle.setClassLoader(componentCallbacksC3594i.getClass().getClassLoader());
            componentCallbacksC3594i.m17163J1(bundle);
            return componentCallbacksC3594i;
        } catch (IllegalAccessException e9) {
            throw new l("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e9);
        } catch (InstantiationException e10) {
            throw new l("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e10);
        } catch (NoSuchMethodException e11) {
            throw new l("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e11);
        } catch (InvocationTargetException e12) {
            throw new l("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e12);
        }
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m17137o(ComponentCallbacksC3594i componentCallbacksC3594i) {
        componentCallbacksC3594i.f15690h0.m16999g(componentCallbacksC3594i.f15701q);
        componentCallbacksC3594i.f15701q = null;
    }

    /* JADX INFO: renamed from: t */
    private j m17138t() {
        if (this.f15681Y == null) {
            this.f15681Y = new j();
        }
        return this.f15681Y;
    }

    /* JADX INFO: renamed from: y1 */
    private AbstractC5949c m17139y1(AbstractC6047a abstractC6047a, InterfaceC6935a interfaceC6935a, InterfaceC5948b interfaceC5948b) {
        if (this.f15696n <= 1) {
            AtomicReference atomicReference = new AtomicReference();
            m17131A1(new i(interfaceC6935a, atomicReference, abstractC6047a, interfaceC5948b));
            return new a(atomicReference, abstractC6047a);
        }
        throw new IllegalStateException("Fragment " + this + " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate()).");
    }

    /* JADX INFO: renamed from: A */
    public final Bundle m17140A() {
        return this.f15704t;
    }

    /* JADX INFO: renamed from: A0 */
    public Animation m17141A0(int i8, boolean z8, int i9) {
        return null;
    }

    /* JADX INFO: renamed from: B */
    public final AbstractC3602q m17142B() {
        if (this.f15664H != null) {
            return this.f15665I;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    /* JADX INFO: renamed from: B0 */
    public Animator m17143B0(int i8, boolean z8, int i9) {
        return null;
    }

    /* JADX INFO: renamed from: B1 */
    public final void m17144B1(String[] strArr, int i8) {
        if (this.f15664H != null) {
            m17181Q().m17380P0(this, strArr, i8);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    /* JADX INFO: renamed from: C */
    public Context m17145C() {
        AbstractC3599n abstractC3599n = this.f15664H;
        if (abstractC3599n == null) {
            return null;
        }
        return abstractC3599n.m17299u();
    }

    /* JADX INFO: renamed from: C1 */
    public final AbstractActivityC3595j m17147C1() {
        AbstractActivityC3595j abstractActivityC3595jM17243w = m17243w();
        if (abstractActivityC3595jM17243w != null) {
            return abstractActivityC3595jM17243w;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    /* JADX INFO: renamed from: D */
    int m17148D() {
        j jVar = this.f15681Y;
        if (jVar == null) {
            return 0;
        }
        return jVar.f15729c;
    }

    /* JADX INFO: renamed from: D0 */
    public View mo17149D0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i8 = this.f15694l0;
        if (i8 != 0) {
            return layoutInflater.inflate(i8, viewGroup, false);
        }
        return null;
    }

    /* JADX INFO: renamed from: D1 */
    public final Context m17150D1() {
        Context contextM17145C = m17145C();
        if (contextM17145C != null) {
            return contextM17145C;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    /* JADX INFO: renamed from: E */
    public Object m17151E() {
        j jVar = this.f15681Y;
        if (jVar == null) {
            return null;
        }
        return jVar.f15736j;
    }

    /* JADX INFO: renamed from: E0 */
    public void mo14116E0() {
        this.f15676T = true;
    }

    /* JADX INFO: renamed from: E1 */
    public final View m17152E1() {
        View viewM17209e0 = m17209e0();
        if (viewM17209e0 != null) {
            return viewM17209e0;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    /* JADX INFO: renamed from: F */
    AbstractC0227p m17153F() {
        j jVar = this.f15681Y;
        if (jVar == null) {
            return null;
        }
        jVar.getClass();
        return null;
    }

    /* JADX INFO: renamed from: F1 */
    void m17155F1() {
        Bundle bundle;
        Bundle bundle2 = this.f15698o;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.f15665I.m17400e1(bundle);
        this.f15665I.m17354A();
    }

    /* JADX INFO: renamed from: G */
    int m17156G() {
        j jVar = this.f15681Y;
        if (jVar == null) {
            return 0;
        }
        return jVar.f15730d;
    }

    /* JADX INFO: renamed from: G0 */
    public void mo17112G0() {
        this.f15676T = true;
    }

    /* JADX INFO: renamed from: H */
    public Object m17157H() {
        j jVar = this.f15681Y;
        if (jVar == null) {
            return null;
        }
        return jVar.f15738l;
    }

    /* JADX INFO: renamed from: H0 */
    public void mo17113H0() {
        this.f15676T = true;
    }

    /* JADX INFO: renamed from: H1 */
    final void m17158H1(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.f15700p;
        if (sparseArray != null) {
            this.f15678V.restoreHierarchyState(sparseArray);
            this.f15700p = null;
        }
        this.f15676T = false;
        mo17115Z0(bundle);
        if (this.f15676T) {
            if (this.f15678V != null) {
                this.f15690h0.m16996a(AbstractC3816m.a.ON_CREATE);
            }
        } else {
            throw new C3585H("Fragment " + this + " did not call through to super.onViewStateRestored()");
        }
    }

    /* JADX INFO: renamed from: I */
    AbstractC0227p m17159I() {
        j jVar = this.f15681Y;
        if (jVar == null) {
            return null;
        }
        jVar.getClass();
        return null;
    }

    /* JADX INFO: renamed from: I0 */
    public LayoutInflater mo17114I0(Bundle bundle) {
        return m17170M(bundle);
    }

    /* JADX INFO: renamed from: I1 */
    void m17160I1(int i8, int i9, int i10, int i11) {
        if (this.f15681Y == null && i8 == 0 && i9 == 0 && i10 == 0 && i11 == 0) {
            return;
        }
        m17138t().f15729c = i8;
        m17138t().f15730d = i9;
        m17138t().f15731e = i10;
        m17138t().f15732f = i11;
    }

    /* JADX INFO: renamed from: J */
    View m17161J() {
        j jVar = this.f15681Y;
        if (jVar == null) {
            return null;
        }
        return jVar.f15745s;
    }

    /* JADX INFO: renamed from: J1 */
    public void m17163J1(Bundle bundle) {
        if (this.f15663G != null && m17231q0()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.f15704t = bundle;
    }

    /* JADX INFO: renamed from: K */
    public final AbstractC3602q m17164K() {
        return this.f15663G;
    }

    /* JADX INFO: renamed from: K0 */
    public void m17165K0(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.f15676T = true;
    }

    /* JADX INFO: renamed from: K1 */
    public void m17166K1(Object obj) {
        m17138t().f15736j = obj;
    }

    /* JADX INFO: renamed from: L */
    public final Object m17167L() {
        AbstractC3599n abstractC3599n = this.f15664H;
        if (abstractC3599n == null) {
            return null;
        }
        return abstractC3599n.mo17273x();
    }

    /* JADX INFO: renamed from: L0 */
    public void m17168L0(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.f15676T = true;
        AbstractC3599n abstractC3599n = this.f15664H;
        Activity activityM17298t = abstractC3599n == null ? null : abstractC3599n.m17298t();
        if (activityM17298t != null) {
            this.f15676T = false;
            m17165K0(activityM17298t, attributeSet, bundle);
        }
    }

    /* JADX INFO: renamed from: L1 */
    public void m17169L1(Object obj) {
        m17138t().f15738l = obj;
    }

    /* JADX INFO: renamed from: M */
    public LayoutInflater m17170M(Bundle bundle) {
        AbstractC3599n abstractC3599n = this.f15664H;
        if (abstractC3599n == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        LayoutInflater layoutInflaterMo17274y = abstractC3599n.mo17274y();
        AbstractC1932x.m9251a(layoutInflaterMo17274y, this.f15665I.m17427v0());
        return layoutInflaterMo17274y;
    }

    /* JADX INFO: renamed from: M1 */
    void m17172M1(View view) {
        m17138t().f15745s = view;
    }

    /* JADX INFO: renamed from: N0 */
    public boolean m17173N0(MenuItem menuItem) {
        return false;
    }

    /* JADX INFO: renamed from: N1 */
    void m17174N1(int i8) {
        if (this.f15681Y == null && i8 == 0) {
            return;
        }
        m17138t();
        this.f15681Y.f15733g = i8;
    }

    /* JADX INFO: renamed from: O */
    int m17175O() {
        j jVar = this.f15681Y;
        if (jVar == null) {
            return 0;
        }
        return jVar.f15733g;
    }

    /* JADX INFO: renamed from: O1 */
    void m17177O1(boolean z8) {
        if (this.f15681Y == null) {
            return;
        }
        m17138t().f15728b = z8;
    }

    /* JADX INFO: renamed from: P */
    public final ComponentCallbacksC3594i m17178P() {
        return this.f15666J;
    }

    /* JADX INFO: renamed from: P0 */
    public void mo17179P0() {
        this.f15676T = true;
    }

    /* JADX INFO: renamed from: P1 */
    void m17180P1(float f9) {
        m17138t().f15744r = f9;
    }

    /* JADX INFO: renamed from: Q */
    public final AbstractC3602q m17181Q() {
        AbstractC3602q abstractC3602q = this.f15663G;
        if (abstractC3602q != null) {
            return abstractC3602q;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    /* JADX INFO: renamed from: Q1 */
    public void m17183Q1(Object obj) {
        m17138t().f15740n = obj;
    }

    /* JADX INFO: renamed from: R */
    boolean m17184R() {
        j jVar = this.f15681Y;
        if (jVar == null) {
            return false;
        }
        return jVar.f15728b;
    }

    /* JADX INFO: renamed from: R1 */
    void m17186R1(ArrayList arrayList, ArrayList arrayList2) {
        m17138t();
        j jVar = this.f15681Y;
        jVar.f15734h = arrayList;
        jVar.f15735i = arrayList2;
    }

    /* JADX INFO: renamed from: S */
    int m17187S() {
        j jVar = this.f15681Y;
        if (jVar == null) {
            return 0;
        }
        return jVar.f15731e;
    }

    /* JADX INFO: renamed from: S1 */
    public void m17189S1(Intent intent) {
        m17192T1(intent, null);
    }

    /* JADX INFO: renamed from: T */
    int m17190T() {
        j jVar = this.f15681Y;
        if (jVar == null) {
            return 0;
        }
        return jVar.f15732f;
    }

    /* JADX INFO: renamed from: T1 */
    public void m17192T1(Intent intent, Bundle bundle) {
        AbstractC3599n abstractC3599n = this.f15664H;
        if (abstractC3599n != null) {
            abstractC3599n.m17297A(this, intent, -1, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    /* JADX INFO: renamed from: U */
    float m17193U() {
        j jVar = this.f15681Y;
        if (jVar == null) {
            return 1.0f;
        }
        return jVar.f15744r;
    }

    /* JADX INFO: renamed from: U0 */
    public void mo14117U0() {
        this.f15676T = true;
    }

    /* JADX INFO: renamed from: U1 */
    public void m17194U1(Intent intent, int i8, Bundle bundle) {
        if (this.f15664H != null) {
            m17181Q().m17382Q0(this, intent, i8, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    /* JADX INFO: renamed from: V */
    public Object m17195V() {
        j jVar = this.f15681Y;
        if (jVar == null) {
            return null;
        }
        Object obj = jVar.f15739m;
        return obj == f15656p0 ? m17157H() : obj;
    }

    /* JADX INFO: renamed from: V1 */
    public void m17196V1() {
        if (this.f15681Y == null || !m17138t().f15746t) {
            return;
        }
        if (this.f15664H == null) {
            m17138t().f15746t = false;
        } else if (Looper.myLooper() != this.f15664H.m17300v().getLooper()) {
            this.f15664H.m17300v().postAtFrontOfQueue(new d());
        } else {
            m17228p(true);
        }
    }

    /* JADX INFO: renamed from: W */
    public final Resources m17197W() {
        return m17150D1().getResources();
    }

    /* JADX INFO: renamed from: W0 */
    public void mo14119W0() {
        this.f15676T = true;
    }

    /* JADX INFO: renamed from: X */
    public Object m17198X() {
        j jVar = this.f15681Y;
        if (jVar == null) {
            return null;
        }
        Object obj = jVar.f15737k;
        return obj == f15656p0 ? m17151E() : obj;
    }

    /* JADX INFO: renamed from: X0 */
    public void mo14120X0() {
        this.f15676T = true;
    }

    /* JADX INFO: renamed from: Y */
    public Object m17199Y() {
        j jVar = this.f15681Y;
        if (jVar == null) {
            return null;
        }
        return jVar.f15740n;
    }

    /* JADX INFO: renamed from: Z */
    public Object m17201Z() {
        j jVar = this.f15681Y;
        if (jVar == null) {
            return null;
        }
        Object obj = jVar.f15741o;
        return obj == f15656p0 ? m17199Y() : obj;
    }

    /* JADX INFO: renamed from: Z0 */
    public void mo17115Z0(Bundle bundle) {
        this.f15676T = true;
    }

    /* JADX INFO: renamed from: a0 */
    ArrayList m17202a0() {
        ArrayList arrayList;
        j jVar = this.f15681Y;
        return (jVar == null || (arrayList = jVar.f15734h) == null) ? new ArrayList() : arrayList;
    }

    /* JADX INFO: renamed from: a1 */
    void m17203a1(Bundle bundle) {
        this.f15665I.m17385S0();
        this.f15696n = 3;
        this.f15676T = false;
        mo17125t0(bundle);
        if (this.f15676T) {
            m17132G1();
            this.f15665I.m17428w();
        } else {
            throw new C3585H("Fragment " + this + " did not call through to super.onActivityCreated()");
        }
    }

    /* JADX INFO: renamed from: b0 */
    ArrayList m17204b0() {
        ArrayList arrayList;
        j jVar = this.f15681Y;
        return (jVar == null || (arrayList = jVar.f15735i) == null) ? new ArrayList() : arrayList;
    }

    /* JADX INFO: renamed from: b1 */
    void m17205b1() {
        ArrayList arrayList = this.f15697n0;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            ((m) obj).mo17254a();
        }
        this.f15697n0.clear();
        this.f15665I.m17414l(this.f15664H, mo17124q(), this);
        this.f15696n = 0;
        this.f15676T = false;
        mo17126w0(this.f15664H.m17299u());
        if (this.f15676T) {
            this.f15663G.m17365G(this);
            this.f15665I.m17430x();
        } else {
            throw new C3585H("Fragment " + this + " did not call through to super.onAttach()");
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final String m17206c0(int i8) {
        return m17197W().getString(i8);
    }

    /* JADX INFO: renamed from: c1 */
    void m17207c1(Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    @Override // androidx.lifecycle.InterfaceC3814k
    /* JADX INFO: renamed from: d */
    public C3796V.c mo14803d() {
        Application application;
        if (this.f15663G == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (this.f15692j0 == null) {
            Context applicationContext = m17150D1().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            if (application == null && AbstractC3602q.m17317H0(3)) {
                Log.d("FragmentManager", "Could not find Application instance from Context " + m17150D1().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
            }
            this.f15692j0 = new C3791P(application, this, m17140A());
        }
        return this.f15692j0;
    }

    /* JADX INFO: renamed from: d1 */
    boolean m17208d1(MenuItem menuItem) {
        if (this.f15670N) {
            return false;
        }
        if (m17249y0(menuItem)) {
            return true;
        }
        return this.f15665I.m17434z(menuItem);
    }

    @Override // androidx.lifecycle.InterfaceC3814k
    /* JADX INFO: renamed from: e */
    public AbstractC7657a mo14804e() {
        Application application;
        Context applicationContext = m17150D1().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && AbstractC3602q.m17317H0(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + m17150D1().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        C7658b c7658b = new C7658b();
        if (application != null) {
            c7658b.m35327c(C3796V.a.f17262g, application);
        }
        c7658b.m35327c(AbstractC3787L.f17233a, this);
        c7658b.m35327c(AbstractC3787L.f17234b, this);
        if (m17140A() != null) {
            c7658b.m35327c(AbstractC3787L.f17235c, m17140A());
        }
        return c7658b;
    }

    /* JADX INFO: renamed from: e0 */
    public View m17209e0() {
        return this.f15678V;
    }

    /* JADX INFO: renamed from: e1 */
    void m17210e1(Bundle bundle) {
        this.f15665I.m17385S0();
        this.f15696n = 1;
        this.f15676T = false;
        this.f15689g0.mo19017a(new g());
        mo14123z0(bundle);
        this.f15686d0 = true;
        if (this.f15676T) {
            this.f15689g0.m19038l(AbstractC3816m.a.ON_CREATE);
            return;
        }
        throw new C3585H("Fragment " + this + " did not call through to super.onCreate()");
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    /* JADX INFO: renamed from: f0 */
    public AbstractC3828y m17211f0() {
        return this.f15691i0;
    }

    /* JADX INFO: renamed from: f1 */
    boolean m17212f1(Menu menu, MenuInflater menuInflater) {
        boolean z8 = false;
        if (this.f15670N) {
            return false;
        }
        if (this.f15674R && this.f15675S) {
            m17146C0(menu, menuInflater);
            z8 = true;
        }
        return this.f15665I.m17356B(menu, menuInflater) | z8;
    }

    /* JADX INFO: renamed from: g1 */
    void mo17120g1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f15665I.m17385S0();
        this.f15661E = true;
        this.f15690h0 = new C3578B(this, mo14806k(), new Runnable() { // from class: j0.f
            @Override // java.lang.Runnable
            public final void run() {
                ComponentCallbacksC3594i.m17137o(this.f28345n);
            }
        });
        View viewMo17149D0 = mo17149D0(layoutInflater, viewGroup, bundle);
        this.f15678V = viewMo17149D0;
        if (viewMo17149D0 == null) {
            if (this.f15690h0.m16998f()) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.f15690h0 = null;
            return;
        }
        this.f15690h0.m16997c();
        if (AbstractC3602q.m17317H0(3)) {
            Log.d("FragmentManager", "Setting ViewLifecycleOwner on View " + this.f15678V + " for Fragment " + this);
        }
        AbstractC3802a0.m18981a(this.f15678V, this.f15690h0);
        AbstractC3804b0.m18982a(this.f15678V, this.f15690h0);
        AbstractC2793m.m13205a(this.f15678V, this.f15690h0);
        this.f15691i0.mo18898j(this.f15690h0);
    }

    /* JADX INFO: renamed from: h0 */
    void m17213h0() {
        m17135g0();
        this.f15687e0 = this.f15703s;
        this.f15703s = UUID.randomUUID().toString();
        this.f15709y = false;
        this.f15710z = false;
        this.f15658B = false;
        this.f15659C = false;
        this.f15660D = false;
        this.f15662F = 0;
        this.f15663G = null;
        this.f15665I = new C3603r();
        this.f15664H = null;
        this.f15667K = 0;
        this.f15668L = 0;
        this.f15669M = null;
        this.f15670N = false;
        this.f15671O = false;
    }

    /* JADX INFO: renamed from: h1 */
    void m17214h1() {
        this.f15665I.m17357C();
        this.f15689g0.m19038l(AbstractC3816m.a.ON_DESTROY);
        this.f15696n = 0;
        this.f15676T = false;
        this.f15686d0 = false;
        mo14116E0();
        if (this.f15676T) {
            return;
        }
        throw new C3585H("Fragment " + this + " did not call through to super.onDestroy()");
    }

    public final int hashCode() {
        return super.hashCode();
    }

    /* JADX INFO: renamed from: i1 */
    void m17215i1() {
        this.f15665I.m17359D();
        if (this.f15678V != null && this.f15690h0.mo14807s().mo19018b().m19025f(AbstractC3816m.b.CREATED)) {
            this.f15690h0.m16996a(AbstractC3816m.a.ON_DESTROY);
        }
        this.f15696n = 1;
        this.f15676T = false;
        mo17112G0();
        if (this.f15676T) {
            AbstractC3830a.m19066b(this).mo19068c();
            this.f15661E = false;
        } else {
            throw new C3585H("Fragment " + this + " did not call through to super.onDestroyView()");
        }
    }

    /* JADX INFO: renamed from: j0 */
    public final boolean m17216j0() {
        return this.f15664H != null && this.f15709y;
    }

    /* JADX INFO: renamed from: j1 */
    void m17217j1() {
        this.f15696n = -1;
        this.f15676T = false;
        mo17113H0();
        this.f15685c0 = null;
        if (this.f15676T) {
            if (this.f15665I.m17366G0()) {
                return;
            }
            this.f15665I.m17357C();
            this.f15665I = new C3603r();
            return;
        }
        throw new C3585H("Fragment " + this + " did not call through to super.onDetach()");
    }

    @Override // androidx.lifecycle.InterfaceC3799Y
    /* JADX INFO: renamed from: k */
    public C3798X mo14806k() {
        if (this.f15663G == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (m17133N() != AbstractC3816m.b.INITIALIZED.ordinal()) {
            return this.f15663G.m17358C0(this);
        }
        throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
    }

    /* JADX INFO: renamed from: k0 */
    public final boolean m17218k0() {
        if (this.f15670N) {
            return true;
        }
        AbstractC3602q abstractC3602q = this.f15663G;
        return abstractC3602q != null && abstractC3602q.m17370K0(this.f15666J);
    }

    /* JADX INFO: renamed from: k1 */
    LayoutInflater m17219k1(Bundle bundle) {
        LayoutInflater layoutInflaterMo17114I0 = mo17114I0(bundle);
        this.f15685c0 = layoutInflaterMo17114I0;
        return layoutInflaterMo17114I0;
    }

    /* JADX INFO: renamed from: l0 */
    final boolean m17220l0() {
        return this.f15662F > 0;
    }

    /* JADX INFO: renamed from: l1 */
    void m17221l1() {
        onLowMemory();
    }

    @Override // p209X1.InterfaceC2789i
    /* JADX INFO: renamed from: m */
    public final C2786f mo13197m() {
        return this.f15693k0.m13190b();
    }

    /* JADX INFO: renamed from: m0 */
    public final boolean m17222m0() {
        if (!this.f15675S) {
            return false;
        }
        AbstractC3602q abstractC3602q = this.f15663G;
        return abstractC3602q == null || abstractC3602q.m17372L0(this.f15666J);
    }

    /* JADX INFO: renamed from: m1 */
    void m17223m1(boolean z8) {
        m17171M0(z8);
    }

    /* JADX INFO: renamed from: n0 */
    boolean m17224n0() {
        j jVar = this.f15681Y;
        if (jVar == null) {
            return false;
        }
        return jVar.f15746t;
    }

    /* JADX INFO: renamed from: n1 */
    boolean m17225n1(MenuItem menuItem) {
        if (this.f15670N) {
            return false;
        }
        if (this.f15674R && this.f15675S && m17173N0(menuItem)) {
            return true;
        }
        return this.f15665I.m17368I(menuItem);
    }

    /* JADX INFO: renamed from: o0 */
    public final boolean m17226o0() {
        return this.f15710z;
    }

    /* JADX INFO: renamed from: o1 */
    void m17227o1(Menu menu) {
        if (this.f15670N) {
            return;
        }
        if (this.f15674R && this.f15675S) {
            m17176O0(menu);
        }
        this.f15665I.m17369J(menu);
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.f15676T = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        m17147C1().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.f15676T = true;
    }

    /* JADX INFO: renamed from: p */
    void m17228p(boolean z8) {
        ViewGroup viewGroup;
        AbstractC3602q abstractC3602q;
        j jVar = this.f15681Y;
        if (jVar != null) {
            jVar.f15746t = false;
        }
        if (this.f15678V == null || (viewGroup = this.f15677U) == null || (abstractC3602q = this.f15663G) == null) {
            return;
        }
        AbstractC3582F abstractC3582FM17010r = AbstractC3582F.m17010r(viewGroup, abstractC3602q);
        abstractC3582FM17010r.m17023t();
        if (z8) {
            this.f15664H.m17300v().post(new e(abstractC3582FM17010r));
        } else {
            abstractC3582FM17010r.m17018k();
        }
        Handler handler = this.f15682Z;
        if (handler != null) {
            handler.removeCallbacks(this.f15683a0);
            this.f15682Z = null;
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final boolean m17229p0() {
        return this.f15696n >= 7;
    }

    /* JADX INFO: renamed from: p1 */
    void m17230p1() {
        this.f15665I.m17371L();
        if (this.f15678V != null) {
            this.f15690h0.m16996a(AbstractC3816m.a.ON_PAUSE);
        }
        this.f15689g0.m19038l(AbstractC3816m.a.ON_PAUSE);
        this.f15696n = 6;
        this.f15676T = false;
        mo17179P0();
        if (this.f15676T) {
            return;
        }
        throw new C3585H("Fragment " + this + " did not call through to super.onPause()");
    }

    /* JADX INFO: renamed from: q */
    AbstractC6400k mo17124q() {
        return new f();
    }

    /* JADX INFO: renamed from: q0 */
    public final boolean m17231q0() {
        AbstractC3602q abstractC3602q = this.f15663G;
        if (abstractC3602q == null) {
            return false;
        }
        return abstractC3602q.m17378O0();
    }

    /* JADX INFO: renamed from: q1 */
    void m17232q1(boolean z8) {
        m17182Q0(z8);
    }

    /* JADX INFO: renamed from: r */
    public void mo14121r(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.f15667K));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.f15668L));
        printWriter.print(" mTag=");
        printWriter.println(this.f15669M);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f15696n);
        printWriter.print(" mWho=");
        printWriter.print(this.f15703s);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.f15662F);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.f15709y);
        printWriter.print(" mRemoving=");
        printWriter.print(this.f15710z);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.f15658B);
        printWriter.print(" mInLayout=");
        printWriter.println(this.f15659C);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.f15670N);
        printWriter.print(" mDetached=");
        printWriter.print(this.f15671O);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.f15675S);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.f15674R);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.f15672P);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.f15680X);
        if (this.f15663G != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.f15663G);
        }
        if (this.f15664H != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.f15664H);
        }
        if (this.f15666J != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.f15666J);
        }
        if (this.f15704t != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f15704t);
        }
        if (this.f15698o != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f15698o);
        }
        if (this.f15700p != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f15700p);
        }
        if (this.f15701q != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.f15701q);
        }
        ComponentCallbacksC3594i componentCallbacksC3594iM17134d0 = m17134d0(false);
        if (componentCallbacksC3594iM17134d0 != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(componentCallbacksC3594iM17134d0);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.f15707w);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(m17184R());
        if (m17148D() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(m17148D());
        }
        if (m17156G() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(m17156G());
        }
        if (m17187S() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(m17187S());
        }
        if (m17190T() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(m17190T());
        }
        if (this.f15677U != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.f15677U);
        }
        if (this.f15678V != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.f15678V);
        }
        if (m17250z() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(m17250z());
        }
        if (m17145C() != null) {
            AbstractC3830a.m19066b(this).mo19067a(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.f15665I + ":");
        this.f15665I.m17389V(str + "  ", fileDescriptor, printWriter, strArr);
    }

    /* JADX INFO: renamed from: r0 */
    public final boolean m17233r0() {
        View view;
        return (!m17216j0() || m17218k0() || (view = this.f15678V) == null || view.getWindowToken() == null || this.f15678V.getVisibility() != 0) ? false : true;
    }

    /* JADX INFO: renamed from: r1 */
    boolean m17234r1(Menu menu) {
        boolean z8 = false;
        if (this.f15670N) {
            return false;
        }
        if (this.f15674R && this.f15675S) {
            m17185R0(menu);
            z8 = true;
        }
        return this.f15665I.m17375N(menu) | z8;
    }

    @Override // androidx.lifecycle.InterfaceC3820q
    /* JADX INFO: renamed from: s */
    public AbstractC3816m mo14807s() {
        return this.f15689g0;
    }

    /* JADX INFO: renamed from: s0 */
    void m17235s0() {
        this.f15665I.m17385S0();
    }

    /* JADX INFO: renamed from: s1 */
    void m17236s1() {
        boolean zM17374M0 = this.f15663G.m17374M0(this);
        Boolean bool = this.f15708x;
        if (bool == null || bool.booleanValue() != zM17374M0) {
            this.f15708x = Boolean.valueOf(zM17374M0);
            m17188S0(zM17374M0);
            this.f15665I.m17377O();
        }
    }

    public void startActivityForResult(Intent intent, int i8) {
        m17194U1(intent, i8, null);
    }

    /* JADX INFO: renamed from: t0 */
    public void mo17125t0(Bundle bundle) {
        this.f15676T = true;
    }

    /* JADX INFO: renamed from: t1 */
    void m17237t1() {
        this.f15665I.m17385S0();
        this.f15665I.m17394Z(true);
        this.f15696n = 7;
        this.f15676T = false;
        mo14117U0();
        if (!this.f15676T) {
            throw new C3585H("Fragment " + this + " did not call through to super.onResume()");
        }
        C3823t c3823t = this.f15689g0;
        AbstractC3816m.a aVar = AbstractC3816m.a.ON_RESUME;
        c3823t.m19038l(aVar);
        if (this.f15678V != null) {
            this.f15690h0.m16996a(aVar);
        }
        this.f15665I.m17379P();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("}");
        sb.append(" (");
        sb.append(this.f15703s);
        if (this.f15667K != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f15667K));
        }
        if (this.f15669M != null) {
            sb.append(" tag=");
            sb.append(this.f15669M);
        }
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    ComponentCallbacksC3594i m17238u(String str) {
        return str.equals(this.f15703s) ? this : this.f15665I.m17406h0(str);
    }

    /* JADX INFO: renamed from: u0 */
    public void mo14122u0(int i8, int i9, Intent intent) {
        if (AbstractC3602q.m17317H0(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i8 + " resultCode: " + i9 + " data: " + intent);
        }
    }

    /* JADX INFO: renamed from: u1 */
    void m17239u1(Bundle bundle) {
        mo14118V0(bundle);
    }

    /* JADX INFO: renamed from: v */
    String m17240v() {
        return "fragment_" + this.f15703s + "_rq#" + this.f15695m0.getAndIncrement();
    }

    /* JADX INFO: renamed from: v0 */
    public void m17241v0(Activity activity) {
        this.f15676T = true;
    }

    /* JADX INFO: renamed from: v1 */
    void m17242v1() {
        this.f15665I.m17385S0();
        this.f15665I.m17394Z(true);
        this.f15696n = 5;
        this.f15676T = false;
        mo14119W0();
        if (!this.f15676T) {
            throw new C3585H("Fragment " + this + " did not call through to super.onStart()");
        }
        C3823t c3823t = this.f15689g0;
        AbstractC3816m.a aVar = AbstractC3816m.a.ON_START;
        c3823t.m19038l(aVar);
        if (this.f15678V != null) {
            this.f15690h0.m16996a(aVar);
        }
        this.f15665I.m17381Q();
    }

    /* JADX INFO: renamed from: w */
    public final AbstractActivityC3595j m17243w() {
        AbstractC3599n abstractC3599n = this.f15664H;
        if (abstractC3599n == null) {
            return null;
        }
        return (AbstractActivityC3595j) abstractC3599n.m17298t();
    }

    /* JADX INFO: renamed from: w0 */
    public void mo17126w0(Context context) {
        this.f15676T = true;
        AbstractC3599n abstractC3599n = this.f15664H;
        Activity activityM17298t = abstractC3599n == null ? null : abstractC3599n.m17298t();
        if (activityM17298t != null) {
            this.f15676T = false;
            m17241v0(activityM17298t);
        }
    }

    /* JADX INFO: renamed from: w1 */
    void m17244w1() {
        this.f15665I.m17384S();
        if (this.f15678V != null) {
            this.f15690h0.m16996a(AbstractC3816m.a.ON_STOP);
        }
        this.f15689g0.m19038l(AbstractC3816m.a.ON_STOP);
        this.f15696n = 4;
        this.f15676T = false;
        mo14120X0();
        if (this.f15676T) {
            return;
        }
        throw new C3585H("Fragment " + this + " did not call through to super.onStop()");
    }

    /* JADX INFO: renamed from: x */
    public boolean m17245x() {
        Boolean bool;
        j jVar = this.f15681Y;
        if (jVar == null || (bool = jVar.f15743q) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: x1 */
    void m17247x1() {
        Bundle bundle = this.f15698o;
        mo17200Y0(this.f15678V, bundle != null ? bundle.getBundle("savedInstanceState") : null);
        this.f15665I.m17386T();
    }

    /* JADX INFO: renamed from: y */
    public boolean m17248y() {
        Boolean bool;
        j jVar = this.f15681Y;
        if (jVar == null || (bool = jVar.f15742p) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: y0 */
    public boolean m17249y0(MenuItem menuItem) {
        return false;
    }

    /* JADX INFO: renamed from: z */
    View m17250z() {
        j jVar = this.f15681Y;
        if (jVar == null) {
            return null;
        }
        return jVar.f15727a;
    }

    /* JADX INFO: renamed from: z0 */
    public void mo14123z0(Bundle bundle) {
        this.f15676T = true;
        m17155F1();
        if (this.f15665I.m17376N0(1)) {
            return;
        }
        this.f15665I.m17354A();
    }

    /* JADX INFO: renamed from: z1 */
    public final AbstractC5949c m17251z1(AbstractC6047a abstractC6047a, InterfaceC5948b interfaceC5948b) {
        return m17139y1(abstractC6047a, new h(), interfaceC5948b);
    }

    /* JADX INFO: renamed from: F0 */
    public void m17154F0() {
    }

    /* JADX INFO: renamed from: J0 */
    public void m17162J0(boolean z8) {
    }

    /* JADX INFO: renamed from: M0 */
    public void m17171M0(boolean z8) {
    }

    /* JADX INFO: renamed from: O0 */
    public void m17176O0(Menu menu) {
    }

    /* JADX INFO: renamed from: Q0 */
    public void m17182Q0(boolean z8) {
    }

    /* JADX INFO: renamed from: R0 */
    public void m17185R0(Menu menu) {
    }

    /* JADX INFO: renamed from: S0 */
    public void m17188S0(boolean z8) {
    }

    /* JADX INFO: renamed from: V0 */
    public void mo14118V0(Bundle bundle) {
    }

    /* JADX INFO: renamed from: x0 */
    public void m17246x0(ComponentCallbacksC3594i componentCallbacksC3594i) {
    }

    /* JADX INFO: renamed from: C0 */
    public void m17146C0(Menu menu, MenuInflater menuInflater) {
    }

    /* JADX INFO: renamed from: Y0 */
    public void mo17200Y0(View view, Bundle bundle) {
    }

    /* JADX INFO: renamed from: T0 */
    public void mo17191T0(int i8, String[] strArr, int[] iArr) {
    }
}
