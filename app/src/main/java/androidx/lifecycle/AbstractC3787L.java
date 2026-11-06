package androidx.lifecycle;

import android.os.Bundle;
import p209X1.C2786f;
import p209X1.InterfaceC2789i;
import p305g7.AbstractC6215C;
import p305g7.AbstractC6232n;
import p361m7.InterfaceC6677b;
import p379o7.AbstractC6804a;
import p445w0.AbstractC7657a;

/* JADX INFO: renamed from: androidx.lifecycle.L */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3787L {

    /* JADX INFO: renamed from: a */
    public static final AbstractC7657a.c f17233a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC7657a.c f17234b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC7657a.c f17235c;

    /* JADX INFO: renamed from: androidx.lifecycle.L$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements C3796V.c {
        a() {
        }

        @Override // androidx.lifecycle.C3796V.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ AbstractC3795U mo17463a(Class cls) {
            return AbstractC3797W.m18972a(this, cls);
        }

        @Override // androidx.lifecycle.C3796V.c
        /* JADX INFO: renamed from: b */
        public /* synthetic */ AbstractC3795U mo17464b(Class cls, AbstractC7657a abstractC7657a) {
            return AbstractC3797W.m18973b(this, cls, abstractC7657a);
        }

        @Override // androidx.lifecycle.C3796V.c
        /* JADX INFO: renamed from: c */
        public AbstractC3795U mo17465c(InterfaceC6677b interfaceC6677b, AbstractC7657a abstractC7657a) {
            AbstractC6232n.m31003e(interfaceC6677b, "modelClass");
            AbstractC6232n.m31003e(abstractC7657a, "extras");
            return new C3790O();
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.L$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b implements AbstractC7657a.c {
        public String toString() {
            String string = Integer.toString(hashCode(), AbstractC6804a.m32564a(16));
            AbstractC6232n.m31002d(string, "toString(...)");
            return "CreationExtras.Key@" + string + "<" + AbstractC6215C.m30953b(InterfaceC2789i.class).mo30987b() + ">";
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.L$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c implements AbstractC7657a.c {
        public String toString() {
            String string = Integer.toString(hashCode(), AbstractC6804a.m32564a(16));
            AbstractC6232n.m31002d(string, "toString(...)");
            return "CreationExtras.Key@" + string + "<" + AbstractC6215C.m30953b(InterfaceC3799Y.class).mo30987b() + ">";
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.L$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class d implements AbstractC7657a.c {
        public String toString() {
            String string = Integer.toString(hashCode(), AbstractC6804a.m32564a(16));
            AbstractC6232n.m31002d(string, "toString(...)");
            return "CreationExtras.Key@" + string + "<" + AbstractC6215C.m30953b(Bundle.class).mo30987b() + ">";
        }
    }

    static {
        AbstractC7657a.a aVar = AbstractC7657a.f32930b;
        f17233a = new b();
        f17234b = new c();
        f17235c = new d();
    }

    /* JADX INFO: renamed from: a */
    private static final C3784I m18933a(InterfaceC2789i interfaceC2789i, InterfaceC3799Y interfaceC3799Y, String str, Bundle bundle) {
        C3789N c3789nM18936d = m18936d(interfaceC2789i);
        C3790O c3790oM18937e = m18937e(interfaceC3799Y);
        C3784I c3784i = (C3784I) c3790oM18937e.m18943e().get(str);
        if (c3784i != null) {
            return c3784i;
        }
        C3784I c3784iM18929a = C3784I.f17226c.m18929a(c3789nM18936d.m18941c(str), bundle);
        c3790oM18937e.m18943e().put(str, c3784iM18929a);
        return c3784iM18929a;
    }

    /* JADX INFO: renamed from: b */
    public static final C3784I m18934b(AbstractC7657a abstractC7657a) {
        AbstractC6232n.m31003e(abstractC7657a, "<this>");
        InterfaceC2789i interfaceC2789i = (InterfaceC2789i) abstractC7657a.mo35325a(f17233a);
        if (interfaceC2789i == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        InterfaceC3799Y interfaceC3799Y = (InterfaceC3799Y) abstractC7657a.mo35325a(f17234b);
        if (interfaceC3799Y == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) abstractC7657a.mo35325a(f17235c);
        String str = (String) abstractC7657a.mo35325a(C3796V.f17258c);
        if (str != null) {
            return m18933a(interfaceC2789i, interfaceC3799Y, str, bundle);
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
    }

    /* JADX INFO: renamed from: c */
    public static final void m18935c(InterfaceC2789i interfaceC2789i) {
        AbstractC6232n.m31003e(interfaceC2789i, "<this>");
        AbstractC3816m.b bVarMo19018b = interfaceC2789i.mo14807s().mo19018b();
        if (bVarMo19018b == AbstractC3816m.b.INITIALIZED || bVarMo19018b == AbstractC3816m.b.CREATED) {
            if (interfaceC2789i.mo13197m().m13185b("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
                C3789N c3789n = new C3789N(interfaceC2789i.mo13197m(), (InterfaceC3799Y) interfaceC2789i);
                interfaceC2789i.mo13197m().m13186c("androidx.lifecycle.internal.SavedStateHandlesProvider", c3789n);
                interfaceC2789i.mo14807s().mo19017a(new C3785J(c3789n));
                return;
            }
            return;
        }
        throw new IllegalArgumentException(("Failed to enable `SavedStateHandle` for `" + interfaceC2789i + "`. The `Lifecycle.State` must be `INITIALIZED` or `CREATED`, but was `" + bVarMo19018b + "`. You must call `enableSavedStateHandles()` before the `Lifecycle.State` moves to `STARTED`.").toString());
    }

    /* JADX INFO: renamed from: d */
    public static final C3789N m18936d(InterfaceC2789i interfaceC2789i) {
        AbstractC6232n.m31003e(interfaceC2789i, "<this>");
        C2786f.b bVarM13185b = interfaceC2789i.mo13197m().m13185b("androidx.lifecycle.internal.SavedStateHandlesProvider");
        C3789N c3789n = bVarM13185b instanceof C3789N ? (C3789N) bVarM13185b : null;
        if (c3789n != null) {
            return c3789n;
        }
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    }

    /* JADX INFO: renamed from: e */
    public static final C3790O m18937e(InterfaceC3799Y interfaceC3799Y) {
        AbstractC6232n.m31003e(interfaceC3799Y, "<this>");
        return (C3790O) C3796V.b.m18967b(C3796V.f17257b, interfaceC3799Y, new a(), null, 4, null).m18961b("androidx.lifecycle.internal.SavedStateHandlesVM", AbstractC6215C.m30953b(C3790O.class));
    }
}
