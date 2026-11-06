package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import p209X1.C2786f;
import p209X1.InterfaceC2789i;
import p285e7.AbstractC6023a;
import p305g7.AbstractC6232n;
import p361m7.InterfaceC6677b;
import p445w0.AbstractC7657a;

/* JADX INFO: renamed from: androidx.lifecycle.P */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3791P extends C3796V.e implements C3796V.c {

    /* JADX INFO: renamed from: a */
    private Application f17242a;

    /* JADX INFO: renamed from: b */
    private final C3796V.c f17243b;

    /* JADX INFO: renamed from: c */
    private Bundle f17244c;

    /* JADX INFO: renamed from: d */
    private AbstractC3816m f17245d;

    /* JADX INFO: renamed from: e */
    private C2786f f17246e;

    public C3791P(Application application, InterfaceC2789i interfaceC2789i, Bundle bundle) {
        AbstractC6232n.m31003e(interfaceC2789i, "owner");
        this.f17246e = interfaceC2789i.mo13197m();
        this.f17245d = interfaceC2789i.mo14807s();
        this.f17244c = bundle;
        this.f17242a = application;
        this.f17243b = application != null ? C3796V.a.f17260e.m18966a(application) : new C3796V.a();
    }

    @Override // androidx.lifecycle.C3796V.c
    /* JADX INFO: renamed from: a */
    public AbstractC3795U mo17463a(Class cls) {
        AbstractC6232n.m31003e(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return m18945e(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.C3796V.c
    /* JADX INFO: renamed from: b */
    public AbstractC3795U mo17464b(Class cls, AbstractC7657a abstractC7657a) {
        AbstractC6232n.m31003e(cls, "modelClass");
        AbstractC6232n.m31003e(abstractC7657a, "extras");
        String str = (String) abstractC7657a.mo35325a(C3796V.f17258c);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (abstractC7657a.mo35325a(AbstractC3787L.f17233a) == null || abstractC7657a.mo35325a(AbstractC3787L.f17234b) == null) {
            if (this.f17245d != null) {
                return m18945e(str, cls);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) abstractC7657a.mo35325a(C3796V.a.f17262g);
        boolean zIsAssignableFrom = AbstractC3801a.class.isAssignableFrom(cls);
        Constructor constructorM18949c = (!zIsAssignableFrom || application == null) ? AbstractC3792Q.m18949c(cls, AbstractC3792Q.f17248b) : AbstractC3792Q.m18949c(cls, AbstractC3792Q.f17247a);
        if (constructorM18949c == null) {
            return this.f17243b.mo17464b(cls, abstractC7657a);
        }
        return (!zIsAssignableFrom || application == null) ? AbstractC3792Q.m18950d(cls, constructorM18949c, AbstractC3787L.m18934b(abstractC7657a)) : AbstractC3792Q.m18950d(cls, constructorM18949c, application, AbstractC3787L.m18934b(abstractC7657a));
    }

    @Override // androidx.lifecycle.C3796V.c
    /* JADX INFO: renamed from: c */
    public AbstractC3795U mo17465c(InterfaceC6677b interfaceC6677b, AbstractC7657a abstractC7657a) {
        AbstractC6232n.m31003e(interfaceC6677b, "modelClass");
        AbstractC6232n.m31003e(abstractC7657a, "extras");
        return mo17464b(AbstractC6023a.m30409a(interfaceC6677b), abstractC7657a);
    }

    @Override // androidx.lifecycle.C3796V.e
    /* JADX INFO: renamed from: d */
    public void mo18944d(AbstractC3795U abstractC3795U) {
        AbstractC6232n.m31003e(abstractC3795U, "viewModel");
        if (this.f17245d != null) {
            C2786f c2786f = this.f17246e;
            AbstractC6232n.m31000b(c2786f);
            AbstractC3816m abstractC3816m = this.f17245d;
            AbstractC6232n.m31000b(abstractC3816m);
            C3815l.m19014a(abstractC3795U, c2786f, abstractC3816m);
        }
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC3795U m18945e(String str, Class cls) {
        AbstractC3795U abstractC3795UM18950d;
        Application application;
        AbstractC6232n.m31003e(str, "key");
        AbstractC6232n.m31003e(cls, "modelClass");
        AbstractC3816m abstractC3816m = this.f17245d;
        if (abstractC3816m == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = AbstractC3801a.class.isAssignableFrom(cls);
        Constructor constructorM18949c = (!zIsAssignableFrom || this.f17242a == null) ? AbstractC3792Q.m18949c(cls, AbstractC3792Q.f17248b) : AbstractC3792Q.m18949c(cls, AbstractC3792Q.f17247a);
        if (constructorM18949c == null) {
            return this.f17242a != null ? this.f17243b.mo17463a(cls) : C3796V.d.f17264a.m18971a().mo17463a(cls);
        }
        C2786f c2786f = this.f17246e;
        AbstractC6232n.m31000b(c2786f);
        C3786K c3786kM19015b = C3815l.m19015b(c2786f, abstractC3816m, str, this.f17244c);
        if (!zIsAssignableFrom || (application = this.f17242a) == null) {
            abstractC3795UM18950d = AbstractC3792Q.m18950d(cls, constructorM18949c, c3786kM19015b.m18931n());
        } else {
            AbstractC6232n.m31000b(application);
            abstractC3795UM18950d = AbstractC3792Q.m18950d(cls, constructorM18949c, application, c3786kM19015b.m18931n());
        }
        abstractC3795UM18950d.m18957a("androidx.lifecycle.savedstate.vm.tag", c3786kM19015b);
        return abstractC3795UM18950d;
    }
}
